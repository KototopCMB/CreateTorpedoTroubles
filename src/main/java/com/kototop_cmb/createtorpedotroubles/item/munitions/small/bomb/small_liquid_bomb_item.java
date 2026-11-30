package com.kototop_cmb.createtorpedotroubles.item.munitions.small.bomb;

import net.createmod.catnip.lang.LangBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.world.level.material.Fluids;
import rbasamoyai.createbigcannons.index.CBCDataComponents;
import rbasamoyai.createbigcannons.munitions.FuzedItemMunition;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemContainerContents;

import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

import java.util.ArrayList;
import java.util.List;

public class small_liquid_bomb_item extends Item implements FuzedItemMunition {
    public small_liquid_bomb_item(Properties p) { super(p); }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, ctx, tooltip, flag);
        ItemContainerContents items = stack.getOrDefault(CBCDataComponents.FUZE, ItemContainerContents.EMPTY);
        ItemStack fuze = items.copyOne();
        if (!fuze.isEmpty()) {
            tooltip.add(Component.translatable("createtorpedotroubles.shell.tooltip.fuze").append(Component.literal(" ")).append(fuze.getDisplayName().copy()).withStyle(ChatFormatting.GRAY));
            List<Component> sub = new ArrayList<>();
            fuze.getItem().appendHoverText(fuze, ctx, sub, flag);
            sub.replaceAll(s -> Component.literal("  ").append(s).withStyle(ChatFormatting.GRAY));
            tooltip.addAll(sub);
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

    public static ItemStack getFuze(ItemStack s) { return ((ItemContainerContents)s.getOrDefault(CBCDataComponents.FUZE, ItemContainerContents.EMPTY)).copyOne(); }
    public static void setFuze(ItemStack s, ItemStack f) { s.set(CBCDataComponents.FUZE, ItemContainerContents.fromItems(List.of(f))); }
}