package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Build.Types.PropertyIgnoreCase;
import ru.m210projects.Launcher.desktop.newlauncher.entries.Game;
import ru.m210projects.Launcher.desktop.newlauncher.ui.HelpException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static ru.m210projects.Build.filehandle.fs.FileEntry.DUMMY_PATH;

public class ArgumentsParser {

    private final Path path;
    private final Game game;
    private boolean showSettings;

    public ArgumentsParser(String[] args) {
        Path path = DUMMY_PATH;
        Game game = Game.NULL;
        boolean showSettings = false;
        for (int i = 0; i < args.length; i++) {
            String s = args[i];
            if (s.equalsIgnoreCase("-path") && (i + 1) < args.length) {
                path = Paths.get(args[++i]);
                if (!Files.exists(path)) {
                    throw new RuntimeException(String.format("Chosen path \"%s\" is not exist!", path));
                }
            } else if (s.equalsIgnoreCase("-?") || s.equalsIgnoreCase("-help")) {
                throw new HelpException("Help message");
            } else if (s.equalsIgnoreCase("-settings")) {
                showSettings = true;
            } else if (s.equalsIgnoreCase("-game") && (i + 1) < args.length ) {
                String gameName = args[++i];
                game = Game.parseGame(gameName);
                if (game == Game.NULL) {
                    throw new RuntimeException(String.format("Game \"%s\" is not found!", gameName));
                }
            }
        }

        this.path = path;
        this.game = game;
        this.showSettings = showSettings;
    }

    public Game getGame() {
        return game;
    }

    public Path getPath() {
        return path;
    }

    public boolean showSettings() {
        return showSettings;
    }
}
