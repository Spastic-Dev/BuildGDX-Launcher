package ru.m210projects.Launcher.desktop.Components.Buttons;

import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;

import ru.m210projects.Launcher.desktop.JLauncher;

public class GameButton extends JButton {
	
	private static final long serialVersionUID = 1L;
	
	public String logoName, panelName;

	public GameButton(final JLauncher main, final int num)
	{
		this.logoName = "logo " + num; 
		this.panelName = "panel " + num;
		setIcon(new ImageIcon(Toolkit.getDefaultToolkit().createImage(main.entries[num].getIcon16())));
		addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				main.showEntry(num);
			}
		});
	}
	
}
