package blockyrick.mod.details_update_mod.entity;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.entity.EntityType;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModItems;

public class CorkOakBoatChestEntity extends ChestBoat {
	public CorkOakBoatChestEntity(EntityType<CorkOakBoatChestEntity> type, Level world) {
		super(type, world, DetailsUpdateModModItems.CORK_OAK_BOAT_CHEST);
	}
}