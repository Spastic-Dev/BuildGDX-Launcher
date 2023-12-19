package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Build.Architecture.common.audio.AudioDriver;
import ru.m210projects.Build.settings.ApplicationContext;

/**
 * The context that doesn't open audio device when chose
 */
public class ConfigApplicationContext extends ApplicationContext {

    @Override
    public void setAudioDriver(AudioDriver audioDriver) {
        this.audioDriver = audioDriver;
    }
}
