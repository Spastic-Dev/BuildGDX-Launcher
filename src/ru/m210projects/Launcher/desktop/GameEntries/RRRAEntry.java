package ru.m210projects.Launcher.desktop.GameEntries;

import static ru.m210projects.Launcher.desktop.Main.appversion;
import static ru.m210projects.Launcher.desktop.Main.headerPath;
import static ru.m210projects.Launcher.desktop.Main.iconPath;

import java.net.URL;

import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Redneck.Config;
import ru.m210projects.Redneck.Main;

public abstract class RRRAEntry extends GameEntry {

	public RRRAEntry() {
		super("RedneckAgainGDX", appversion);
	}

	@Override
	public URL getLogo() {
		return this.getClass().getResource("/" +headerPath + "/headerrr.png");
	}

	@Override
	public URL getIcon16() {
		return this.getClass().getResource("/" +iconPath + "/RR/rr16.png");
	}

	@Override
	public String getResourceName() {
		return "Redneck Rides Again";
	}

	@Override
	public ResFile[] getResourceFiles() {
		ResFile[] resources = { 	
				new ResFile("redneck.grp")
			};
			return resources;
	}

	@Override
	public String[] getIcons() {
		String icons[] = {
			iconPath + "/RR/rr16.png",
			iconPath + "/RR/rr32.png",
			iconPath + "/RR/rr128.png",
		};
		
		return icons;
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
