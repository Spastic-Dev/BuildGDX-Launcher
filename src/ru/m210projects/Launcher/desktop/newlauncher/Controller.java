package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Launcher.desktop.Components.DirectoryBrowser;
import ru.m210projects.Launcher.desktop.Main;
import ru.m210projects.Launcher.desktop.newlauncher.entries.GameEntry;
import ru.m210projects.Launcher.desktop.newlauncher.enums.Game;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Controller {

    private final Service service;
    private JFrame view;
    private final String[] args;
    public Controller(String[] args, Service service) {
        this.service = service;
        this.args = args;
    }

    public void onStartGame() {
//        launchButton.setText("Loading..."); FIXME
//        launchButton.setEnabled(false);
        service.launchGame(args);
    }

    public void onChooseGame(Game game) {
        service.chooseGame(game);
        // view.chooseGame(game);
    }

    public void onOpenSite() {
        service.openWebpage("https://m210.duke4.net/");
    }

    public void onOpenForum() {
        service.openWebpage("https://forums.duke4.net/forum/42-buildgdx/");
    }

    public void onOpenDiscord() {
        service.openWebpage("https://discord.gg/ebthbBB");
    }

    public void onChoosePath() {
        GameEntry entry = service.getCurrentEntry();
        Path path = DirectoryBrowser.showDirectoryChooser(view, entry.getConfig().getGamePath(), entry.getGame().getName(), ClassLoader.getSystemResource(entry.getIcons()[0]));
        List<String> missingFiles = entry.checkAndGetMissingFiles(path);
        if (missingFiles.isEmpty()) {
            service.setGamePath(path);
            // view.setGamePath -> set in comboBox and set start button text
        } else {
            // view.showMissingFiles(missingFiles);
        }
    }

    public void onOpenFolder(Path path) {
        try {
            if (Main.isWindows) {
                Runtime.getRuntime().exec("explorer " + path);
            } else {
                Desktop.getDesktop().open(path.toFile());
            }
        } catch (IOException ignore) {
        }
    }

    public void onOpenSettings(Game game) {
        // view.openSettings(game)
    }
}
