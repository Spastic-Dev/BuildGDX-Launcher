//This file is part of BuildGDX.
//Copyright (C) 2023  Alexander Makarov-[M210] (m210-2007@mail.ru)
//
//BuildGDX is free software: you can redistribute it and/or modify
//it under the terms of the GNU General Public License as published by
//the Free Software Foundation, either version 3 of the License, or
//(at your option) any later version.
//
//BuildGDX is distributed in the hope that it will be useful,
//but WITHOUT ANY WARRANTY; without even the implied warranty of
//MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
//GNU General Public License for more details.
//
//You should have received a copy of the GNU General Public License
//along with BuildGDX.  If not, see <http://www.gnu.org/licenses/>.

package ru.m210projects.Launcher.desktop.newlauncher;

import ru.m210projects.Build.osd.Console;
import ru.m210projects.Build.osd.OsdColor;
import ru.m210projects.Launcher.desktop.Main;
import ru.m210projects.Launcher.desktop.newlauncher.ui.ModelEventListener;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class VersionChecker implements Runnable {

    private final ModelEventListener eventListener;
    private boolean keepAlive;

    public VersionChecker(ModelEventListener eventListener) {
        this.eventListener = eventListener;
    }

    @Override
    public void run() {
        this.keepAlive = true;
        String[] versionData = checkVersion("buildgdx.ver", Main.appversion);
        if (!versionData[0].isEmpty()) {
            if (eventListener != null) {
                this.keepAlive = eventListener.newVersionAvailable(versionData);
            }
        }
    }

    public boolean isKeepAlive() {
        return keepAlive;
    }

    public String[] checkVersion(String filename, String version) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(new URL("http://m210.ucoz.ru/Files/" + filename).openStream()))) {
            String verstd = in.readLine();
            int webver = Integer.parseInt(verstd.replaceAll("[^0-9]", ""));
            int appver = Integer.parseInt(version.replaceAll("[^0-9]", ""));
            if (webver > appver) {
                String resultVersion = "v" + verstd.charAt(0) + "." + verstd.substring(1);
                StringBuilder changeLog = new StringBuilder();
                while (in.ready()) {
                    changeLog.append(in.readLine()).append("\r\n");
                }
                return new String[] { resultVersion, changeLog.toString() };
            }
            Console.out.println("You are using the latest version");
        } catch (Exception e) {
            Console.out.println(e.toString(), OsdColor.RED);
        }
        return new String[] { "", "" };
    }
}
