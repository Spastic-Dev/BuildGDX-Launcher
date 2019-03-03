//This file is part of BuildGDX.
//Copyright (C) 2017-2018  Alexander Makarov-[M210] (m210-2007@mail.ru)
//
//BuildGDX is free software: you can redistribute it and/or modify
//it under the terms of the GNU General Public License as published by
//the Free Software Foundation, either version 3 of the License, or
//(at your option) any later version.
//
//BuildGDX is distributed in the hope that it will be useful,
//but WITHOUT ANY WARRANTY; without even the implied warranty of
//MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
//GNU General Public License for more details.
//
//You should have received a copy of the GNU General Public License
//along with BuildGDX.  If not, see <http://www.gnu.org/licenses/>.

package ru.m210projects.Launcher.desktop;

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
import ru.m210projects.Launcher.desktop.GameEntries.TekwarEntry;

public class Main {
	
	private static Frame fr;
	private static int midiDevice;
	private static HashMap <Integer, String> midiMap;

	public static void main(String[] args) {
		fr = new Frame(new TekwarEntry() {
			@Override
			public void startGame() {
				launchPort(this);
			}
		});
	} 
	
	private static long getChecksum(File file) {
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
	
	public static void launchPort(GameEntry entry)
	{
		LwjglApplicationConfiguration lwjglConfig = new LwjglApplicationConfiguration();
		BuildConfig cfg = entry.getConfig();
	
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

		new BuildApplicationImpl(entry.getGame(), new DesktopMessage(entry.getIcon32(), cfg), lwjglConfig);	
		
		fr.dispose();
	}
	
	private static void initMidiDevice(BuildConfig cfg)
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
	
}
