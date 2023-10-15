package ru.m210projects.Launcher.desktop.newlauncher.entries;

import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Launcher.desktop.newlauncher.EntryConfig;
import ru.m210projects.Launcher.desktop.newlauncher.stores.GameStoreService;
import ru.m210projects.Launcher.desktop.newlauncher.stores.Store;
import ru.m210projects.Wang.Config;
import ru.m210projects.Wang.Main;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static ru.m210projects.Launcher.desktop.Main.*;

public class SWEntry implements GameEntry {
    private final String appName = "WangGDX";
    private final EntryConfig entryConfig;

    public SWEntry(Path homePath) {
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
        return Paths.get(headerPath, "headersw.png");
    }

    @Override
    public Game getGame() {
        return Game.SHADOW_WARRIOR;
    }

    @Override
    public String[] getFiles() {
        return new String[]{"sw.grp"};
    }

    @Override
    public String[] getIcons() {
        return new String[]{
                iconPath + "/SW/sw16.png",
                iconPath + "/SW/sw32.png",
                iconPath + "/SW/sw128.png"};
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
        gameStoreService.registerGame(Store.GOG, getGame(),
                "[Redux GOG]:\\" + "Games\\1618073558", //
                "[Complete GOG]:\\" + "GOGSHADOWARRIOR");

        gameStoreService.registerGame(Store.STEAM, getGame(),
                "[Redux Steam]:\\" + "Shadow Warrior Classic" + File.separator + "gameroot",
                "[Classic Steam]:\\" + "Shadow Warrior Original" + File.separator + "gameroot",
                "[3RDA Steam]:\\" + "Shadow Warrior DOS" + File.separator + "Shadow Warrior");

    }
}
