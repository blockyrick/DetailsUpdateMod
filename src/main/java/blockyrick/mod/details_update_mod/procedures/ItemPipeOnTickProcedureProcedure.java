package blockyrick.mod.details_update_mod.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.tags.BlockTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModParticleTypes;

public class ItemPipeOnTickProcedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double candidate = 0;
		double value = 0;
		candidate = 0;
		if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.UP && (world.getBlockState(BlockPos.containing(x, y - 1, z))).is(BlockTags.create(Identifier.parse("details_update_mod:copper/fan")))
				&& (getPropertyByName((world.getBlockState(BlockPos.containing(x, y - 1, z))), "blockstate") instanceof IntegerProperty _getip5 ? (world.getBlockState(BlockPos.containing(x, y - 1, z))).getValue(_getip5) : -1) == 1) {
			candidate = 15;
		}
		if ((getBlockDirection(world, BlockPos.containing(x, y - 1, z))) == Direction.UP && (world.getBlockState(BlockPos.containing(x, y - 1, z))).is(BlockTags.create(Identifier.parse("details_update_mod:item_pipes")))) {
			value = IsPipePushingProcedure.execute(world, x, y - 1, z);
			if (value > candidate) {
				candidate = value;
			}
		}
		if ((getBlockDirection(world, BlockPos.containing(x - 1, y, z))) == Direction.EAST && (world.getBlockState(BlockPos.containing(x - 1, y, z))).is(BlockTags.create(Identifier.parse("details_update_mod:item_pipes")))) {
			value = IsPipePushingProcedure.execute(world, x - 1, y, z) - 1;
			if (value > candidate) {
				candidate = value;
			}
		}
		if ((getBlockDirection(world, BlockPos.containing(x + 1, y, z))) == Direction.WEST && (world.getBlockState(BlockPos.containing(x + 1, y, z))).is(BlockTags.create(Identifier.parse("details_update_mod:item_pipes")))) {
			value = IsPipePushingProcedure.execute(world, x + 1, y, z) - 1;
			if (value > candidate) {
				candidate = value;
			}
		}
		if ((getBlockDirection(world, BlockPos.containing(x, y, z - 1))) == Direction.SOUTH && (world.getBlockState(BlockPos.containing(x, y, z - 1))).is(BlockTags.create(Identifier.parse("details_update_mod:item_pipes")))) {
			value = IsPipePushingProcedure.execute(world, x, y, z - 1) - 1;
			if (value > candidate) {
				candidate = value;
			}
		}
		if ((getBlockDirection(world, BlockPos.containing(x, y, z + 1))) == Direction.NORTH && (world.getBlockState(BlockPos.containing(x, y, z + 1))).is(BlockTags.create(Identifier.parse("details_update_mod:item_pipes")))) {
			value = IsPipePushingProcedure.execute(world, x, y, z + 1) - 1;
			if (value > candidate) {
				candidate = value;
			}
		}
		if ((getBlockDirection(world, BlockPos.containing(x, y + 1, z))) == Direction.DOWN && (world.getBlockState(BlockPos.containing(x, y + 1, z))).is(BlockTags.create(Identifier.parse("details_update_mod:item_pipes")))) {
			value = IsPipePushingProcedure.execute(world, x, y + 1, z) - 1;
			if (value > candidate) {
				candidate = value;
			}
		}
		{
			int _value = (int) candidate;
			BlockPos _pos = BlockPos.containing(x, y, z);
			BlockState _bs = world.getBlockState(_pos);
			if (_bs.getBlock().getStateDefinition().getProperty("push") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
				world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
		}
		if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.UP) {
			if (candidate > 0) {
				if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).is(BlockTags.create(Identifier.parse("details_update_mod:item_pipes")))) {
					PipeItemsMoveProcedureProcedure.execute(world, x, y, z);
				} else if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).is(BlockTags.create(Identifier.parse("details_update_mod:chest_like")))) {
					PipeItemsChestMoveProcedureProcedure.execute(world, x, y, z);
				} else if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).is(BlockTags.create(Identifier.parse("details_update_mod:dispenser_like_inv")))) {
					PipeItemsDispenserDropperMoveProcedureProcedure.execute(world, x, y, z);
				} else if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).is(BlockTags.create(Identifier.parse("details_update_mod:particles_pass_through")))) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("details_update_mod:pipe_air_flowing")), SoundSource.BLOCKS, (float) 0.5, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("details_update_mod:pipe_air_flowing")), SoundSource.BLOCKS, (float) 0.5, 1, false);
						}
					}
					if (world instanceof ServerLevel _level)
						_level.sendParticles((SimpleParticleType) (DetailsUpdateModModParticleTypes.DUST_PUFF_OUT_PARTICLE.get()), (x + 0.5), (y + 0.8), (z + 0.5), 4, 0.2, 0.7, 0.2, 0);
				}
			}
		} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.NORTH) {
			if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).is(BlockTags.create(Identifier.parse("details_update_mod:item_pipes")))) {
				PipeItemsMoveProcedureProcedure.execute(world, x, y, z);
			} else if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).is(BlockTags.create(Identifier.parse("details_update_mod:chest_like")))) {
				PipeItemsChestMoveProcedureProcedure.execute(world, x, y, z);
			} else if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).is(BlockTags.create(Identifier.parse("details_update_mod:dispenser_like_inv")))) {
				PipeItemsDispenserDropperMoveProcedureProcedure.execute(world, x, y, z);
			}
		} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.EAST) {
			if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).is(BlockTags.create(Identifier.parse("details_update_mod:item_pipes")))) {
				PipeItemsMoveProcedureProcedure.execute(world, x, y, z);
			} else if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).is(BlockTags.create(Identifier.parse("details_update_mod:chest_like")))) {
				PipeItemsChestMoveProcedureProcedure.execute(world, x, y, z);
			} else if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).is(BlockTags.create(Identifier.parse("details_update_mod:dispenser_like_inv")))) {
				PipeItemsDispenserDropperMoveProcedureProcedure.execute(world, x, y, z);
			}
		} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.SOUTH) {
			if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).is(BlockTags.create(Identifier.parse("details_update_mod:item_pipes")))) {
				PipeItemsMoveProcedureProcedure.execute(world, x, y, z);
			} else if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).is(BlockTags.create(Identifier.parse("details_update_mod:chest_like")))) {
				PipeItemsChestMoveProcedureProcedure.execute(world, x, y, z);
			} else if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).is(BlockTags.create(Identifier.parse("details_update_mod:dispenser_like_inv")))) {
				PipeItemsDispenserDropperMoveProcedureProcedure.execute(world, x, y, z);
			}
		} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.WEST) {
			if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).is(BlockTags.create(Identifier.parse("details_update_mod:item_pipes")))) {
				PipeItemsMoveProcedureProcedure.execute(world, x, y, z);
			} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).is(BlockTags.create(Identifier.parse("details_update_mod:chest_like")))) {
				PipeItemsChestMoveProcedureProcedure.execute(world, x, y, z);
			} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).is(BlockTags.create(Identifier.parse("details_update_mod:dispenser_like_inv")))) {
				PipeItemsDispenserDropperMoveProcedureProcedure.execute(world, x, y, z);
			}
		} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.DOWN) {
			if ((world.getBlockState(BlockPos.containing(x, y - 1, z))).is(BlockTags.create(Identifier.parse("details_update_mod:item_pipes")))) {
				PipeItemsMoveProcedureProcedure.execute(world, x, y, z);
			} else if ((world.getBlockState(BlockPos.containing(x, y - 1, z))).is(BlockTags.create(Identifier.parse("details_update_mod:chest_like")))) {
				PipeItemsChestMoveProcedureProcedure.execute(world, x, y, z);
			} else if ((world.getBlockState(BlockPos.containing(x, y - 1, z))).is(BlockTags.create(Identifier.parse("details_update_mod:dispenser_like_inv")))) {
				PipeItemsDispenserDropperMoveProcedureProcedure.execute(world, x, y, z);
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

	private static Property<?> getPropertyByName(BlockState state, String name) {
		for (Property<?> property : state.getProperties()) {
			if (property.getName().equals(name)) {
				return property;
			}
		}
		return null;
	}
}