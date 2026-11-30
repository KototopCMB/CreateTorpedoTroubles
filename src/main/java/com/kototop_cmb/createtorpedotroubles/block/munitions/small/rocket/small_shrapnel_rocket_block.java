package com.kototop_cmb.createtorpedotroubles.block.munitions.small.rocket;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class small_shrapnel_rocket_block extends Block {
    public small_shrapnel_rocket_block() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .noOcclusion()
                .strength(1.0f));
    }
}