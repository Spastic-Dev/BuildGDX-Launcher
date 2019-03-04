package ru.m210projects.Launcher.desktop.GameEntries;

import java.net.URL;

import static ru.m210projects.Build.FileHandle.Compat.FileUserdir;

import ru.m210projects.Build.Pattern.BuildConfig;
import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Tekwar.Config;
import ru.m210projects.Tekwar.Main;

public abstract class TekwarEntry extends GameEntry {

	public boolean release = true;

	public TekwarEntry() {
		super("TekwarGDX", "v0.752");
	}

	@Override
	public URL getLogo() {
		return this.getClass().getResource("/icons/title.png");
	}
	
	@Override
	public URL getIcon16() {
		return this.getClass().getResource("/icons/tekwar16.png");
	}

	@Override
	public URL getIcon32() {
		return this.getClass().getResource("/icons/tekwar32.png");
	}

	@Override
	public URL getIcon64() {
		return this.getClass().getResource("/icons/tekwar64.png");
	}
	
	@Override
	public String[] getIcons() {
		String icons[] = {
			"icons/tekwar16.png",
			"icons/tekwar32.png",
			"icons/tekwar64.png",
			"icons/tekwar128.png",
			"icons/tekwar256.png",
		};
		
		return icons;
	}

	@Override
	public String getResourceName() {
		return "Tekwar";
	}

	@Override
	public ResFile[] getResourceFiles() {
		ResFile[] resources = { 
			new ResFile("smkmm.smk"), 
			new ResFile("tiles000.art"),
			new ResFile("tables.dat"), 
			new ResFile("palette.dat"), 
			new ResFile("songs"),
			new ResFile("sounds") 
		};
		return resources;
	}

	@Override
	public BuildConfig buildConfig(String path) {
		return (currentConfig = new Config(path, appname + ".ini"));
	}
	
	@Override
	public BuildConfig getConfig()
	{
		if(currentConfig == null) {
			buildConfig(FileUserdir = getHomePath());
		}
		
		return currentConfig;
	}

	@Override
	public BuildGame getGame() {
		return new Main(getConfig(), appname, sversion, release);
	}
}
