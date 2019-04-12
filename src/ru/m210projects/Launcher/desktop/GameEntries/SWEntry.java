package ru.m210projects.Launcher.desktop.GameEntries;

import static ru.m210projects.Launcher.desktop.Main.headerPath;
import static ru.m210projects.Launcher.desktop.Main.iconPath;

import java.net.URL;

public class SWEntry extends DisabledEntry {

	public SWEntry() {
		super("SWarriorGDX");
	}

	@Override
	public URL getLogo() {
		return this.getClass().getResource("/" +headerPath + "/headersw.png");
	}

	@Override
	public URL getIcon16() {
		return this.getClass().getResource("/" +iconPath + "/SW/sw16.png");
	}

	@Override
	public String getResourceName() {
		return "Shadow Warrior";
	}
}
