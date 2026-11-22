package blockyrick.mod.details_update_mod.procedures;

import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.common.extensions.ILevelExtension;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.Container;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

public class PipeItemsMoveProcedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.NORTH) {
			if (itemFromBlockInventory(world, BlockPos.containing(x, y, z - 1), 0).getCount() == 0) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z - 1));
					if (_be instanceof Container _container) {
						ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
						_setstack.setCount(1);
						_container.setItem(0, _setstack);
					}
				}
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.getItem(0).shrink(1);
					}
				}
			} else if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z - 1), 0).copy()).getItem() == (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem()
					&& itemFromBlockInventory(world, BlockPos.containing(x, y, z - 1), 0).getCount() < 64) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z - 1));
					if (_be instanceof Container _container) {
						ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
						_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z - 1), 0).getCount() + 1);
						_container.setItem(0, _setstack);
					}
				}
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.getItem(0).shrink(1);
					}
				}
			}
		} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.EAST) {
			if (itemFromBlockInventory(world, BlockPos.containing(x + 1, y, z), 0).getCount() == 0) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x + 1, y, z));
					if (_be instanceof Container _container) {
						ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
						_setstack.setCount(1);
						_container.setItem(0, _setstack);
					}
				}
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.getItem(0).shrink(1);
					}
				}
			} else if ((itemFromBlockInventory(world, BlockPos.containing(x + 1, y, z), 0).copy()).getItem() == (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem()
					&& itemFromBlockInventory(world, BlockPos.containing(x + 1, y, z), 0).getCount() < 64) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x + 1, y, z));
					if (_be instanceof Container _container) {
						ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
						_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x + 1, y, z), 0).getCount() + 1);
						_container.setItem(0, _setstack);
					}
				}
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.getItem(0).shrink(1);
					}
				}
			}
		} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.SOUTH) {
			if (itemFromBlockInventory(world, BlockPos.containing(x, y, z + 1), 0).getCount() == 0) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z + 1));
					if (_be instanceof Container _container) {
						ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
						_setstack.setCount(1);
						_container.setItem(0, _setstack);
					}
				}
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.getItem(0).shrink(1);
					}
				}
			} else if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z + 1), 0).copy()).getItem() == (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem()
					&& itemFromBlockInventory(world, BlockPos.containing(x, y, z + 1), 0).getCount() < 64) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z + 1));
					if (_be instanceof Container _container) {
						ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
						_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z + 1), 0).getCount() + 1);
						_container.setItem(0, _setstack);
					}
				}
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.getItem(0).shrink(1);
					}
				}
			}
		} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.WEST) {
			if (itemFromBlockInventory(world, BlockPos.containing(x - 1, y, z), 0).getCount() == 0) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x - 1, y, z));
					if (_be instanceof Container _container) {
						ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
						_setstack.setCount(1);
						_container.setItem(0, _setstack);
					}
				}
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.getItem(0).shrink(1);
					}
				}
			} else if ((itemFromBlockInventory(world, BlockPos.containing(x - 1, y, z), 0).copy()).getItem() == (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem()
					&& itemFromBlockInventory(world, BlockPos.containing(x - 1, y, z), 0).getCount() < 64) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x - 1, y, z));
					if (_be instanceof Container _container) {
						ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
						_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x - 1, y, z), 0).getCount() + 1);
						_container.setItem(0, _setstack);
					}
				}
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.getItem(0).shrink(1);
					}
				}
			}
		} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.UP) {
			if (itemFromBlockInventory(world, BlockPos.containing(x, y + 1, z), 0).getCount() == 0) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y + 1, z));
					if (_be instanceof Container _container) {
						ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
						_setstack.setCount(1);
						_container.setItem(0, _setstack);
					}
				}
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.getItem(0).shrink(1);
					}
				}
			} else if ((itemFromBlockInventory(world, BlockPos.containing(x, y + 1, z), 0).copy()).getItem() == (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem()
					&& itemFromBlockInventory(world, BlockPos.containing(x, y + 1, z), 0).getCount() < 64) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y + 1, z));
					if (_be instanceof Container _container) {
						ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
						_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y + 1, z), 0).getCount() + 1);
						_container.setItem(0, _setstack);
					}
				}
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.getItem(0).shrink(1);
					}
				}
			}
		} else if ((getBlockDirection(world, BlockPos.containing(x, y, z))) == Direction.DOWN) {
			if (itemFromBlockInventory(world, BlockPos.containing(x, y - 1, z), 0).getCount() == 0) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y - 1, z));
					if (_be instanceof Container _container) {
						ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
						_setstack.setCount(1);
						_container.setItem(0, _setstack);
					}
				}
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.getItem(0).shrink(1);
					}
				}
			} else if ((itemFromBlockInventory(world, BlockPos.containing(x, y - 1, z), 0).copy()).getItem() == (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem()
					&& itemFromBlockInventory(world, BlockPos.containing(x, y - 1, z), 0).getCount() < 64) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y - 1, z));
					if (_be instanceof Container _container) {
						ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
						_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y - 1, z), 0).getCount() + 1);
						_container.setItem(0, _setstack);
					}
				}
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.getItem(0).shrink(1);
					}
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

	private static ItemStack itemFromBlockInventory(LevelAccessor world, BlockPos pos, int slot) {
		if (world instanceof ILevelExtension ext) {
			ResourceHandler<ItemResource> itemHandler = ext.getCapability(Capabilities.Item.BLOCK, pos, null);
			if (itemHandler != null)
				return ItemUtil.getStack(itemHandler, slot);
		}
		return ItemStack.EMPTY;
	}
}