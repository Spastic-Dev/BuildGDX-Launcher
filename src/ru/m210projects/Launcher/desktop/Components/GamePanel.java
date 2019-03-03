package ru.m210projects.Launcher.desktop.Components;

import static ru.m210projects.Build.FileHandle.Compat.toLowerCase;

import java.io.File;
import java.util.HashMap;

import ru.m210projects.Launcher.desktop.GameEntries.GameEntry;
import ru.m210projects.Launcher.desktop.GameEntries.ResFile;

public abstract class GamePanel extends FramePanel {
	
	private static final long serialVersionUID = 1L;
	
	protected GameEntry entry;
	protected String path;
	
	public GamePanel(GameEntry entry) {
		super(false);
		this.entry = entry;
	}

	public boolean checkResources(String path) {
		File directory = new File(path);
		
		File[] fList = directory.listFiles();
		if(fList == null)
			return false;
		
		HashMap<String, File> filesMap = new HashMap<String, File>();
		for (File file : fList) 
			filesMap.put(toLowerCase(file.getName()), file);
		
		ResFile[] resources = entry.getResourceFiles();
		for (int i = 0; i < resources.length; i++) {
			if (filesMap.get(resources[i].name) == null)
				return false;
		}

		return true;
	}

}
