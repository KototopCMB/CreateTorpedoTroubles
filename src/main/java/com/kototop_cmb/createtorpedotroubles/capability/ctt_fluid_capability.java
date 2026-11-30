package com.kototop_cmb.createtorpedotroubles.capability;

import com.kototop_cmb.createtorpedotroubles.AllFluids;
import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_block_entity_types;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import rbasamoyai.createbigcannons.index.CBCDataComponents;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

public class ctt_fluid_capability {

    public static final int CAPACITY = 1000;
    private static final String TAG_KEY = "FluidContent";

    public static void register(RegisterCapabilitiesEvent event) {
        event.registerItem(
                Capabilities.FluidHandler.ITEM,
                (stack, ctx) -> new LiquidItemFluidHandler(stack),
                createtorpedotroubles.SMALL_LIQUID_BOMB.get(),
                createtorpedotroubles.SMALL_LIQUID_ROCKET.get()
                // createtorpedotroubles.SMALL_LIQUID_WARHEAD.get()
        );
        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                ctt_block_entity_types.AIR_INTAKE.get(),
                (be, direction) -> {
                    if (direction == be.getBlockState().getValue(
                            com.kototop_cmb.createtorpedotroubles.block.functional.AirIntakeBlock.FACING).getOpposite()) {
                        return new AirIntakeFluidHandler();
                    }
                    return null;
                }
        );
    }

    public static class LiquidItemFluidHandler implements IFluidHandlerItem {
        private final ItemStack stack;

        public LiquidItemFluidHandler(ItemStack stack) {
            this.stack = stack;
        }

        private FluidTank getTank() {
            FluidTank tank = new FluidTank(CAPACITY);
            CustomData data = stack.getOrDefault(CBCDataComponents.FLUID_CONTENT, CustomData.EMPTY);
            if (!data.isEmpty()) {
                tank.readFromNBT(net.minecraft.core.RegistryAccess.EMPTY, data.copyTag());
            }
            return tank;
        }

        private void saveTank(FluidTank tank) {
            CompoundTag fluidTag = new CompoundTag();
            tank.writeToNBT(net.minecraft.core.RegistryAccess.EMPTY, fluidTag);
            if (tank.getFluid().isEmpty()) {
                stack.remove(CBCDataComponents.FLUID_CONTENT);
            } else {
                stack.set(CBCDataComponents.FLUID_CONTENT, CustomData.of(fluidTag));
            }
        }

        @Override
        public ItemStack getContainer() {
            return stack;
        }

        @Override
        public int getTanks() {
            return 1;
        }

        @Override
        public FluidStack getFluidInTank(int tank) {
            return getTank().getFluid();
        }

        @Override
        public int getTankCapacity(int tank) {
            return CAPACITY;
        }

        @Override
        public boolean isFluidValid(int tank, FluidStack stack) {
            return true;
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            FluidTank tank = getTank();
            int filled = tank.fill(resource, action);
            if (filled > 0 && action.execute()) {
                saveTank(tank);
            }
            return filled;
        }

        @Override
        public FluidStack drain(FluidStack resource, FluidAction action) {
            FluidTank tank = getTank();
            FluidStack drained = tank.drain(resource, action);
            if (!drained.isEmpty() && action.execute()) {
                saveTank(tank);
            }
            return drained;
        }

        @Override
        public FluidStack drain(int maxDrain, FluidAction action) {
            FluidTank tank = getTank();
            FluidStack drained = tank.drain(maxDrain, action);
            if (!drained.isEmpty() && action.execute()) {
                saveTank(tank);
            }
            return drained;
        }
    }

    public static class AirIntakeFluidHandler implements IFluidHandler {
        @Override
        public int getTanks() { return 1; }

        @Override
        public FluidStack getFluidInTank(int tank) {
            return new FluidStack(AllFluids.COMPRESSED_AIR.get(), 1000);
        }

        @Override
        public int getTankCapacity(int tank) { return 1000; }

        @Override
        public boolean isFluidValid(int tank, FluidStack stack) { return false; }

        @Override
        public int fill(FluidStack resource, FluidAction action) { return 0; }

        @Override
        public FluidStack drain(FluidStack resource, FluidAction action) {
            if (resource.getFluid().isSame(AllFluids.COMPRESSED_AIR.get())) {
                return new FluidStack(AllFluids.COMPRESSED_AIR.get(), Math.min(resource.getAmount(), 1000));
            }
            return FluidStack.EMPTY;
        }

        @Override
        public FluidStack drain(int maxDrain, FluidAction action) {
            return new FluidStack(AllFluids.COMPRESSED_AIR.get(), Math.min(maxDrain, 1000));
        }
    }
}