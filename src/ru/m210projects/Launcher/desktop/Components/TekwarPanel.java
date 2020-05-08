//This file is part of BuildGDX.
//Copyright (C) 2017-2019  Alexander Makarov-[M210] (m210-2007@mail.ru)
//
//BuildGDX is free software: you can redistribute it and/or modify
//it under the terms of the GNU General Public License as published by
//the Free Software Foundation, either version 3 of the License, or
//(at your option) any later version.
//
//BuildGDX is distributed in the hope that it will be useful,
//but WITHOUT ANY WARRANTY; without even the implied warranty of
//MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
//GNU General Public License for more details.
//
//You should have received a copy of the GNU General Public License
//along with BuildGDX.  If not, see <http://www.gnu.org/licenses/>.

package ru.m210projects.Launcher.desktop.Components;

import java.awt.Desktop;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTextField;

import net.miginfocom.swing.MigLayout;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.JLauncher;
import ru.m210projects.Launcher.desktop.Main;
import ru.m210projects.Launcher.desktop.Components.Buttons.SettingsButton;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;
import ru.m210projects.Launcher.desktop.GameEntries.TekwarEntry;

public class TekwarPanel extends GamePanel {

	private static final long serialVersionUID = 1L;
	private JTextField pathTW;
	private JButton launchTW;
	private JLauncher main;
	
	public TekwarPanel(JLauncher main, TekwarEntry entry) {
		super(entry);
		this.main = main;
	}

	public void init()
	{
		this.setLayout(new MigLayout("", "[grow][]", "[][grow][]"));

		pathTW = new JTextField();
		pathTW.setToolTipText("Path to " + entry.getResourceName() + " files");
		pathTW.setEditable(false);
		add(pathTW, "cell 0 0,grow");
		pathTW.setColumns(10);

		JButton browseTW = new JButton("...");
		browseTW.setToolTipText("Choose folder");
		browseTW.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				File f = DirectoryBrowser.showDirectoryChooser(Main.fr.getFrame(), path, entry.getResourceName(), entry.getIcon16());
				if(f != null)
					path = f.getAbsolutePath() + File.separator;
				pathTW.setText(path);  
				
				boolean access = entry.checkResources(path, true);
				if(access) entry.getConfig().path = path;
				
				startButtonStatus(access);
			}
		});
		add(browseTW, "cell 1 0,grow");

		JButton openGF = new JButton();
		openGF.setToolTipText("Open folder");
		openGF.setIcon(new ImageIcon("res/Games/iconopen.png"));
		openGF.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {			
						
						try {
							if (System.getProperty("os.name").startsWith("Windows")) { Runtime.getRuntime().exec("explorer " + path);}
							else { Desktop.getDesktop().open(new File(path)); }
						} catch (IOException e1) {
							e1.printStackTrace();
						}					
			}
		});
		add(openGF, "cell 2 0,grow");

		launchTW = new JButton();
		launchTW.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				launchTW.setText("Loading...");
				launchTW.setEnabled(false);
				
				EventQueue.invokeLater(new Runnable() {
					public void run() {
						entry.startGame(path);
					}
				});
			}
		});
		add(launchTW, "cell 0 3 2 1,grow");
		
		add(new SettingsButton(main, entry, null, "Settings"), "cell 2 3,alignx right,growy");
	}

	@Override
	public void update() {
		BuildConfig cfg = entry.getConfig();
		path = cfg.path != null ? cfg.path : GameEntry.getDirPath();
		pathTW.setText(path);
		startButtonStatus(entry.checkResources(path, false));
	}
	
	public void startButtonStatus(boolean access)
	{
		launchTW.setEnabled(access);
		if(access) {
			if(((TekwarEntry)entry).isDemo)
				launchTW.setText("Play " + entry.appname + " Demo");
			else launchTW.setText("Play " + entry.appname);
			launchTW.requestFocus();
		}
		else launchTW.setText(entry.getResourceName() + " resources not found!");
	}
}
