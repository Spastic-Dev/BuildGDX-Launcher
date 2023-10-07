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

import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.CheckFiles;
import ru.m210projects.Launcher.desktop.newlauncher.enums.Game;

import java.io.File;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;

import static ru.m210projects.Build.Strhandler.toLowerCase;

public abstract class GameEntry {

    public final String appname;
    public final String sversion;

    protected BuildConfig currentConfig;
    protected Path homePath;

    protected static Path currentPath;

    public GameEntry(String appname, String sversion) {
        this.appname = appname;
        this.sversion = sversion;
    }

    public abstract URL getLogo();

    public abstract URL getIcon16();

    public abstract String getResourceName();

    public abstract ResFile[] getResourceFiles();

    public abstract String[] getIcons();

    public static Path getDirPath() {
        if (currentPath != null) {
            return currentPath;
        }

        currentPath = Paths.get(System.getProperty("user.dir"));
        String OS = System.getProperty("os.name");
        if ((OS.contains("nix") || OS.contains("nux") || (OS.indexOf("aix") > 0))) {
            String parent = System.getProperty("java.class.path");
            if (parent != null) {
                currentPath = Paths.get(parent).toAbsolutePath();
            }
        }

        return currentPath;
    }

    public Path getHomePath() {
        if (homePath != null) {
            return homePath;
        }

        homePath = Paths.get(System.getProperty("user.home"), "M210Projects", appname);
        File f = homePath.toFile();
        if (!f.exists() && !f.mkdirs() && !f.isDirectory()) {
            System.out.println("Can't create path \"" + homePath + '"');
        }

        return homePath;
    }

    public CheckFiles checkResources(Path path, boolean errorMessage) {
        File directory = path.toFile();

        File[] fList = directory.listFiles();
        if (fList == null) {
            return new CheckFiles(false, null);
        }

        HashMap<String, File> filesMap = new HashMap<String, File>();
        for (File file : fList) {
            filesMap.put(toLowerCase(file.getName()), file);
        }

		/*ResFile[] resources = getResourceFiles();
			for (int i = 0; i < resources.length; i++) {
				if (filesMap.get(resources[i].name) == null) {
					if(errorMessage) System.out.println(appname + " error: " + resources[i].name + " is missing!");
					return new CheckFiles(false,resources[i].name.toUpperCase() + " is missing");
				}
			}*/

        String missingFiles = "<html>";
        boolean filesFound = true;

        ResFile[] resources = getResourceFiles();
        for (int i = 0; i < resources.length; i++) {
            if (filesMap.get(resources[i].name) == null) {
                if (errorMessage) {
                    System.out.println(appname + " error: " + resources[i].name + " is missing!");
                }
                missingFiles = missingFiles + resources[i].name.toUpperCase() + " is missing<br>";
                filesFound = false;
            }
        }
        if (filesFound == false) {
            return new CheckFiles(false, missingFiles + "</html>");
        } else {
            return new CheckFiles(true, null);
        }
    }

    public BuildConfig getConfig() {
        if (currentConfig == null) {
            buildConfig(getHomePath());
        }
        return currentConfig;
    }

    public void setConfig(BuildConfig cfg) {
        currentConfig = cfg;
    }

    public String getName() {
        return getResourceName();
    }

    public abstract BuildConfig buildConfig(Path path);

    public abstract BuildGame getGame(String[] args);

    public abstract void startGame(Path gamePath);

    public abstract Game getGameName();

}
