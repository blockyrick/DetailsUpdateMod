/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.core.dispenser.BoatDispenseItemBehavior;

@EventBusSubscriber
public class DetailsUpdateModModDispenseBehaviors {
	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			DispenserBlock.registerBehavior(DetailsUpdateModModItems.WINDY_CYPRESS_BOAT.get(), new BoatDispenseItemBehavior(DetailsUpdateModModEntities.WINDY_CYPRESS_BOAT.get()));
			DispenserBlock.registerBehavior(DetailsUpdateModModItems.WINDY_CYPRESS_BOAT_CHEST.get(), new BoatDispenseItemBehavior(DetailsUpdateModModEntities.WINDY_CYPRESS_BOAT_CHEST.get()));
			DispenserBlock.registerBehavior(DetailsUpdateModModItems.SPOOKY_WEEPING_WILLOW_BOAT.get(), new BoatDispenseItemBehavior(DetailsUpdateModModEntities.SPOOKY_WEEPING_WILLOW_BOAT.get()));
			DispenserBlock.registerBehavior(DetailsUpdateModModItems.SPOOKY_WEEPING_WILLOW_BOAT_CHEST.get(), new BoatDispenseItemBehavior(DetailsUpdateModModEntities.SPOOKY_WEEPING_WILLOW_BOAT_CHEST.get()));
			DispenserBlock.registerBehavior(DetailsUpdateModModItems.CORK_OAK_BOAT.get(), new BoatDispenseItemBehavior(DetailsUpdateModModEntities.CORK_OAK_BOAT.get()));
			DispenserBlock.registerBehavior(DetailsUpdateModModItems.CORK_OAK_BOAT_CHEST.get(), new BoatDispenseItemBehavior(DetailsUpdateModModEntities.CORK_OAK_BOAT_CHEST.get()));
			DispenserBlock.registerBehavior(DetailsUpdateModModItems.AZALEA_BOAT.get(), new BoatDispenseItemBehavior(DetailsUpdateModModEntities.AZALEA_BOAT.get()));
			DispenserBlock.registerBehavior(DetailsUpdateModModItems.AZALEA_BOAT_CHEST.get(), new BoatDispenseItemBehavior(DetailsUpdateModModEntities.AZALEA_BOAT_CHEST.get()));
		});
	}
}