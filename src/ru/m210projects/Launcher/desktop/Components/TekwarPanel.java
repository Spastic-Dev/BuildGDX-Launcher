package ru.m210projects.Launcher.desktop.Components;

import javax.swing.JButton;
import javax.swing.JTextField;

import net.miginfocom.swing.MigLayout;

public class TekwarPanel extends FramePanel {

	private static final long serialVersionUID = 1L;
	
	public TekwarPanel() {
		super(false);
	}
	
	public void init()
	{
		this.setLayout(new MigLayout("", "[grow][]", "[][grow][]"));

		JTextField pathTW = new JTextField();
		pathTW.setToolTipText("Path to TekWar files");
		pathTW.setEditable(false);
		this.add(pathTW, "cell 0 0,grow");
		pathTW.setColumns(10);

		JButton browseTW = new JButton("...");
		this.add(browseTW, "cell 1 0,grow");

		JButton launchTW = new JButton("Launch");
		this.add(launchTW, "cell 0 2 2 1,grow");
	}
}
