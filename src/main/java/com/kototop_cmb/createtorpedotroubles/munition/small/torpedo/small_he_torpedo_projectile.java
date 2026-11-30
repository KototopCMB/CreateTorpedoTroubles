package com.kototop_cmb.createtorpedotroubles.munition.small.torpedo;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_damage_types;
import com.kototop_cmb.createtorpedotroubles.index.ctt_entity_types;
import com.kototop_cmb.createtorpedotroubles.munition.ctt_damage_source;
import rbasamoyai.createbigcannons.CreateBigCannons;
import rbasamoyai.createbigcannons.config.CBCCfgMunitions;
import rbasamoyai.createbigcannons.config.CBCConfigs;
import rbasamoyai.createbigcannons.munitions.ShellExplosion;
import rbasamoyai.createbigcannons.munitions.big_cannon.FuzedBigCannonProjectile;

import net.minecraft.core.Position;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nonnull;

public class small_he_torpedo_projectile extends small_torpedo_projectile {

    public small_he_torpedo_projectile(EntityType<? extends FuzedBigCannonProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void detonate(Position position) {
        float explosivePower = this.getTorpedoProperties().explosivePower();
        ShellExplosion explosion = new ShellExplosion(
                this.level(), this,
                new ctt_damage_source(
                        this.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE)
                                .getHolderOrThrow(ctt_damage_types.SMALL_TORPEDO)
                ),
                position.x(), position.y(), position.z(),
                explosivePower,
                explosivePower*3/2,
                false,
                ((CBCCfgMunitions.GriefState) CBCConfigs.server().munitions.damageRestriction.get()).explosiveInteraction()
        );
        CreateBigCannons.handleCustomExplosion(this.level(), explosion);
    }

    @Override
    public BlockState getRenderedBlockState() {
        return createtorpedotroubles.SMALL_HE_TORPEDO_BLOCK.get().defaultBlockState();
    }

    @Nonnull
    @Override
    protected small_torpedo_properties getTorpedoProperties() {
        return ctt_entity_types.SMALL_HE_TORPEDO_PROJECTILE_HANDLER.getPropertiesOf(this);
    }
}