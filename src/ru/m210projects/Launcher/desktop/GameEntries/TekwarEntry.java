package ru.m210projects.Launcher.desktop.GameEntries;

import java.io.File;
import java.net.URL;
import java.util.HashMap;

import static ru.m210projects.Build.FileHandle.Compat.FileUserdir;
import static ru.m210projects.Build.FileHandle.Compat.toLowerCase;

import ru.m210projects.Build.OnSceenDisplay.Console;
import ru.m210projects.Build.Pattern.BuildConfig;
import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Tekwar.Config;
import ru.m210projects.Tekwar.Main;

public abstract class TekwarEntry extends GameEntry {

	public boolean release = true;
	
	public boolean isDemo = false;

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
	
	public ResFile[] getDemoResource() {
		ResFile[] resources = { 
			new ResFile("city.map"), 
			new ResFile("tiles000.art"),
			new ResFile("tables.dat"), 
			new ResFile("palette.dat"), 
			new ResFile("songs"),
			new ResFile("sounds") 
		};
		return resources;
	}

	@Override
	public boolean checkResources(String path) {
		File directory = new File(path);
		
		File[] fList = directory.listFiles();
		if(fList == null)
			return false;
		
		HashMap<String, File> filesMap = new HashMap<String, File>();
		for (File file : fList) 
			filesMap.put(toLowerCase(file.getName()), file);
		
		ResFile[] resources = getResourceFiles();
		
		isDemo = false;
		boolean found = true;
		for (int i = 0; i < resources.length; i++) {
			if (filesMap.get(resources[i].name) == null) {
				found = false;
				break;
			}
		}
		
		if(found) return true;

		isDemo = found = true;
		resources = getDemoResource();
		for (int i = 0; i < resources.length; i++) {
			if(resources[i].name.equals("SOUNDS") && filesMap.get(resources[i].name).length() != 2138112) {
				found = false;
				break;
			}
			
			if (filesMap.get(resources[i].name) == null) {
				found = false;
				break;
			}
		}

		return found;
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
		if(isDemo)
			Console.Println("Demo version detected");
		
		return new Main(getConfig(), appname, sversion, release, isDemo);
	}
}
