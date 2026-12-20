package dev.nocturne.client.module.modules;

import dev.nocturne.client.module.Category;
import dev.nocturne.client.module.Module;
import dev.nocturne.client.setting.BoolSetting;
import net.minecraft.particle.ParticleTypes;

import java.time.LocalDate;
import java.time.Month;
import java.util.Random;

/** Snowy menus and gentle snowflakes around you. On by default from 1 December to 7 January. */
public class WinterMode extends Module {
    public final BoolSetting menuSnow = add(new BoolSetting("Snow in menus", true));
    public final BoolSetting worldSnow = add(new BoolSetting("Snowflakes in world", true));
    private final Random random = new Random();

    public WinterMode() {
        super("Winter Mode", "Snowfall in menus and around you.", Category.VISUALS, isSeason());
    }

    public static boolean isSeason() {
        LocalDate d = LocalDate.now();
        return d.getMonth() == Month.DECEMBER || (d.getMonth() == Month.JANUARY && d.getDayOfMonth() <= 7);
    }

    @Override
    public void onTick() {
        if (!worldSnow.get() || mc.player == null || mc.world == null) return;
        for (int i = 0; i < 3; i++) {
            double x = mc.player.getX() + (random.nextDouble() - 0.5) * 16;
            double y = mc.player.getY() + 4 + random.nextDouble() * 4;
            double z = mc.player.getZ() + (random.nextDouble() - 0.5) * 16;
            mc.world.addParticleClient(ParticleTypes.SNOWFLAKE, x, y, z, 0, -0.05, 0);
        }
    }
}
