package net.fluxedmod.gnawedmajiks.recipe;

import net.fluxedmod.gnawedmajiks.GnawedMajiks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, GnawedMajiks.MOD_ID);
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, GnawedMajiks.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<PedestalRecipe>> PEDESTAL_SERIALIZER =
            SERIALIZERS.register("ritual", () -> new RecipeSerializer<>(PedestalRecipe.CODEC, PedestalRecipe.STREAM_CODEC));
    public static final DeferredHolder<RecipeType<?>, RecipeType<PedestalRecipe>> PEDESTAL_TYPE =
            TYPES.register("ritual", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "ritual";
                }
            });
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<SmallPedestalRecipe>> SMALL_PEDESTAL_SERIALIZER =
            SERIALIZERS.register("small_ritual", () -> new RecipeSerializer<>(SmallPedestalRecipe.CODEC, SmallPedestalRecipe.STREAM_CODEC));
    public static final DeferredHolder<RecipeType<?>, RecipeType<SmallPedestalRecipe>> SMALL_PEDESTAL_TYPE =
            TYPES.register("small_ritual", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "small_ritual";
                }
            });

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}
