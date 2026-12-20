package dev.nocturne.client.module.modules;

import dev.nocturne.client.module.HudModule;
import dev.nocturne.client.setting.BoolSetting;
import net.minecraft.client.gui.DrawContext;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ClockHud extends HudModule {
    private static final DateTimeFormatter H24 = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter H12 = DateTimeFormatter.ofPattern("h:mm a");
    private final BoolSetting twelveHour = add(new BoolSetting("12-hour", false));

    public ClockHud() {
        super("Clock", "Shows your real-world time.", 4, 100, false);
    }

    @Override
    public void render(DrawContext ctx, boolean editor) {
        drawLabel(ctx, LocalTime.now().format(twelveHour.get() ? H12 : H24));
    }
}
