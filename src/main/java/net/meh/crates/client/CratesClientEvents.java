package net.meh.crates.client;

import net.meh.crates.item.CratesCosmeticItem;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;

import java.util.HashMap;
import java.util.Map;

/**
 * Client mod-bus events for the Crates mod.
 *
 * <p>Scans {@code assets/crates/models/cosmetics/**} during model loading to
 * build the item-ID → cosmetic-model-ID map used by
 * {@link CratesCosmeticItem#getCosmeticModelId()}.  Each discovered model is
 * also registered as a standalone model so CosmoLib's render layers can look
 * it up at render time via
 * {@code Minecraft.getInstance().getModelManager().getModel(...)}.
 *
 * <p>This approach mirrors how CosmoLib's own
 * {@code CosmeticRenderEvents.onRegisterAdditionalModels} works, but derives
 * the model list from the resource manager instead of from a field on the item,
 * so no changes to item registration are needed.
 */
@EventBusSubscriber(modid = "crates", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class CratesClientEvents {

    private CratesClientEvents() {}

    @SubscribeEvent
    public static void onRegisterAdditionalModels(ModelEvent.RegisterAdditional event) {
        ResourceManager rm = Minecraft.getInstance().getResourceManager();

        // Collect all crates cosmetic model JSONs.
        // listResources returns every resource whose pack-relative path starts
        // with "models/cosmetics" and whose namespace is "crates".
        Map<ResourceLocation, ResourceLocation> exactMap = new HashMap<>();
        Map<ResourceLocation, ResourceLocation> wholeMap = new HashMap<>();

        rm.listResources("models/cosmetics",
                loc -> loc.getNamespace().equals("crates") && loc.getPath().endsWith(".json")
        ).keySet().forEach(loc -> {
            // loc.getPath() = "models/cosmetics/aether/spartan_helmet.json"
            String modelPath = loc.getPath()
                    .substring("models/".length())   // "cosmetics/aether/spartan_helmet.json"
                    .replace(".json", "");             // "cosmetics/aether/spartan_helmet"

            ResourceLocation modelId  = ResourceLocation.fromNamespaceAndPath("crates", modelPath);
            String           fileName = modelPath.substring(modelPath.lastIndexOf('/') + 1);
            ResourceLocation itemId   = ResourceLocation.fromNamespaceAndPath("crates", fileName);

            // Register exact file-name → model entry (first alphabetical wins on collision).
            exactMap.putIfAbsent(itemId, modelId);

            // Also map the base name for "_whole" models so that the item
            // "aerwhale_balloon" correctly maps to "aerwhale_balloon_whole".
            if (fileName.endsWith("_whole")) {
                String base = fileName.substring(0, fileName.length() - 6);
                wholeMap.putIfAbsent(
                        ResourceLocation.fromNamespaceAndPath("crates", base),
                        modelId);
            }
        });

        // Merge: exact match overrides _whole fallback.
        Map<ResourceLocation, ResourceLocation> merged = new HashMap<>(wholeMap);
        merged.putAll(exactMap);

        // Register every model as a standalone variant and populate the item map.
        merged.forEach((itemId, modelId) -> {
            event.register(new ModelResourceLocation(modelId, "standalone"));
            CratesCosmeticItem.registerCosmeticModel(itemId, modelId);
        });
    }
}
