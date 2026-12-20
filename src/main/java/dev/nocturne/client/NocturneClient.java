package dev.nocturne.client;

import dev.nocturne.client.config.ConfigManager;
import dev.nocturne.client.gui.ClickGuiScreen;
import dev.nocturne.client.gui.HudEditorScreen;
import dev.nocturne.client.module.HudModule;
import dev.nocturne.client.module.ModuleManager;
import dev.nocturne.client.module.modules.Zoom;
import dev.nocturne.client.util.ClickCounter;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class NocturneClient implements ClientModInitializer {
    public static final String MOD_ID = "nocturne";
    public static final String VERSION = "1.0.0";

    private static ModuleManager modules;
    private static ConfigManager config;
    private static KeyBinding guiKey;
    private static KeyBinding zoomKey;

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();
        config = new ConfigManager(modules);
        config.load();

        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of(MOD_ID, "main"));
        guiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nocturne.gui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, category));
        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nocturne.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (guiKey.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new ClickGuiScreen());
            }
            Zoom zoom = modules.get(Zoom.class);
            if (zoom != null) zoom.update(zoomKey.isPressed());
            modules.tick();
        });

        HudElementRegistry.addLast(Identifier.of(MOD_ID, "hud"), (context, tickCounter) -> renderHud(context));

        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> config.save());
    }

    private static void renderHud(DrawContext context) {
        MinecraftClient mc = MinecraftClient.getInstance();
        ClickCounter.update();
        if (mc.options.hudHidden || mc.currentScreen instanceof HudEditorScreen) return;
        for (HudModule hud : modules.hud()) {
            if (hud.isEnabled()) hud.render(context, false);
        }
    }

    public static ModuleManager modules() {
        return modules;
    }

    public static ConfigManager config() {
        return config;
    }
}
