package net.meh.crates.content;

import net.meh.cosmolib.crate.CrateRegistry;
import net.meh.cosmolib.crate.CrateType;
import net.meh.crates.registry.CratesItems;
import net.minecraft.resources.ResourceLocation;

public final class CratesContent {

    public static void registerCrateTypes() {
        register("aether_crate", "aether_crate", "aether_crate", "aether_crate", "aether_crate",
                () -> CratesItems.AETHER_CRATE_ITEM.get());
        register("animal_crate", "animal_crate", "animal_crate", "animal_crate", "animal_crate",
                () -> CratesItems.ANIMAL_CRATE_ITEM.get());
        register("aquatic_crate", "aquatic_crate", "aquatic_crate", "aquatic_crate", "aquatic_crate",
                () -> CratesItems.AQUATIC_CRATE_ITEM.get());
        register("atlantis_crate", "atlantis_crate", "atlantis_crate", "atlantis_crate", "atlantis_crate",
                () -> CratesItems.ATLANTIS_CRATE_ITEM.get());
        register("bathroom_crate", "bathroom_crate", "bathroom_crate", "bathroom_crate", "bathroom_crate",
                () -> CratesItems.BATHROOM_CRATE_ITEM.get());
        register("beach_crate", "beach_crate", "beach_crate", "beach_crate", "beach_crate",
                () -> CratesItems.BEACH_CRATE_ITEM.get());
        register("business_crate", "business_crate", "business_crate", "business_crate", "business_crate",
                () -> CratesItems.BUSINESS_CRATE_ITEM.get());
        register("camping_crate", "camping_crate", "camping_crate", "camping_crate", "camping_crate",
                () -> CratesItems.CAMPING_CRATE_ITEM.get());
        register("construction_crate", "construction_crate", "construction_crate", "construction_crate", "construction_crate",
                () -> CratesItems.CONSTRUCTION_CRATE_ITEM.get());
        register("easter_crate", "easter_crate", "easter_crate", "easter_crate", "easter_crate",
                () -> CratesItems.EASTER_CRATE_ITEM.get());
        register("fast_food_crate", "fast_food_crate", "fast_food_crate", "fast_food_crate", "fast_food_crate",
                () -> CratesItems.FAST_FOOD_CRATE_ITEM.get());
        register("festive_crate", "festive_crate", "festive_crate", "festive_crate", "festive_crate",
                () -> CratesItems.FESTIVE_CRATE_ITEM.get());
        register("fun_fair_crate", "fun_fair_crate", "fun_fair_crate", "fun_fair_crate", "fun_fair_crate",
                () -> CratesItems.FUN_FAIR_CRATE_ITEM.get());
        register("garden_crate", "garden_crate", "garden_crate", "garden_crate", "garden_crate",
                () -> CratesItems.GARDEN_CRATE_ITEM.get());
        register("gothic_crate", "gothic_crate", "gothic_crate", "gothic_crate", "gothic_crate",
                () -> CratesItems.GOTHIC_CRATE_ITEM.get());
        register("harvest_crate", "harvest_crate", "harvest_crate", "harvest_crate", "harvest_crate",
                () -> CratesItems.HARVEST_CRATE_ITEM.get());
        register("kitchen_crate", "kitchen_crate", "kitchen_crate", "kitchen_crate", "kitchen_crate",
                () -> CratesItems.KITCHEN_CRATE_ITEM.get());
        register("lovely_crate", "lovely_crate", "lovely_crate", "lovely_crate", "lovely_crate",
                () -> CratesItems.LOVELY_CRATE_ITEM.get());
        register("lunar_crate", "lunar_crate", "lunar_crate", "lunar_crate", "lunar_crate",
                () -> CratesItems.LUNAR_CRATE_ITEM.get());
        register("medieval_crate", "medieval_crate", "medieval_crate", "medieval_crate", "medieval_crate",
                () -> CratesItems.MEDIEVAL_CRATE_ITEM.get());
        register("mining_crate", "mining_crate", "mining_crate", "mining_crate", "mining_crate",
                () -> CratesItems.MINING_CRATE_ITEM.get());
        register("muerte_crate", "muerte_crate", "muerte_crate", "muerte_crate", "muerte_crate",
                () -> CratesItems.MUERTE_CRATE_ITEM.get());
        register("music_crate", "music_crate", "music_crate", "music_crate", "music_crate",
                () -> CratesItems.MUSIC_CRATE_ITEM.get());
        register("palace_crate", "palace_crate", "palace_crate", "palace_crate", "palace_crate",
                () -> CratesItems.PALACE_CRATE_ITEM.get());
        register("paradise_crate", "paradise_crate", "paradise_crate", "paradise_crate", "paradise_crate",
                () -> CratesItems.PARADISE_CRATE_ITEM.get());
        register("shamrock_crate", "shamrock_crate", "shamrock_crate", "shamrock_crate", "shamrock_crate",
                () -> CratesItems.SHAMROCK_CRATE_ITEM.get());
        register("space_crate", "space_crate", "space_crate", "space_crate", "space_crate",
                () -> CratesItems.SPACE_CRATE_ITEM.get());
        register("spooky_crate", "spooky_crate", "spooky_crate", "spooky_crate", "spooky_crate",
                () -> CratesItems.SPOOKY_CRATE_ITEM.get());
        register("spring_crate", "spring_crate", "spring_crate", "spring_crate", "spring_crate",
                () -> CratesItems.SPRING_CRATE_ITEM.get());
        register("toy_crate", "toy_crate", "toy_crate", "toy_crate", "toy_crate",
                () -> CratesItems.TOY_CRATE_ITEM.get());
        register("western_crate", "western_crate", "western_crate", "western_crate", "western_crate",
                () -> CratesItems.WESTERN_CRATE_ITEM.get());
        register("winter_crate", "winter_crate", "winter_crate", "winter_crate", "winter_crate",
                () -> CratesItems.WINTER_CRATE_ITEM.get());
        register("wizardry_crate", "wizardry_crate", "wizardry_crate", "wizardry_crate", "wizardry_crate",
                () -> CratesItems.WIZARDRY_CRATE_ITEM.get());
        register("zodiac_crate", "zodiac_crate", "zodiac_crate", "zodiac_crate", "zodiac_crate",
                () -> CratesItems.ZODIAC_CRATE_ITEM.get());
    }

    private static void register(String id, String lootTable, String model, String texture,
                                 String animations, java.util.function.Supplier<net.minecraft.world.item.Item> item) {
        CrateRegistry.register(CrateType.builder()
                .id(ResourceLocation.fromNamespaceAndPath("crates", id))
                .lootTable(ResourceLocation.fromNamespaceAndPath("crates", lootTable))
                .model(ResourceLocation.fromNamespaceAndPath("crates", "geo/entity/" + model + ".geo.json"))
                .texture(ResourceLocation.fromNamespaceAndPath("crates", "textures/entity/crate/" + texture + ".png"))
                .animations(ResourceLocation.fromNamespaceAndPath("crates", "animations/entity/" + animations + ".animation.json"))
                .item(item)
                .build());
    }

    private CratesContent() {}
}
