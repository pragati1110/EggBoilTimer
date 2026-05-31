package com.pragati.eggboiltimer;

public enum EggStage {
    SOFT("Soft Boiled", 360, "Runny yolk, set whites", "Tip: Lower egg gently into boiling water to avoid cracking!"),
    MEDIUM("Medium Boiled", 480, "Jammy, slightly runny yolk", "Tip: Roll the egg gently after cooling for easy peeling!"),
    HARD("Hard Boiled", 660, "Fully set yolk", "Tip: Older eggs peel easier than fresh ones!");

    public final String label;
    public final int durationSeconds;
    public final String description;
    public final String tip;

    EggStage(String label, int durationSeconds, String description, String tip) {
        this.label = label;
        this.durationSeconds = durationSeconds;
        this.description = description;
        this.tip = tip;
    }
}