package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;

import java.util.Arrays;
import java.util.List;

public class NameCommand extends Command {

    public static final String NAME_COMMAND = "-name";

    public NameCommand() {
        super("<b>[name]</b> sets player name", 1);
    }

    @Override
    public void execute(ArgumentsParser parser, List<String> arguments) {
        if (arguments.isEmpty()) {
            throw new RuntimeException("Argument expected after " + NAME_COMMAND);
        }

        parser.addGameArgs(Arrays.asList(NAME_COMMAND, arguments.get(0)));
    }
}
