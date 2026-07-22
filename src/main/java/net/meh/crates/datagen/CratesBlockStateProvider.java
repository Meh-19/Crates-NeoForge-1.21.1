package net.meh.crates.datagen;

import net.meh.crates.registry.CratesBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class CratesBlockStateProvider extends BlockStateProvider {

    public CratesBlockStateProvider(PackOutput output, ExistingFileHelper efh) {
        super(output, "crates", efh);
    }

    @Override
    protected void registerStatesAndModels() {
        CratesBlocks.BLOCKS.getEntries().forEach(db -> {
            Block block = db.get();
            String name = db.getId().getPath();
            // Block model: minimal GeckoLib placeholder.
            // GeckoLib drives all actual rendering so no texture is needed here.
            // Block-break particles will use the parent default, which is fine.
            ModelFile model = models()
                    .withExistingParent(name, mcLoc("block/block"));

            // Generates blockstates/<name>.json covering all combinations of
            // fragile, rotation (0-7), and waterlogged mapped to this model.
            simpleBlock(block, model);
        });
    }
}
