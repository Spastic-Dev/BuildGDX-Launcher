package ru.m210projects.Launcher.desktop.newlauncher.entries;

import com.badlogic.gdx.backends.LauncherUtil;
import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Build.osd.Console;
import ru.m210projects.Build.osd.OsdColor;
import ru.m210projects.Launcher.desktop.newlauncher.EntryConfig;
import ru.m210projects.Launcher.desktop.newlauncher.enums.Game;
import ru.m210projects.Launcher.desktop.newlauncher.stores.GameStoreService;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public interface GameEntry {

    Path getLogo();

    Game getGame();

    String[] getFiles();

    String[] getIcons();

    BuildGame getApplication(String[] args);

    EntryConfig getConfig();

    void registerStorePath(GameStoreService gameStoreService);

    default void runApplication(String[] args) {
        BuildGame application = getApplication(args);
        BuildConfig cfg = application.pCfg;
        // FIXME: copy config to buildConfig
        cfg.gamePath = getConfig().getGamePath();

        LauncherUtil.launch(application, getIcons());
    }

    default List<String> checkAndGetMissingFiles(Path directoryPath) {
        Set<String> missingFiles = new LinkedHashSet<>(Arrays.asList(getFiles()));
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(directoryPath)) {
            stream.forEach(path -> missingFiles.remove(path.getFileName().toString().toLowerCase(Locale.ROOT)));
        } catch (IOException e) {
            Console.out.println(String.format("Failed to check path %s: %s", directoryPath, e), OsdColor.RED);
        }
        return new ArrayList<>(missingFiles);
    }
}
