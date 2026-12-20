package dev.nocturne.client.module.modules;

import dev.nocturne.client.module.Category;
import dev.nocturne.client.module.Module;
import dev.nocturne.client.setting.ModeSetting;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;

/** Leaves particles behind you as you move. Only you can see them. */
public class Trail extends Module {
    private final ModeSetting type = add(new ModeSetting("Particle", "Stars",
            "Stars", "Flame", "Soul", "Hearts", "Notes", "Snow", "Cherry"));

    public Trail() {
        super("Trail", "Particles follow your footsteps.", Category.COSMETICS, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        var v = mc.player.getVelocity();
        if (v.x * v.x + v.z * v.z < 0.001 && mc.player.isOnGround()) return;
        mc.world.addParticleClient(particle(), mc.player.getX(), mc.player.getY() + 0.1, mc.player.getZ(), 0, 0.01, 0);
    }

    private ParticleEffect particle() {
        return switch (type.get()) {
            case "Flame" -> ParticleTypes.FLAME;
            case "Soul" -> ParticleTypes.SOUL_FIRE_FLAME;
            case "Hearts" -> ParticleTypes.HEART;
            case "Notes" -> ParticleTypes.NOTE;
            case "Snow" -> ParticleTypes.SNOWFLAKE;
            case "Cherry" -> ParticleTypes.CHERRY_LEAVES;
            default -> ParticleTypes.END_ROD;
        };
    }
}
