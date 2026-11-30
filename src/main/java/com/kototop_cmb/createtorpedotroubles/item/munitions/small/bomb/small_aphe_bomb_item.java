package com.kototop_cmb.createtorpedotroubles.item.munitions.small.bomb;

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

public class small_aphe_bomb_item extends Item implements FuzedItemMunition {
    public small_aphe_bomb_item(Properties p) { super(p); }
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
    }
    public static ItemStack getFuze(ItemStack s) { return ((ItemContainerContents)s.getOrDefault(CBCDataComponents.FUZE, ItemContainerContents.EMPTY)).copyOne(); }
    public static void setFuze(ItemStack s, ItemStack f) { s.set(CBCDataComponents.FUZE, ItemContainerContents.fromItems(List.of(f))); }
}