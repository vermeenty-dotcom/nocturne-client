package dev.nocturne.client.module.modules;

import dev.nocturne.client.module.HudModule;
import net.minecraft.client.gui.DrawContext;

public class FpsHud extends HudModule {
    public FpsHud() {
        super("FPS", "Shows your frames per second.", 4, 4, true);
    }

    @Override
    public void render(DrawContext ctx, boolean editor) {
        drawLabel(ctx, mc.getCurrentFps() + " FPS");
    }
}
