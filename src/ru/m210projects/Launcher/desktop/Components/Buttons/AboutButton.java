package ru.m210projects.Launcher.desktop.Components.Buttons;

import ru.m210projects.Launcher.desktop.JLauncher;

public class AboutButton extends FrameButton {
	private static final long serialVersionUID = 1L;
	
	public AboutButton(JLauncher main, String logoName, String panelName) {
		super(main, logoName, panelName);
		setText("About");
	}

}

