package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;

import java.util.Arrays;
import java.util.List;

public class PlayersCommand extends Command {

    public static final String PLAYER_COMMAND = "-players";

    public PlayersCommand() {
        super("<b>[player numbers]</b> sets multiplayer number of players", 1);
    }

    @Override
    public void execute(ArgumentsParser parser, List<String> arguments) {
        if (arguments.isEmpty()) {
            throw new RuntimeException("Argument expected after " + PLAYER_COMMAND);
        }

        parser.addGameArgs(Arrays.asList(PLAYER_COMMAND, arguments.get(0)));
    }
}
