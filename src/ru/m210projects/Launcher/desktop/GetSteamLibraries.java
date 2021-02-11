package ru.m210projects.Launcher.desktop;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

import ru.m210projects.Build.Architecture.BuildApplication.Platform;

public class GetSteamLibraries {

	public static ArrayList<String> steamLibraries;

	private static String getSteamFolder(Platform platform) {
		String steamInstall = null;
		if (platform == Platform.Linux) {
			steamInstall = System.getProperty("user.home") + File.separator + ".steam" + File.separator + "steam";
			steamInstall = (steamInstall + File.separator + "steamapps" + File.separator);
		} else {
			steamInstall = WinReg.getRegKey("HKCU\\Software\\Valve\\Steam", "SteamPath");
			if (steamInstall != null) {
				steamInstall = (steamInstall + File.separator + "steamapps" + File.separator).replace("/",
						File.separator);
			}
		}
		File folder = new File(steamInstall);
		if (!folder.exists())
			return null;
		return steamInstall;
	}

	public static void getSteamLibraries(Platform platform) {
		String steamInstall = getSteamFolder(platform);
		if (steamInstall != null) {
			System.out.println("Found Steam folder");

			steamLibraries = new ArrayList<String>();
			steamLibraries.add(steamInstall);

			String pathToVdf = steamLibraries.get(0) + "libraryfolders.vdf";
			Scanner input = null;
			try {
				input = new Scanner(new File(pathToVdf));
				while (input.hasNextLine()) {
					String message = input.nextLine();
					if (message.startsWith("\t\"") && Character.isDigit(message.charAt(2))) {
						String[] sentences = message.split("\t");
						for (String s : sentences) {
							if (s.startsWith("\"") && !Character.isDigit(s.charAt(1))) {
								s = s.replace("\"", "");
								s = s.replace("\\\\", "\\");
								s = s + "\\steamapps\\";
								steamLibraries.add(s);
							}
						}
					}
				}
				input.close();
			} catch (Exception e) {
				e.printStackTrace();
				return;
			}

			// for ( int i = 0; i < steamLibraries.size(); i++ ) {
			// System.out.println (steamLibraries.get(i));
			// }

		} else {
			System.out.println("Steam folder not found");
		}

	}

}
