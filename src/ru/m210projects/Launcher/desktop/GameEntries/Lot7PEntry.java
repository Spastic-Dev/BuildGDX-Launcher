package ru.m210projects.Launcher.desktop.GameEntries;

import static ru.m210projects.Launcher.desktop.Main.headerPath;
import static ru.m210projects.Launcher.desktop.Main.iconPath;

import java.net.URL;

public class Lot7PEntry extends DisabledEntry {

	public Lot7PEntry() {
		super("Lot7PGDX");
	}

	@Override
	public URL getLogo() {
		return this.getClass().getResource("/" +headerPath + "/headerlot7p.png");
	}

	@Override
	public URL getIcon16() {
		return this.getClass().getResource("/" +iconPath + "/Lot7P/lot7p16.png");
	}

	@Override
	public String getResourceName() {
		return "The Legend of the Seven Paladins";
	}
}
