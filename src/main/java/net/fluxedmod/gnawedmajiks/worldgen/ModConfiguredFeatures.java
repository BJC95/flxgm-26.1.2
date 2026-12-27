package net.fluxedmod.gnawedmajiks.worldgen;

import net.fluxedmod.gnawedmajiks.GnawedMajiks;
import net.fluxedmod.gnawedmajiks.block.ModBlocks;
import net.fluxedmod.gnawedmajiks.tag.ModTags;
import net.fluxedmod.gnawedmajiks.worldgen.feature.GastricColumnsFeature;
import net.fluxedmod.gnawedmajiks.worldgen.feature.ModFeatures;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.BasaltColumnsFeature;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.SpruceFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.List;
import java.util.function.Supplier;

public class ModConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?,?>> GRIEF_KEY = registerKey("grief_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SORROWSPRUCE_TREE_KEY = registerKey("sorrowspruce_tree_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TOOTH_SPIKE_KEY = registerKey("tooth_spike_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TEAR_SPIKE_KEY = registerKey("tear_spike_key");
    public static final ResourceKey<ConfiguredFeature<?,?>> ROOTMOSS_VEGETATION = registerKey("rootmoss_vegetation_key");
    public static final ResourceKey<ConfiguredFeature<?,?>> ROOTMOSS_PATCH = registerKey("rootmoss_patch_key");
    public static final ResourceKey<ConfiguredFeature<?,?>> GASTRIC_DELTA = registerKey("gastric_delta_key");
    public static final ResourceKey<ConfiguredFeature<?,?>> SMALL_GASTRIC_COLUMNS = registerKey("small_gastric_columns_key");
    public static final ResourceKey<ConfiguredFeature<?,?>> LARGE_GASTRIC_COLUMNS = registerKey("large_gastric_columns_key");


    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        List<OreConfiguration.TargetBlockState> grief = List.of(
                OreConfiguration.target(new TagMatchTest(ModTags.Blocks.TEAR_BLOCKS), ModBlocks.GRIEF.get().defaultBlockState()));

        register(context, GRIEF_KEY, Feature.ORE, new OreConfiguration(grief, 5));


        register(context, SORROWSPRUCE_TREE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.SORROWSPRUCE_LOG.get()),
                new StraightTrunkPlacer(7, 3, 5),

                BlockStateProvider.simple(ModBlocks.SORROWSPRUCE_LEAVES.get()),
                new SpruceFoliagePlacer(ConstantInt.of(3), ConstantInt.of(4), ConstantInt.of(1)),

                new TwoLayersFeatureSize(1, 0, 2))
                .belowTrunkProvider(BlockStateProvider.simple(ModBlocks.FROZEN_TEARS.get()))
                .build());

        register(context, TOOTH_SPIKE_KEY, Feature.SPIKE, new SpikeConfiguration(
                ModBlocks.FANG_BLOCK.get().defaultBlockState(),
                BlockPredicate.matchesBlocks(ModBlocks.TOOTHSLATE.get()),
                BlockPredicate.matchesBlocks(ModBlocks.FANG_BLOCK.get())
        ));
        register(context, TEAR_SPIKE_KEY, Feature.SPIKE, new SpikeConfiguration(
                Blocks.BLUE_ICE.defaultBlockState(),
                BlockPredicate.matchesBlocks(ModBlocks.COMPRESSED_TEARS.get(), ModBlocks.FROZEN_TEARS.get()),
                BlockPredicate.matchesBlocks(Blocks.BLUE_ICE)
        ));
        FeatureUtils.register(
                context,
                ROOTMOSS_VEGETATION,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(
                                WeightedList.<BlockState>builder()
                                        .add(ModBlocks.ROOTMOSS_CARPET.get().defaultBlockState())
                        )
                )
        );

        register(
                context,
                ROOTMOSS_PATCH,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        ModTags.Blocks.ROOTMOSS_REPLACEABLE,
                        BlockStateProvider.simple(ModBlocks.ROOTMOSS.get()),
                        PlacementUtils.inlinePlaced(context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(ROOTMOSS_VEGETATION)),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.0F,
                        5,
                        0.3F,
                        UniformInt.of(2, 4),
                        0.75F
                )
        );

        register(
                context,
                GASTRIC_DELTA,
                Feature.DELTA_FEATURE,
                new DeltaFeatureConfiguration(Blocks.LAVA.defaultBlockState(), Blocks.MAGMA_BLOCK.defaultBlockState(), UniformInt.of(3, 7), UniformInt.of(0, 2))
        );

        register(context, SMALL_GASTRIC_COLUMNS, ModFeatures.GASTRIC_COLUMNS.get(), new ColumnFeatureConfiguration(ConstantInt.of(1), UniformInt.of(1, 4)));
        register(context, LARGE_GASTRIC_COLUMNS, ModFeatures.GASTRIC_COLUMNS.get(), new ColumnFeatureConfiguration(UniformInt.of(2, 3), UniformInt.of(5, 10)));

    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(GnawedMajiks.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                          ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}

