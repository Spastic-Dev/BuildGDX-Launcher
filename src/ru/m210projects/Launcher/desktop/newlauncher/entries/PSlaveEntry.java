package ru.m210projects.Launcher.desktop.newlauncher.entries;

import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.LSP.Config;
import ru.m210projects.Launcher.desktop.newlauncher.EntryConfig;
import ru.m210projects.Launcher.desktop.newlauncher.stores.GameStoreService;
import ru.m210projects.Launcher.desktop.newlauncher.stores.Store;
import ru.m210projects.Powerslave.Main;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static ru.m210projects.Launcher.desktop.Main.*;

public class PSlaveEntry implements GameEntry {

    private final String appName = "PowerslaveGDX";
    private final EntryConfig entryConfig;

    public PSlaveEntry(Path homePath) {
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
        return Paths.get(headerPath, "headerps.png");
    }

    @Override
    public Game getGame() {
        return Game.POWERSLAVE;
    }

    @Override
    public String[] getFiles() {
        return new String[]{"stuff.dat"};
    }

    @Override
    public String[] getIcons() {
        return new String[]{iconPath + "/PS/ps16.png", iconPath + "/PS/ps32.png", iconPath + "/PS/ps128.png"};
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
    public void registerStorePath(GameStoreService gameStoreService) {
        gameStoreService.registerGame(Store.GOG, getGame(), "[GOG]:\\" + "Games\\2132611980");

        gameStoreService.registerGame(Store.STEAM, getGame(), "[Steam]:\\" + "PowerslaveCE" + File.separator + "PWRSLAVE");
    }
}
