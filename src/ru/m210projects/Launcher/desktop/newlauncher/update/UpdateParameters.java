package ru.m210projects.Launcher.desktop.newlauncher.update;

import java.io.*;

import static ru.m210projects.Launcher.desktop.newlauncher.update.VersionChecker.UPDATER_VERSION;

public class UpdateParameters implements Serializable {
    private final String applicationPath;
    private final String currentVersion;
    private final String updatePath;

    public UpdateParameters(String applicationPath, String updatePath, String currentVersion) {
        this.applicationPath = applicationPath;
        this.currentVersion = currentVersion;
        this.updatePath = updatePath;
    }

    public void sendData(OutputStream outputStream) throws IOException {
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream));
        writer.write(UPDATER_VERSION);
        writer.newLine();
        writer.write(applicationPath);
        writer.newLine();
        writer.write(currentVersion);
        writer.newLine();
        writer.write(updatePath);
        writer.newLine();
        writer.flush();
    }
}
