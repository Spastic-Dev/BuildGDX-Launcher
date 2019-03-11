package ru.m210projects.Launcher.desktop.GameEntries;

import static ru.m210projects.Launcher.desktop.Main.headerPath;

import java.net.URL;

import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Witchaven.Main;

public abstract class WH2Entry extends WHEntry {

	public WH2Entry() {
		super("Witchaven2GDX");
	}
	
	@Override
	public URL getLogo() {
		return this.getClass().getResource("/" +headerPath + "/headerbuild.png");
	}

	@Override
	public String getResourceName() {
		return "Witchaven2";
	}

	@Override
	public ResFile[] getResourceFiles() {
		ResFile[] resources = { 
			new ResFile("f_songs"), 
			new ResFile("w_songs"), 
			new ResFile("tiles000.art"),
			new ResFile("tables.dat"), 
			new ResFile("palette.dat"), 
			new ResFile("lookup.dat"), 
			new ResFile("level1.map"),
		};
		return resources;
	}

	@Override
	public BuildGame getGame(String[] args) {
		return new Main(getConfig(), appname, sversion, true, true);
	}
	
}
