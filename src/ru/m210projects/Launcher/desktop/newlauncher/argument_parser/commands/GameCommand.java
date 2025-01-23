package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;
import ru.m210projects.Launcher.desktop.newlauncher.entries.Game;

import java.util.*;

public class GameCommand extends Command {

    public GameCommand() {
        super("<b>[name]</b> force to start game without showing the launcher. The parameter should be used with <b>-path</b>", 1);
        StringBuilder sb = new StringBuilder();
        sb.append("<br>");
        for (Game g : Game.values()) {
            if (g == Game.NULL) {
                continue;
            }

            Set<String> names = new LinkedHashSet<>();
            names.add(g.name().toUpperCase(Locale.ROOT));
            names.add(g.getShortName().toUpperCase(Locale.ROOT));
            names.add(g.getName().toUpperCase(Locale.ROOT));

            sb.append("&emsp;&emsp;&emsp;&emsp;").append(g.getShortName()).append(" (");
            StringJoiner nameJoiner = new StringJoiner(", ");
            for (String n : names) {
                nameJoiner.add(n);
            }
            sb.append(nameJoiner);
            sb.append(") <br>");
        }
        this.helpText += sb.toString();
    }

    @Override
    public void execute(ArgumentsParser parser, List<String> arguments) {
        if (arguments.isEmpty()) {
            throw new RuntimeException("Argument expected after -game");
        }

        String gameName = arguments.get(0);
        Game game = Game.parseGame(gameName);
        if (game == Game.NULL) {
            throw new RuntimeException(String.format("Game \"%s\" not found!", gameName));
        }
        parser.setGame(game);
    }
}