package ru.m210projects.Launcher.desktop;

import static ru.m210projects.Build.FileHandle.Compat.FilePath;
import static ru.m210projects.Build.FileHandle.Compat.FileUserdir;
import static ru.m210projects.Build.OnSceenDisplay.Console.OSDTEXT_RED;
import static ru.m210projects.Build.Render.VideoMode.setFullscreen;

import java.io.File;
import java.io.FileInputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.List;
import java.util.zip.CRC32;

import javax.sound.midi.MidiDevice;
import javax.swing.UIManager;

import com.badlogic.gdx.Files.FileType;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;

import ru.m210projects.Build.Audio.BuildAudio;
import ru.m210projects.Build.Audio.BuildAudio.Driver;
import ru.m210projects.Build.OnSceenDisplay.Console;
import ru.m210projects.Build.Pattern.BuildConfig;
import ru.m210projects.Build.desktop.BuildApplicationImpl;
import ru.m210projects.Build.desktop.DesktopMessage;
import ru.m210projects.Build.desktop.audio.ALSoundDrv;
import ru.m210projects.Build.desktop.audio.GdxAL;
import ru.m210projects.Build.desktop.audio.LwjglAL;
import ru.m210projects.Build.desktop.audio.midi.MidiMusicModule;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;
import ru.m210projects.Launcher.desktop.GameEntries.ResFile;

public class Frame {
	
	private String currentPath;
	private int currentEntry;
	private BuildConfig currentConfig;
	
	private int midiDevice;
	private HashMap <Integer, String> midiMap;
	
	private JLauncher frame;

	public Frame(GameEntry... entry) {
		if(checkPortable(entry)) 
			return;

		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {}
		
		frame = new JLauncher("BuildGdx", entry);
		frame.start();
		
		if(currentEntry != -1)
			frame.showEntry(currentEntry);
	}
	
	private boolean checkPortable(GameEntry... entry)
	{
		currentPath = getDirPath();

		// search game in current directory
		if (isWritable(currentPath)) { // if can't write to current directory, then can't use game in portable mode
			HashMap<String, File> files = getFileList(currentPath);
			
			currentEntry = -1;
			for (int i = 0; i < entry.length; i++) {
				if (checkResources(files, entry[i])) {
					currentEntry = i;
					break;
				}
			}
		}

		if(currentEntry != -1) {
			currentConfig = entry[currentEntry].buildConfig(currentPath);
			FilePath = FileUserdir = currentPath; 
			if(currentConfig.path == null)
				currentConfig.path = currentPath;
			if(!currentConfig.startup)
			{
				launchPort(entry[currentEntry], currentConfig);  //start game without launcher
				return true;
			}
		} 
		
		return false;
	}
	
	private void launchPort(GameEntry entry, BuildConfig cfg)
	{
		LwjglApplicationConfiguration lwjglConfig = new LwjglApplicationConfiguration();
		lwjglConfig.fullscreen = setFullscreen(cfg.ScreenWidth, cfg.ScreenHeight, cfg.fullscreen == 1);
		lwjglConfig.width = (cfg.ScreenWidth);
		lwjglConfig.height = (cfg.ScreenHeight);
		lwjglConfig.resizable = false;
		lwjglConfig.depth = 32; //z-buffer

		lwjglConfig.backgroundFPS = cfg.fpslimit;
		lwjglConfig.foregroundFPS = cfg.fpslimit;
		lwjglConfig.vSyncEnabled = cfg.gVSync;
		
		String icons[] = entry.getIcons();
		for(int i = 0; i < icons.length; i++)
			lwjglConfig.addIcon(icons[i], FileType.Internal);
		
		initMidiDevice(cfg);
		try {
			BuildAudio.registerDriver(Driver.Sound, new ALSoundDrv(new LwjglAL(), "OpenAL 1.15.1"));
			BuildAudio.registerDriver(Driver.Sound, new ALSoundDrv(new GdxAL(), "OpenAL 1.18.1"));
		}
		catch (Throwable e) {
			e.printStackTrace();
			Console.Println("Unable to initialize OpenAL! - " + e.getLocalizedMessage(), OSDTEXT_RED);
		}
		BuildAudio.registerDriver(Driver.Music, new MidiMusicModule(midiDevice, null));

		new BuildApplicationImpl(entry.getGame(cfg), new DesktopMessage(entry.getIcon32(), cfg), lwjglConfig);	
	}

	private boolean checkResources(HashMap<String, File> files, GameEntry entry) {
		ResFile[] resources = entry.getResourceFiles();
		for (int i = 0; i < resources.length; i++) {
			if (files.get(resources[i].name) == null)
				return false;
		}

		return true;
	}

	private void initMidiDevice(BuildConfig cfg)
	{
		midiDevice = -1;
		int defGervill = -1;
		byte[] namedata = new byte[64];
		if(midiMap == null) {
			List<MidiDevice> devices = MidiMusicModule.getDevices();
			midiMap = new HashMap<Integer, String>();

//			if(midiDeviceList != null) midiDeviceList.addItem("None");
			for(int i = 0; i < devices.size(); i++) {
				String name = devices.get(i).getDeviceInfo().getName();
				//Cyrillic convert
				for(int c = 0; c < name.length(); c++) 
					namedata[c] = (byte) name.codePointAt(c);
				name = new String(namedata, 0, name.length()).trim();

				
//				if(midiDeviceList != null) midiDeviceList.addItem(name);
				if(name.equalsIgnoreCase("Gervill"))
					defGervill = i;
				midiMap.put(i, name);
			} 
		}
		
		for(Integer key : midiMap.keySet()){
			if(midiMap.get(key).equals(cfg.midiSynth))
				midiDevice = key;
		}
		
		if(midiDevice == -1 && defGervill != -1)
		{
			midiDevice = defGervill;
			cfg.midiSynth = midiMap.get(midiDevice);
			cfg.middrv = 1;
		}
	}
	
	private long getChecksum(File file) {
		try {
			FileInputStream inputStream = new FileInputStream(file);
			FileChannel fileChannel = inputStream.getChannel();
			MappedByteBuffer buffer = fileChannel.map(FileChannel.MapMode.READ_ONLY, 0, fileChannel.size());
	
			CRC32 crc = new CRC32();
			crc.update(buffer);
	
			inputStream.close();
			return crc.getValue();
		} catch (Exception e) {}
		
		return 0;
	}

	private HashMap<String, File> getFileList(String path) {
		File directory = new File(path);

		File[] fList = directory.listFiles();
		if (fList == null)
			return null;

		HashMap<String, File> filesMap = new HashMap<String, File>();
		for (File file : fList)
			filesMap.put(file.getName().toLowerCase(), file);

		return filesMap;
	}

	private String getDirPath() {
		String path = System.getProperty("user.dir") + File.separator;
		String OS = System.getProperty("os.name");
		if ((OS.indexOf("nix") >= 0 || OS.indexOf("nux") >= 0 || OS.indexOf("aix") > 0)) {
			String parent = System.getProperty("java.class.path");
			if (parent != null)
				path = new File(parent).getAbsolutePath() + File.separator;
		}

		return path;
	}

	private boolean isWritable(String path) {
		File f = new File(path + "tmp_check.write");
		if (f.exists())
			return f.delete();
		try {
			if (f.createNewFile())
				return f.delete();
		} catch (Exception e) {
		}
		return false;
	}
}
