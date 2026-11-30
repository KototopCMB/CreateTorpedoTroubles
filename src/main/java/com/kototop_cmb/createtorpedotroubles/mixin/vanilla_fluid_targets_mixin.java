package com.kototop_cmb.createtorpedotroubles.mixin;

import com.kototop_cmb.createtorpedotroubles.AllFluids;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.simibubi.create.content.fluids.OpenEndedPipe;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(targets = "com.simibubi.create.content.fluids.OpenEndedPipe$OpenEndFluidHandler", remap = false)
public abstract class vanilla_fluid_targets_mixin {

    @Shadow
    private OpenEndedPipe this$0;

    @WrapMethod(method = "drainInner", remap = false)
    private FluidStack drainAirFromNozzle(int amount, @Nullable FluidStack filter, IFluidHandler.FluidAction action,
                                          Operation<FluidStack> original) {
        if (this$0.getWorld() != null && this$0.getWorld().isLoaded(this$0.getOutputPos())) {
            BlockState state = this$0.getWorld().getBlockState(this$0.getOutputPos());
            if (state.is(com.kototop_cmb.createtorpedotroubles.createtorpedotroubles.AIR_INTAKE.get())) {
                return new FluidStack(AllFluids.COMPRESSED_AIR.get(), amount);
            }
        }
        return original.call(amount, filter, action);
    }
}