package blockyrick.mod.details_update_mod.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.BuiltInRegistries;

public class GetItemIdProcedure {
	public static String execute(ItemStack itemstack) {
		return BuiltInRegistries.ITEM.getKey(itemstack.getItem()).toString();
	}
}