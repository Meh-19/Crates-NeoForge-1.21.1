package net.meh.crates.block;

import net.meh.cosmolib.furniture.FurnitureOptions;
import net.meh.cosmolib.furniture.block.FurnitureDisplayBlock;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Furniture display block that injects an exclusive-tag tooltip line.
 */
public class CratesFurnitureBlock extends FurnitureDisplayBlock {

    @Nullable private final String exclusiveTag;

    public CratesFurnitureBlock(BlockBehaviour.Properties props, FurnitureOptions opts,
                                @Nullable String exclusiveTag) {
        super(props, opts);
        this.exclusiveTag = exclusiveTag;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        if (exclusiveTag != null) {
            tooltip.add(Component.literal(exclusiveTag)
                    .withStyle(Style.EMPTY.withColor(0xFFAA00)));
        }
    }
}
