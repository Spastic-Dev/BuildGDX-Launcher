package ru.m210projects.Launcher.desktop.Components;

import ru.m210projects.Launcher.desktop.Components.Buttons.SettingsButton;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;

public abstract class GamePanel extends FramePanel {
	
	private static final long serialVersionUID = 1L;
	
	protected GameEntry entry;
	protected String path;
	public SettingsButton settings;
	
	public GamePanel(GameEntry entry) {
		super(false);
		this.entry = entry;
	}

}
