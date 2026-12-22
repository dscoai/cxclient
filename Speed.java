package dev.cx.client.module.impl;

import dev.cx.client.module.Module;
import dev.cx.client.module.NumberSetting;
import net.minecraft.world.phys.Vec3;

public class Speed extends Module {
    private final NumberSetting boost = add(new NumberSetting("Boost", 1.15, 1.0, 2.0, 0.05));

    public Speed() { super("Speed", "Boosts your ground movement speed."); }

    @Override
    public void onTick() {
        var p = mc.player;
        if (p == null || !p.onGround()) return;
        boolean moving = mc.options.keyUp.isDown() || mc.options.keyDown.isDown()
                || mc.options.keyLeft.isDown() || mc.options.keyRight.isDown();
        if (!moving) return;
        Vec3 v = p.getDeltaMovement();
        p.setDeltaMovement(v.x * boost.get(), v.y, v.z * boost.get());
    }
}
