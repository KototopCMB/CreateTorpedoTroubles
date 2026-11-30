package com.kototop_cmb.createtorpedotroubles.munition.small.rocket;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_entity_types;
import net.minecraft.core.Position;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import rbasamoyai.createbigcannons.munitions.big_cannon.FuzedBigCannonProjectile;

import javax.annotation.Nonnull;

public class small_nethersteel_rocket_projectile extends small_rocket_projectile {
    public small_nethersteel_rocket_projectile(EntityType<? extends FuzedBigCannonProjectile> type, Level level) { super(type, level); }
    @Override
    protected void detonate(Position pos) {}
    @Override public BlockState getRenderedBlockState() { return createtorpedotroubles.SMALL_NETHERSTEEL_ROCKET_BLOCK.get().defaultBlockState(); }
    @Nonnull @Override protected small_rocket_properties getRocketProperties() { return ctt_entity_types.SMALL_NETHERSTEEL_ROCKET_PROJECTILE_HANDLER.getPropertiesOf(this); }
}