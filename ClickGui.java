package dev.cx.client.gui;

import dev.cx.client.CxClient;
import dev.cx.client.module.Module;
import dev.cx.client.module.NumberSetting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import java.util.HashSet;
import java.util.Set;

/**
 * Single-panel click GUI.
 *  - Left click a module: toggle it.   - Right click a module: show/hide its settings.
 *  - Left click a setting: increase.   - Right click a setting: decrease.
 * Mouse buttons are polled through GLFW so this does not depend on Screen input signatures.
 */
public class ClickGui extends Screen {
    private static final int X = 20, Y = 20, W = 160, ROW = 14;
    private final Set<Module> expanded = new HashSet<>();
    private boolean prevLeft, prevRight;

    public ClickGui() {
        super(Component.literal(CxClient.NAME));
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float delta) {
        long win = GLFW.glfwGetCurrentContext();
        boolean left = GLFW.glfwGetMouseButton(win, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        boolean right = GLFW.glfwGetMouseButton(win, GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
        boolean clickL = left && !prevLeft;
        boolean clickR = right && !prevRight;
        prevLeft = left;
        prevRight = right;

        g.fill(0, 0, g.guiWidth(), g.guiHeight(), 0x66000000);

        // title bar
        g.fill(X, Y, X + W, Y + ROW, Hud.ACCENT);
        g.drawString(font, CxClient.NAME, X + 4, Y + 3, 0xFFFFFFFF);

        int y = Y + ROW;
        for (Module m : CxClient.modules.all()) {
            boolean hover = inside(mx, my, X, y, W, ROW);
            int bg = hover ? 0xE0303040 : 0xE0202028;
            g.fill(X, y, X + W, y + ROW, bg);
            if (m.isEnabled()) g.fill(X, y, X + 2, y + ROW, Hud.ACCENT);
            g.drawString(font, m.name, X + 6, y + 3, m.isEnabled() ? 0xFFFFFFFF : 0xFF9A9AA8);
            if (!m.settings.isEmpty()) {
                g.drawString(font, expanded.contains(m) ? "-" : "+", X + W - 10, y + 3, 0xFF9A9AA8);
            }
            if (hover) {
                if (clickL) m.toggle();
                if (clickR && !m.settings.isEmpty()) {
                    if (!expanded.remove(m)) expanded.add(m);
                }
            }
            y += ROW;

            if (expanded.contains(m)) {
                for (NumberSetting s : m.settings) {
                    boolean sh = inside(mx, my, X, y, W, ROW);
                    g.fill(X, y, X + W, y + ROW, sh ? 0xE0282834 : 0xE01A1A22);
                    g.drawString(font, s.name, X + 12, y + 3, 0xFFB8B8C8);
                    String v = s.display();
                    g.drawString(font, v, X + W - 6 - font.width(v), y + 3, 0xFFFFFFFF);
                    if (sh && (clickL || clickR)) {
                        s.bump(clickL ? 1 : -1);
                        dev.cx.client.util.Config.save();
                    }
                    y += ROW;
                }
            }
        }

        g.drawString(font, "Right Shift: close  |  LMB toggle / +   RMB settings / -",
                X, y + 6, 0xFF8A8A98);
    }

    private static boolean inside(int mx, int my, int x, int y, int w, int h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }
}
