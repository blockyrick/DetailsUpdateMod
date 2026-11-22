package blockyrick.mod.details_update_mod.procedures;

import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import javax.annotation.Nullable;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

@EventBusSubscriber
public class PhantomScaredProcedure {
	@SubscribeEvent
	public static void onEntityTick(EntityTickEvent.Pre event) {
		execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (DetailsUpdateModModBlocks.CARVED_PALE_PUMPKIN.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() || DetailsUpdateModModBlocks.PALE_JACK_O_LANTERN.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()
				|| DetailsUpdateModModBlocks.CARVED_PALE_PUMPKIN.get() == (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock()
				|| DetailsUpdateModModBlocks.PALE_JACK_O_LANTERN.get() == (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock()
				|| DetailsUpdateModModBlocks.CARVED_PALE_PUMPKIN.get() == (world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock()
				|| DetailsUpdateModModBlocks.PALE_JACK_O_LANTERN.get() == (world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock()
				|| DetailsUpdateModModBlocks.CARVED_PALE_PUMPKIN.get() == (world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock()
				|| DetailsUpdateModModBlocks.PALE_JACK_O_LANTERN.get() == (world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock()
				|| DetailsUpdateModModBlocks.CARVED_PALE_PUMPKIN.get() == (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock()
				|| DetailsUpdateModModBlocks.PALE_JACK_O_LANTERN.get() == (world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock()
				|| DetailsUpdateModModBlocks.CARVED_PALE_PUMPKIN.get() == (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock()
				|| DetailsUpdateModModBlocks.PALE_JACK_O_LANTERN.get() == (world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock()) {
			if (entity instanceof Phantom == true) {
				if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.NORTH) {
					entity.setDeltaMovement(new Vec3(0, 0, (-0.5)));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.SOUTH) {
					entity.setDeltaMovement(new Vec3(0, 0, 0.5));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.WEST) {
					entity.setDeltaMovement(new Vec3((-0.5), 0, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.EAST) {
					entity.setDeltaMovement(new Vec3(0.5, 0, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y - 1, z))) == Direction.NORTH) {
					entity.setDeltaMovement(new Vec3(0, 0.5, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y - 1, z))) == Direction.SOUTH) {
					entity.setDeltaMovement(new Vec3(0, 0.5, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y - 1, z))) == Direction.WEST) {
					entity.setDeltaMovement(new Vec3(0, 0.5, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y - 1, z))) == Direction.EAST) {
					entity.setDeltaMovement(new Vec3(0, 0.5, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x - 1, y, z))) == Direction.NORTH) {
					entity.setDeltaMovement(new Vec3(0, 0, (-0.5)));
				} else if ((getBlockDirection(world, BlockPos.containing(x - 1, y, z))) == Direction.SOUTH) {
					entity.setDeltaMovement(new Vec3(0, 0, 0.5));
				} else if ((getBlockDirection(world, BlockPos.containing(x - 1, y, z))) == Direction.WEST) {
					entity.setDeltaMovement(new Vec3((-0.5), 0, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x - 1, y, z))) == Direction.EAST) {
					entity.setDeltaMovement(new Vec3(0.5, 0, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x + 1, y, z))) == Direction.NORTH) {
					entity.setDeltaMovement(new Vec3(0, 0, (-0.5)));
				} else if ((getBlockDirection(world, BlockPos.containing(x + 1, y, z))) == Direction.SOUTH) {
					entity.setDeltaMovement(new Vec3(0, 0, 0.5));
				} else if ((getBlockDirection(world, BlockPos.containing(x + 1, y, z))) == Direction.WEST) {
					entity.setDeltaMovement(new Vec3((-0.5), 0, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x + 1, y, z))) == Direction.EAST) {
					entity.setDeltaMovement(new Vec3(0.5, 0, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y, z - 1))) == Direction.NORTH) {
					entity.setDeltaMovement(new Vec3(0, 0, (-0.5)));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y, z - 1))) == Direction.SOUTH) {
					entity.setDeltaMovement(new Vec3(0, 0, 0.5));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y, z - 1))) == Direction.WEST) {
					entity.setDeltaMovement(new Vec3((-0.5), 0, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y, z - 1))) == Direction.EAST) {
					entity.setDeltaMovement(new Vec3(0.5, 0, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y, z + 1))) == Direction.NORTH) {
					entity.setDeltaMovement(new Vec3(0, 0, (-0.5)));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y, z + 1))) == Direction.SOUTH) {
					entity.setDeltaMovement(new Vec3(0, 0, 0.5));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y, z + 1))) == Direction.WEST) {
					entity.setDeltaMovement(new Vec3((-0.5), 0, 0));
				} else if ((getBlockDirection(world, BlockPos.containing(x, y, z + 1))) == Direction.EAST) {
					entity.setDeltaMovement(new Vec3(0.5, 0, 0));
				}
			}
		}
	}

	private static Direction getBlockDirection(LevelAccessor world, BlockPos pos) {
		BlockState blockState = world.getBlockState(pos);
		Property<?> property = blockState.getBlock().getStateDefinition().getProperty("facing");
		if (property != null && blockState.getValue(property) instanceof Direction direction)
			return direction;
		else if (blockState.hasProperty(BlockStateProperties.AXIS))
			return Direction.fromAxisAndDirection(blockState.getValue(BlockStateProperties.AXIS), Direction.AxisDirection.POSITIVE);
		else if (blockState.hasProperty(BlockStateProperties.HORIZONTAL_AXIS))
			return Direction.fromAxisAndDirection(blockState.getValue(BlockStateProperties.HORIZONTAL_AXIS), Direction.AxisDirection.POSITIVE);
		return Direction.NORTH;
	}
}