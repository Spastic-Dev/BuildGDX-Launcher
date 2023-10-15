package ru.m210projects.Launcher.desktop.newlauncher.entries;

import ru.m210projects.Build.Pattern.BuildGame;
import ru.m210projects.Launcher.desktop.newlauncher.EntryConfig;

import java.nio.file.Path;

public class DummyEntry implements GameEntry {

    public static final DummyEntry DUMMY_ENTRY = new DummyEntry();

    @Override
    public Path getLogo() {
        return null;
    }

    @Override
    public Game getGame() {
        return Game.NULL;
    }

    @Override
    public String[] getFiles() {
        return new String[0];
    }

    @Override
    public String[] getIcons() {
        return new String[0];
    }

    @Override
    public BuildGame getApplication(String[] args) {
        return null;
    }

    @Override
    public EntryConfig getConfig() {
        return null;
    }
}
