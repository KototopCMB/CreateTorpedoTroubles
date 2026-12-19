package com.kototop_cmb.createtorpedotroubles;

import com.kototop_cmb.createtorpedotroubles.block.munitions.small.bomb.*;
import com.kototop_cmb.createtorpedotroubles.block.munitions.small.holder.small_munitions_holder_block;
import com.kototop_cmb.createtorpedotroubles.block.munitions.small.rocket.*;
import com.kototop_cmb.createtorpedotroubles.block.munitions.small.torpedo.small_he_torpedo_block;
import com.kototop_cmb.createtorpedotroubles.block.functional.AirIntakeBlock;
import com.kototop_cmb.createtorpedotroubles.block.munitions.small.quad_rocket_launcher.quad_rocket_launcher_block;
import com.kototop_cmb.createtorpedotroubles.block.munitions.small.quad_rocket_launcher.quad_rocket_launcher_extension_block;
import com.kototop_cmb.createtorpedotroubles.block.munitions.small.quad_rocket_launcher.quad_rocket_launcher_block_item;
import com.kototop_cmb.createtorpedotroubles.capability.ctt_fluid_capability;
import com.kototop_cmb.createtorpedotroubles.client.ctt_creative_tab;
import com.kototop_cmb.createtorpedotroubles.index.ctt_block_entity_types;
import com.kototop_cmb.createtorpedotroubles.index.ctt_data_components;
import com.kototop_cmb.createtorpedotroubles.index.ctt_entity_types;
import com.kototop_cmb.createtorpedotroubles.index.ctt_menu_types;
import com.kototop_cmb.createtorpedotroubles.item.interactive.debug_bazooka_item;
import com.kototop_cmb.createtorpedotroubles.item.munitions.small.bomb.*;
import com.kototop_cmb.createtorpedotroubles.item.munitions.small.rocket.*;
import com.kototop_cmb.createtorpedotroubles.item.munitions.small.torpedo.small_he_torpedo_item;
import com.kototop_cmb.createtorpedotroubles.item.secret.gun_moist_nugget;
import com.kototop_cmb.createtorpedotroubles.recipe.ctt_recipe_serializers;
import com.mojang.logging.LogUtils;
import com.simibubi.create.foundation.item.ItemDescription;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.food.FoodProperties;

import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import org.slf4j.Logger;

