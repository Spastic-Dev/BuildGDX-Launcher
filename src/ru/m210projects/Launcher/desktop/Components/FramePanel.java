package ru.m210projects.Launcher.desktop.Components;

import java.awt.Graphics;
import javax.swing.JPanel;

public abstract class FramePanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private boolean inited;

	public FramePanel(boolean init) {
		if(init) {
			init();
			inited = true;
		}
	}
	
	public abstract void init();
	
	public abstract void update();

	@Override
    public void paint(Graphics g) {
		if(!inited) {
			init();
			validate();
			inited = true;
		}
		update();
		
		super.paint(g);
    }
}
