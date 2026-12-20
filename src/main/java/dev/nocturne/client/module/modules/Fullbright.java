package dev.nocturne.client.module.modules;

import dev.nocturne.client.module.Category;
import dev.nocturne.client.module.Module;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

/** Lights up dark areas by giving your own client a hidden night vision effect. */
public class Fullbright extends Module {
    public Fullbright() {
        super("Fullbright", "See clearly in caves and at night.", Category.VISUALS, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        StatusEffectInstance current = mc.player.getStatusEffect(StatusEffects.NIGHT_VISION);
        if (current == null || current.getDuration() < 300) {
            mc.player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 1200, 0, false, false, false));
        }
    }

    @Override
    public void onDisable() {
        if (mc.player != null) mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
    }
}
