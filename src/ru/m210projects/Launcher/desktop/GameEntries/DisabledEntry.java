package ru.m210projects.Launcher.desktop.GameEntries;

import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.newlauncher.enums.Game;

import java.nio.file.Path;

public abstract class DisabledEntry extends GameEntry {

	public DisabledEntry(String appname) {
		super(appname, "v0.0");
	}

	@Override
	public ResFile[] getResourceFiles() {
		ResFile[] resources = { 	
			new ResFile("")
		};
		return resources;
	}

	@Override
	public Game getGameName() {
		return Game.NULL;
	}
	
	@Override
	public String[] getIcons() {
		return null;
	}
	
	@Override
	public BuildConfig buildConfig(Path path) {
		return null;
	}
	
	@Override
	public BuildGame getGame(String[] args) {
		return null;
	}
	
	@Override
	public void startGame(Path gamePath) {
		
	}
}
