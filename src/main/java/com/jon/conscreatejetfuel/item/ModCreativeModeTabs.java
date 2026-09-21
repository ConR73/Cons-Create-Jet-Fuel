package com.jon.conscreatejetfuel.item;

import com.jon.conscreatejetfuel.CreateJetFuel;
import com.jon.conscreatejetfuel.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CreateJetFuel.MOD_ID);

    public static final Supplier<CreativeModeTab> CREATE_JET_FUEL_TAB = CREATIVE_MODE_TAB.register("create_jet_fuel_tab",
            ()-> CreativeModeTab.builder().icon(()-> new ItemStack(ModItems.ALUMINIUM.get()))
                    .title(Component.translatable("creativetab.conscreatejetfuel.jetfuel_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.ALUMINIUM);
                        output.accept(ModItems.ALUMINIUM_NUGGET);
                        output.accept(ModItems.ALUMINIUM_PLATE);
                        output.accept(ModItems.BAUXITE_CLUMP);
                        output.accept(ModItems.SALTPETER);
                        output.accept(ModItems.SULFUR_CLUMP);
                        output.accept(ModItems.KEROSENE_BUCKET);
                        output.accept((ItemLike) ModItems.JET_FUEL_BUCKET);
                        output.accept((ItemLike) ModItems.HYDROGEN_BUCKET);
                        output.accept((ItemLike) ModItems.OXYGEN_BUCKET);
                        output.accept((ItemLike) ModItems.APJF_BUCKET);
                        //Blocks Start here
                        output.accept(ModBlocks.ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.BAUXITE_BLOCK);
                        output.accept(ModBlocks.BAUXITE_ORE);
                        output.accept(ModBlocks.SULFUR_ORE);
                        output.accept(ModBlocks.DEEPSLATE_SULFUR_ORE);
                        output.accept(ModBlocks.HAZARD_BLOCK);
                        output.accept(ModBlocks.SULFUR_BLOCK);
                        //grated
                        output.accept(ModBlocks.GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.LIGHT_GRAY_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.GRAY_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.BLACK_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.BROWN_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.RED_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.ORANGE_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.YELLOW_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.LIME_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.GREEN_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.CYAN_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.LIGHT_BLUE_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.BLUE_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.PURPLE_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.MAGENTA_GRATED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.PINK_GRATED_ALUMINIUM_BLOCK);
                        //slatted
                        output.accept(ModBlocks.SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.LIGHT_GRAY_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.GRAY_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.BLACK_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.BROWN_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.RED_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.ORANGE_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.YELLOW_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.LIME_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.GREEN_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.CYAN_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.LIGHT_BLUE_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.BLUE_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.PURPLE_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.MAGENTA_SLATTED_ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.PINK_SLATTED_ALUMINIUM_BLOCK);
                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
