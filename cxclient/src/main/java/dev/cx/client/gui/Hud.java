package dev.cx.client.gui;

import dev.cx.client.CxClient;
import dev.cx.client.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Hud {
    public static final int ACCENT = 0xFF7C5CFF;

    public static void render(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.options.hideGui || mc.player == null || CxClient.modules == null) return;

        g.drawString(mc.font, CxClient.NAME, 4, 4, ACCENT);

        List<Module> on = new ArrayList<>();
        for (Module m : CxClient.modules.all()) if (m.isEnabled()) on.add(m);
        on.sort(Comparator.comparingInt((Module m) -> mc.font.width(m.name)).reversed());

        int y = 4;
        int w = g.guiWidth();
        for (Module m : on) {
            int tw = mc.font.width(m.name);
            g.fill(w - tw - 8, y - 1, w - 2, y + 10, 0x90000000);
            g.fill(w - 2, y - 1, w, y + 10, ACCENT);
            g.drawString(mc.font, m.name, w - tw - 5, y + 1, 0xFFFFFFFF);
            y += 11;
        }
    }
}
