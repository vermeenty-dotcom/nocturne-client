package dev.nocturne.client.module.modules;

import dev.nocturne.client.module.Category;
import dev.nocturne.client.module.Module;
import dev.nocturne.client.setting.ModeSetting;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;

/** A slowly spinning halo or spiral of particles around you. Cosmetic only. */
public class Aura extends Module {
    private final ModeSetting shape = add(new ModeSetting("Shape", "Halo", "Halo", "Spiral", "Orbit"));
    private final ModeSetting type = add(new ModeSetting("Particle", "Stars", "Stars", "Enchant", "Soul", "Glow"));
    private int age;

    public Aura() {
        super("Aura", "A halo, spiral or orbit of particles around you.", Category.COSMETICS, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        age++;
        double px = mc.player.getX(), py = mc.player.getY(), pz = mc.player.getZ();
        double a = age * 0.25;
        switch (shape.get()) {
            case "Halo" -> {
                for (int i = 0; i < 2; i++) {
                    double ang = a + i * Math.PI;
                    spawn(px + Math.cos(ang) * 0.35, py + mc.player.getHeight() + 0.25, pz + Math.sin(ang) * 0.35);
                }
            }
            case "Spiral" -> {
                double h = (age % 40) / 40.0 * mc.player.getHeight();
                spawn(px + Math.cos(a) * 0.7, py + h, pz + Math.sin(a) * 0.7);
            }
            default -> {
                for (int i = 0; i < 3; i++) {
                    double ang = a + i * Math.PI * 2 / 3;
                    spawn(px + Math.cos(ang) * 0.9, py + 1.0 + Math.sin(a * 0.5 + i) * 0.3, pz + Math.sin(ang) * 0.9);
                }
            }
        }
    }

    private void spawn(double x, double y, double z) {
        mc.world.addParticleClient(particle(), x, y, z, 0, 0, 0);
    }

    private ParticleEffect particle() {
        return switch (type.get()) {
            case "Enchant" -> ParticleTypes.ENCHANT;
            case "Soul" -> ParticleTypes.SOUL;
            case "Glow" -> ParticleTypes.GLOW;
            default -> ParticleTypes.END_ROD;
        };
    }
}
