//This file is part of BuildGDX.
//Copyright (C) 2017-2021  Alexander Makarov-[M210] (m210-2007@mail.ru)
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
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import ru.m210projects.Build.Architecture.Platform;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;

public class GameServices {

	public static class GameLabel {
		public String label;
		public Path path;

		public GameLabel(String label, Path path) {
			this.label = label;
			this.path = path;
		}
	}

	private ArrayList<String> steamLibraries;
	private ArrayList<String> gogLibraries;
	private final HashMap<GameEntry, String[]> steamGamePaths = new HashMap<GameEntry, String[]>();
	private final HashMap<GameEntry, String[]> gogGamePaths = new HashMap<GameEntry, String[]>();
	private final HashMap<GameEntry, String[]> otherGamePaths = new HashMap<GameEntry, String[]>();

	private final ArrayList<GameLabel> result = new ArrayList<GameLabel>();
	private final Platform platform;

	public enum Service {
		SERVICE, GOG, OTHER
	}

	public GameServices(Platform platform) {
		getSteamLibraries(platform);
		getGOGLibraries(platform);

		this.platform = platform;
	}

	private String getSteamFolder(Platform platform) {
		String steamInstall;
		switch (platform) {
		case Linux:
			steamInstall = System.getProperty("user.home") + File.separator + ".steam" + File.separator + "steam";
			steamInstall = (steamInstall + File.separator + "steamapps" + File.separator);
			break;
		case Windows:
			steamInstall = WinReg.getRegValue("HKCU\\Software\\Valve\\Steam", "SteamPath");
			if (steamInstall != null) {
				steamInstall = (steamInstall + File.separator + "steamapps" + File.separator).replace("/",
						File.separator);
			}
			break;
		default:
			return null;
		}

		if (steamInstall != null) {
			File folder = new File(steamInstall);
			if (!folder.exists()) {
				return null;
			}
		}
		return steamInstall;
	}

	private void getSteamLibraries(Platform platform) {
		String steamInstall = getSteamFolder(platform);
		if (steamInstall != null) {
			System.out.println("Found Steam folder");

			steamLibraries = new ArrayList<>();
			steamLibraries.add(steamInstall + "common" + File.separator);
			System.out.println(steamLibraries.get(0));

			String pathToVdf = steamInstall + "libraryfolders.vdf";
			Scanner input;
			try {
				input = new Scanner(new File(pathToVdf));
				String message = input.nextLine();
				if (message.equals("\"LibraryFolders\"")) {
					while (input.hasNextLine()) {
						message = input.nextLine();
						if (message.startsWith("\t\"") && Character.isDigit(message.charAt(2))) {
							String[] sentences = message.split("\t");
							String s = sentences[sentences.length-1];
							s = s.replace("\"", "");
							s = s.replace("\\\\", File.separator);
							s = s + File.separator + "steamapps" + File.separator + "common" + File.separator;
							steamLibraries.add(s);
							System.out.println(s);
						}
					}
				 }
				else if (message.equals("\"libraryfolders\"")) {
					while (input.hasNextLine()) {
						message = input.nextLine();
						if (message.startsWith("\t\t\"path\"")) {
							String[] sentences = message.split("\t");
							String s = sentences[sentences.length-1];
							s = s.replace("\"", "");
							s = s.replace("\\\\", File.separator);
							s = s + File.separator + "steamapps" + File.separator + "common" + File.separator;
							steamLibraries.add(s);
							System.out.println(s);
						}
					}
				 }
				input.close();
			} catch (Exception e) {
				e.printStackTrace();
				return;
			}
		} else {
			System.out.println("Steam folder not found");
		}
	}

	private void getGOGLibraries(Platform platform) {
		switch (platform) {
		case Linux:
			break;
		case Windows:
			String[] gogpaths = { "HKLM\\Software\\WOW6432Node\\GOG.com", "HKLM\\Software\\GOG.com" };
			for (String path : gogpaths) {
				if (WinReg.getRegValue(path, "") != null) {
					if (gogLibraries == null) {
						gogLibraries = new ArrayList<String>();
					}
					gogLibraries.add(path);
				}
			}
			break;
		default:
			return;
		}

		if (gogLibraries != null) {
			System.out.println("Found GOG folder");
		}
	}

	public void registerGame(Service service, GameEntry entry, String... path) {
		if (service == Service.SERVICE) {
			steamGamePaths.put(entry, path);
		} else if (service == Service.GOG) {
			gogGamePaths.put(entry, path);
		} else if (service == Service.OTHER) {
			otherGamePaths.put(entry, path);
		}
	}

	public ArrayList<GameLabel> getPaths(GameEntry entry) {
		result.clear();

		if (steamLibraries != null && !steamLibraries.isEmpty()) {
			String[] paths = steamGamePaths.get(entry);
			if (paths != null) {
				for (int i = 0; i < steamLibraries.size(); i++) {
					for (String s : paths) {
						int index = s.indexOf(":\\");
						String label = s.substring(0, index);
						Path path = Paths.get(steamLibraries.get(i) + s.substring(index + 2).trim());
						if (Files.exists(path)) {
							result.add(new GameLabel(label, path));
						}
					}
				}
			}
		}

		if (gogLibraries != null && !gogGamePaths.isEmpty()) {
			String[] paths = gogGamePaths.get(entry);
			if (paths != null) {
				for (int i = 0; i < gogLibraries.size(); i++) {
					for (String s : paths) {
						int index = s.indexOf(":\\");
						String label = s.substring(0, index);
						String path = s.substring(index + 2).trim();

						if (platform == Platform.Windows) {
							String pathToGame = (WinReg.getRegValue(gogLibraries.get(i) + "\\" + path, "path"));
							if (pathToGame != null && new File(pathToGame).exists()) {
								result.add(new GameLabel(label, Paths.get(pathToGame)));
							}
						}
					}
				}
			}
		}

		if (!otherGamePaths.isEmpty()) {
			String[] paths = otherGamePaths.get(entry);
			if (paths != null) {
				for (String s : paths) {
					int index = s.indexOf(":\\");
					String label = s.substring(0, index);
					String path = s.substring(index + 2).trim();

					if (platform == Platform.Windows) {
						String regKey = ""; // [Antology]
						if(label.equals("[Zoom]")) {
							regKey = "InstallLocation";
						}
						String pathToGame = (WinReg.getRegValue(path, regKey));
						if (pathToGame != null && new File(pathToGame).exists()) {
							result.add(new GameLabel(label, Paths.get(pathToGame)));
						}
					}
				}
			}
		}

		return result;
	}
}
