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

package ru.m210projects.Launcher.desktop.GameEntries;

import static ru.m210projects.Build.Strhandler.toLowerCase;
import static ru.m210projects.Launcher.desktop.Main.*;
import static ru.m210projects.Launcher.desktop.Main.iconPath;

import java.io.File;
import java.net.URL;
import java.nio.file.Path;
import java.util.HashMap;

import ru.m210projects.Blood.Main;
import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.CheckFiles;
import ru.m210projects.Launcher.desktop.newlauncher.enums.Game;

public abstract class BloodEntry extends GameEntry {

	public boolean isDemo = false;
	
	public BloodEntry() {
		super("BloodGDX", appversion);
	}

	@Override
	public Game getGameName() {
		return Game.BLOOD;
	}

	@Override
	public URL getLogo() {
        return this.getClass().getResource("/" +headerPath + "/headerblood.png");
	}
	
	@Override
	public URL getIcon16() {
		return this.getClass().getResource("/" +iconPath + "/Blood/blood16.png");
	}

	@Override
	public String[] getIcons() {
		String icons[] = {
			iconPath + "/Blood/blood16.png",
			iconPath + "/Blood/blood32.png",
			iconPath + "/Blood/blood128.png",
		};
		
		return icons;
	}

	@Override
	public String getResourceName() {
		return "Blood";
	}

	@Override
	public ResFile[] getResourceFiles() {
		ResFile[] resources = { 	
			new ResFile("blood.ini"), 
			new ResFile("blood.rff"),
			new ResFile("sounds.rff"), 
			new ResFile("tiles000.art"), 
			new ResFile("tables.dat"),
			new ResFile("surface.dat") 
		};
		return resources;
	}
	
	public ResFile[] getDemoResource() {
		ResFile[] resources = { 
			new ResFile("blood.ini"), 
			new ResFile("blood.rff"),
			new ResFile("sounds.rff"), 
			new ResFile("share000.art"), 
			new ResFile("tables.dat"),
			new ResFile("surface.dat") 
		};
		return resources;
	}
	
	@Override
	public CheckFiles checkResources(Path path, boolean errorMessage) {
		File directory = path.toFile();
		
		File[] fList = directory.listFiles();
		if(fList == null) {
			return new CheckFiles(false, null);
		}
		
		HashMap<String, File> filesMap = new HashMap<String, File>();
		for (File file : fList) {
			filesMap.put(toLowerCase(file.getName()), file);
		}
		
		String missingFiles = "<html>";
		
		isDemo = false;
		boolean found = true;
		ResFile[] resources = getResourceFiles();
        for (ResFile resource : resources) {
            if (filesMap.get(resource.name) == null) {
                found = false;
                if (errorMessage) {
                    System.out.println(appname + " error: " + resource.name + " is missing!");
                }
                missingFiles = missingFiles + resource.name.toUpperCase() + " is missing<br>";
            }
        }
		if(found) {
			return new CheckFiles(true, null);
		}
		
		if(errorMessage) {
			System.out.println(appname + ": trying to find demo version");
		}
		isDemo = found = true;
		resources = getDemoResource();
		for (int i = 0; i < resources.length; i++ ) {
			if (filesMap.get(resources[i].name) == null) {
				found = false;
				if(errorMessage) {
					System.out.println(appname + " error: " + resources[i].name + " is missing!");
				}
			}
			
		}
		if(found) {
			return new CheckFiles(true, null);
		} else {
			return new CheckFiles(false, missingFiles + "</html>");
		}
	}

	@Override
	public BuildConfig buildConfig(Path path) {
		return (currentConfig = new ru.m210projects.Blood.Config(path, appname + ".ini"));
	}

	@Override
	public BuildGame getGame(String[] args) {
		if(isDemo)
			System.out.println("Demo version detected");
		return new Main(getConfig(), appname, sversion, isDemo);
	}
}
