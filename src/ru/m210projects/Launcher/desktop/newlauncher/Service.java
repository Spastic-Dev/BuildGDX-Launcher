package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Build.Architecture.Platform;
import ru.m210projects.Launcher.desktop.newlauncher.entries.BloodEntry;
import ru.m210projects.Launcher.desktop.newlauncher.entries.GameEntry;
import ru.m210projects.Launcher.desktop.newlauncher.enums.Game;
import ru.m210projects.Launcher.desktop.newlauncher.stores.GameStoreService;

import java.awt.*;
import java.net.URL;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class Service {

    private final Map<Game, GameEntry> entries = new HashMap<>(32);
    private GameStoreService gameStoreService;
    private Platform platform;
    private GameEntry currentEntry = null;

    public Service(Path homePath) {
        this.entries.put(Game.BLOOD, new BloodEntry(homePath));
    }

    public void loadLauncher(Platform platform) {
        this.platform = platform;
        this.gameStoreService = new GameStoreService(platform);
        for(GameEntry entry : entries.values()) {
            entry.registerStorePath(gameStoreService);
        }
    }

    public GameEntry getCurrentEntry() {
        return currentEntry;
    }

    public void chooseGame(Game game) {
        currentEntry = entries.get(game);
        currentEntry.getConfig().load();
    }

    public Path getGamePath() {
        return currentEntry.getConfig().getGamePath();
    }

    public void setGamePath(Path path) {
        currentEntry.getConfig().setGamePath(path);
    }

    public void launchGame(String[] args) {
        currentEntry.runApplication(args);
    }

    public void openWebpage(String address) {
        Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;
        if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE)) {
            try {
                desktop.browse(new URL(address).toURI());
            } catch (Exception ignore) {
            }
        }
    }

}
