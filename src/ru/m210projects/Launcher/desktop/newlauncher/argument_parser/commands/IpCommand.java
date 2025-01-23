package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;

import java.util.Arrays;
import java.util.List;

public class IpCommand extends Command {
    public static final String IP_COMMAND = "-ip";

    public IpCommand() {
        super("<b>[ip_address]</b> sets ip address for multiplayer game", 1);
    }

    @Override
    public void execute(ArgumentsParser parser, List<String> arguments) {
        if (arguments.isEmpty()) {
            throw new RuntimeException("Argument expected after " + IP_COMMAND);
        }

        parser.addGameArgs(Arrays.asList(IP_COMMAND, arguments.get(0)));
    }
}
