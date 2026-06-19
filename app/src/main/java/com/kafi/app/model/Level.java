package com.kafi.app.model;

public class Level {
    private String id;
    private String title;
    private String description;
    private int iconRes;
    private boolean isLocked;

    public Level(String id, String title, String description, int iconRes, boolean isLocked) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.iconRes = iconRes;
        this.isLocked = isLocked;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getIconRes() { return iconRes; }
    public boolean isLocked() { return isLocked; }
    public void setLocked(boolean locked) { isLocked = locked; }
}
