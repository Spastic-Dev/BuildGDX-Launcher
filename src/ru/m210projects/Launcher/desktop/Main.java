//This file is part of BuildGDX.
//Copyright (C) 2017-2019  Alexander Makarov-[M210] (m210-2007@mail.ru)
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
import static ru.m210projects.Build.OnSceenDisplay.Console.OSDTEXT_GOLD;
import static ru.m210projects.Build.Render.VideoMode.setFullscreen;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.zip.CRC32;

import javax.swing.JDialog;
import javax.swing.JOptionPane;

import com.badlogic.gdx.Files.FileType;

import ru.m210projects.Build.Architecture.BuildGdx;
import ru.m210projects.Build.Audio.BuildAudio;
import ru.m210projects.Build.Audio.BuildAudio.Driver;
import ru.m210projects.Build.FileHandle.Cache1D;
import ru.m210projects.Build.FileHandle.Compat;
import ru.m210projects.Build.OnSceenDisplay.Console;
import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Build.desktop.BuildApplicationConfiguration;
import ru.m210projects.Build.desktop.BuildApplicationImpl;
import ru.m210projects.Build.desktop.DesktopMessage;
import ru.m210projects.Build.desktop.audio.ALAudio;
import ru.m210projects.Build.desktop.audio.ALSoundDrv;
import ru.m210projects.Build.desktop.audio.GdxAL;
import ru.m210projects.Build.desktop.audio.LwjglAL;
import ru.m210projects.Build.desktop.audio.midi.MidiMusicModule;
import ru.m210projects.Launcher.desktop.GameEntries.BloodEntry;
import ru.m210projects.Launcher.desktop.GameEntries.DukeEntry;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;
import ru.m210projects.Launcher.desktop.GameEntries.Lot7PEntry;
import ru.m210projects.Launcher.desktop.GameEntries.PSlaveEntry;
import ru.m210projects.Launcher.desktop.GameEntries.RREntry;
import ru.m210projects.Launcher.desktop.GameEntries.SWEntry;
import ru.m210projects.Launcher.desktop.GameEntries.TekwarEntry;
import ru.m210projects.Launcher.desktop.GameEntries.WHEntry;

public class Main {

	public static String appversion = "v1.04";
	public static final String headerPath = "Headers";
	public static final String iconPath = "Games";
	
	public static Frame fr;
	public static void main(final String[] args) {
		fr = new Frame(
				new BloodEntry() {
					@Override
					public void startGame(String gamePath) {
						launchPort(args, gamePath, this);
					}
				},
				new DukeEntry() {
					@Override
					public void startGame(String gamePath) {
						launchPort(args, gamePath, this);
					}
				},
				new RREntry() {
					@Override
					public void startGame(String gamePath) {
						launchPort(args, gamePath, this);
					}
				},
				new TekwarEntry() {
					@Override
					public void startGame(String gamePath) {
						launchPort(args, gamePath, this);
					}
				},
				new WHEntry() {
					@Override
					public void startGame(String gamePath) {
						launchPort(args, gamePath, this);
					}
				},

				new SWEntry(),
				new Lot7PEntry(),
				new PSlaveEntry()
//				new WH2Entry() {
//					@Override
//					public void startGame(String gamePath) {
//						launchPort(args, gamePath, this);
//					}
//				}
			);
		
		if(fr.portableEmulatorPath != null)
			showMessage("Warning", "portableEmulatorPath is enabled!");
	}

