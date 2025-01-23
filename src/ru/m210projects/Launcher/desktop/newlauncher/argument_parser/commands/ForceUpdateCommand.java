package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;

import java.util.List;

public class ForceUpdateCommand extends Command {
    public ForceUpdateCommand() {
        super("forces an update", 0);
    }

    @Override
    public void execute(ArgumentsParser parser, List<String> arguments) {
        parser.setForceUpdate(true);
    }
}