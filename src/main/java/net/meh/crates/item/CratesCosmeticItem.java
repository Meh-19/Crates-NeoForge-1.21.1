package net.meh.crates.item;

import net.meh.cosmolib.cosmetic.CosmeticDefault;
import net.meh.cosmolib.cosmetic.CosmeticItem;
import net.meh.cosmolib.cosmetic.CosmeticRarity;
import net.meh.cosmolib.cosmetic.CosmeticSlot;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Cosmetic item subclass that adds an exclusive-tag tooltip line.
 *
 * <p>The 3-D cosmetic model ID is resolved lazily from a static map populated
 * by {@link net.meh.crates.client.CratesClientEvents} during
 * {@code ModelEvent.RegisterAdditional}.  This avoids having to pass the model
 * ResourceLocation through every item registration call.
 */
public class CratesCosmeticItem extends CosmeticItem {

    /**
     * item registry key → 3-D cosmetic model ResourceLocation.
     * Populated once during {@code ModelEvent.RegisterAdditional} on the client.
     */
    private static final Map<ResourceLocation, ResourceLocation> COSMETIC_MODEL_MAP = new HashMap<>();

    /** Called by {@link net.meh.crates.client.CratesClientEvents} for each discovered cosmetic model. */
    public static void registerCosmeticModel(ResourceLocation itemId, ResourceLocation modelId) {
        COSMETIC_MODEL_MAP.put(itemId, modelId);
    }

    @Nullable private final String exclusiveTag;

    /** Without a default appearance. */
    public CratesCosmeticItem(CosmeticSlot slot, CosmeticRarity rarity, boolean paintable,
                               @Nullable String exclusiveTag, Properties props) {
        super(slot, rarity, paintable, props);
        this.exclusiveTag = exclusiveTag;
    }

    /** With a baked-in default appearance. */
    public CratesCosmeticItem(CosmeticSlot slot, CosmeticRarity rarity, boolean paintable,
                               @Nullable CosmeticDefault defaultAppearance,
                               @Nullable String exclusiveTag, Properties props) {
        super(slot, rarity, paintable, defaultAppearance, props);
        this.exclusiveTag = exclusiveTag;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        if (exclusiveTag != null) {
            tooltip.add(Component.literal(exclusiveTag)
                    .withStyle(Style.EMPTY.withColor(0xFFAA00)));
        }
    }

    /**
     * Returns the 3-D cosmetic model ID looked up from the map populated by
     * {@link net.meh.crates.client.CratesClientEvents}.  Returns {@code null}
     * (show token) if no model was found — e.g. cosmetics that intentionally
     * have no 3-D geometry, or on the server side where the map is never filled.
     */
    @Override
    @Nullable
    public ResourceLocation getCosmeticModelId() {
        ResourceLocation itemKey = BuiltInRegistries.ITEM.getKey(this);
        return itemKey != null ? COSMETIC_MODEL_MAP.get(itemKey) : null;
    }
}