	public static long getChecksum(File file) {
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
	
	private static void launchPort(String[] args, String gamePath, GameEntry entry)
	{
		BuildApplicationConfiguration lwjglConfig = new BuildApplicationConfiguration();
		BuildConfig cfg = entry.getConfig();
		
		BuildGdx.compat = new Compat(gamePath, cfg.cfgPath);
		BuildGdx.cache = new Cache1D(BuildGdx.compat);

		lwjglConfig.fullscreen = setFullscreen(cfg.ScreenWidth, cfg.ScreenHeight, cfg.fullscreen == 1);
		lwjglConfig.width = (cfg.ScreenWidth);
		lwjglConfig.height = (cfg.ScreenHeight);
		lwjglConfig.resizable = false;
		lwjglConfig.depth = 16; // z-buffer
		lwjglConfig.stencil = 8;

		lwjglConfig.backgroundFPS = cfg.fpslimit;
		lwjglConfig.foregroundFPS = cfg.fpslimit;
		lwjglConfig.vSyncEnabled = cfg.gVSync;
		lwjglConfig.borderless = cfg.borderless;
		
		String apptitle = entry.appname + " " + entry.sversion;
		String newver = null;
		if(cfg.checkVersion)
		{
			newver = checkVersion("buildgdx.ver", appversion);
			if(newver != null)
				apptitle += " (new BuildGdx " + newver + ")";
		}
		
		lwjglConfig.title = apptitle;
		String icons[] = entry.getIcons();
		for(int i = 0; i < icons.length; i++)
			lwjglConfig.addIcon(icons[i], FileType.Internal);

		BuildAudio.registerDriver(Driver.Sound, new ALSoundDrv(new ALSoundDrv.DriverCallback() {
			public ALAudio InitDriver() throws Throwable {
				return new LwjglAL();
			}
		}, "OpenAL 1.15.1"));
		
		BuildAudio.registerDriver(Driver.Sound, new ALSoundDrv(new ALSoundDrv.DriverCallback() {
			public ALAudio InitDriver() throws Throwable {
				return new GdxAL();
			}
		}, "OpenAL 1.18.1"));

		if(cfg.midiSynth < 0 || cfg.midiSynth >= MidiMusicModule.getDevices().size())
			cfg.midiSynth = 0;

		BuildAudio.registerDriver(Driver.Music, new MidiMusicModule(cfg.midiSynth, cfg.soundBank));
		
		DesktopMessage message = new DesktopMessage(entry.getIcon16(), newver != null);
		BuildGame game = entry.getGame(args);

		new BuildApplicationImpl(game, message, cfg.renderType, lwjglConfig);

		if(fr != null)
			fr.dispose();
	}
	
	public static String checkVersion(String filename, String version)
	{
		String newver = null;
		String verstd;
		try {
			verstd = getVersion(filename);
			int webver = Integer.parseInt(verstd);
			int appver = Integer.parseInt(version.replaceAll("[^0-9]", ""));

			if(webver > appver)
			{
				verstd = "v" + verstd.substring(0, 1) + "." + verstd.substring(1, verstd.length());
				newver = verstd;
			}
		} catch (Exception e) {}
	
		if(newver != null) {
			showMessage("Please update!", "New version available: " + newver + "\r\n" + getChangelog());
		} else Console.Println("You are using the latest version");
		
		return newver;
	}
	
	private static String getVersion(String filename) throws Exception
	{
		URL version = new URL("http://m210.ucoz.ru/Files/" + filename);
        BufferedReader in = new BufferedReader(new InputStreamReader(version.openStream()));
        String inputLine = in.readLine();
        in.close();
		return inputLine;
	}
	
	private static String getChangelog()
	{
		String msg = "";
		try {
			URL version = new URL("http://m210.ucoz.ru/Files/changelog.gdx");
			BufferedReader in = new BufferedReader(new InputStreamReader(version.openStream()));
			
			String inputLine;
			while((inputLine = in.readLine())!= null)
				msg += inputLine + "\r\n";
	        in.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}
	
	private static void showMessage(String header, String message)
	{
		JOptionPane frame = new JOptionPane();
		frame.setMessage(message);
		frame.setMessageType(JOptionPane.INFORMATION_MESSAGE);
		JDialog dlog = frame.createDialog(null, header);
		frame.setBackground(dlog.getBackground());
		dlog.setAlwaysOnTop(true);
		dlog.setVisible(true);
		
		Console.Println(message, OSDTEXT_GOLD);
	}
}
