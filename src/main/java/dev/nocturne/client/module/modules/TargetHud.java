package dev.nocturne.client.module.modules;

import dev.nocturne.client.gui.Theme;
import dev.nocturne.client.module.HudModule;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;

/** Shows the name and health of the mob or player under your crosshair. */
public class TargetHud extends HudModule {
    private LivingEntity last;
    private long lastSeen;
    private float shownHealth;

    public TargetHud() {
        super("Target HUD", "Shows the name and health of what you're looking at.", 200, 200, false);
    }

    @Override
    public void render(DrawContext ctx, boolean editor) {
        Entity looked = mc.targetedEntity;
        if (looked instanceof LivingEntity living && living.isAlive()) {
            last = living;
            lastSeen = System.currentTimeMillis();
        }
        boolean show = last != null && System.currentTimeMillis() - lastSeen < 1500 && last.isAlive();
        width = 120;
        height = 30;
        if (!show && !editor) return;

        String name = show ? last.getName().getString() : "Target";
        float hp = show ? last.getHealth() : 14;
        float max = show ? Math.max(1, last.getMaxHealth()) : 20;
        shownHealth += (hp - shownHealth) * 0.15f;
        if (Math.abs(shownHealth - hp) > max) shownHealth = hp;

        Theme.panel(ctx, x, y, width, height);
        ctx.drawTextWithShadow(mc.textRenderer, name, x + 6, y + 4, Theme.textColor());
        String hpText = String.format("%.1f \u2764", hp);
        ctx.drawTextWithShadow(mc.textRenderer, hpText, x + width - 6 - mc.textRenderer.getWidth(hpText), y + 4, 0xFFFF7C9C);
        int barW = width - 12;
        ctx.fill(x + 6, y + 18, x + 6 + barW, y + 24, 0xFF25252D);
        int fillW = (int) (barW * Math.max(0, Math.min(1, shownHealth / max)));
        ctx.fill(x + 6, y + 18, x + 6 + fillW, y + 24, Theme.accent());
    }
}
