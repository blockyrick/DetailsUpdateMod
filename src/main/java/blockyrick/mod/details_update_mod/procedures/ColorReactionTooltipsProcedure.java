package blockyrick.mod.details_update_mod.procedures;

import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;

import javax.annotation.Nullable;

import java.util.List;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

@EventBusSubscriber(value = Dist.CLIENT)
public class ColorReactionTooltipsProcedure {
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
		if (itemstack.getItem() == DetailsUpdateModModBlocks.PURPLE_TINTED_BLUESHROOM_FIBERS_PLANKS.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Purple-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.PURPLE_TINTED_BLUESHROOM_FIBERS_STAIRS.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Purple-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.PURPLE_TINTED_BLUESHROOM_FIBERS_SLAB.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Purple-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.PURPLE_TINTED_BLUESHROOM_FIBERS_FENCE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Purple-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.PURPLE_TINTED_BLUESHROOM_FIBERS_FENCE_GATE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Purple-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.PURPLE_TINTED_BLUESHROOM_FIBERS_BUTTON.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Purple-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.PURPLE_TINTED_BLUESHROOM_FIBERS_PRESSURE_PLATE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Purple-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.PURPLE_TINTED_BLUESHROOM_FIBERS_TILES.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Purple-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.PURPLE_TINTED_BLUESHROOM_FIBERS_DOOR.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Purple-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.PURPLE_TINTED_BLUESHROOM_FIBERS_TRAPDOOR.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Purple-Tinted"));
		}
		if (itemstack.getItem() == DetailsUpdateModModBlocks.MAGENTA_TINTED_BLUESHROOM_FIBERS_PLANKS.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Magenta-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.MAGENTA_TINTED_BLUESHROOM_FIBERS_STAIRS.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Magenta-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.MAGENTA_TINTED_BLUESHROOM_FIBERS_SLAB.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Magenta-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.MAGENTA_TINTED_BLUESHROOM_FIBERS_FENCE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Magenta-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.MAGENTA_TINTED_BLUESHROOM_FIBERS_FENCE_GATE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Magenta-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.MAGENTA_TINTED_BLUESHROOM_FIBERS_BUTTON.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Magenta-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.MAGENTA_TINTED_BLUESHROOM_FIBERS_PRESSURE_PLATE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Magenta-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.MAGENTA_TINTED_BLUESHROOM_FIBERS_TILES.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Magenta-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.MAGENTA_TINTED_BLUESHROOM_FIBERS_DOOR.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Magenta-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.MAGENTA_TINTED_BLUESHROOM_FIBERS_TRAPDOOR.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Magenta-Tinted"));
		}
		if (itemstack.getItem() == DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_PLANKS.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Orange-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_STAIRS.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Orange-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_SLAB.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Orange-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_FENCE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Orange-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_FENCE_GATE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Orange-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_BUTTON.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Orange-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_PRESSURE_PLATE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Orange-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_TILES.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Orange-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_DOOR.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Orange-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_DOOR.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Orange-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_TRAPDOOR.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Orange-Tinted"));
		}
		if (itemstack.getItem() == DetailsUpdateModModBlocks.BROWN_TINTED_GLOWSHROOM_FIBERS_PLANKS.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Brown-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.BROWN_TINTED_GLOWSHROOM_FIBERS_STAIRS.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Brown-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.BROWN_TINTED_GLOWSHROOM_FIBERS_SLAB.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Brown-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.BROWN_TINTED_GLOWSHROOM_FIBERS_FENCE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Brown-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.BROWN_TINTED_GLOWSHROOM_FIBERS_FENCE_GATE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Brown-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.BROWN_TINTED_GLOWSHROOM_FIBERS_PRESSURE_PLATE.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Brown-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.BROWN_TINTED_GLOWSHROOM_FIBERS_BUTTON.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Brown-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.BROWN_TINTED_GLOWSHROOM_FIBERS_TILES.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Brown-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.BROWN_TINTED_GLOWSHROOM_FIBERS_DOOR.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Brown-Tinted"));
		} else if (itemstack.getItem() == DetailsUpdateModModBlocks.BROWN_TINTED_GLOWSHROOM_FIBERS_TRAP_DOOR.get().asItem()) {
			tooltip.add(Component.literal("\u00A77Brown-Tinted"));
		}
	}
}