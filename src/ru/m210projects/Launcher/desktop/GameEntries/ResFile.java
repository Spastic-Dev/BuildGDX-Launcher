package ru.m210projects.Launcher.desktop.GameEntries;

public class ResFile {
	
	public int checksum = -1;
	public long date = -1; //file.lastModified()
	public String name;
	
	public ResFile(String name)
	{
		this.name = name;
	}
	
	public ResFile(String name, long date, int checksum)
	{
		this.name = name;
		this.date = date;
		this.checksum = checksum;
	}
	
}
