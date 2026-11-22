package blockyrick.mod.details_update_mod.procedures;

import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.item.ItemStack;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;

import javax.annotation.Nullable;

import java.util.List;

@EventBusSubscriber(value = Dist.CLIENT)
public class ChiselsTooltipProcedure {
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
		if (itemstack.is(ItemTags.create(Identifier.parse("details_update_mod:chisels"))) && Minecraft.getInstance().hasShiftDown()) {
			tooltip.add(Component.literal("\u00A77This tool can be used on: \u00A7ePolished Blocks!"));
			tooltip.add(Component.literal(""));
			tooltip.add(Component.literal("\u00A77If enchanted with \u00A7eChiseling Knowledge"));
			tooltip.add(Component.literal("\u00A77L-Control+Right-click to choose the design!"));
		} else if (itemstack.is(ItemTags.create(Identifier.parse("details_update_mod:chisels")))) {
			tooltip.add(Component.literal("\u00A77\u00A7oPress shift for more!"));
		}
	}
}