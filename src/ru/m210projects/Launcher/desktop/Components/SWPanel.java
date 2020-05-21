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

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Objects;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;

import net.miginfocom.swing.MigLayout;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.BoundsPopupMenuListener;
import ru.m210projects.Launcher.desktop.CheckFiles;
import ru.m210projects.Launcher.desktop.ComboItem;
import ru.m210projects.Launcher.desktop.GetSteamLibraries;
import ru.m210projects.Launcher.desktop.JLauncher;
import ru.m210projects.Launcher.desktop.Main;
import ru.m210projects.Launcher.desktop.WinReg;
import ru.m210projects.Launcher.desktop.Components.Buttons.OpenButton;
import ru.m210projects.Launcher.desktop.Components.Buttons.SettingsButton;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;
import ru.m210projects.Launcher.desktop.GameEntries.SWEntry;

public class SWPanel extends GamePanel {

	private static final long serialVersionUID = 1L;
	private JTextField pathField;
	private JButton launchButton;
	private OpenButton openButton;
	private JLauncher main;
	private JComboBox<ComboItem> gameFoldersList;
	private JLabel messageField = new JLabel();
	private boolean isPortable;
	private boolean Init = false;
	private boolean initialized = false;

	public SWPanel(JLauncher main, SWEntry entry, boolean isPortable) {
		super(entry);
		this.main = main;
		this.isPortable = isPortable;
	}

