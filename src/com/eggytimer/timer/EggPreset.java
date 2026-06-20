package com.eggytimer.timer;

public enum EggPreset {

    SOFT("Soft Boiled", 4 * 60, "Runny yolk, silky white"),
    MEDIUM("Medium Boiled", 7 * 60, "Jammy yolk, firm white"),
    HARD("Hard Boiled", 12 * 60, "Fully set yolk and white"),
    CUSTOM("Custom", 0, "Set your own time");

    private final String displayName;
    private final int seconds;
    private final String description;

    EggPreset(String displayName, int seconds, String description) {
        this.displayName = displayName;
        this.seconds = seconds;
        this.description = description;
    }

    public String getDisplayName() { return displayName; }
    public int getSeconds()        { return seconds; }
    public String getDescription() { return description; }
}