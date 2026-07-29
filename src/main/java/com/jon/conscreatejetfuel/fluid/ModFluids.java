package com.jon.conscreatejetfuel.fluid;

import com.jon.conscreatejetfuel.CreateJetFuel;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;


public class ModFluids {

    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(
                    Registries.FLUID,
                    CreateJetFuel.MOD_ID
            );


    public static final DeferredHolder<Fluid, Fluid> FLOWING_JET_FUEL =
            FLUIDS.register(
                    "flowing_jet_fuel",
                    JetFuelFluid.Flowing::new
            );


    public static final DeferredHolder<Fluid, Fluid> JET_FUEL =
            FLUIDS.register(
                    "jet_fuel",
                    JetFuelFluid.Source::new
            );

    public static final DeferredHolder<Fluid, Fluid> FLOWING_KEROSENE =
            FLUIDS.register(
                    "flowing_kerosene",
                    KeroseneFluid.Flowing::new
            );


    public static final DeferredHolder<Fluid, Fluid> KEROSENE =
            FLUIDS.register(
                    "kerosene",
                    KeroseneFluid.Source::new
            );

    public static final DeferredHolder<Fluid, Fluid> FLOWING_HYDROGEN =
            FLUIDS.register(
                    "flowing_hydrogen",
                    HydrogenFluid.Flowing::new
            );


    public static final DeferredHolder<Fluid, Fluid> HYDROGEN =
            FLUIDS.register(
                    "hydrogen",
                    HydrogenFluid.Source::new
            );

    public static final DeferredHolder<Fluid, Fluid> FLOWING_OXYGEN =
            FLUIDS.register(
                    "flowing_oxygen",
                    OxygenFluid.Flowing::new
            );


    public static final DeferredHolder<Fluid, Fluid> OXYGEN =
            FLUIDS.register(
                    "oxygen",
                    OxygenFluid.Source::new
            );

    public static final DeferredHolder<Fluid, Fluid> FLOWING_APJF =
            FLUIDS.register(
                    "flowing_apjf",
                    APJFFluid.Flowing::new
            );


    public static final DeferredHolder<Fluid, Fluid> APJF =
            FLUIDS.register(
                    "apjf",
                    APJFFluid.Source::new
            );


    public static void register(IEventBus eventBus) {
        FLUIDS.register(eventBus);
    }
}