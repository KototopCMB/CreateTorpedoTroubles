package com.kototop_cmb.createtorpedotroubles;

import com.simibubi.create.content.fluids.VirtualFluid;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.FluidEntry;
import net.minecraft.tags.TagKey;

public class AllFluids {

    private static final CreateRegistrate REGISTRATE = ctt_registrate.REGISTRATE;

    public static final FluidEntry<VirtualFluid> COMPRESSED_AIR =
            REGISTRATE.virtualFluid("compressed_air")
                    .lang("Compressed Air")
                    .register();

    public static void register() {}
}