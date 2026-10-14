package net.fluxedmod.gnawedmajiks.entity;

import net.fluxedmod.gnawedmajiks.GnawedMajiks;
import net.fluxedmod.gnawedmajiks.entity.custom.PalacaqueEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.createEntities(GnawedMajiks.MOD_ID);

    public static final ResourceKey<EntityType<?>> PALACAQUE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(GnawedMajiks.MOD_ID, "palacaque"));

    public static final Supplier<EntityType<PalacaqueEntity>> PALACAQUE = ENTITY_TYPES.register("palacacue",
    () -> EntityType.Builder.of(PalacaqueEntity::new, MobCategory.MONSTER)
            .sized(2,1.5f)
            .build(PALACAQUE_KEY)
    );

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }

}
