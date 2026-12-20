package dev.nocturne.client.module.modules;

import dev.nocturne.client.gui.Theme;
import dev.nocturne.client.module.HudModule;
import dev.nocturne.client.setting.BoolSetting;
import dev.nocturne.client.util.ClickCounter;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;

public class KeystrokesHud extends HudModule {
    private static final int KEY = 20, GAP = 2;
    private final BoolSetting mouse = add(new BoolSetting("Mouse buttons", true));
    private final BoolSetting space = add(new BoolSetting("Space bar", true));

    public KeystrokesHud() {
        super("Keystrokes", "Shows WASD, mouse and space presses.", 4, 120, true);
    }

    @Override
    public void render(DrawContext ctx, boolean editor) {
        int full = KEY * 3 + GAP * 2;
        int cy = y;
        key(ctx, mc.options.forwardKey, "W", x + KEY + GAP, cy, KEY, KEY);
        cy += KEY + GAP;
        key(ctx, mc.options.leftKey, "A", x, cy, KEY, KEY);
        key(ctx, mc.options.backKey, "S", x + KEY + GAP, cy, KEY, KEY);
        key(ctx, mc.options.rightKey, "D", x + (KEY + GAP) * 2, cy, KEY, KEY);
        cy += KEY + GAP;
        if (mouse.get()) {
            int half = (full - GAP) / 2;
            key(ctx, mc.options.attackKey, "LMB " + ClickCounter.left(), x, cy, half, KEY);
            key(ctx, mc.options.useKey, "RMB " + ClickCounter.right(), x + half + GAP, cy, half, KEY);
            cy += KEY + GAP;
        }
        if (space.get()) {
            key(ctx, mc.options.jumpKey, "\u2014", x, cy, full, 12);
            cy += 12 + GAP;
        }
        width = full;
        height = cy - y - GAP;
    }

    private void key(DrawContext ctx, KeyBinding bind, String label, int kx, int ky, int w, int h) {
        boolean down = bind.isPressed();
        ctx.fill(kx, ky, kx + w, ky + h, down ? Theme.withAlpha(Theme.accent(), 0xC0) : 0xA00E0E12);
        Theme.outline(ctx, kx, ky, w, h, Theme.BORDER);
        int tw = mc.textRenderer.getWidth(label);
        ctx.drawTextWithShadow(mc.textRenderer, label, kx + (w - tw) / 2, ky + (h - 8) / 2,
                down ? 0xFFFFFFFF : Theme.textColor());
    }
}
