package com.kototop_cmb.createtorpedotroubles.mixin;

import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import rbasamoyai.createbigcannons.munitions.big_cannon.FuzedBigCannonProjectile;

@Mixin(FuzedBigCannonProjectile.class)
public interface fuze_accessor {

    @Accessor("fuze")
    ItemStack getFuze();
}