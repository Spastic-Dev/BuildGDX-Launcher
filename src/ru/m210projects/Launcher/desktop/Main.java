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
import java.util.zip.CRC32;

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
	public static void main(String[] args) {
		fr = new Frame(new TekwarEntry() {
			@Override
			public void startGame() {
				launchPort(this);
			}
		});
	} 
	
	//Always show at startup с непортабле режимом - выключить
	//SoundFont init portable mode
	//Сделать Check update 
	//Сделать borderless
	//Сделать проверку на demo или полный
	//Версию BuildGdx и иконку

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
		
		final String apptitle = entry.appname + " " + entry.sversion;
		
		if(cfg.checkVersion)
		{
//			String newver = checkVersion("buildgdx.ver", appversion);
//			if(newver != null)
//				apptitle += " (new BuildGdx" + newver + ")";
		}
		
		lwjglConfig.title = apptitle;
		
		String icons[] = entry.getIcons();
		for(int i = 0; i < icons.length; i++)
			lwjglConfig.addIcon(icons[i], FileType.Internal);

		try {
			BuildAudio.registerDriver(Driver.Sound, new ALSoundDrv(new LwjglAL(), "OpenAL 1.15.1"));
			BuildAudio.registerDriver(Driver.Sound, new ALSoundDrv(new GdxAL(), "OpenAL 1.18.1"));
		}
		catch (Throwable e) {
			e.printStackTrace();
			Console.Println("Unable to initialize OpenAL! - " + e.getLocalizedMessage(), OSDTEXT_RED);
		}
		
		BuildAudio.registerDriver(Driver.Music, new MidiMusicModule(cfg.midiSynth - 1, cfg.soundBank));

		new BuildApplicationImpl(entry.getGame(), new DesktopMessage(entry.getIcon32(), cfg), lwjglConfig);	
		
		if(fr != null)
			fr.dispose();
	}
}
