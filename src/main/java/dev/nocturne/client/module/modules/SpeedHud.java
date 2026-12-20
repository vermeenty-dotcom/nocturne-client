package dev.nocturne.client.module.modules;

import dev.nocturne.client.module.HudModule;
import net.minecraft.client.gui.DrawContext;

public class SpeedHud extends HudModule {
    private double lastX, lastZ, speed;

    public SpeedHud() {
        super("Speed", "Shows how fast you move in blocks per second.", 4, 82, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        double dx = mc.player.getX() - lastX, dz = mc.player.getZ() - lastZ;
        double now = Math.sqrt(dx * dx + dz * dz) * 20.0;
        speed = now > 100 ? 0 : speed * 0.6 + now * 0.4; // smooth it, ignore teleports
        lastX = mc.player.getX();
        lastZ = mc.player.getZ();
    }

    @Override
    public void render(DrawContext ctx, boolean editor) {
        drawLabel(ctx, String.format("%.2f b/s", speed));
    }
}
