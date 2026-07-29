package com.jon.conscreatejetfuel.fluid;

import com.jon.conscreatejetfuel.CreateJetFuel;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.IEventBus;

import net.neoforged.neoforge.fluids.FluidType;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;

public class ModFluidTypes {

    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(
                    NeoForgeRegistries.Keys.FLUID_TYPES,
                    CreateJetFuel.MOD_ID
            );

    public static final DeferredHolder<FluidType, FluidType> JET_FUEL_TYPE =
            FLUID_TYPES.register("jet_fuel",
                    () -> new JetFuelFluidType(
                            FluidType.Properties.create()
                                    .density(800)
                                    .viscosity(1200)
                    )
            );

    public static final DeferredHolder<FluidType, FluidType> KEROSENE_TYPE =
            FLUID_TYPES.register("kerosene",
                    () -> new JetFuelFluidType(
                            FluidType.Properties.create()
                                    .density(800)
                                    .viscosity(1200)
                    )
            );

    public static final DeferredHolder<FluidType, FluidType> HYDROGEN_TYPE =
            FLUID_TYPES.register("hydrogen",
                    () -> new JetFuelFluidType(
                            FluidType.Properties.create()
                                    .density(800)
                                    .viscosity(1200)
                    )
            );

    public static final DeferredHolder<FluidType, FluidType> OXYGEN_TYPE =
            FLUID_TYPES.register("oxygen",
                    () -> new JetFuelFluidType(
                            FluidType.Properties.create()
                                    .density(800)
                                    .viscosity(1200)
                    )
            );

    public static final DeferredHolder<FluidType, FluidType> APJF_TYPE =
            FLUID_TYPES.register("apjf",
                    () -> new JetFuelFluidType(
                            FluidType.Properties.create()
                                    .density(800)
                                    .viscosity(1200)
                    )
            );


    public static void register(IEventBus bus) {
        FLUID_TYPES.register(bus);
    }

    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {

        //jetfuel
        event.registerFluidType(
                new IClientFluidTypeExtensions() {

                    @Override
                    public ResourceLocation getStillTexture() {
                        return ResourceLocation.fromNamespaceAndPath(
                                CreateJetFuel.MOD_ID,
                                "block/jet_fuel_still"
                        );
                    }


                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return ResourceLocation.fromNamespaceAndPath(
                                CreateJetFuel.MOD_ID,
                                "block/jet_fuel_flow"
                        );
                    }


                    @Override
                    public int getTintColor() {
                        return 0xFFFFFFFF;
                    }

                },
                JET_FUEL_TYPE.get()
        );

        //kerosene
        event.registerFluidType(
                new IClientFluidTypeExtensions() {

                    @Override
                    public ResourceLocation getStillTexture() {
                        return ResourceLocation.fromNamespaceAndPath(
                                CreateJetFuel.MOD_ID,
                                "block/kerosene_still"
                        );
                    }


                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return ResourceLocation.fromNamespaceAndPath(
                                CreateJetFuel.MOD_ID,
                                "block/kerosene_flow"
                        );
                    }


                    @Override
                    public int getTintColor() {
                        return 0xFFFFFFFF;
                    }

                },
                KEROSENE_TYPE.get()
        );

        //hydrogen
        event.registerFluidType(
                new IClientFluidTypeExtensions() {

                    @Override
                    public ResourceLocation getStillTexture() {
                        return ResourceLocation.fromNamespaceAndPath(
                                CreateJetFuel.MOD_ID,
                                "block/hydrogen_still"
                        );
                    }


                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return ResourceLocation.fromNamespaceAndPath(
                                CreateJetFuel.MOD_ID,
                                "block/hydrogen_flow"
                        );
                    }


                    @Override
                    public int getTintColor() {
                        return 0xFFFFFFFF;
                    }

                },
                HYDROGEN_TYPE.get()
        );

        //Oxygen
        event.registerFluidType(
                new IClientFluidTypeExtensions() {

                    @Override
                    public ResourceLocation getStillTexture() {
                        return ResourceLocation.fromNamespaceAndPath(
                                CreateJetFuel.MOD_ID,
                                "block/oxygen_still"
                        );
                    }


                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return ResourceLocation.fromNamespaceAndPath(
                                CreateJetFuel.MOD_ID,
                                "block/oxygen_flow"
                        );
                    }


                    @Override
                    public int getTintColor() {
                        return 0xFFFFFFFF;
                    }

                },
                OXYGEN_TYPE.get()
        );

        //APJF (Aluminium Processed Jet Fuel)
        event.registerFluidType(
                new IClientFluidTypeExtensions() {

                    @Override
                    public ResourceLocation getStillTexture() {
                        return ResourceLocation.fromNamespaceAndPath(
                                CreateJetFuel.MOD_ID,
                                "block/apjf_still"
                        );
                    }


                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return ResourceLocation.fromNamespaceAndPath(
                                CreateJetFuel.MOD_ID,
                                "block/apjf_flow"
                        );
                    }


                    @Override
                    public int getTintColor() {
                        return 0xFFFFFFFF;
                    }

                },
                APJF_TYPE.get()
        );
    }
}
