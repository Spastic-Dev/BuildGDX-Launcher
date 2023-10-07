package ru.m210projects.Launcher.desktop.newlauncher;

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

}
