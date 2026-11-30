package com.kototop_cmb.createtorpedotroubles.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import rbasamoyai.createbigcannons.munitions.big_cannon.fluid_shell.FluidBlobBurst;

@Mixin(FluidBlobBurst.class)
public interface fluid_blob_burst_accessor {

    @Invoker("setBlobSize")
    void invokeSetBlobSize(byte size);
}