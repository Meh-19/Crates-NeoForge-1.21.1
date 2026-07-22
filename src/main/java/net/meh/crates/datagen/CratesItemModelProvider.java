package net.meh.crates.datagen;

import net.meh.cosmolib.crate.item.CrateItem;
import net.meh.cosmolib.toolskin.ToolSkinItem;
import net.meh.crates.item.CratesCosmeticItem;
import net.meh.crates.registry.CratesItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class CratesItemModelProvider extends ItemModelProvider {

    /** Absolute path to src/generated/resources/ — used to navigate to src/main/resources/. */
    private final Path generatedRoot;

    public CratesItemModelProvider(PackOutput output, ExistingFileHelper efh) {
        super(output, "crates", efh);
        this.generatedRoot = output.getOutputFolder();
    }

    @Override
    protected void registerModels() {
        // Scan the real model directories to build name → model-path maps.
        // This avoids a static lookup table and works automatically as new
        // assets are added. UncheckedModelFile is used throughout so that
        // ExistingFileHelper never validates models or textures that live
        // outside the standard models/item/ path.
        Map<String, String> gearPaths      = scanModels("custom_gear");
        Map<String, String> furniturePaths = scanModels("furniture");

        // The rose_gold_gear folder uses "rose_gold_" file names, but the item
        // IDs use "rosegold_" (no underscore).  Build alias entries so that
        // the lookup below succeeds for e.g. "rosegold_sword_token".
        Map<String, String> gearAliases = new HashMap<>();
        gearPaths.forEach((k, v) -> {
            if (k.startsWith("rose_gold_")) {
                gearAliases.put("rosegold_" + k.substring("rose_gold_".length()), v);
            }
        });
        gearPaths.putAll(gearAliases);

        CratesItems.ITEMS.getEntries().forEach(di -> {
            String name = di.getId().getPath();
            Item   item = di.get();

            // Crate items have hand-crafted 3D models in models/item/ — skip entirely.
            if (item instanceof CrateItem) return;

            if (item instanceof CratesCosmeticItem ci) {
                // Item model points to CosmoLib's flat rarity+slot token sprite
                // (e.g. cosmolib:item/token/common_hat_token).
                // The 3-D cosmetic model is registered separately via
                // CosmeticRenderEvents.RegisterAdditionalModels and is NOT
                // referenced here — the item JSON only carries the token.
                getBuilder(name).parent(
                        new ModelFile.UncheckedModelFile(ci.getTokenModelId()));

            } else if (item instanceof ToolSkinItem) {
                // Item ID: "blitz_sword_skin"  → base "blitz_sword"
                // Prefer the flat _token variant for the inventory display;
                // fall back to the base 3-D model if no token file exists.
                String base = name.endsWith("_skin")
                        ? name.substring(0, name.length() - 5) : name;
                String path = gearPaths.get(base + "_token");
                if (path == null) path = gearPaths.get(base);
                if (path != null) {
                    getBuilder(name).parent(
                            new ModelFile.UncheckedModelFile(modLoc(path)));
                }

            } else if (item instanceof BlockItem) {
                // Furniture block item.  Prefer the hand-crafted _inventory
                // variant (better GUI angles/scale); fall back to the main model.
                String path = furniturePaths.get(name + "_inventory");
                if (path == null) path = furniturePaths.get(name);
                if (path != null) {
                    getBuilder(name).parent(
                            new ModelFile.UncheckedModelFile(modLoc(path)));
                }

            } else {
                // Generic fallback: flat 2D icon if the texture is present.
                ResourceLocation texLoc = modLoc("item/" + name);
                if (existingFileHelper.exists(texLoc, PackType.CLIENT_RESOURCES, ".png", "textures")) {
                    withExistingParent(name, mcLoc("item/generated"))
                            .texture("layer0", texLoc);
                }
            }
        });
    }

    /**
     * Walks {@code src/main/resources/assets/crates/models/<category>} (all
     * depths) and returns a map from bare file name (no ".json") to the
     * model's namespaced path as seen by Minecraft
     * (e.g. {@code "cosmetics/aether/spartan_helmet"}).
     *
     * <p>Rules:
     * <ul>
     *   <li>An exact file name always beats a {@code _whole} fallback.</li>
     *   <li>When the same bare name appears in multiple theme folders the
     *       first alphabetical occurrence wins (names should be unique in
     *       practice).</li>
     * </ul>
     */
    private Map<String, String> scanModels(String category) {
        Map<String, String> exact = new HashMap<>();
        Map<String, String> whole = new HashMap<>(); // _whole fallbacks

        // generatedRoot is the absolute path to src/generated/resources/.
        // Two levels up lands at src/, then main/resources gives us the
        // hand-authored resources regardless of the datagen working directory.
        Path root = this.generatedRoot
                .resolve("../../main/resources/assets/crates/models/" + category)
                .normalize();
        if (!Files.exists(root)) return exact;

        try {
            Files.walk(root)
                    .filter(p -> !Files.isDirectory(p) && p.toString().endsWith(".json"))
                    .sorted() // alphabetical → deterministic on name collision
                    .forEach(p -> {
                        String fileName = p.getFileName().toString().replace(".json", "");
                        // Build path relative to models/ root, forward-slash,
                        // no extension:  "cosmetics/aether/spartan_helmet"
                        String relPath = category + "/"
                                + root.relativize(p).toString()
                                      .replace('\\', '/')
                                      .replace(".json", "");

                        exact.putIfAbsent(fileName, relPath);

                        // "_whole" models are also registered under the base
                        // name so that an item "aerwhale_balloon" resolves to
                        // "cosmetics/aether/aerwhale_balloon_whole".
                        if (fileName.endsWith("_whole")) {
                            String base = fileName.substring(0, fileName.length() - 6);
                            whole.putIfAbsent(base, relPath);
                        }
                    });
        } catch (IOException ignored) {}

        // Merge: exact matches override _whole fallbacks
        Map<String, String> merged = new HashMap<>(whole);
        merged.putAll(exact);
        return merged;
    }
}
