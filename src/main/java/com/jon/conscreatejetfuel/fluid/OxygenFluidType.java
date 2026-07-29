package com.jon.conscreatejetfuel.fluid;

import com.jon.conscreatejetfuel.CreateJetFuel;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.fluids.FluidType;

public class OxygenFluidType extends FluidType {

    private static final ResourceLocation STILL =
            ResourceLocation.fromNamespaceAndPath(
                    CreateJetFuel.MOD_ID,
                    "block/oxygen_still"
            );


    private static final ResourceLocation FLOWING =
            ResourceLocation.fromNamespaceAndPath(
                    CreateJetFuel.MOD_ID,
                    "block/oxygen_flow"
            );

    public OxygenFluidType(Properties properties) {
        super(properties);
    }


    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {

        event.registerFluidType(
                new IClientFluidTypeExtensions() {

                    @Override
                    public ResourceLocation getStillTexture() {
                        return STILL;
                    }


                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return FLOWING;
                    }

                },
                ModFluidTypes.OXYGEN_TYPE.get()
        );
    }
}