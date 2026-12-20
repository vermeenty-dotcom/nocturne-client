package dev.nocturne.client.gui;

import dev.nocturne.client.NocturneClient;
import dev.nocturne.client.module.modules.ThemeModule;
import net.minecraft.client.gui.DrawContext;

import java.awt.Color;

/** Colours and drawing helpers shared by every screen and HUD element. All colours are ARGB. */
public final class Theme {
    public static final int BG = 0xF00A0A0C;
    public static final int PANEL = 0xE0121216;
    public static final int PANEL_LIGHT = 0xE01B1B22;
    public static final int BORDER = 0x40FFFFFF;
    public static final int TEXT = 0xFFEDEDF2;
    public static final int TEXT_DIM = 0xFF8A8A98;

    private Theme() {}

    public static int accent() {
        ThemeModule theme = NocturneClient.modules().get(ThemeModule.class);
        if (theme == null) return 0xFF8B7CFF;
        return switch (theme.accent.get()) {
            case "Ice" -> 0xFF7CD4FF;
            case "Rose" -> 0xFFFF7CA8;
            case "Mint" -> 0xFF7CFFB2;
            case "Gold" -> 0xFFFFC857;
            case "Chroma" -> chroma(0);
            default -> 0xFF8B7CFF; // Violet
        };
    }

    public static int textColor() {
        ThemeModule theme = NocturneClient.modules().get(ThemeModule.class);
        if (theme != null && theme.chromaText.get()) return chroma(0);
        return TEXT;
    }

    /** A rainbow colour that moves over time; offset shifts the hue for wave effects. */
    public static int chroma(long offsetMs) {
        float hue = ((System.currentTimeMillis() + offsetMs) % 4000L) / 4000f;
        return 0xFF000000 | (Color.HSBtoRGB(hue, 0.55f, 1f) & 0xFFFFFF);
    }

    public static int withAlpha(int color, int alpha) {
        return (alpha << 24) | (color & 0xFFFFFF);
    }

    /** Dark glass box with a thin border and an accent line on the left. */
    public static void panel(DrawContext ctx, int x, int y, int w, int h) {
        ThemeModule theme = NocturneClient.modules().get(ThemeModule.class);
        int alpha = theme == null ? 0xB0 : (int) (theme.opacity.get() * 255);
        ctx.fill(x, y, x + w, y + h, withAlpha(0x0E0E12, alpha));
        outline(ctx, x, y, w, h, BORDER);
        ctx.fill(x, y, x + 1, y + h, accent());
    }

    public static void outline(DrawContext ctx, int x, int y, int w, int h, int color) {
        ctx.fill(x, y, x + w, y + 1, color);
        ctx.fill(x, y + h - 1, x + w, y + h, color);
        ctx.fill(x, y, x + 1, y + h, color);
        ctx.fill(x + w - 1, y, x + w, y + h, color);
    }

    /** iOS-style switch, 18x10. */
    public static void toggle(DrawContext ctx, int x, int y, boolean on) {
        int track = on ? accent() : 0xFF2A2A33;
        ctx.fill(x, y, x + 18, y + 10, track);
        int knobX = on ? x + 10 : x + 2;
        ctx.fill(knobX, y + 2, knobX + 6, y + 8, 0xFFFFFFFF);
    }
}
