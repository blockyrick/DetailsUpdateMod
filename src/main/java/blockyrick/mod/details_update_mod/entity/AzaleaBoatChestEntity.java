package blockyrick.mod.details_update_mod.entity;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.entity.EntityType;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModItems;

public class AzaleaBoatChestEntity extends ChestBoat {
	public AzaleaBoatChestEntity(EntityType<AzaleaBoatChestEntity> type, Level world) {
		super(type, world, DetailsUpdateModModItems.AZALEA_BOAT_CHEST);
	}
}