package ru.m210projects.Launcher.desktop.GameEntries;

import static ru.m210projects.Build.FileHandle.Compat.FileUserdir;
import static ru.m210projects.Build.OnSceenDisplay.Console.OSDTEXT_RED;

import java.io.File;
import java.net.URL;

import ru.m210projects.Build.OnSceenDisplay.Console;
import ru.m210projects.Build.Pattern.BuildConfig;
import ru.m210projects.Build.Pattern.BuildGame;

public abstract class GameEntry {
	
	public final String appname;
	public final String sversion;
	
	protected BuildConfig currentConfig;
	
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
		if(FileUserdir != null)
			return FileUserdir;
		
		FileUserdir = System.getProperty("user.home") + File.separator + "M210Projects" + File.separator + appname + File.separator;
		File f = new File(FileUserdir);
        if(!f.exists() && !f.mkdirs() && !f.isDirectory()) 
        	Console.Println("Can't create path \"" + FileUserdir + '"', OSDTEXT_RED);
            
        return FileUserdir;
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
