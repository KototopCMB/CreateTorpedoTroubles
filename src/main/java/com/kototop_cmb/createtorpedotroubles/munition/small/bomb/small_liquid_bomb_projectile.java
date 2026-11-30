package com.kototop_cmb.createtorpedotroubles.munition.small.bomb;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_entity_types;
import com.kototop_cmb.createtorpedotroubles.mixin.fluid_blob_burst_accessor;
import com.kototop_cmb.createtorpedotroubles.munition.small.bomb.small_bomb_properties;
import rbasamoyai.createbigcannons.CreateBigCannons;
import rbasamoyai.createbigcannons.config.CBCCfgMunitions;
import rbasamoyai.createbigcannons.config.CBCConfigs;
import rbasamoyai.createbigcannons.index.CBCEntityTypes;
import rbasamoyai.createbigcannons.munitions.big_cannon.FuzedBigCannonProjectile;
import rbasamoyai.createbigcannons.munitions.big_cannon.fluid_shell.EndFluidStack;
import rbasamoyai.createbigcannons.munitions.big_cannon.fluid_shell.FluidBlobBurst;
import rbasamoyai.createbigcannons.munitions.big_cannon.fluid_shell.FluidExplosion;
import rbasamoyai.createbigcannons.munitions.fragment_burst.CBCProjectileBurst;

import net.minecraft.core.Position;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nonnull;

public class small_liquid_bomb_projectile extends small_bomb_projectile {

    private EndFluidStack fluidStack = EndFluidStack.EMPTY;

    public small_liquid_bomb_projectile(EntityType<? extends FuzedBigCannonProjectile> type, Level level) { super(type, level); }

    public void setFluidStack(EndFluidStack fstack) {
        this.fluidStack = fstack;
    }

    @Override
    protected void detonate(Position pos) {
        float explosivePower = this.getBombProperties().explosivePower();
        Vec3 oldDelta = this.getDeltaMovement();

        FluidExplosion ex = new FluidExplosion(this.level(), this, this.indirectArtilleryFire(false),
                pos.x(), pos.y(), pos.z(), explosivePower, explosivePower*3/2,
                ((CBCCfgMunitions.GriefState) CBCConfigs.server().munitions.damageRestriction.get()).explosiveInteraction(),
                this.fluidStack.fluid());
        CreateBigCannons.handleCustomExplosion(this.level(), ex);

        if (!this.fluidStack.isEmpty()) {
            small_bomb_properties props = this.getBombProperties();
            int count = Math.max(1, this.fluidStack.amount() / props.mBPerFluidBlob());
            FluidBlobBurst burst = (FluidBlobBurst) CBCProjectileBurst.spawnConeBurst(
                    this.level(),
                    CBCEntityTypes.FLUID_BLOB_BURST.get(),
                    new Vec3(pos.x(), pos.y(), pos.z()),
                    oldDelta, count, props.fluidBlobSpread());
            burst.setFluidStack(this.fluidStack.copy(Math.min(this.fluidStack.amount(), props.mBPerAoeRadius())));
            ((fluid_blob_burst_accessor) burst).invokeSetBlobSize((byte) 1);
        }
    }

    @Override public BlockState getRenderedBlockState() { return createtorpedotroubles.SMALL_LIQUID_BOMB_BLOCK.get().defaultBlockState(); }
    @Nonnull @Override protected small_bomb_properties getBombProperties() { return ctt_entity_types.SMALL_LIQUID_BOMB_PROJECTILE_HANDLER.getPropertiesOf(this); }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.put("Fluid", this.fluidStack.writeTag(new CompoundTag(), this.level().registryAccess()));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.fluidStack = EndFluidStack.readTag(tag.getCompound("Fluid"), this.level().registryAccess());
    }
}