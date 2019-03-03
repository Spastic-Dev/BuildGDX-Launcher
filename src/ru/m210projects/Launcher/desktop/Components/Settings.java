package ru.m210projects.Launcher.desktop.Components;

import static ru.m210projects.Build.Render.VideoMode.getmode;
import static ru.m210projects.Build.Render.VideoMode.getmodeindex;
import static ru.m210projects.Build.Render.VideoMode.initVideoModes;
import static ru.m210projects.Build.Render.VideoMode.strvmodes;
import static ru.m210projects.Build.Render.VideoMode.validmodes;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;

import com.badlogic.gdx.Graphics.DisplayMode;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;

import net.miginfocom.swing.MigLayout;
import ru.m210projects.Build.Pattern.BuildConfig;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;

public class Settings extends FramePanel {
	
	private static final long serialVersionUID = 1L;
	public GameEntry entry;
	
	public JComboBox comboSound;
	public JComboBox comboResolution;
	public JCheckBox chckbxFullscreen;
	public JCheckBox chckbxBorderless;
	
	public Settings() {
		super(true);
	}

	public void init()
	{
		initVideoModes(LwjglApplicationConfiguration.getDisplayModes(), LwjglApplicationConfiguration.getDesktopDisplayMode());
		
		this.setLayout(new MigLayout("", "[left][grow]", "[][][][][][][][]"));
		JLabel lblResolution = new JLabel("Resolution:");
		this.add(lblResolution, "cell 0 0");

		comboResolution = new JComboBox();
		for(int i = 0; i < validmodes.size(); i++)
			comboResolution.addItem(strvmodes[i]);
		comboResolution.addItemListener(new ItemListener(){
			@Override
			public void itemStateChanged(ItemEvent e) {
				if(e.getStateChange() == ItemEvent.SELECTED)
				{
					DisplayMode mode = getmode(comboResolution.getSelectedIndex());
					entry.getConfig().ScreenWidth = mode.width;
					entry.getConfig().ScreenHeight = mode.height;
					chckbxFullscreen.setEnabled(true);
				}
			}
		});
		this.add(comboResolution, "cell 1 0,growx");

		JLabel lblRenderer = new JLabel("Renderer:");
		this.add(lblRenderer, "cell 0 1");

		JComboBox comboRenderer = new JComboBox();
		comboRenderer.addItem("Polymost");
		comboRenderer.setEnabled(false);
		this.add(comboRenderer, "cell 1 1,growx");
		
		chckbxFullscreen = new JCheckBox("Fullscreen");
		this.add(chckbxFullscreen, "flowx,cell 1 2,alignx right");

		chckbxBorderless = new JCheckBox("Borderless");
		this.add(chckbxBorderless, "cell 1 2,alignx right");

		JLabel lblSound = new JLabel("Sound:");
		this.add(lblSound, "cell 0 3");

		comboSound = new JComboBox();
		comboSound.addItem("None");
		comboSound.addItem("OpenAL Soft 1.15.1");
		comboSound.addItem("OpenAL Soft 1.18.1");
		comboSound.addItemListener(new ItemListener(){
			@Override
			public void itemStateChanged(ItemEvent e) {
				if(e.getStateChange() == ItemEvent.SELECTED) {
					entry.getConfig().snddrv = comboSound.getSelectedIndex();
				}
			}
		});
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
	
	@Override
	public void update() {
		BuildConfig cfg = entry.getConfig();
		
		int xdim = cfg.ScreenWidth;
		int ydim = cfg.ScreenHeight;
		int index = getmodeindex(xdim, ydim);
		if(index == -1) {
			comboResolution.setEditable(true);
			try { 
				chckbxFullscreen.setEnabled(false);
				comboResolution.setSelectedItem(xdim + " x " + ydim + " 32bpp"); 
			} catch(Exception e) {}
			comboResolution.setEditable(false);
		} else {
			comboResolution.setSelectedIndex(index);
			chckbxFullscreen.setEnabled(true);
		}
		
		
		comboSound.setSelectedIndex(entry.getConfig().snddrv);
	}
	
	public void setEntry(GameEntry entry)
	{
		this.entry = entry;
	}

}
