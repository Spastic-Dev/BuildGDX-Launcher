//This file is part of BuildGDX.
//Copyright (C) 2017-2019  Alexander Makarov-[M210] (m210-2007@mail.ru)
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

package ru.m210projects.Launcher.desktop.Components.Buttons;

import static ru.m210projects.Launcher.desktop.Main.*;

import java.awt.Toolkit;

import javax.swing.ImageIcon;

import ru.m210projects.Launcher.desktop.JLauncher;

public class SettingsButton extends FrameButton {
	private static final long serialVersionUID = 1L;

	public SettingsButton(JLauncher main, String logoName, String panelName) {
		super(main, logoName, panelName);
		setToolTipText("Settings");
		setIcon(new ImageIcon(Toolkit.getDefaultToolkit().createImage(this.getClass().getResource("/" + iconPath + "/iconsettings.png"))));
	}

}
