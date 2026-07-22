package net.meh.crates.registry;

import net.meh.cosmolib.cosmetic.CosmeticDefault;
import net.meh.cosmolib.cosmetic.CosmeticRarity;
import net.meh.cosmolib.cosmetic.CosmeticSlot;
import net.meh.cosmolib.crate.item.CrateItem;
import net.meh.cosmolib.paint.PaintColor;
import net.meh.cosmolib.toolskin.ToolSkinItem;
import net.meh.cosmolib.toolskin.ToolSkinType;
import net.meh.crates.item.CratesCosmeticItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * All item registrations for the Crates mod — cosmetics, tool skins, and crate items.
 */
public final class CratesItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("crates");

    // ── Helpers ──────────────────────────────────────────────────────────

    private static DeferredItem<CratesCosmeticItem> cosmetic(
            String id, CosmeticSlot slot, CosmeticRarity rarity, boolean paintable, String tag) {
        return ITEMS.register(id, () -> new CratesCosmeticItem(slot, rarity, paintable, tag, new net.minecraft.world.item.Item.Properties()));
    }

    private static DeferredItem<CratesCosmeticItem> cosmetic(
            String id, CosmeticSlot slot, CosmeticRarity rarity, boolean paintable,
            CosmeticDefault defaultAppearance, String tag) {
        return ITEMS.register(id, () -> new CratesCosmeticItem(slot, rarity, paintable, defaultAppearance, tag, new net.minecraft.world.item.Item.Properties()));
    }

    private static DeferredItem<ToolSkinItem> skin(
            String id, ToolSkinType type, CosmeticRarity rarity, String setName, String tag) {
        return ITEMS.register(id, () -> ToolSkinItem.builder()
                .rarity(rarity)
                .type(type)
                .texture(ResourceLocation.fromNamespaceAndPath("crates",
                        "textures/item/tool_skins/" + setName.toLowerCase() + "/" + type.name().toLowerCase() + "_skin.png"))
                .skinSetName(setName)
                .exclusiveTag(tag)
                .build());
    }

    private static DeferredItem<BlockItem> blockItem(DeferredBlock<?> block) {
        return ITEMS.register(block.getId().getPath(),
                () -> new BlockItem(block.get(), new net.minecraft.world.item.Item.Properties()));
    }

    private static DeferredItem<ToolSkinItem> skinSingle(
            String id, ToolSkinType type, CosmeticRarity rarity, String setName, String tag, String texPath) {
        return ITEMS.register(id, () -> ToolSkinItem.builder()
                .rarity(rarity)
                .type(type)
                .texture(ResourceLocation.fromNamespaceAndPath("crates", texPath))
                .skinSetName(setName)
                .exclusiveTag(tag)
                .build());
    }

    // ════════════════════════════════════════════════════════════════
    // AETHER CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> SPARTAN_HELMET =
            cosmetic("spartan_helmet", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Aether Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> LIGHTNING_BOLT =
            cosmetic("lightning_bolt", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.YELLOW, 3), "Aether Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BLITZ_AURA =
            cosmetic("blitz_aura", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.YELLOW, 3), "Aether Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SPARTAN_ROBE =
            cosmetic("spartan_robe", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 3), "Aether Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CLOUD_WINGS =
            cosmetic("cloud_wings", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.WHITE, 1), "Aether Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> LYRE =
            cosmetic("lyre", CosmeticSlot.HAND, CosmeticRarity.RARE, false, CosmeticDefault.color(PaintColor.YELLOW, 1), "Aether Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SOLAR_STAFF =
            cosmetic("solar_staff", CosmeticSlot.HAND, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.RED, 1), "Aether Crate Exclusive");

    // AETHER — Blitz tool skin set
    public static final DeferredItem<ToolSkinItem> BLITZ_SWORD_SKIN =
            skin("blitz_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Blitz", "Aether Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> BLITZ_PICKAXE_SKIN =
            skin("blitz_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Blitz", "Aether Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> BLITZ_AXE_SKIN =
            skin("blitz_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Blitz", "Aether Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> BLITZ_SHOVEL_SKIN =
            skin("blitz_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Blitz", "Aether Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> BLITZ_HOE_SKIN =
            skin("blitz_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Blitz", "Aether Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // ANIMAL CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> MOOSE_ANTLERS =
            cosmetic("moose_antlers", CosmeticSlot.HAT, CosmeticRarity.RARE, true, "Animal Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> GORILLA_MASK =
            cosmetic("gorilla_mask", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.WHITE, 6), "Animal Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> MASCOT_DOG_HELMET =
            cosmetic("mascot_dog_helmet", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.ORANGE, 1), "Animal Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> MONKEY_BACKSWAG =
            cosmetic("monkey_backswag", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.ORANGE, 5), "Animal Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> GIRAFFE_HELMET =
            cosmetic("giraffe_helmet", CosmeticSlot.HAT, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.YELLOW, 6), "Animal Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // AQUATIC CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> LIFE_RING =
            cosmetic("life_ring", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Aquatic Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SHARK_TAIL =
            cosmetic("shark_tail", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 3), "Aquatic Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> ANCHOR =
            cosmetic("anchor", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.ORANGE, 5), "Aquatic Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> JELLYFISH_HAT =
            cosmetic("jellyfish_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, "Aquatic Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> FISH_HAND =
            cosmetic("fish_hand", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.ORANGE, 2), "Aquatic Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> DIVER_HELMET =
            cosmetic("diver_helmet", CosmeticSlot.HAT, CosmeticRarity.RARE, true, "Aquatic Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SHARK_HAT =
            cosmetic("shark_hat", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 3), "Aquatic Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CRAB_CLAW =
            cosmetic("crab_claw", CosmeticSlot.HAND, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 3), "Aquatic Crate Exclusive");

    // AQUATIC — Pirate tool skin set
    public static final DeferredItem<ToolSkinItem> PIRATE_SWORD_SKIN =
            skin("pirate_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Pirate", "Aquatic Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> PIRATE_PICKAXE_SKIN =
            skin("pirate_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Pirate", "Aquatic Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> PIRATE_AXE_SKIN =
            skin("pirate_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Pirate", "Aquatic Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> PIRATE_SHOVEL_SKIN =
            skin("pirate_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Pirate", "Aquatic Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> PIRATE_HOE_SKIN =
            skin("pirate_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Pirate", "Aquatic Crate Exclusive");
    // AQUATIC — individual skins
    public static final DeferredItem<ToolSkinItem> HARPOON_BOW_SKIN =
            skinSingle("harpoon_bow_skin", ToolSkinType.BOW, CosmeticRarity.COMMON, "Harpoon", "Aquatic Crate Exclusive",
                    "textures/item/tool_skins/harpoon/bow_skin.png");

    // ════════════════════════════════════════════════════════════════
    // ATLANTIS CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> POSEIDONS_CROWN =
            cosmetic("poseidons_crown", CosmeticSlot.HAT, CosmeticRarity.RARE, true, "Atlantis Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> POSEIDONS_ROBE =
            cosmetic("poseidons_robe", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 2), "Atlantis Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> POSEIDONS_TRIDENT =
            cosmetic("poseidons_trident", CosmeticSlot.HAND, CosmeticRarity.LEGENDARY, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 2), "Atlantis Crate Exclusive");

    // ATLANTIS — Atlantean tool skin set
    public static final DeferredItem<ToolSkinItem> ATLANTEAN_SWORD_SKIN =
            skin("atlantean_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Atlantean", "Atlantis Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> ATLANTEAN_PICKAXE_SKIN =
            skin("atlantean_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Atlantean", "Atlantis Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> ATLANTEAN_AXE_SKIN =
            skin("atlantean_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Atlantean", "Atlantis Crate Exclusive");
    // ════════════════════════════════════════════════════════════════
    // BATHROOM CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> PLUNGER =
            cosmetic("plunger", CosmeticSlot.HAND, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 3), "Bathroom Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> RUBBER_DUCKIE_HAT =
            cosmetic("rubber_duckie_hat", CosmeticSlot.HAT, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 4), "Bathroom Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> TUB =
            cosmetic("tub", CosmeticSlot.BACK, CosmeticRarity.LEGENDARY, true, CosmeticDefault.color(PaintColor.WHITE, 1), "Bathroom Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // BEACH CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> ICE_CREAM_CONE =
            cosmetic("ice_cream_cone", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 1), "Beach Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> FROGGY_HAT =
            cosmetic("froggy_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.GREEN, 1), "Beach Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> FRUIT_CROWN =
            cosmetic("fruit_crown", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.GREEN, 1), "Beach Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SURFBOARD =
            cosmetic("surfboard", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 6), "Beach Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> FLAMINGO_FLOATY =
            cosmetic("flamingo_floaty", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PINK, 3), "Beach Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BEACH_PACK =
            cosmetic("beach_pack", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.RED, 1), "Beach Crate Exclusive");

    // BEACH — Shell tool skin set
    public static final DeferredItem<ToolSkinItem> SHELL_SWORD_SKIN =
            skin("shell_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Shell", "Beach Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> SHELL_PICKAXE_SKIN =
            skin("shell_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Shell", "Beach Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> SHELL_AXE_SKIN =
            skin("shell_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Shell", "Beach Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> SHELL_SHOVEL_SKIN =
            skin("shell_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Shell", "Beach Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> SHELL_HOE_SKIN =
            skin("shell_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Shell", "Beach Crate Exclusive");
    // BEACH — individual skins
    public static final DeferredItem<ToolSkinItem> TIKI_SHIELD_SKIN =
            skinSingle("tiki_shield_skin", ToolSkinType.SHIELD, CosmeticRarity.COMMON, "Tiki", "Beach Crate Exclusive",
                    "textures/item/tool_skins/tiki/shield_skin.png");
    public static final DeferredItem<ToolSkinItem> SQUIRT_BOW_SKIN =
            skinSingle("squirt_bow_skin", ToolSkinType.BOW, CosmeticRarity.COMMON, "Squirt", "Beach Crate Exclusive",
                    "textures/item/tool_skins/squirt/bow_skin.png");

    // ════════════════════════════════════════════════════════════════
    // BUSINESS CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> MONEY_SACK =
            cosmetic("money_sack", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.YELLOW, 2), "Business Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // CAMPING CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> FLASHLIGHT =
            cosmetic("flashlight", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.GREEN, 1), "Camping Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> LOG_BUNDLE =
            cosmetic("log_bundle", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.ORANGE, 7), "Camping Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CHAINSAW =
            cosmetic("chainsaw", CosmeticSlot.HAND, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.WHITE, 1), "Camping Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CUCKOO_CLOCK =
            cosmetic("cuckoo_clock", CosmeticSlot.BACK, CosmeticRarity.LEGENDARY, true, CosmeticDefault.color(PaintColor.PURPLE, 3), "Camping Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // CONSTRUCTION CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> HARD_HAT =
            cosmetic("hard_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.YELLOW, 5), "Construction Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> TREADS =
            cosmetic("treads", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.YELLOW, 6), "Construction Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CRANE =
            cosmetic("crane", CosmeticSlot.BACK, CosmeticRarity.LEGENDARY, true, CosmeticDefault.color(PaintColor.YELLOW, 4), "Construction Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // EASTER CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> HATCHED_EGG =
            cosmetic("hatched_egg", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PURPLE, 3), "Easter Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CARROT_CANE =
            cosmetic("carrot_cane", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.GREEN, 1), "Easter Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> HATCHED_EGG_HAT =
            cosmetic("hatched_egg_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PURPLE, 3), "Easter Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BUNNY_BEANIE =
            cosmetic("bunny_beanie", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PURPLE, 3), "Easter Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> EGG_BASKET =
            cosmetic("egg_basket", CosmeticSlot.HAND, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PURPLE, 3), "Easter Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BUNNY_HEADBAND =
            cosmetic("bunny_headband", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PURPLE, 3), "Easter Crate Exclusive");

    // EASTER — Ivy tool skin set
    public static final DeferredItem<ToolSkinItem> IVY_SWORD_SKIN =
            skin("ivy_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Ivy", "Easter Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> IVY_PICKAXE_SKIN =
            skin("ivy_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Ivy", "Easter Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> IVY_AXE_SKIN =
            skin("ivy_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Ivy", "Easter Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> IVY_SHOVEL_SKIN =
            skin("ivy_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Ivy", "Easter Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> IVY_HOE_SKIN =
            skin("ivy_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Ivy", "Easter Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // FAST FOOD CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> COMICALLY_LARGE_FORK =
            cosmetic("comically_large_fork", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Fast Food Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> COMICALLY_LARGE_SPOON =
            cosmetic("comically_large_spoon", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Fast Food Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> FRY_PACK =
            cosmetic("fry_pack", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 3), "Fast Food Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BURGER_CAP =
            cosmetic("burger_cap", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 3), "Fast Food Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // FESTIVE CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> CHRISTMAS_LIGHTS_ARM =
            cosmetic("christmas_lights_arm", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Festive Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CANDY_CANE_STAFF =
            cosmetic("candy_cane_staff", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Festive Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> REINDEER_ANTLERS =
            cosmetic("reindeer_antlers", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.ORANGE, 5), "Festive Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SANTA_HAT =
            cosmetic("santa_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Festive Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> ELF_HAT =
            cosmetic("elf_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Festive Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> FESTIVE_CANDLE =
            cosmetic("festive_candle", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Festive Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CHRISTMAS_TREE_HAT =
            cosmetic("christmas_tree_hat", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 1), "Festive Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> FESTIVE_BELLS =
            cosmetic("festive_bells", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 3), "Festive Crate Exclusive");

    // FESTIVE — Festive tool skin set
    public static final DeferredItem<ToolSkinItem> FESTIVE_SWORD_SKIN =
            skin("festive_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Festive", "Festive Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> FESTIVE_PICKAXE_SKIN =
            skin("festive_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Festive", "Festive Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> FESTIVE_AXE_SKIN =
            skin("festive_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Festive", "Festive Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> FESTIVE_SHOVEL_SKIN =
            skin("festive_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Festive", "Festive Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> FESTIVE_HOE_SKIN =
            skin("festive_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Festive", "Festive Crate Exclusive");
    // FESTIVE — individual skins
    public static final DeferredItem<ToolSkinItem> GINGERBREAD_SHIELD_SKIN =
            skinSingle("gingerbread_shield_skin", ToolSkinType.SHIELD, CosmeticRarity.COMMON, "Gingerbread", "Festive Crate Exclusive",
                    "textures/item/tool_skins/gingerbread/shield_skin.png");

    // ════════════════════════════════════════════════════════════════
    // FUN FAIR CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> PARTY_HAT =
            cosmetic("party_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.YELLOW, 4), "Fun Fair Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // GOTHIC CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> BONE_STAFF =
            cosmetic("bone_staff", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PURPLE, 1), "Gothic Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> DEMON_HORNS =
            cosmetic("demon_horns", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Gothic Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> WRAITH_HOOD =
            cosmetic("wraith_hood", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PURPLE, 5), "Gothic Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> GOTHIC_LANTERN =
            cosmetic("gothic_lantern", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PURPLE, 1), "Gothic Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> DEMON_WINGS =
            cosmetic("demon_wings", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 3), "Gothic Crate Exclusive");

    // GOTHIC — Gothic tool skin set
    public static final DeferredItem<ToolSkinItem> GOTHIC_SWORD_SKIN =
            skin("gothic_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Gothic", "Gothic Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> GOTHIC_PICKAXE_SKIN =
            skin("gothic_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Gothic", "Gothic Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> GOTHIC_AXE_SKIN =
            skin("gothic_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Gothic", "Gothic Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> GOTHIC_SHOVEL_SKIN =
            skin("gothic_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Gothic", "Gothic Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> GOTHIC_HOE_SKIN =
            skin("gothic_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Gothic", "Gothic Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // HARVEST CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> TURKEY_HELMET =
            cosmetic("turkey_helmet", CosmeticSlot.HAT, CosmeticRarity.COMMON, false, "Harvest Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> TURKEY_TAIL =
            cosmetic("turkey_tail", CosmeticSlot.BACK, CosmeticRarity.COMMON, false, "Harvest Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CORN_STALK_STAFF =
            cosmetic("corn_stalk_staff", CosmeticSlot.HAND, CosmeticRarity.COMMON, false, "Harvest Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> MAPLE_LEAF_CROWN =
            cosmetic("maple_leaf_crown", CosmeticSlot.HAT, CosmeticRarity.COMMON, false, "Harvest Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> PILGRIM_HAT =
            cosmetic("pilgrim_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.WHITE, 6), "Harvest Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> PUMPKIN_BEANIE =
            cosmetic("pumpkin_beanie", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.YELLOW, 6), "Harvest Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> MAPLE_LEAF_WINGS =
            cosmetic("maple_leaf_wings", CosmeticSlot.BACK, CosmeticRarity.RARE, false, "Harvest Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SCARECROW_HAT =
            cosmetic("scarecrow_hat", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PURPLE, 6), "Harvest Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SUNFLOWER_UMBRELLA =
            cosmetic("sunflower_umbrella", CosmeticSlot.HAND, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.YELLOW, 4), "Harvest Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BLUNDERBUSS =
            cosmetic("blunderbuss", CosmeticSlot.HAND, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.ORANGE, 7), "Harvest Crate Exclusive");

    // HARVEST — Maple tool skin set
    public static final DeferredItem<ToolSkinItem> MAPLE_SWORD_SKIN =
            skin("maple_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Maple", "Harvest Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> MAPLE_PICKAXE_SKIN =
            skin("maple_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Maple", "Harvest Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> MAPLE_AXE_SKIN =
            skin("maple_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Maple", "Harvest Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> MAPLE_SHOVEL_SKIN =
            skin("maple_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Maple", "Harvest Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> MAPLE_HOE_SKIN =
            skin("maple_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Maple", "Harvest Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // KITCHEN CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> CHEF_HAT =
            cosmetic("chef_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.WHITE, 1), "Kitchen Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> APRON =
            cosmetic("apron", CosmeticSlot.BACK, CosmeticRarity.RARE, true, "Kitchen Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> PANCAKE_STACK =
            cosmetic("pancake_stack", CosmeticSlot.HAT, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.YELLOW, 4), "Kitchen Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SOUP_POT =
            cosmetic("soup_pot", CosmeticSlot.BACK, CosmeticRarity.LEGENDARY, true, CosmeticDefault.color(PaintColor.WHITE, 1), "Kitchen Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // LOVELY CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> LOVELY_RIBBON =
            cosmetic("lovely_ribbon", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PINK, 7), "Lovely Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> HEART_HEADBAND =
            cosmetic("heart_headband", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PINK, 7), "Lovely Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> FLOWER_BOUQUET =
            cosmetic("flower_bouquet", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PINK, 7), "Lovely Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> ANGELIC_HALO =
            cosmetic("angelic_halo", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, "Lovely Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> TEDDY_HELMET =
            cosmetic("teddy_helmet", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PINK, 7), "Lovely Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> ANGELIC_WINGS =
            cosmetic("angelic_wings", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.WHITE, 1), "Lovely Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> TEDDY_BEAR =
            cosmetic("teddy_bear", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.PINK, 2), "Lovely Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CUPIDS_BOW =
            cosmetic("cupids_bow", CosmeticSlot.BACK, CosmeticRarity.LEGENDARY, true, "Lovely Crate Exclusive");

    // LOVELY — Rosegold tool skin set
    public static final DeferredItem<ToolSkinItem> ROSEGOLD_SWORD_SKIN =
            skin("rosegold_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Rosegold", "Lovely Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> ROSEGOLD_PICKAXE_SKIN =
            skin("rosegold_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Rosegold", "Lovely Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> ROSEGOLD_AXE_SKIN =
            skin("rosegold_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Rosegold", "Lovely Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> ROSEGOLD_SHOVEL_SKIN =
            skin("rosegold_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Rosegold", "Lovely Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> ROSEGOLD_HOE_SKIN =
            skin("rosegold_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Rosegold", "Lovely Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // LUNAR CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> LUNAR_CROWN =
            cosmetic("lunar_crown", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Lunar Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> LUNAR_BANNERS =
            cosmetic("lunar_banners", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Lunar Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> LOTUS_LANTERN =
            cosmetic("lotus_lantern", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PINK, 2), "Lunar Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> LUNAR_LANTERN =
            cosmetic("lunar_lantern", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.YELLOW, 1), "Lunar Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> PELLET_DRUM =
            cosmetic("pellet_drum", CosmeticSlot.HAND, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 3), "Lunar Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> FIREWORK_BACKPACK =
            cosmetic("firework_backpack", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.RED, 3), "Lunar Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> HONGBAO_SACK =
            cosmetic("hongbao_sack", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.RED, 3), "Lunar Crate Exclusive");

    // LUNAR — Lunar tool skin set
    public static final DeferredItem<ToolSkinItem> LUNAR_SWORD_SKIN =
            skin("lunar_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Lunar", "Lunar Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> LUNAR_PICKAXE_SKIN =
            skin("lunar_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Lunar", "Lunar Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> LUNAR_AXE_SKIN =
            skin("lunar_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Lunar", "Lunar Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> LUNAR_SHOVEL_SKIN =
            skin("lunar_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Lunar", "Lunar Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> LUNAR_HOE_SKIN =
            skin("lunar_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Lunar", "Lunar Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // MEDIEVAL CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> JESTER_HAT =
            cosmetic("jester_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.GREEN, 4), "Medieval Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> KNIGHT_ARMOR =
            cosmetic("knight_armor", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.ORANGE, 5), "Medieval Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> KNIGHT_HELMET =
            cosmetic("knight_helmet", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 3), "Medieval Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> LUTE =
            cosmetic("lute", CosmeticSlot.HAND, CosmeticRarity.RARE, false, "Medieval Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> DRAGON_WINGS =
            cosmetic("dragon_wings", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.RED, 3), "Medieval Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> ROYAL_CROWN =
            cosmetic("royal_crown", CosmeticSlot.HAT, CosmeticRarity.EPIC, true, "Medieval Crate Exclusive");

    // MEDIEVAL — individual skins
    public static final DeferredItem<ToolSkinItem> KNIGHT_SHIELD_SKIN =
            skinSingle("knight_shield_skin", ToolSkinType.SHIELD, CosmeticRarity.COMMON, "Knight", "Medieval Crate Exclusive",
                    "textures/item/tool_skins/knight/shield_skin.png");

    // ════════════════════════════════════════════════════════════════
    // MINING CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> MINER_CAP =
            cosmetic("miner_cap", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.ORANGE, 2), "Mining Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> ORE_BACKPACK =
            cosmetic("ore_backpack", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.WHITE, 4), "Mining Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> DRILL =
            cosmetic("drill", CosmeticSlot.HAND, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.YELLOW, 4), "Mining Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CRYSTAL_SPIKES =
            cosmetic("crystal_spikes", CosmeticSlot.BACK, CosmeticRarity.LEGENDARY, true, "Mining Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // MUERTE CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> CATRINA_CROWN =
            cosmetic("catrina_crown", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PINK, 7), "Muerte Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SUGAR_SKULL_MASK =
            cosmetic("sugar_skull_mask", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.GREEN, 1), "Muerte Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CANDLE_SOMBRERO =
            cosmetic("candle_sombrero", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PURPLE, 1), "Muerte Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CATRIN_CLOAK =
            cosmetic("catrin_cloak", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PINK, 7), "Muerte Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CATRIN_GUITAR =
            cosmetic("catrin_guitar", CosmeticSlot.HAND, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.PINK, 7), "Muerte Crate Exclusive");

    // MUERTE — Marigold tool skin set
    public static final DeferredItem<ToolSkinItem> MARIGOLD_SWORD_SKIN =
            skin("marigold_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Marigold", "Muerte Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> MARIGOLD_PICKAXE_SKIN =
            skin("marigold_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Marigold", "Muerte Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> MARIGOLD_AXE_SKIN =
            skin("marigold_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Marigold", "Muerte Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> MARIGOLD_SHOVEL_SKIN =
            skin("marigold_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Marigold", "Muerte Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> MARIGOLD_HOE_SKIN =
            skin("marigold_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Marigold", "Muerte Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // MUSIC CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> EDM_HEADSET =
            cosmetic("edm_headset", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 2), "Music Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SAXOPHONE =
            cosmetic("saxophone", CosmeticSlot.HAND, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.YELLOW, 4), "Music Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> GUITAR =
            cosmetic("guitar", CosmeticSlot.HAND, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 1), "Music Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> TUBA =
            cosmetic("tuba", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.ORANGE, 2), "Music Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> EDM_AURA =
            cosmetic("edm_aura", CosmeticSlot.BACK, CosmeticRarity.LEGENDARY, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 2), "Music Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // PALACE CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> BAMBOO_HAT =
            cosmetic("bamboo_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Palace Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> ORNATE_FAN =
            cosmetic("ornate_fan", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, "Palace Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BLOSSOM_HAIR_PIECE =
            cosmetic("blossom_hair_piece", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, "Palace Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> ORNATE_PARASOL =
            cosmetic("ornate_parasol", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PINK, 2), "Palace Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> VEILED_HAT =
            cosmetic("veiled_hat", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PINK, 3), "Palace Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CHERRY_BLOSSOM_POT =
            cosmetic("cherry_blossom_pot", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PINK, 2), "Palace Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> DAO_BLADE =
            cosmetic("dao_blade", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.RED, 3), "Palace Crate Exclusive");

    // PALACE — Blossom tool skin set
    public static final DeferredItem<ToolSkinItem> BLOSSOM_SWORD_SKIN =
            skin("blossom_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Blossom", "Palace Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> BLOSSOM_PICKAXE_SKIN =
            skin("blossom_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Blossom", "Palace Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> BLOSSOM_AXE_SKIN =
            skin("blossom_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Blossom", "Palace Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> BLOSSOM_SHOVEL_SKIN =
            skin("blossom_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Blossom", "Palace Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> BLOSSOM_HOE_SKIN =
            skin("blossom_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Blossom", "Palace Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // PARADISE CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> LEI_NECKLACE =
            cosmetic("lei_necklace", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, "Paradise Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SNORKEL_MASK =
            cosmetic("snorkel_mask", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 3), "Paradise Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> TIKI_MASK =
            cosmetic("tiki_mask", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 1), "Paradise Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BEACH_BOOMBOX =
            cosmetic("beach_boombox", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 5), "Paradise Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> TROPICAL_HEADPIECE =
            cosmetic("tropical_headpiece", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 1), "Paradise Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SEA_SHELL =
            cosmetic("sea_shell", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.PINK, 2), "Paradise Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> FIRE_BATON =
            cosmetic("fire_baton", CosmeticSlot.HAND, CosmeticRarity.LEGENDARY, true, CosmeticDefault.color(PaintColor.ORANGE, 3), "Paradise Crate Exclusive");

    // PARADISE — Koa tool skin set
    public static final DeferredItem<ToolSkinItem> KOA_SWORD_SKIN =
            skin("koa_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Koa", "Paradise Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> KOA_PICKAXE_SKIN =
            skin("koa_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Koa", "Paradise Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> KOA_AXE_SKIN =
            skin("koa_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Koa", "Paradise Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> KOA_SHOVEL_SKIN =
            skin("koa_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Koa", "Paradise Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> KOA_HOE_SKIN =
            skin("koa_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Koa", "Paradise Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // SHAMROCK CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> LEAF_WINGS =
            cosmetic("leaf_wings", CosmeticSlot.BACK, CosmeticRarity.COMMON, false, "Shamrock Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> LEAF_CROWN =
            cosmetic("leaf_crown", CosmeticSlot.HAT, CosmeticRarity.COMMON, false, "Shamrock Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> GNOME_HAT =
            cosmetic("gnome_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 1), "Shamrock Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SHAMROCK_UMBRELLA =
            cosmetic("shamrock_umbrella", CosmeticSlot.HAND, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.GREEN, 2), "Shamrock Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SHAMROCK_HAT =
            cosmetic("shamrock_hat", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.GREEN, 1), "Shamrock Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> RAINBOW_AURA =
            cosmetic("rainbow_aura", CosmeticSlot.BACK, CosmeticRarity.EPIC, false, "Shamrock Crate Exclusive");

    // SHAMROCK — Lucky tool skin set
    public static final DeferredItem<ToolSkinItem> LUCKY_SWORD_SKIN =
            skin("lucky_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Lucky", "Shamrock Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> LUCKY_PICKAXE_SKIN =
            skin("lucky_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Lucky", "Shamrock Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> LUCKY_AXE_SKIN =
            skin("lucky_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Lucky", "Shamrock Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> LUCKY_SHOVEL_SKIN =
            skin("lucky_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Lucky", "Shamrock Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> LUCKY_HOE_SKIN =
            skin("lucky_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Lucky", "Shamrock Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // SPACE CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> ASTRONAUT_HELMET =
            cosmetic("astronaut_helmet", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.ORANGE, 3), "Space Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> ASTRONAUT_AIR_TANK =
            cosmetic("astronaut_air_tank", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.ORANGE, 3), "Space Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SUSSY_HELMET =
            cosmetic("sussy_helmet", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 3), "Space Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> STELLAR_HAT =
            cosmetic("stellar_hat", CosmeticSlot.HAT, CosmeticRarity.LEGENDARY, true, CosmeticDefault.color(PaintColor.PURPLE, 1), "Space Crate Exclusive");

    // SPACE — Energy tool skin set
    public static final DeferredItem<ToolSkinItem> ENERGY_SWORD_SKIN =
            skin("energy_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Energy", "Space Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> ENERGY_PICKAXE_SKIN =
            skin("energy_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Energy", "Space Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> ENERGY_AXE_SKIN =
            skin("energy_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Energy", "Space Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> ENERGY_SHOVEL_SKIN =
            skin("energy_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Energy", "Space Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> ENERGY_HOE_SKIN =
            skin("energy_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Energy", "Space Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // SPOOKY CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> FRANKENSTEIN_HAT =
            cosmetic("frankenstein_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 2), "Spooky Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CANDY_BUCKET =
            cosmetic("candy_bucket", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.YELLOW, 2), "Spooky Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> JACKO_HELMET =
            cosmetic("jacko_helmet", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.YELLOW, 2), "Spooky Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> EYEBALL =
            cosmetic("eyeball", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.GREEN, 1), "Spooky Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> MEAT_CLEAVER =
            cosmetic("meat_cleaver", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.GREEN, 1), "Spooky Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> MAGIC_BROOM =
            cosmetic("magic_broom", CosmeticSlot.HAND, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PURPLE, 1), "Spooky Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> PLAGUE_DOCTOR_MASK =
            cosmetic("plague_doctor_mask", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PURPLE, 1), "Spooky Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> MONSTER_SLAYER_GEAR =
            cosmetic("monster_slayer_gear", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.GREEN, 1), "Spooky Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SPIDER_LEGS =
            cosmetic("spider_legs", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.GREEN, 1), "Spooky Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> MEDUSA_HAT =
            cosmetic("medusa_hat", CosmeticSlot.HAT, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.GREEN, 1), "Spooky Crate Exclusive");

    // SPOOKY — Spooky tool skin set
    public static final DeferredItem<ToolSkinItem> SPOOKY_SWORD_SKIN =
            skin("spooky_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Spooky", "Spooky Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> SPOOKY_PICKAXE_SKIN =
            skin("spooky_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Spooky", "Spooky Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> SPOOKY_AXE_SKIN =
            skin("spooky_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Spooky", "Spooky Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> SPOOKY_SHOVEL_SKIN =
            skin("spooky_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Spooky", "Spooky Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> SPOOKY_HOE_SKIN =
            skin("spooky_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Spooky", "Spooky Crate Exclusive");
    // SPOOKY — individual skins
    public static final DeferredItem<ToolSkinItem> PUMPKIN_SHIELD_SKIN =
            skinSingle("pumpkin_shield_skin", ToolSkinType.SHIELD, CosmeticRarity.COMMON, "Pumpkin", "Spooky Crate Exclusive",
                    "textures/item/tool_skins/pumpkin/shield_skin.png");

    // ════════════════════════════════════════════════════════════════
    // SPRING CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> FLOWER_BASKET =
            cosmetic("flower_basket", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PINK, 2), "Spring Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BONNET =
            cosmetic("bonnet", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 2), "Spring Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BUTTERFLY_ANTENNAE =
            cosmetic("butterfly_antennae", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.PURPLE, 3), "Spring Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> LADYBUG_WINGS =
            cosmetic("ladybug_wings", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Spring Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BUTTERFLY_WINGS =
            cosmetic("butterfly_wings", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PURPLE, 3), "Spring Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BLOOM_AURA =
            cosmetic("bloom_aura", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.PINK, 1), "Spring Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> BLOOMING_UMBRELLA =
            cosmetic("blooming_umbrella", CosmeticSlot.HAND, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.PURPLE, 3), "Spring Crate Exclusive");

    // SPRING — Floral tool skin set
    public static final DeferredItem<ToolSkinItem> FLORAL_SWORD_SKIN =
            skin("floral_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Floral", "Spring Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> FLORAL_PICKAXE_SKIN =
            skin("floral_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Floral", "Spring Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> FLORAL_AXE_SKIN =
            skin("floral_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Floral", "Spring Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> FLORAL_SHOVEL_SKIN =
            skin("floral_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Floral", "Spring Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> FLORAL_HOE_SKIN =
            skin("floral_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Floral", "Spring Crate Exclusive");
    // SPRING — individual skins
    public static final DeferredItem<ToolSkinItem> FLOWER_SHIELD_SKIN =
            skinSingle("flower_shield_skin", ToolSkinType.SHIELD, CosmeticRarity.COMMON, "Flower", "Spring Crate Exclusive",
                    "textures/item/tool_skins/flower/shield_skin.png");

    // ════════════════════════════════════════════════════════════════
    // TOY CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> GIFT_SACK =
            cosmetic("gift_sack", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, "Toy Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SHAKO_HAT =
            cosmetic("shako_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Toy Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> TOY_WINDER =
            cosmetic("toy_winder", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.YELLOW, 6), "Toy Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> DRUM_KIT =
            cosmetic("drum_kit", CosmeticSlot.BACK, CosmeticRarity.LEGENDARY, true, CosmeticDefault.color(PaintColor.RED, 3), "Toy Crate Exclusive");

    // TOY — Toy tool skin set
    public static final DeferredItem<ToolSkinItem> TOY_SWORD_SKIN =
            skin("toy_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Toy", "Toy Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> TOY_PICKAXE_SKIN =
            skin("toy_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Toy", "Toy Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> TOY_AXE_SKIN =
            skin("toy_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Toy", "Toy Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> TOY_SHOVEL_SKIN =
            skin("toy_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Toy", "Toy Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> TOY_HOE_SKIN =
            skin("toy_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Toy", "Toy Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // WESTERN CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> WESTERN_HAT =
            cosmetic("western_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.GREEN, 1), "Western Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CACTUS_HELMET =
            cosmetic("cactus_helmet", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PINK, 2), "Western Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> CACTUS_SUIT =
            cosmetic("cactus_suit", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.PINK, 2), "Western Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // WINTER CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> WINTER_SCARF =
            cosmetic("winter_scarf", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 5), "Winter Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SKI_HAT =
            cosmetic("ski_hat", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 5), "Winter Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> MITTENS =
            cosmetic("mittens", CosmeticSlot.HAND, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 4), "Winter Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SNOW_GLOBE =
            cosmetic("snow_globe", CosmeticSlot.BACK, CosmeticRarity.RARE, true, "Winter Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SNOWMAN_HELMET =
            cosmetic("snowman_helmet", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 1), "Winter Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SNOWMAN_SUIT =
            cosmetic("snowman_suit", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 1), "Winter Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SNOW_SHOVEL =
            cosmetic("snow_shovel", CosmeticSlot.HAND, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 4), "Winter Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> SKIIS =
            cosmetic("skiis", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.LIGHT_BLUE, 5), "Winter Crate Exclusive");

    // WINTER — Glacial tool skin set
    public static final DeferredItem<ToolSkinItem> GLACIAL_SWORD_SKIN =
            skin("glacial_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Glacial", "Winter Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> GLACIAL_PICKAXE_SKIN =
            skin("glacial_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Glacial", "Winter Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> GLACIAL_AXE_SKIN =
            skin("glacial_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Glacial", "Winter Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> GLACIAL_SHOVEL_SKIN =
            skin("glacial_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Glacial", "Winter Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> GLACIAL_HOE_SKIN =
            skin("glacial_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Glacial", "Winter Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // WIZARDRY CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> WIZARD_HAT =
            cosmetic("wizard_hat", CosmeticSlot.HAT, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PURPLE, 6), "Wizardry Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> WIZARD_STAFF =
            cosmetic("wizard_staff", CosmeticSlot.HAND, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PURPLE, 2), "Wizardry Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> WITCH_CAULDRON_COSMETIC =
            cosmetic("witch_cauldron_cosmetic", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.PURPLE, 1), "Wizardry Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> WIZARD_ROBE =
            cosmetic("wizard_robe", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.PURPLE, 6), "Wizardry Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // ZODIAC CRATE — cosmetics
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CratesCosmeticItem> DRAGON_FLOAT_CLOAK =
            cosmetic("dragon_float_cloak", CosmeticSlot.BACK, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Zodiac Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> DRAGON_FLOAT_HELMET =
            cosmetic("dragon_float_helmet", CosmeticSlot.HAT, CosmeticRarity.COMMON, true, CosmeticDefault.color(PaintColor.RED, 3), "Zodiac Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> PANDA_BACKPACK =
            cosmetic("panda_backpack", CosmeticSlot.BACK, CosmeticRarity.RARE, true, CosmeticDefault.color(PaintColor.RED, 3), "Zodiac Crate Exclusive");
    public static final DeferredItem<CratesCosmeticItem> LUCKY_CAT =
            cosmetic("lucky_cat", CosmeticSlot.BACK, CosmeticRarity.EPIC, true, CosmeticDefault.color(PaintColor.RED, 3), "Zodiac Crate Exclusive");

    // ZODIAC — Jade tool skin set
    public static final DeferredItem<ToolSkinItem> JADE_SWORD_SKIN =
            skin("jade_sword_skin", ToolSkinType.SWORD, CosmeticRarity.COMMON, "Jade", "Zodiac Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> JADE_PICKAXE_SKIN =
            skin("jade_pickaxe_skin", ToolSkinType.PICKAXE, CosmeticRarity.COMMON, "Jade", "Zodiac Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> JADE_AXE_SKIN =
            skin("jade_axe_skin", ToolSkinType.AXE, CosmeticRarity.COMMON, "Jade", "Zodiac Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> JADE_SHOVEL_SKIN =
            skin("jade_shovel_skin", ToolSkinType.SHOVEL, CosmeticRarity.COMMON, "Jade", "Zodiac Crate Exclusive");
    public static final DeferredItem<ToolSkinItem> JADE_HOE_SKIN =
            skin("jade_hoe_skin", ToolSkinType.HOE, CosmeticRarity.COMMON, "Jade", "Zodiac Crate Exclusive");

    // ════════════════════════════════════════════════════════════════
    // CRATE ITEMS (one per crate type)
    // ════════════════════════════════════════════════════════════════

    public static final DeferredItem<CrateItem> AETHER_CRATE_ITEM =
            ITEMS.register("aether_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "aether_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> ANIMAL_CRATE_ITEM =
            ITEMS.register("animal_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "animal_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> AQUATIC_CRATE_ITEM =
            ITEMS.register("aquatic_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "aquatic_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> ATLANTIS_CRATE_ITEM =
            ITEMS.register("atlantis_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "atlantis_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> BATHROOM_CRATE_ITEM =
            ITEMS.register("bathroom_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "bathroom_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> BEACH_CRATE_ITEM =
            ITEMS.register("beach_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "beach_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> BUSINESS_CRATE_ITEM =
            ITEMS.register("business_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "business_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> CAMPING_CRATE_ITEM =
            ITEMS.register("camping_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "camping_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> CONSTRUCTION_CRATE_ITEM =
            ITEMS.register("construction_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "construction_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> EASTER_CRATE_ITEM =
            ITEMS.register("easter_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "easter_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> FAST_FOOD_CRATE_ITEM =
            ITEMS.register("fast_food_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "fast_food_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> FESTIVE_CRATE_ITEM =
            ITEMS.register("festive_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "festive_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> FUN_FAIR_CRATE_ITEM =
            ITEMS.register("fun_fair_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "fun_fair_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> GARDEN_CRATE_ITEM =
            ITEMS.register("garden_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "garden_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> GOTHIC_CRATE_ITEM =
            ITEMS.register("gothic_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "gothic_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> HARVEST_CRATE_ITEM =
            ITEMS.register("harvest_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "harvest_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> KITCHEN_CRATE_ITEM =
            ITEMS.register("kitchen_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "kitchen_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> LOVELY_CRATE_ITEM =
            ITEMS.register("lovely_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "lovely_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> LUNAR_CRATE_ITEM =
            ITEMS.register("lunar_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "lunar_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> MEDIEVAL_CRATE_ITEM =
            ITEMS.register("medieval_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "medieval_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> MINING_CRATE_ITEM =
            ITEMS.register("mining_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "mining_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> MUERTE_CRATE_ITEM =
            ITEMS.register("muerte_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "muerte_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> MUSIC_CRATE_ITEM =
            ITEMS.register("music_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "music_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> PALACE_CRATE_ITEM =
            ITEMS.register("palace_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "palace_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> PARADISE_CRATE_ITEM =
            ITEMS.register("paradise_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "paradise_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> SHAMROCK_CRATE_ITEM =
            ITEMS.register("shamrock_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "shamrock_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> SPACE_CRATE_ITEM =
            ITEMS.register("space_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "space_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> SPOOKY_CRATE_ITEM =
            ITEMS.register("spooky_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "spooky_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> SPRING_CRATE_ITEM =
            ITEMS.register("spring_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "spring_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> TOY_CRATE_ITEM =
            ITEMS.register("toy_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "toy_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> WESTERN_CRATE_ITEM =
            ITEMS.register("western_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "western_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> WINTER_CRATE_ITEM =
            ITEMS.register("winter_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "winter_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> WIZARDRY_CRATE_ITEM =
            ITEMS.register("wizardry_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "wizardry_crate")),
                    new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<CrateItem> ZODIAC_CRATE_ITEM =
            ITEMS.register("zodiac_crate_item", () -> new CrateItem(
                    net.meh.cosmolib.crate.CrateRegistry.get(ResourceLocation.fromNamespaceAndPath("crates", "zodiac_crate")),
                    new net.minecraft.world.item.Item.Properties()));

    // ════════════════════════════════════════════════════════════════
    // FURNITURE BLOCK ITEMS — one BlockItem per furniture block so that
    // block.asItem() returns a valid item (not AIR) for creative tab, drops, etc.
    // ════════════════════════════════════════════════════════════════

    // AETHER
    public static final DeferredItem<BlockItem> SHEEPUFF_PLUSHIE        = blockItem(CratesBlocks.SHEEPUFF_PLUSHIE);
    public static final DeferredItem<BlockItem> FLOATING_CLOUDS         = blockItem(CratesBlocks.FLOATING_CLOUDS);
    public static final DeferredItem<BlockItem> ZEUS_STATUE             = blockItem(CratesBlocks.ZEUS_STATUE);
    public static final DeferredItem<BlockItem> ETHEREAL_ARMILLARY      = blockItem(CratesBlocks.ETHEREAL_ARMILLARY);
    // ANIMAL
    public static final DeferredItem<BlockItem> CAPYBARA_PLUSHIE        = blockItem(CratesBlocks.CAPYBARA_PLUSHIE);
    public static final DeferredItem<BlockItem> CAT_PLUSHIE             = blockItem(CratesBlocks.CAT_PLUSHIE);
    public static final DeferredItem<BlockItem> DOG_PLUSHIE             = blockItem(CratesBlocks.DOG_PLUSHIE);
    public static final DeferredItem<BlockItem> FROGGY_CHAIR            = blockItem(CratesBlocks.FROGGY_CHAIR);
    public static final DeferredItem<BlockItem> GIRAFFE_PLUSHIE         = blockItem(CratesBlocks.GIRAFFE_PLUSHIE);
    public static final DeferredItem<BlockItem> MONKEY_PLUSHIE          = blockItem(CratesBlocks.MONKEY_PLUSHIE);
    public static final DeferredItem<BlockItem> CAT_CLOCK               = blockItem(CratesBlocks.CAT_CLOCK);
    public static final DeferredItem<BlockItem> ELEPHANT_INFLATABLE     = blockItem(CratesBlocks.ELEPHANT_INFLATABLE);
    // AQUATIC
    public static final DeferredItem<BlockItem> INKY                    = blockItem(CratesBlocks.INKY);
    public static final DeferredItem<BlockItem> GIANT_OYSTER            = blockItem(CratesBlocks.GIANT_OYSTER);
    public static final DeferredItem<BlockItem> FISHING_BOAT            = blockItem(CratesBlocks.FISHING_BOAT);
    public static final DeferredItem<BlockItem> FISHING_DOCK            = blockItem(CratesBlocks.FISHING_DOCK);
    public static final DeferredItem<BlockItem> BUOY                    = blockItem(CratesBlocks.BUOY);
    public static final DeferredItem<BlockItem> LARGE_JELLYFISH         = blockItem(CratesBlocks.LARGE_JELLYFISH);
    // ATLANTIS
    public static final DeferredItem<BlockItem> DEEP_CORAL_TABLE        = blockItem(CratesBlocks.DEEP_CORAL_TABLE);
    public static final DeferredItem<BlockItem> ATLANTEAN_CHAIR         = blockItem(CratesBlocks.ATLANTEAN_CHAIR);
    public static final DeferredItem<BlockItem> ATLANTEAN_TABLE         = blockItem(CratesBlocks.ATLANTEAN_TABLE);
    public static final DeferredItem<BlockItem> ATLANTEAN_LANTERN       = blockItem(CratesBlocks.ATLANTEAN_LANTERN);
    public static final DeferredItem<BlockItem> ATLANTEAN_SPOUT         = blockItem(CratesBlocks.ATLANTEAN_SPOUT);
    public static final DeferredItem<BlockItem> ATLANTEAN_PILLAR        = blockItem(CratesBlocks.ATLANTEAN_PILLAR);
    public static final DeferredItem<BlockItem> ATLANTEAN_THRONE        = blockItem(CratesBlocks.ATLANTEAN_THRONE);
    public static final DeferredItem<BlockItem> POSEIDON_STATUE         = blockItem(CratesBlocks.POSEIDON_STATUE);
    public static final DeferredItem<BlockItem> ATLANTEAN_SHRINE        = blockItem(CratesBlocks.ATLANTEAN_SHRINE);
    // BATHROOM
    public static final DeferredItem<BlockItem> TOILETRIES_RACK         = blockItem(CratesBlocks.TOILETRIES_RACK);
    public static final DeferredItem<BlockItem> BATHROOM_BIN            = blockItem(CratesBlocks.BATHROOM_BIN);
    public static final DeferredItem<BlockItem> BATHROOM_LAMP           = blockItem(CratesBlocks.BATHROOM_LAMP);
    public static final DeferredItem<BlockItem> SHOWER_HEAD             = blockItem(CratesBlocks.SHOWER_HEAD);
    public static final DeferredItem<BlockItem> BATHROOM_TOWELS         = blockItem(CratesBlocks.BATHROOM_TOWELS);
    public static final DeferredItem<BlockItem> TOILETPAPER             = blockItem(CratesBlocks.TOILETPAPER);
    public static final DeferredItem<BlockItem> BATHROOM_MIRROR         = blockItem(CratesBlocks.BATHROOM_MIRROR);
    public static final DeferredItem<BlockItem> BATHROOM_RUG            = blockItem(CratesBlocks.BATHROOM_RUG);
    public static final DeferredItem<BlockItem> TOILET                  = blockItem(CratesBlocks.TOILET);
    public static final DeferredItem<BlockItem> BATHROOM_SHELF          = blockItem(CratesBlocks.BATHROOM_SHELF);
    public static final DeferredItem<BlockItem> WASHING_MACHINE         = blockItem(CratesBlocks.WASHING_MACHINE);
    public static final DeferredItem<BlockItem> BATHROOM_SINK           = blockItem(CratesBlocks.BATHROOM_SINK);
    public static final DeferredItem<BlockItem> BATHTUB                 = blockItem(CratesBlocks.BATHTUB);
    // BEACH
    public static final DeferredItem<BlockItem> BEACH_UMBRELLA          = blockItem(CratesBlocks.BEACH_UMBRELLA);
    public static final DeferredItem<BlockItem> MOAI_STATUE             = blockItem(CratesBlocks.MOAI_STATUE);
    public static final DeferredItem<BlockItem> SANDBOX                 = blockItem(CratesBlocks.SANDBOX);
    public static final DeferredItem<BlockItem> POTTED_PALM_TREE        = blockItem(CratesBlocks.POTTED_PALM_TREE);
    public static final DeferredItem<BlockItem> VOLLEYBALL_NET          = blockItem(CratesBlocks.VOLLEYBALL_NET);
    public static final DeferredItem<BlockItem> ICE_CREAM_SIGNAGE       = blockItem(CratesBlocks.ICE_CREAM_SIGNAGE);
    public static final DeferredItem<BlockItem> SLUSHY_SIGNAGE          = blockItem(CratesBlocks.SLUSHY_SIGNAGE);
    public static final DeferredItem<BlockItem> TIKI_STATUE             = blockItem(CratesBlocks.TIKI_STATUE);
    public static final DeferredItem<BlockItem> FOOD_TRUCK              = blockItem(CratesBlocks.FOOD_TRUCK);
    // BUSINESS
    public static final DeferredItem<BlockItem> OFFICE_SUPPLIES         = blockItem(CratesBlocks.OFFICE_SUPPLIES);
    public static final DeferredItem<BlockItem> FLUORESCENT_LIGHT       = blockItem(CratesBlocks.FLUORESCENT_LIGHT);
    public static final DeferredItem<BlockItem> LAPTOP                  = blockItem(CratesBlocks.LAPTOP);
    public static final DeferredItem<BlockItem> OFFICE_CHAIR            = blockItem(CratesBlocks.OFFICE_CHAIR);
    public static final DeferredItem<BlockItem> DESK_LAMP               = blockItem(CratesBlocks.DESK_LAMP);
    public static final DeferredItem<BlockItem> OFFICE_BLINDS           = blockItem(CratesBlocks.OFFICE_BLINDS);
    public static final DeferredItem<BlockItem> OFFICE_DESK             = blockItem(CratesBlocks.OFFICE_DESK);
    public static final DeferredItem<BlockItem> FILING_CABINET          = blockItem(CratesBlocks.FILING_CABINET);
    public static final DeferredItem<BlockItem> OFFICE_CEILING_FAN      = blockItem(CratesBlocks.OFFICE_CEILING_FAN);
    public static final DeferredItem<BlockItem> MONITOR                 = blockItem(CratesBlocks.MONITOR);
    public static final DeferredItem<BlockItem> PRINTING_MACHINE        = blockItem(CratesBlocks.PRINTING_MACHINE);
    public static final DeferredItem<BlockItem> BILLBOARD               = blockItem(CratesBlocks.BILLBOARD);
    public static final DeferredItem<BlockItem> CUBICLE                 = blockItem(CratesBlocks.CUBICLE);
    public static final DeferredItem<BlockItem> REVOLVING_DOOR          = blockItem(CratesBlocks.REVOLVING_DOOR);
    // CAMPING
    public static final DeferredItem<BlockItem> CABIN_LAMP              = blockItem(CratesBlocks.CABIN_LAMP);
    public static final DeferredItem<BlockItem> POTTED_FOREST_FERN      = blockItem(CratesBlocks.POTTED_FOREST_FERN);
    public static final DeferredItem<BlockItem> CABIN_CHAIR             = blockItem(CratesBlocks.CABIN_CHAIR);
    public static final DeferredItem<BlockItem> DEER_MOUNT              = blockItem(CratesBlocks.DEER_MOUNT);
    public static final DeferredItem<BlockItem> CABIN_TABLE             = blockItem(CratesBlocks.CABIN_TABLE);
    public static final DeferredItem<BlockItem> YOUNG_CYPRUS            = blockItem(CratesBlocks.YOUNG_CYPRUS);
    public static final DeferredItem<BlockItem> CABIN_BED               = blockItem(CratesBlocks.CABIN_BED);
    public static final DeferredItem<BlockItem> WOODEN_CANOE            = blockItem(CratesBlocks.WOODEN_CANOE);
    public static final DeferredItem<BlockItem> LARGE_HAMMOCK           = blockItem(CratesBlocks.LARGE_HAMMOCK);
    public static final DeferredItem<BlockItem> CABIN_FIREPLACE         = blockItem(CratesBlocks.CABIN_FIREPLACE);
    public static final DeferredItem<BlockItem> BONFIRE                 = blockItem(CratesBlocks.BONFIRE);
    public static final DeferredItem<BlockItem> CAMPERVAN               = blockItem(CratesBlocks.CAMPERVAN);
    // CONSTRUCTION
    public static final DeferredItem<BlockItem> CONSTRUCTION_LADDER     = blockItem(CratesBlocks.CONSTRUCTION_LADDER);
    public static final DeferredItem<BlockItem> CONSTRUCTION_WHEELBARROW = blockItem(CratesBlocks.CONSTRUCTION_WHEELBARROW);
    public static final DeferredItem<BlockItem> CONSTRUCTION_TOOLS      = blockItem(CratesBlocks.CONSTRUCTION_TOOLS);
    public static final DeferredItem<BlockItem> PALLET_STACK            = blockItem(CratesBlocks.PALLET_STACK);
    public static final DeferredItem<BlockItem> I_BEAM                  = blockItem(CratesBlocks.I_BEAM);
    public static final DeferredItem<BlockItem> METAL_SCAFFOLDING       = blockItem(CratesBlocks.METAL_SCAFFOLDING);
    public static final DeferredItem<BlockItem> PORTA_POTTY             = blockItem(CratesBlocks.PORTA_POTTY);
    public static final DeferredItem<BlockItem> CEMENT_MIXER            = blockItem(CratesBlocks.CEMENT_MIXER);
    public static final DeferredItem<BlockItem> STORAGE_UNIT            = blockItem(CratesBlocks.STORAGE_UNIT);
    public static final DeferredItem<BlockItem> FORKLIFT                = blockItem(CratesBlocks.FORKLIFT);
    public static final DeferredItem<BlockItem> EXCAVATOR               = blockItem(CratesBlocks.EXCAVATOR);
    public static final DeferredItem<BlockItem> CONSTRUCTION_CRANE      = blockItem(CratesBlocks.CONSTRUCTION_CRANE);
    // EASTER
    public static final DeferredItem<BlockItem> HOPPERS_PORTRAIT        = blockItem(CratesBlocks.HOPPERS_PORTRAIT);
    public static final DeferredItem<BlockItem> EGG_NEST                = blockItem(CratesBlocks.EGG_NEST);
    public static final DeferredItem<BlockItem> SPRING_BALLOONS         = blockItem(CratesBlocks.SPRING_BALLOONS);
    public static final DeferredItem<BlockItem> MOTHER_GOOSE            = blockItem(CratesBlocks.MOTHER_GOOSE);
    public static final DeferredItem<BlockItem> FROGGY_BEAN_BAG         = blockItem(CratesBlocks.FROGGY_BEAN_BAG);
    public static final DeferredItem<BlockItem> BUNNY_INFLATABLE        = blockItem(CratesBlocks.BUNNY_INFLATABLE);
    // FAST FOOD
    public static final DeferredItem<BlockItem> CONDIMENT_CADDY         = blockItem(CratesBlocks.CONDIMENT_CADDY);
    public static final DeferredItem<BlockItem> BURGER_TRAY             = blockItem(CratesBlocks.BURGER_TRAY);
    public static final DeferredItem<BlockItem> CONE_LIGHT              = blockItem(CratesBlocks.CONE_LIGHT);
    public static final DeferredItem<BlockItem> RESTAURANT_TABLE        = blockItem(CratesBlocks.RESTAURANT_TABLE);
    public static final DeferredItem<BlockItem> HOTDOG_TRAY             = blockItem(CratesBlocks.HOTDOG_TRAY);
    public static final DeferredItem<BlockItem> DONUT_BOX               = blockItem(CratesBlocks.DONUT_BOX);
    public static final DeferredItem<BlockItem> RESTAURANT_BOOTH        = blockItem(CratesBlocks.RESTAURANT_BOOTH);
    public static final DeferredItem<BlockItem> MENU_SCREEN             = blockItem(CratesBlocks.MENU_SCREEN);
    public static final DeferredItem<BlockItem> VENDING_MACHINE         = blockItem(CratesBlocks.VENDING_MACHINE);
    public static final DeferredItem<BlockItem> BURGER_SIGNAGE          = blockItem(CratesBlocks.BURGER_SIGNAGE);
    public static final DeferredItem<BlockItem> HOTDOG_SIGNAGE          = blockItem(CratesBlocks.HOTDOG_SIGNAGE);
    public static final DeferredItem<BlockItem> DONUT_SIGNAGE           = blockItem(CratesBlocks.DONUT_SIGNAGE);
    public static final DeferredItem<BlockItem> BURGER_MASCOT_INFLATABLE = blockItem(CratesBlocks.BURGER_MASCOT_INFLATABLE);
    // FESTIVE
    public static final DeferredItem<BlockItem> FESTIVE_CUTOUT          = blockItem(CratesBlocks.FESTIVE_CUTOUT);
    public static final DeferredItem<BlockItem> SANTA_SLEIGH            = blockItem(CratesBlocks.SANTA_SLEIGH);
    public static final DeferredItem<BlockItem> CHRISTMAS_TREE          = blockItem(CratesBlocks.CHRISTMAS_TREE);
    public static final DeferredItem<BlockItem> FESTIVE_LAMPPOST        = blockItem(CratesBlocks.FESTIVE_LAMPPOST);
    public static final DeferredItem<BlockItem> GIANT_CANDY_CANE        = blockItem(CratesBlocks.GIANT_CANDY_CANE);
    // FUN FAIR
    public static final DeferredItem<BlockItem> CIRCUS_FLAG             = blockItem(CratesBlocks.CIRCUS_FLAG);
    public static final DeferredItem<BlockItem> FAIR_LIGHTS             = blockItem(CratesBlocks.FAIR_LIGHTS);
    public static final DeferredItem<BlockItem> COTTON_CANDY_TRAY       = blockItem(CratesBlocks.COTTON_CANDY_TRAY);
    public static final DeferredItem<BlockItem> CIRCUS_PODIUM           = blockItem(CratesBlocks.CIRCUS_PODIUM);
    public static final DeferredItem<BlockItem> PHOTO_STANDEE           = blockItem(CratesBlocks.PHOTO_STANDEE);
    public static final DeferredItem<BlockItem> POPCORN_BUCKET          = blockItem(CratesBlocks.POPCORN_BUCKET);
    public static final DeferredItem<BlockItem> FOOD_STALL              = blockItem(CratesBlocks.FOOD_STALL);
    public static final DeferredItem<BlockItem> SPOT_LIGHT              = blockItem(CratesBlocks.SPOT_LIGHT);
    public static final DeferredItem<BlockItem> BUMPER_CAR              = blockItem(CratesBlocks.BUMPER_CAR);
    public static final DeferredItem<BlockItem> BALLOON_BUNDLE          = blockItem(CratesBlocks.BALLOON_BUNDLE);
    public static final DeferredItem<BlockItem> HIGH_STRIKER            = blockItem(CratesBlocks.HIGH_STRIKER);
    public static final DeferredItem<BlockItem> TUBE_MAN               = blockItem(CratesBlocks.TUBE_MAN);
    public static final DeferredItem<BlockItem> CIRCUS_TENT             = blockItem(CratesBlocks.CIRCUS_TENT);
    public static final DeferredItem<BlockItem> CAROUSEL                = blockItem(CratesBlocks.CAROUSEL);
    // GARDEN
    public static final DeferredItem<BlockItem> GARDEN_BENCH            = blockItem(CratesBlocks.GARDEN_BENCH);
    public static final DeferredItem<BlockItem> GARDEN_CHAIR            = blockItem(CratesBlocks.GARDEN_CHAIR);
    public static final DeferredItem<BlockItem> GARDEN_TABLE            = blockItem(CratesBlocks.GARDEN_TABLE);
    public static final DeferredItem<BlockItem> GARDEN_TOOLS            = blockItem(CratesBlocks.GARDEN_TOOLS);
    public static final DeferredItem<BlockItem> POTTED_DELPHINIUMS      = blockItem(CratesBlocks.POTTED_DELPHINIUMS);
    public static final DeferredItem<BlockItem> TALL_HEDGE              = blockItem(CratesBlocks.TALL_HEDGE);
    public static final DeferredItem<BlockItem> YARD_GNOME              = blockItem(CratesBlocks.YARD_GNOME);
    public static final DeferredItem<BlockItem> YOUNG_TREE              = blockItem(CratesBlocks.YOUNG_TREE);
    public static final DeferredItem<BlockItem> GARDEN_LAMPPOST         = blockItem(CratesBlocks.GARDEN_LAMPPOST);
    public static final DeferredItem<BlockItem> HYDRANGEA_BUSH          = blockItem(CratesBlocks.HYDRANGEA_BUSH);
    public static final DeferredItem<BlockItem> IVY_TRELLIS             = blockItem(CratesBlocks.IVY_TRELLIS);
    public static final DeferredItem<BlockItem> PUSH_MOWER              = blockItem(CratesBlocks.PUSH_MOWER);
    public static final DeferredItem<BlockItem> GREENHOUSE              = blockItem(CratesBlocks.GREENHOUSE);
    public static final DeferredItem<BlockItem> IVY_PERGOLA             = blockItem(CratesBlocks.IVY_PERGOLA);
    public static final DeferredItem<BlockItem> GARDEN_FOUNTAIN         = blockItem(CratesBlocks.GARDEN_FOUNTAIN);
    // GOTHIC
    public static final DeferredItem<BlockItem> COFFIN                  = blockItem(CratesBlocks.COFFIN);
    public static final DeferredItem<BlockItem> GARGOYLE                = blockItem(CratesBlocks.GARGOYLE);
    public static final DeferredItem<BlockItem> GOTHIC_CHANDELIER       = blockItem(CratesBlocks.GOTHIC_CHANDELIER);
    public static final DeferredItem<BlockItem> SKELETON_HAND_CHAIR     = blockItem(CratesBlocks.SKELETON_HAND_CHAIR);
    public static final DeferredItem<BlockItem> CAGED_SKELETON          = blockItem(CratesBlocks.CAGED_SKELETON);
    public static final DeferredItem<BlockItem> GRAVEYARD_SHRINE        = blockItem(CratesBlocks.GRAVEYARD_SHRINE);
    public static final DeferredItem<BlockItem> ORGAN                   = blockItem(CratesBlocks.ORGAN);
    public static final DeferredItem<BlockItem> GOTHIC_THRONE           = blockItem(CratesBlocks.GOTHIC_THRONE);
    public static final DeferredItem<BlockItem> TIMMY                   = blockItem(CratesBlocks.TIMMY);
    // HARVEST
    public static final DeferredItem<BlockItem> AUTUMN_SCARECROW        = blockItem(CratesBlocks.AUTUMN_SCARECROW);
    public static final DeferredItem<BlockItem> FEAST_TABLE             = blockItem(CratesBlocks.FEAST_TABLE);
    public static final DeferredItem<BlockItem> HAY_WAGON               = blockItem(CratesBlocks.HAY_WAGON);
    // KITCHEN
    public static final DeferredItem<BlockItem> KITCHEN_STOOL           = blockItem(CratesBlocks.KITCHEN_STOOL);
    public static final DeferredItem<BlockItem> KITCHEN_CABINET         = blockItem(CratesBlocks.KITCHEN_CABINET);
    public static final DeferredItem<BlockItem> CUTTING_BOARD           = blockItem(CratesBlocks.CUTTING_BOARD);
    public static final DeferredItem<BlockItem> PAN                     = blockItem(CratesBlocks.PAN);
    public static final DeferredItem<BlockItem> BOWL_OF_FRUIT           = blockItem(CratesBlocks.BOWL_OF_FRUIT);
    public static final DeferredItem<BlockItem> UTENSILS_RACK           = blockItem(CratesBlocks.UTENSILS_RACK);
    public static final DeferredItem<BlockItem> OVEN_STOVE              = blockItem(CratesBlocks.OVEN_STOVE);
    public static final DeferredItem<BlockItem> MICROWAVE               = blockItem(CratesBlocks.MICROWAVE);
    public static final DeferredItem<BlockItem> KITCHEN_SINK            = blockItem(CratesBlocks.KITCHEN_SINK);
    public static final DeferredItem<BlockItem> KITCHEN_SHELF           = blockItem(CratesBlocks.KITCHEN_SHELF);
    public static final DeferredItem<BlockItem> REFRIDGERATOR           = blockItem(CratesBlocks.REFRIDGERATOR);
    public static final DeferredItem<BlockItem> KITCHEN_ISLAND          = blockItem(CratesBlocks.KITCHEN_ISLAND);
    // LOVELY
    public static final DeferredItem<BlockItem> CHERUB_STATUE           = blockItem(CratesBlocks.CHERUB_STATUE);
    public static final DeferredItem<BlockItem> LOVELY_BALLOONS         = blockItem(CratesBlocks.LOVELY_BALLOONS);
    public static final DeferredItem<BlockItem> ELEGANT_CHANDELIER      = blockItem(CratesBlocks.ELEGANT_CHANDELIER);
    public static final DeferredItem<BlockItem> ELEGANT_SWING           = blockItem(CratesBlocks.ELEGANT_SWING);
    public static final DeferredItem<BlockItem> ELEGANT_GAZEBO          = blockItem(CratesBlocks.ELEGANT_GAZEBO);
    // LUNAR
    public static final DeferredItem<BlockItem> LUNAR_SHRINE            = blockItem(CratesBlocks.LUNAR_SHRINE);
    public static final DeferredItem<BlockItem> LUNAR_BANNER            = blockItem(CratesBlocks.LUNAR_BANNER);
    public static final DeferredItem<BlockItem> LUNAR_SNACK_CART        = blockItem(CratesBlocks.LUNAR_SNACK_CART);
    public static final DeferredItem<BlockItem> FLOATING_LANTERN        = blockItem(CratesBlocks.FLOATING_LANTERN);
    public static final DeferredItem<BlockItem> LUNAR_LION_FLOAT        = blockItem(CratesBlocks.LUNAR_LION_FLOAT);
    // MEDIEVAL
    public static final DeferredItem<BlockItem> MEDIEVAL_CHAIR          = blockItem(CratesBlocks.MEDIEVAL_CHAIR);
    public static final DeferredItem<BlockItem> MEDIEVAL_TABLE          = blockItem(CratesBlocks.MEDIEVAL_TABLE);
    public static final DeferredItem<BlockItem> ROYAL_BANNER            = blockItem(CratesBlocks.ROYAL_BANNER);
    public static final DeferredItem<BlockItem> ROYAL_CURTAIN           = blockItem(CratesBlocks.ROYAL_CURTAIN);
    public static final DeferredItem<BlockItem> MEDIEVAL_CANDELABRA     = blockItem(CratesBlocks.MEDIEVAL_CANDELABRA);
    public static final DeferredItem<BlockItem> ARMOR_DISPLAY           = blockItem(CratesBlocks.ARMOR_DISPLAY);
    public static final DeferredItem<BlockItem> DUNGEON_CAGE            = blockItem(CratesBlocks.DUNGEON_CAGE);
    public static final DeferredItem<BlockItem> MEDIEVAL_CART           = blockItem(CratesBlocks.MEDIEVAL_CART);
    public static final DeferredItem<BlockItem> ROYAL_THRONE            = blockItem(CratesBlocks.ROYAL_THRONE);
    // MINING
    public static final DeferredItem<BlockItem> DETONATOR               = blockItem(CratesBlocks.DETONATOR);
    public static final DeferredItem<BlockItem> METAL_MINECART          = blockItem(CratesBlocks.METAL_MINECART);
    public static final DeferredItem<BlockItem> CAGED_LIGHT             = blockItem(CratesBlocks.CAGED_LIGHT);
    public static final DeferredItem<BlockItem> ORE_PILE                = blockItem(CratesBlocks.ORE_PILE);
    public static final DeferredItem<BlockItem> CRYSTAL_DEPOSIT         = blockItem(CratesBlocks.CRYSTAL_DEPOSIT);
    public static final DeferredItem<BlockItem> MINING_TOOLS            = blockItem(CratesBlocks.MINING_TOOLS);
    public static final DeferredItem<BlockItem> SCAFFOLDING_BEAM        = blockItem(CratesBlocks.SCAFFOLDING_BEAM);
    public static final DeferredItem<BlockItem> SCAFFOLDING_ARCHWAY     = blockItem(CratesBlocks.SCAFFOLDING_ARCHWAY);
    public static final DeferredItem<BlockItem> GEYSER                  = blockItem(CratesBlocks.GEYSER);
    public static final DeferredItem<BlockItem> LARGE_BRAZIER           = blockItem(CratesBlocks.LARGE_BRAZIER);
    public static final DeferredItem<BlockItem> GIANT_FORGE             = blockItem(CratesBlocks.GIANT_FORGE);
    public static final DeferredItem<BlockItem> DRILL_EXCAVATOR         = blockItem(CratesBlocks.DRILL_EXCAVATOR);
    // MUERTE
    public static final DeferredItem<BlockItem> POTTED_MARIGOLDS        = blockItem(CratesBlocks.POTTED_MARIGOLDS);
    public static final DeferredItem<BlockItem> PAN_DE_MUERTO           = blockItem(CratesBlocks.PAN_DE_MUERTO);
    public static final DeferredItem<BlockItem> RIBBON_WICKER_SPHERE    = blockItem(CratesBlocks.RIBBON_WICKER_SPHERE);
    public static final DeferredItem<BlockItem> MARIGOLD_FAIRYLIGHTS    = blockItem(CratesBlocks.MARIGOLD_FAIRYLIGHTS);
    public static final DeferredItem<BlockItem> MARIGOLD_ARRANGEMENT    = blockItem(CratesBlocks.MARIGOLD_ARRANGEMENT);
    public static final DeferredItem<BlockItem> MARIGOLD_ARCH           = blockItem(CratesBlocks.MARIGOLD_ARCH);
    public static final DeferredItem<BlockItem> SUGAR_SKELETON          = blockItem(CratesBlocks.SUGAR_SKELETON);
    public static final DeferredItem<BlockItem> MARIGOLD_ALTAR          = blockItem(CratesBlocks.MARIGOLD_ALTAR);
    public static final DeferredItem<BlockItem> ALEBRIJE_STATUE         = blockItem(CratesBlocks.ALEBRIJE_STATUE);
    // MUSIC
    public static final DeferredItem<BlockItem> ACOUSTIC_GUITAR         = blockItem(CratesBlocks.ACOUSTIC_GUITAR);
    public static final DeferredItem<BlockItem> BOOMBOX                 = blockItem(CratesBlocks.BOOMBOX);
    public static final DeferredItem<BlockItem> STAGE_LIGHT             = blockItem(CratesBlocks.STAGE_LIGHT);
    public static final DeferredItem<BlockItem> KEYBOARD_PIANO          = blockItem(CratesBlocks.KEYBOARD_PIANO);
    public static final DeferredItem<BlockItem> SPEAKER                 = blockItem(CratesBlocks.SPEAKER);
    public static final DeferredItem<BlockItem> DRUMSET                 = blockItem(CratesBlocks.DRUMSET);
    public static final DeferredItem<BlockItem> DJ_BOOTH                = blockItem(CratesBlocks.DJ_BOOTH);
    public static final DeferredItem<BlockItem> GRAND_PIANO             = blockItem(CratesBlocks.GRAND_PIANO);
    public static final DeferredItem<BlockItem> CONCERT_STAGE           = blockItem(CratesBlocks.CONCERT_STAGE);
    // PALACE
    public static final DeferredItem<BlockItem> LANTERN_LAKE            = blockItem(CratesBlocks.LANTERN_LAKE);
    public static final DeferredItem<BlockItem> PALACE_LANTERN          = blockItem(CratesBlocks.PALACE_LANTERN);
    public static final DeferredItem<BlockItem> STONE_LION              = blockItem(CratesBlocks.STONE_LION);
    public static final DeferredItem<BlockItem> LANTERN_LAMPPOST        = blockItem(CratesBlocks.LANTERN_LAMPPOST);
    public static final DeferredItem<BlockItem> POTTED_CHERRY_BLOSSOM   = blockItem(CratesBlocks.POTTED_CHERRY_BLOSSOM);
    public static final DeferredItem<BlockItem> HUANGSHAN_PINE          = blockItem(CratesBlocks.HUANGSHAN_PINE);
    public static final DeferredItem<BlockItem> LUNAR_ARCHWAY           = blockItem(CratesBlocks.LUNAR_ARCHWAY);
    // PARADISE
    public static final DeferredItem<BlockItem> THATCH_UMBRELLA         = blockItem(CratesBlocks.THATCH_UMBRELLA);
    public static final DeferredItem<BlockItem> SURFBOARD_RACK          = blockItem(CratesBlocks.SURFBOARD_RACK);
    public static final DeferredItem<BlockItem> TIKI_BAR                = blockItem(CratesBlocks.TIKI_BAR);
    public static final DeferredItem<BlockItem> LARGE_TIKI_TOTEM        = blockItem(CratesBlocks.LARGE_TIKI_TOTEM);
    public static final DeferredItem<BlockItem> FISHING_SHACK           = blockItem(CratesBlocks.FISHING_SHACK);
    public static final DeferredItem<BlockItem> TIKI_GAZEBO             = blockItem(CratesBlocks.TIKI_GAZEBO);
    public static final DeferredItem<BlockItem> SAILBOAT                = blockItem(CratesBlocks.SAILBOAT);
    // SHAMROCK
    public static final DeferredItem<BlockItem> CLOVER_BALLOONS         = blockItem(CratesBlocks.CLOVER_BALLOONS);
    public static final DeferredItem<BlockItem> GIANT_CLOVER            = blockItem(CratesBlocks.GIANT_CLOVER);
    public static final DeferredItem<BlockItem> POT_OF_COINS            = blockItem(CratesBlocks.POT_OF_COINS);
    public static final DeferredItem<BlockItem> GIANT_RAINBOW           = blockItem(CratesBlocks.GIANT_RAINBOW);
    public static final DeferredItem<BlockItem> FAIRY_TREE              = blockItem(CratesBlocks.FAIRY_TREE);
    // SPACE
    public static final DeferredItem<BlockItem> CONTROL_PANEL           = blockItem(CratesBlocks.CONTROL_PANEL);
    public static final DeferredItem<BlockItem> METAL_CRATE             = blockItem(CratesBlocks.METAL_CRATE);
    public static final DeferredItem<BlockItem> SOLAR_PANEL             = blockItem(CratesBlocks.SOLAR_PANEL);
    public static final DeferredItem<BlockItem> TUBE_LIGHT              = blockItem(CratesBlocks.TUBE_LIGHT);
    public static final DeferredItem<BlockItem> TELESCOPE               = blockItem(CratesBlocks.TELESCOPE);
    public static final DeferredItem<BlockItem> CRYOTANK                = blockItem(CratesBlocks.CRYOTANK);
    public static final DeferredItem<BlockItem> ROCKETSHIP              = blockItem(CratesBlocks.ROCKETSHIP);
    public static final DeferredItem<BlockItem> SPACE_BUGGY             = blockItem(CratesBlocks.SPACE_BUGGY);
    public static final DeferredItem<BlockItem> SOLAR_SYSTEM_MODEL      = blockItem(CratesBlocks.SOLAR_SYSTEM_MODEL);
    // SPOOKY
    public static final DeferredItem<BlockItem> PUMPKIN_PORTRAIT        = blockItem(CratesBlocks.PUMPKIN_PORTRAIT);
    public static final DeferredItem<BlockItem> WITCH_CAULDRON          = blockItem(CratesBlocks.WITCH_CAULDRON);
    public static final DeferredItem<BlockItem> CHARLOTTE               = blockItem(CratesBlocks.CHARLOTTE);
    public static final DeferredItem<BlockItem> HALLOWEEN_BALLOONS      = blockItem(CratesBlocks.HALLOWEEN_BALLOONS);
    public static final DeferredItem<BlockItem> SUMMONING_CIRCLE        = blockItem(CratesBlocks.SUMMONING_CIRCLE);
    public static final DeferredItem<BlockItem> FORTUNE_TELLER_CART     = blockItem(CratesBlocks.FORTUNE_TELLER_CART);
    // SPRING
    public static final DeferredItem<BlockItem> FLOWER_ARCH             = blockItem(CratesBlocks.FLOWER_ARCH);
    public static final DeferredItem<BlockItem> SPRING_SWING            = blockItem(CratesBlocks.SPRING_SWING);
    public static final DeferredItem<BlockItem> FLOWER_PINWHEEL         = blockItem(CratesBlocks.FLOWER_PINWHEEL);
    public static final DeferredItem<BlockItem> GIANT_FLOWER            = blockItem(CratesBlocks.GIANT_FLOWER);
    public static final DeferredItem<BlockItem> FLOWER_WAGON            = blockItem(CratesBlocks.FLOWER_WAGON);
    public static final DeferredItem<BlockItem> BUTTERFLY_HOUSE         = blockItem(CratesBlocks.BUTTERFLY_HOUSE);
    public static final DeferredItem<BlockItem> SPRING_CARRIAGE         = blockItem(CratesBlocks.SPRING_CARRIAGE);
    // TOY
    public static final DeferredItem<BlockItem> TRAIN_ENGINE            = blockItem(CratesBlocks.TRAIN_ENGINE);
    public static final DeferredItem<BlockItem> GINGERBREAD_HOUSE       = blockItem(CratesBlocks.GINGERBREAD_HOUSE);
    public static final DeferredItem<BlockItem> TRAIN_CART              = blockItem(CratesBlocks.TRAIN_CART);
    public static final DeferredItem<BlockItem> REINDEER_ROCKER         = blockItem(CratesBlocks.REINDEER_ROCKER);
    public static final DeferredItem<BlockItem> NUTCRACKER              = blockItem(CratesBlocks.NUTCRACKER);
    public static final DeferredItem<BlockItem> TRAIN_SET               = blockItem(CratesBlocks.TRAIN_SET);
    public static final DeferredItem<BlockItem> JINGLE_INFLATABLE       = blockItem(CratesBlocks.JINGLE_INFLATABLE);
    public static final DeferredItem<BlockItem> FESTIVE_BALLOONS        = blockItem(CratesBlocks.FESTIVE_BALLOONS);
    public static final DeferredItem<BlockItem> SANTA_CHAIR             = blockItem(CratesBlocks.SANTA_CHAIR);
    public static final DeferredItem<BlockItem> MAGIC_TRAIN             = blockItem(CratesBlocks.MAGIC_TRAIN);
    // WESTERN
    public static final DeferredItem<BlockItem> FLAT_CACTUS             = blockItem(CratesBlocks.FLAT_CACTUS);
    public static final DeferredItem<BlockItem> RUSTIC_CRATE            = blockItem(CratesBlocks.RUSTIC_CRATE);
    public static final DeferredItem<BlockItem> SALOON_CHAIR            = blockItem(CratesBlocks.SALOON_CHAIR);
    public static final DeferredItem<BlockItem> SALOON_LANTERN          = blockItem(CratesBlocks.SALOON_LANTERN);
    public static final DeferredItem<BlockItem> SALOON_TABLE            = blockItem(CratesBlocks.SALOON_TABLE);
    public static final DeferredItem<BlockItem> SALOON_SIGN             = blockItem(CratesBlocks.SALOON_SIGN);
    public static final DeferredItem<BlockItem> OIL_LAMPPOST            = blockItem(CratesBlocks.OIL_LAMPPOST);
    public static final DeferredItem<BlockItem> SALOON_BENCH            = blockItem(CratesBlocks.SALOON_BENCH);
    public static final DeferredItem<BlockItem> COVERED_WAGON           = blockItem(CratesBlocks.COVERED_WAGON);
    public static final DeferredItem<BlockItem> WATER_TOWER             = blockItem(CratesBlocks.WATER_TOWER);
    public static final DeferredItem<BlockItem> RUSTIC_WINDMILL         = blockItem(CratesBlocks.RUSTIC_WINDMILL);
    public static final DeferredItem<BlockItem> RUSTIC_WATERWHEEL       = blockItem(CratesBlocks.RUSTIC_WATERWHEEL);
    // WINTER
    public static final DeferredItem<BlockItem> FROST_TABLE             = blockItem(CratesBlocks.FROST_TABLE);
    public static final DeferredItem<BlockItem> LARGE_PINE_TREE         = blockItem(CratesBlocks.LARGE_PINE_TREE);
    public static final DeferredItem<BlockItem> AURORA                  = blockItem(CratesBlocks.AURORA);
    public static final DeferredItem<BlockItem> LARGE_IGLOO             = blockItem(CratesBlocks.LARGE_IGLOO);
    // WIZARDRY
    public static final DeferredItem<BlockItem> MAGIC_HERBS             = blockItem(CratesBlocks.MAGIC_HERBS);
    public static final DeferredItem<BlockItem> POTTED_GLOWSHROOM       = blockItem(CratesBlocks.POTTED_GLOWSHROOM);
    public static final DeferredItem<BlockItem> MAGIC_BOOK_STACK        = blockItem(CratesBlocks.MAGIC_BOOK_STACK);
    public static final DeferredItem<BlockItem> DREAM_CATCHER           = blockItem(CratesBlocks.DREAM_CATCHER);
    public static final DeferredItem<BlockItem> MAGIC_TAPESTRY          = blockItem(CratesBlocks.MAGIC_TAPESTRY);
    public static final DeferredItem<BlockItem> MAGIC_MIRROR            = blockItem(CratesBlocks.MAGIC_MIRROR);
    public static final DeferredItem<BlockItem> MAGIC_CANDLES           = blockItem(CratesBlocks.MAGIC_CANDLES);
    public static final DeferredItem<BlockItem> POTION_STATION          = blockItem(CratesBlocks.POTION_STATION);
    public static final DeferredItem<BlockItem> RUNIC_STATUE            = blockItem(CratesBlocks.RUNIC_STATUE);
    public static final DeferredItem<BlockItem> MAGIC_CAULDRON          = blockItem(CratesBlocks.MAGIC_CAULDRON);
    // ZODIAC
    public static final DeferredItem<BlockItem> KOI_POND                = blockItem(CratesBlocks.KOI_POND);
    public static final DeferredItem<BlockItem> ZODIAC_TAPESTRY         = blockItem(CratesBlocks.ZODIAC_TAPESTRY);
    public static final DeferredItem<BlockItem> CARP_STREAMERS          = blockItem(CratesBlocks.CARP_STREAMERS);
    public static final DeferredItem<BlockItem> LUNAR_HORSE_STATUE      = blockItem(CratesBlocks.LUNAR_HORSE_STATUE);
    public static final DeferredItem<BlockItem> LUCKY_CAT_INFLATABLE    = blockItem(CratesBlocks.LUCKY_CAT_INFLATABLE);
    public static final DeferredItem<BlockItem> KOI_SPIRITS             = blockItem(CratesBlocks.KOI_SPIRITS);

    private CratesItems() {}
}
