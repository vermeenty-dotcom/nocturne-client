package dev.nocturne.client.gui;

import dev.nocturne.client.NocturneClient;
import dev.nocturne.client.module.HudModule;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/** Drag HUD elements around. Right click an element to hide it. Esc returns to the menu. */
public class HudEditorScreen extends Screen {
    private static final int SNAP = 4;
    private HudModule dragging;
    private int offsetX, offsetY;

    public HudEditorScreen() {
        super(Text.literal("Edit HUD"));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0x55000000);
        int accent = Theme.accent();

        // drag with the left button held
        if (dragging != null) {
            boolean held = GLFW.glfwGetMouseButton(client.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
            if (!held) {
                dragging = null;
            } else {
                int nx = mouseX - offsetX, ny = mouseY - offsetY;
                int w = dragging.getWidth(), h = dragging.getHeight();
                // snap to screen edges and centre
                if (Math.abs(nx) < SNAP) nx = 0;
                if (Math.abs(ny) < SNAP) ny = 0;
                if (Math.abs(nx + w - width) < SNAP) nx = width - w;
                if (Math.abs(ny + h - height) < SNAP) ny = height - h;
                boolean centreX = Math.abs(nx + w / 2 - width / 2) < SNAP;
                if (centreX) nx = width / 2 - w / 2;
                dragging.x = Math.max(0, Math.min(width - w, nx));
                dragging.y = Math.max(0, Math.min(height - h, ny));
                if (centreX) ctx.fill(width / 2, 0, width / 2 + 1, height, Theme.withAlpha(accent, 0x80));
            }
        }

        for (HudModule hud : NocturneClient.modules().hud()) {
            if (!hud.isEnabled()) continue;
            hud.render(ctx, true);
            boolean hov = hud == dragging || hud.isHovered(mouseX, mouseY);
            Theme.outline(ctx, hud.x - 2, hud.y - 2, hud.getWidth() + 4, hud.getHeight() + 4,
                    hov ? accent : 0x50FFFFFF);
            if (hov) ctx.drawText(textRenderer, hud.getName(), hud.x, hud.y - 11, accent, true);
        }

        String help = "Drag to move  \u2022  Right click to hide  \u2022  Esc to go back";
        int hw = textRenderer.getWidth(help) + 16;
        Theme.panel(ctx, (width - hw) / 2, height - 30, hw, 18);
        ctx.drawText(textRenderer, help, (width - hw) / 2 + 8, height - 25, Theme.TEXT, false);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        var list = NocturneClient.modules().hud();
        for (int i = list.size() - 1; i >= 0; i--) {
            HudModule hud = list.get(i);
            if (!hud.isEnabled() || !hud.isHovered(click.x(), click.y())) continue;
            if (click.button() == 1) {
                hud.setEnabled(false);
            } else {
                dragging = hud;
                offsetX = (int) click.x() - hud.x;
                offsetY = (int) click.y() - hud.y;
            }
            return true;
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public void close() {
        client.setScreen(new ClickGuiScreen());
    }

    @Override
    public void removed() {
        NocturneClient.config().save();
    }
}
