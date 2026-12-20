package dev.nocturne.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import java.util.List;

public class ModeSetting extends Setting {
    private final List<String> modes;
    private int index;

    public ModeSetting(String name, String defaultMode, String... modes) {
        super(name);
        this.modes = List.of(modes);
        this.index = Math.max(0, this.modes.indexOf(defaultMode));
    }

    public String get() {
        return modes.get(index);
    }

    public boolean is(String mode) {
        return get().equalsIgnoreCase(mode);
    }

    @Override
    public String display() {
        return get();
    }

    @Override
    public void click(int button) {
        int step = button == 1 ? -1 : 1;
        index = Math.floorMod(index + step, modes.size());
    }

    @Override
    public JsonElement save() {
        return new JsonPrimitive(get());
    }

    @Override
    public void load(JsonElement element) {
        if (element != null && element.isJsonPrimitive()) {
            int i = modes.indexOf(element.getAsString());
            if (i >= 0) index = i;
        }
    }
}
