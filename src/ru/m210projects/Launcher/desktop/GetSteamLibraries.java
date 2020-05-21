package ru.m210projects.Launcher.desktop;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class GetSteamLibraries {
	
	public static ArrayList<String> steamLibraries;

	public static void getSteamLibraries() {
		
		String steamInstall = WinReg.getRegKey("HKCU\\Software\\Valve\\Steam","SteamPath");
		
		if (steamInstall != null) {
			System.out.println("Found Steam folder");
		steamInstall = (steamInstall + "\\steamapps\\").replace("/", "\\");

		steamLibraries = new ArrayList<String>();
		steamLibraries.add(steamInstall);

		String pathToVdf = steamLibraries.get(0) + "libraryfolders.vdf\\";

		Scanner input = null;
		try {
			input = new Scanner(new File(pathToVdf));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

		while (input.hasNextLine()) {
			String message = input.nextLine();
			if (message.startsWith("\t\"") && Character.isDigit(message.charAt(2))) {
				String[] sentences = message.split("\t");
				for (String s : sentences) {
					if ( s.startsWith("\"") && !Character.isDigit(s.charAt(1)) ) {
						s = s.replace("\"", "");
						s = s.replace("\\\\", "\\");
						s = s + "\\steamapps\\";
						steamLibraries.add(s);
					}
				}
			}
		}

			//for ( int i = 0; i < steamLibraries.size(); i++ ) {
			//	System.out.println (steamLibraries.get(i));
			//}

		}
		
		else { System.out.println("Steam folder not found"); }		
		
	}
	
}
