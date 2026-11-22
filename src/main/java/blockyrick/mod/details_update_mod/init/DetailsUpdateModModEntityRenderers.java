/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.BoatRenderer;

import blockyrick.mod.details_update_mod.client.renderer.MoobloomRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class DetailsUpdateModModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(DetailsUpdateModModEntities.WINDY_CYPRESS_BOAT.get(), context -> new BoatRenderer(context, DetailsUpdateModModModels.WINDY_CYPRESS_BOAT_LAYER_LOCATION));
		event.registerEntityRenderer(DetailsUpdateModModEntities.WINDY_CYPRESS_BOAT_CHEST.get(), context -> new BoatRenderer(context, DetailsUpdateModModModels.WINDY_CYPRESS_BOAT_CHEST_LAYER_LOCATION));
		event.registerEntityRenderer(DetailsUpdateModModEntities.SPOOKY_WEEPING_WILLOW_BOAT.get(), context -> new BoatRenderer(context, DetailsUpdateModModModels.SPOOKY_WEEPING_WILLOW_BOAT_LAYER_LOCATION));
		event.registerEntityRenderer(DetailsUpdateModModEntities.SPOOKY_WEEPING_WILLOW_BOAT_CHEST.get(), context -> new BoatRenderer(context, DetailsUpdateModModModels.SPOOKY_WEEPING_WILLOW_BOAT_CHEST_LAYER_LOCATION));
		event.registerEntityRenderer(DetailsUpdateModModEntities.CORK_OAK_BOAT.get(), context -> new BoatRenderer(context, DetailsUpdateModModModels.CORK_OAK_BOAT_LAYER_LOCATION));
		event.registerEntityRenderer(DetailsUpdateModModEntities.CORK_OAK_BOAT_CHEST.get(), context -> new BoatRenderer(context, DetailsUpdateModModModels.CORK_OAK_BOAT_CHEST_LAYER_LOCATION));
		event.registerEntityRenderer(DetailsUpdateModModEntities.AZALEA_BOAT.get(), context -> new BoatRenderer(context, DetailsUpdateModModModels.AZALEA_BOAT_LAYER_LOCATION));
		event.registerEntityRenderer(DetailsUpdateModModEntities.AZALEA_BOAT_CHEST.get(), context -> new BoatRenderer(context, DetailsUpdateModModModels.AZALEA_BOAT_CHEST_LAYER_LOCATION));
		event.registerEntityRenderer(DetailsUpdateModModEntities.MOOBLOOM.get(), MoobloomRenderer::new);
	}
}