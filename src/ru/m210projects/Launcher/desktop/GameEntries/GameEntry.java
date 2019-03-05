package ru.m210projects.Launcher.desktop.GameEntries;

import static ru.m210projects.Build.FileHandle.Compat.toLowerCase;
import static ru.m210projects.Build.OnSceenDisplay.Console.OSDTEXT_RED;

import java.io.File;
import java.net.URL;
import java.util.HashMap;

import ru.m210projects.Build.OnSceenDisplay.Console;
import ru.m210projects.Build.Pattern.BuildConfig;
import ru.m210projects.Build.Pattern.BuildGame;

public abstract class GameEntry {
	
	public final String appname;
	public final String sversion;
	
	protected BuildConfig currentConfig;
	protected String homePath;
	
	public GameEntry(String appname, String sversion)
	{
		this.appname = appname;
		this.sversion = sversion;
	}
	
	public abstract URL getLogo();
	
	public abstract URL getIcon16();
	
	public abstract URL getIcon32();
	
	public abstract URL getIcon64();

	public abstract String getResourceName();
	
	public abstract ResFile[] getResourceFiles();
	
	public abstract String[] getIcons();

	public String getHomePath() {
		if(homePath != null)
			return homePath;
		
		homePath = System.getProperty("user.home") + File.separator + "M210Projects" + File.separator + appname + File.separator;
		File f = new File(homePath);
        if(!f.exists() && !f.mkdirs() && !f.isDirectory()) 
        	Console.Println("Can't create path \"" + homePath + '"', OSDTEXT_RED);
            
        return homePath;
    }
	
	public boolean checkResources(String path) {
		File directory = new File(path);
		
		File[] fList = directory.listFiles();
		if(fList == null)
			return false;
		
		HashMap<String, File> filesMap = new HashMap<String, File>();
		for (File file : fList) 
			filesMap.put(toLowerCase(file.getName()), file);
		
		ResFile[] resources = getResourceFiles();
		for (int i = 0; i < resources.length; i++) {
			if (filesMap.get(resources[i].name) == null)
				return false;
		}

		return true;
	}

	
	public BuildConfig getConfig()
	{
		return currentConfig;
	}
	
	public void setConfig(BuildConfig cfg)
	{
		currentConfig = cfg;
	}
	
	public abstract BuildConfig buildConfig(String path);
	
	public abstract BuildGame getGame();
	
	public abstract void startGame();

}
