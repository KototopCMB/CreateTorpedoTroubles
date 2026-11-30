package com.kototop_cmb.createtorpedotroubles.munition.small.torpedo;

import rbasamoyai.createbigcannons.munitions.config.components.BallisticPropertiesComponent;
import rbasamoyai.createbigcannons.munitions.config.components.EntityDamagePropertiesComponent;

public record small_torpedo_properties(
        BallisticPropertiesComponent ballistics,
        EntityDamagePropertiesComponent damage,
        float explosivePower,
        double acceleration,
        int burnTime,
        double targetDepth
) {}