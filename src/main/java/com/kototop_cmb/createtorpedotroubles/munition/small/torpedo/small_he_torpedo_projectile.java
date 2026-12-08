package com.kototop_cmb.createtorpedotroubles.munition.small.torpedo;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_damage_types;
import com.kototop_cmb.createtorpedotroubles.index.ctt_entity_types;
import com.kototop_cmb.createtorpedotroubles.munition.ctt_damage_source;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;
import rbasamoyai.createbigcannons.CreateBigCannons;
import rbasamoyai.createbigcannons.config.CBCCfgMunitions;
import rbasamoyai.createbigcannons.config.CBCConfigs;
import rbasamoyai.createbigcannons.effects.particles.splashes.ProjectileSplashParticleData;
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

    private int getSurfaceY1() {
        Level level = this.level();
        Vec3 dir = this.getOrientation().normalize();
        int y = (int) Math.ceil(this.getY());
        for (int checkY = y; checkY < level.getMaxBuildHeight(); checkY++) {
            if (!level.getFluidState(new net.minecraft.core.BlockPos((int) (this.getX() - dir.x), checkY, (int) (this.getZ() - dir.z))).is(Fluids.WATER)) {
                return checkY;
            }
        }
        return level.getSeaLevel();
    }

    @Override
    protected void detonate(Position position) {
        if (!this.level().isClientSide()) {
            double x = position.x();
            double y = position.y();
            double z = position.z();

            BlockPos pos = BlockPos.containing(x, y, z);
            if (this.level().getFluidState(pos).is(Fluids.WATER)) {
                this.level().setBlock(pos, Blocks.AIR.defaultBlockState(), 3);

                if (this.level() instanceof ServerLevel serverLevel){
                    float splashPower = Math.max(1.0F, this.getTorpedoProperties().explosivePower() * 0.25F);
                    serverLevel.sendParticles(
                            new ProjectileSplashParticleData(1.0F, 1.0F, 1.0F, 1.0F),
                            x, this.getSurfaceY1(), z,
                            0,
                            0.0D, splashPower * 0.5D, 0.0D,
                            1.0D
                    );

                    serverLevel.playSound(
                            null,
                            pos,
                            SoundEvents.GENERIC_SPLASH,
                            SoundSource.BLOCKS,
                            4.0F,
                            0.8F
                    );
                }
            }
        }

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