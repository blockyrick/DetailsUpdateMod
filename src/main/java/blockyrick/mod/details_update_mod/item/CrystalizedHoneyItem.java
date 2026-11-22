package blockyrick.mod.details_update_mod.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class CrystalizedHoneyItem extends Item {
	public CrystalizedHoneyItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(6).saturationModifier(0.5f).alwaysEdible().build()));
	}
}