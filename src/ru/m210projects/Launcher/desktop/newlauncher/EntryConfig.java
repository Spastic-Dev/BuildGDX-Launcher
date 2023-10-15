package ru.m210projects.Launcher.desktop.newlauncher;

import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.backends.lwjgl3.audio.midi.device.DummyMidiDevice;
import com.badlogic.gdx.backends.lwjgl3.audio.midi.device.SoundBankMusicDevice;
import ru.m210projects.Build.Architecture.common.ResolutionUtils;
import ru.m210projects.Build.Render.Renderer;
import ru.m210projects.Build.Settings.BuildConfig;
import ru.m210projects.Build.Types.PropertyIgnoreCase;
import ru.m210projects.Build.osd.Console;

import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiSystem;
import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

import static ru.m210projects.Build.Strhandler.toLowerCase;
import static ru.m210projects.Build.filehandle.fs.FileEntry.DUMMY_PATH;

public class EntryConfig {

    /** Available video resolutions */
    private final Map<String, List<Graphics.DisplayMode>> resolutions = new LinkedHashMap<>();
    /** Available midi devices and soundBanks */
    private final List<MidiDevice> midiDevices = new ArrayList<>();
    private boolean inited = false;
    private boolean canStart = false;
    private boolean portableGame = false;


    //  Main context
    public Path gamePath = DUMMY_PATH;
    private final Path cfgPath;

    @Deprecated
    private String soundBank = "";
    private boolean autoloadFolder = true;
    private boolean checkVersion = true;

    // Screen context
    private Graphics.DisplayMode screenDisplayMode = new UserDisplayMode(640, 400);
    private Renderer.RenderType renderType = Renderer.RenderType.Polymost;
    private boolean fullscreen = false, borderless = false;

    // Dynamic context (not in a file)
    // Sound context
    private int soundDriver = 1;
    private String midiSynth = "";
    public EntryConfig(Path cfgPath) {
        this.cfgPath = cfgPath;
    }

