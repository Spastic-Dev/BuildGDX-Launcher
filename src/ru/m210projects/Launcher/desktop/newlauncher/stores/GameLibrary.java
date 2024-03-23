package ru.m210projects.Launcher.desktop.newlauncher.stores;

import ru.m210projects.Launcher.desktop.newlauncher.Platform;

import java.nio.file.Path;

public interface GameLibrary {

    Path resolvePath(String gamePath);

    boolean isPlatformSupported(Platform platform);
}
