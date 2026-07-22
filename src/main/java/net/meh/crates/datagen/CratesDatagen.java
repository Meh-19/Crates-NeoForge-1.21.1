package net.meh.crates.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = "crates", bus = EventBusSubscriber.Bus.MOD)
public class CratesDatagen {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        PackOutput output = gen.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        var efh = event.getExistingFileHelper();

        // Client assets
        gen.addProvider(event.includeClient(), new CratesItemModelProvider(output, efh));
        gen.addProvider(event.includeClient(), new CratesBlockStateProvider(output, efh));

        // Server data
        gen.addProvider(event.includeServer(), new LootTableProvider(output, Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(
                        CratesBlockLootProvider::new, LootContextParamSets.BLOCK)),
                lookupProvider));
    }
}
