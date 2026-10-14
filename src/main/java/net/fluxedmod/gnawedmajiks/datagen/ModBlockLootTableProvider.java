package net.fluxedmod.gnawedmajiks.datagen;

import net.fluxedmod.gnawedmajiks.block.ModBlocks;
import net.fluxedmod.gnawedmajiks.item.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.TOOTHSLATE.get());
        add(ModBlocks.FANG_BLOCK.get(), block ->
                createMultipleOreDrops(ModBlocks.FANG_BLOCK.get(), ModItems.EVOKER_FANG.get(), 1, 4));
        dropSelf(ModBlocks.SANGUINE_TOOTHSLATE.get());
        dropSelf(ModBlocks.CHARRED_TOOTHSLATE.get());
        dropSelf(ModBlocks.NEUROSAND.get());
        dropSelf(ModBlocks.NEUROSANDSTONE.get());
        dropSelf(ModBlocks.FROZEN_TEARS.get());
        dropSelf(ModBlocks.COMPRESSED_TEARS.get());
        dropSelf(ModBlocks.GRIEF.get());
        dropSelf(ModBlocks.ROOTMOSS.get());
        dropSelf(ModBlocks.ROOTMOSS_CARPET.get());

        dropSelf(ModBlocks.SORROWSPRUCE_LOG.get());
        dropSelf(ModBlocks.SORROWSPRUCE_PLANKS.get());
        dropSelf(ModBlocks.SORROWSPRUCE_WOOD.get());
        dropSelf(ModBlocks.STRIPPED_SORROWSPRUCE_WOOD.get());
        dropSelf(ModBlocks.STRIPPED_SORROWSPRUCE_LOG.get());
        dropSelf(ModBlocks.SORROWSPRUCE_STAIRS.get());
        dropSelf(ModBlocks.SORROWSPRUCE_BUTTON.get());
        dropSelf(ModBlocks.SORROWSPRUCE_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.SORROWSPRUCE_FENCE.get());
        dropSelf(ModBlocks.SORROWSPRUCE_FENCE_GATE.get());
        dropSelf(ModBlocks.SORROWSPRUCE_SAPLING.get());
        add(ModBlocks.SORROWSPRUCE_SLAB.get(), this::createSlabItemTable);
        add(ModBlocks.POTTED_SORROWSPRUCE_SAPLING.get(), createPotFlowerItemTable(ModBlocks.SORROWSPRUCE_SAPLING.get()));
        add(ModBlocks.SORROWSPRUCE_LEAVES.get(), block -> createLeavesDrops(block,
                ModBlocks.SORROWSPRUCE_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        dropSelf(ModBlocks.PRI_PEDESTAL.get());
        dropSelf(ModBlocks.SEC_PEDESTAL.get());
        dropSelf(ModBlocks.TRI_PEDESTAL.get());
    }

    protected LootTable.Builder createMultipleOreDrops(Block pBlock, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> registryLookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(pBlock,
                this.applyExplosionDecay(pBlock, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
