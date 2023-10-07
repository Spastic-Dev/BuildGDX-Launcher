package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Build.Render.Renderer;
import ru.m210projects.Build.Types.PropertyIgnoreCase;

import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

import static ru.m210projects.Build.Strhandler.toLowerCase;

public class EntryConfig {

    private final Path cfgPath;
    private boolean inited = false;

    //  Main context
    public Path gamePath = Paths.get(Arrays.toString(new String[0]));
    private String soundBank = "";
    private boolean autoloadFolder = true;
    private boolean checkVersion = true;

    // Screen context
    private int screenWidth = 320, screenHeight = 200;
    private Renderer.RenderType renderType = Renderer.RenderType.Polymost;
    private boolean fullscreen = false, borderless = false;

    // Sound context
    private int soundDriver = 1;
    private int midiDriver = 1;
    private String midiSynth = "";

    public EntryConfig(Path cfgPath) {
        this.cfgPath = cfgPath;
    }

    public void load() {
        if (inited) {
            return;
        }

        inited = true;
        Map<String, PropertyIgnoreCase> propertiesMap = new HashMap<>();
        List<String> remaining = Arrays.asList("main", "screensetup", "soundsetup");

        try(BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(cfgPath.toFile())))) {
            String lastContext = "";
            while (reader.ready()) {
                String line = reader.readLine();
                if(isContext(line)) {
                    String context = toLowerCase(line.replaceAll("[^a-zA-Z0-9_-]", ""));
                    if (propertiesMap.keySet().containsAll(remaining)) {
                        break;
                    }

                    propertiesMap.put(context, new PropertyIgnoreCase());
                    lastContext = context;
                    continue;
                }

                if (!lastContext.isEmpty() && !line.startsWith(";")) {
                    if(!line.contains("\\\\")) {
                        line = line.replace("\\","\\\\");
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
                    this.screenWidth = Integer.parseInt(property.getPropertyIgnoreCase("ScreenWidth", "320"));
                    this.screenHeight = Integer.parseInt(property.getPropertyIgnoreCase("ScreenHeight", "200"));
                    this.renderType = Renderer.RenderType.parseType(property.getPropertyIgnoreCase("Render", ""));
                    this.fullscreen = Integer.parseInt(property.getPropertyIgnoreCase("Fullscreen", "1")) == 1;
                    this.borderless = Integer.parseInt(property.getPropertyIgnoreCase("Borderless", "1")) == 1;
                }

                if (propertiesMap.containsKey("soundsetup")) {
                    PropertyIgnoreCase property = propertiesMap.get("soundsetup");
                    this.soundDriver = Integer.parseInt(property.getPropertyIgnoreCase("SoundDriver", "0"));
                    this.midiDriver = Integer.parseInt(property.getPropertyIgnoreCase("MidiDriver", "0"));
                    this.midiSynth = property.getPropertyIgnoreCase("MidiSynth", "");
                }
            }
        } catch (IOException ignore) {
        }
    }

    private boolean isContext(String line) {
        line = line.trim();
        return line.startsWith("[") && line.endsWith("]");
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

    public String getSoundBank() {
        return soundBank;
    }

    public void setSoundBank(String soundBank) {
        this.soundBank = soundBank;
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

    public int getScreenWidth() {
        return screenWidth;
    }

    public void setScreenWidth(int screenWidth) {
        this.screenWidth = screenWidth;
    }

    public int getScreenHeight() {
        return screenHeight;
    }

    public void setScreenHeight(int screenHeight) {
        this.screenHeight = screenHeight;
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

    public int getSoundDriver() {
        return soundDriver;
    }

    public void setSoundDriver(int soundDriver) {
        this.soundDriver = soundDriver;
    }

    public int getMidiDriver() {
        return midiDriver;
    }

    public void setMidiDriver(int midiDriver) {
        this.midiDriver = midiDriver;
    }

    public String getMidiSynth() {
        return midiSynth;
    }

    public void setMidiSynth(String midiSynth) {
        this.midiSynth = midiSynth;
    }
}
