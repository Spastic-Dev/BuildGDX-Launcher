package ru.m210projects.Launcher.desktop.newlauncher.entries;

import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.LSP.Config;
import ru.m210projects.LSP.Main;
import ru.m210projects.Launcher.desktop.newlauncher.EntryConfig;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static ru.m210projects.Launcher.desktop.Main.*;

public class LSPEntry implements GameEntry {
    private final String appName = "LSPGDX";
    private final EntryConfig entryConfig;

    public LSPEntry(Path homePath) {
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
        return Paths.get(headerPath, "headerlot7p.png");
    }

    @Override
    public Game getGame() {
        return Game.LEGEND_OF_THE_SEVEN_PALADINS;
    }

    @Override
    public String[] getFiles() {
        return new String[]{"l0art000.dat", "l1art000.dat", "lmart000.dat", "palette.dat", "tables.dat"};
    }

    @Override
    public String[] getIcons() {
        return new String[]{iconPath + "/Lot7P/lot7p16.png", iconPath + "/Lot7P/lot7p32.png", iconPath + "/Lot7P/lot7p128.png"};
    }

    @Override
    public BuildGame getApplication(String[] args) {
        Path cfgPath = entryConfig.getCfgPath();
        BuildConfig config = new Config(cfgPath.getParent(), cfgPath.getFileName().toString());
        entryConfig.copy(config);
        return new Main(config, appName, appversion);
    }

    @Override
    public EntryConfig getConfig() {
        return entryConfig;
    }

}
