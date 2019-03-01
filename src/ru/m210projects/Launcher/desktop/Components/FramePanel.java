package ru.m210projects.Launcher.desktop.Components;

import java.awt.Graphics;

import javax.swing.JPanel;

public abstract class FramePanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private boolean inited;
	public int nPanel = -1;
	
	public FramePanel(int nPanel, boolean init) {
		if(init) {
			init();
			inited = true;
		}
		this.nPanel = nPanel;
	}
	
	public abstract void init();

	@Override
    public void paint(Graphics g) {
		if(!inited) {
			init();
			validate();
			inited = true;
		}
		super.paint(g);
    }
}
