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

import static ru.m210projects.Build.FileHandle.Compat.FilePath;
import static ru.m210projects.Build.FileHandle.Compat.FileUserdir;

import java.io.File;
import java.util.HashMap;
import javax.swing.UIManager;
import ru.m210projects.Build.Pattern.BuildConfig;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;
import ru.m210projects.Launcher.desktop.GameEntries.ResFile;

public class Frame {
	
	private int currentEntry;
	private JLauncher frame;

	public Frame(GameEntry... entry) {
		if(checkPortable(entry)) 
			return;

		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {}
		
		frame = new JLauncher("BuildGDX " + Main.appversion, currentEntry, entry);
		frame.start();
		
		if(currentEntry != -1) 
			frame.showEntry(currentEntry);
	}
	
	public void dispose()
	{
		if(frame != null)
			frame.dispose();
	}
	
	public JLauncher getFrame()
	{
		return frame;
	}
	
	private boolean checkPortable(GameEntry... entry)
	{
		String currentPath = getDirPath();
		currentEntry = -1;
		
		// search game in current directory
		if (isWritable(currentPath)) { // if can't write to current directory, then can't use game in portable mode
			HashMap<String, File> files = getFileList(currentPath);
			for (int i = 0; i < entry.length; i++) {
				if (checkResources(files, entry[i])) {
					currentEntry = i;
					break;
				}
			}
		}

		if(currentEntry != -1) {
			BuildConfig currentConfig = entry[currentEntry].buildConfig(currentPath);
			FilePath = FileUserdir = currentPath; 
			currentConfig.path = currentPath;
			
			if(!currentConfig.startup)
			{
				entry[currentEntry].startGame();
				return true;
			}
		} 
		
		FilePath = currentPath;
		
		return false;
	}
	
	private boolean checkResources(HashMap<String, File> files, GameEntry entry) {
		ResFile[] resources = entry.getResourceFiles();
		for (int i = 0; i < resources.length; i++) {
			if (files.get(resources[i].name) == null)
				return false;
		}

		return true;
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
