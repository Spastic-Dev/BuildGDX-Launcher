package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class PathCommand extends Command {
    public PathCommand() {
        super("<b>[path]</b> path to the game that you want to start (relative paths supported)", 1);
    }

    @Override
    public void execute(ArgumentsParser parser, List<String> arguments) {
        if (arguments.isEmpty()) {
            throw new RuntimeException("Argument expected after -path");
        }

        Path path = Paths.get(arguments.get(0));
        validatePathExistence(path);
        parser.setPath(path);
    }
}
