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
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;

import net.miginfocom.swing.MigLayout;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.GetPath;
import ru.m210projects.Launcher.desktop.JLauncher;
import ru.m210projects.Launcher.desktop.Main;
import ru.m210projects.Launcher.desktop.RegistryWin;
import ru.m210projects.Launcher.desktop.Components.Buttons.SettingsButton;
import ru.m210projects.Launcher.desktop.GameEntries.BloodEntry;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;

public class BloodPanel extends GamePanel {

	private static final long serialVersionUID = 1L;
	private JButton launchB;
	private JLauncher main;
	
	public BloodPanel(JLauncher main, BloodEntry entry) {
		super(entry);
		this.main = main;
	}
	
	public void init()
	{
		this.setLayout(new MigLayout("", "[grow][]", "[][grow][]"));

		//pathB = new JTextField();
		//pathB.setToolTipText("Path to " + entry.getResourceName() + " files");
		//pathB.setColumns(10);
		
		JComboBox<String> gameFoldersList = new JComboBox<String>();
		
			BuildConfig cfg = entry.getConfig();			
			if (cfg.path != null ) { gameFoldersList.addItem(cfg.path); }
			
			int count = 0;
			while (count < 6) { 
				
				String path1 = null, path2 = null, path3 = null;
				
				switch (count) {
				case 0: path1 = "HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 299030";
						path2 = "InstallLocation";
						break;
						
				case 1: path1 = "HKLM\\Software\\WOW6432Node\\GOG.com\\GOGONEUNITONEBLOOD";
						path2 = "PATH";
						break;
						
				case 2: path1 = "HKLM\\Software\\GOG.com\\GOGONEUNITONEBLOOD";
						path2 = "PATH";
						break;
						
				case 3: path1 = "HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 1010750";
						path2 = "InstallLocation";
						break;
						
				case 4: path1 = "HKLM\\Software\\WOW6432Node\\GOG.com\\Games\\1374469660";
						path2 = "path";
						break;
						
				case 5: path1 = "HKLM\\Software\\GOG.com\\Games\\1374469660";
						path2 = "path";
						break;
				}	
				
				path3 = (RegistryWin.readRegistry(path1, path2));
				if (path3 != null && Objects.equals(path3, cfg.path) == false ) { gameFoldersList.addItem(path3); }
				
				count++;
				
			};
			
			/*if ( RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 299030", "InstallLocation") != null  &
				( RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 299030", "InstallLocation").equals(path) ))
				{ gameFoldersList.addItem(RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 299030", "InstallLocation")); }
			
			if ( RegistryWin.readRegistry("HKLM\\Software\\WOW6432Node\\GOG.com\\GOGONEUNITONEBLOOD", "PATH") != null )
				{ gameFoldersList.addItem(RegistryWin.readRegistry("HKLM\\Software\\WOW6432Node\\GOG.com\\GOGONEUNITONEBLOOD", "PATH")); }
			
			if ( RegistryWin.readRegistry("HKLM\\Software\\GOG.com\\GOGONEUNITONEBLOOD", "PATH") != null )
				{ gameFoldersList.addItem(RegistryWin.readRegistry("HKLM\\Software\\GOG.com\\GOGONEUNITONEBLOOD", "PATH")); }
			
			if ( RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 1010750", "InstallLocation") != null )
				{ gameFoldersList.addItem(RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 1010750", "InstallLocation")); }
			
			if ( RegistryWin.readRegistry("HKLM\\Software\\WOW6432Node\\GOG.com\\Games\\1374469660", "path") != null )
				{ gameFoldersList.addItem(RegistryWin.readRegistry("HKLM\\Software\\WOW6432Node\\GOG.com\\Games\\1374469660", "path")); }
			
			if ( RegistryWin.readRegistry("HKLM\\Software\\GOG.com\\Games\\1374469660", "path") != null )
				{ gameFoldersList.addItem(RegistryWin.readRegistry("HKLM\\Software\\GOG.com\\Games\\1374469660", "path")); }

			gameFoldersList.addActionListener (new ActionListener () {
			    public void actionPerformed(ActionEvent e) {
			    	path = (String) gameFoldersList.getSelectedItem();
			    }
			});*/

		
		/*gameFoldersList.addItemListener(new ItemListener() {
			@Override
			public void itemStateChanged(ItemEvent e) {
					
					path = (String) gameFoldersList.getSelectedItem();
				
				System.out.println(gameFoldersList.getSelectedItem());
					
					
				{
					
				}
			}
		});*/
		
		//pathB.setEditable(false);
		//add(pathB, "cell 0 0,grow");
		
		add(gameFoldersList, "cell 0 0,grow");
		gameFoldersList.setPrototypeDisplayValue("");
		
		JButton browseTW = new JButton("...");
		browseTW.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				File f = DirectoryBrowser.showDirectoryChooser(Main.fr.getFrame(), path, entry.getResourceName(), entry.getIcon16());
				if(f != null)
					path = f.getAbsolutePath() + File.separator;
				//pathB.setText(path);  
				
				boolean access = entry.checkResources(path, true);
				if(access) entry.getConfig().path = path;
				
				startButtonStatus(access);
			}
		});
		add(browseTW, "cell 2 0,grow");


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
		add(openGF, "cell 3 0,grow");
		
		JButton getGamePath = new JButton();
		getGamePath.setToolTipText("Find game folder");
		getGamePath.setIcon(new ImageIcon("res/Games/iconrefresh.png"));
		getGamePath.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {			
						
						findGame();	
			}
		});
		//add(getGamePath, "cell 3 0,grow");					

		launchB = new JButton();
		launchB.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				launchB.setText("Loading...");
				launchB.setEnabled(false);
				
				EventQueue.invokeLater(new Runnable() {
					public void run() {
						entry.startGame(path);
					}
				});
			}
		});
		add(launchB, "cell 0 3 3 1,grow");
		
//		JButton launchBloodCP = new JButton("Launch Cryptic Passage standalone");
//		this.add(launchBloodCP, "cell 0 3 2 1,grow");
		
		add(new SettingsButton(main, entry, null, "Settings"), "cell 3 3,alignx right,growy");
	}
	
	private String findGame() {
		String getPath = GetPath.getPath("Blood");
		if (getPath != null) { path = getPath;
			//pathB.setText(path); 					
			boolean access = entry.checkResources(path, true);
			if(access) entry.getConfig().path = path;					
			startButtonStatus(access);
		}
		return getPath;
	}

	@Override
	public void update() {
		BuildConfig cfg = entry.getConfig();
		//path = cfg.path != null ? cfg.path : GameEntry.getDirPath();
		if (cfg.cfgPath != null) { path = cfg.path; }
		else { path = findGame(); }
		if ( path == null ) { path = GameEntry.getDirPath(); }
		//pathB.setText(path);
		startButtonStatus(entry.checkResources(path, false));
	}
	
	public void startButtonStatus(boolean access)
	{
		launchB.setEnabled(access);
		if(access) {
			if(((BloodEntry)entry).isDemo)
				launchB.setText("Play " + entry.appname + " Demo");
			else launchB.setText("Play " + entry.appname);
			//launchB.requestFocus();
		}
		else launchB.setText(entry.getResourceName() + " resources not found!");
	}
}
