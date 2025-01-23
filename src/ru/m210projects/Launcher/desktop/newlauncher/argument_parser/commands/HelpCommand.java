package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;
import ru.m210projects.Launcher.desktop.newlauncher.ui.HelpException;

import java.util.*;

public class HelpCommand extends Command {

    private final Map<String, Command> commandHandlers;
    Map<String, Command> aliasHandlers;

    public HelpCommand(Map<String, Command> commandHandlers, Map<String, Command> aliasHandlers) {
        super("displays this help message", 0);
        this.commandHandlers = commandHandlers;
        this.aliasHandlers = aliasHandlers;
    }

    @Override
    public void execute(ArgumentsParser parser, List<String> arguments) {
        StringBuilder sb = new StringBuilder();
        appendHelpText(sb);
        throw new HelpException(sb.toString());
    }

    private void appendHelpText(StringBuilder sb) {
        for (Map.Entry<String, Command> entry : commandHandlers.entrySet()) {
            Command info = entry.getValue();

            if (info instanceof HiddenCommand) {
                continue;
            }

            StringJoiner joiner = new StringJoiner(", ");
            joiner.add(entry.getKey());

            for (Map.Entry<String, Command> aliasEntry : aliasHandlers.entrySet()) {
                if (aliasEntry.getValue() == info) {
                    joiner.add(aliasEntry.getKey());
                }
            }

            sb.append("<b>").append(joiner).append("</b> ").append(info.getHelpText()).append("<br>");
        }
    }
}
