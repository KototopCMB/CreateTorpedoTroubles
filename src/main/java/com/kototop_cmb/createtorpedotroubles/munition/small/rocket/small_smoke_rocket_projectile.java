package com.kototop_cmb.createtorpedotroubles.munition.small.rocket;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_entity_types;
import rbasamoyai.createbigcannons.CreateBigCannons;
import rbasamoyai.createbigcannons.config.CBCCfgMunitions;
import rbasamoyai.createbigcannons.config.CBCConfigs;
import rbasamoyai.createbigcannons.index.CBCEntityTypes;
import rbasamoyai.createbigcannons.munitions.big_cannon.FuzedBigCannonProjectile;
import rbasamoyai.createbigcannons.munitions.big_cannon.smoke_shell.SmokeEmitterEntity;
import rbasamoyai.createbigcannons.munitions.big_cannon.smoke_shell.SmokeExplosion;

import net.minecraft.core.Position;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nonnull;

public class small_smoke_rocket_projectile extends small_rocket_projectile {

    public small_smoke_rocket_projectile(EntityType<? extends FuzedBigCannonProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void detonate(Position position) {
        small_rocket_properties props = this.getRocketProperties();
        float explosivePower = props.explosivePower();
        SmokeExplosion explosion = new SmokeExplosion(
                this.level(), this,
                position.x(), position.y(), position.z(),
                explosivePower,
                explosivePower*3/2,
                ((CBCCfgMunitions.GriefState) CBCConfigs.server().munitions.damageRestriction.get()).explosiveInteraction()
        );
        CreateBigCannons.handleCustomExplosion(this.level(), explosion);

        SmokeEmitterEntity smoke = CBCEntityTypes.SMOKE_EMITTER.create(this.level());
        if (smoke != null) {
            smoke.setPos(new Vec3(position.x(), position.y(), position.z()));
            smoke.setDuration(props.smokeDuration());
            smoke.setSize(props.smokeScale());
            this.level().addFreshEntity(smoke);
        }
    }

    @Override
    public BlockState getRenderedBlockState() {
        return createtorpedotroubles.SMALL_SMOKE_ROCKET_BLOCK.get().defaultBlockState();
    }

    @Nonnull
    @Override
    protected small_rocket_properties getRocketProperties() {
        return ctt_entity_types.SMALL_SMOKE_ROCKET_PROJECTILE_HANDLER.getPropertiesOf(this);
    }
}