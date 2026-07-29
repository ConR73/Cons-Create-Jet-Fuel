package com.jon.conscreatejetfuel.client;

import com.jon.conscreatejetfuel.CreateJetFuel;
import com.jon.conscreatejetfuel.fluid.ModFluidTypes;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(
        modid = CreateJetFuel.MOD_ID,
        value = Dist.CLIENT
)
public class ClientFluidExtensions {

    //jetfuel
    public static final ResourceLocation JET_FUEL_STILL =
            ResourceLocation.fromNamespaceAndPath(
                    CreateJetFuel.MOD_ID,
                    "block/jet_fuel_still"
            );


    public static final ResourceLocation JET_FUEL_FLOW =
            ResourceLocation.fromNamespaceAndPath(
                    CreateJetFuel.MOD_ID,
                    "block/jet_fuel_flow"
            );

    //Kerosene
    public static final ResourceLocation KEROSENE_STILL =
            ResourceLocation.fromNamespaceAndPath(
                    CreateJetFuel.MOD_ID,
                    "block/kerosene_still"
            );


    public static final ResourceLocation KEROSENE_FLOW =
            ResourceLocation.fromNamespaceAndPath(
                    CreateJetFuel.MOD_ID,
                    "block/kerosene_flow"
            );

    //Hydrogen
    public static final ResourceLocation HYDROGEN_STILL =
            ResourceLocation.fromNamespaceAndPath(
                    CreateJetFuel.MOD_ID,
                    "block/hydrogen_still"
            );


    public static final ResourceLocation HYDROGEN_FLOW =
            ResourceLocation.fromNamespaceAndPath(
                    CreateJetFuel.MOD_ID,
                    "block/hydrogen_flow"
            );

    //oxygen
    public static final ResourceLocation OXYGEN_STILL =
            ResourceLocation.fromNamespaceAndPath(
                    CreateJetFuel.MOD_ID,
                    "block/oxygen_still"
            );


    public static final ResourceLocation OXYGEN_FLOW =
            ResourceLocation.fromNamespaceAndPath(
                    CreateJetFuel.MOD_ID,
                    "block/oxygen_flow"
            );

    //Aluminium Processed Jet Fuel
    public static final ResourceLocation APJF_STILL =
            ResourceLocation.fromNamespaceAndPath(
                    CreateJetFuel.MOD_ID,
                    "block/apjf_still"
            );


    public static final ResourceLocation APJF_FLOW =
            ResourceLocation.fromNamespaceAndPath(
                    CreateJetFuel.MOD_ID,
                    "block/apjf_flow"
            );

    @SubscribeEvent
    public static void registerFluidExtensions(RegisterClientExtensionsEvent event) {

        //jetfuel
        event.registerFluidType(
                new IClientFluidTypeExtensions() {

                    @Override
                    public ResourceLocation getStillTexture() {
                        return JET_FUEL_STILL;
                    }


                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return JET_FUEL_FLOW;
                    }

                },
                ModFluidTypes.JET_FUEL_TYPE.get()
        );

        //kerosene
        event.registerFluidType(
                new IClientFluidTypeExtensions() {

                    @Override
                    public ResourceLocation getStillTexture() {
                        return KEROSENE_STILL;
                    }


                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return KEROSENE_FLOW;
                    }

                },
                ModFluidTypes.KEROSENE_TYPE.get()
        );

        //hydrogen
        event.registerFluidType(
                new IClientFluidTypeExtensions() {

                    @Override
                    public ResourceLocation getStillTexture() {
                        return HYDROGEN_STILL;
                    }


                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return HYDROGEN_FLOW;
                    }

                },
                ModFluidTypes.HYDROGEN_TYPE.get()
        );

        //oxygen
        event.registerFluidType(
                new IClientFluidTypeExtensions() {

                    @Override
                    public ResourceLocation getStillTexture() {
                        return OXYGEN_STILL;
                    }


                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return OXYGEN_FLOW;
                    }

                },
                ModFluidTypes.OXYGEN_TYPE.get()
        );

        //ALuminium Processed Jet Fuel
        event.registerFluidType(
                new IClientFluidTypeExtensions() {

                    @Override
                    public ResourceLocation getStillTexture() {
                        return APJF_STILL;
                    }


                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return APJF_FLOW;
                    }

                },
                ModFluidTypes.APJF_TYPE.get()
        );
    }
}