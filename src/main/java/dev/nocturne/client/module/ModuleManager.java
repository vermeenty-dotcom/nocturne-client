package dev.nocturne.client.module;

import dev.nocturne.client.module.modules.*;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        // HUD
        modules.add(new FpsHud());
        modules.add(new CpsHud());
        modules.add(new KeystrokesHud());
        modules.add(new CoordsHud());
        modules.add(new ArmorHud());
        modules.add(new PingHud());
        modules.add(new SpeedHud());
        modules.add(new ClockHud());
        modules.add(new TargetHud());
        // Visuals
        modules.add(new Fullbright());
        modules.add(new Zoom());
        modules.add(new WinterMode());
        // Cosmetics
        modules.add(new Trail());
        modules.add(new JumpCircles());
        modules.add(new Aura());
        // Client
        modules.add(new ThemeModule());
    }

    public List<Module> all() {
        return modules;
    }

    public List<Module> byCategory(Category category) {
        return modules.stream().filter(m -> m.getCategory() == category).toList();
    }

    public List<HudModule> hud() {
        List<HudModule> list = new ArrayList<>();
        for (Module m : modules) if (m instanceof HudModule h) list.add(h);
        return list;
    }

    @SuppressWarnings("unchecked")
    public <T extends Module> T get(Class<T> type) {
        for (Module m : modules) if (type.isInstance(m)) return (T) m;
        return null;
    }

    public Module byName(String name) {
        for (Module m : modules) if (m.getName().equalsIgnoreCase(name)) return m;
        return null;
    }

    public void tick() {
        for (Module m : modules) if (m.isEnabled()) m.onTick();
    }
}
