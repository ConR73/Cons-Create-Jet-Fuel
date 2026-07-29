package com.jon.conscreatejetfuel.fluid;

import com.jon.conscreatejetfuel.block.ModBlocks;
import com.jon.conscreatejetfuel.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.fluids.FluidType;

    public abstract class KeroseneFluid extends FlowingFluid {


        @Override
        public FluidType getFluidType() {
            return ModFluidTypes.KEROSENE_TYPE.get();
        }


        @Override
        public FlowingFluid getFlowing() {
            return (FlowingFluid) ModFluids.FLOWING_KEROSENE.value();
        }


        @Override
        public FlowingFluid getSource() {
            return (FlowingFluid) ModFluids.KEROSENE.value();
        }


        @Override
        public Item getBucket() {
            return ModItems.KEROSENE_BUCKET.get();
        }


        @Override
        protected void createFluidStateDefinition(
                StateDefinition.Builder<Fluid, FluidState> builder
        ) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }


        @Override
        protected BlockState createLegacyBlock(FluidState state) {
            return ModBlocks.KEROSENE_BLOCK.get()
                    .defaultBlockState()
                    .setValue(
                            LiquidBlock.LEVEL,
                            getLegacyLevel(state)
                    );
        }

        @Override
        public boolean isSame(Fluid fluid) {
            return fluid == ModFluids.KEROSENE.value()
                    || fluid == ModFluids.FLOWING_KEROSENE.value();
        }

        @Override
        protected boolean canConvertToSource(Level level) {
            return false;
        }


        @Override
        protected void beforeDestroyingBlock(
                LevelAccessor levelAccessor,
                BlockPos pos,
                BlockState state
        ) {

        }


        @Override
        protected int getSlopeFindDistance(LevelReader levelReader) {
            return 3;
        }


        @Override
        protected int getDropOff(LevelReader levelReader) {
            return 2;
        }


        @Override
        public int getTickDelay(LevelReader levelReader) {
            return 8;
        }


        @Override
        protected float getExplosionResistance() {
            return 100f;
        }


        @Override
        protected boolean canBeReplacedWith(
                FluidState state,
                BlockGetter getter,
                BlockPos pos,
                Fluid fluid,
                Direction direction
        ) {
            return false;
        }

        public abstract boolean isSource();

        public abstract FluidState getNewFluidState(FluidState oldState);


        public static class Source extends KeroseneFluid {

            @Override
            public boolean isSource() {
                return true;
            }

            @Override
            public FluidState getNewFluidState(FluidState oldState) {
                return null;
            }

            @Override
            public boolean isSource(FluidState fluidState) {
                return true;
            }

            @Override
            public int getAmount(FluidState state) {
                return 8;
            }

        }


        public static class Flowing extends KeroseneFluid {

            @Override
            public boolean isSource() {
                return false;
            }


            @Override
            public boolean isSource(FluidState fluidState) {
                return false;
            }

            @Override
            public int getAmount(FluidState state) {
                return state.getValue(LEVEL);
            }


            @Override
            public FluidState getNewFluidState(FluidState oldState) {
                return defaultFluidState()
                        .setValue(LEVEL, oldState.getValue(LEVEL));
            }
        }
    }