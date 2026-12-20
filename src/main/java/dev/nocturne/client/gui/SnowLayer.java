package dev.nocturne.client.gui;

import net.minecraft.client.gui.DrawContext;

import java.util.Random;

/** Falling snow drawn behind menus. */
public class SnowLayer {
    private static final int COUNT = 140;
    private final float[] x = new float[COUNT], y = new float[COUNT], speed = new float[COUNT], size = new float[COUNT], phase = new float[COUNT];
    private final Random random = new Random();
    private long last = System.nanoTime();
    private boolean seeded;

    public void render(DrawContext ctx, int width, int height) {
        long now = System.nanoTime();
        float dt = Math.min(0.05f, (now - last) / 1_000_000_000f);
        last = now;
        if (!seeded) {
            for (int i = 0; i < COUNT; i++) reset(i, width, height, true);
            seeded = true;
        }
        float time = now / 1_000_000_000f;
        for (int i = 0; i < COUNT; i++) {
            y[i] += speed[i] * dt;
            float sway = (float) Math.sin(time * 0.8f + phase[i]) * 8f;
            if (y[i] > height + 4) reset(i, width, height, false);
            int px = (int) (x[i] + sway), py = (int) y[i], s = (int) size[i];
            int alpha = 90 + (int) (size[i] * 50);
            ctx.fill(px, py, px + s, py + s, (Math.min(alpha, 230) << 24) | 0xFFFFFF);
        }
    }

    private void reset(int i, int width, int height, boolean anywhere) {
        x[i] = random.nextFloat() * width;
        y[i] = anywhere ? random.nextFloat() * height : -4;
        size[i] = 1 + random.nextInt(2);
        speed[i] = 12 + random.nextFloat() * 22 * size[i];
        phase[i] = random.nextFloat() * 6.28f;
    }
}
