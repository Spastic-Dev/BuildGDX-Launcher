package ru.m210projects.Launcher.desktop.newlauncher.entries;

import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Duke3D.Config;
import ru.m210projects.Duke3D.Main;
import ru.m210projects.Launcher.desktop.newlauncher.EntryConfig;
import ru.m210projects.Launcher.desktop.newlauncher.stores.GameStoreService;
import ru.m210projects.Launcher.desktop.newlauncher.stores.Store;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static ru.m210projects.Launcher.desktop.Main.*;

public class Duke3DEntry implements GameEntry {

    private final String appName = "DukeGDX";
    private final EntryConfig entryConfig;

    public Duke3DEntry(Path homePath) {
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
        return Paths.get(headerPath, "headerduke.png");
    }
    
    @Override
    public Game getGame() {
        return Game.DUKE_NUKEM_3D;
    }

    @Override
    public String[] getFiles() {
        return new String[]{"duke3d.grp"};
    }

    @Override
    public String[] getIcons() {
        return new String[]{iconPath + "/Duke3D/duke16.png",
                iconPath + "/Duke3D/duke32.png",
                iconPath + "/Duke3D/duke128.png"};
    }

    @Override
    public BuildGame getApplication(String[] args) {
        Path cfgPath = entryConfig.getCfgPath();
        BuildConfig config = new Config(cfgPath.getParent(), cfgPath.getFileName().toString());
        entryConfig.copy(config);
        return new Main(config, appName, appversion, 0, true);
    }

    @Override
    public EntryConfig getConfig() {
        return entryConfig;
    }

    @Override
    public void registerStorePath(GameStoreService gameStoreService) {
        gameStoreService.registerGame(Store.GOG, getGame(), "[GOG]:\\" + "GOGDUKE3D");

        gameStoreService.registerGame(Store.STEAM, getGame(),
                "[WT Steam]:\\" + "Duke Nukem 3D Twentieth Anniversary World Tour",
                "[Megaton Steam]:\\" + "Duke Nukem 3D" + File.separator + "gameroot",
                "[3DRA Steam]:\\" + "Duke Nukem 3D" + File.separator + "Duke Nukem 3D");

        gameStoreService.registerGame(Store.ZOOM, getGame(),
                "[Zoom]:\\" + "HKLM\\Software\\WOW6432Node\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\{701DE32E-4F6E-4524-9966-837165B91EB9}_is1",
                "[Zoom]:\\"      + "HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\{701DE32E-4F6E-4524-9966-837165B91EB9}_is1");

        gameStoreService.registerGame(Store.ANTHOLOGY, getGame(),
                "[Anthology]:\\" + "HKLM\\SOFTWARE\\WOW6432Node\\3DRealms\\Anthology",
                "[Anthology]:\\" + "HKLM\\SOFTWARE\\3DRealms\\Anthology",
                "[Anthology]:\\" + "HKLM\\SOFTWARE\\WOW6432Node\\3DRealms\\Duke Nukem 3D",
                "[Anthology]:\\" + "HKLM\\SOFTWARE\\3DRealms\\Duke Nukem 3D");
    }
}
