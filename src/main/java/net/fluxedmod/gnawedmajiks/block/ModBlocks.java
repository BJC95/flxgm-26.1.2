package net.fluxedmod.gnawedmajiks.block;

import com.mojang.serialization.MapCodec;
import net.fluxedmod.gnawedmajiks.GnawedMajiks;
import net.fluxedmod.gnawedmajiks.block.custom.*;
import net.fluxedmod.gnawedmajiks.item.ModItems;
import net.fluxedmod.gnawedmajiks.worldgen.tree.ModTreeGrowers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(GnawedMajiks.MOD_ID);
    // SORROWSPRUCE
    public static final DeferredBlock<Block> SORROWSPRUCE_PLANKS = registerBlock("sorrowspruce_planks",
            properties -> new Block(properties
                    .strength(2f)
                    .explosionResistance(3f)
                    .ignitedByLava()
                    .sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SORROWSPRUCE_LOG = registerBlock("sorrowspruce_log",
            properties -> new ModFlammableRotatedPillarBlock(properties
                    .strength(2f)
                    .explosionResistance(3f)
                    .ignitedByLava()
                    .sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> SORROWSPRUCE_WOOD = registerBlock("sorrowspruce_wood",
            properties -> new ModFlammableRotatedPillarBlock(properties
                    .strength(2f)
                    .explosionResistance(3f)
                    .ignitedByLava()
                    .sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> STRIPPED_SORROWSPRUCE_LOG = registerBlock("stripped_sorrowspruce_log",
            properties -> new ModFlammableRotatedPillarBlock(properties
                    .strength(2f)
                    .explosionResistance(3f)
                    .ignitedByLava()
                    .sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> STRIPPED_SORROWSPRUCE_WOOD = registerBlock("stripped_sorrowspruce_wood",
            properties -> new ModFlammableRotatedPillarBlock(properties
                    .strength(2f)
                    .explosionResistance(3f)
                    .ignitedByLava()
                    .sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SORROWSPRUCE_STAIRS = registerBlock("sorrowspruce_stairs",
            properties -> new StairBlock(ModBlocks.SORROWSPRUCE_PLANKS.get().defaultBlockState(), properties
                    .strength(2f)
                    .explosionResistance(3f)
                    .ignitedByLava()
                    .sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> SORROWSPRUCE_SLAB = registerBlock("sorrowspruce_slab",
            properties -> new SlabBlock(properties
                    .strength(2f)
                    .explosionResistance(3f)
                    .ignitedByLava()
                    .sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> SORROWSPRUCE_PRESSURE_PLATE = registerBlock("sorrowspruce_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.SPRUCE, properties
                    .strength(2f)
                    .explosionResistance(3f)
                    .forceSolidOn()
                    .noCollision()
                    .pushReaction(PushReaction.DESTROY)
                    .ignitedByLava()
                    .sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> SORROWSPRUCE_BUTTON = registerBlock("sorrowspruce_button",
            properties -> new ButtonBlock(BlockSetType.SPRUCE, 20, properties
                    .strength(2f)
                    .explosionResistance(3f)
                    .noCollision()
                    .pushReaction(PushReaction.DESTROY)
                    .ignitedByLava()
                    .sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> SORROWSPRUCE_FENCE = registerBlock("sorrowspruce_fence",
            properties -> new FenceBlock(properties
                    .strength(2f)
                    .explosionResistance(3f)
                    .ignitedByLava()
                    .sound(SoundType.WOOD)));
        public static final DeferredBlock<Block> SORROWSPRUCE_FENCE_GATE = registerBlock("sorrowspruce_fence_gate",
            properties -> new FenceGateBlock(WoodType.SPRUCE, properties
                    .strength(2f)
                    .explosionResistance(3f)
                    .ignitedByLava()
                    .sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> SORROWSPRUCE_LEAVES = registerBlock("sorrowspruce_leaves",
            properties -> new UntintedParticleLeavesBlock(0.6f, ParticleTypes.FALLING_OBSIDIAN_TEAR,
                    properties.mapColor(MapColor.TERRACOTTA_PURPLE).strength(0.2F)
                            .randomTicks().sound(SoundType.GRASS)
                            .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
                            .isSuffocating((state, level, pos) -> false)
                            .isViewBlocking((state, level, pos) -> false)
                            .ignitedByLava().pushReaction(PushReaction.DESTROY)
                            .isRedstoneConductor((state, level, pos) -> false)) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 30;
                }
            });


    public static final DeferredBlock<Block> SORROWSPRUCE_SAPLING = registerBlock("sorrowspruce_sapling",
            properties -> new ModSaplingBlock(ModTreeGrowers.SORROWSPRUCE, properties.mapColor(MapColor.PLANT).noCollision()
                    .randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY), () -> ModBlocks.FROZEN_TEARS.get()));
    public static final DeferredBlock<Block> POTTED_SORROWSPRUCE_SAPLING = BLOCKS.registerBlock("potted_sorrowspruce_sapling",
            properties -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, SORROWSPRUCE_SAPLING,
                    properties.noOcclusion().instabreak().pushReaction(PushReaction.DESTROY)));

    // CAVITY
    public static final DeferredBlock<Block> TOOTHSLATE = registerBlock("toothslate",
            properties -> new Block(properties
                    .strength(1.5f)
                    .explosionResistance(6f)
                    .sound(SoundType.BONE_BLOCK)));
    public static final DeferredBlock<Block> FANG_BLOCK = registerBlock("fang_block",
            properties -> new Block(properties
                    .strength(3.5f)
                    .explosionResistance(6f)
                    .sound(SoundType.BONE_BLOCK)));
    public static final DeferredBlock<Block> SANGUINE_TOOTHSLATE = registerBlock("sanguine_toothslate",
            properties -> new Block(properties
                    .strength(1.5f)
                    .explosionResistance(6f)
                    .sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> NEUROSAND = registerBlock("neurosand",
            properties -> new FallingBlock(properties
                    .strength(0.5f)
                    .explosionResistance(0.5f)
                    .sound(SoundType.SAND)) {
                @Override
                protected MapCodec<? extends FallingBlock> codec() {
                    return null;
                }

                @Override
                public int getDustColor(BlockState blockState, BlockGetter level, BlockPos pos) {
                    return ARGB.color(255,151,228);
                }
            });
    public static final DeferredBlock<Block> NEUROSANDSTONE = registerBlock("neurosandstone",
            properties -> new Block(properties
                    .strength(0.8f)
                    .explosionResistance(0.8f)
                    .sound(SoundType.DRIPSTONE_BLOCK)));
    public static final DeferredBlock<Block> CHARRED_TOOTHSLATE = registerBlock("charred_toothslate",
            properties -> new Block(properties
                    .strength(1.5f)
                    .explosionResistance(6f)
                    .sound(SoundType.BASALT)));
    public static final DeferredBlock<Block> FROZEN_TEARS = registerBlock("frozen_tears",
            properties -> new Block(properties
                    .strength(0.9f)
                    .explosionResistance(0.9f)
                    .sound(SoundType.GLASS)));
    public static final DeferredBlock<Block> COMPRESSED_TEARS = registerBlock("compressed_frozen_tears",
            properties -> new Block(properties
                    .friction(0.999f)
                    .strength(1.9f)
                    .explosionResistance(2.3f)
                    .sound(SoundType.BASALT)));
    public static final DeferredBlock<Block> GRIEF = registerBlock("concentrated_grief",
            properties -> new Block(properties
                    .strength(8.5f)
                    .explosionResistance(6f)
                    .sound(SoundType.AMETHYST)));

    public static final DeferredBlock<Block> ROOTMOSS = registerBlock("rootmoss",
            properties -> new Block(properties
                    .strength(0.2f)
                    .explosionResistance(0.2f)
                    .sound(SoundType.MOSS))
            {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public boolean ignitedByLava(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 100;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }
            });
    public static final DeferredBlock<Block> ROOTMOSS_CARPET = registerBlock("rootmoss_carpet",
            properties -> new MossyCarpetBlock(properties
                    .strength(0.2f)
                    .explosionResistance(0.2f)
                    .sound(SoundType.MOSS))

            {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public boolean ignitedByLava(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 100;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }
            });

    // PEDESTALS
    public static final DeferredBlock<Block> PRI_PEDESTAL = registerBlock("primary_dental_pedestal",
            properties -> new PriPedestalBlock(properties
                    .strength(4f)
                    .explosionResistance(3f)
                    .noOcclusion()
                    .sound(SoundType.STONE)));
    public static final DeferredBlock<Block> SEC_PEDESTAL = registerBlock("secondary_dental_pedestal",
            properties -> new SecPedestalBlock(properties
                    .strength(4f)
                    .explosionResistance(3f)
                    .noOcclusion()
                    .sound(SoundType.STONE)));
    public static final DeferredBlock<Block> TRI_PEDESTAL = registerBlock("tertiary_dental_pedestal",
            properties -> new TriPedestalBlock(properties
                    .strength(4f)
                    .explosionResistance(3f)
                    .noOcclusion()
                    .sound(SoundType.STONE)));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name,
                properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
