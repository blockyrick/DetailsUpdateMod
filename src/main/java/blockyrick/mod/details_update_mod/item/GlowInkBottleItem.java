package blockyrick.mod.details_update_mod.item;

import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

public class GlowInkBottleItem extends Item {
	public GlowInkBottleItem(Item.Properties properties) {
		super(properties.durability(32));
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack itemstack) {
		return ItemUseAnimation.CROSSBOW;
	}
}