package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Build.Architecture.Platform;
import ru.m210projects.Build.Pattern.Tools.IniFile;
import ru.m210projects.Build.osd.Console;
import ru.m210projects.Build.osd.OsdColor;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class Utils {

    public static Path getHomePath() {
        Path homePath = Paths.get(System.getProperty("user.home"), "M210Projects");
        File f = homePath.toFile();
        if (!f.exists() && !f.mkdirs() && !f.isDirectory()) {
            Console.out.println("Can't create path \"" + homePath + '"', OsdColor.RED);
        }

        return homePath;
    }

    public static Platform getPlatform() {
        Platform platform;
        final String osName = System.getProperty("os.name");
        if (osName.startsWith("Windows")) {
            platform = Platform.Windows;
        } else if (osName.startsWith("Linux") || osName.startsWith("FreeBSD") || osName.startsWith("OpenBSD")
                || osName.startsWith("SunOS") || osName.startsWith("Unix") || osName.indexOf("aix") > 0) {
            platform = Platform.Linux;
        } else if (osName.startsWith("Mac OS X") || osName.startsWith("Darwin")) {
            platform = Platform.MacOSX;
        } else {
            platform = null;
        }

        return platform;
    }

}
