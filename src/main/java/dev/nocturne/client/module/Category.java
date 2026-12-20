package dev.nocturne.client.module;

public enum Category {
    HUD("HUD"),
    VISUALS("Visuals"),
    COSMETICS("Cosmetics"),
    CLIENT("Client");

    public final String title;

    Category(String title) {
        this.title = title;
    }
}
