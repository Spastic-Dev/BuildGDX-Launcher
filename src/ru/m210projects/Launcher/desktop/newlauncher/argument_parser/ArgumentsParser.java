package ru.m210projects.Launcher.desktop.newlauncher.argument_parser;

import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands.*;
import ru.m210projects.Launcher.desktop.newlauncher.entries.Game;
import java.nio.file.Path;
import java.util.*;

import static ru.m210projects.Build.filehandle.fs.FileEntry.DUMMY_PATH;
import static ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands.IpCommand.IP_COMMAND;
import static ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands.NameCommand.NAME_COMMAND;
import static ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands.NetModeCommand.NET_MODE_COMMAND;
import static ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands.PlayersCommand.PLAYER_COMMAND;
import static ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands.PortCommand.PORT_COMMAND;


public class ArgumentsParser {

    private Path path = DUMMY_PATH;
    private Game game = Game.NULL;
    private boolean showLauncher;
    private boolean forceUpdate;
    private boolean updateSuccess;

    private final List<String> gameArgs = new ArrayList<>();
    private final Map<String, Command> commandHandlers = new LinkedHashMap<>();
    private final Map<String, Command> aliasHandlers = new HashMap<>();

    public ArgumentsParser(String[] args) {
        initializeCommandHandlers();
        parse(args);
    }

    private void initializeCommandHandlers() {
        registerCommand("-path", new PathCommand());
        registerCommand("-help", new HelpCommand(commandHandlers, aliasHandlers), "-?", "/?");
        registerCommand("-settings", new SettingsCommand());
        registerCommand("-game", new GameCommand());
        registerCommand("-force_update", new ForceUpdateCommand());
        registerCommand("-updated", new UpdatedCommand());
        registerCommand("-home_path", new HomePathCommand());
        registerCommand(NAME_COMMAND, new NameCommand());
        registerCommand(PLAYER_COMMAND, new PlayersCommand());
        registerCommand(IP_COMMAND, new IpCommand());
        registerCommand(PORT_COMMAND, new PortCommand());
        registerCommand(NET_MODE_COMMAND, new NetModeCommand());
    }

    private void parse(String[] args) {
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            boolean commandFound = false;

            Command commandInfo = getCommand(arg);
            if (commandInfo != null) {
                List<String> commandArgs = new ArrayList<>();
                int remainingArgs = commandInfo.getRequired();

                for (int nextIndex = i + 1; nextIndex < args.length && remainingArgs > 0; nextIndex++) {
                    String nextArg = args[nextIndex];
                    if (commandHandlers.containsKey(nextArg) || aliasHandlers.containsKey(nextArg)) {
                        break;
                    }

                    commandArgs.add(nextArg);
                    remainingArgs--;
                }

                commandInfo.execute(this, commandArgs);
                i += commandArgs.size();
                commandFound = true;
            }

            if (!commandFound) {
                gameArgs.add(arg);
            }
        }
    }

    public boolean isUpdateSuccess() {
        return updateSuccess;
    }

    public boolean isForceUpdate() {
        return forceUpdate;
    }

    public List<String> getOtherArguments() {
        return gameArgs;
    }

    public Game getGame() {
        return game;
    }

    public Path getPath() {
        return path;
    }

    @SuppressWarnings("BooleanMethodIsAlwaysInverted")
    public boolean showLauncher() {
        return showLauncher;
    }

    public void setPath(Path path) {
        this.path = path;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public void setShowLauncher(boolean showLauncher) {
        this.showLauncher = showLauncher;
    }

    public void setForceUpdate(boolean forceUpdate) {
        this.forceUpdate = forceUpdate;
    }

    public void setUpdateSuccess(boolean updateSuccess) {
        this.updateSuccess = updateSuccess;
    }

    public void addGameArgs(List<String> args) {
        this.gameArgs.addAll(args);
    }

    public void registerCommand(String command, Command commandInfo, String... aliases) {
        commandHandlers.put(command, commandInfo);
        for (String alias : aliases) {
            aliasHandlers.put(alias, commandInfo);
        }
    }

    public Command getCommand(String command) {
        return commandHandlers.getOrDefault(command, aliasHandlers.get(command));
    }
}
