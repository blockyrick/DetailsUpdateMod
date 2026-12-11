/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.component.Compostable;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponents;

@EventBusSubscriber
public class DetailsUpdateModModCompostables {
	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(DetailsUpdateModModBlocks.CORK_OAK_LEAVES.get().asItem(),
				(builder, _, _) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("details_update_mod", "compostable/cork_oak_leaves_composter")))));
		event.modify(DetailsUpdateModModBlocks.WINDY_CYPRESS_LEAVES.get().asItem(),
				(builder, _, _) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("details_update_mod", "compostable/windy_cypress_leaves_composter")))));
		event.modify(DetailsUpdateModModBlocks.SPOOKY_WEEPING_WILLOW_LEAVES.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COMPOSTABLE,
				new Compostable(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("details_update_mod", "compostable/spooky_weeping_willow_leaves_composter")))));
		event.modify(DetailsUpdateModModBlocks.GOLDEN_BIRCH_LEAVES.get().asItem(),
				(builder, _, _) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("details_update_mod", "compostable/golden_birch_leaves_composter")))));
		event.modify(DetailsUpdateModModBlocks.PACIFIC_BIRCH_LEAVES.get().asItem(),
				(builder, _, _) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("details_update_mod", "compostable/pacific_birch_leaves_composter")))));
		event.modify(DetailsUpdateModModBlocks.SPRING_BIRCH_LEAVES.get().asItem(),
				(builder, _, _) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("details_update_mod", "compostable/spring_birch_leaves_composter")))));
		event.modify(DetailsUpdateModModBlocks.LEAF_LITTER_COMPOST.get().asItem(),
				(builder, _, _) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("details_update_mod", "compostable/leaf_litter_compost_functionality")))));
		event.modify(DetailsUpdateModModBlocks.WET_LEAF_LITTER_COMPOST.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COMPOSTABLE,
				new Compostable(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("details_update_mod", "compostable/wet_leaf_litter_compost_functionality")))));
	}
}