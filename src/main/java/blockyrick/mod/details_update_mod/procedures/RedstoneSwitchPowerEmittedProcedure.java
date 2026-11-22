package blockyrick.mod.details_update_mod.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

public class RedstoneSwitchPowerEmittedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double local_activator = 0;
		double left = 0;
		double right = 0;
		boolean check_is_active = false;
		if ((getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z))), "facing") instanceof EnumProperty _getep1 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep1).toString() : "").equals("north")) {
			left = world instanceof Level _lvl_getRedPow ? _lvl_getRedPow.getSignal(BlockPos.containing(x - 1, y, z), Direction.WEST) : 0;
			right = world instanceof Level _lvl_getRedPow ? _lvl_getRedPow.getSignal(BlockPos.containing(x + 1, y, z), Direction.EAST) : 0;
		} else if ((getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z))), "facing") instanceof EnumProperty _getep5 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep5).toString() : "").equals("south")) {
			left = world instanceof Level _lvl_getRedPow ? _lvl_getRedPow.getSignal(BlockPos.containing(x + 1, y, z), Direction.EAST) : 0;
			right = world instanceof Level _lvl_getRedPow ? _lvl_getRedPow.getSignal(BlockPos.containing(x - 1, y, z), Direction.WEST) : 0;
		} else if ((getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z))), "facing") instanceof EnumProperty _getep9 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep9).toString() : "").equals("east")) {
			left = world instanceof Level _lvl_getRedPow ? _lvl_getRedPow.getSignal(BlockPos.containing(x, y, z - 1), Direction.NORTH) : 0;
			right = world instanceof Level _lvl_getRedPow ? _lvl_getRedPow.getSignal(BlockPos.containing(x, y, z + 1), Direction.SOUTH) : 0;
		} else if ((getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z))), "facing") instanceof EnumProperty _getep13 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep13).toString() : "").equals("west")) {
			left = world instanceof Level _lvl_getRedPow ? _lvl_getRedPow.getSignal(BlockPos.containing(x, y, z + 1), Direction.SOUTH) : 0;
			right = world instanceof Level _lvl_getRedPow ? _lvl_getRedPow.getSignal(BlockPos.containing(x, y, z - 1), Direction.NORTH) : 0;
		}
		if ((getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z))), "mode") instanceof IntegerProperty _getip17 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getip17) : -1) == 0) {
			check_is_active = left > 0 && right > 0;
		} else {
			check_is_active = left > 0 || right > 0;
		}
		if (check_is_active != (getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z))), "is_active") instanceof BooleanProperty _getbp19 && (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getbp19))) {
			{
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("is_active") instanceof BooleanProperty _booleanProp)
					world.setBlock(_pos, _bs.setValue(_booleanProp, check_is_active), 3);
			}
			if (check_is_active == true) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.shelf.activate")), SoundSource.BLOCKS, (float) 0.5, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.shelf.activate")), SoundSource.BLOCKS, (float) 0.5, 1, false);
					}
				}
			} else {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.shelf.deactivate")), SoundSource.BLOCKS, (float) 0.5, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.shelf.deactivate")), SoundSource.BLOCKS, (float) 0.5, 1, false);
					}
				}
			}
		}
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