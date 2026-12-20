package dev.nocturne.client.module.modules;

import dev.nocturne.client.module.Category;
import dev.nocturne.client.module.Module;
import dev.nocturne.client.setting.BoolSetting;
import dev.nocturne.client.setting.ModeSetting;
import dev.nocturne.client.setting.NumberSetting;

/** Accent colour, chroma text and panel opacity for the whole client. */
public class ThemeModule extends Module {
    public final ModeSetting accent = add(new ModeSetting("Accent", "Violet", "Violet", "Ice", "Rose", "Mint", "Gold", "Chroma"));
    public final BoolSetting chromaText = add(new BoolSetting("Chroma HUD text", false));
    public final NumberSetting opacity = add(new NumberSetting("Panel opacity", 0.7, 0.1, 1.0, 0.1));

    public ThemeModule() {
        super("Theme", "Accent colour, chroma and panel opacity.", Category.CLIENT, true);
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(true); // the theme is always on
    }
}
