package com.kototop_cmb.createtorpedotroubles.item.munitions.small.rocket;

import com.kototop_cmb.createtorpedotroubles.index.ctt_data_components;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import rbasamoyai.createbigcannons.munitions.FuzedItemMunition;

import java.util.List;

public class small_nethersteel_rocket_item extends Item {
    //public class small_nethersteel_rocket_item extends Item implements FuzedItemMunition {//

    public small_nethersteel_rocket_item(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, ctx, tooltip, flag);

        if (stack.has(ctt_data_components.NITRO_FUEL.get()) &&
                stack.getOrDefault(ctt_data_components.NITRO_FUEL.get(), false)) {
            tooltip.add(Component.literal("[NITRO]").withStyle(ChatFormatting.AQUA));
        }
    }
}