package ru.m210projects.Launcher.desktop.newlauncher;

import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.backends.LwjglLauncherUtil;
import org.jetbrains.annotations.NotNull;
import ru.m210projects.Build.osd.Console;
import ru.m210projects.Build.osd.OsdColor;
import ru.m210projects.Launcher.desktop.Main;
import ru.m210projects.Launcher.desktop.newlauncher.entries.Game;
import ru.m210projects.Launcher.desktop.newlauncher.entries.GameEntry;
import ru.m210projects.Launcher.desktop.newlauncher.ui.ModelEventListener;

import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Sequencer;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.file.AccessDeniedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

import static ru.m210projects.Build.filehandle.fs.FileEntry.DUMMY_PATH;
import static ru.m210projects.Launcher.desktop.newlauncher.entries.DummyEntry.DUMMY_ENTRY;

public class LauncherModel {

    private final Map<Game, GameEntry> entries = new HashMap<>(32);
    private final String[] args;
    private GameEntry portableEntry;
    private GameEntry currentEntry = DUMMY_ENTRY;
    private boolean shouldAutoStart = false;
    private ModelEventListener eventListener;

    public LauncherModel(final String[] args) throws AccessDeniedException {
        this.args = args;
        ArgumentsParser properties = new ArgumentsParser(args);

        Path homePath;
        if (!properties.getPath().equals(DUMMY_PATH) && properties.getGame() != Game.NULL) {
            Game game = properties.getGame();
            homePath = properties.getPath();
            GameEntry entry = Utils.createGameEntry(game, homePath);
            if (entry != null && entry.getConfig().isPortableGame()) {
                // Don't start game at the time, we need to check can we write to this path
                this.portableEntry = entry;
            }
        } else {
            homePath = Utils.getHomePath();
        }

        if (!Files.isWritable(homePath)) {
            throw new AccessDeniedException("You don't have permissions to write to this path " + homePath);
        }

        Map<String, List<Graphics.DisplayMode>> resolutions = LwjglLauncherUtil.getDisplayModes();
        List<MidiDevice> list = Arrays.stream(MidiSystem.getMidiDeviceInfo()).map(e -> {
            try {
                return MidiSystem.getMidiDevice(e);
            } catch (MidiUnavailableException ex) {
                return null;
            }
        }).filter(device -> !(device instanceof Sequencer)).collect(Collectors.toList());

        if (portableEntry != null) {
            this.currentEntry = portableEntry;
            EntryConfig config = currentEntry.getConfig();
            config.addResolutions(resolutions);
            config.addSystemMidiDevices(list);
            if (!properties.showSettings()) {
                config.load();
                shouldAutoStart = true;
                return;
            }
        }

        for (Game game : Game.values()) {
            if (game == Game.NULL) {
                continue;
            }

            this.entries.put(game, Utils.createGameEntry(game, homePath));
        }

        // Check if the launcher was open in a game directory
        for (GameEntry entry : getEntries()) {
            EntryConfig config = entry.getConfig();
            config.addResolutions(resolutions);
            config.addSystemMidiDevices(list);
            // Check portable entry only if it didn't select by arguments
            if (portableEntry == null && config.isPortableGame()) {
                this.portableEntry = entry;
                this.currentEntry = portableEntry;
                if (!properties.showSettings()) {
                    config.load();
                    shouldAutoStart = true;
                    return;
                }
            }
        }
    }

    public boolean shouldAutoStart() {
        return shouldAutoStart;
    }

    public GameEntry getPortableEntry() {
        return portableEntry;
    }

    @NotNull
    public GameEntry getCurrentEntry() {
        return currentEntry;
    }

    public void chooseGame(Game game) {
        currentEntry = entries.get(game);
        currentEntry.getConfig().load();
    }

    public void setEventListener(ModelEventListener eventListener) {
        this.eventListener = eventListener;
    }

    public Path getGamePath() {
        return currentEntry.getConfig().getGamePath();
    }

    public List<String> setGamePath(Path path) {
        List<String> missingFiles = currentEntry.checkAndGetMissingFiles(path);
        currentEntry.getConfig().setGamePath(path);
        currentEntry.getConfig().setCanStart(missingFiles.isEmpty());
        return missingFiles;
    }

    public void launchGame() {
        if (getCurrentEntry().getConfig().isCheckVersion()) {
            String[] versionData = checkVersion("buildgdx.ver", Main.appversion);
            if (!versionData[0].isEmpty()) {
                if (eventListener != null && eventListener.newVersionAvailable(versionData)) {
                    // will download new version, so don't launch the game
                    return;
                }
            }
        }
        currentEntry.runApplication(args);
    }

    public Set<GameEntry> getEntries() {
        return new HashSet<>(entries.values());
    }

    public String[] checkVersion(String filename, String version) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(new URL("http://m210.ucoz.ru/Files/" + filename).openStream()))) {
            String verstd = in.readLine();
            int webver = Integer.parseInt(verstd.replaceAll("[^0-9]", ""));
            int appver = Integer.parseInt(version.replaceAll("[^0-9]", ""));
            if (webver > appver) {
                String resultVersion = "v" + verstd.charAt(0) + "." + verstd.substring(1);
                StringBuilder changeLog = new StringBuilder();
                while (in.ready()) {
                    changeLog.append(in.readLine()).append("\r\n");
                }
                return new String[] { resultVersion, changeLog.toString() };
            }
            Console.out.println("You are using the latest version");
        } catch (Exception e) {
            Console.out.println(e.toString(), OsdColor.RED);
        }
        return new String[] { "", "" };
    }
}
