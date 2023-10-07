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

import net.miginfocom.swing.MigLayout;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.*;
import ru.m210projects.Launcher.desktop.Components.Buttons.OpenButton;
import ru.m210projects.Launcher.desktop.Components.Buttons.SettingsButton;
import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;
import ru.m210projects.Launcher.desktop.GameEntries.SWEntry;
import ru.m210projects.Launcher.desktop.newlauncher.stores.GameLabel;
import ru.m210projects.Launcher.desktop.newlauncher.stores.Store;

import javax.swing.*;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;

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

        main.services.registerGame(Store.GOG, entry.getGameName(),
                "[Redux GOG]:\\" + "Games\\1618073558", //
                "[Complete GOG]:\\" + "GOGSHADOWARRIOR");

        main.services.registerGame(Store.STEAM, entry.getGameName(),
                "[Redux Steam]:\\" + "Shadow Warrior Classic" + File.separator + "gameroot",
                "[Classic Steam]:\\" + "Shadow Warrior Original" + File.separator + "gameroot",
                "[3RDA Steam]:\\" + "Shadow Warrior DOS" + File.separator + "Shadow Warrior");
    }

    @Override
    public void init() {
        this.setLayout(new MigLayout("", "[grow][]", "[][grow][]"));

        if (!isPortable) {
            final List<GameLabel> labels = main.services.getGameLabels(entry.getGameName());
            if (labels.size() > 0) {
                gameFoldersList = new JComboBox<ComboItem>();
                final BuildConfig cfg = entry.getConfig();
                final ComboItem cfgPath = new ComboItem(cfg.gamePath, cfg.gamePath.toString());
                if (cfg.gamePath != null) {
                    gameFoldersList.addItem(cfgPath);
                }

                PopupMenuListener popupMenuListener = new PopupMenuListener() {
                    @Override
                    public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                        if (!Init) {
                            for (GameLabel label : labels) {
                                Path path = Paths.get(label.getPath());
                                ComboItem comboItem = new ComboItem(path, label.getLabel() + " " + path);
                                if (Objects.equals(path, cfg.gamePath)) {
                                    gameFoldersList.insertItemAt(comboItem, 0);
                                    gameFoldersList.removeItem(cfgPath);
                                } else {
                                    gameFoldersList.addItem(comboItem);
                                }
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
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        path = ((ComboItem) gameFoldersList.getSelectedItem()).getValue();

                        CheckFiles result = entry.checkResources(path, true);
                        boolean access = result.getValue();
                        messageField.setText(result.getLabel());
                        entry.getConfig().gamePath = path;
                        startButtonStatus(access);

                    }
                });

                BoundsPopupMenuListener listener = new BoundsPopupMenuListener(true, false);
                gameFoldersList.addPopupMenuListener(listener);
                gameFoldersList.setPrototypeDisplayValue(new ComboItem(null, ""));

                add(gameFoldersList, "cell 0 0,grow");
            } else {
                pathField = new JTextField();
                pathField.setToolTipText("Path to " + entry.getResourceName() + " files");
                pathField.setEditable(false);
                add(pathField, "cell 0 0,grow");
                pathField.setColumns(10);
            }
        }

        JButton browseTW = new JButton("...");
        browseTW.setToolTipText("Choose folder");
        browseTW.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                path = DirectoryBrowser.showDirectoryChooser(Main.fr.getFrame(), path, entry.getResourceName(),
                        entry.getIcon16());

                if (gameFoldersList != null) {
                    ComboItem addedPath;
                    gameFoldersList.addItem(addedPath = new ComboItem(path, path.toString()));
                    gameFoldersList.setSelectedItem(addedPath);
                } else if (pathField != null) {
                    pathField.setText(path.toString());
                }

                CheckFiles result = entry.checkResources(path, true);
                boolean access = result.getValue();
                messageField.setText(result.getLabel());

                if (access) {
                    entry.getConfig().gamePath = path;
                }

                startButtonStatus(access);
            }
        });
        if (!isPortable) {
            add(browseTW, "cell 2 0,grow");
        }

        add((openButton = new OpenButton()), "cell 3 0,grow");

        add(messageField, "cell 0 1 4, grow");
        messageField.setVerticalAlignment(JLabel.TOP);

        launchButton = new JButton();
        launchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                launchButton.setText("Loading...");
                launchButton.setEnabled(false);

                EventQueue.invokeLater(new Runnable() {
                    @Override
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
        path = cfg.gamePath != null ? cfg.gamePath : GameEntry.getDirPath();
        openButton.update(path.toString());

        if (!initialized) {
            CheckFiles result = entry.checkResources(path, true);
            boolean access = result.getValue();
            if (result.getLabel() != null) {
                messageField.setText(result.getLabel());
            }

            startButtonStatus(access);
            if (pathField != null) {
                pathField.setText(path.toString());
            }
            initialized = true;
        }
    }

    public void startButtonStatus(boolean access) {
        launchButton.setEnabled(access);
        if (access) {
            launchButton.setText("Play " + entry.getResourceName());
        } else {
            launchButton.setText(entry.getResourceName() + " resources not found!");
        }
    }
}
