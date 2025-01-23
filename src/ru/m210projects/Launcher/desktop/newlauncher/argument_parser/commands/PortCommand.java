package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;

import java.util.Arrays;
import java.util.List;

public class PortCommand extends Command {
    public static final String PORT_COMMAND = "-port";

    public PortCommand() {
        super("<b>[port]</b> sets port for multiplayer game", 1);
    }

    @Override
    public void execute(ArgumentsParser parser, List<String> arguments) {
        if (arguments.isEmpty()) {
            throw new RuntimeException("Argument expected after " + PORT_COMMAND);
        }

        parser.addGameArgs(Arrays.asList(PORT_COMMAND, arguments.get(0)));
    }
}