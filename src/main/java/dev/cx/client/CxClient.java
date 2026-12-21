package dev.cx.client;

import dev.cx.client.gui.ClickGui;
import dev.cx.client.gui.Hud;
import dev.cx.client.module.ModuleManager;
import dev.cx.client.util.Config;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class CxClient implements ClientModInitializer {
    public static final String NAME = "CX Client";
    public static final int GUI_KEY = GLFW.GLFW_KEY_RIGHT_SHIFT;

    public static ModuleManager modules;
    private boolean guiKeyWasDown;

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();
        Config.load();

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            handleGuiKey(mc);
            if (mc.player != null && mc.level != null) modules.tick();
        });

        HudRenderCallback.EVENT.register((graphics, tickCounter) -> Hud.render(graphics));
    }

    private void handleGuiKey(Minecraft mc) {
        boolean down = GLFW.glfwGetKey(GLFW.glfwGetCurrentContext(), GUI_KEY) == GLFW.GLFW_PRESS;
        if (down && !guiKeyWasDown) {
            if (mc.screen == null) mc.setScreen(new ClickGui());
            else if (mc.screen instanceof ClickGui) mc.setScreen(null);
        }
        guiKeyWasDown = down;
    }
}
