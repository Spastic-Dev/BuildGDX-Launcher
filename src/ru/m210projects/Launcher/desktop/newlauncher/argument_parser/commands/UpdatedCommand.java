package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;

import java.util.List;

public class UpdatedCommand extends Command.HiddenCommand {
    public UpdatedCommand() {
        super("indicates an update has been successful", 0);
    }

    @Override
    public void execute(ArgumentsParser parser, List<String> arguments) {
        parser.setUpdateSuccess(true);
    }
}