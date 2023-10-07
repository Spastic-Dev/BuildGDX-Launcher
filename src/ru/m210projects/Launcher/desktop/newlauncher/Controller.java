package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Launcher.desktop.newlauncher.entries.GameEntry;
import ru.m210projects.Launcher.desktop.newlauncher.enums.Game;

import javax.swing.*;
import java.nio.file.Path;
import java.util.List;

public class Controller {

    private final Model model;
    private View view;

    public Controller(Model model) {
        this.model = model;
    }

    public void setView(View view) {
        this.view = view;
        this.view.setController(this);
    }

    public void onStartGame(String[] args) {
        view.startGame(() -> model.launchGame(args));
    }

    public void onChooseGame(Game game) {
        model.chooseGame(game);

        view.chooseGame(game, model.getGamePath());
        onSetGamePath(model.getGamePath());
    }

    public void onSetGamePath(Path path) {
        List<String> missingFiles = model.setGamePath(path);
        view.setGamePath(path);
        if (!missingFiles.isEmpty()) {
            view.showMissingFiles(missingFiles);
        }
    }

    public void onOpenSite() {
        view.openWebpage("https://m210.duke4.net/");
    }

    public void onOpenForum() {
        view.openWebpage("https://forums.duke4.net/forum/42-buildgdx/");
    }

    public void onOpenDiscord() {
        view.openWebpage("https://discord.gg/ebthbBB");
    }

    public void onChoosePath() {
        Path path = view.showDirectoryChooser(model.getGamePath(), model.getCurrentEntry());
        onSetGamePath(path);
    }

    public void onOpenFolder() {
        view.openFolder(model.getGamePath());
    }

    public void onOpenSettings() {
        view.openSettings(model.getCurrentEntry().getConfig());
    }

    public void onOpenAbout() {
        view.openAbout();
    }

    public void onBack() {
        view.chooseGame(model.getCurrentEntry().getGame(), model.getGamePath());
    }

}
