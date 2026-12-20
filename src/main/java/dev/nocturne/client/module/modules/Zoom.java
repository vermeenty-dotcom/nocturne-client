package dev.nocturne.client.module.modules;

import dev.nocturne.client.module.Category;
import dev.nocturne.client.module.Module;
import dev.nocturne.client.setting.BoolSetting;

/** Hold the zoom key (C by default) to zoom in, like OptiFine. */
public class Zoom extends Module {
    private final BoolSetting smooth = add(new BoolSetting("Cinematic camera", true));
    private boolean zooming;
    private int savedFov;
    private boolean savedSmooth;

    public Zoom() {
        super("Zoom", "Hold C to zoom in.", Category.VISUALS, true);
    }

    /** Called every tick with whether the zoom key is held. */
    public void update(boolean held) {
        boolean want = held && isEnabled() && mc.currentScreen == null;
        if (want && !zooming) {
            zooming = true;
            savedFov = mc.options.getFov().getValue();
            savedSmooth = mc.options.smoothCameraEnabled;
            mc.options.getFov().setValue(30);
            if (smooth.get()) mc.options.smoothCameraEnabled = true;
        } else if (!want && zooming) {
            zooming = false;
            mc.options.getFov().setValue(savedFov);
            mc.options.smoothCameraEnabled = savedSmooth;
        }
    }

    @Override
    public void onDisable() {
        update(false);
    }
}
