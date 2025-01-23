package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;

import java.util.List;

public class SettingsCommand extends Command {

    public SettingsCommand() {
        super("force to show launcher in case when you use <b>-game</b> and <b>-path</b> parameters", 0);
    }

    @Override
    public void execute(ArgumentsParser parser, List<String> arguments) {
        parser.setShowLauncher(true);
    }
}
