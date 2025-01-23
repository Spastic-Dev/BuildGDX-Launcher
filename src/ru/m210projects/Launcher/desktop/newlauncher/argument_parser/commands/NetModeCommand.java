package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;

import java.util.Arrays;
import java.util.List;

public class NetModeCommand extends Command {
    public static final String NET_MODE_COMMAND = "-netmode";

    public NetModeCommand() {
        super("<b>[master] or [slave]</b> starts multiplayer game as server or client (should be used with <b>-ip</b> and <b>-port</b> parameters", 1);
    }

    @Override
    public void execute(ArgumentsParser parser, List<String> arguments) {
        if (arguments.isEmpty()) {
            throw new RuntimeException("Argument expected after " + NET_MODE_COMMAND);
        }

        parser.addGameArgs(Arrays.asList(NET_MODE_COMMAND, arguments.get(0)));
    }
}
