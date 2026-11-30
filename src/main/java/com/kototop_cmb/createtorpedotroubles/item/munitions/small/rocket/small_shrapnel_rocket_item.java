package com.kototop_cmb.createtorpedotroubles.item.munitions.small.rocket;

import com.kototop_cmb.createtorpedotroubles.index.ctt_data_components;
import rbasamoyai.createbigcannons.index.CBCDataComponents;
import rbasamoyai.createbigcannons.munitions.FuzedItemMunition;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemContainerContents;

import java.util.ArrayList;
import java.util.List;

public class small_shrapnel_rocket_item extends Item implements FuzedItemMunition {

    public small_shrapnel_rocket_item(Properties properties) {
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
    }

    public static ItemStack getFuze(ItemStack stack) {
        ItemContainerContents items = stack.getOrDefault(CBCDataComponents.FUZE, ItemContainerContents.EMPTY);
        return items.copyOne();
    }

    public static void setFuze(ItemStack stack, ItemStack fuze) {
        stack.set(CBCDataComponents.FUZE, ItemContainerContents.fromItems(List.of(fuze)));
    }
}