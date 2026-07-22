package net.meh.crates;

import net.meh.cosmolib.toolskin.ToolSkinItem;
import net.meh.cosmolib.toolskin.ToolSkinRegistry;
import net.meh.crates.content.CratesContent;
import net.meh.crates.registry.CratesBlockEntityTypes;
import net.meh.crates.registry.CratesBlocks;
import net.meh.crates.registry.CratesCreativeTabs;
import net.meh.crates.registry.CratesItems;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod("crates")
public class Crates {

    public Crates(IEventBus modEventBus) {
        // CrateType must be registered before RegisterEvent fires for items,
        // because CrateItem's constructor calls CrateRegistry.get() eagerly.
        CratesContent.registerCrateTypes();

        CratesBlocks.BLOCKS.register(modEventBus);
        CratesItems.ITEMS.register(modEventBus);
        CratesBlockEntityTypes.BLOCK_ENTITY_TYPES.register(modEventBus);
        CratesCreativeTabs.CREATIVE_TABS.register(modEventBus);

        // Register all ToolSkinItems with CosmoLib's registry so the model override
        // injector knows about them and injects CustomModelData overrides at bake time.
        // Must happen in FMLCommonSetupEvent (after RegisterEvent) so .get() is safe.
        modEventBus.addListener(FMLCommonSetupEvent.class, event ->
            CratesItems.ITEMS.getEntries().forEach(di -> {
                Item item = di.get();
                if (item instanceof ToolSkinItem skinItem) {
                    ToolSkinRegistry.register(skinItem);
                }
            })
        );
    }
}
