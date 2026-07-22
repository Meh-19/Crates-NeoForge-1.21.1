package net.meh.crates.registry;

import net.meh.cosmolib.furniture.FurnitureOptions;
import net.meh.crates.block.CratesFurnitureBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * All furniture block registrations for the Crates mod.
 */
public final class CratesBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("crates");

    // ── Helpers ──────────────────────────────────────────────────────────

    private static FurnitureOptions fur() {
        return FurnitureOptions.defaults().fragile()
                .blockEntityType(() -> CratesBlockEntityTypes.FURNITURE_BE.get());
    }

    private static FurnitureOptions furP() {
        return fur().paintable();
    }

    private static BlockBehaviour.Properties props() {
        return BlockBehaviour.Properties.of().strength(1f).noOcclusion();
    }

    // ════════════════════════════════════════════════════════════════
    // AETHER CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> SHEEPUFF_PLUSHIE =
            BLOCKS.register("sheepuff_plushie", () -> new CratesFurnitureBlock(props(), furP(), "Aether Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FLOATING_CLOUDS =
            BLOCKS.register("floating_clouds", () -> new CratesFurnitureBlock(props(), furP(), "Aether Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ZEUS_STATUE =
            BLOCKS.register("zeus_statue", () -> new CratesFurnitureBlock(props(), furP(), "Aether Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ETHEREAL_ARMILLARY =
            BLOCKS.register("ethereal_armillary", () -> new CratesFurnitureBlock(props(), fur(), "Aether Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // ANIMAL CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> CAPYBARA_PLUSHIE =
            BLOCKS.register("capybara_plushie", () -> new CratesFurnitureBlock(props(), furP(), "Animal Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CAT_PLUSHIE =
            BLOCKS.register("cat_plushie", () -> new CratesFurnitureBlock(props(), furP(), "Animal Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> DOG_PLUSHIE =
            BLOCKS.register("dog_plushie", () -> new CratesFurnitureBlock(props(), furP(), "Animal Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FROGGY_CHAIR =
            BLOCKS.register("froggy_chair", () -> new CratesFurnitureBlock(props(), furP(), "Animal Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GIRAFFE_PLUSHIE =
            BLOCKS.register("giraffe_plushie", () -> new CratesFurnitureBlock(props(), furP(), "Animal Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MONKEY_PLUSHIE =
            BLOCKS.register("monkey_plushie", () -> new CratesFurnitureBlock(props(), furP(), "Animal Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CAT_CLOCK =
            BLOCKS.register("cat_clock", () -> new CratesFurnitureBlock(props(), furP(), "Animal Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ELEPHANT_INFLATABLE =
            BLOCKS.register("elephant_inflatable", () -> new CratesFurnitureBlock(props(), furP(), "Animal Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // AQUATIC CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> INKY =
            BLOCKS.register("inky", () -> new CratesFurnitureBlock(props(), furP(), "Aquatic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GIANT_OYSTER =
            BLOCKS.register("giant_oyster", () -> new CratesFurnitureBlock(props(), furP(), "Aquatic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FISHING_BOAT =
            BLOCKS.register("fishing_boat", () -> new CratesFurnitureBlock(props(), furP(), "Aquatic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FISHING_DOCK =
            BLOCKS.register("fishing_dock", () -> new CratesFurnitureBlock(props(), fur(), "Aquatic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BUOY =
            BLOCKS.register("buoy", () -> new CratesFurnitureBlock(props(), furP(), "Aquatic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LARGE_JELLYFISH =
            BLOCKS.register("large_jellyfish", () -> new CratesFurnitureBlock(props(), furP(), "Aquatic Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // ATLANTIS CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> DEEP_CORAL_TABLE =
            BLOCKS.register("deep_coral_table", () -> new CratesFurnitureBlock(props(), furP(), "Atlantis Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ATLANTEAN_CHAIR =
            BLOCKS.register("atlantean_chair", () -> new CratesFurnitureBlock(props(), furP(), "Atlantis Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ATLANTEAN_TABLE =
            BLOCKS.register("atlantean_table", () -> new CratesFurnitureBlock(props(), furP(), "Atlantis Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ATLANTEAN_LANTERN =
            BLOCKS.register("atlantean_lantern", () -> new CratesFurnitureBlock(props(), furP(), "Atlantis Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ATLANTEAN_SPOUT =
            BLOCKS.register("atlantean_spout", () -> new CratesFurnitureBlock(props(), furP(), "Atlantis Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ATLANTEAN_PILLAR =
            BLOCKS.register("atlantean_pillar", () -> new CratesFurnitureBlock(props(), furP(), "Atlantis Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ATLANTEAN_THRONE =
            BLOCKS.register("atlantean_throne", () -> new CratesFurnitureBlock(props(), furP(), "Atlantis Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> POSEIDON_STATUE =
            BLOCKS.register("poseidon_statue", () -> new CratesFurnitureBlock(props(), furP(), "Atlantis Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ATLANTEAN_SHRINE =
            BLOCKS.register("atlantean_shrine", () -> new CratesFurnitureBlock(props(), furP(), "Atlantis Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // BATHROOM CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> TOILETRIES_RACK =
            BLOCKS.register("toiletries_rack", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BATHROOM_BIN =
            BLOCKS.register("bathroom_bin", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BATHROOM_LAMP =
            BLOCKS.register("bathroom_lamp", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SHOWER_HEAD =
            BLOCKS.register("shower_head", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BATHROOM_TOWELS =
            BLOCKS.register("bathroom_towels", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> TOILETPAPER =
            BLOCKS.register("toiletpaper", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BATHROOM_MIRROR =
            BLOCKS.register("bathroom_mirror", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BATHROOM_RUG =
            BLOCKS.register("bathroom_rug", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> TOILET =
            BLOCKS.register("toilet", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BATHROOM_SHELF =
            BLOCKS.register("bathroom_shelf", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> WASHING_MACHINE =
            BLOCKS.register("washing_machine", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BATHROOM_SINK =
            BLOCKS.register("bathroom_sink", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BATHTUB =
            BLOCKS.register("bathtub", () -> new CratesFurnitureBlock(props(), furP(), "Bathroom Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // BEACH CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> BEACH_UMBRELLA =
            BLOCKS.register("beach_umbrella", () -> new CratesFurnitureBlock(props(), furP(), "Beach Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MOAI_STATUE =
            BLOCKS.register("moai_statue", () -> new CratesFurnitureBlock(props(), fur(), "Beach Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SANDBOX =
            BLOCKS.register("sandbox", () -> new CratesFurnitureBlock(props(), furP(), "Beach Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> POTTED_PALM_TREE =
            BLOCKS.register("potted_palm_tree", () -> new CratesFurnitureBlock(props(), furP(), "Beach Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> VOLLEYBALL_NET =
            BLOCKS.register("volleyball_net", () -> new CratesFurnitureBlock(props(), furP(), "Beach Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ICE_CREAM_SIGNAGE =
            BLOCKS.register("ice_cream_signage", () -> new CratesFurnitureBlock(props(), furP(), "Beach Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SLUSHY_SIGNAGE =
            BLOCKS.register("slushy_signage", () -> new CratesFurnitureBlock(props(), furP(), "Beach Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> TIKI_STATUE =
            BLOCKS.register("tiki_statue", () -> new CratesFurnitureBlock(props(), furP(), "Beach Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FOOD_TRUCK =
            BLOCKS.register("food_truck", () -> new CratesFurnitureBlock(props(), furP(), "Beach Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // BUSINESS CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> OFFICE_SUPPLIES =
            BLOCKS.register("office_supplies", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FLUORESCENT_LIGHT =
            BLOCKS.register("fluorescent_light", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LAPTOP =
            BLOCKS.register("laptop", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> OFFICE_CHAIR =
            BLOCKS.register("office_chair", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> DESK_LAMP =
            BLOCKS.register("desk_lamp", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> OFFICE_BLINDS =
            BLOCKS.register("office_blinds", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> OFFICE_DESK =
            BLOCKS.register("office_desk", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FILING_CABINET =
            BLOCKS.register("filing_cabinet", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> OFFICE_CEILING_FAN =
            BLOCKS.register("office_ceiling_fan", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MONITOR =
            BLOCKS.register("monitor", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> PRINTING_MACHINE =
            BLOCKS.register("printing_machine", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BILLBOARD =
            BLOCKS.register("billboard", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CUBICLE =
            BLOCKS.register("cubicle", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> REVOLVING_DOOR =
            BLOCKS.register("revolving_door", () -> new CratesFurnitureBlock(props(), furP(), "Business Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // CAMPING CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> CABIN_LAMP =
            BLOCKS.register("cabin_lamp", () -> new CratesFurnitureBlock(props(), furP(), "Camping Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> POTTED_FOREST_FERN =
            BLOCKS.register("potted_forest_fern", () -> new CratesFurnitureBlock(props(), furP(), "Camping Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CABIN_CHAIR =
            BLOCKS.register("cabin_chair", () -> new CratesFurnitureBlock(props(), furP(), "Camping Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> DEER_MOUNT =
            BLOCKS.register("deer_mount", () -> new CratesFurnitureBlock(props(), furP(), "Camping Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CABIN_TABLE =
            BLOCKS.register("cabin_table", () -> new CratesFurnitureBlock(props(), furP(), "Camping Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> YOUNG_CYPRUS =
            BLOCKS.register("young_cyprus", () -> new CratesFurnitureBlock(props(), furP(), "Camping Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CABIN_BED =
            BLOCKS.register("cabin_bed", () -> new CratesFurnitureBlock(props(), furP(), "Camping Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> WOODEN_CANOE =
            BLOCKS.register("wooden_canoe", () -> new CratesFurnitureBlock(props(), furP(), "Camping Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LARGE_HAMMOCK =
            BLOCKS.register("large_hammock", () -> new CratesFurnitureBlock(props(), furP(), "Camping Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CABIN_FIREPLACE =
            BLOCKS.register("cabin_fireplace", () -> new CratesFurnitureBlock(props(), furP(), "Camping Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BONFIRE =
            BLOCKS.register("bonfire", () -> new CratesFurnitureBlock(props(), fur(), "Camping Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CAMPERVAN =
            BLOCKS.register("campervan", () -> new CratesFurnitureBlock(props(), furP(), "Camping Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // CONSTRUCTION CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> CONSTRUCTION_LADDER =
            BLOCKS.register("construction_ladder", () -> new CratesFurnitureBlock(props(), furP(), "Construction Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CONSTRUCTION_WHEELBARROW =
            BLOCKS.register("construction_wheelbarrow", () -> new CratesFurnitureBlock(props(), furP(), "Construction Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CONSTRUCTION_TOOLS =
            BLOCKS.register("construction_tools", () -> new CratesFurnitureBlock(props(), furP(), "Construction Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> PALLET_STACK =
            BLOCKS.register("pallet_stack", () -> new CratesFurnitureBlock(props(), fur(), "Construction Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> I_BEAM =
            BLOCKS.register("i_beam", () -> new CratesFurnitureBlock(props(), furP(), "Construction Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> METAL_SCAFFOLDING =
            BLOCKS.register("metal_scaffolding", () -> new CratesFurnitureBlock(props(), furP(), "Construction Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> PORTA_POTTY =
            BLOCKS.register("porta_potty", () -> new CratesFurnitureBlock(props(), furP(), "Construction Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CEMENT_MIXER =
            BLOCKS.register("cement_mixer", () -> new CratesFurnitureBlock(props(), furP(), "Construction Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> STORAGE_UNIT =
            BLOCKS.register("storage_unit", () -> new CratesFurnitureBlock(props(), furP(), "Construction Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FORKLIFT =
            BLOCKS.register("forklift", () -> new CratesFurnitureBlock(props(), furP(), "Construction Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> EXCAVATOR =
            BLOCKS.register("excavator", () -> new CratesFurnitureBlock(props(), furP(), "Construction Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CONSTRUCTION_CRANE =
            BLOCKS.register("construction_crane", () -> new CratesFurnitureBlock(props(), furP(), "Construction Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // EASTER CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> HOPPERS_PORTRAIT =
            BLOCKS.register("hoppers_portrait", () -> new CratesFurnitureBlock(props(), fur(), "Easter Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> EGG_NEST =
            BLOCKS.register("egg_nest", () -> new CratesFurnitureBlock(props(), furP(), "Easter Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SPRING_BALLOONS =
            BLOCKS.register("spring_balloons", () -> new CratesFurnitureBlock(props(), furP(), "Easter Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MOTHER_GOOSE =
            BLOCKS.register("mother_goose", () -> new CratesFurnitureBlock(props(), furP(), "Easter Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FROGGY_BEAN_BAG =
            BLOCKS.register("froggy_bean_bag", () -> new CratesFurnitureBlock(props(), furP(), "Easter Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BUNNY_INFLATABLE =
            BLOCKS.register("bunny_inflatable", () -> new CratesFurnitureBlock(props(), furP(), "Easter Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // FAST FOOD CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> CONDIMENT_CADDY =
            BLOCKS.register("condiment_caddy", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BURGER_TRAY =
            BLOCKS.register("burger_tray", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CONE_LIGHT =
            BLOCKS.register("cone_light", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> RESTAURANT_TABLE =
            BLOCKS.register("restaurant_table", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> HOTDOG_TRAY =
            BLOCKS.register("hotdog_tray", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> DONUT_BOX =
            BLOCKS.register("donut_box", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> RESTAURANT_BOOTH =
            BLOCKS.register("restaurant_booth", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MENU_SCREEN =
            BLOCKS.register("menu_screen", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> VENDING_MACHINE =
            BLOCKS.register("vending_machine", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BURGER_SIGNAGE =
            BLOCKS.register("burger_signage", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> HOTDOG_SIGNAGE =
            BLOCKS.register("hotdog_signage", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> DONUT_SIGNAGE =
            BLOCKS.register("donut_signage", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BURGER_MASCOT_INFLATABLE =
            BLOCKS.register("burger_mascot_inflatable", () -> new CratesFurnitureBlock(props(), furP(), "Fast Food Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // FESTIVE CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> FESTIVE_CUTOUT =
            BLOCKS.register("festive_cutout", () -> new CratesFurnitureBlock(props(), furP(), "Festive Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SANTA_SLEIGH =
            BLOCKS.register("santa_sleigh", () -> new CratesFurnitureBlock(props(), furP(), "Festive Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CHRISTMAS_TREE =
            BLOCKS.register("christmas_tree", () -> new CratesFurnitureBlock(props(), furP(), "Festive Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FESTIVE_LAMPPOST =
            BLOCKS.register("festive_lamppost", () -> new CratesFurnitureBlock(props(), furP(), "Festive Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GIANT_CANDY_CANE =
            BLOCKS.register("giant_candy_cane", () -> new CratesFurnitureBlock(props(), furP(), "Festive Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // FUN FAIR CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> CIRCUS_FLAG =
            BLOCKS.register("circus_flag", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FAIR_LIGHTS =
            BLOCKS.register("fair_lights", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> COTTON_CANDY_TRAY =
            BLOCKS.register("cotton_candy_tray", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CIRCUS_PODIUM =
            BLOCKS.register("circus_podium", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> PHOTO_STANDEE =
            BLOCKS.register("photo_standee", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> POPCORN_BUCKET =
            BLOCKS.register("popcorn_bucket", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FOOD_STALL =
            BLOCKS.register("food_stall", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SPOT_LIGHT =
            BLOCKS.register("spot_light", () -> new CratesFurnitureBlock(props(), fur(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BUMPER_CAR =
            BLOCKS.register("bumper_car", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BALLOON_BUNDLE =
            BLOCKS.register("balloon_bundle", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> HIGH_STRIKER =
            BLOCKS.register("high_striker", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> TUBE_MAN =
            BLOCKS.register("tube_man", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CIRCUS_TENT =
            BLOCKS.register("circus_tent", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CAROUSEL =
            BLOCKS.register("carousel", () -> new CratesFurnitureBlock(props(), furP(), "Fun Fair Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // GARDEN CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> GARDEN_BENCH =
            BLOCKS.register("garden_bench", () -> new CratesFurnitureBlock(props(), furP(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GARDEN_CHAIR =
            BLOCKS.register("garden_chair", () -> new CratesFurnitureBlock(props(), furP(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GARDEN_TABLE =
            BLOCKS.register("garden_table", () -> new CratesFurnitureBlock(props(), furP(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GARDEN_TOOLS =
            BLOCKS.register("garden_tools", () -> new CratesFurnitureBlock(props(), furP(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> POTTED_DELPHINIUMS =
            BLOCKS.register("potted_delphiniums", () -> new CratesFurnitureBlock(props(), furP(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> TALL_HEDGE =
            BLOCKS.register("tall_hedge", () -> new CratesFurnitureBlock(props(), fur(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> YARD_GNOME =
            BLOCKS.register("yard_gnome", () -> new CratesFurnitureBlock(props(), furP(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> YOUNG_TREE =
            BLOCKS.register("young_tree", () -> new CratesFurnitureBlock(props(), fur(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GARDEN_LAMPPOST =
            BLOCKS.register("garden_lamppost", () -> new CratesFurnitureBlock(props(), furP(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> HYDRANGEA_BUSH =
            BLOCKS.register("hydrangea_bush", () -> new CratesFurnitureBlock(props(), furP(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> IVY_TRELLIS =
            BLOCKS.register("ivy_trellis", () -> new CratesFurnitureBlock(props(), fur(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> PUSH_MOWER =
            BLOCKS.register("push_mower", () -> new CratesFurnitureBlock(props(), furP(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GREENHOUSE =
            BLOCKS.register("greenhouse", () -> new CratesFurnitureBlock(props(), furP(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> IVY_PERGOLA =
            BLOCKS.register("ivy_pergola", () -> new CratesFurnitureBlock(props(), fur(), "Garden Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GARDEN_FOUNTAIN =
            BLOCKS.register("garden_fountain", () -> new CratesFurnitureBlock(props(), furP(), "Garden Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // GOTHIC CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> COFFIN =
            BLOCKS.register("coffin", () -> new CratesFurnitureBlock(props(), furP(), "Gothic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GARGOYLE =
            BLOCKS.register("gargoyle", () -> new CratesFurnitureBlock(props(), furP(), "Gothic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GOTHIC_CHANDELIER =
            BLOCKS.register("gothic_chandelier", () -> new CratesFurnitureBlock(props(), furP(), "Gothic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SKELETON_HAND_CHAIR =
            BLOCKS.register("skeleton_hand_chair", () -> new CratesFurnitureBlock(props(), fur(), "Gothic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CAGED_SKELETON =
            BLOCKS.register("caged_skeleton", () -> new CratesFurnitureBlock(props(), fur(), "Gothic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GRAVEYARD_SHRINE =
            BLOCKS.register("graveyard_shrine", () -> new CratesFurnitureBlock(props(), furP(), "Gothic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ORGAN =
            BLOCKS.register("organ", () -> new CratesFurnitureBlock(props(), furP(), "Gothic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GOTHIC_THRONE =
            BLOCKS.register("gothic_throne", () -> new CratesFurnitureBlock(props(), furP(), "Gothic Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> TIMMY =
            BLOCKS.register("timmy", () -> new CratesFurnitureBlock(props(), furP(), "Gothic Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // HARVEST CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> AUTUMN_SCARECROW =
            BLOCKS.register("autumn_scarecrow", () -> new CratesFurnitureBlock(props(), furP(), "Harvest Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FEAST_TABLE =
            BLOCKS.register("feast_table", () -> new CratesFurnitureBlock(props(), furP(), "Harvest Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> HAY_WAGON =
            BLOCKS.register("hay_wagon", () -> new CratesFurnitureBlock(props(), furP(), "Harvest Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // KITCHEN CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> KITCHEN_STOOL =
            BLOCKS.register("kitchen_stool", () -> new CratesFurnitureBlock(props(), furP(), "Kitchen Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> KITCHEN_CABINET =
            BLOCKS.register("kitchen_cabinet", () -> new CratesFurnitureBlock(props(), furP(), "Kitchen Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CUTTING_BOARD =
            BLOCKS.register("cutting_board", () -> new CratesFurnitureBlock(props(), fur(), "Kitchen Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> PAN =
            BLOCKS.register("pan", () -> new CratesFurnitureBlock(props(), furP(), "Kitchen Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BOWL_OF_FRUIT =
            BLOCKS.register("bowl_of_fruit", () -> new CratesFurnitureBlock(props(), furP(), "Kitchen Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> UTENSILS_RACK =
            BLOCKS.register("utensils_rack", () -> new CratesFurnitureBlock(props(), furP(), "Kitchen Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> OVEN_STOVE =
            BLOCKS.register("oven_stove", () -> new CratesFurnitureBlock(props(), furP(), "Kitchen Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MICROWAVE =
            BLOCKS.register("microwave", () -> new CratesFurnitureBlock(props(), furP(), "Kitchen Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> KITCHEN_SINK =
            BLOCKS.register("kitchen_sink", () -> new CratesFurnitureBlock(props(), furP(), "Kitchen Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> KITCHEN_SHELF =
            BLOCKS.register("kitchen_shelf", () -> new CratesFurnitureBlock(props(), furP(), "Kitchen Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> REFRIDGERATOR =
            BLOCKS.register("refridgerator", () -> new CratesFurnitureBlock(props(), furP(), "Kitchen Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> KITCHEN_ISLAND =
            BLOCKS.register("kitchen_island", () -> new CratesFurnitureBlock(props(), furP(), "Kitchen Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // LOVELY CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> CHERUB_STATUE =
            BLOCKS.register("cherub_statue", () -> new CratesFurnitureBlock(props(), furP(), "Lovely Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LOVELY_BALLOONS =
            BLOCKS.register("lovely_balloons", () -> new CratesFurnitureBlock(props(), furP(), "Lovely Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ELEGANT_CHANDELIER =
            BLOCKS.register("elegant_chandelier", () -> new CratesFurnitureBlock(props(), fur(), "Lovely Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ELEGANT_SWING =
            BLOCKS.register("elegant_swing", () -> new CratesFurnitureBlock(props(), furP(), "Lovely Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ELEGANT_GAZEBO =
            BLOCKS.register("elegant_gazebo", () -> new CratesFurnitureBlock(props(), furP(), "Lovely Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // LUNAR CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> LUNAR_SHRINE =
            BLOCKS.register("lunar_shrine", () -> new CratesFurnitureBlock(props(), furP(), "Lunar Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LUNAR_BANNER =
            BLOCKS.register("lunar_banner", () -> new CratesFurnitureBlock(props(), furP(), "Lunar Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LUNAR_SNACK_CART =
            BLOCKS.register("lunar_snack_cart", () -> new CratesFurnitureBlock(props(), furP(), "Lunar Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FLOATING_LANTERN =
            BLOCKS.register("floating_lantern", () -> new CratesFurnitureBlock(props(), furP(), "Lunar Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LUNAR_LION_FLOAT =
            BLOCKS.register("lunar_lion_float", () -> new CratesFurnitureBlock(props(), furP(), "Lunar Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // MEDIEVAL CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> MEDIEVAL_CHAIR =
            BLOCKS.register("medieval_chair", () -> new CratesFurnitureBlock(props(), furP(), "Medieval Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MEDIEVAL_TABLE =
            BLOCKS.register("medieval_table", () -> new CratesFurnitureBlock(props(), fur(), "Medieval Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ROYAL_BANNER =
            BLOCKS.register("royal_banner", () -> new CratesFurnitureBlock(props(), furP(), "Medieval Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ROYAL_CURTAIN =
            BLOCKS.register("royal_curtain", () -> new CratesFurnitureBlock(props(), furP(), "Medieval Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MEDIEVAL_CANDELABRA =
            BLOCKS.register("medieval_candelabra", () -> new CratesFurnitureBlock(props(), fur(), "Medieval Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ARMOR_DISPLAY =
            BLOCKS.register("armor_display", () -> new CratesFurnitureBlock(props(), furP(), "Medieval Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> DUNGEON_CAGE =
            BLOCKS.register("dungeon_cage", () -> new CratesFurnitureBlock(props(), fur(), "Medieval Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MEDIEVAL_CART =
            BLOCKS.register("medieval_cart", () -> new CratesFurnitureBlock(props(), furP(), "Medieval Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ROYAL_THRONE =
            BLOCKS.register("royal_throne", () -> new CratesFurnitureBlock(props(), furP(), "Medieval Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // MINING CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> DETONATOR =
            BLOCKS.register("detonator", () -> new CratesFurnitureBlock(props(), furP(), "Mining Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> METAL_MINECART =
            BLOCKS.register("metal_minecart", () -> new CratesFurnitureBlock(props(), furP(), "Mining Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CAGED_LIGHT =
            BLOCKS.register("caged_light", () -> new CratesFurnitureBlock(props(), furP(), "Mining Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ORE_PILE =
            BLOCKS.register("ore_pile", () -> new CratesFurnitureBlock(props(), furP(), "Mining Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CRYSTAL_DEPOSIT =
            BLOCKS.register("crystal_deposit", () -> new CratesFurnitureBlock(props(), furP(), "Mining Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MINING_TOOLS =
            BLOCKS.register("mining_tools", () -> new CratesFurnitureBlock(props(), furP(), "Mining Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SCAFFOLDING_BEAM =
            BLOCKS.register("scaffolding_beam", () -> new CratesFurnitureBlock(props(), fur(), "Mining Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SCAFFOLDING_ARCHWAY =
            BLOCKS.register("scaffolding_archway", () -> new CratesFurnitureBlock(props(), fur(), "Mining Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GEYSER =
            BLOCKS.register("geyser", () -> new CratesFurnitureBlock(props(), furP(), "Mining Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LARGE_BRAZIER =
            BLOCKS.register("large_brazier", () -> new CratesFurnitureBlock(props(), fur(), "Mining Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GIANT_FORGE =
            BLOCKS.register("giant_forge", () -> new CratesFurnitureBlock(props(), fur(), "Mining Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> DRILL_EXCAVATOR =
            BLOCKS.register("drill_excavator", () -> new CratesFurnitureBlock(props(), furP(), "Mining Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // MUERTE CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> POTTED_MARIGOLDS =
            BLOCKS.register("potted_marigolds", () -> new CratesFurnitureBlock(props(), furP(), "Muerte Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> PAN_DE_MUERTO =
            BLOCKS.register("pan_de_muerto", () -> new CratesFurnitureBlock(props(), furP(), "Muerte Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> RIBBON_WICKER_SPHERE =
            BLOCKS.register("ribbon_wicker_sphere", () -> new CratesFurnitureBlock(props(), furP(), "Muerte Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MARIGOLD_FAIRYLIGHTS =
            BLOCKS.register("marigold_fairylights", () -> new CratesFurnitureBlock(props(), furP(), "Muerte Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MARIGOLD_ARRANGEMENT =
            BLOCKS.register("marigold_arrangement", () -> new CratesFurnitureBlock(props(), furP(), "Muerte Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MARIGOLD_ARCH =
            BLOCKS.register("marigold_arch", () -> new CratesFurnitureBlock(props(), furP(), "Muerte Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SUGAR_SKELETON =
            BLOCKS.register("sugar_skeleton", () -> new CratesFurnitureBlock(props(), furP(), "Muerte Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MARIGOLD_ALTAR =
            BLOCKS.register("marigold_altar", () -> new CratesFurnitureBlock(props(), furP(), "Muerte Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ALEBRIJE_STATUE =
            BLOCKS.register("alebrije_statue", () -> new CratesFurnitureBlock(props(), furP(), "Muerte Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // MUSIC CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> ACOUSTIC_GUITAR =
            BLOCKS.register("acoustic_guitar", () -> new CratesFurnitureBlock(props(), furP(), "Music Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BOOMBOX =
            BLOCKS.register("boombox", () -> new CratesFurnitureBlock(props(), furP(), "Music Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> STAGE_LIGHT =
            BLOCKS.register("stage_light", () -> new CratesFurnitureBlock(props(), furP(), "Music Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> KEYBOARD_PIANO =
            BLOCKS.register("keyboard_piano", () -> new CratesFurnitureBlock(props(), furP(), "Music Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SPEAKER =
            BLOCKS.register("speaker", () -> new CratesFurnitureBlock(props(), furP(), "Music Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> DRUMSET =
            BLOCKS.register("drumset", () -> new CratesFurnitureBlock(props(), furP(), "Music Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> DJ_BOOTH =
            BLOCKS.register("dj_booth", () -> new CratesFurnitureBlock(props(), furP(), "Music Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GRAND_PIANO =
            BLOCKS.register("grand_piano", () -> new CratesFurnitureBlock(props(), furP(), "Music Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CONCERT_STAGE =
            BLOCKS.register("concert_stage", () -> new CratesFurnitureBlock(props(), furP(), "Music Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // PALACE CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> LANTERN_LAKE =
            BLOCKS.register("lantern_lake", () -> new CratesFurnitureBlock(props(), fur(), "Palace Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> PALACE_LANTERN =
            BLOCKS.register("palace_lantern", () -> new CratesFurnitureBlock(props(), furP(), "Palace Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> STONE_LION =
            BLOCKS.register("stone_lion", () -> new CratesFurnitureBlock(props(), fur(), "Palace Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LANTERN_LAMPPOST =
            BLOCKS.register("lantern_lamppost", () -> new CratesFurnitureBlock(props(), furP(), "Palace Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> POTTED_CHERRY_BLOSSOM =
            BLOCKS.register("potted_cherry_blossom", () -> new CratesFurnitureBlock(props(), furP(), "Palace Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> HUANGSHAN_PINE =
            BLOCKS.register("huangshan_pine", () -> new CratesFurnitureBlock(props(), fur(), "Palace Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LUNAR_ARCHWAY =
            BLOCKS.register("lunar_archway", () -> new CratesFurnitureBlock(props(), furP(), "Palace Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // PARADISE CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> THATCH_UMBRELLA =
            BLOCKS.register("thatch_umbrella", () -> new CratesFurnitureBlock(props(), fur(), "Paradise Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SURFBOARD_RACK =
            BLOCKS.register("surfboard_rack", () -> new CratesFurnitureBlock(props(), furP(), "Paradise Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> TIKI_BAR =
            BLOCKS.register("tiki_bar", () -> new CratesFurnitureBlock(props(), furP(), "Paradise Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LARGE_TIKI_TOTEM =
            BLOCKS.register("large_tiki_totem", () -> new CratesFurnitureBlock(props(), furP(), "Paradise Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FISHING_SHACK =
            BLOCKS.register("fishing_shack", () -> new CratesFurnitureBlock(props(), furP(), "Paradise Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> TIKI_GAZEBO =
            BLOCKS.register("tiki_gazebo", () -> new CratesFurnitureBlock(props(), furP(), "Paradise Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SAILBOAT =
            BLOCKS.register("sailboat", () -> new CratesFurnitureBlock(props(), fur(), "Paradise Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // SHAMROCK CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> CLOVER_BALLOONS =
            BLOCKS.register("clover_balloons", () -> new CratesFurnitureBlock(props(), furP(), "Shamrock Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GIANT_CLOVER =
            BLOCKS.register("giant_clover", () -> new CratesFurnitureBlock(props(), furP(), "Shamrock Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> POT_OF_COINS =
            BLOCKS.register("pot_of_coins", () -> new CratesFurnitureBlock(props(), furP(), "Shamrock Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GIANT_RAINBOW =
            BLOCKS.register("giant_rainbow", () -> new CratesFurnitureBlock(props(), furP(), "Shamrock Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FAIRY_TREE =
            BLOCKS.register("fairy_tree", () -> new CratesFurnitureBlock(props(), furP(), "Shamrock Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // SPACE CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> CONTROL_PANEL =
            BLOCKS.register("control_panel", () -> new CratesFurnitureBlock(props(), furP(), "Space Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> METAL_CRATE =
            BLOCKS.register("metal_crate", () -> new CratesFurnitureBlock(props(), furP(), "Space Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SOLAR_PANEL =
            BLOCKS.register("solar_panel", () -> new CratesFurnitureBlock(props(), fur(), "Space Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> TUBE_LIGHT =
            BLOCKS.register("tube_light", () -> new CratesFurnitureBlock(props(), furP(), "Space Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> TELESCOPE =
            BLOCKS.register("telescope", () -> new CratesFurnitureBlock(props(), furP(), "Space Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CRYOTANK =
            BLOCKS.register("cryotank", () -> new CratesFurnitureBlock(props(), furP(), "Space Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ROCKETSHIP =
            BLOCKS.register("rocketship", () -> new CratesFurnitureBlock(props(), furP(), "Space Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SPACE_BUGGY =
            BLOCKS.register("space_buggy", () -> new CratesFurnitureBlock(props(), furP(), "Space Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SOLAR_SYSTEM_MODEL =
            BLOCKS.register("solar_system_model", () -> new CratesFurnitureBlock(props(), fur(), "Space Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // SPOOKY CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> PUMPKIN_PORTRAIT =
            BLOCKS.register("pumpkin_portrait", () -> new CratesFurnitureBlock(props(), fur(), "Spooky Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> WITCH_CAULDRON =
            BLOCKS.register("witch_cauldron", () -> new CratesFurnitureBlock(props(), furP(), "Spooky Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CHARLOTTE =
            BLOCKS.register("charlotte", () -> new CratesFurnitureBlock(props(), furP(), "Spooky Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> HALLOWEEN_BALLOONS =
            BLOCKS.register("halloween_balloons", () -> new CratesFurnitureBlock(props(), furP(), "Spooky Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SUMMONING_CIRCLE =
            BLOCKS.register("summoning_circle", () -> new CratesFurnitureBlock(props(), furP(), "Spooky Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FORTUNE_TELLER_CART =
            BLOCKS.register("fortune_teller_cart", () -> new CratesFurnitureBlock(props(), furP(), "Spooky Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // SPRING CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> FLOWER_ARCH =
            BLOCKS.register("flower_arch", () -> new CratesFurnitureBlock(props(), furP(), "Spring Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SPRING_SWING =
            BLOCKS.register("spring_swing", () -> new CratesFurnitureBlock(props(), furP(), "Spring Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FLOWER_PINWHEEL =
            BLOCKS.register("flower_pinwheel", () -> new CratesFurnitureBlock(props(), furP(), "Spring Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GIANT_FLOWER =
            BLOCKS.register("giant_flower", () -> new CratesFurnitureBlock(props(), furP(), "Spring Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FLOWER_WAGON =
            BLOCKS.register("flower_wagon", () -> new CratesFurnitureBlock(props(), furP(), "Spring Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> BUTTERFLY_HOUSE =
            BLOCKS.register("butterfly_house", () -> new CratesFurnitureBlock(props(), furP(), "Spring Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SPRING_CARRIAGE =
            BLOCKS.register("spring_carriage", () -> new CratesFurnitureBlock(props(), furP(), "Spring Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // TOY CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> TRAIN_ENGINE =
            BLOCKS.register("train_engine", () -> new CratesFurnitureBlock(props(), furP(), "Toy Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> GINGERBREAD_HOUSE =
            BLOCKS.register("gingerbread_house", () -> new CratesFurnitureBlock(props(), fur(), "Toy Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> TRAIN_CART =
            BLOCKS.register("train_cart", () -> new CratesFurnitureBlock(props(), furP(), "Toy Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> REINDEER_ROCKER =
            BLOCKS.register("reindeer_rocker", () -> new CratesFurnitureBlock(props(), furP(), "Toy Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> NUTCRACKER =
            BLOCKS.register("nutcracker", () -> new CratesFurnitureBlock(props(), furP(), "Toy Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> TRAIN_SET =
            BLOCKS.register("train_set", () -> new CratesFurnitureBlock(props(), furP(), "Toy Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> JINGLE_INFLATABLE =
            BLOCKS.register("jingle_inflatable", () -> new CratesFurnitureBlock(props(), furP(), "Toy Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> FESTIVE_BALLOONS =
            BLOCKS.register("festive_balloons", () -> new CratesFurnitureBlock(props(), furP(), "Toy Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SANTA_CHAIR =
            BLOCKS.register("santa_chair", () -> new CratesFurnitureBlock(props(), furP(), "Toy Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MAGIC_TRAIN =
            BLOCKS.register("magic_train", () -> new CratesFurnitureBlock(props(), furP(), "Toy Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // WESTERN CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> FLAT_CACTUS =
            BLOCKS.register("flat_cactus", () -> new CratesFurnitureBlock(props(), furP(), "Western Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> RUSTIC_CRATE =
            BLOCKS.register("rustic_crate", () -> new CratesFurnitureBlock(props(), fur(), "Western Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SALOON_CHAIR =
            BLOCKS.register("saloon_chair", () -> new CratesFurnitureBlock(props(), fur(), "Western Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SALOON_LANTERN =
            BLOCKS.register("saloon_lantern", () -> new CratesFurnitureBlock(props(), fur(), "Western Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SALOON_TABLE =
            BLOCKS.register("saloon_table", () -> new CratesFurnitureBlock(props(), fur(), "Western Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SALOON_SIGN =
            BLOCKS.register("saloon_sign", () -> new CratesFurnitureBlock(props(), furP(), "Western Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> OIL_LAMPPOST =
            BLOCKS.register("oil_lamppost", () -> new CratesFurnitureBlock(props(), fur(), "Western Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> SALOON_BENCH =
            BLOCKS.register("saloon_bench", () -> new CratesFurnitureBlock(props(), fur(), "Western Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> COVERED_WAGON =
            BLOCKS.register("covered_wagon", () -> new CratesFurnitureBlock(props(), furP(), "Western Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> WATER_TOWER =
            BLOCKS.register("water_tower", () -> new CratesFurnitureBlock(props(), fur(), "Western Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> RUSTIC_WINDMILL =
            BLOCKS.register("rustic_windmill", () -> new CratesFurnitureBlock(props(), fur(), "Western Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> RUSTIC_WATERWHEEL =
            BLOCKS.register("rustic_waterwheel", () -> new CratesFurnitureBlock(props(), fur(), "Western Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // WINTER CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> FROST_TABLE =
            BLOCKS.register("frost_table", () -> new CratesFurnitureBlock(props(), fur(), "Winter Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LARGE_PINE_TREE =
            BLOCKS.register("large_pine_tree", () -> new CratesFurnitureBlock(props(), furP(), "Winter Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> AURORA =
            BLOCKS.register("aurora", () -> new CratesFurnitureBlock(props(), fur(), "Winter Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LARGE_IGLOO =
            BLOCKS.register("large_igloo", () -> new CratesFurnitureBlock(props(), furP(), "Winter Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // WIZARDRY CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> MAGIC_HERBS =
            BLOCKS.register("magic_herbs", () -> new CratesFurnitureBlock(props(), furP(), "Wizardry Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> POTTED_GLOWSHROOM =
            BLOCKS.register("potted_glowshroom", () -> new CratesFurnitureBlock(props(), furP(), "Wizardry Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MAGIC_BOOK_STACK =
            BLOCKS.register("magic_book_stack", () -> new CratesFurnitureBlock(props(), furP(), "Wizardry Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> DREAM_CATCHER =
            BLOCKS.register("dream_catcher", () -> new CratesFurnitureBlock(props(), furP(), "Wizardry Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MAGIC_TAPESTRY =
            BLOCKS.register("magic_tapestry", () -> new CratesFurnitureBlock(props(), furP(), "Wizardry Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MAGIC_MIRROR =
            BLOCKS.register("magic_mirror", () -> new CratesFurnitureBlock(props(), furP(), "Wizardry Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MAGIC_CANDLES =
            BLOCKS.register("magic_candles", () -> new CratesFurnitureBlock(props(), furP(), "Wizardry Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> POTION_STATION =
            BLOCKS.register("potion_station", () -> new CratesFurnitureBlock(props(), furP(), "Wizardry Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> RUNIC_STATUE =
            BLOCKS.register("runic_statue", () -> new CratesFurnitureBlock(props(), furP(), "Wizardry Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> MAGIC_CAULDRON =
            BLOCKS.register("magic_cauldron", () -> new CratesFurnitureBlock(props(), furP(), "Wizardry Crate Exclusive"));

    // ════════════════════════════════════════════════════════════════
    // ZODIAC CRATE
    // ════════════════════════════════════════════════════════════════

    public static final DeferredBlock<CratesFurnitureBlock> KOI_POND =
            BLOCKS.register("koi_pond", () -> new CratesFurnitureBlock(props(), furP(), "Zodiac Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> ZODIAC_TAPESTRY =
            BLOCKS.register("zodiac_tapestry", () -> new CratesFurnitureBlock(props(), furP(), "Zodiac Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> CARP_STREAMERS =
            BLOCKS.register("carp_streamers", () -> new CratesFurnitureBlock(props(), furP(), "Zodiac Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LUNAR_HORSE_STATUE =
            BLOCKS.register("lunar_horse_statue", () -> new CratesFurnitureBlock(props(), furP(), "Zodiac Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> LUCKY_CAT_INFLATABLE =
            BLOCKS.register("lucky_cat_inflatable", () -> new CratesFurnitureBlock(props(), furP(), "Zodiac Crate Exclusive"));
    public static final DeferredBlock<CratesFurnitureBlock> KOI_SPIRITS =
            BLOCKS.register("koi_spirits", () -> new CratesFurnitureBlock(props(), furP(), "Zodiac Crate Exclusive"));

    private CratesBlocks() {}
}
