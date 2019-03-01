package ru.m210projects.Launcher.desktop.Components.Buttons;

import java.awt.Toolkit;

import javax.swing.ImageIcon;

import ru.m210projects.Launcher.desktop.JLauncher;

public class SettingsButton extends FrameButton {
	private static final long serialVersionUID = 1L;
	
	public SettingsButton(JLauncher main, String logoName, String panelName) {
		super(main, logoName, panelName);
		setIcon(new ImageIcon(Toolkit.getDefaultToolkit().createImage(this.getClass().getResource("/icons/iconsettings.png"))));
	}

}
