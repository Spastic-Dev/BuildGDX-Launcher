package ru.m210projects.Launcher.desktop;

import java.awt.CardLayout;
import java.awt.Dimension;

import javax.swing.Box;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;

import net.miginfocom.swing.MigLayout;
import ru.m210projects.Build.Pattern.BuildConfig;
import ru.m210projects.Launcher.desktop.Components.About;
import ru.m210projects.Launcher.desktop.Components.BloodPanel;
import ru.m210projects.Launcher.desktop.Components.FramePanel;
import ru.m210projects.Launcher.desktop.Components.ImagePanel;
import ru.m210projects.Launcher.desktop.Components.Settings;
import ru.m210projects.Launcher.desktop.Components.TekwarPanel;
import ru.m210projects.Launcher.desktop.Components.Buttons.AboutButton;
import ru.m210projects.Launcher.desktop.Components.Buttons.FrameButton;
import ru.m210projects.Launcher.desktop.Components.Buttons.GameButton;
import ru.m210projects.Launcher.desktop.Components.Buttons.SettingsButton;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;
import ru.m210projects.Launcher.desktop.GameEntries.TekwarEntry;

public class JLauncher extends JFrame {

	private static final long serialVersionUID = 1L;
	
	private CardLayout cl_HeaderLogo;
	private CardLayout cl_RightPanel;
	private JPanel RightPanel, HeaderLogo;
	public SettingsButton settings;
	public FrameButton about;
	
	public GameEntry[] entries;
	private Box buttons;

	public JLauncher(String title, GameEntry... entry) {

		setTitle(title);
		setResizable(false);
		setLayout(new MigLayout("", "[][grow 1]", "[::100px,fill][grow,top][bottom]"));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
		this.entries = entry;
		
		// Logos
		
		cl_HeaderLogo = new CardLayout();

		HeaderLogo = new JPanel();
		HeaderLogo.setBorder(null);
		add(HeaderLogo, "cell 0 0 2 1,grow");
		HeaderLogo.setLayout(cl_HeaderLogo);
		
		HeaderLogo.add(new ImagePanel(this.getClass().getResource("/icons/headerbuild.png")), "logoBuild");
		for(int i = 0; i < entry.length; i++)
			HeaderLogo.add(new ImagePanel(entry[i].getLogo()), "logo " + i);
		HeaderLogo.setPreferredSize(new Dimension(380, 100));

		// Right Panel
		
		cl_RightPanel = new CardLayout();
		RightPanel = new JPanel();
		RightPanel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		RightPanel.setLayout(cl_RightPanel);
		
		buttons = Box.createVerticalBox();
		buttons.setBorder(new EmptyBorder(0, 0, 0, 0));
		
		for(int i = 0; i < entry.length; i++) {
			RightPanel.add(buildPanel(entry[i]), "panel " + i);
			buttons.add(new GameButton(this, i));
			if(entry.length > 4 && i != entry.length - 1)
				buttons.add(Box.createVerticalGlue());
		}

		int nPanel = entry.length;
		
		RightPanel.add(new Settings(nPanel++), "Settings");
		add(settings = new SettingsButton(this, "logoBuild", "Settings"), "cell 0 2,grow");
		
		RightPanel.add(new About(nPanel++), "About");
		add(about = new AboutButton(this, "logoBuild", "About"), "cell 1 2,alignx right,growy");
		
		add(RightPanel, "cell 1 1,grow");

		// Games buttons

		
		
		
		add(buttons, "cell 0 1,grow");
	}
	
	public FramePanel buildPanel(GameEntry entry)
	{
		if(entry.getClass().equals(TekwarEntry.class))
			return new TekwarPanel();
		
		return new BloodPanel();
	}
	
	public void showPanel(FrameButton button)
	{
		button.requestFocus();
		settings.setEnabled(false);
		
		cl_RightPanel.show(RightPanel, button.panelName);
		cl_HeaderLogo.show(HeaderLogo, button.logoName);
	}
	
	public void showEntry(int entry)
	{
		if(entry >= entries.length)
			return;
		
		if(entries.length < 5)
			buttons.getComponent(entry).requestFocus();
		else buttons.getComponent(2 * entry).requestFocus();

		settings.setEnabled(true);
		settings.logoName = "logo " + entry;
		
		System.err.println(RightPanel.getComponent(1));
		
		
		cl_RightPanel.show(RightPanel, "panel " + entry);
		cl_HeaderLogo.show(HeaderLogo, settings.logoName);
		
		BuildConfig cfg = entries[entry].getConfig();
		
		System.err.println(cfg.path);
	}
	
	public void start()
	{
		pack();
		setLocationRelativeTo(null);
		setVisible(true);
		showPanel(about);
	}
}