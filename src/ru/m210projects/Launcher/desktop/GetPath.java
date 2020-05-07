package ru.m210projects.Launcher.desktop;

public class GetPath {
	
	public static String getPath(String game) {
	
	String path = null;
	
	switch(game) {
	
	case "Duke3D":	
	path = RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 434050", "InstallLocation"); //20th Anniversary Steam
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 225140", "InstallLocation"); if (path == null) { } else {path += "\\gameroot"; }; }; //Megaton Steam
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 359850", "InstallLocation"); if (path == null) { } else {path += "\\Duke Nukem 3D"; }; }; //3DR Anthology Steam
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\WOW6432Node\\GOG.com\\GOGDUKE3D", "PATH"); }; //GOG
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\GOG.com\\GOGDUKE3D", "PATH"); }; //GOG	
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\WOW6432Node\\3DRealms\\Anthology", ""); if (path == null) { } else {path += "\\Duke Nukem 3D"; }; }; //Anthology
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\3DRealms\\Anthology", ""); if (path == null) { } else {path += "\\Duke Nukem 3D"; }; }; //Anthology
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\WOW6432Node\\3DRealms\\Duke Nukem 3D", ""); }; //Anthology
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\3DRealms\\Duke Nukem 3D", ""); }; //Anthology
	break;
	
	case "Blood":	
	path = RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 299030", "InstallLocation"); //OUWB Steam
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\WOW6432Node\\GOG.com\\GOGONEUNITONEBLOOD", "PATH"); }; //OUWB GOG
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\GOG.com\\GOGONEUNITONEBLOOD", "PATH"); }; //OUWB GOG
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 1010750", "InstallLocation"); }; //FS Steam
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\WOW6432Node\\GOG.com\\Games\\1374469660", "path"); }; //FS GOG
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\GOG.com\\Games\\1374469660", "path"); }; //FS GOG
    break;
	
	case "SW":
	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 225160", "InstallLocation"); if (path == null) { } else {path += "\\gameroot"; }; //SW Redux Steam"
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\WOW6432Node\\GOG.com\\Games\\1618073558", "PATH"); }; //GOG Redux
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\GOG.com\\Games\\1618073558", "PATH"); }; //GOG Redux
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\WOW6432Node\\GOG.com\\GOGSHADOWARRIOR", "PATH"); }; //GOG Complete	
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\GOG.com\\GOGSHADOWARRIOR", "PATH"); }; //GOG Complete
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 238070", "InstallLocation"); if (path == null) { } else {path += "\\gameroot"; }; }; //Classic Steam"
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 358400", "InstallLocation"); if (path == null) { } else {path += "\\Shadow Warrior"; }; }; //Anthology Steam"
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\WOW6432Node\\3DRealms\\Anthology", ""); if (path == null) { } else {path += "\\Shadow Warrior"; }; }; //Anthology
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\3DRealms\\Anthology", "");	if (path == null) { } else {path += "\\Shadow Warrior"; }; }; //Anthology
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\WOW6432Node\\3DRealms\\Shadow Warrior", ""); }; //Anthology
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\SOFTWARE\\3DRealms\\Shadow Warrior", ""); }; //Anthology
	break;	
    
    case "RR":
    path = RegistryWin.readRegistry("HKLM\\Software\\WOW6432Node\\GOG.com\\GOGREDNECKRAMPAGE", "path"); //GOG
    if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\GOG.com\\GOGREDNECKRAMPAGE", "path"); }; //GOG
    if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 565550", "InstallLocation"); if (path == null) { } else {path += "\\Redneck"; }; }; //Steam
    break;
    
    case "RRRA":
    path = RegistryWin.readRegistry("HKLM\\Software\\WOW6432Node\\GOG.com\\GOGCREDNECKRIDESAGAIN", "path"); //GOG
    if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\GOG.com\\GOGCREDNECKRIDESAGAIN", "path"); }; //GOG
    if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 580940", "InstallLocation"); if (path == null) { } else {path += "\\AGAIN"; }; }; //Steam
    break;
    
    case "RDH":
    path = RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 580930", "InstallLocation"); if (path == null) { } else {path += "\\HUNTIN"; };	//Steam
    break;
    
	case "NAM":	
	path = RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 329650","InstallLocation"); if (path == null) { } else {path += "\\NAM"; }; //Steam
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\WOW6432Node\\GOG.com\\Games\\1575726518", "path"); }; //GOG
	if (path == null) {	path = RegistryWin.readRegistry("HKLM\\Software\\GOG.com\\Games\\1575726518", "path"); }; //GOG
    break;
    
	case "WWIIGI":	
	path = RegistryWin.readRegistry("HKLM\\Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\Steam App 376750","InstallLocation"); if (path == null) { } else {path += "\\WW2GI"; }; //Steam
    break;
	}
	
    return path;
    
}}
