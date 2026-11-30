package com.kototop_cmb.createtorpedotroubles.mixin;

import com.kototop_cmb.createtorpedotroubles.munition.small.bomb.small_bomb_projectile;
import com.kototop_cmb.createtorpedotroubles.munition.small.torpedo.small_torpedo_projectile;
import com.kototop_cmb.createtorpedotroubles.munition.small.rocket.small_rocket_projectile;
import rbasamoyai.createbigcannons.effects.particles.smoke.TrailSmokeParticleData;
import rbasamoyai.createbigcannons.munitions.big_cannon.AbstractBigCannonProjectile;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.level.Level;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AbstractBigCannonProjectile.class)
public class trail_mixin {

    @Redirect(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/Level;addAlwaysVisibleParticle(Lnet/minecraft/core/particles/ParticleOptions;ZDDDDDD)V"
            )
    )
    private void cancelTrail(Level level, ParticleOptions options, boolean alwaysSpawn,
                             double x, double y, double z,
                             double sx, double sy, double sz) {
        boolean isBombOrTorpedo = ((Object)this instanceof small_bomb_projectile) || ((Object)this instanceof small_torpedo_projectile);
        boolean isActiveRocket = ((Object)this instanceof small_rocket_projectile rocket) && rocket.isTrailDisabled();
        if (!((isBombOrTorpedo || isActiveRocket) && options instanceof TrailSmokeParticleData)) {
            level.addAlwaysVisibleParticle(options, alwaysSpawn, x, y, z, sx, sy, sz);
        }
    }
}