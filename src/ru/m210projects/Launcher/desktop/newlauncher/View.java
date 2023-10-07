package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Launcher.desktop.newlauncher.entries.GameEntry;
import ru.m210projects.Launcher.desktop.newlauncher.enums.Game;

import java.nio.file.Path;
import java.util.List;

public interface View {

    void setController(Controller controller);

    Path showDirectoryChooser(Path path, GameEntry entry);

    void startGame(Runnable launchCallback);

    void chooseGame(Game game, Path path);

    void openWebpage(String address);

    void openFolder(Path path);

    void openSettings(EntryConfig config);

    void openAbout();

    void setGamePath(Path path);

    void showMissingFiles(List<String> missingFiles);

    void showMessage(String title, String message);
}
