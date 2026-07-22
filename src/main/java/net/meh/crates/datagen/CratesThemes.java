package net.meh.crates.datagen;

import java.util.HashMap;
import java.util.Map;

/**
 * Maps every furniture block's registry name to the theme subfolder used in
 * assets (textures/furniture/<theme>/<name>.png, models/furniture/<theme>/<name>.json).
 *
 * Theme-folder decisions that differ from the crate name:
 *   Festive + Toy  → "christmas"    (both are Christmas-themed)
 *   Gothic + Spooky → "halloween"   (gothic horror shares the halloween folder)
 *   Palace + Zodiac → "oriental"    (East-Asian palace and zodiac together)
 *   Shamrock       → "patrick"      (matches the sample pack's "patrick" folder)
 *   Harvest        → "thanksgiving"
 *   Lovely         → "valentine"
 *   Beach          → "summer"
 *   Winter         → "winter"       (new folder; not in sample pack)
 *   Aether, Aquatic → own new folders (not in sample pack – add textures manually)
 */
public final class CratesThemes {

    /** Block registry name → asset theme subfolder. */
    public static final Map<String, String> BLOCK_TO_THEME = new HashMap<>();

    static {
        // ── AETHER ──────────────────────────────────────────────────────────
        put("sheepuff_plushie",    "aether");
        put("floating_clouds",     "aether");
        put("zeus_statue",         "aether");
        put("ethereal_armillary",  "aether");

        // ── ANIMAL ──────────────────────────────────────────────────────────
        put("capybara_plushie",    "animal");
        put("cat_plushie",         "animal");
        put("dog_plushie",         "animal");
        put("froggy_chair",        "animal");
        put("giraffe_plushie",     "animal");
        put("monkey_plushie",      "animal");
        put("cat_clock",           "animal");
        put("elephant_inflatable", "animal");

        // ── AQUATIC ─────────────────────────────────────────────────────────
        put("inky",            "aquatic");
        put("giant_oyster",    "aquatic");
        put("fishing_boat",    "aquatic");
        put("fishing_dock",    "aquatic");
        put("buoy",            "aquatic");
        put("large_jellyfish", "aquatic");

        // ── ATLANTIS ────────────────────────────────────────────────────────
        put("deep_coral_table",  "atlantis");
        put("atlantean_chair",   "atlantis");
        put("atlantean_table",   "atlantis");
        put("atlantean_lantern", "atlantis");
        put("atlantean_spout",   "atlantis");
        put("atlantean_pillar",  "atlantis");
        put("atlantean_throne",  "atlantis");
        put("poseidon_statue",   "atlantis");
        put("atlantean_shrine",  "atlantis");

        // ── BATHROOM ────────────────────────────────────────────────────────
        put("toiletries_rack",  "bathroom");
        put("bathroom_bin",     "bathroom");
        put("bathroom_lamp",    "bathroom");
        put("shower_head",      "bathroom");
        put("bathroom_towels",  "bathroom");
        put("toiletpaper",      "bathroom");
        put("bathroom_mirror",  "bathroom");
        put("bathroom_rug",     "bathroom");
        put("toilet",           "bathroom");
        put("bathroom_shelf",   "bathroom");
        put("washing_machine",  "bathroom");
        put("bathroom_sink",    "bathroom");
        put("bathtub",          "bathroom");

        // ── BEACH → summer ──────────────────────────────────────────────────
        put("beach_umbrella",   "summer");
        put("moai_statue",      "summer");
        put("sandbox",          "summer");
        put("potted_palm_tree", "summer");
        put("volleyball_net",   "summer");
        put("ice_cream_signage","summer");
        put("slushy_signage",   "summer");
        put("tiki_statue",      "summer");
        put("food_truck",       "summer");

        // ── BUSINESS ────────────────────────────────────────────────────────
        put("office_supplies",   "business");
        put("fluorescent_light", "business");
        put("laptop",            "business");
        put("office_chair",      "business");
        put("desk_lamp",         "business");
        put("office_blinds",     "business");
        put("office_desk",       "business");
        put("filing_cabinet",    "business");
        put("office_ceiling_fan","business");
        put("monitor",           "business");
        put("printing_machine",  "business");
        put("billboard",         "business");
        put("cubicle",           "business");
        put("revolving_door",    "business");

        // ── CAMPING ─────────────────────────────────────────────────────────
        put("cabin_lamp",         "camping");
        put("potted_forest_fern", "camping");
        put("cabin_chair",        "camping");
        put("deer_mount",         "camping");
        put("cabin_table",        "camping");
        put("young_cyprus",       "camping");
        put("cabin_bed",          "camping");
        put("wooden_canoe",       "camping");
        put("large_hammock",      "camping");
        put("cabin_fireplace",    "camping");
        put("bonfire",            "camping");
        put("campervan",          "camping");

        // ── CONSTRUCTION ────────────────────────────────────────────────────
        put("construction_ladder",     "construction");
        put("construction_wheelbarrow","construction");
        put("construction_tools",      "construction");
        put("pallet_stack",            "construction");
        put("i_beam",                  "construction");
        put("metal_scaffolding",       "construction");
        put("porta_potty",             "construction");
        put("cement_mixer",            "construction");
        put("storage_unit",            "construction");
        put("forklift",                "construction");
        put("excavator",               "construction");
        put("construction_crane",      "construction");

        // ── EASTER ──────────────────────────────────────────────────────────
        put("hoppers_portrait", "easter");
        put("egg_nest",         "easter");
        put("spring_balloons",  "easter");
        put("mother_goose",     "easter");
        put("froggy_bean_bag",  "easter");
        put("bunny_inflatable", "easter");

        // ── FAST FOOD ───────────────────────────────────────────────────────
        put("condiment_caddy",         "fast_food");
        put("burger_tray",             "fast_food");
        put("cone_light",              "fast_food");
        put("restaurant_table",        "fast_food");
        put("hotdog_tray",             "fast_food");
        put("donut_box",               "fast_food");
        put("restaurant_booth",        "fast_food");
        put("menu_screen",             "fast_food");
        put("vending_machine",         "fast_food");
        put("burger_signage",          "fast_food");
        put("hotdog_signage",          "fast_food");
        put("donut_signage",           "fast_food");
        put("burger_mascot_inflatable","fast_food");

        // ── FESTIVE → christmas ─────────────────────────────────────────────
        put("festive_cutout",   "christmas");
        put("santa_sleigh",     "christmas");
        put("christmas_tree",   "christmas");
        put("festive_lamppost", "christmas");
        put("giant_candy_cane", "christmas");

        // ── FUN FAIR ────────────────────────────────────────────────────────
        put("circus_flag",      "fun_fair");
        put("fair_lights",      "fun_fair");
        put("cotton_candy_tray","fun_fair");
        put("circus_podium",    "fun_fair");
        put("photo_standee",    "fun_fair");
        put("popcorn_bucket",   "fun_fair");
        put("food_stall",       "fun_fair");
        put("spot_light",       "fun_fair");
        put("bumper_car",       "fun_fair");
        put("balloon_bundle",   "fun_fair");
        put("high_striker",     "fun_fair");
        put("tube_man",         "fun_fair");
        put("circus_tent",      "fun_fair");
        put("carousel",         "fun_fair");

        // ── GARDEN ──────────────────────────────────────────────────────────
        put("garden_bench",       "garden");
        put("garden_chair",       "garden");
        put("garden_table",       "garden");
        put("garden_tools",       "garden");
        put("potted_delphiniums", "garden");
        put("tall_hedge",         "garden");
        put("yard_gnome",         "garden");
        put("young_tree",         "garden");
        put("garden_lamppost",    "garden");
        put("hydrangea_bush",     "garden");
        put("ivy_trellis",        "garden");
        put("push_mower",         "garden");
        put("greenhouse",         "garden");
        put("ivy_pergola",        "garden");
        put("garden_fountain",    "garden");

        // ── GOTHIC → halloween ──────────────────────────────────────────────
        put("coffin",               "halloween");
        put("gargoyle",             "halloween");
        put("gothic_chandelier",    "halloween");
        put("skeleton_hand_chair",  "halloween");
        put("caged_skeleton",       "halloween");
        put("graveyard_shrine",     "halloween");
        put("organ",                "halloween");
        put("gothic_throne",        "halloween");
        put("timmy",                "halloween");

        // ── HARVEST → thanksgiving ──────────────────────────────────────────
        put("autumn_scarecrow", "thanksgiving");
        put("feast_table",      "thanksgiving");
        put("hay_wagon",        "thanksgiving");

        // ── KITCHEN ─────────────────────────────────────────────────────────
        put("kitchen_stool",   "kitchen");
        put("kitchen_cabinet", "kitchen");
        put("cutting_board",   "kitchen");
        put("pan",             "kitchen");
        put("bowl_of_fruit",   "kitchen");
        put("utensils_rack",   "kitchen");
        put("oven_stove",      "kitchen");
        put("microwave",       "kitchen");
        put("kitchen_sink",    "kitchen");
        put("kitchen_shelf",   "kitchen");
        put("refridgerator",   "kitchen");
        put("kitchen_island",  "kitchen");

        // ── LOVELY → valentine ──────────────────────────────────────────────
        put("cherub_statue",      "valentine");
        put("lovely_balloons",    "valentine");
        put("elegant_chandelier", "valentine");
        put("elegant_swing",      "valentine");
        put("elegant_gazebo",     "valentine");

        // ── LUNAR ───────────────────────────────────────────────────────────
        put("lunar_shrine",     "lunar");
        put("lunar_banner",     "lunar");
        put("lunar_snack_cart", "lunar");
        put("floating_lantern", "lunar");
        put("lunar_lion_float", "lunar");

        // ── MEDIEVAL ────────────────────────────────────────────────────────
        put("medieval_chair",     "medieval");
        put("medieval_table",     "medieval");
        put("royal_banner",       "medieval");
        put("royal_curtain",      "medieval");
        put("medieval_candelabra","medieval");
        put("armor_display",      "medieval");
        put("dungeon_cage",       "medieval");
        put("medieval_cart",      "medieval");
        put("royal_throne",       "medieval");

        // ── MINING → mining_crate ───────────────────────────────────────────
        put("detonator",          "mining_crate");
        put("metal_minecart",     "mining_crate");
        put("caged_light",        "mining_crate");
        put("ore_pile",           "mining_crate");
        put("crystal_deposit",    "mining_crate");
        put("mining_tools",       "mining_crate");
        put("scaffolding_beam",   "mining_crate");
        put("scaffolding_archway","mining_crate");
        put("geyser",             "mining_crate");
        put("large_brazier",      "mining_crate");
        put("giant_forge",        "mining_crate");
        put("drill_excavator",    "mining_crate");

        // ── MUERTE ──────────────────────────────────────────────────────────
        put("potted_marigolds",     "muerte");
        put("pan_de_muerto",        "muerte");
        put("ribbon_wicker_sphere", "muerte");
        put("marigold_fairylights", "muerte");
        put("marigold_arrangement", "muerte");
        put("marigold_arch",        "muerte");
        put("sugar_skeleton",       "muerte");
        put("marigold_altar",       "muerte");
        put("alebrije_statue",      "muerte");

        // ── MUSIC ───────────────────────────────────────────────────────────
        put("acoustic_guitar",  "music");
        put("boombox",          "music");
        put("stage_light",      "music");
        put("keyboard_piano",   "music");
        put("speaker",          "music");
        put("drumset",          "music");
        put("dj_booth",         "music");
        put("grand_piano",      "music");
        put("concert_stage",    "music");

        // ── PALACE → oriental ───────────────────────────────────────────────
        put("lantern_lake",          "oriental");
        put("palace_lantern",        "oriental");
        put("stone_lion",            "oriental");
        put("lantern_lamppost",      "oriental");
        put("potted_cherry_blossom", "oriental");
        put("huangshan_pine",        "oriental");
        put("lunar_archway",         "oriental");

        // ── PARADISE ────────────────────────────────────────────────────────
        put("thatch_umbrella",  "paradise");
        put("surfboard_rack",   "paradise");
        put("tiki_bar",         "paradise");
        put("large_tiki_totem", "paradise");
        put("fishing_shack",    "paradise");
        put("tiki_gazebo",      "paradise");
        put("sailboat",         "paradise");

        // ── SHAMROCK → patrick ──────────────────────────────────────────────
        put("clover_balloons", "patrick");
        put("giant_clover",    "patrick");
        put("pot_of_coins",    "patrick");
        put("giant_rainbow",   "patrick");
        put("fairy_tree",      "patrick");

        // ── SPACE ───────────────────────────────────────────────────────────
        put("control_panel",     "space");
        put("metal_crate",       "space");
        put("solar_panel",       "space");
        put("tube_light",        "space");
        put("telescope",         "space");
        put("cryotank",          "space");
        put("rocketship",        "space");
        put("space_buggy",       "space");
        put("solar_system_model","space");

        // ── SPOOKY → halloween ──────────────────────────────────────────────
        put("pumpkin_portrait",   "halloween");
        put("witch_cauldron",     "halloween");
        put("charlotte",          "halloween");
        put("halloween_balloons", "halloween");
        put("summoning_circle",   "halloween");
        put("fortune_teller_cart","halloween");

        // ── SPRING ──────────────────────────────────────────────────────────
        put("flower_arch",     "spring");
        put("spring_swing",    "spring");
        put("flower_pinwheel", "spring");
        put("giant_flower",    "spring");
        put("flower_wagon",    "spring");
        put("butterfly_house", "spring");
        put("spring_carriage", "spring");

        // ── TOY → christmas ─────────────────────────────────────────────────
        put("train_engine",      "christmas");
        put("gingerbread_house", "christmas");
        put("train_cart",        "christmas");
        put("reindeer_rocker",   "christmas");
        put("nutcracker",        "christmas");
        put("train_set",         "christmas");
        put("jingle_inflatable", "christmas");
        put("festive_balloons",  "christmas");
        put("santa_chair",       "christmas");
        put("magic_train",       "christmas");

        // ── WESTERN ─────────────────────────────────────────────────────────
        put("flat_cactus",      "western");
        put("rustic_crate",     "western");
        put("saloon_chair",     "western");
        put("saloon_lantern",   "western");
        put("saloon_table",     "western");
        put("saloon_sign",      "western");
        put("oil_lamppost",     "western");
        put("saloon_bench",     "western");
        put("covered_wagon",    "western");
        put("water_tower",      "western");
        put("rustic_windmill",  "western");
        put("rustic_waterwheel","western");

        // ── WINTER ──────────────────────────────────────────────────────────
        put("frost_table",    "winter");
        put("large_pine_tree","winter");
        put("aurora",         "winter");
        put("large_igloo",    "winter");

        // ── WIZARDRY ────────────────────────────────────────────────────────
        put("magic_herbs",       "wizardry");
        put("potted_glowshroom", "wizardry");
        put("magic_book_stack",  "wizardry");
        put("dream_catcher",     "wizardry");
        put("magic_tapestry",    "wizardry");
        put("magic_mirror",      "wizardry");
        put("magic_candles",     "wizardry");
        put("potion_station",    "wizardry");
        put("runic_statue",      "wizardry");
        put("magic_cauldron",    "wizardry");

        // ── ZODIAC → oriental ───────────────────────────────────────────────
        put("koi_pond",             "oriental");
        put("zodiac_tapestry",      "oriental");
        put("carp_streamers",       "oriental");
        put("lunar_horse_statue",   "oriental");
        put("lucky_cat_inflatable", "oriental");
        put("koi_spirits",          "oriental");
    }

    private static void put(String blockName, String theme) {
        BLOCK_TO_THEME.put(blockName, theme);
    }

    /**
     * Returns the theme subfolder for a given block registry name.
     * Falls back to {@code "unknown"} for any block not in the map
     * (triggers a clearly-named missing-texture so it's easy to spot).
     */
    public static String themeFor(String blockName) {
        return BLOCK_TO_THEME.getOrDefault(blockName, "unknown");
    }

    private CratesThemes() {}
}
