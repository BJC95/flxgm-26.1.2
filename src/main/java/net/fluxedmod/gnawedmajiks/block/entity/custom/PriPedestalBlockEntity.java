package net.fluxedmod.gnawedmajiks.block.entity.custom;

import net.fluxedmod.gnawedmajiks.block.entity.ModBlockEntities;
import net.fluxedmod.gnawedmajiks.recipe.ModRecipes;
import net.fluxedmod.gnawedmajiks.recipe.PedestalRecipe;
import net.fluxedmod.gnawedmajiks.recipe.PedestalRecipeInput;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.transfer.item.ItemResource;
import org.joml.Vector2i;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PriPedestalBlockEntity extends AbstractPedestalBlockEntity {

    public int count = 0;
    private int maxCount = 60; // 3 seconds

    public PriPedestalBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.PRI_PEDESTAL_BE.get(), worldPosition, blockState);
    }

    /* PEDESTAL CRAFTING */
    public void tick(Level level, BlockPos pos, BlockState state) {
        if (!hasRecipe() || !getIfAllPedestals())
            return;

        if(countFinished()) {
            // We are finished crafting
            count = 0;
            exchangeItemInMainPedestal();
            removeItemsFromSidePedestals();
            spawnVisualLightningBolt((ServerLevel) level, pos);
            spawnExplosionParticles((ServerLevel) level);
        } else {
            // if Crafting progress increases
            countUp();
        }
    }

    private void removeItemsFromSidePedestals() {
        for (int i = 0; i <= offsets.size()-1; i++) {
            assert level != null;
            BlockEntity blockEntity = level.getBlockEntity(getBlockPos().offset(offsets.get(i).x, 0, offsets.get(i).y));
            if ((blockEntity instanceof SecPedestalBlockEntity secPedestalBlockEntity)) {
                secPedestalBlockEntity.inventory.set(0, ItemResource.EMPTY, 0);
            }
        }
    }

    private void countUp() {
        count++;
    }

    private void spawnVisualLightningBolt(ServerLevel level, BlockPos blockPos) {
        EntityType.LIGHTNING_BOLT.spawn(level, blockPos, EntitySpawnReason.TRIGGERED).setVisualOnly(true);
    }

    public void setCount(int count) {
        this.count = count;
    }

    public boolean countFinished() {
        return count >= maxCount;
    }

    public boolean hasRecipe() {
        Optional<RecipeHolder<PedestalRecipe>> recipe = getCurrentRecipe();
        return recipe.isPresent();
    }

    private Optional<RecipeHolder<PedestalRecipe>> getCurrentRecipe() {
        if (this.level instanceof ServerLevel serverLevel) {
            return serverLevel.recipeAccess()
                    .getRecipeFor(ModRecipes.PEDESTAL_TYPE.get(),
                            new PedestalRecipeInput(
                                    this.inventory.getResource(0).toStack(),
                                    this.getNearbyItems().stream().toList()
                            ),
                            this.level
                    );
        } else {
            return null;
        }
    }

    public static List<Vector2i> offsets = List.of(
            new Vector2i(1, 0),
            new Vector2i(0, 1),
            new Vector2i(-1, 0),
            new Vector2i(0, -1),

            new Vector2i(2, 0),
            new Vector2i(0, 2),
            new Vector2i(-2, 0),
            new Vector2i(0, -2));

    private List<ItemStack> getNearbyItems() {
        List<ItemStack> itemStacks = new ArrayList<>();
        for (int i = 0; i <= offsets.size()-1; i++) {
            assert level != null;
            BlockEntity blockEntity = level.getBlockEntity(getBlockPos().offset(offsets.get(i).x, 0, offsets.get(i).y));
            if (blockEntity instanceof SecPedestalBlockEntity secPedestalBlockEntity) {
                itemStacks.add(secPedestalBlockEntity.inventory.getResource(0).toStack());
            }  else {
                itemStacks.add(ItemStack.EMPTY);
            }
        }
        return itemStacks;
    }
    private boolean getIfAllPedestals() {
        for (int i = 0; i <= offsets.size()-1; i++) {
            assert level != null;
            BlockEntity blockEntity = level.getBlockEntity(getBlockPos().offset(offsets.get(i).x, 0, offsets.get(i).y));
            if (!(blockEntity instanceof SecPedestalBlockEntity secPedestalBlockEntity)) {
                return false;
            }
        }
        return true;
    }


    private void exchangeItemInMainPedestal() {
        Optional<RecipeHolder<PedestalRecipe>> recipe = getCurrentRecipe();

        recipe.ifPresent(pedestalRecipeRecipeHolder ->
                this.inventory.set(0, ItemResource.of(pedestalRecipeRecipeHolder.value().output()), 1));
    }

    private void spawnExplosionParticles(ServerLevel level) {
        double x = this.getBlockPos().getX();
        double y = this.getBlockPos().getY();
        double z = this.getBlockPos().getZ();
        level.sendParticles(ParticleTypes.EXPLOSION_EMITTER,
                x + 0.5f, y + 1.2f, z + 0.5f, 0, 0, 0, 0, 0.25f);
    }
}