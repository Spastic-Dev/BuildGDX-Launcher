package ru.m210projects.Launcher.desktop.newlauncher.entries;

import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.newlauncher.EntryConfig;
import ru.m210projects.Launcher.desktop.newlauncher.stores.GameStoreService;
import ru.m210projects.Launcher.desktop.newlauncher.stores.Store;
import ru.m210projects.Redneck.Config;
import ru.m210projects.Redneck.Main;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static ru.m210projects.Launcher.desktop.Main.*;

public class RRRAEntry implements GameEntry {

    private final String appName = "RedneckAgainGDX";
    private final EntryConfig entryConfig;

    public RRRAEntry(Path homePath) {
        List<String> missingFiles = checkAndGetMissingFiles(homePath);
        boolean portable = missingFiles.isEmpty();
        if (portable) {
            entryConfig = new EntryConfig(homePath.resolve(Paths.get(appName + ".ini")));
            entryConfig.setCanStart(true);
            entryConfig.setPortableGame(true);
            entryConfig.setGamePath(homePath);
        } else {
            entryConfig = new EntryConfig(homePath.resolve(Paths.get(appName, appName + ".ini")));
        }
    }

    @Override
    public Path getLogo() {
        return Paths.get(headerPath, "headerra.png");
    }

    @Override
    public Game getGame() {
        return Game.RR_RIDES_AGAIN;
    }

    @Override
    public String[] getFiles() {
        return new String[]{"redneck.grp"};
    }

    @Override
    public String[] getIcons() {
        return new String[]{
                iconPath + "/RRRA/rr16.png",
                iconPath + "/RRRA/rr32.png",
                iconPath + "/RRRA/rr128.png"};
    }

    @Override
    public BuildGame getApplication(String[] args) {
        Path cfgPath = entryConfig.getCfgPath();
        BuildConfig config = new Config(cfgPath.getParent(), cfgPath.getFileName().toString());
        entryConfig.copy(config);
        return new Main(config, appName, appversion, true);
    }

    @Override
    public EntryConfig getConfig() {
        return entryConfig;
    }

    @Override
    public List<String> checkAndGetMissingFiles(Path directoryPath) {
        List<String> missingFiles = GameEntry.super.checkAndGetMissingFiles(directoryPath);
        if (missingFiles.isEmpty()) {
            Path path = directoryPath.resolve("redneck.grp");
            try {
                if (Files.size(path) == 141174222) {
                    missingFiles.add("redneck.grp (wrong)");
                }
            } catch (IOException ignored) {
            }
        }
        return missingFiles;
    }

    @Override
    public void registerStorePath(GameStoreService gameStoreService) {
        gameStoreService.registerGame(Store.GOG, getGame(),
                "[GOG]:\\" + "GOGCREDNECKRIDESAGAIN");

        gameStoreService.registerGame(Store.STEAM, getGame(),
                "[Steam]:\\" + "Redneck Rampage Rides Again" + File.separator + "AGAIN");

    }
}
