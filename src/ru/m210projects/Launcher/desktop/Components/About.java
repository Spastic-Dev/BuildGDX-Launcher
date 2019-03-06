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

import static ru.m210projects.Launcher.desktop.Main.*;

import java.awt.Desktop;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URI;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

import net.miginfocom.swing.MigLayout;
import ru.m210projects.Launcher.desktop.Main;

public class About extends FramePanel {

	private static final long serialVersionUID = 1L;

	public About() {
		super(false);
	}
	
	public void init()
	{
		this.setLayout(new MigLayout("", "[grow,center][grow,center][grow,center]", "[][][][][::10px][]"));

		JLabel labelPortName = new JLabel("BuildGDX " + Main.appversion);
		labelPortName.setFont(new Font("Tahoma", Font.BOLD, 14));
		this.add(labelPortName, "cell 0 0 3 1,alignx center");

		JLabel labelPortBy = new JLabel("\nby [M210\u00AE]");
		labelPortBy.setFont(new Font("Tahoma", Font.PLAIN, 12));
		this.add(labelPortBy, "cell 0 1 3 1,alignx center");

		JButton buttonDuke4 = new JButton("");
		
		buttonDuke4.setIcon(new ImageIcon(Toolkit.getDefaultToolkit().createImage(this.getClass().getResource("/" + iconPath + "/logoduke4.png"))));
		this.add(buttonDuke4, "cell 2 5,alignx center,aligny center");
		buttonDuke4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					openWebpage(new URL("https://forums.duke4.net/forum/42-buildgdx/").toURI());
					} catch (Exception e1) {
				}
			}
		});

		JButton buttonDiscord = new JButton("");
		buttonDiscord.setIcon(new ImageIcon(Toolkit.getDefaultToolkit().createImage(this.getClass().getResource("/" + iconPath + "/logodiscord.png"))));
		this.add(buttonDiscord, "cell 1 5,alignx center,aligny center");
		buttonDiscord.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					openWebpage(new URL("https://discord.gg/9TvSm5u").toURI());
					} catch (Exception e1) {
				}
			}
		});

		JButton buttonDonate = new JButton("");
		buttonDonate.setIcon(new ImageIcon(Toolkit.getDefaultToolkit().createImage(this.getClass().getResource("/" + iconPath + "/logopaypal.png"))));
		this.add(buttonDonate, "cell 0 3 3 1,alignx center,aligny center");
		buttonDonate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					openWebpage(new URL("https://www.paypal.com/cgi-bin/webscr?cmd=_donations&business=axeleratorm210%40gmail%2ecom&lc=GB&item_name=M210%20Projects%20%28BuildGdx%29&currency_code=USD&bn=PP%2dDonationsBF%3abtn_donateCC_LG%2egif%3aNonHosted").toURI());
					} catch (Exception e1) {
				}
			}
		});

		JButton buttonM210 = new JButton("");
		buttonM210.setIcon(new ImageIcon(Toolkit.getDefaultToolkit().createImage(this.getClass().getResource("/" + iconPath + "/logom210.png")))); 
		this.add(buttonM210, "cell 0 5,alignx center,aligny center");
		buttonM210.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					openWebpage(new URL("https://m210.duke4.net/").toURI());
					} catch (Exception e1) {
				}
			}
		});
	}
	
	private void openWebpage(URI uri) throws Exception {
	    Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;
	    if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE))
	         desktop.browse(uri);
	}

	@Override
	public void update() {
		
	}
}
