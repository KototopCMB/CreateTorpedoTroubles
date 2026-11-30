package com.kototop_cmb.createtorpedotroubles.munition;

import rbasamoyai.createbigcannons.munitions.AbstractCannonProjectile;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.block.Blocks;

public class GuidedFuzeHandler {

    public static boolean isGuidedFuze(ItemStack fuze) {
        return fuze.getItem().getClass().getName().equals("com.happysg.radar.item.GuidedFuzeItem");
    }

    public static void convertToPumpkin(AbstractCannonProjectile projectile) {
        if (projectile.level().isClientSide) return;
        FallingBlockEntity pumpkin = FallingBlockEntity.fall(
                projectile.level(),
                projectile.blockPosition(),
                Blocks.PUMPKIN.defaultBlockState()
        );
        pumpkin.setPos(projectile.getX(), projectile.getY(), projectile.getZ());
        pumpkin.setDeltaMovement(projectile.getDeltaMovement());
        pumpkin.fallDistance = 0;
        projectile.discard();
    }
}