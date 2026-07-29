package com.jon.conscreatejetfuel.block;

import com.jon.conscreatejetfuel.CreateJetFuel;
import com.jon.conscreatejetfuel.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import com.jon.conscreatejetfuel.fluid.ModFluids;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.core.registries.Registries;


import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(CreateJetFuel.MOD_ID);

    public static final DeferredBlock<Block> ALUMINIUM_BLOCK = registerBlock("aluminium_block",
            ()-> new Block(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)
            )
    );
    public static final DeferredBlock<Block> BAUXITE_BLOCK = registerBlock("bauxite_block",
            ()-> new Block(BlockBehaviour.Properties.of()
                    .strength(1.75f)
                    .sound(SoundType.PACKED_MUD)
            )
    );
    public static final DeferredBlock<Block> BAUXITE_ORE = registerBlock("bauxite_ore",
            ()-> new Block(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)
            )
    );
    public static final DeferredBlock<Block> SULFUR_ORE = registerBlock("sulfur_ore",
            ()-> new Block(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)
            )
    );
    public static final DeferredBlock<Block> DEEPSLATE_SULFUR_ORE = registerBlock("deepslate_sulfur_ore",
            ()-> new Block(BlockBehaviour.Properties.of()
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)
            )
    );

//Fluids start here


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }



    public static final DeferredBlock<LiquidBlock> JET_FUEL_BLOCK =
            BLOCKS.register("jet_fuel",
                    () -> new LiquidBlock(
                            (FlowingFluid) ModFluids.JET_FUEL.value(),
                            BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)
                    )
            );

    public static final DeferredBlock<LiquidBlock> KEROSENE_BLOCK =
            BLOCKS.register("kerosene",
                    () -> new LiquidBlock(
                            (FlowingFluid) ModFluids.KEROSENE.value(),
                            BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)
                    )
            );

    public static final DeferredBlock<LiquidBlock> HYDROGEN_BLOCK =
            BLOCKS.register("hydrogen",
                    () -> new LiquidBlock(
                            (FlowingFluid) ModFluids.HYDROGEN.value(),
                            BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)
                    )
            );

    public static final DeferredBlock<LiquidBlock> OXYGEN_BLOCK =
            BLOCKS.register("oxygen",
                    () -> new LiquidBlock(
                            (FlowingFluid) ModFluids.OXYGEN.value(),
                            BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)
                    )
            );

    public static final DeferredBlock<LiquidBlock> APJF_BLOCK =
            BLOCKS.register("apfj",
                    () -> new LiquidBlock(
                            (FlowingFluid) ModFluids.APJF.value(),
                            BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)
                    )
            );



    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
