package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Build.Architecture.common.audio.BuildAudio;
import ru.m210projects.Build.Architecture.common.audio.MidiDevice;
import ru.m210projects.Build.settings.AudioContext;
import ru.m210projects.Build.settings.GameConfig;

public class ConfigAudioContext extends AudioContext {

    public ConfigAudioContext(GameConfig config) {
        super(config.getSnddrv());
    }

    @Override
    public BuildAudio getAudioDriver() {
        return super.getAudioDriver();
    }

    @Override
    public boolean setMiddrv(MidiDevice midiDevice) {
        this.midiDevice = midiDevice.getName();
        return true;
    }
}
