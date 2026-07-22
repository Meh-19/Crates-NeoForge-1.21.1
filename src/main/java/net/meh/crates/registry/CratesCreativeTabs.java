package net.meh.crates.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class CratesCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "crates");

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CRATES_TAB =
            CREATIVE_TABS.register("crates_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.crates"))
                    .icon(() -> CratesItems.AETHER_CRATE_ITEM.get().getDefaultInstance())
                    .displayItems((params, output) -> {
                        // Crate items
                        output.accept(CratesItems.AETHER_CRATE_ITEM.get());
                        output.accept(CratesItems.ANIMAL_CRATE_ITEM.get());
                        output.accept(CratesItems.AQUATIC_CRATE_ITEM.get());
                        output.accept(CratesItems.ATLANTIS_CRATE_ITEM.get());
                        output.accept(CratesItems.BATHROOM_CRATE_ITEM.get());
                        output.accept(CratesItems.BEACH_CRATE_ITEM.get());
                        output.accept(CratesItems.BUSINESS_CRATE_ITEM.get());
                        output.accept(CratesItems.CAMPING_CRATE_ITEM.get());
                        output.accept(CratesItems.CONSTRUCTION_CRATE_ITEM.get());
                        output.accept(CratesItems.EASTER_CRATE_ITEM.get());
                        output.accept(CratesItems.FAST_FOOD_CRATE_ITEM.get());
                        output.accept(CratesItems.FESTIVE_CRATE_ITEM.get());
                        output.accept(CratesItems.FUN_FAIR_CRATE_ITEM.get());
                        output.accept(CratesItems.GARDEN_CRATE_ITEM.get());
                        output.accept(CratesItems.GOTHIC_CRATE_ITEM.get());
                        output.accept(CratesItems.HARVEST_CRATE_ITEM.get());
                        output.accept(CratesItems.KITCHEN_CRATE_ITEM.get());
                        output.accept(CratesItems.LOVELY_CRATE_ITEM.get());
                        output.accept(CratesItems.LUNAR_CRATE_ITEM.get());
                        output.accept(CratesItems.MEDIEVAL_CRATE_ITEM.get());
                        output.accept(CratesItems.MINING_CRATE_ITEM.get());
                        output.accept(CratesItems.MUERTE_CRATE_ITEM.get());
                        output.accept(CratesItems.MUSIC_CRATE_ITEM.get());
                        output.accept(CratesItems.PALACE_CRATE_ITEM.get());
                        output.accept(CratesItems.PARADISE_CRATE_ITEM.get());
                        output.accept(CratesItems.SHAMROCK_CRATE_ITEM.get());
                        output.accept(CratesItems.SPACE_CRATE_ITEM.get());
                        output.accept(CratesItems.SPOOKY_CRATE_ITEM.get());
                        output.accept(CratesItems.SPRING_CRATE_ITEM.get());
                        output.accept(CratesItems.TOY_CRATE_ITEM.get());
                        output.accept(CratesItems.WESTERN_CRATE_ITEM.get());
                        output.accept(CratesItems.WINTER_CRATE_ITEM.get());
                        output.accept(CratesItems.WIZARDRY_CRATE_ITEM.get());
                        output.accept(CratesItems.ZODIAC_CRATE_ITEM.get());
                        // Furniture blocks — AETHER
                        output.accept(CratesBlocks.SHEEPUFF_PLUSHIE.get());
                        output.accept(CratesBlocks.FLOATING_CLOUDS.get());
                        output.accept(CratesBlocks.ZEUS_STATUE.get());
                        output.accept(CratesBlocks.ETHEREAL_ARMILLARY.get());
                        // ANIMAL
                        output.accept(CratesBlocks.CAPYBARA_PLUSHIE.get());
                        output.accept(CratesBlocks.CAT_PLUSHIE.get());
                        output.accept(CratesBlocks.DOG_PLUSHIE.get());
                        output.accept(CratesBlocks.FROGGY_CHAIR.get());
                        output.accept(CratesBlocks.GIRAFFE_PLUSHIE.get());
                        output.accept(CratesBlocks.MONKEY_PLUSHIE.get());
                        output.accept(CratesBlocks.CAT_CLOCK.get());
                        output.accept(CratesBlocks.ELEPHANT_INFLATABLE.get());
                        // AQUATIC
                        output.accept(CratesBlocks.INKY.get());
                        output.accept(CratesBlocks.GIANT_OYSTER.get());
                        output.accept(CratesBlocks.FISHING_BOAT.get());
                        output.accept(CratesBlocks.FISHING_DOCK.get());
                        output.accept(CratesBlocks.BUOY.get());
                        output.accept(CratesBlocks.LARGE_JELLYFISH.get());
                        // ATLANTIS
                        output.accept(CratesBlocks.DEEP_CORAL_TABLE.get());
                        output.accept(CratesBlocks.ATLANTEAN_CHAIR.get());
                        output.accept(CratesBlocks.ATLANTEAN_TABLE.get());
                        output.accept(CratesBlocks.ATLANTEAN_LANTERN.get());
                        output.accept(CratesBlocks.ATLANTEAN_SPOUT.get());
                        output.accept(CratesBlocks.ATLANTEAN_PILLAR.get());
                        output.accept(CratesBlocks.ATLANTEAN_THRONE.get());
                        output.accept(CratesBlocks.POSEIDON_STATUE.get());
                        output.accept(CratesBlocks.ATLANTEAN_SHRINE.get());
                        // BATHROOM
                        output.accept(CratesBlocks.TOILETRIES_RACK.get());
                        output.accept(CratesBlocks.BATHROOM_BIN.get());
                        output.accept(CratesBlocks.BATHROOM_LAMP.get());
                        output.accept(CratesBlocks.SHOWER_HEAD.get());
                        output.accept(CratesBlocks.BATHROOM_TOWELS.get());
                        output.accept(CratesBlocks.TOILETPAPER.get());
                        output.accept(CratesBlocks.BATHROOM_MIRROR.get());
                        output.accept(CratesBlocks.BATHROOM_RUG.get());
                        output.accept(CratesBlocks.TOILET.get());
                        output.accept(CratesBlocks.BATHROOM_SHELF.get());
                        output.accept(CratesBlocks.WASHING_MACHINE.get());
                        output.accept(CratesBlocks.BATHROOM_SINK.get());
                        output.accept(CratesBlocks.BATHTUB.get());
                        // BEACH
                        output.accept(CratesBlocks.BEACH_UMBRELLA.get());
                        output.accept(CratesBlocks.MOAI_STATUE.get());
                        output.accept(CratesBlocks.SANDBOX.get());
                        output.accept(CratesBlocks.POTTED_PALM_TREE.get());
                        output.accept(CratesBlocks.VOLLEYBALL_NET.get());
                        output.accept(CratesBlocks.ICE_CREAM_SIGNAGE.get());
                        output.accept(CratesBlocks.SLUSHY_SIGNAGE.get());
                        output.accept(CratesBlocks.TIKI_STATUE.get());
                        output.accept(CratesBlocks.FOOD_TRUCK.get());
                        // BUSINESS
                        output.accept(CratesBlocks.OFFICE_SUPPLIES.get());
                        output.accept(CratesBlocks.FLUORESCENT_LIGHT.get());
                        output.accept(CratesBlocks.LAPTOP.get());
                        output.accept(CratesBlocks.OFFICE_CHAIR.get());
                        output.accept(CratesBlocks.DESK_LAMP.get());
                        output.accept(CratesBlocks.OFFICE_BLINDS.get());
                        output.accept(CratesBlocks.OFFICE_DESK.get());
                        output.accept(CratesBlocks.FILING_CABINET.get());
                        output.accept(CratesBlocks.OFFICE_CEILING_FAN.get());
                        output.accept(CratesBlocks.MONITOR.get());
                        output.accept(CratesBlocks.PRINTING_MACHINE.get());
                        output.accept(CratesBlocks.BILLBOARD.get());
                        output.accept(CratesBlocks.CUBICLE.get());
                        output.accept(CratesBlocks.REVOLVING_DOOR.get());
                        // CAMPING
                        output.accept(CratesBlocks.CABIN_LAMP.get());
                        output.accept(CratesBlocks.POTTED_FOREST_FERN.get());
                        output.accept(CratesBlocks.CABIN_CHAIR.get());
                        output.accept(CratesBlocks.DEER_MOUNT.get());
                        output.accept(CratesBlocks.CABIN_TABLE.get());
                        output.accept(CratesBlocks.YOUNG_CYPRUS.get());
                        output.accept(CratesBlocks.CABIN_BED.get());
                        output.accept(CratesBlocks.WOODEN_CANOE.get());
                        output.accept(CratesBlocks.LARGE_HAMMOCK.get());
                        output.accept(CratesBlocks.CABIN_FIREPLACE.get());
                        output.accept(CratesBlocks.BONFIRE.get());
                        output.accept(CratesBlocks.CAMPERVAN.get());
                        // CONSTRUCTION
                        output.accept(CratesBlocks.CONSTRUCTION_LADDER.get());
                        output.accept(CratesBlocks.CONSTRUCTION_WHEELBARROW.get());
                        output.accept(CratesBlocks.CONSTRUCTION_TOOLS.get());
                        output.accept(CratesBlocks.PALLET_STACK.get());
                        output.accept(CratesBlocks.I_BEAM.get());
                        output.accept(CratesBlocks.METAL_SCAFFOLDING.get());
                        output.accept(CratesBlocks.PORTA_POTTY.get());
                        output.accept(CratesBlocks.CEMENT_MIXER.get());
                        output.accept(CratesBlocks.STORAGE_UNIT.get());
                        output.accept(CratesBlocks.FORKLIFT.get());
                        output.accept(CratesBlocks.EXCAVATOR.get());
                        output.accept(CratesBlocks.CONSTRUCTION_CRANE.get());
                        // EASTER
                        output.accept(CratesBlocks.HOPPERS_PORTRAIT.get());
                        output.accept(CratesBlocks.EGG_NEST.get());
                        output.accept(CratesBlocks.SPRING_BALLOONS.get());
                        output.accept(CratesBlocks.MOTHER_GOOSE.get());
                        output.accept(CratesBlocks.FROGGY_BEAN_BAG.get());
                        output.accept(CratesBlocks.BUNNY_INFLATABLE.get());
                        // FAST FOOD
                        output.accept(CratesBlocks.CONDIMENT_CADDY.get());
                        output.accept(CratesBlocks.BURGER_TRAY.get());
                        output.accept(CratesBlocks.CONE_LIGHT.get());
                        output.accept(CratesBlocks.RESTAURANT_TABLE.get());
                        output.accept(CratesBlocks.HOTDOG_TRAY.get());
                        output.accept(CratesBlocks.DONUT_BOX.get());
                        output.accept(CratesBlocks.RESTAURANT_BOOTH.get());
                        output.accept(CratesBlocks.MENU_SCREEN.get());
                        output.accept(CratesBlocks.VENDING_MACHINE.get());
                        output.accept(CratesBlocks.BURGER_SIGNAGE.get());
                        output.accept(CratesBlocks.HOTDOG_SIGNAGE.get());
                        output.accept(CratesBlocks.DONUT_SIGNAGE.get());
                        output.accept(CratesBlocks.BURGER_MASCOT_INFLATABLE.get());
                        // FESTIVE
                        output.accept(CratesBlocks.FESTIVE_CUTOUT.get());
                        output.accept(CratesBlocks.SANTA_SLEIGH.get());
                        output.accept(CratesBlocks.CHRISTMAS_TREE.get());
                        output.accept(CratesBlocks.FESTIVE_LAMPPOST.get());
                        output.accept(CratesBlocks.GIANT_CANDY_CANE.get());
                        // FUN FAIR
                        output.accept(CratesBlocks.CIRCUS_FLAG.get());
                        output.accept(CratesBlocks.FAIR_LIGHTS.get());
                        output.accept(CratesBlocks.COTTON_CANDY_TRAY.get());
                        output.accept(CratesBlocks.CIRCUS_PODIUM.get());
                        output.accept(CratesBlocks.PHOTO_STANDEE.get());
                        output.accept(CratesBlocks.POPCORN_BUCKET.get());
                        output.accept(CratesBlocks.FOOD_STALL.get());
                        output.accept(CratesBlocks.SPOT_LIGHT.get());
                        output.accept(CratesBlocks.BUMPER_CAR.get());
                        output.accept(CratesBlocks.BALLOON_BUNDLE.get());
                        output.accept(CratesBlocks.HIGH_STRIKER.get());
                        output.accept(CratesBlocks.TUBE_MAN.get());
                        output.accept(CratesBlocks.CIRCUS_TENT.get());
                        output.accept(CratesBlocks.CAROUSEL.get());
                        // GARDEN
                        output.accept(CratesBlocks.GARDEN_BENCH.get());
                        output.accept(CratesBlocks.GARDEN_CHAIR.get());
                        output.accept(CratesBlocks.GARDEN_TABLE.get());
                        output.accept(CratesBlocks.GARDEN_TOOLS.get());
                        output.accept(CratesBlocks.POTTED_DELPHINIUMS.get());
                        output.accept(CratesBlocks.TALL_HEDGE.get());
                        output.accept(CratesBlocks.YARD_GNOME.get());
                        output.accept(CratesBlocks.YOUNG_TREE.get());
                        output.accept(CratesBlocks.GARDEN_LAMPPOST.get());
                        output.accept(CratesBlocks.HYDRANGEA_BUSH.get());
                        output.accept(CratesBlocks.IVY_TRELLIS.get());
                        output.accept(CratesBlocks.PUSH_MOWER.get());
                        output.accept(CratesBlocks.GREENHOUSE.get());
                        output.accept(CratesBlocks.IVY_PERGOLA.get());
                        output.accept(CratesBlocks.GARDEN_FOUNTAIN.get());
                        // GOTHIC
                        output.accept(CratesBlocks.COFFIN.get());
                        output.accept(CratesBlocks.GARGOYLE.get());
                        output.accept(CratesBlocks.GOTHIC_CHANDELIER.get());
                        output.accept(CratesBlocks.SKELETON_HAND_CHAIR.get());
                        output.accept(CratesBlocks.CAGED_SKELETON.get());
                        output.accept(CratesBlocks.GRAVEYARD_SHRINE.get());
                        output.accept(CratesBlocks.ORGAN.get());
                        output.accept(CratesBlocks.GOTHIC_THRONE.get());
                        output.accept(CratesBlocks.TIMMY.get());
                        // HARVEST
                        output.accept(CratesBlocks.AUTUMN_SCARECROW.get());
                        output.accept(CratesBlocks.FEAST_TABLE.get());
                        output.accept(CratesBlocks.HAY_WAGON.get());
                        // KITCHEN
                        output.accept(CratesBlocks.KITCHEN_STOOL.get());
                        output.accept(CratesBlocks.KITCHEN_CABINET.get());
                        output.accept(CratesBlocks.CUTTING_BOARD.get());
                        output.accept(CratesBlocks.PAN.get());
                        output.accept(CratesBlocks.BOWL_OF_FRUIT.get());
                        output.accept(CratesBlocks.UTENSILS_RACK.get());
                        output.accept(CratesBlocks.OVEN_STOVE.get());
                        output.accept(CratesBlocks.MICROWAVE.get());
                        output.accept(CratesBlocks.KITCHEN_SINK.get());
                        output.accept(CratesBlocks.KITCHEN_SHELF.get());
                        output.accept(CratesBlocks.REFRIDGERATOR.get());
                        output.accept(CratesBlocks.KITCHEN_ISLAND.get());
                        // LOVELY
                        output.accept(CratesBlocks.CHERUB_STATUE.get());
                        output.accept(CratesBlocks.LOVELY_BALLOONS.get());
                        output.accept(CratesBlocks.ELEGANT_CHANDELIER.get());
                        output.accept(CratesBlocks.ELEGANT_SWING.get());
                        output.accept(CratesBlocks.ELEGANT_GAZEBO.get());
                        // LUNAR
                        output.accept(CratesBlocks.LUNAR_SHRINE.get());
                        output.accept(CratesBlocks.LUNAR_BANNER.get());
                        output.accept(CratesBlocks.LUNAR_SNACK_CART.get());
                        output.accept(CratesBlocks.FLOATING_LANTERN.get());
                        output.accept(CratesBlocks.LUNAR_LION_FLOAT.get());
                        // MEDIEVAL
                        output.accept(CratesBlocks.MEDIEVAL_CHAIR.get());
                        output.accept(CratesBlocks.MEDIEVAL_TABLE.get());
                        output.accept(CratesBlocks.ROYAL_BANNER.get());
                        output.accept(CratesBlocks.ROYAL_CURTAIN.get());
                        output.accept(CratesBlocks.MEDIEVAL_CANDELABRA.get());
                        output.accept(CratesBlocks.ARMOR_DISPLAY.get());
                        output.accept(CratesBlocks.DUNGEON_CAGE.get());
                        output.accept(CratesBlocks.MEDIEVAL_CART.get());
                        output.accept(CratesBlocks.ROYAL_THRONE.get());
                        // MINING
                        output.accept(CratesBlocks.DETONATOR.get());
                        output.accept(CratesBlocks.METAL_MINECART.get());
                        output.accept(CratesBlocks.CAGED_LIGHT.get());
                        output.accept(CratesBlocks.ORE_PILE.get());
                        output.accept(CratesBlocks.CRYSTAL_DEPOSIT.get());
                        output.accept(CratesBlocks.MINING_TOOLS.get());
                        output.accept(CratesBlocks.SCAFFOLDING_BEAM.get());
                        output.accept(CratesBlocks.SCAFFOLDING_ARCHWAY.get());
                        output.accept(CratesBlocks.GEYSER.get());
                        output.accept(CratesBlocks.LARGE_BRAZIER.get());
                        output.accept(CratesBlocks.GIANT_FORGE.get());
                        output.accept(CratesBlocks.DRILL_EXCAVATOR.get());
                        // MUERTE
                        output.accept(CratesBlocks.POTTED_MARIGOLDS.get());
                        output.accept(CratesBlocks.PAN_DE_MUERTO.get());
                        output.accept(CratesBlocks.RIBBON_WICKER_SPHERE.get());
                        output.accept(CratesBlocks.MARIGOLD_FAIRYLIGHTS.get());
                        output.accept(CratesBlocks.MARIGOLD_ARRANGEMENT.get());
                        output.accept(CratesBlocks.MARIGOLD_ARCH.get());
                        output.accept(CratesBlocks.SUGAR_SKELETON.get());
                        output.accept(CratesBlocks.MARIGOLD_ALTAR.get());
                        output.accept(CratesBlocks.ALEBRIJE_STATUE.get());
                        // MUSIC
                        output.accept(CratesBlocks.ACOUSTIC_GUITAR.get());
                        output.accept(CratesBlocks.BOOMBOX.get());
                        output.accept(CratesBlocks.STAGE_LIGHT.get());
                        output.accept(CratesBlocks.KEYBOARD_PIANO.get());
                        output.accept(CratesBlocks.SPEAKER.get());
                        output.accept(CratesBlocks.DRUMSET.get());
                        output.accept(CratesBlocks.DJ_BOOTH.get());
                        output.accept(CratesBlocks.GRAND_PIANO.get());
                        output.accept(CratesBlocks.CONCERT_STAGE.get());
                        // PALACE
                        output.accept(CratesBlocks.LANTERN_LAKE.get());
                        output.accept(CratesBlocks.PALACE_LANTERN.get());
                        output.accept(CratesBlocks.STONE_LION.get());
                        output.accept(CratesBlocks.LANTERN_LAMPPOST.get());
                        output.accept(CratesBlocks.POTTED_CHERRY_BLOSSOM.get());
                        output.accept(CratesBlocks.HUANGSHAN_PINE.get());
                        output.accept(CratesBlocks.LUNAR_ARCHWAY.get());
                        // PARADISE
                        output.accept(CratesBlocks.THATCH_UMBRELLA.get());
                        output.accept(CratesBlocks.SURFBOARD_RACK.get());
                        output.accept(CratesBlocks.TIKI_BAR.get());
                        output.accept(CratesBlocks.LARGE_TIKI_TOTEM.get());
                        output.accept(CratesBlocks.FISHING_SHACK.get());
                        output.accept(CratesBlocks.TIKI_GAZEBO.get());
                        output.accept(CratesBlocks.SAILBOAT.get());
                        // SHAMROCK
                        output.accept(CratesBlocks.CLOVER_BALLOONS.get());
                        output.accept(CratesBlocks.GIANT_CLOVER.get());
                        output.accept(CratesBlocks.POT_OF_COINS.get());
                        output.accept(CratesBlocks.GIANT_RAINBOW.get());
                        output.accept(CratesBlocks.FAIRY_TREE.get());
                        // SPACE
                        output.accept(CratesBlocks.CONTROL_PANEL.get());
                        output.accept(CratesBlocks.METAL_CRATE.get());
                        output.accept(CratesBlocks.SOLAR_PANEL.get());
                        output.accept(CratesBlocks.TUBE_LIGHT.get());
                        output.accept(CratesBlocks.TELESCOPE.get());
                        output.accept(CratesBlocks.CRYOTANK.get());
                        output.accept(CratesBlocks.ROCKETSHIP.get());
                        output.accept(CratesBlocks.SPACE_BUGGY.get());
                        output.accept(CratesBlocks.SOLAR_SYSTEM_MODEL.get());
                        // SPOOKY
                        output.accept(CratesBlocks.PUMPKIN_PORTRAIT.get());
                        output.accept(CratesBlocks.WITCH_CAULDRON.get());
                        output.accept(CratesBlocks.CHARLOTTE.get());
                        output.accept(CratesBlocks.HALLOWEEN_BALLOONS.get());
                        output.accept(CratesBlocks.SUMMONING_CIRCLE.get());
                        output.accept(CratesBlocks.FORTUNE_TELLER_CART.get());
                        // SPRING
                        output.accept(CratesBlocks.FLOWER_ARCH.get());
                        output.accept(CratesBlocks.SPRING_SWING.get());
                        output.accept(CratesBlocks.FLOWER_PINWHEEL.get());
                        output.accept(CratesBlocks.GIANT_FLOWER.get());
                        output.accept(CratesBlocks.FLOWER_WAGON.get());
                        output.accept(CratesBlocks.BUTTERFLY_HOUSE.get());
                        output.accept(CratesBlocks.SPRING_CARRIAGE.get());
                        // TOY
                        output.accept(CratesBlocks.TRAIN_ENGINE.get());
                        output.accept(CratesBlocks.GINGERBREAD_HOUSE.get());
                        output.accept(CratesBlocks.TRAIN_CART.get());
                        output.accept(CratesBlocks.REINDEER_ROCKER.get());
                        output.accept(CratesBlocks.NUTCRACKER.get());
                        output.accept(CratesBlocks.TRAIN_SET.get());
                        output.accept(CratesBlocks.JINGLE_INFLATABLE.get());
                        output.accept(CratesBlocks.FESTIVE_BALLOONS.get());
                        output.accept(CratesBlocks.SANTA_CHAIR.get());
                        output.accept(CratesBlocks.MAGIC_TRAIN.get());
                        // WESTERN
                        output.accept(CratesBlocks.FLAT_CACTUS.get());
                        output.accept(CratesBlocks.RUSTIC_CRATE.get());
                        output.accept(CratesBlocks.SALOON_CHAIR.get());
                        output.accept(CratesBlocks.SALOON_LANTERN.get());
                        output.accept(CratesBlocks.SALOON_TABLE.get());
                        output.accept(CratesBlocks.SALOON_SIGN.get());
                        output.accept(CratesBlocks.OIL_LAMPPOST.get());
                        output.accept(CratesBlocks.SALOON_BENCH.get());
                        output.accept(CratesBlocks.COVERED_WAGON.get());
                        output.accept(CratesBlocks.WATER_TOWER.get());
                        output.accept(CratesBlocks.RUSTIC_WINDMILL.get());
                        output.accept(CratesBlocks.RUSTIC_WATERWHEEL.get());
                        // WINTER
                        output.accept(CratesBlocks.FROST_TABLE.get());
                        output.accept(CratesBlocks.LARGE_PINE_TREE.get());
                        output.accept(CratesBlocks.AURORA.get());
                        output.accept(CratesBlocks.LARGE_IGLOO.get());
                        // WIZARDRY
                        output.accept(CratesBlocks.MAGIC_HERBS.get());
                        output.accept(CratesBlocks.POTTED_GLOWSHROOM.get());
                        output.accept(CratesBlocks.MAGIC_BOOK_STACK.get());
                        output.accept(CratesBlocks.DREAM_CATCHER.get());
                        output.accept(CratesBlocks.MAGIC_TAPESTRY.get());
                        output.accept(CratesBlocks.MAGIC_MIRROR.get());
                        output.accept(CratesBlocks.MAGIC_CANDLES.get());
                        output.accept(CratesBlocks.POTION_STATION.get());
                        output.accept(CratesBlocks.RUNIC_STATUE.get());
                        output.accept(CratesBlocks.MAGIC_CAULDRON.get());
                        // ZODIAC
                        output.accept(CratesBlocks.KOI_POND.get());
                        output.accept(CratesBlocks.ZODIAC_TAPESTRY.get());
                        output.accept(CratesBlocks.CARP_STREAMERS.get());
                        output.accept(CratesBlocks.LUNAR_HORSE_STATUE.get());
                        output.accept(CratesBlocks.LUCKY_CAT_INFLATABLE.get());
                        output.accept(CratesBlocks.KOI_SPIRITS.get());
                        // Cosmetics — AETHER
                        output.accept(CratesItems.SPARTAN_HELMET.get());
                        output.accept(CratesItems.LIGHTNING_BOLT.get());
                        output.accept(CratesItems.BLITZ_AURA.get());
                        output.accept(CratesItems.SPARTAN_ROBE.get());
                        output.accept(CratesItems.CLOUD_WINGS.get());
                        output.accept(CratesItems.LYRE.get());
                        output.accept(CratesItems.SOLAR_STAFF.get());
                        output.accept(CratesItems.BLITZ_SWORD_SKIN.get());
                        output.accept(CratesItems.BLITZ_PICKAXE_SKIN.get());
                        output.accept(CratesItems.BLITZ_AXE_SKIN.get());
                        output.accept(CratesItems.BLITZ_SHOVEL_SKIN.get());
                        output.accept(CratesItems.BLITZ_HOE_SKIN.get());
                        // ANIMAL
                        output.accept(CratesItems.MOOSE_ANTLERS.get());
                        output.accept(CratesItems.GORILLA_MASK.get());
                        output.accept(CratesItems.MASCOT_DOG_HELMET.get());
                        output.accept(CratesItems.MONKEY_BACKSWAG.get());
                        output.accept(CratesItems.GIRAFFE_HELMET.get());
                        // AQUATIC
                        output.accept(CratesItems.LIFE_RING.get());
                        output.accept(CratesItems.SHARK_TAIL.get());
                        output.accept(CratesItems.ANCHOR.get());
                        output.accept(CratesItems.JELLYFISH_HAT.get());
                        output.accept(CratesItems.FISH_HAND.get());
                        output.accept(CratesItems.DIVER_HELMET.get());
                        output.accept(CratesItems.SHARK_HAT.get());
                        output.accept(CratesItems.CRAB_CLAW.get());
                        output.accept(CratesItems.PIRATE_SWORD_SKIN.get());
                        output.accept(CratesItems.PIRATE_PICKAXE_SKIN.get());
                        output.accept(CratesItems.PIRATE_AXE_SKIN.get());
                        output.accept(CratesItems.PIRATE_SHOVEL_SKIN.get());
                        output.accept(CratesItems.PIRATE_HOE_SKIN.get());
                        output.accept(CratesItems.HARPOON_BOW_SKIN.get());
                        // ATLANTIS
                        output.accept(CratesItems.POSEIDONS_CROWN.get());
                        output.accept(CratesItems.POSEIDONS_ROBE.get());
                        output.accept(CratesItems.POSEIDONS_TRIDENT.get());
                        output.accept(CratesItems.ATLANTEAN_SWORD_SKIN.get());
                        output.accept(CratesItems.ATLANTEAN_PICKAXE_SKIN.get());
                        output.accept(CratesItems.ATLANTEAN_AXE_SKIN.get());
                        // BATHROOM
                        output.accept(CratesItems.PLUNGER.get());
                        output.accept(CratesItems.RUBBER_DUCKIE_HAT.get());
                        output.accept(CratesItems.TUB.get());
                        // BEACH
                        output.accept(CratesItems.ICE_CREAM_CONE.get());
                        output.accept(CratesItems.FROGGY_HAT.get());
                        output.accept(CratesItems.FRUIT_CROWN.get());
                        output.accept(CratesItems.SURFBOARD.get());
                        output.accept(CratesItems.FLAMINGO_FLOATY.get());
                        output.accept(CratesItems.BEACH_PACK.get());
                        output.accept(CratesItems.SHELL_SWORD_SKIN.get());
                        output.accept(CratesItems.SHELL_PICKAXE_SKIN.get());
                        output.accept(CratesItems.SHELL_AXE_SKIN.get());
                        output.accept(CratesItems.SHELL_SHOVEL_SKIN.get());
                        output.accept(CratesItems.SHELL_HOE_SKIN.get());
                        output.accept(CratesItems.TIKI_SHIELD_SKIN.get());
                        output.accept(CratesItems.SQUIRT_BOW_SKIN.get());
                        // BUSINESS
                        output.accept(CratesItems.MONEY_SACK.get());
                        // CAMPING
                        output.accept(CratesItems.FLASHLIGHT.get());
                        output.accept(CratesItems.LOG_BUNDLE.get());
                        output.accept(CratesItems.CHAINSAW.get());
                        output.accept(CratesItems.CUCKOO_CLOCK.get());
                        // CONSTRUCTION
                        output.accept(CratesItems.HARD_HAT.get());
                        output.accept(CratesItems.TREADS.get());
                        output.accept(CratesItems.CRANE.get());
                        // EASTER
                        output.accept(CratesItems.HATCHED_EGG.get());
                        output.accept(CratesItems.CARROT_CANE.get());
                        output.accept(CratesItems.HATCHED_EGG_HAT.get());
                        output.accept(CratesItems.BUNNY_BEANIE.get());
                        output.accept(CratesItems.EGG_BASKET.get());
                        output.accept(CratesItems.BUNNY_HEADBAND.get());
                        output.accept(CratesItems.IVY_SWORD_SKIN.get());
                        output.accept(CratesItems.IVY_PICKAXE_SKIN.get());
                        output.accept(CratesItems.IVY_AXE_SKIN.get());
                        output.accept(CratesItems.IVY_SHOVEL_SKIN.get());
                        output.accept(CratesItems.IVY_HOE_SKIN.get());
                        // FAST FOOD
                        output.accept(CratesItems.COMICALLY_LARGE_FORK.get());
                        output.accept(CratesItems.COMICALLY_LARGE_SPOON.get());
                        output.accept(CratesItems.FRY_PACK.get());
                        output.accept(CratesItems.BURGER_CAP.get());
                        // FESTIVE
                        output.accept(CratesItems.CHRISTMAS_LIGHTS_ARM.get());
                        output.accept(CratesItems.CANDY_CANE_STAFF.get());
                        output.accept(CratesItems.REINDEER_ANTLERS.get());
                        output.accept(CratesItems.SANTA_HAT.get());
                        output.accept(CratesItems.ELF_HAT.get());
                        output.accept(CratesItems.FESTIVE_CANDLE.get());
                        output.accept(CratesItems.CHRISTMAS_TREE_HAT.get());
                        output.accept(CratesItems.FESTIVE_BELLS.get());
                        output.accept(CratesItems.FESTIVE_SWORD_SKIN.get());
                        output.accept(CratesItems.FESTIVE_PICKAXE_SKIN.get());
                        output.accept(CratesItems.FESTIVE_AXE_SKIN.get());
                        output.accept(CratesItems.FESTIVE_SHOVEL_SKIN.get());
                        output.accept(CratesItems.FESTIVE_HOE_SKIN.get());
                        output.accept(CratesItems.GINGERBREAD_SHIELD_SKIN.get());
                        // FUN FAIR
                        output.accept(CratesItems.PARTY_HAT.get());
                        // GOTHIC
                        output.accept(CratesItems.BONE_STAFF.get());
                        output.accept(CratesItems.DEMON_HORNS.get());
                        output.accept(CratesItems.WRAITH_HOOD.get());
                        output.accept(CratesItems.GOTHIC_LANTERN.get());
                        output.accept(CratesItems.DEMON_WINGS.get());
                        output.accept(CratesItems.GOTHIC_SWORD_SKIN.get());
                        output.accept(CratesItems.GOTHIC_PICKAXE_SKIN.get());
                        output.accept(CratesItems.GOTHIC_AXE_SKIN.get());
                        output.accept(CratesItems.GOTHIC_SHOVEL_SKIN.get());
                        output.accept(CratesItems.GOTHIC_HOE_SKIN.get());
                        // HARVEST
                        output.accept(CratesItems.TURKEY_HELMET.get());
                        output.accept(CratesItems.TURKEY_TAIL.get());
                        output.accept(CratesItems.CORN_STALK_STAFF.get());
                        output.accept(CratesItems.MAPLE_LEAF_CROWN.get());
                        output.accept(CratesItems.PILGRIM_HAT.get());
                        output.accept(CratesItems.PUMPKIN_BEANIE.get());
                        output.accept(CratesItems.MAPLE_LEAF_WINGS.get());
                        output.accept(CratesItems.SCARECROW_HAT.get());
                        output.accept(CratesItems.SUNFLOWER_UMBRELLA.get());
                        output.accept(CratesItems.BLUNDERBUSS.get());
                        output.accept(CratesItems.MAPLE_SWORD_SKIN.get());
                        output.accept(CratesItems.MAPLE_PICKAXE_SKIN.get());
                        output.accept(CratesItems.MAPLE_AXE_SKIN.get());
                        output.accept(CratesItems.MAPLE_SHOVEL_SKIN.get());
                        output.accept(CratesItems.MAPLE_HOE_SKIN.get());
                        // KITCHEN
                        output.accept(CratesItems.CHEF_HAT.get());
                        output.accept(CratesItems.APRON.get());
                        output.accept(CratesItems.PANCAKE_STACK.get());
                        output.accept(CratesItems.SOUP_POT.get());
                        // LOVELY
                        output.accept(CratesItems.LOVELY_RIBBON.get());
                        output.accept(CratesItems.HEART_HEADBAND.get());
                        output.accept(CratesItems.FLOWER_BOUQUET.get());
                        output.accept(CratesItems.ANGELIC_HALO.get());
                        output.accept(CratesItems.TEDDY_HELMET.get());
                        output.accept(CratesItems.ANGELIC_WINGS.get());
                        output.accept(CratesItems.TEDDY_BEAR.get());
                        output.accept(CratesItems.CUPIDS_BOW.get());
                        output.accept(CratesItems.ROSEGOLD_SWORD_SKIN.get());
                        output.accept(CratesItems.ROSEGOLD_PICKAXE_SKIN.get());
                        output.accept(CratesItems.ROSEGOLD_AXE_SKIN.get());
                        output.accept(CratesItems.ROSEGOLD_SHOVEL_SKIN.get());
                        output.accept(CratesItems.ROSEGOLD_HOE_SKIN.get());
                        // LUNAR
                        output.accept(CratesItems.LUNAR_CROWN.get());
                        output.accept(CratesItems.LUNAR_BANNERS.get());
                        output.accept(CratesItems.LOTUS_LANTERN.get());
                        output.accept(CratesItems.LUNAR_LANTERN.get());
                        output.accept(CratesItems.PELLET_DRUM.get());
                        output.accept(CratesItems.FIREWORK_BACKPACK.get());
                        output.accept(CratesItems.HONGBAO_SACK.get());
                        output.accept(CratesItems.LUNAR_SWORD_SKIN.get());
                        output.accept(CratesItems.LUNAR_PICKAXE_SKIN.get());
                        output.accept(CratesItems.LUNAR_AXE_SKIN.get());
                        output.accept(CratesItems.LUNAR_SHOVEL_SKIN.get());
                        output.accept(CratesItems.LUNAR_HOE_SKIN.get());
                        // MEDIEVAL
                        output.accept(CratesItems.JESTER_HAT.get());
                        output.accept(CratesItems.KNIGHT_ARMOR.get());
                        output.accept(CratesItems.KNIGHT_HELMET.get());
                        output.accept(CratesItems.LUTE.get());
                        output.accept(CratesItems.DRAGON_WINGS.get());
                        output.accept(CratesItems.ROYAL_CROWN.get());
                        output.accept(CratesItems.KNIGHT_SHIELD_SKIN.get());
                        // MINING
                        output.accept(CratesItems.MINER_CAP.get());
                        output.accept(CratesItems.ORE_BACKPACK.get());
                        output.accept(CratesItems.DRILL.get());
                        output.accept(CratesItems.CRYSTAL_SPIKES.get());
                        // MUERTE
                        output.accept(CratesItems.CATRINA_CROWN.get());
                        output.accept(CratesItems.SUGAR_SKULL_MASK.get());
                        output.accept(CratesItems.CANDLE_SOMBRERO.get());
                        output.accept(CratesItems.CATRIN_CLOAK.get());
                        output.accept(CratesItems.CATRIN_GUITAR.get());
                        output.accept(CratesItems.MARIGOLD_SWORD_SKIN.get());
                        output.accept(CratesItems.MARIGOLD_PICKAXE_SKIN.get());
                        output.accept(CratesItems.MARIGOLD_AXE_SKIN.get());
                        output.accept(CratesItems.MARIGOLD_SHOVEL_SKIN.get());
                        output.accept(CratesItems.MARIGOLD_HOE_SKIN.get());
                        // MUSIC
                        output.accept(CratesItems.EDM_HEADSET.get());
                        output.accept(CratesItems.SAXOPHONE.get());
                        output.accept(CratesItems.GUITAR.get());
                        output.accept(CratesItems.TUBA.get());
                        output.accept(CratesItems.EDM_AURA.get());
                        // PALACE
                        output.accept(CratesItems.BAMBOO_HAT.get());
                        output.accept(CratesItems.ORNATE_FAN.get());
                        output.accept(CratesItems.BLOSSOM_HAIR_PIECE.get());
                        output.accept(CratesItems.ORNATE_PARASOL.get());
                        output.accept(CratesItems.VEILED_HAT.get());
                        output.accept(CratesItems.CHERRY_BLOSSOM_POT.get());
                        output.accept(CratesItems.DAO_BLADE.get());
                        output.accept(CratesItems.BLOSSOM_SWORD_SKIN.get());
                        output.accept(CratesItems.BLOSSOM_PICKAXE_SKIN.get());
                        output.accept(CratesItems.BLOSSOM_AXE_SKIN.get());
                        output.accept(CratesItems.BLOSSOM_SHOVEL_SKIN.get());
                        output.accept(CratesItems.BLOSSOM_HOE_SKIN.get());
                        // PARADISE
                        output.accept(CratesItems.LEI_NECKLACE.get());
                        output.accept(CratesItems.SNORKEL_MASK.get());
                        output.accept(CratesItems.TIKI_MASK.get());
                        output.accept(CratesItems.BEACH_BOOMBOX.get());
                        output.accept(CratesItems.TROPICAL_HEADPIECE.get());
                        output.accept(CratesItems.SEA_SHELL.get());
                        output.accept(CratesItems.FIRE_BATON.get());
                        output.accept(CratesItems.KOA_SWORD_SKIN.get());
                        output.accept(CratesItems.KOA_PICKAXE_SKIN.get());
                        output.accept(CratesItems.KOA_AXE_SKIN.get());
                        output.accept(CratesItems.KOA_SHOVEL_SKIN.get());
                        output.accept(CratesItems.KOA_HOE_SKIN.get());
                        // SHAMROCK
                        output.accept(CratesItems.LEAF_WINGS.get());
                        output.accept(CratesItems.LEAF_CROWN.get());
                        output.accept(CratesItems.GNOME_HAT.get());
                        output.accept(CratesItems.SHAMROCK_UMBRELLA.get());
                        output.accept(CratesItems.SHAMROCK_HAT.get());
                        output.accept(CratesItems.RAINBOW_AURA.get());
                        output.accept(CratesItems.LUCKY_SWORD_SKIN.get());
                        output.accept(CratesItems.LUCKY_PICKAXE_SKIN.get());
                        output.accept(CratesItems.LUCKY_AXE_SKIN.get());
                        output.accept(CratesItems.LUCKY_SHOVEL_SKIN.get());
                        output.accept(CratesItems.LUCKY_HOE_SKIN.get());
                        // SPACE
                        output.accept(CratesItems.ASTRONAUT_HELMET.get());
                        output.accept(CratesItems.ASTRONAUT_AIR_TANK.get());
                        output.accept(CratesItems.SUSSY_HELMET.get());
                        output.accept(CratesItems.STELLAR_HAT.get());
                        output.accept(CratesItems.ENERGY_SWORD_SKIN.get());
                        output.accept(CratesItems.ENERGY_PICKAXE_SKIN.get());
                        output.accept(CratesItems.ENERGY_AXE_SKIN.get());
                        output.accept(CratesItems.ENERGY_SHOVEL_SKIN.get());
                        output.accept(CratesItems.ENERGY_HOE_SKIN.get());
                        // SPOOKY
                        output.accept(CratesItems.FRANKENSTEIN_HAT.get());
                        output.accept(CratesItems.CANDY_BUCKET.get());
                        output.accept(CratesItems.JACKO_HELMET.get());
                        output.accept(CratesItems.EYEBALL.get());
                        output.accept(CratesItems.MEAT_CLEAVER.get());
                        output.accept(CratesItems.MAGIC_BROOM.get());
                        output.accept(CratesItems.PLAGUE_DOCTOR_MASK.get());
                        output.accept(CratesItems.MONSTER_SLAYER_GEAR.get());
                        output.accept(CratesItems.SPIDER_LEGS.get());
                        output.accept(CratesItems.MEDUSA_HAT.get());
                        output.accept(CratesItems.SPOOKY_SWORD_SKIN.get());
                        output.accept(CratesItems.SPOOKY_PICKAXE_SKIN.get());
                        output.accept(CratesItems.SPOOKY_AXE_SKIN.get());
                        output.accept(CratesItems.SPOOKY_SHOVEL_SKIN.get());
                        output.accept(CratesItems.SPOOKY_HOE_SKIN.get());
                        output.accept(CratesItems.PUMPKIN_SHIELD_SKIN.get());
                        // SPRING
                        output.accept(CratesItems.FLOWER_BASKET.get());
                        output.accept(CratesItems.BONNET.get());
                        output.accept(CratesItems.BUTTERFLY_ANTENNAE.get());
                        output.accept(CratesItems.LADYBUG_WINGS.get());
                        output.accept(CratesItems.BUTTERFLY_WINGS.get());
                        output.accept(CratesItems.BLOOM_AURA.get());
                        output.accept(CratesItems.BLOOMING_UMBRELLA.get());
                        output.accept(CratesItems.FLORAL_SWORD_SKIN.get());
                        output.accept(CratesItems.FLORAL_PICKAXE_SKIN.get());
                        output.accept(CratesItems.FLORAL_AXE_SKIN.get());
                        output.accept(CratesItems.FLORAL_SHOVEL_SKIN.get());
                        output.accept(CratesItems.FLORAL_HOE_SKIN.get());
                        output.accept(CratesItems.FLOWER_SHIELD_SKIN.get());
                        // TOY
                        output.accept(CratesItems.GIFT_SACK.get());
                        output.accept(CratesItems.SHAKO_HAT.get());
                        output.accept(CratesItems.TOY_WINDER.get());
                        output.accept(CratesItems.DRUM_KIT.get());
                        output.accept(CratesItems.TOY_SWORD_SKIN.get());
                        output.accept(CratesItems.TOY_PICKAXE_SKIN.get());
                        output.accept(CratesItems.TOY_AXE_SKIN.get());
                        output.accept(CratesItems.TOY_SHOVEL_SKIN.get());
                        output.accept(CratesItems.TOY_HOE_SKIN.get());
                        // WESTERN
                        output.accept(CratesItems.WESTERN_HAT.get());
                        output.accept(CratesItems.CACTUS_HELMET.get());
                        output.accept(CratesItems.CACTUS_SUIT.get());
                        // WINTER
                        output.accept(CratesItems.WINTER_SCARF.get());
                        output.accept(CratesItems.SKI_HAT.get());
                        output.accept(CratesItems.MITTENS.get());
                        output.accept(CratesItems.SNOW_GLOBE.get());
                        output.accept(CratesItems.SNOWMAN_HELMET.get());
                        output.accept(CratesItems.SNOWMAN_SUIT.get());
                        output.accept(CratesItems.SNOW_SHOVEL.get());
                        output.accept(CratesItems.SKIIS.get());
                        output.accept(CratesItems.GLACIAL_SWORD_SKIN.get());
                        output.accept(CratesItems.GLACIAL_PICKAXE_SKIN.get());
                        output.accept(CratesItems.GLACIAL_AXE_SKIN.get());
                        output.accept(CratesItems.GLACIAL_SHOVEL_SKIN.get());
                        output.accept(CratesItems.GLACIAL_HOE_SKIN.get());
                        // WIZARDRY
                        output.accept(CratesItems.WIZARD_HAT.get());
                        output.accept(CratesItems.WIZARD_STAFF.get());
                        output.accept(CratesItems.WITCH_CAULDRON_COSMETIC.get());
                        output.accept(CratesItems.WIZARD_ROBE.get());
                        // ZODIAC
                        output.accept(CratesItems.DRAGON_FLOAT_CLOAK.get());
                        output.accept(CratesItems.DRAGON_FLOAT_HELMET.get());
                        output.accept(CratesItems.PANDA_BACKPACK.get());
                        output.accept(CratesItems.LUCKY_CAT.get());
                        output.accept(CratesItems.JADE_SWORD_SKIN.get());
                        output.accept(CratesItems.JADE_PICKAXE_SKIN.get());
                        output.accept(CratesItems.JADE_AXE_SKIN.get());
                        output.accept(CratesItems.JADE_SHOVEL_SKIN.get());
                        output.accept(CratesItems.JADE_HOE_SKIN.get());
                    })
                    .build());

    private CratesCreativeTabs() {}
}
