package dev.nocturne.client.module.modules;

import dev.nocturne.client.module.HudModule;
import dev.nocturne.client.setting.BoolSetting;
import dev.nocturne.client.util.ClickCounter;
import net.minecraft.client.gui.DrawContext;

public class CpsHud extends HudModule {
    private final BoolSetting showRight = add(new BoolSetting("Right click", true));

    public CpsHud() {
        super("CPS", "Shows your clicks per second.", 4, 22, true);
    }

    @Override
    public void render(DrawContext ctx, boolean editor) {
        String text = showRight.get()
                ? ClickCounter.left() + " | " + ClickCounter.right() + " CPS"
                : ClickCounter.left() + " CPS";
        drawLabel(ctx, text);
    }
}
