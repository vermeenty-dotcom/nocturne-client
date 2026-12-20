package dev.nocturne.client.module.modules;

import dev.nocturne.client.module.Category;
import dev.nocturne.client.module.Module;
import net.minecraft.particle.ParticleTypes;

/** Draws a ring of particles on the ground each time you jump. */
public class JumpCircles extends Module {
    private boolean wasOnGround = true;

    public JumpCircles() {
        super("Jump Circles", "A glowing ring appears where you jump.", Category.COSMETICS, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        boolean onGround = mc.player.isOnGround();
        if (wasOnGround && !onGround && mc.player.getVelocity().y > 0.2) {
            double px = mc.player.getX(), py = mc.player.getY() + 0.05, pz = mc.player.getZ();
            int points = 24;
            for (int i = 0; i < points; i++) {
                double a = Math.PI * 2 * i / points;
                double dx = Math.cos(a), dz = Math.sin(a);
                mc.world.addParticleClient(ParticleTypes.END_ROD, px + dx * 0.6, py, pz + dz * 0.6,
                        dx * 0.06, 0, dz * 0.06);
            }
        }
        wasOnGround = onGround;
    }
}
