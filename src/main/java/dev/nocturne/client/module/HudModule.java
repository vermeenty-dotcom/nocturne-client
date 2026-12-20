package dev.nocturne.client.module;

import dev.nocturne.client.gui.Theme;
import net.minecraft.client.gui.DrawContext;

/** A module that draws a movable box on the HUD. */
public abstract class HudModule extends Module {
    public int x, y;
    protected int width = 60, height = 14;

    protected HudModule(String name, String description, int x, int y, boolean enabledByDefault) {
        super(name, description, Category.HUD, enabledByDefault);
        this.x = x;
        this.y = y;
    }

    /** Draws the element at its position. {@code editor} is true inside the HUD editor. */
    public abstract void render(DrawContext ctx, boolean editor);

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isHovered(double mx, double my) {
        return mx >= x && mx <= x + width && my >= y && my <= y + height;
    }

    /** Draws a single-line pill with text, sizing the element to fit. */
    protected void drawLabel(DrawContext ctx, String text) {
        int w = mc.textRenderer.getWidth(text) + 10;
        width = w;
        height = 14;
        Theme.panel(ctx, x, y, w, height);
        ctx.drawTextWithShadow(mc.textRenderer, text, x + 5, y + 3, Theme.textColor());
    }
}
