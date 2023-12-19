package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Build.Architecture.common.audio.MidiDevice;
import ru.m210projects.Build.settings.AudioContext;

/**
 * The context that doesn't open midi device when chose
 */
public class ConfigAudioContext extends AudioContext {

    @Override
    public boolean setMiddrv(MidiDevice midiDevice) {
        this.midiDevice = midiDevice.getName();
        return true;
    }
}
