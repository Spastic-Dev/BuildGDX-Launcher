package ru.m210projects.Launcher.desktop.Components;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;

import net.miginfocom.swing.MigLayout;

public class Settings extends FramePanel {
	
	private static final long serialVersionUID = 1L;
	
	public Settings(int nPanel) {
		super(nPanel, true);
	}

	public void init()
	{
		this.setLayout(new MigLayout("", "[left][grow]", "[][][][][][][][]"));
		JLabel lblResolution = new JLabel("Resolution:");
		this.add(lblResolution, "cell 0 0");

		JComboBox comboResolution = new JComboBox();
		this.add(comboResolution, "cell 1 0,growx");

		JLabel lblRenderer = new JLabel("Renderer:");
		this.add(lblRenderer, "cell 0 1");

		JComboBox comboRenderer = new JComboBox();
		this.add(comboRenderer, "cell 1 1,growx");
		
		JCheckBox chckbxFullscreen = new JCheckBox("Fullscreen");
		this.add(chckbxFullscreen, "flowx,cell 1 2,alignx right");

		JCheckBox chckbxBorderless = new JCheckBox("Borderless");
		this.add(chckbxBorderless, "cell 1 2,alignx right");

		JLabel lblSound = new JLabel("Sound:");
		this.add(lblSound, "cell 0 3");

		JComboBox comboSound = new JComboBox();
		this.add(comboSound, "cell 1 3,growx");
		
		JLabel lblMidi = new JLabel("Midi:");
		this.add(lblMidi, "cell 0 4");

		JComboBox comboMidi = new JComboBox();
		this.add(comboMidi, "cell 1 4,growx");

		JLabel lblSoundfont = new JLabel("SoundFont:");
		this.add(lblSoundfont, "cell 0 5");

		JComboBox comboSoundbox = new JComboBox();
		this.add(comboSoundbox, "flowx,cell 1 5,growx");

		JButton browseSoundbox = new JButton("...");
		this.add(browseSoundbox, "cell 1 5");

		JButton clearSoundbox = new JButton("x");
		this.add(clearSoundbox, "cell 1 5");

		JButton btnOpenFolder = new JButton("Open folder...");
		this.add(btnOpenFolder, "flowx,cell 0 6 2 1,alignx left");

		JCheckBox chckbxUseHomeFolder = new JCheckBox("Use home directory");
		this.add(chckbxUseHomeFolder, "cell 0 6 2 1");

		Box settingsBox = Box.createVerticalBox();

		JCheckBox chckbxEnableAutoloadFolder = new JCheckBox("Enable autoload folder");
		settingsBox.add(chckbxEnableAutoloadFolder);

		JCheckBox chckbxUseSteam = new JCheckBox("Use Steam or GOG installs by default");
		settingsBox.add(chckbxUseSteam);

		JCheckBox chckbxCheckForUpdates = new JCheckBox("Check for updates on startup");
		settingsBox.add(chckbxCheckForUpdates);
		
		this.add(settingsBox, "cell 0 7 2 1");
	}

}
