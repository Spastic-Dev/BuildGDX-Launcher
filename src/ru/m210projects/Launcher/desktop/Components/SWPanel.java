//This file is part of BuildGDX.
//Copyright (C) 2017-2020  Alexander Makarov-[M210] (m210-2007@mail.ru)
//                         fgsfds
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
import java.util.Objects;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTextField;

import net.miginfocom.swing.MigLayout;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.BoundsPopupMenuListener;
import ru.m210projects.Launcher.desktop.JLauncher;
import ru.m210projects.Launcher.desktop.Main;
import ru.m210projects.Launcher.desktop.RegistryWin;
import ru.m210projects.Launcher.desktop.Components.Buttons.SettingsButton;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;
import ru.m210projects.Launcher.desktop.GameEntries.SWEntry;

public class SWPanel extends GamePanel {

	private static final long serialVersionUID = 1L;
	private JTextField pathB;
	private JButton launchB;
	private JLauncher main;
	JComboBox<String> gameFoldersList;
	
	public SWPanel(JLauncher main, SWEntry entry) {
		super(entry);
		this.main = main;
	}
	
	public void init()
	{
		this.setLayout(new MigLayout("", "[grow][]", "[][grow][]"));

		if (Main.isWindows) {
			
			gameFoldersList = new JComboBox<String>();
			
				BuildConfig cfg = entry.getConfig();			
				if (cfg.path != null ) { gameFoldersList.addItem(cfg.path); }
				
				int count = 0;
				while (count < 11) { 
					
					String path1 = null, path2 = null, path3 = null;
					File path3file = null;
					
					switch (count) {
					case 0: path1 = "HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 225160"; //Redux Steam
							path2 = "InstallLocation";
							break;
							
					case 1: path1 = "HKLM\\SOFTWARE\\WOW6432Node\\GOG.com\\Games\\1618073558"; //GOG Redux x64
							path2 = "PATH";
							break;
							
					case 2: path1 = "HKLM\\SOFTWARE\\GOG.com\\Games\\1618073558"; //GOG Redux Steam
							path2 = "PATH";
							break;
							
					case 3: path1 = "HKLM\\SOFTWARE\\WOW6432Node\\GOG.com\\GOGSHADOWARRIOR"; //GOG Complete x64
							path2 = "PATH";
							break;
							
					case 4: path1 = "HKLM\\SOFTWARE\\GOG.com\\GOGSHADOWARRIOR"; //GOG Complete
							path2 = "PATH";
							break;
							
					case 5: path1 = "HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 238070"; //Classic Steam
							path2 = "InstallLocation";
							break;
							
					case 6: path1 = "HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 358400"; //Anthology Steam
							path2 = "InstallLocation";
							break;
							
					case 7: path1 = "HKLM\\SOFTWARE\\WOW6432Node\\3DRealms\\Anthology"; // Anthology x64
							path2 = "";
							break;
							
					case 8: path1 = "HKLM\\SOFTWARE\\3DRealms\\Anthology"; // Anthology
							path2 = "";
							break;
							
					case 9: path1 = "HKLM\\SOFTWARE\\WOW6432Node\\3DRealms\\Shadow Warrior"; // Anthology x64
							path2 = "";
							break;
							
					case 10: path1 = "HKLM\\SOFTWARE\\3DRealms\\Shadow Warrior"; // Anthology
							path2 = "";
							break;
					}	
					
					path3 = (RegistryWin.readRegistry(path1, path2));
					System.out.println(path3);
					
					if ( path3 != null ) {
						switch(count) {
						case 0: path3 += "\\gameroot"; break;
						case 5: path3 += "\\gameroot"; break;
						case 6: path3 += "\\Shadow Warrior"; break;	
						case 7: path3 += "\\Shadow Warrior"; break;	
						case 8: path3 += "\\Shadow Warrior"; break;		
						}			
						
						path3file = new File(path3);
											if ( Objects.equals(path3, cfg.path ) == false & path3file.exists() )
												{ gameFoldersList.addItem(path3); } }
					
					count++;
					
				};
				
				gameFoldersList.addActionListener (new ActionListener () {
				    public void actionPerformed(ActionEvent e) {
				    	
				    	path = gameFoldersList.getSelectedItem().toString();

						boolean access = entry.checkResources(path, true);
						if(access) entry.getConfig().path = path;
						startButtonStatus(access);
						System.out.println(access);
				    	
				    }
				});
				
				BoundsPopupMenuListener listener =
					    new BoundsPopupMenuListener(true, false);
				gameFoldersList.addPopupMenuListener( listener );
				gameFoldersList.setPrototypeDisplayValue("");
			
			add(gameFoldersList, "cell 0 0,grow");
			
			}
			
			else {
				pathB = new JTextField();
				pathB.setToolTipText("Path to " + entry.getResourceName() + " files");
				pathB.setEditable(false);
				add(pathB, "cell 0 0,grow");
				pathB.setColumns(10);
			}

		JButton browseTW = new JButton("...");
		browseTW.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				File f = DirectoryBrowser.showDirectoryChooser(Main.fr.getFrame(), path, entry.getResourceName(), entry.getIcon16());
				if(f != null)
					path = f.getAbsolutePath() + File.separator;

				if (Main.isWindows) { gameFoldersList.addItem(path);
									gameFoldersList.setSelectedItem(path);}
				if (Main.isWindows == false) { pathB.setText(path); }
				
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
							if (Main.isWindows) { Runtime.getRuntime().exec("explorer " + path);}
							else { Desktop.getDesktop().open(new File(path)); }
						} catch (IOException e1) {
							e1.printStackTrace();
						}					
			}
		});
		add(openGF, "cell 3 0,grow");	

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

		add(new SettingsButton(main, entry, null, "Settings"), "cell 3 3,alignx right,growy");
	}
	
	@Override
	public void update() {
		BuildConfig cfg = entry.getConfig();
		path = cfg.path != null ? cfg.path : GameEntry.getDirPath();
		
		startButtonStatus(entry.checkResources(path, false));
		if (Main.isWindows == false) {
			pathB.setText(path); }
	}
	
	public void startButtonStatus(boolean access)
	{
		launchB.setEnabled(access);
		if(access) {
			launchB.setText("Play " + entry.appname);
		}
		else launchB.setText(entry.getResourceName() + " resources not found!");
	}
}
