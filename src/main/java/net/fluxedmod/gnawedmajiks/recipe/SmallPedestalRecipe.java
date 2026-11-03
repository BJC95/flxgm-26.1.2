package net.fluxedmod.gnawedmajiks.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import java.util.List;

public record SmallPedestalRecipe(List<Ingredient> ingredients,
                                  ItemStackTemplate output) implements Recipe<SmallPedestalRecipeInput> {
    public static final MapCodec<SmallPedestalRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
            Ingredient.CODEC.listOf().fieldOf("ingredients").forGetter(SmallPedestalRecipe::getIngredients),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(SmallPedestalRecipe::output)
    ).apply(inst, SmallPedestalRecipe::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, SmallPedestalRecipe> STREAM_CODEC =
            StreamCodec.composite(Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), SmallPedestalRecipe::ingredients,
                    ItemStackTemplate.STREAM_CODEC, SmallPedestalRecipe::output,
                    SmallPedestalRecipe::new);


    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    @Override
    public boolean matches(SmallPedestalRecipeInput input, Level level) {
        if (level.isClientSide()) {
            return false;
        }

        if (!ingredients.get(0).test(input.mainPedestalItem())) {
            return false;
        }

        for (int i = 0; i < input.sidePedestalItems().size(); i++) {
            if (!ingredients.get(i + 1).test(input.sidePedestalItems().get(i))) {
                return false;
            }
        }

        return true;
    }

    @Override
    public ItemStack assemble(SmallPedestalRecipeInput input) {
        return output.create().copy();
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public String group() {
        return "Pedestal";
    }

    @Override
    public RecipeSerializer<? extends Recipe<SmallPedestalRecipeInput>> getSerializer() {
        return ModRecipes.SMALL_PEDESTAL_SERIALIZER.get();
    }

    @Override
    public RecipeType<? extends Recipe<SmallPedestalRecipeInput>> getType() {
        return ModRecipes.SMALL_PEDESTAL_TYPE.get();
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }
}