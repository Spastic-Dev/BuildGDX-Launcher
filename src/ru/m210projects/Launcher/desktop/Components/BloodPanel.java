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

package ru.m210projects.Launcher.desktop.Components;

import javax.swing.JButton;
import javax.swing.JTextField;

import net.miginfocom.swing.MigLayout;

public class BloodPanel extends FramePanel {

	private static final long serialVersionUID = 1L;
	
	public BloodPanel() {
		super(false);
	}
	
	public void init()
	{
		this.setLayout(new MigLayout("", "[grow][]", "[][grow][][]"));

		JTextField pathBlood = new JTextField();
		pathBlood.setEditable(false);
		pathBlood.setToolTipText("Path to Blood files");
		this.add(pathBlood, "cell 0 0,grow");
		pathBlood.setColumns(10);

		JButton browseBlood = new JButton("...");
		this.add(browseBlood, "cell 1 0,grow");

		JButton launchBlood = new JButton("Launch Blood");
		this.add(launchBlood, "cell 0 2 2 1,grow");

		JButton launchBloodCP = new JButton("Launch Cryptic Passage standalone");
		this.add(launchBloodCP, "cell 0 3 2 1,grow");
	}

	@Override
	public void update() {
		
	}
}
