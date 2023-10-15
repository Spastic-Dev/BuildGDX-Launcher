package ru.m210projects.Launcher.desktop.newlauncher.entries;

import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.newlauncher.EntryConfig;
import ru.m210projects.Launcher.desktop.newlauncher.stores.GameStoreService;
import ru.m210projects.Launcher.desktop.newlauncher.stores.Store;
import ru.m210projects.Witchaven.Config;
import ru.m210projects.Witchaven.Main;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static ru.m210projects.Launcher.desktop.Main.*;

public class WHEntry implements GameEntry {

    private final String appName = "WitchavenGDX";
    private final EntryConfig entryConfig;

    public WHEntry(Path homePath) {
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
        return Paths.get(headerPath, "headerwh.png");
    }

    @Override
    public Game getGame() {
        return Game.WITCHAVEN;
    }

    @Override
    public String[] getFiles() {
        return new String[]{
                "songs",
                "joesnd",
                "tiles000.art",
                "tables.dat",
                "palette.dat",
                "lookup.dat",
                "level1.map",
        };
    }

    @Override
    public String[] getIcons() {
        return new String[]{
                iconPath + "/WH/wh16.png",
                iconPath + "/WH/wh32.png",
                iconPath + "/WH/wh128.png",
        };
    }

    @Override
    public BuildGame getApplication(String[] args) {
        Path cfgPath = entryConfig.getCfgPath();
        BuildConfig config = new Config(cfgPath.getParent(), cfgPath.getFileName().toString());
        entryConfig.copy(config);
        return new Main(config, appName, appversion, true, false);
    }

    @Override
    public EntryConfig getConfig() {
        return entryConfig;
    }


    @Override
    public void registerStorePath(GameStoreService gameStoreService) {
        gameStoreService.registerGame(Store.GOG, getGame(),
                "[GOG]:\\" + "Games\\1315510047");

        gameStoreService.registerGame(Store.STEAM, getGame(),
                "[Steam]:\\" + "Witchaven" + File.separator + "Enhanced" + File.separator + "GAME" + File.separator + "WHAVEN");
    }

}
