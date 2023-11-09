//This file is part of BuildGDX.
//Copyright (C) 2023  Alexander Makarov-[M210] (m210-2007@mail.ru)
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

package ru.m210projects.Launcher.desktop;

import ru.m210projects.Launcher.desktop.newlauncher.Controller;
import ru.m210projects.Launcher.desktop.newlauncher.LauncherModel;
import ru.m210projects.Launcher.desktop.newlauncher.VersionChecker;
import ru.m210projects.Launcher.desktop.newlauncher.entries.Game;
import ru.m210projects.Launcher.desktop.newlauncher.ui.HelpException;
import ru.m210projects.Launcher.desktop.newlauncher.ui.LauncherView;
import ru.m210projects.Launcher.desktop.newlauncher.ui.ModelEventListener;

import javax.swing.*;
import java.io.IOException;
import java.util.HashSet;

public class Main {

    public static final String headerPath = "Headers";
    public static final String iconPath = "Games";
    public static String appversion = "v1.17";

    /**
     * TODO:
     * sound driver choose
     * AudioContext by LauncherSoundDriver (to avoid init mididevice)
     * MidiDevice often doesn't init
     * Make new version dialog
     * Duke3d "TI" midi device don't show in settings
     */

    public static void main(final String[] args) throws IOException {
        long start = System.nanoTime();

        LauncherModel model;
        try {
            model = new LauncherModel(args);
        } catch (HelpException helpException) {
            LauncherView view = new LauncherView(new HashSet<>());
            view.showMessage("BuildGDX help", helpException.getMessage(), JOptionPane.PLAIN_MESSAGE);
            view.dispose();
            return;
        } catch (Exception e) {
            LauncherView view = new LauncherView(new HashSet<>());
            view.showMessage("Initialization error", e.toString(), JOptionPane.ERROR_MESSAGE);
            view.dispose();
            return;
        }

        // If the launcher was launch in a game directory and showing launcher is disabled, start the portable game
        if (model.getPortableEntry() != null) {
            VersionChecker checker = new VersionChecker(versionData -> {
                LauncherView view = new LauncherView(new HashSet<>());
                view.newVersionAvailable(versionData);
                view.dispose();
                return true;
            });

            // Start check. Will block thread while modal dialog shown
            checker.run();
            if (checker.isKeepAlive()) {
                SwingUtilities.invokeLater(model::launchGame);
            }

            System.out.println((System.nanoTime() - start) / 1000000.);
            return;
        }

        // Show launcher normally
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Throwable ignored) {
        }
        Controller controller = new Controller(model);
        LauncherView view = new LauncherView(model.getEntries());
        controller.setView(view);
        // Checks new version in another thread to avoid frontend blocking
        SwingUtilities.invokeLater(new VersionChecker(view));
        if (model.getPortableEntry() != null) {
            // Go here if game can start and should show settings panel
            Game game = model.getPortableEntry().getGame();
            view.oneGameMode(game);
            controller.onChooseGame(game);
            controller.onOpenSettings();
            controller.resetBackStack();
        }
        view.start();

        System.out.println((System.nanoTime() - start) / 1000000.);
    }
}
