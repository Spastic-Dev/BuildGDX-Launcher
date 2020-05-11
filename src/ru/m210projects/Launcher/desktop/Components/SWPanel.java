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
import javax.swing.JLabel;
import javax.swing.JTextField;

import net.miginfocom.swing.MigLayout;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.BoundsPopupMenuListener;
import ru.m210projects.Launcher.desktop.CheckFiles;
import ru.m210projects.Launcher.desktop.ComboItem;
import ru.m210projects.Launcher.desktop.JLauncher;
import ru.m210projects.Launcher.desktop.Main;
import ru.m210projects.Launcher.desktop.RegistryWin;
import ru.m210projects.Launcher.desktop.Components.Buttons.SettingsButton;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;
import ru.m210projects.Launcher.desktop.GameEntries.SWEntry;

public class SWPanel extends GamePanel {

	private static final long serialVersionUID = 1L;
	private JTextField pathField;
	private JButton launchButton;
	private JLauncher main;
	JComboBox<ComboItem> gameFoldersList;
	JLabel messageField = new JLabel(); 
	boolean isPortable;
	
	public SWPanel(JLauncher main, SWEntry entry, boolean isPortable) {
		super(entry);
		this.main = main;
		this.isPortable = isPortable;
	}
	
	public void init()
	{
		this.setLayout(new MigLayout("", "[grow][]", "[][grow][]"));

		if (Main.isWindows & !isPortable ) {
			
			gameFoldersList = new JComboBox<ComboItem>();
			
			BuildConfig cfg = entry.getConfig();			
			ComboItem cfgPath = new ComboItem(cfg.path, cfg.path );
			if (cfg.path != null ) { gameFoldersList.addItem(cfgPath); }
				
				int count = 0;
				while (count < 11) { 
					
					String path1 = null, path2 = null, path3 = null, label = null;
					File path3file = null;
					
					switch (count) {
					case 0: path1 = "HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 225160"; //Redux Steam
							path2 = "InstallLocation";
							label = "[Redux Steam] ";
							break;
							
					case 1: path1 = "HKLM\\SOFTWARE\\WOW6432Node\\GOG.com\\Games\\1618073558"; //GOG Redux x64
							path2 = "PATH";
							label = "[Redux GOG] ";
							break;
							
					case 2: path1 = "HKLM\\SOFTWARE\\GOG.com\\Games\\1618073558"; //GOG Redux
							path2 = "PATH";
							label = "[Redux GOG] ";
							break;
							
					case 3: path1 = "HKLM\\SOFTWARE\\WOW6432Node\\GOG.com\\GOGSHADOWARRIOR"; //GOG Complete x64
							path2 = "PATH";
							label = "[Complete GOG] ";
							break;
							
					case 4: path1 = "HKLM\\SOFTWARE\\GOG.com\\GOGSHADOWARRIOR"; //GOG Complete
							path2 = "PATH";
							label = "[Complete GOG] ";
							break;
							
					case 5: path1 = "HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 238070"; //Classic Steam
							path2 = "InstallLocation";
							label = "[Classic Steam] ";
							break;
							
					case 6: path1 = "HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 358400"; //Anthology Steam
							path2 = "InstallLocation";
							label = "[3DRA Steam] ";
							break;
							
					case 7: path1 = "HKLM\\SOFTWARE\\WOW6432Node\\3DRealms\\Anthology"; // Anthology x64
							path2 = "";
							label = "[Anthology] ";
							break;
							
					case 8: path1 = "HKLM\\SOFTWARE\\3DRealms\\Anthology"; // Anthology
							path2 = "";
							label = "[Anthology] ";
							break;
							
					case 9: path1 = "HKLM\\SOFTWARE\\WOW6432Node\\3DRealms\\Shadow Warrior"; // Anthology x64
							path2 = "";
							label = "[Anthology] ";
							break;
							
					case 10: path1 = "HKLM\\SOFTWARE\\3DRealms\\Shadow Warrior"; // Anthology
							path2 = "";
							label = "[Anthology] ";
							break;
					}	
					
					path3 = (RegistryWin.readRegistry(path1, path2));
					
					if ( path3 != null ) {
						switch(count) {
						case 0: path3 += "\\gameroot\\"; break;
						case 5: path3 += "\\gameroot\\"; break;
						case 6: path3 += "\\Shadow Warrior\\"; break;	
						case 7: path3 += "\\Shadow Warrior\\"; break;	
						case 8: path3 += "\\Shadow Warrior\\"; break;		
						}	
						
						if ( path3 != null && !path3.endsWith("\\") ) path3 = path3 + "\\";
						
						path3file = new File(path3);
						if ( /*Objects.equals(path3, cfg.path ) == false &*/ path3file.exists() )
						{ if ( Objects.equals(path3, cfg.path )) {
									gameFoldersList.insertItemAt(new ComboItem(path3, label + path3), 0);
									gameFoldersList.removeItem(cfgPath);}
						else { gameFoldersList.addItem(new ComboItem(path3, label + path3)); }
						}
	}
					
					count++;
					
				};
				
				gameFoldersList.addActionListener (new ActionListener () {
				    public void actionPerformed(ActionEvent e) {
				    	
				    	path = ((ComboItem) gameFoldersList.getSelectedItem()).getValue();
				    	
				    	CheckFiles result = entry.checkResources(path, true);
						boolean access = result.getValue();
						messageField.setText(result.getLabel());
						entry.getConfig().path = path;
						startButtonStatus(access);
				    	
				    }
				});
				
				BoundsPopupMenuListener listener =
					    new BoundsPopupMenuListener(true, false);
				gameFoldersList.addPopupMenuListener( listener );
				gameFoldersList.setPrototypeDisplayValue(new ComboItem("",""));
			
			add(gameFoldersList, "cell 0 0,grow");
			
			}
			
			else {
				pathField = new JTextField();
				pathField.setToolTipText("Path to " + entry.getResourceName() + " files");
				pathField.setEditable(false);
				add(pathField, "cell 0 0,grow");
				pathField.setColumns(10);
			}

		JButton browseTW = new JButton("...");
		browseTW.setToolTipText("Choose folder");
		browseTW.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				File f = DirectoryBrowser.showDirectoryChooser(Main.fr.getFrame(), path, entry.getResourceName(), entry.getIcon16());
				if(f != null)
					path = f.getAbsolutePath() + File.separator;

				if (Main.isWindows) { ComboItem addedPath;
									gameFoldersList.addItem( addedPath = new ComboItem(path, path));
									gameFoldersList.setSelectedItem(addedPath);}
				if (Main.isWindows == false) { pathField.setText(path); }
				
				CheckFiles result = entry.checkResources(path, true);
				boolean access = result.getValue();
				messageField.setText(result.getLabel());
				entry.getConfig().path = path;
				
				startButtonStatus(access);
			}
		});
		if ( !isPortable ) add(browseTW, "cell 2 0,grow");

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
		
		add(messageField, "cell 0 1 4, grow");
		messageField.setVerticalAlignment(JLabel.TOP);	

		launchButton = new JButton();
		launchButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				launchButton.setText("Loading...");
				launchButton.setEnabled(false);
				
				EventQueue.invokeLater(new Runnable() {
					public void run() {
						entry.startGame(path);
					}
				});
			}
		});
		add(launchButton, "cell 0 3 3 1,grow");

		add(new SettingsButton(main, entry, null, "Settings"), "cell 3 3,alignx right,growy");
	}
	
	@Override
	public void update() {
		BuildConfig cfg = entry.getConfig();
		path = cfg.path != null ? cfg.path : GameEntry.getDirPath();
		
		CheckFiles result = entry.checkResources(path, true);
		boolean access = result.getValue();
		messageField.setText(result.getLabel());
		
		startButtonStatus(access);
		if ( !Main.isWindows || isPortable ) pathField.setText(path);
	}
	
	public void startButtonStatus(boolean access)
	{
		launchButton.setEnabled(access);
		if(access) {
			launchButton.setText("Play " + entry.appname);
		}
		else launchButton.setText(entry.getResourceName() + " resources not found!");
	}
}
