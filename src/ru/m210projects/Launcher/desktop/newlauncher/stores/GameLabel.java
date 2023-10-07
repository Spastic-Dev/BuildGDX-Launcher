package ru.m210projects.Launcher.desktop.newlauncher.stores;

public class GameLabel {

    private final String label;
    private final String path;
    private final Store store;

    public GameLabel(Store store, String label, String path) {
        this.label = label;
        this.path = path;
        this.store = store;
    }

    public Store getStore() {
        return store;
    }

    public String getLabel() {
        return label;
    }

    public String getPath() {
        return path;
    }
}
