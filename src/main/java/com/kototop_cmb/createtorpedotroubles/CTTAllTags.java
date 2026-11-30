package com.kototop_cmb.createtorpedotroubles;

import com.simibubi.create.AllTags.NameSpace;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;

public class CTTAllTags {
    public static enum AllFluidTags {
        COMPRESSED_AIR(NameSpace.COMMON);

        public final TagKey<Fluid> tag;

        AllFluidTags() {
            this(NameSpace.MOD);
        }

        AllFluidTags(NameSpace namespace) {
            this(namespace, null);
        }

        AllFluidTags(NameSpace namespace, String pathOverride) {
            this.tag = TagKey.create(Registries.FLUID, namespace.id(this, pathOverride));
        }

        public boolean matches(Fluid fluid) {
            return fluid.is(this.tag);
        }

        public boolean matches(FluidState state) {
            return state.is(this.tag);
        }
    }
}