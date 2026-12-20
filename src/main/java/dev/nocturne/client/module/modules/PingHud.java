package dev.nocturne.client.module.modules;

import dev.nocturne.client.module.HudModule;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;

public class PingHud extends HudModule {
    public PingHud() {
        super("Ping", "Shows your latency to the server.", 4, 64, false);
    }

    @Override
    public void render(DrawContext ctx, boolean editor) {
        int ping = 0;
        if (mc.player != null && mc.getNetworkHandler() != null) {
            PlayerListEntry entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            if (entry != null) ping = entry.getLatency();
        }
        drawLabel(ctx, ping + " ms");
    }
}
