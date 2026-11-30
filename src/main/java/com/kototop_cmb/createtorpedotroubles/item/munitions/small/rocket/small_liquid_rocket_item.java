package com.kototop_cmb.createtorpedotroubles.item.munitions.small.rocket;

import com.kototop_cmb.createtorpedotroubles.index.ctt_data_components;
import rbasamoyai.createbigcannons.index.CBCDataComponents;
import rbasamoyai.createbigcannons.munitions.FuzedItemMunition;
import rbasamoyai.createbigcannons.multiloader.IndexPlatform;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemContainerContents;

import net.createmod.catnip.lang.LangBuilder;

import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

import java.util.ArrayList;
import java.util.List;

public class small_liquid_rocket_item extends Item implements FuzedItemMunition {

    public small_liquid_rocket_item(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, ctx, tooltip, flag);

        ItemContainerContents items = stack.getOrDefault(CBCDataComponents.FUZE, ItemContainerContents.EMPTY);
        ItemStack fuze = items.copyOne();

        if (!fuze.isEmpty()) {
            tooltip.add(Component.translatable("createtorpedotroubles.shell.tooltip.fuze")
                    .append(Component.literal(" "))
                    .append(fuze.getDisplayName().copy())
                    .withStyle(ChatFormatting.GRAY));
            List<Component> subTooltip = new ArrayList<>();
            fuze.getItem().appendHoverText(fuze, ctx, subTooltip, flag);
            subTooltip.replaceAll(sibling ->
                    Component.literal("  ").append(sibling).withStyle(ChatFormatting.GRAY));
            tooltip.addAll(subTooltip);
        }

        if (stack.has(ctt_data_components.NITRO_FUEL.get()) &&
                stack.getOrDefault(ctt_data_components.NITRO_FUEL.get(), false)) {
            tooltip.add(Component.literal("[NITRO]").withStyle(ChatFormatting.AQUA));
        }

        /*CustomData fluidData = stack.getOrDefault(CBCDataComponents.FLUID_CONTENT, CustomData.EMPTY);
        if (!fluidData.isEmpty()) {
            CompoundTag tag = fluidData.copyTag();
            FluidTank tank = new FluidTank(1000);
            tank.readFromNBT(net.minecraft.core.RegistryAccess.EMPTY, tag);
            FluidStack fs = tank.getFluid();
            if (!fs.isEmpty()) {
                int capacity = 1000;
                tooltip.add(Component.translatable("gui.goggles.fluid_container").withStyle(ChatFormatting.GRAY));
                tooltip.add(Component.literal(" ").append(fs.getHoverName()).withStyle(ChatFormatting.GRAY));
                tooltip.add(Component.literal(" ").append(
                                Component.literal(fs.getAmount() + "mB").withStyle(ChatFormatting.GOLD)
                        ).append(Component.literal(" / ").withStyle(ChatFormatting.GRAY))
                        .append(Component.literal(capacity + "mB").withStyle(ChatFormatting.DARK_GRAY)));
            }
        } else {
            tooltip.add(Component.translatable("gui.goggles.fluid_container.capacity", 1000).withStyle(ChatFormatting.GRAY));
        }*/
        CustomData fluidData = stack.getOrDefault(CBCDataComponents.FLUID_CONTENT, CustomData.EMPTY);
        HolderLookup.Provider registries = ctx.registries();
        if (!fluidData.isEmpty() && registries != null) {
            FluidTank tank = new FluidTank(1000);
            tank.readFromNBT(registries, fluidData.copyTag());
            FluidStack fs = tank.getFluid();
            addFluidTooltip(fs.getFluid(), fs.getComponentsPatch(), fs.getAmount(), 1000, tooltip);
        } else {
            addFluidTooltip(Fluids.EMPTY, DataComponentPatch.EMPTY, 0, 1000, tooltip);
        }
    }

    private static void addFluidTooltip(net.minecraft.world.level.material.Fluid fluid,
                                        net.minecraft.core.component.DataComponentPatch fluidData,
                                        long amount, int capacity, List<Component> tooltip) {
        LangBuilder mb =
                com.simibubi.create.foundation.utility.CreateLang.translate("generic.unit.millibuckets");
        if (fluid != net.minecraft.world.level.material.Fluids.EMPTY && amount > 0) {
            com.simibubi.create.foundation.utility.CreateLang.translate("gui.goggles.fluid_container").addTo(tooltip);
            com.simibubi.create.foundation.utility.CreateLang.text(" ")
                    .add(com.simibubi.create.foundation.utility.CreateLang.fluidName(
                                    new FluidStack(net.minecraft.core.Holder.direct(fluid), 1, fluidData))
                            .style(ChatFormatting.GRAY))
                    .addTo(tooltip);
            com.simibubi.create.foundation.utility.CreateLang.text(" ")
                    .add(com.simibubi.create.foundation.utility.CreateLang.builder()
                            .add(com.simibubi.create.foundation.utility.CreateLang.number(amount).add(mb).style(ChatFormatting.GOLD))
                            .text(ChatFormatting.GRAY, " / ")
                            .add(com.simibubi.create.foundation.utility.CreateLang.number(capacity).add(mb).style(ChatFormatting.DARK_GRAY)))
                    .addTo(tooltip);
        } else {
            com.simibubi.create.foundation.utility.CreateLang.translate("gui.goggles.fluid_container.capacity")
                    .add(com.simibubi.create.foundation.utility.CreateLang.number(capacity).add(mb).style(ChatFormatting.GOLD))
                    .style(ChatFormatting.GRAY)
                    .addTo(tooltip);
        }
    }

    public static ItemStack getFuze(ItemStack stack) {
        ItemContainerContents items = stack.getOrDefault(CBCDataComponents.FUZE, ItemContainerContents.EMPTY);
        return items.copyOne();
    }

    public static void setFuze(ItemStack stack, ItemStack fuze) {
        stack.set(CBCDataComponents.FUZE, ItemContainerContents.fromItems(List.of(fuze)));
    }
}