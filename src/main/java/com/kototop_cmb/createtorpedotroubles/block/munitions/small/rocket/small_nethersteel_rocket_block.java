package com.kototop_cmb.createtorpedotroubles.block.munitions.small.rocket;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;

public class small_nethersteel_rocket_block extends Block {
    public small_nethersteel_rocket_block() {
        super(Properties.of()
                .mapColor(MapColor.METAL)
                .noOcclusion()
                .strength(1.0f));
    }
}