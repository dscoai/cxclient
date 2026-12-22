package dev.cx.client.module.impl;

import dev.cx.client.module.Module;
import dev.cx.client.module.NumberSetting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;

public class Esp extends Module {
    private final NumberSetting playersOnly = add(new NumberSetting("Players only", 1, 0, 1, 1));

    public Esp() { super("ESP", "Outlines entities through walls (glow effect)."); }

    @Override
    public void onTick() {
        if (mc.level == null) return;
        for (Entity e : mc.level.entitiesForRendering()) {
            if (e == mc.player || !(e instanceof LivingEntity) || e instanceof ArmorStand) continue;
            boolean want = !playersOnly.on() || e instanceof Player;
            e.setGlowingTag(want);
        }
    }

    @Override
    protected void onDisable() {
        if (mc.level == null) return;
        for (Entity e : mc.level.entitiesForRendering()) e.setGlowingTag(false);
    }
}
