package blockyrick.mod.details_update_mod.procedures;

import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;

import javax.annotation.Nullable;

import java.util.List;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

@EventBusSubscriber(value = Dist.CLIENT)
public class RopeBlockTooltipProcedure {
	@SubscribeEvent
	public static void onItemTooltip(ItemTooltipEvent event) {
		execute(event, event.getItemStack(), event.getToolTip());
	}

	public static void execute(ItemStack itemstack, List<Component> tooltip) {
		execute(null, itemstack, tooltip);
	}

	private static void execute(@Nullable Event event, ItemStack itemstack, List<Component> tooltip) {
		if (tooltip == null)
			return;
		if (itemstack.getItem() == DetailsUpdateModModBlocks.ROPE.get().asItem() && Minecraft.getInstance().hasShiftDown()) {
			tooltip.add(Component.literal("\u00A7f\u00A7oBlock properties:"));
			tooltip.add(Component.literal("\u00A77Can be placed in all directions."));
			tooltip.add(Component.literal(""));
			tooltip.add(Component.literal("\u00A7f\u00A7oVertical Position properties:"));
			tooltip.add(Component.literal("\u00A77Unrolls automatically when:\u00A7e 5 items in main hand"));
			tooltip.add(Component.literal("\u00A77and when there is space in the \u00A7e 5 blocks below."));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.ROPE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77\u00A7oPress shift for more!"));
		}
	}
}