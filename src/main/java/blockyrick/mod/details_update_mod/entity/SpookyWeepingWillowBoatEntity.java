package blockyrick.mod.details_update_mod.entity;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.EntityType;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModItems;

public class SpookyWeepingWillowBoatEntity extends Boat {
	public SpookyWeepingWillowBoatEntity(EntityType<SpookyWeepingWillowBoatEntity> type, Level world) {
		super(type, world, DetailsUpdateModModItems.SPOOKY_WEEPING_WILLOW_BOAT);
	}
}