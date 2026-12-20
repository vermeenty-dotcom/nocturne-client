package dev.nocturne.client.gui;

import dev.nocturne.client.NocturneClient;
import dev.nocturne.client.module.Category;
import dev.nocturne.client.module.Module;
import dev.nocturne.client.module.modules.ThemeModule;
import dev.nocturne.client.module.modules.WinterMode;
import dev.nocturne.client.setting.Setting;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.IntConsumer;

/** The main menu, opened with Right Shift. */
public class ClickGuiScreen extends Screen {
    private static final int W = 380, H = 240, SIDEBAR = 104, ROW = 28, SETTING_ROW = 16;

    private static Category selected = Category.HUD;
    private static final Set<String> expanded = new HashSet<>();

    private record Hit(int x, int y, int w, int h, IntConsumer action) {
        boolean contains(double mx, double my) {
            return mx >= x && mx < x + w && my >= y && my < y + h;
        }
    }

    private final List<Hit> hits = new ArrayList<>();
    private final SnowLayer snow = new SnowLayer();
    private final long openedAt = System.currentTimeMillis();
    private double scroll, scrollTarget;

    public ClickGuiScreen() {
        super(Text.literal("Nocturne"));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        // drawn in render() so it looks the same on every game version
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        hits.clear();
        ctx.fill(0, 0, width, height, 0x99000000);
        WinterMode winter = NocturneClient.modules().get(WinterMode.class);
        boolean snowy = winter != null && winter.isEnabled() && winter.menuSnow.get();
        if (snowy) snow.render(ctx, width, height);

        float t = Math.min(1f, (System.currentTimeMillis() - openedAt) / 200f);
        float ease = 1 - (1 - t) * (1 - t) * (1 - t);
        int x0 = (width - W) / 2;
        int y0 = (height - H) / 2 + (int) ((1 - ease) * 18);
        int accent = Theme.accent();

        // window
        ctx.fill(x0 - 1, y0 - 1, x0 + W + 1, y0 + H + 1, Theme.withAlpha(accent, 0x50));
        ctx.fill(x0, y0, x0 + W, y0 + H, Theme.BG);

        // sidebar
        ctx.fill(x0, y0, x0 + SIDEBAR, y0 + H, 0xFF0D0D11);
        ctx.fill(x0 + SIDEBAR, y0, x0 + SIDEBAR + 1, y0 + H, 0x20FFFFFF);
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(x0 + 12, y0 + 12);
        ctx.getMatrices().scale(1.5f, 1.5f);
        ctx.drawTextWithShadow(textRenderer, (snowy ? "\u2744 " : "") + "Nocturne", 0, 0, accent);
        ctx.getMatrices().popMatrix();
        ctx.drawText(textRenderer, "client v" + NocturneClient.VERSION, x0 + 12, y0 + 28, Theme.TEXT_DIM, false);

        int cy = y0 + 50;
        for (Category c : Category.values()) {
            boolean sel = c == selected;
            boolean hov = inside(mouseX, mouseY, x0 + 6, cy, SIDEBAR - 12, 18);
            if (sel) {
                ctx.fill(x0 + 6, cy, x0 + SIDEBAR - 6, cy + 18, Theme.withAlpha(accent, 0x30));
                ctx.fill(x0 + 6, cy, x0 + 8, cy + 18, accent);
            } else if (hov) {
                ctx.fill(x0 + 6, cy, x0 + SIDEBAR - 6, cy + 18, 0x14FFFFFF);
            }
            ctx.drawText(textRenderer, c.title, x0 + 14, cy + 5, sel ? Theme.TEXT : Theme.TEXT_DIM, false);
            final Category cat = c;
            hits.add(new Hit(x0 + 6, cy, SIDEBAR - 12, 18, b -> {
                selected = cat;
                scroll = scrollTarget = 0;
            }));
            cy += 21;
        }

        // Edit HUD button
        int bx = x0 + 8, by = y0 + H - 28, bw = SIDEBAR - 16;
        boolean bh = inside(mouseX, mouseY, bx, by, bw, 18);
        ctx.fill(bx, by, bx + bw, by + 18, bh ? accent : Theme.withAlpha(accent, 0xB0));
        String edit = "Edit HUD";
        ctx.drawText(textRenderer, edit, bx + (bw - textRenderer.getWidth(edit)) / 2, by + 5, 0xFFFFFFFF, false);
        hits.add(new Hit(bx, by, bw, 18, b -> client.setScreen(new HudEditorScreen())));

        // content
        int cx = x0 + SIDEBAR + 10, cw = W - SIDEBAR - 20;
        ctx.drawText(textRenderer, selected.title, cx, y0 + 12, Theme.TEXT, false);
        ctx.drawText(textRenderer, "Left click: toggle   Right click: settings", cx, y0 + 24, Theme.TEXT_DIM, false);

        int top = y0 + 38, bottom = y0 + H - 8;
        List<Module> list = NocturneClient.modules().byCategory(selected);
        int contentHeight = 0;
        for (Module m : list) {
            contentHeight += ROW + 4;
            if (expanded.contains(m.getName())) contentHeight += m.getSettings().size() * SETTING_ROW + 4;
        }
        double maxScroll = Math.max(0, contentHeight - (bottom - top));
        scrollTarget = Math.max(0, Math.min(maxScroll, scrollTarget));
        scroll += (scrollTarget - scroll) * 0.35;

        ctx.enableScissor(cx - 2, top, cx + cw + 2, bottom);
        int ry = top - (int) scroll;
        for (Module m : list) {
            boolean open = expanded.contains(m.getName());
            boolean hov = inside(mouseX, mouseY, cx, ry, cw, ROW) && mouseY >= top && mouseY < bottom;
            ctx.fill(cx, ry, cx + cw, ry + ROW, hov ? Theme.PANEL_LIGHT : Theme.PANEL);
            if (m.isEnabled()) ctx.fill(cx, ry, cx + 2, ry + ROW, accent);
            ctx.drawText(textRenderer, m.getName(), cx + 8, ry + 5, Theme.TEXT, false);
            String desc = textRenderer.trimToWidth(m.getDescription(), cw - 60);
            ctx.drawText(textRenderer, desc, cx + 8, ry + 16, Theme.TEXT_DIM, false);
            boolean alwaysOn = m instanceof ThemeModule;
            if (!alwaysOn) Theme.toggle(ctx, cx + cw - 26, ry + 9, m.isEnabled());
            if (!m.getSettings().isEmpty()) {
                String arrow = open ? "\u25B4" : "\u25BE";
                ctx.drawText(textRenderer, arrow, cx + cw - (alwaysOn ? 14 : 38), ry + 10, Theme.TEXT_DIM, false);
            }
            final Module mod = m;
            addClipped(cx, ry, cw, ROW, top, bottom, b -> {
                if (b == 1 || alwaysOn) toggleExpanded(mod);
                else mod.toggle();
            });
            ry += ROW + 2;

            if (open) {
                for (Setting s : m.getSettings()) {
                    boolean sh = inside(mouseX, mouseY, cx + 10, ry, cw - 10, SETTING_ROW);
                    ctx.fill(cx + 10, ry, cx + cw, ry + SETTING_ROW, sh ? 0xC0202028 : 0xC0141419);
                    ctx.drawText(textRenderer, s.getName(), cx + 16, ry + 4, Theme.TEXT_DIM, false);
                    String val = s.display();
                    int vc = "On".equals(val) ? accent : "Off".equals(val) ? 0xFF5A5A66 : Theme.TEXT;
                    ctx.drawText(textRenderer, val, cx + cw - 8 - textRenderer.getWidth(val), ry + 4, vc, false);
                    final Setting set = s;
                    addClipped(cx + 10, ry, cw - 10, SETTING_ROW, top, bottom, set::click);
                    ry += SETTING_ROW;
                }
                ry += 4;
            }
            ry += 2;
        }
        ctx.disableScissor();

        // scrollbar
        if (maxScroll > 0) {
            int trackH = bottom - top;
            int barH = Math.max(16, (int) (trackH * (trackH / (double) contentHeight)));
            int barY = top + (int) ((trackH - barH) * (scroll / maxScroll));
            ctx.fill(x0 + W - 5, barY, x0 + W - 3, barY + barH, Theme.withAlpha(accent, 0xA0));
        }
    }

    private void addClipped(int x, int y, int w, int h, int top, int bottom, IntConsumer action) {
        int y1 = Math.max(y, top), y2 = Math.min(y + h, bottom);
        if (y2 > y1) hits.add(new Hit(x, y1, w, y2 - y1, action));
    }

    private static void toggleExpanded(Module m) {
        if (!expanded.remove(m.getName())) expanded.add(m.getName());
    }

    private static boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        for (int i = hits.size() - 1; i >= 0; i--) {
            Hit hit = hits.get(i);
            if (hit.contains(click.x(), click.y())) {
                hit.action().accept(click.button());
                return true;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        scrollTarget -= verticalAmount * 24;
        return true;
    }

    @Override
    public void removed() {
        NocturneClient.config().save();
    }
}
