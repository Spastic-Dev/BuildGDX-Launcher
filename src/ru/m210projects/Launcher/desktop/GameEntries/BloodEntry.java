package ru.m210projects.Launcher.desktop.GameEntries;

import static ru.m210projects.Launcher.desktop.Main.headerPath;
import static ru.m210projects.Launcher.desktop.Main.iconPath;

import java.net.URL;

import ru.m210projects.Blood.Config;
import ru.m210projects.Blood.Main;
import ru.m210projects.Build.Pattern.BuildConfig;
import ru.m210projects.Build.Pattern.BuildGame;

public abstract class BloodEntry extends GameEntry {

	public BloodEntry() {
		super("BloodGDX", Main.sversion);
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

	@Override
	public BuildConfig buildConfig(String path) {
		return (currentConfig = new Config(path, appname + ".ini"));
	}

	@Override
	public BuildGame getGame(String[] args) {
		return new Main(getConfig(), appname, sversion, true);
	}
}
