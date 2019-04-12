package ru.m210projects.Launcher.desktop.GameEntries;

import static ru.m210projects.Launcher.desktop.Main.headerPath;
import static ru.m210projects.Launcher.desktop.Main.iconPath;

import java.net.URL;

public class PSlaveEntry extends DisabledEntry {

	public PSlaveEntry() {
		super("PSlaveGDX");
	}

	@Override
	public URL getLogo() {
		return this.getClass().getResource("/" +headerPath + "/headerps.png");
	}

	@Override
	public URL getIcon16() {
		return this.getClass().getResource("/" +iconPath + "/PS/ps16.png");
	}

	@Override
	public String getResourceName() {
		return "Powerslave";
	}
}
