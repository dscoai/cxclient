package dev.cx.client.module;

import dev.cx.client.util.Config;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;

public abstract class Module {
    protected static final Minecraft mc = Minecraft.getInstance();

    public final String name;
    public final String description;
    public final List<NumberSetting> settings = new ArrayList<>();
    private boolean enabled;

    protected Module(String name, String description) {
        this.name = name;
        this.description = description;
    }

    protected NumberSetting add(NumberSetting s) {
        settings.add(s);
        return s;
    }

    public boolean isEnabled() { return enabled; }

    public void toggle() { setEnabled(!enabled); }

    public void setEnabled(boolean value) {
        if (value == enabled) return;
        enabled = value;
        if (value) onEnable(); else onDisable();
        Config.save();
    }

    /** Used when loading the config: no callbacks, onTick picks it up. */
    public void loadEnabled(boolean value) { enabled = value; }

    protected void onEnable() {}
    protected void onDisable() {}
    public void onTick() {}
}
