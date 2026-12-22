package dev.cx.client.module.impl;

import dev.cx.client.module.Module;
import dev.cx.client.module.NumberSetting;
import net.minecraft.world.phys.Vec3;

public class Flight extends Module {
    private final NumberSetting speed = add(new NumberSetting("Speed", 1.0, 0.1, 5.0, 0.1));

    public Flight() { super("Flight", "Fly freely. Space = up, Shift = down."); }

    @Override
    public void onTick() {
        var p = mc.player;
        if (p == null) return;

        double yaw = Math.toRadians(p.getYRot());
        double fx = -Math.sin(yaw), fz = Math.cos(yaw);   // forward
        double lx = Math.cos(yaw), lz = Math.sin(yaw);    // left

        double mx = 0, mz = 0;
        if (mc.options.keyUp.isDown())    { mx += fx; mz += fz; }
        if (mc.options.keyDown.isDown())  { mx -= fx; mz -= fz; }
        if (mc.options.keyLeft.isDown())  { mx += lx; mz += lz; }
        if (mc.options.keyRight.isDown()) { mx -= lx; mz -= lz; }

        double len = Math.sqrt(mx * mx + mz * mz);
        if (len > 0) { mx = mx / len * speed.get(); mz = mz / len * speed.get(); }

        double my = 0;
        if (mc.options.keyJump.isDown())  my += speed.get();
        if (mc.options.keyShift.isDown()) my -= speed.get();

        p.setDeltaMovement(new Vec3(mx, my, mz));
    }
}
