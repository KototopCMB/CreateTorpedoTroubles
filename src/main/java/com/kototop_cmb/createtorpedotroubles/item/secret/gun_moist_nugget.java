package com.kototop_cmb.createtorpedotroubles.item.secret;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class gun_moist_nugget extends Item {

    public gun_moist_nugget(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, ctx, tooltip, flag);
        tooltip.add(Component.literal("A Mosin-Na...no wait, it's").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.literal("just a moist nugget.").withStyle(ChatFormatting.GRAY));
    }
}