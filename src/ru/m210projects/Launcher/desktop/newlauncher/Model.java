package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Launcher.desktop.newlauncher.entries.BloodEntry;
import ru.m210projects.Launcher.desktop.newlauncher.entries.Duke3DEntry;
import ru.m210projects.Launcher.desktop.newlauncher.entries.GameEntry;
import ru.m210projects.Launcher.desktop.newlauncher.enums.Game;

import java.nio.file.Path;
import java.util.*;

public class Model {

    private final Map<Game, GameEntry> entries = new HashMap<>(32);
    private GameEntry currentEntry = null;

    public Model(Path homePath) {
        this.entries.put(Game.BLOOD, new BloodEntry(homePath));
        this.entries.put(Game.DUKE_NUKEM_3D, new Duke3DEntry(homePath));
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

    public List<String> setGamePath(Path path) {
        List<String> missingFiles = currentEntry.checkAndGetMissingFiles(path);
        currentEntry.getConfig().setGamePath(path);
        return missingFiles;
    }

    public void launchGame(String[] args) {
        currentEntry.runApplication(args);
    }

    public Set<GameEntry> getEntries() {
        return new HashSet<>(entries.values());
    }
}
