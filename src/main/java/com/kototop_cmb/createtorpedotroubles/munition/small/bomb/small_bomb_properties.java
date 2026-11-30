package com.kototop_cmb.createtorpedotroubles.munition.small.bomb;

import rbasamoyai.createbigcannons.munitions.config.components.BallisticPropertiesComponent;
import rbasamoyai.createbigcannons.munitions.config.components.EntityDamagePropertiesComponent;

public record small_bomb_properties(
        BallisticPropertiesComponent ballistics,
        EntityDamagePropertiesComponent damage,
        float explosivePower,
        int shrapnelCount,
        float shrapnelSpread,
        int mBPerFluidBlob,
        int mBPerAoeRadius,
        float fluidBlobSpread,
        int smokeDuration,
        float smokeScale
) {}