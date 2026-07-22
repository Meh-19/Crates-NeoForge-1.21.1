package net.meh.crates.datagen;

import net.meh.crates.registry.CratesBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class CratesBlockLootProvider extends BlockLootSubProvider {

    protected CratesBlockLootProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        // Every furniture block drops itself when broken.
        CratesBlocks.BLOCKS.getEntries().forEach(db -> dropSelf(db.get()));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return CratesBlocks.BLOCKS.getEntries().stream()
                .map(DeferredHolder::get)
                .collect(Collectors.toList());
    }
}
