package dev.nocturne.client.module.modules;

import dev.nocturne.client.gui.Theme;
import dev.nocturne.client.module.HudModule;
import dev.nocturne.client.setting.BoolSetting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class ArmorHud extends HudModule {
    private static final EquipmentSlot[] SLOTS = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.MAINHAND
    };
    private final BoolSetting durability = add(new BoolSetting("Durability %", true));

    public ArmorHud() {
        super("Armor", "Shows your armour and held item with durability.", 4, 200, false);
    }

    @Override
    public void render(DrawContext ctx, boolean editor) {
        width = durability.get() ? 58 : 26;
        height = SLOTS.length * 18 + 4;
        Theme.panel(ctx, x, y, width, height);
        for (int i = 0; i < SLOTS.length; i++) {
            ItemStack stack = mc.player == null ? ItemStack.EMPTY : mc.player.getEquippedStack(SLOTS[i]);
            if (editor && stack.isEmpty()) stack = new ItemStack(i == 4 ? Items.DIAMOND_SWORD : Items.DIAMOND_CHESTPLATE);
            int iy = y + 3 + i * 18;
            ctx.drawItem(stack, x + 5, iy);
            ctx.drawStackOverlay(mc.textRenderer, stack, x + 5, iy);
            if (durability.get() && stack.isDamageable()) {
                int pct = Math.round(100f * (stack.getMaxDamage() - stack.getDamage()) / stack.getMaxDamage());
                int color = pct > 50 ? 0xFF7CFFB2 : pct > 20 ? 0xFFFFC857 : 0xFFFF6B6B;
                ctx.drawTextWithShadow(mc.textRenderer, pct + "%", x + 25, iy + 4, color);
            }
        }
    }
}
