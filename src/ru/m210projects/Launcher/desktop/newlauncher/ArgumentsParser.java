package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Launcher.desktop.newlauncher.entries.Game;
import ru.m210projects.Launcher.desktop.newlauncher.ui.HelpException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static ru.m210projects.Build.filehandle.fs.FileEntry.DUMMY_PATH;

public class ArgumentsParser {

    private final Path path;
    private final Game game;
    private final boolean showSettings;

    public ArgumentsParser(String[] args) {
        Path path = DUMMY_PATH;
        Game game = Game.NULL;
        boolean showLauncher = false;
        for (int i = 0; i < args.length; i++) {
            String s = args[i];
            if (s.equalsIgnoreCase("-path") && (i + 1) < args.length) {
                path = Paths.get(args[++i]);
                if (!Files.exists(path)) {
                    throw new RuntimeException(String.format("Chosen path \"%s\" is not exist!", path));
                }
            } else if (s.equalsIgnoreCase("-?") || s.equalsIgnoreCase("/?") || s.equalsIgnoreCase("-help")) {
                String message = "";
                message += "-game \"name\": Force to start game without showing the launcher. The parameter should be used with -path" + "\n";
                message += "-path \"gamePath\": Path to the game, that you want to start" + "\n";
                message += "-settings: Force to show launcher in case when you use \"game\" and \"path\" parameters" + "\n";
                throw new HelpException(message);
            } else if (s.equalsIgnoreCase("-settings")) {
                showLauncher = true;
            } else if (s.equalsIgnoreCase("-game") && (i + 1) < args.length) {
                String gameName = args[++i];
                game = Game.parseGame(gameName);
                if (game == Game.NULL) {
                    throw new RuntimeException(String.format("Game \"%s\" is not found!", gameName));
                }
            }
        }

        this.path = path;
        this.game = game;
        this.showSettings = showLauncher;
    }

    public Game getGame() {
        return game;
    }

    public Path getPath() {
        return path;
    }

    public boolean showLauncher() {
        return showSettings;
    }
}
