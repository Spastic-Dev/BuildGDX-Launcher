package ru.m210projects.Launcher.desktop.Components;

import javax.swing.JButton;
import javax.swing.JTextField;

import net.miginfocom.swing.MigLayout;

public class BloodPanel extends FramePanel {

	private static final long serialVersionUID = 1L;
	
	public BloodPanel() {
		super(false);
	}
	
	public void init()
	{
		this.setLayout(new MigLayout("", "[grow][]", "[][grow][][]"));

		JTextField pathBlood = new JTextField();
		pathBlood.setEditable(false);
		pathBlood.setToolTipText("Path to Blood files");
		this.add(pathBlood, "cell 0 0,grow");
		pathBlood.setColumns(10);

		JButton browseBlood = new JButton("...");
		this.add(browseBlood, "cell 1 0,grow");

		JButton launchBlood = new JButton("Launch Blood");
		this.add(launchBlood, "cell 0 2 2 1,grow");

		JButton launchBloodCP = new JButton("Launch Cryptic Passage standalone");
		this.add(launchBloodCP, "cell 0 3 2 1,grow");
	}

	@Override
	public void update() {
		
	}
}
