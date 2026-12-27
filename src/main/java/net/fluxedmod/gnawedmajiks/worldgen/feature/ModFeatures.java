package net.fluxedmod.gnawedmajiks.worldgen.feature;

import net.fluxedmod.gnawedmajiks.GnawedMajiks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.ColumnFeatureConfiguration;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, GnawedMajiks.MOD_ID);

    public static final DeferredHolder<Feature<?>, GastricColumnsFeature> GASTRIC_COLUMNS =
            FEATURES.register("gastric_columns", () -> new GastricColumnsFeature(ColumnFeatureConfiguration.CODEC));

    public static void register(IEventBus eventBus) {
        FEATURES.register(eventBus);
    }
}