@Mod(createtorpedotroubles.MODID)
public class createtorpedotroubles {
    public static final String MODID = "createtorpedotroubles";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, MODID);

    public static final DeferredBlock<Block> SMALL_HE_ROCKET_BLOCK = BLOCKS.register("small_he_rocket", small_he_rocket_block::new);
    public static final DeferredBlock<Block> SMALL_SHRAPNEL_ROCKET_BLOCK = BLOCKS.register("small_shrapnel_rocket", small_shrapnel_rocket_block::new);
    public static final DeferredBlock<Block> SMALL_HE_BOMB_BLOCK = BLOCKS.register("small_he_bomb", small_he_bomb_block::new);
    public static final DeferredBlock<Block> SMALL_SHRAPNEL_BOMB_BLOCK = BLOCKS.register("small_shrapnel_bomb", small_shrapnel_bomb_block::new);
    public static final DeferredBlock<Block> SMALL_SMOKE_BOMB_BLOCK = BLOCKS.register("small_smoke_bomb", small_smoke_bomb_block::new);
    public static final DeferredBlock<Block> SMALL_SMOKE_ROCKET_BLOCK = BLOCKS.register("small_smoke_rocket", small_smoke_rocket_block::new);
    public static final DeferredBlock<Block> SMALL_LIQUID_BOMB_BLOCK = BLOCKS.register("small_liquid_bomb", small_liquid_bomb_block::new);
    public static final DeferredBlock<Block> SMALL_APHE_BOMB_BLOCK = BLOCKS.register("small_aphe_bomb", small_aphe_bomb_block::new);
    public static final DeferredBlock<Block> SMALL_LIQUID_ROCKET_BLOCK = BLOCKS.register("small_liquid_rocket", small_liquid_rocket_block::new);
    public static final DeferredBlock<Block> SMALL_APHE_ROCKET_BLOCK = BLOCKS.register("small_aphe_rocket", small_aphe_rocket_block::new);
    public static final DeferredBlock<Block> SMALL_NETHERSTEEL_ROCKET_BLOCK = BLOCKS.register("small_nethersteel_rocket", small_nethersteel_rocket_block::new);
    public static final DeferredBlock<Block> SMALL_HE_TORPEDO_BLOCK = BLOCKS.register("small_he_torpedo", small_he_torpedo_block::new);

    public static final DeferredBlock<Block> SMALL_MUNITIONS_HOLDER = BLOCKS.register("small_munitions_holder", small_munitions_holder_block::new);
    public static final DeferredItem<BlockItem> SMALL_MUNITIONS_HOLDER_ITEM = ITEMS.register("small_munitions_holder", () -> new BlockItem(SMALL_MUNITIONS_HOLDER.get(), new Item.Properties()));

    public static final DeferredBlock<Block> AIR_INTAKE = BLOCKS.register("air_intake", () -> new AirIntakeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(2.0f).noOcclusion()));
    public static final DeferredItem<BlockItem> AIR_INTAKE_ITEM = ITEMS.register("air_intake", () -> new BlockItem(AIR_INTAKE.get(), new Item.Properties()));

    public static final DeferredBlock<Block> QUAD_ROCKET_LAUNCHER_BLOCK = BLOCKS.register("quad_rocket_launcher", quad_rocket_launcher_block::new);
    public static final DeferredBlock<Block> QUAD_ROCKET_LAUNCHER_EXTENSION_BLOCK = BLOCKS.register("quad_rocket_launcher_extension", quad_rocket_launcher_extension_block::new);
    public static final DeferredItem<BlockItem> QUAD_ROCKET_LAUNCHER_BLOCK_ITEM = ITEMS.register("quad_rocket_launcher", () -> new quad_rocket_launcher_block_item(QUAD_ROCKET_LAUNCHER_BLOCK.get(), new Item.Properties()));

    public static final DeferredItem<BlockItem> SMALL_HE_ROCKET_BLOCK_ITEM = ITEMS.register("small_he_rocket_block", () -> new BlockItem(SMALL_HE_ROCKET_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SMALL_SHRAPNEL_ROCKET_BLOCK_ITEM = ITEMS.register("small_shrapnel_rocket_block", () -> new BlockItem(SMALL_SHRAPNEL_ROCKET_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SMALL_HE_BOMB_BLOCK_ITEM = ITEMS.register("small_he_bomb_block", () -> new BlockItem(SMALL_HE_BOMB_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SMALL_SHRAPNEL_BOMB_BLOCK_ITEM = ITEMS.register("small_shrapnel_bomb_block", () -> new BlockItem(SMALL_SHRAPNEL_BOMB_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SMALL_SMOKE_BOMB_BLOCK_ITEM = ITEMS.register("small_smoke_bomb_block", () -> new BlockItem(SMALL_SMOKE_BOMB_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SMALL_SMOKE_ROCKET_BLOCK_ITEM = ITEMS.register("small_smoke_rocket_block", () -> new BlockItem(SMALL_SMOKE_ROCKET_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SMALL_LIQUID_BOMB_BLOCK_ITEM = ITEMS.register("small_liquid_bomb_block", () -> new BlockItem(SMALL_LIQUID_BOMB_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SMALL_APHE_BOMB_BLOCK_ITEM = ITEMS.register("small_aphe_bomb_block", () -> new BlockItem(SMALL_APHE_BOMB_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SMALL_LIQUID_ROCKET_BLOCK_ITEM = ITEMS.register("small_liquid_rocket_block", () -> new BlockItem(SMALL_LIQUID_ROCKET_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SMALL_APHE_ROCKET_BLOCK_ITEM = ITEMS.register("small_aphe_rocket_block", () -> new BlockItem(SMALL_APHE_ROCKET_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SMALL_NETHERSTEEL_ROCKET_BLOCK_ITEM = ITEMS.register("small_nethersteel_rocket_block", () -> new BlockItem(SMALL_NETHERSTEEL_ROCKET_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SMALL_HE_TORPEDO_BLOCK_ITEM = ITEMS.register("small_he_torpedo_block", () -> new BlockItem(SMALL_HE_TORPEDO_BLOCK.get(), new Item.Properties()));

    public static final DeferredItem<Item> SMALL_HE_ROCKET = ITEMS.register("small_he_rocket", () -> new small_he_rocket_item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_SHRAPNEL_ROCKET = ITEMS.register("small_shrapnel_rocket", () -> new small_shrapnel_rocket_item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_SMOKE_ROCKET = ITEMS.register("small_smoke_rocket", () -> new small_smoke_rocket_item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_LIQUID_ROCKET = ITEMS.register("small_liquid_rocket", () -> new small_liquid_rocket_item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_APHE_ROCKET = ITEMS.register("small_aphe_rocket", () -> new small_aphe_rocket_item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_NETHERSTEEL_ROCKET = ITEMS.register("small_nethersteel_rocket", () -> new small_nethersteel_rocket_item(new Item.Properties().stacksTo(4)));

    public static final DeferredItem<Item> SMALL_HE_BOMB = ITEMS.register("small_he_bomb", () -> new small_he_bomb_item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_SHRAPNEL_BOMB = ITEMS.register("small_shrapnel_bomb", () -> new small_shrapnel_bomb_item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_SMOKE_BOMB = ITEMS.register("small_smoke_bomb", () -> new small_smoke_bomb_item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_LIQUID_BOMB = ITEMS.register("small_liquid_bomb", () -> new small_liquid_bomb_item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_APHE_BOMB = ITEMS.register("small_aphe_bomb", () -> new small_aphe_bomb_item(new Item.Properties().stacksTo(4)));

    public static final DeferredItem<Item> SMALL_HE_TORPEDO = ITEMS.register("small_he_torpedo", () -> new small_he_torpedo_item(new Item.Properties().stacksTo(4)));

    public static final DeferredItem<Item> SMALL_HE_WARHEAD = ITEMS.register("small_he_warhead", () -> new Item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_SHRAPNEL_WARHEAD = ITEMS.register("small_shrapnel_warhead", () -> new Item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_SMOKE_WARHEAD = ITEMS.register("small_smoke_warhead", () -> new Item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_LIQUID_WARHEAD = ITEMS.register("small_liquid_warhead", () -> new Item(new Item.Properties().stacksTo(4)));
    public static final DeferredItem<Item> SMALL_APHE_WARHEAD = ITEMS.registerSimpleItem("small_aphe_warhead", new Item.Properties().stacksTo(4));

    public static final DeferredItem<Item> INCOMPLETE_SMALL_HE_WARHEAD = ITEMS.register("incomplete_small_he_warhead", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_SMALL_SHRAPNEL_WARHEAD = ITEMS.register("incomplete_small_shrapnel_warhead", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_SMALL_SMOKE_WARHEAD = ITEMS.register("incomplete_small_smoke_warhead", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_SMALL_LIQUID_WARHEAD = ITEMS.registerSimpleItem("incomplete_small_liquid_warhead", new Item.Properties().stacksTo(1));
    public static final DeferredItem<Item> INCOMPLETE_SMALL_APHE_WARHEAD = ITEMS.registerSimpleItem("incomplete_small_aphe_warhead", new Item.Properties().stacksTo(1));
    public static final DeferredItem<Item> INCOMPLETE_SMALL_HE_TORPEDO = ITEMS.registerSimpleItem("incomplete_small_he_torpedo", new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> DEBUG_BAZOOKA = ITEMS.register("debug_bazooka", () -> new debug_bazooka_item(new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> SMALL_MUNITIONS_CONNECTOR = ITEMS.register("small_munitions_connector", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredItem<Item> SMALL_SOLID_FUEL_TANK = ITEMS.register("small_solid_fuel_tank", () -> new Item(new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> SMALL_SOLID_FUEL_TANK_NITRO = ITEMS.register("small_solid_fuel_tank_nitro", () -> new Item(new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> SMALL_AIR_TANK = ITEMS.register("small_air_tank", () -> new Item(new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> SMALL_ROCKET_FINS = ITEMS.register("small_rocket_fins", () -> new Item(new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> SMALL_BOMB_FINS = ITEMS.registerSimpleItem("small_bomb_fins", new Item.Properties().stacksTo(16));
    public static final DeferredItem<Item> BRASS_WIRE = ITEMS.register("brass_wire", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredItem<Item> SMALL_TORPEDO_THRUSTER = ITEMS.registerSimpleItem("small_torpedo_thruster", new Item.Properties().stacksTo(16));

    public static final DeferredItem<Item> INCOMPLETE_SMALL_ROCKET_FINS = ITEMS.register("incomplete_small_rocket_fins", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_SMALL_SOLID_FUEL_TANK = ITEMS.register("incomplete_small_solid_fuel_tank", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_SMALL_SOLID_FUEL_TANK_NITRO = ITEMS.register("incomplete_small_solid_fuel_tank_nitro", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_SMALL_AIR_TANK = ITEMS.register("incomplete_small_air_tank", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_SMALL_BOMB_FINS = ITEMS.registerSimpleItem("incomplete_small_bomb_fins", new Item.Properties().stacksTo(1));
    public static final DeferredItem<Item> INCOMPLETE_SMALL_TORPEDO_THRUSTER = ITEMS.registerSimpleItem("incomplete_small_torpedo_thruster", new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> COAL_DUST = ITEMS.registerSimpleItem("coal_dust", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> SQUARE_IRON_SHEET = ITEMS.registerSimpleItem("square_iron_sheet", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> LONG_IRON_SHEET = ITEMS.registerSimpleItem("long_iron_sheet", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> LONG_IRON_SHEET_PACK = ITEMS.register("long_iron_sheet_pack", () -> new Item(new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> LAUNCH_TUBE = ITEMS.registerSimpleItem("launch_tube", new Item.Properties().stacksTo(16));
    public static final DeferredItem<Item> INCOMPLETE_LAUNCH_TUBE = ITEMS.registerSimpleItem("incomplete_launch_tube", new Item.Properties().stacksTo(1));
    public static final DeferredItem<Item> IRON_BASE_SMALL_WARHEAD = ITEMS.registerSimpleItem("iron_base_small_warhead", new Item.Properties().stacksTo(4));
    public static final DeferredItem<Item> INCOMPLETE_IRON_BASE_SMALL_WARHEAD = ITEMS.registerSimpleItem("incomplete_iron_base_small_warhead", new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> RAW_ROCKET_FUEL = ITEMS.register("raw_rocket_fuel", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredItem<Item> RAW_ROCKET_FUEL_NITRO = ITEMS.register("raw_rocket_fuel_nitro", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredItem<Item> SOLID_ROCKET_FUEL = ITEMS.register("solid_rocket_fuel", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredItem<Item> SOLID_ROCKET_FUEL_NITRO = ITEMS.register("solid_rocket_fuel_nitro", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredItem<Item> NITRO_ROCKET_FUEL = ITEMS.register("nitro_rocket_fuel", () -> new Item(new Item.Properties().stacksTo(64)));

    public static final FoodProperties GUN_MOIST_NUGGET_PROPERTIES = new FoodProperties.Builder().nutrition(3).saturationModifier(0.6f).build();
    public static final DeferredItem<Item> GUN_MOIST_NUGGET = ITEMS.register("gun_moist_nugget", () -> new gun_moist_nugget(new Item.Properties().food(GUN_MOIST_NUGGET_PROPERTIES)));
    public static final DeferredItem<Item> ACHIEVEMENT_ICON_QUESTIONMARK = ITEMS.register("achievement_icon_questionmark", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<SoundEvent, SoundEvent> ROCKET_ENGINE = SOUND_EVENTS.register("rocket_engine", () -> SoundEvent.createVariableRangeEvent(resource("rocket_engine")));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MUNITIONS_TAB = CREATIVE_MODE_TABS.register("munitions_tab", ctt_creative_tab::create);

    public static final DeferredItem<Item> NITRO_MARK = ITEMS.register("nitro_mark", () -> new Item(new Item.Properties().stacksTo(1)));

    public createtorpedotroubles(IEventBus modEventBus, ModContainer modContainer) {
        ctt_registrate.REGISTRATE.registerEventListeners(modEventBus);
        ctt_entity_types.register();
        ctt_menu_types.register();

        modEventBus.addListener(this::commonSetup);
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        AllFluids.register();
        CREATIVE_MODE_TABS.register(modEventBus);
        ctt_data_components.DATA_COMPONENTS.register(modEventBus);
        ctt_recipe_serializers.RECIPE_SERIALIZERS.register(modEventBus);
        ctt_block_entity_types.BLOCK_ENTITY_TYPES.register(modEventBus);
        modEventBus.addListener(ctt_fluid_capability::register);
        SOUND_EVENTS.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);
        Config.register((type, spec) -> modContainer.registerConfig(type, spec));
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        ctt_creative_tab.init();
        LOGGER.info("HELLO FROM COMMON SETUP");

        ItemDescription.useKey(SMALL_HE_ROCKET.get(), "createtorpedotroubles.small_he_rocket");
        ItemDescription.useKey(SMALL_SHRAPNEL_ROCKET.get(), "createtorpedotroubles.small_shrapnel_rocket");
        ItemDescription.useKey(SMALL_SMOKE_ROCKET.get(), "createtorpedotroubles.small_smoke_rocket");
        ItemDescription.useKey(SMALL_LIQUID_ROCKET.get(), "createtorpedotroubles.small_liquid_rocket");
        ItemDescription.useKey(SMALL_APHE_ROCKET.get(), "createtorpedotroubles.small_aphe_rocket");
        ItemDescription.useKey(SMALL_NETHERSTEEL_ROCKET.get(), "createtorpedotroubles.small_nethersteel_rocket");

        ItemDescription.useKey(SMALL_HE_BOMB.get(), "createtorpedotroubles.small_he_bomb");
        ItemDescription.useKey(SMALL_SHRAPNEL_BOMB.get(), "createtorpedotroubles.small_shrapnel_bomb");
        ItemDescription.useKey(SMALL_SMOKE_BOMB.get(), "createtorpedotroubles.small_smoke_bomb");
        ItemDescription.useKey(SMALL_LIQUID_BOMB.get(), "createtorpedotroubles.small_liquid_bomb");
        ItemDescription.useKey(SMALL_APHE_BOMB.get(), "createtorpedotroubles.small_aphe_bomb");

        ItemDescription.useKey(SMALL_HE_TORPEDO.get(), "createtorpedotroubles.small_he_torpedo");

        ItemDescription.useKey(SMALL_HE_WARHEAD.get(), "createtorpedotroubles.small_he_warhead");
        ItemDescription.useKey(SMALL_SHRAPNEL_WARHEAD.get(), "createtorpedotroubles.small_shrapnel_warhead");
        ItemDescription.useKey(SMALL_SMOKE_WARHEAD.get(), "createtorpedotroubles.small_smoke_warhead");
        ItemDescription.useKey(SMALL_LIQUID_WARHEAD.get(), "createtorpedotroubles.small_liquid_warhead");
        ItemDescription.useKey(SMALL_APHE_WARHEAD.get(), "createtorpedotroubles.small_aphe_warhead");

        ItemDescription.useKey(DEBUG_BAZOOKA.get(), "createtorpedotroubles.debug_bazooka");

        ItemDescription.useKey(SMALL_MUNITIONS_HOLDER_ITEM.get(), "block.createtorpedotroubles.small_munitions_holder");
        ItemDescription.useKey(SMALL_MUNITIONS_CONNECTOR.get(), "createtorpedotroubles.small_munitions_connector");
        ItemDescription.useKey(QUAD_ROCKET_LAUNCHER_BLOCK_ITEM.get(), "block.createtorpedotroubles.quad_rocket_launcher");
        ItemDescription.useKey(AIR_INTAKE_ITEM.get(), "block.createtorpedotroubles.air_intake");

        ItemDescription.useKey(SMALL_SOLID_FUEL_TANK_NITRO.get(), "createtorpedotroubles.small_solid_fuel_tank_nitro");
        ItemDescription.useKey(INCOMPLETE_SMALL_SOLID_FUEL_TANK_NITRO.get(), "createtorpedotroubles.incomplete_small_fuel_tank_nitro");

        ItemDescription.useKey(BRASS_WIRE.get(), "createtorpedotroubles.brass_wire");
        ItemDescription.useKey(RAW_ROCKET_FUEL.get(), "createtorpedotroubles.raw_rocket_fuel");
        ItemDescription.useKey(RAW_ROCKET_FUEL_NITRO.get(), "createtorpedotroubles.raw_rocket_fuel_nitro");
        ItemDescription.useKey(SOLID_ROCKET_FUEL.get(), "createtorpedotroubles.solid_rocket_fuel");
        ItemDescription.useKey(SOLID_ROCKET_FUEL_NITRO.get(), "createtorpedotroubles.solid_rocket_fuel_nitro");
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HELLO from server starting");
    }

    public static ResourceLocation resource(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}