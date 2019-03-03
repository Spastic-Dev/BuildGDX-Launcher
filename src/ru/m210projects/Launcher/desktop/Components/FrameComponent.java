package ru.m210projects.Launcher.desktop.Components;

import ru.m210projects.Launcher.desktop.Components.Buttons.GameButton;

public class FrameComponent {
	
	public FramePanel panel;
	public GameButton button;
	
	public FrameComponent(GameButton button, FramePanel panel)
	{
		this.button = button;
		this.panel = panel;
	}
	
}
