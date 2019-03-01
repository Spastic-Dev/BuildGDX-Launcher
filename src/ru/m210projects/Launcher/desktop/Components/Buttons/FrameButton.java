package ru.m210projects.Launcher.desktop.Components.Buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import ru.m210projects.Launcher.desktop.JLauncher;

public class FrameButton extends JButton {
	
	private static final long serialVersionUID = 1L;
	
	public String logoName, panelName;

	public FrameButton(final JLauncher main, final String logoName, final String panelName)
	{
		this.logoName = logoName;
		this.panelName = panelName;
		addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				main.showPanel(FrameButton.this);
			}
		});
	}
	
}
