package dev.nocturne.client.module.modules;

import dev.nocturne.client.gui.Theme;
import dev.nocturne.client.module.HudModule;
import dev.nocturne.client.setting.BoolSetting;
import net.minecraft.client.gui.DrawContext;

public class CoordsHud extends HudModule {
    private final BoolSetting direction = add(new BoolSetting("Direction", true));
    private final BoolSetting biome = add(new BoolSetting("Biome", false));

    public CoordsHud() {
        super("Coordinates", "Shows your position, facing and biome.", 4, 40, true);
    }

    @Override
    public void render(DrawContext ctx, boolean editor) {
        if (mc.player == null) {
            drawLabel(ctx, "XYZ: 0 64 0");
            return;
        }
        var p = mc.player;
        String l1 = String.format("XYZ  %d  %d  %d", p.getBlockX(), p.getBlockY(), p.getBlockZ());
        String l2 = direction.get() ? "Facing  " + capitalize(p.getHorizontalFacing().asString()) : null;
        String l3 = null;
        if (biome.get() && mc.world != null) {
            l3 = mc.world.getBiome(p.getBlockPos()).getKey()
                    .map(k -> "Biome  " + capitalize(k.getValue().getPath().replace('_', ' ')))
                    .orElse(null);
        }
        int lines = 1 + (l2 != null ? 1 : 0) + (l3 != null ? 1 : 0);
        int w = mc.textRenderer.getWidth(l1);
        if (l2 != null) w = Math.max(w, mc.textRenderer.getWidth(l2));
        if (l3 != null) w = Math.max(w, mc.textRenderer.getWidth(l3));
        width = w + 10;
        height = lines * 10 + 4;
        Theme.panel(ctx, x, y, width, height);
        int ty = y + 3;
        ctx.drawTextWithShadow(mc.textRenderer, l1, x + 5, ty, Theme.textColor());
        if (l2 != null) ctx.drawTextWithShadow(mc.textRenderer, l2, x + 5, ty += 10, Theme.TEXT_DIM);
        if (l3 != null) ctx.drawTextWithShadow(mc.textRenderer, l3, x + 5, ty + 10, Theme.TEXT_DIM);
    }

    private static String capitalize(String s) {
        return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
