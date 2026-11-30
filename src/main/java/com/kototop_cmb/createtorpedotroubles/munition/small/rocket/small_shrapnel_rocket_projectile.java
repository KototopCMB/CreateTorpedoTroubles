package com.kototop_cmb.createtorpedotroubles.munition.small.rocket;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_damage_types;
import com.kototop_cmb.createtorpedotroubles.index.ctt_entity_types;
import com.kototop_cmb.createtorpedotroubles.munition.ctt_damage_source;
import rbasamoyai.createbigcannons.CreateBigCannons;
import rbasamoyai.createbigcannons.config.CBCCfgMunitions;
import rbasamoyai.createbigcannons.config.CBCConfigs;
import rbasamoyai.createbigcannons.index.CBCEntityTypes;
import rbasamoyai.createbigcannons.munitions.big_cannon.FuzedBigCannonProjectile;
import rbasamoyai.createbigcannons.munitions.big_cannon.shrapnel.ShrapnelExplosion;
import rbasamoyai.createbigcannons.munitions.fragment_burst.CBCProjectileBurst;

import net.minecraft.core.Position;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nonnull;

public class small_shrapnel_rocket_projectile extends small_rocket_projectile {

    public small_shrapnel_rocket_projectile(EntityType<? extends FuzedBigCannonProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void detonate(Position position) {
        Vec3 oldDelta = this.getDeltaMovement();
        float explosivePower = this.getRocketProperties().explosivePower();
        ShrapnelExplosion explosion = new ShrapnelExplosion(
                this.level(), (Entity)null,
                new ctt_damage_source(
                        this.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE)
                                .getHolderOrThrow(ctt_damage_types.SMALL_ROCKET)
                ),
                position.x(), position.y(), position.z(),
                explosivePower,
                explosivePower*3/2,
                ((CBCCfgMunitions.GriefState) CBCConfigs.server().munitions.damageRestriction.get()).explosiveInteraction()
        );
        CreateBigCannons.handleCustomExplosion(this.level(), explosion);
        small_rocket_properties props = this.getRocketProperties();
        CBCProjectileBurst.spawnConeBurst(
                this.level(),
                CBCEntityTypes.SHRAPNEL_BURST.get(),
                new Vec3(position.x(), position.y(), position.z()),
                oldDelta,
                props.shrapnelCount(),
                props.shrapnelSpread()
        );
    }

    @Override
    public BlockState getRenderedBlockState() {
        return createtorpedotroubles.SMALL_SHRAPNEL_ROCKET_BLOCK.get().defaultBlockState();
    }

    @Nonnull
    @Override
    protected small_rocket_properties getRocketProperties() {
        return ctt_entity_types.SMALL_SHRAPNEL_ROCKET_PROJECTILE_HANDLER.getPropertiesOf(this);
    }
}