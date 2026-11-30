package com.kototop_cmb.createtorpedotroubles.mixin;

import com.kototop_cmb.createtorpedotroubles.client.ctt_creative_tab;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.*;

@Mixin(CreativeModeTab.class)
public abstract class creative_tab_build_contents_mixin {

    @Shadow
    private Collection<ItemStack> displayItems;

    @Shadow
    private Set<ItemStack> displayItemsSearchTab;

    @WrapMethod(method = "buildContents")
    private void ctt$buildContents(CreativeModeTab.ItemDisplayParameters parameters, Operation<Void> original) {
        if ((Object) this == ctt_creative_tab.TAB_INSTANCE) {
            List<ItemStack> displayItemsList = new LinkedList<>();
            Set<ItemStack> searchItems = new LinkedHashSet<>();
            ctt_creative_tab.processItems(displayItemsList::add, searchItems::add);
            this.displayItems = displayItemsList;
            this.displayItemsSearchTab = searchItems;
        } else {
            original.call(parameters);
        }
    }
}