	public void init() {
		this.setLayout(new MigLayout("", "[grow][]", "[][grow][]"));

		if (Main.isWindows & !isPortable) {

			gameFoldersList = new JComboBox<ComboItem>();

			final BuildConfig cfg = entry.getConfig();
			final ComboItem cfgPath = new ComboItem(cfg.path, cfg.path);
			if (cfg.path != null) {
				gameFoldersList.addItem(cfgPath);
			}

			PopupMenuListener popupMenuListener = new PopupMenuListener() {

				@Override
				public void popupMenuWillBecomeVisible(PopupMenuEvent e) {

					if (!Init) {

						for (int i=0; i < GetSteamLibraries.steamLibraries.size(); i ++) {

							ComboItem[] paths = new ComboItem[] { new ComboItem(GetSteamLibraries.steamLibraries.get(i) + "common\\Shadow Warrior Classic\\gameroot\\", "[Redux Steam] " + GetSteamLibraries.steamLibraries.get(i) + "common\\Shadow Warrior Classic\\gameroot\\"),
																new ComboItem(GetSteamLibraries.steamLibraries.get(i) + "common\\Shadow Warrior Original\\gameroot\\", "[Classic Steam] " + GetSteamLibraries.steamLibraries.get(i) + "common\\Shadow Warrior Original\\gameroot\\"),
																new ComboItem(GetSteamLibraries.steamLibraries.get(i) + "common\\Shadow Warrior DOS\\Shadow Warrior\\", "[3RDA Steam] " + GetSteamLibraries.steamLibraries.get(i) + "common\\Shadow Warrior DOS\\Shadow Warrior\\") };

							for (int j=0; j < paths.length; j++) {

								if (new File(paths[j].getValue()).exists()) {

									if (Objects.equals(paths[j].getValue(), cfg.path)) {
										gameFoldersList.insertItemAt(paths[j], 0);
										gameFoldersList.removeItem(cfgPath);
									}
									else gameFoldersList.addItem(paths[j]);
								}
							}
						}

						int count = 1;
						while (count < 11) {

							String regPath = null, regKey = null, pathToGame = null, label = null;

							switch (count) {
							/*case 0:
								regPath = "HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 225160"; // Redux Steam
								regKey = "InstallLocation";
								label = "[Redux Steam] ";
								break;*/

							case 1:
								regPath = "HKLM\\SOFTWARE\\WOW6432Node\\GOG.com\\Games\\1618073558"; // GOG Redux x64
								regKey = "PATH";
								label = "[Redux GOG] ";
								break;

							case 2:
								regPath = "HKLM\\SOFTWARE\\GOG.com\\Games\\1618073558"; // GOG Redux
								regKey = "PATH";
								label = "[Redux GOG] ";
								break;

							case 3:
								regPath = "HKLM\\SOFTWARE\\WOW6432Node\\GOG.com\\GOGSHADOWARRIOR"; // GOG Complete x64
								regKey = "PATH";
								label = "[Complete GOG] ";
								break;

							case 4:
								regPath = "HKLM\\SOFTWARE\\GOG.com\\GOGSHADOWARRIOR"; // GOG Complete
								regKey = "PATH";
								label = "[Complete GOG] ";
								break;

							/*case 5:
								regPath = "HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 238070"; // Classic Steam
								regKey = "InstallLocation";
								label = "[Classic Steam] ";
								break;*/

							/*case 6:
								regPath = "HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 358400"; // Anthology Steam
								regKey = "InstallLocation";
								label = "[3DRA Steam] ";
								break;*/

							case 7:
								regPath = "HKLM\\SOFTWARE\\WOW6432Node\\3DRealms\\Anthology"; // Anthology x64
								regKey = "";
								label = "[Anthology] ";
								break;

							case 8:
								regPath = "HKLM\\SOFTWARE\\3DRealms\\Anthology"; // Anthology
								regKey = "";
								label = "[Anthology] ";
								break;

							case 9:
								regPath = "HKLM\\SOFTWARE\\WOW6432Node\\3DRealms\\Shadow Warrior"; // Anthology x64
								regKey = "";
								label = "[Anthology] ";
								break;

							case 10:
								regPath = "HKLM\\SOFTWARE\\3DRealms\\Shadow Warrior"; // Anthology
								regKey = "";
								label = "[Anthology] ";
								break;
							}

							pathToGame = (WinReg.getRegKey(regPath, regKey));

							if (pathToGame != null && new File(pathToGame).exists()) {

								switch (count) {
								/*case 0:
									pathToGame += "\\gameroot\\";
									break;
								case 5:
									pathToGame += "\\gameroot\\";
									break;
								case 6:
									pathToGame += "\\Shadow Warrior\\";
									break;*/
								case 7:
									pathToGame += "\\Shadow Warrior\\";
									break;
								case 8:
									pathToGame += "\\Shadow Warrior\\";
									break;
								}

								if (!pathToGame.endsWith("\\"))
									pathToGame = pathToGame + "\\";
								if (Objects.equals(pathToGame, cfg.path)) {
									gameFoldersList.insertItemAt(new ComboItem(pathToGame, label + pathToGame), 0);
									gameFoldersList.removeItem(cfgPath);
								} else {
									gameFoldersList.addItem(new ComboItem(pathToGame, label + pathToGame));
								}
							}
							count++;
						}
						Init = true;
					}
				}

				@Override
				public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
				}

				@Override
				public void popupMenuCanceled(PopupMenuEvent e) {
				}
			};

			gameFoldersList.addPopupMenuListener(popupMenuListener);

			gameFoldersList.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {

					path = ((ComboItem) gameFoldersList.getSelectedItem()).getValue();

					CheckFiles result = entry.checkResources(path, true);
					boolean access = result.getValue();
					messageField.setText(result.getLabel());
					entry.getConfig().path = path;
					startButtonStatus(access);

				}
			});

			BoundsPopupMenuListener listener = new BoundsPopupMenuListener(true, false);
			gameFoldersList.addPopupMenuListener(listener);
			gameFoldersList.setPrototypeDisplayValue(new ComboItem("", ""));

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
				File f = DirectoryBrowser.showDirectoryChooser(Main.fr.getFrame(), path, entry.getResourceName(),
						entry.getIcon16());
				if (f != null)
					path = f.getAbsolutePath() + File.separator;

				if (Main.isWindows) {
					ComboItem addedPath;
					gameFoldersList.addItem(addedPath = new ComboItem(path, path));
					gameFoldersList.setSelectedItem(addedPath);
				}
				if (Main.isWindows == false) {
					pathField.setText(path);
				}

				CheckFiles result = entry.checkResources(path, true);
				boolean access = result.getValue();
				messageField.setText(result.getLabel());
				entry.getConfig().path = path;

				startButtonStatus(access);
			}
		});
		if (!isPortable)
			add(browseTW, "cell 2 0,grow");

		add((openButton = new OpenButton()), "cell 3 0,grow");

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
		openButton.update(path);

		if (!initialized) {
			CheckFiles result = entry.checkResources(path, true);
			boolean access = result.getValue();
			messageField.setText(result.getLabel());

			startButtonStatus(access);
			if (!Main.isWindows || isPortable)
				pathField.setText(path);
			initialized = true;
		}
	}

	public void startButtonStatus(boolean access) {
		launchButton.setEnabled(access);
		if (access) {
			launchButton.setText("Play " + entry.getResourceName());
		} else
			launchButton.setText(entry.getResourceName() + " resources not found!");
	}
}
