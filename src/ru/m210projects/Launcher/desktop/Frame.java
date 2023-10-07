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

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.UIManager;

import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;

public class Frame {

	public boolean forcePortable = false;

	private int currentEntry;
	private JLauncher frame;

	public Frame(Path path, boolean showSettings, GameEntry... entry) throws IOException {
		if(checkPortable(path, showSettings, entry)) {
			return;
		}

		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			//UIManager.setLookAndFeel( new FlatDarkLaf() );
		} catch (Throwable e) {}

		frame = new JLauncher("BuildGDX " + Main.appversion, currentEntry, entry);
		frame.start();

		if(currentEntry != -1) {
			frame.showEntry(entry[currentEntry]);
		}
	}

	public void dispose()
	{
		if(frame != null) {
			frame.dispose();
		}
	}

	public JLauncher getFrame()
	{
		return frame;
	}

	private boolean checkPortable(Path path, boolean showSettings, GameEntry... entry)
	{
		Path currentPath = (path != null) ? path : GameEntry.getDirPath();
		currentEntry = -1;

		// search game in current directory
		if (checkPortablePath(currentPath)) { // if can't write to current directory, then can't use game in portable mode
			for (int i = 0; i < entry.length; i++) {
				if (entry[i].checkResources(currentPath, false).getValue()) {
					currentEntry = i;
					break;
				}
			}
		}

		if(currentEntry != -1) {
			BuildConfig currentConfig = entry[currentEntry].buildConfig(currentPath);
			currentConfig.gamePath = currentPath;

			if(!currentConfig.startup || (path != null && !showSettings))
			{
				entry[currentEntry].startGame(currentPath);
				return true;
			}
		}

		return false;
	}

//	private boolean checkResources(HashMap<String, File> files, GameEntry entry) {
//		ResFile[] resources = entry.getResourceFiles();
//		for (int i = 0; i < resources.length; i++) {
//			if (files.get(resources[i].name) == null)
//				return false;
//		}
//
//		return true;
//	}
//
//	private HashMap<String, File> getFileList(String path) {
//		File directory = new File(path);
//
//		File[] fList = directory.listFiles();
//		if (fList == null)
//			return null;
//
//		HashMap<String, File> filesMap = new HashMap<String, File>();
//		for (File file : fList)
//			filesMap.put(file.getName().toLowerCase(), file);
//
//		return filesMap;
//	}

	private boolean checkPortablePath(Path path) {
		File directory = path.toFile();
		File[] fList = directory.listFiles();
		if (fList != null) {
			for (File file : fList) {
				if(file.getName().equalsIgnoreCase("portable")) {
					forcePortable = true;
				}
				return true;
			}
		}

		// Files.isWritable(path.resolve("tmp_check.write"));

		File f = path.resolve("tmp_check.write").toFile();
		if (f.exists()) {
			return f.delete();
		}
		try {
			if (f.createNewFile()) {
				return f.delete();
			}
		} catch (Exception e) {
		}
		return false;
	}
}