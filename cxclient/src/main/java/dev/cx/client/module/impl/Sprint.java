package dev.cx.client.module.impl;

import dev.cx.client.module.Module;

public class Sprint extends Module {
    public Sprint() { super("Sprint", "Always sprint while moving forward."); }

    @Override
    public void onTick() {
        var p = mc.player;
        if (p == null) return;
        if (mc.options.keyUp.isDown() && !p.isShiftKeyDown() && !p.horizontalCollision) {
            p.setSprinting(true);
        }
    }
}
