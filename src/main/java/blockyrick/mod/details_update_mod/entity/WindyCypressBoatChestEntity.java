package blockyrick.mod.details_update_mod.entity;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.entity.EntityType;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModItems;

public class WindyCypressBoatChestEntity extends ChestBoat {
	public WindyCypressBoatChestEntity(EntityType<WindyCypressBoatChestEntity> type, Level world) {
		super(type, world, DetailsUpdateModModItems.WINDY_CYPRESS_BOAT_CHEST);
	}
}