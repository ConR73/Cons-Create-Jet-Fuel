package com.jon.conscreatejetfuel.item;

import com.jon.conscreatejetfuel.CreateJetFuel;
import com.jon.conscreatejetfuel.item.custom.FuelItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import com.jon.conscreatejetfuel.CreateJetFuel;
import com.jon.conscreatejetfuel.fluid.ModFluids;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.core.registries.Registries;


public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreateJetFuel.MOD_ID);

    //items
    public static final DeferredItem<Item> ALUMINIUM = ITEMS.register("aluminium_ingot",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ALUMINIUM_NUGGET = ITEMS.register("aluminium_nugget",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ALUMINIUM_PLATE = ITEMS.register("aluminium_plate",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BAUXITE_CLUMP = ITEMS.register("bauxite_clump",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SALTPETER = ITEMS.register("saltpeter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SULFUR_CLUMP = ITEMS.register("sulfur_clump",
            () -> new FuelItem(new Item.Properties(),2000));


    //fluid items

    public static final DeferredItem<BucketItem> JET_FUEL_BUCKET =
            ITEMS.register("jet_fuel_bucket",
                    () -> new BucketItem(
                            ModFluids.JET_FUEL.value(),
                            new Item.Properties()
                                    .stacksTo(1)
                                    .craftRemainder(Items.BUCKET)
                    ));

    public static final DeferredItem<BucketItem> KEROSENE_BUCKET =
            ITEMS.register("kerosene_bucket",
                    () -> new BucketItem(
                            ModFluids.KEROSENE.value(),
                            new Item.Properties()
                                    .stacksTo(1)
                                    .craftRemainder(Items.BUCKET)
                    ));

    public static final DeferredItem<BucketItem> HYDROGEN_BUCKET =
            ITEMS.register("hydrogen_bucket",
                    () -> new BucketItem(
                            ModFluids.HYDROGEN.value(),
                            new Item.Properties()
                                    .stacksTo(1)
                                    .craftRemainder(Items.BUCKET)
                    ));

    public static final DeferredItem<BucketItem> OXYGEN_BUCKET =
            ITEMS.register("oxygen_bucket",
                    () -> new BucketItem(
                            ModFluids.OXYGEN.value(),
                            new Item.Properties()
                                    .stacksTo(1)
                                    .craftRemainder(Items.BUCKET)
                    ));

    public static final DeferredItem<BucketItem> APJF_BUCKET =
            ITEMS.register("apjf_bucket",
                    () -> new BucketItem(
                            ModFluids.APJF.value(),
                            new Item.Properties()
                                    .stacksTo(1)
                                    .craftRemainder(Items.BUCKET)
                    ));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
