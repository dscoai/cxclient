package dev.cx.client.module.impl;

import dev.cx.client.module.Module;
import dev.cx.client.module.NumberSetting;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class KillAura extends Module {
    private final NumberSetting range = add(new NumberSetting("Range", 4.2, 1.0, 6.0, 0.1));
    private final NumberSetting playersOnly = add(new NumberSetting("Players only", 0, 0, 1, 1));

    public KillAura() { super("KillAura", "Attacks the nearest entity in range."); }

    @Override
    public void onTick() {
        var p = mc.player;
        if (p == null || mc.level == null || mc.gameMode == null) return;
        if (p.getAttackStrengthScale(0f) < 1f) return;

        Entity best = null;
        double bestDist = range.get();
        for (Entity e : mc.level.entitiesForRendering()) {
            if (e == p || !(e instanceof LivingEntity le) || !le.isAlive() || e instanceof ArmorStand) continue;
            if (playersOnly.on() && !(e instanceof Player)) continue;
            double d = p.distanceTo(e);
            if (d <= bestDist) { bestDist = d; best = e; }
        }
        if (best == null) return;

        // face target
        Vec3 eye = p.getEyePosition();
        Vec3 c = best.getBoundingBox().getCenter();
        double dx = c.x - eye.x, dy = c.y - eye.y, dz = c.z - eye.z;
        p.setYRot((float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0));
        p.setXRot((float) -Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz))));

        mc.gameMode.attack(p, best);
        p.swing(InteractionHand.MAIN_HAND);
    }
}
