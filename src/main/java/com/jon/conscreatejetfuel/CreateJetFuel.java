package com.jon.conscreatejetfuel;

import com.jon.conscreatejetfuel.block.ModBlocks;
import com.jon.conscreatejetfuel.fluid.ModFluidTypes;
import com.jon.conscreatejetfuel.fluid.ModFluids;
import com.jon.conscreatejetfuel.item.ModCreativeModeTabs;
import com.jon.conscreatejetfuel.item.ModItems;
import net.neoforged.bus.api.Event;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;


// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CreateJetFuel.MOD_ID)
public class CreateJetFuel {
    public static final String MOD_ID = "conscreatejetfuel";
    private static final Logger LOGGER = LogUtils.getLogger();

    private void registerClientExtensions(RegisterClientExtensionsEvent event) {

        ModFluidTypes.registerClientExtensions(event);

    }



    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public CreateJetFuel(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        
        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        ModCreativeModeTabs.register(modEventBus);


        ModFluidTypes.register(modEventBus);
        ModFluids.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
}