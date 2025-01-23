package ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.ArgumentsParser;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public abstract class Command {
    String helpText;
    int required;

    protected Command(String helpText, int required) {
        this.helpText = helpText;
        this.required = required;
    }

    public abstract void execute(ArgumentsParser parser, List<String> arguments);

    public String getHelpText() {
        return helpText;
    }

    public int getRequired() {
        return required;
    }

    public static void validatePathExistence(Path path) {
        if (!Files.exists(path)) {
            throw new RuntimeException(String.format("Chosen path \"%s\" does not exist!", path));
        }
    }

    abstract static class HiddenCommand extends Command {

        HiddenCommand(String helpText, int required) {
            super(helpText, required);
        }
    }
}
