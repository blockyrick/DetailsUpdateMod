package blockyrick.mod.details_update_mod.block;

import net.neoforged.neoforge.common.util.DeferredSoundType;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.Containers;
import net.minecraft.util.RandomSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import java.util.function.Function;

import blockyrick.mod.details_update_mod.block.entity.PlacedWritableBookBlockEntity;

public class PlacedWritableBookBlock extends Block implements SimpleWaterloggedBlock, EntityBlock {
	public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
	public static final IntegerProperty ROTATION = IntegerProperty.create("rotation", 0, 3);
	private final Function<BlockState, VoxelShape> shapes = this.makeShapes();

	public PlacedWritableBookBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(new DeferredSoundType(1.0f, 1.0f, () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.chiseled_bookshelf.pickup")), () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.cobweb.step")),
				() -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.chiseled_bookshelf.insert")), () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.cobweb.hit")),
				() -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.cobweb.fall")))).strength(1f, 10f).noCollision().pushReaction(PushReaction.DESTROY).isRedstoneConductor((bs, br, bp) -> false));
		this.registerDefaultState(this.stateDefinition.any().setValue(ROTATION, 0).setValue(WATERLOGGED, false));
	}

	private Function<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			if (state.getValue(ROTATION) == 0) {
				return Shapes.or(box(7, 1, 3.3, 13, 3, 9.3), box(5, 1, 3.3, 7, 3, 9.3), box(4, 1, 9, 14, 3, 10), box(4, 3, 3, 14, 4, 10), box(4, 0, 3, 14, 1, 10), box(1, 0, 11, 4, 3, 14));
			} else if (state.getValue(ROTATION) == 1) {
				return Shapes.or(box(6.3, 1, 5, 12.3, 3, 11), box(6.3, 1, 11, 12.3, 3, 13), box(6, 1, 4, 7, 3, 14), box(6, 3, 4, 13, 4, 14), box(6, 0, 4, 13, 1, 14), box(2, 0, 3, 5, 3, 6));
			} else if (state.getValue(ROTATION) == 2) {
				return Shapes.or(box(5, 1, 3.3, 11, 3, 9.3), box(3, 1, 3.3, 5, 3, 9.3), box(2, 1, 3, 12, 3, 4), box(2, 3, 3, 12, 4, 10), box(2, 0, 3, 12, 1, 10), box(12, 0, 11, 15, 3, 14));
			} else if (state.getValue(ROTATION) == 3) {
				return Shapes.or(box(6.3, 1, 4, 12.3, 3, 10), box(6.3, 1, 10, 12.3, 3, 12), box(12, 1, 3, 13, 3, 13), box(6, 3, 3, 13, 4, 13), box(6, 0, 3, 13, 1, 13), box(2, 0, 10, 5, 3, 13));
			}
			return Shapes.or(box(6.3, 1, 4, 12.3, 3, 10), box(6.3, 1, 10, 12.3, 3, 12), box(12, 1, 3, 13, 3, 13), box(6, 3, 3, 13, 4, 13), box(6, 0, 3, 13, 1, 13), box(2, 0, 10, 5, 3, 13));
		}, WATERLOGGED);
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return shapes.apply(state);
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(ROTATION, WATERLOGGED);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockState state = super.getStateForPlacement(context);
		if (state == null)
			return null;
		boolean flag = context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER;
		return state.setValue(ROTATION, 0).setValue(WATERLOGGED, flag);
	}

	@Override
	public FluidState getFluidState(BlockState state) {
		return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
	}

	@Override
	public BlockState updateShape(BlockState state, LevelReader world, ScheduledTickAccess scheduledTickAccess, BlockPos currentPos, Direction facing, BlockPos facingPos, BlockState facingState, RandomSource random) {
		if (state.getValue(WATERLOGGED)) {
			scheduledTickAccess.scheduleTick(currentPos, Fluids.WATER, Fluids.WATER.getTickDelay(world));
		}
		return super.updateShape(state, world, scheduledTickAccess, currentPos, facing, facingPos, facingState, random);
	}

	@Override
	public ItemStack getCloneItemStack(LevelReader world, BlockPos pos, BlockState state, boolean includeData, Player entity) {
		return new ItemStack(Items.WRITABLE_BOOK);
	}

	@Override
	public MenuProvider getMenuProvider(BlockState state, Level worldIn, BlockPos pos) {
		BlockEntity tileEntity = worldIn.getBlockEntity(pos);
		return tileEntity instanceof MenuProvider menuProvider ? menuProvider : null;
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new PlacedWritableBookBlockEntity(pos, state);
	}

	@Override
	public boolean triggerEvent(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
		super.triggerEvent(state, world, pos, eventID, eventParam);
		BlockEntity blockEntity = world.getBlockEntity(pos);
		return blockEntity != null && blockEntity.triggerEvent(eventID, eventParam);
	}

	@Override
	protected void affectNeighborsAfterRemoval(BlockState blockstate, ServerLevel world, BlockPos blockpos, boolean flag) {
		Containers.updateNeighboursAfterDestroy(blockstate, world, blockpos);
	}

	@Override
	public boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	@Override
	public int getAnalogOutputSignal(BlockState blockState, Level world, BlockPos pos, Direction direction) {
		BlockEntity tileentity = world.getBlockEntity(pos);
		if (tileentity instanceof PlacedWritableBookBlockEntity be)
			return AbstractContainerMenu.getRedstoneSignalFromContainer(be);
		else
			return 0;
	}
}