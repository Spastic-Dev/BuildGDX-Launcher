package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class HomePathCommand extends Command {

    public HomePathCommand() {
        super("<b>[path]</b> sets the user home path", 1);
    }

    @Override
    public void execute(ArgumentsParser parser, List<String> arguments) {
        if (arguments.isEmpty()) {
            throw new RuntimeException("Argument expected after -home_path");
        }

        Path path = Paths.get(arguments.get(0));
        validatePathExistence(path);
        System.setProperty("user.home", path.toString());
    }
}