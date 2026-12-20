package dev.nocturne.client.setting;

import com.google.gson.JsonElement;

public abstract class Setting {
    private final String name;

    protected Setting(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /** Text shown on the right of the setting row. */
    public abstract String display();

    /** Called when the row is clicked. */
    public abstract void click(int button);

    public abstract JsonElement save();

    public abstract void load(JsonElement element);
}
