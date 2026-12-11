/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponents;

@EventBusSubscriber
public class DetailsUpdateModModFuels {
	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(DetailsUpdateModModBlocks.LEAF_LITTER_COMPOST.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("details_update_mod", "fuel/leaf_litter_compost_functionality")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
	}
}