    public void load() {
        if (inited) {
            return;
        }

        if (resolutions.isEmpty() && midiDevices.isEmpty()) {
            throw new RuntimeException("Trying to load config before initialization");
        }

        inited = true;
        Map<String, PropertyIgnoreCase> propertiesMap = new HashMap<>();
        List<String> remaining = Arrays.asList("main", "screensetup", "soundsetup");

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(cfgPath.toFile())))) {
            String lastContext = "";
            while (reader.ready()) {
                String line = reader.readLine();
                if (isContext(line)) {
                    String context = toLowerCase(line.replaceAll("[^a-zA-Z0-9_-]", ""));
                    if (propertiesMap.keySet().containsAll(remaining)) {
                        break;
                    }

                    propertiesMap.put(context, new PropertyIgnoreCase());
                    lastContext = context;
                    continue;
                }

                if (!lastContext.isEmpty() && !line.startsWith(";")) {
                    if (!line.contains("\\\\")) {
                        line = line.replace("\\", "\\\\");
                    }
                    propertiesMap.get(lastContext).load(new StringReader(line));
                }
            }

            if (!propertiesMap.isEmpty()) {
                if (propertiesMap.containsKey("main")) {
                    PropertyIgnoreCase property = propertiesMap.get("main");
                    this.gamePath = Paths.get(property.getPropertyIgnoreCase("Path", ""));
                    this.soundBank = property.getPropertyIgnoreCase("SoundBank", "");
                    this.autoloadFolder = Integer.parseInt(property.getPropertyIgnoreCase("AutoloadFolder", "1")) == 1;
                    this.checkVersion = Integer.parseInt(property.getPropertyIgnoreCase("CheckVersion", "1")) == 1;
                }

                if (propertiesMap.containsKey("screensetup")) {
                    PropertyIgnoreCase property = propertiesMap.get("screensetup");
                    int screenWidth = Integer.parseInt(property.getPropertyIgnoreCase("ScreenWidth", "320"));
                    int screenHeight = Integer.parseInt(property.getPropertyIgnoreCase("ScreenHeight", "200"));
                    this.screenDisplayMode = new UserDisplayMode(screenWidth, screenHeight);
                    this.renderType = Renderer.RenderType.parseType(property.getPropertyIgnoreCase("Render", ""));
                    this.fullscreen = Integer.parseInt(property.getPropertyIgnoreCase("Fullscreen", "1")) == 1;
                    this.borderless = Integer.parseInt(property.getPropertyIgnoreCase("BorderlessMode", "1")) == 1;
                }

                if (propertiesMap.containsKey("soundsetup")) {
                    PropertyIgnoreCase property = propertiesMap.get("soundsetup");
                    this.soundDriver = Integer.parseInt(property.getPropertyIgnoreCase("SoundDriver", "0"));
                    this.midiSynth = property.getPropertyIgnoreCase("MidiSynth", midiDevices.get(0).getDeviceInfo().getName());
                }
            }
        } catch (IOException ignore) {
        }

        // Put the unknown display mode if the default resolutionsMap doesn't have it
        // (to have an ability changing it back in the launcher)
        String configResolution = ResolutionUtils.getDisplayModeAsString(screenDisplayMode);
        if (!resolutions.containsKey(configResolution)) {
            this.resolutions.put(configResolution, Collections.singletonList(screenDisplayMode));
        } else {
            screenDisplayMode = resolutions.get(configResolution).stream().max(Comparator.comparingInt(a -> a.refreshRate)).orElse(screenDisplayMode);
        }

        if (!soundBank.isEmpty()) {
            addSoundBank(new File(soundBank));
        }
    }

    public void copy(BuildConfig buildConfig) {
        buildConfig.addResolutions(resolutions);
        buildConfig.addMidiDevices(midiDevices);
        buildConfig.gamePath = gamePath;
        buildConfig.screenWidth = screenDisplayMode.width;
        buildConfig.screenHeight = screenDisplayMode.height;
        buildConfig.checkVersion = checkVersion;
        buildConfig.autoloadFolder = autoloadFolder;
        buildConfig.renderType = renderType;
        buildConfig.fullscreen = fullscreen ? 1 : 0;
        buildConfig.borderless = borderless;
        buildConfig.snddrv = soundDriver;
        buildConfig.midiSynth = midiSynth;
    }

    public boolean isPortableGame() {
        return portableGame;
    }

    public void setPortableGame(boolean portableGame) {
        this.portableGame = portableGame;
    }

    public MidiDevice addSoundBank(File file) {
        try {
            MidiDevice device = new SoundBankMusicDevice(MidiSystem.getSoundbank(file));
            for (MidiDevice dev : midiDevices) {
                if (dev.getDeviceInfo().getName().equalsIgnoreCase(device.getDeviceInfo().getName())) {
                    return dev;
                }
            }
            midiDevices.add(device);
            return device;
        } catch (Exception e) {
            Console.out.println(String.format("Can't add soundbank %s: %s", file.getName(), e));
            return null;
        }
    }

    public List<MidiDevice> getMidiDevices() {
        return midiDevices;
    }

    public void addSystemMidiDevices(List<MidiDevice> midiDevices) {
        this.midiDevices.add(new DummyMidiDevice());
        this.midiDevices.addAll(midiDevices);
    }

    public Map<String, List<Graphics.DisplayMode>> getResolutions() {
        return resolutions;
    }

    public void addResolutions(Map<String, List<Graphics.DisplayMode>> resolutions) {
        this.resolutions.putAll(resolutions);
    }

    private boolean isContext(String line) {
        line = line.trim();
        return line.startsWith("[") && line.endsWith("]");
    }

    public boolean canStart() {
        return canStart;
    }

    public void setCanStart(boolean canStart) {
        this.canStart = canStart;
    }

    public Path getCfgPath() {
        return cfgPath;
    }

    public Path getGamePath() {
        return gamePath;
    }

    public void setGamePath(Path gamePath) {
        this.gamePath = gamePath;
    }

    public boolean isAutoloadFolder() {
        return autoloadFolder;
    }

    public void setAutoloadFolder(boolean autoloadFolder) {
        this.autoloadFolder = autoloadFolder;
    }

    public boolean isCheckVersion() {
        return checkVersion;
    }

    public void setCheckVersion(boolean checkVersion) {
        this.checkVersion = checkVersion;
    }

    public Graphics.DisplayMode getDisplayMode() {
        return screenDisplayMode;
    }

    public void setDisplayMode(Graphics.DisplayMode displayMode) {
        this.screenDisplayMode = displayMode;
    }

    public Renderer.RenderType getRenderType() {
        return renderType;
    }

    public void setRenderType(Renderer.RenderType renderType) {
        this.renderType = renderType;
    }

    public boolean isFullscreen() {
        return fullscreen;
    }

    public void setFullscreen(boolean fullscreen) {
        this.fullscreen = fullscreen;
    }

    public boolean isBorderless() {
        return borderless;
    }

    public void setBorderless(boolean borderless) {
        this.borderless = borderless;
    }

    public String getMidiSynth() {
        return midiSynth;
    }

    public void setMidiSynth(String midiSynth) {
        this.midiSynth = midiSynth;
    }

    public static class UserDisplayMode extends Graphics.DisplayMode {
        public UserDisplayMode(int width, int height) {
            super(width, height, 0, 0);
        }
    }
}
