package com.kototop_cmb.createtorpedotroubles.munition;

import net.minecraft.core.Holder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;

public class ctt_damage_source extends DamageSource {

    public ctt_damage_source(Holder<DamageType> type) {
        super(type);
    }
}