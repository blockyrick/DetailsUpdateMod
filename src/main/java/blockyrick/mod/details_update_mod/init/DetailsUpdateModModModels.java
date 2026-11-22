/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.resources.Identifier;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.model.geom.ModelLayerLocation;

import blockyrick.mod.details_update_mod.client.model.Modelmoobloom;
import blockyrick.mod.details_update_mod.client.model.Modelcorrupted_cow;

@EventBusSubscriber(Dist.CLIENT)
public class DetailsUpdateModModModels {
	public static final ModelLayerLocation WINDY_CYPRESS_BOAT_LAYER_LOCATION = new ModelLayerLocation(Identifier.parse("details_update_mod:boat/windy_cypress_boat"), "main");
	public static final ModelLayerLocation WINDY_CYPRESS_BOAT_CHEST_LAYER_LOCATION = new ModelLayerLocation(Identifier.parse("details_update_mod:chest_boat/windy_cypress_boat_chest"), "main");
	public static final ModelLayerLocation SPOOKY_WEEPING_WILLOW_BOAT_LAYER_LOCATION = new ModelLayerLocation(Identifier.parse("details_update_mod:boat/spooky_weeping_willow_boat"), "main");
	public static final ModelLayerLocation SPOOKY_WEEPING_WILLOW_BOAT_CHEST_LAYER_LOCATION = new ModelLayerLocation(Identifier.parse("details_update_mod:chest_boat/spooky_weeping_willow_boat_chest"), "main");
	public static final ModelLayerLocation CORK_OAK_BOAT_LAYER_LOCATION = new ModelLayerLocation(Identifier.parse("details_update_mod:boat/cork_oak_boat"), "main");
	public static final ModelLayerLocation CORK_OAK_BOAT_CHEST_LAYER_LOCATION = new ModelLayerLocation(Identifier.parse("details_update_mod:chest_boat/cork_oak_boat_chest"), "main");
	public static final ModelLayerLocation AZALEA_BOAT_LAYER_LOCATION = new ModelLayerLocation(Identifier.parse("details_update_mod:boat/azalea_boat"), "main");
	public static final ModelLayerLocation AZALEA_BOAT_CHEST_LAYER_LOCATION = new ModelLayerLocation(Identifier.parse("details_update_mod:chest_boat/azalea_boat_chest"), "main");

	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modelmoobloom.LAYER_LOCATION, Modelmoobloom::createBodyLayer);
		event.registerLayerDefinition(Modelcorrupted_cow.LAYER_LOCATION, Modelcorrupted_cow::createBodyLayer);
		event.registerLayerDefinition(WINDY_CYPRESS_BOAT_LAYER_LOCATION, BoatModel::createBoatModel);
		event.registerLayerDefinition(WINDY_CYPRESS_BOAT_CHEST_LAYER_LOCATION, BoatModel::createChestBoatModel);
		event.registerLayerDefinition(SPOOKY_WEEPING_WILLOW_BOAT_LAYER_LOCATION, BoatModel::createBoatModel);
		event.registerLayerDefinition(SPOOKY_WEEPING_WILLOW_BOAT_CHEST_LAYER_LOCATION, BoatModel::createChestBoatModel);
		event.registerLayerDefinition(CORK_OAK_BOAT_LAYER_LOCATION, BoatModel::createBoatModel);
		event.registerLayerDefinition(CORK_OAK_BOAT_CHEST_LAYER_LOCATION, BoatModel::createChestBoatModel);
		event.registerLayerDefinition(AZALEA_BOAT_LAYER_LOCATION, BoatModel::createBoatModel);
		event.registerLayerDefinition(AZALEA_BOAT_CHEST_LAYER_LOCATION, BoatModel::createChestBoatModel);
	}
}