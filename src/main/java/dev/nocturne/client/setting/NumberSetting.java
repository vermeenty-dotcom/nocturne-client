package dev.nocturne.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

/** A number that steps up with left click and down with right click. */
public class NumberSetting extends Setting {
    private final double min, max, step;
    private double value;

    public NumberSetting(String name, double value, double min, double max, double step) {
        super(name);
        this.value = value;
        this.min = min;
        this.max = max;
        this.step = step;
    }

    public double get() {
        return value;
    }

    public int getInt() {
        return (int) Math.round(value);
    }

    @Override
    public String display() {
        return step >= 1 ? String.valueOf(getInt()) : String.format("%.1f", value);
    }

    @Override
    public void click(int button) {
        value += button == 1 ? -step : step;
        if (value > max) value = min;
        if (value < min) value = max;
        value = Math.round(value / step) * step;
    }

    @Override
    public JsonElement save() {
        return new JsonPrimitive(value);
    }

    @Override
    public void load(JsonElement element) {
        if (element != null && element.isJsonPrimitive()) {
            value = Math.max(min, Math.min(max, element.getAsDouble()));
        }
    }
}
