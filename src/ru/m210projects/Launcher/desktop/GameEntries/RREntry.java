package ru.m210projects.Launcher.desktop.GameEntries;

import static ru.m210projects.Launcher.desktop.Main.headerPath;
import static ru.m210projects.Launcher.desktop.Main.iconPath;

import java.net.URL;

public class RREntry extends DisabledEntry {

	public RREntry() {
		super("RedneckGDX");
	}

	@Override
	public URL getLogo() {
		return this.getClass().getResource("/" +headerPath + "/headerrr.png");
	}

	@Override
	public URL getIcon16() {
		return this.getClass().getResource("/" +iconPath + "/RR/RR16.png");
	}

	@Override
	public String getResourceName() {
		return "Redneck Rampage";
	}
}
