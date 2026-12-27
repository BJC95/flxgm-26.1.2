package net.fluxedmod.gnawedmajiks.worldgen;

import net.fluxedmod.gnawedmajiks.GnawedMajiks;
import net.fluxedmod.gnawedmajiks.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> GRIEF = registerKey("grief_placed");
    public static final ResourceKey<PlacedFeature> SORROWSPRUCE_TREE = registerKey("sorrowspruce_tree_placed");
    public static final ResourceKey<PlacedFeature> TOOTH_SPIKE = registerKey("tooth_spike_placed");
    public static final ResourceKey<PlacedFeature> TEAR_SPIKE = registerKey("tear_spike_placed");
    public static final ResourceKey<PlacedFeature> ROOTMOSS = registerKey("rootmoss_placed");
    public static final ResourceKey<PlacedFeature> SMALL_GASTRIC_COLUMNS = registerKey("small_gastric_columns_placed");
    public static final ResourceKey<PlacedFeature> LARGE_GASTRIC_COLUMNS = registerKey("large_gastric_columns_placed");
    public static final ResourceKey<PlacedFeature> GASTRIC_DELTA = registerKey("gastric_delta_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, GRIEF, configuredFeatures.getOrThrow(ModConfiguredFeatures.GRIEF_KEY),
                ModOrePlacements.commonOrePlacement(12,
                        HeightRangePlacement.triangle(VerticalAnchor.absolute(64), VerticalAnchor.absolute(256))));

        register(context, SORROWSPRUCE_TREE, configuredFeatures.getOrThrow(ModConfiguredFeatures.SORROWSPRUCE_TREE_KEY),
                List.of(
                        CountPlacement.of(UniformInt.of(16,32)),
                        InSquarePlacement.spread(),
                        PlacementUtils.RANGE_10_10,
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(96), VerticalAnchor.absolute(256)),
                        BlockPredicateFilter.forPredicate(
                                BlockPredicate.wouldSurvive(ModBlocks.SORROWSPRUCE_SAPLING.get().defaultBlockState(),Vec3i.ZERO))
                ));
        register(context, TOOTH_SPIKE, configuredFeatures.getOrThrow(ModConfiguredFeatures.TOOTH_SPIKE_KEY),
                List.of(
                        CountPlacement.of(UniformInt.of(4, 5)),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(70), VerticalAnchor.absolute(300))
                ));
        register(context, TEAR_SPIKE, configuredFeatures.getOrThrow(ModConfiguredFeatures.TEAR_SPIKE_KEY),
                List.of(
                        CountPlacement.of(UniformInt.of(1, 4)),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(70), VerticalAnchor.absolute(300))
                ));

        register(context, ROOTMOSS, configuredFeatures.getOrThrow(ModConfiguredFeatures.ROOTMOSS_PATCH),
                List.of(
                        CountPlacement.of(UniformInt.of(1, 4)),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(90), VerticalAnchor.absolute(312))
                ));
        PlacementUtils.register(context, GASTRIC_DELTA, configuredFeatures.getOrThrow(ModConfiguredFeatures.GASTRIC_DELTA),
                List.of(CountOnEveryLayerPlacement.of(40)));
        register(context, SMALL_GASTRIC_COLUMNS, configuredFeatures.getOrThrow(ModConfiguredFeatures.SMALL_GASTRIC_COLUMNS),
                List.of(CountOnEveryLayerPlacement.of(4)));
        register(context, LARGE_GASTRIC_COLUMNS, configuredFeatures.getOrThrow(ModConfiguredFeatures.LARGE_GASTRIC_COLUMNS),
                List.of(CountOnEveryLayerPlacement.of(2)));


    }

    public static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(GnawedMajiks.MOD_ID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                 Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                          ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }

}
