package blockyrick.mod.details_update_mod.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;

import blockyrick.mod.details_update_mod.procedures.FicusIndicaPlayerFinishesUsingItemProcedure;

public class FicusIndicaItem extends Item {
	public FicusIndicaItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(4).saturationModifier(0.3f).alwaysEdible().build()));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack usedItemstack = itemstack.copy();
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		FicusIndicaPlayerFinishesUsingItemProcedure.execute(world, entity);
		return retval;
	}
}