package com.kototop_cmb.createtorpedotroubles.index;

import com.kototop_cmb.createtorpedotroubles.ctt_registrate;
import com.kototop_cmb.createtorpedotroubles.item.munitions.small.torpedo.torpedo_depth_container;
import com.kototop_cmb.createtorpedotroubles.item.munitions.small.torpedo.torpedo_depth_screen;
import com.tterrag.registrate.util.entry.MenuEntry;

public class ctt_menu_types {

    public static final MenuEntry<torpedo_depth_container> SET_TORPEDO_DEPTH = ctt_registrate.REGISTRATE
            .menu("set_torpedo_depth", torpedo_depth_container::getClientMenu, () -> torpedo_depth_screen::new)
            .register();

    public static void register() {
    }
}