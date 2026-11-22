package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import java.util.function.Function;

import blockyrick.mod.details_update_mod.procedures.AppleStrudelPlacedOnBlockRightclickedProcedure;

public class AppleStrudelBlock extends Block {
	public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
	public static final IntegerProperty EATEN = IntegerProperty.create("eaten", 0, 5);
	private final Function<BlockState, VoxelShape> shapes = this.makeShapes();

	public AppleStrudelBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOL).strength(0.3f, 0f).noOcclusion().pushReaction(PushReaction.DESTROY).isRedstoneConductor((bs, br, bp) -> false));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(EATEN, 0));
	}

	private Function<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			if (state.getValue(EATEN) == 1) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(0, 0, 5, 10, 4, 10);
					case EAST -> box(6, 0, 0, 11, 4, 10);
					case WEST -> box(5, 0, 6, 10, 4, 16);
					default -> box(6, 0, 6, 16, 4, 11);
				};
			} else if (state.getValue(EATEN) == 2) {
				return switch (state.getValue(FACING)) {
					case NORTH -> Shapes.or(box(0, 0, 5, 8, 4, 10), box(10, 0, 4, 11, 1, 5), box(12, 0, 8, 13, 1, 9), box(11, 0, 8, 12, 1, 9), box(9, 0, 10, 10, 1, 11));
					case EAST -> Shapes.or(box(6, 0, 0, 11, 4, 8), box(11, 0, 10, 12, 1, 11), box(7, 0, 12, 8, 1, 13), box(7, 0, 11, 8, 1, 12), box(5, 0, 9, 6, 1, 10));
					case WEST -> Shapes.or(box(5, 0, 8, 10, 4, 16), box(4, 0, 5, 5, 1, 6), box(8, 0, 3, 9, 1, 4), box(8, 0, 4, 9, 1, 5), box(10, 0, 6, 11, 1, 7));
					default -> Shapes.or(box(8, 0, 6, 16, 4, 11), box(5, 0, 11, 6, 1, 12), box(3, 0, 7, 4, 1, 8), box(4, 0, 7, 5, 1, 8), box(6, 0, 5, 7, 1, 6));
				};
			} else if (state.getValue(EATEN) == 3) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(0, 0, 5, 6, 4, 10);
					case EAST -> box(6, 0, 0, 11, 4, 6);
					case WEST -> box(5, 0, 10, 10, 4, 16);
					default -> box(10, 0, 6, 16, 4, 11);
				};
			} else if (state.getValue(EATEN) == 4) {
				return switch (state.getValue(FACING)) {
					case NORTH -> Shapes.or(box(0, 0, 5, 2, 4, 10), box(4, 0, 8, 8, 2, 13));
					case EAST -> Shapes.or(box(6, 0, 0, 11, 4, 2), box(3, 0, 4, 8, 2, 8));
					case WEST -> Shapes.or(box(5, 0, 14, 10, 4, 16), box(8, 0, 8, 13, 2, 12));
					default -> Shapes.or(box(14, 0, 6, 16, 4, 11), box(8, 0, 3, 12, 2, 8));
				};
			} else if (state.getValue(EATEN) == 5) {
				return switch (state.getValue(FACING)) {
					case NORTH -> box(0, 0, 5, 2, 4, 10);
					case EAST -> box(6, 0, 0, 11, 4, 2);
					case WEST -> box(5, 0, 14, 10, 4, 16);
					default -> box(14, 0, 6, 16, 4, 11);
				};
			}
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(0, 0, 5, 10, 4, 10), box(12, 0, 8, 14, 4, 13));
				case EAST -> Shapes.or(box(6, 0, 0, 11, 4, 10), box(3, 0, 12, 8, 4, 14));
				case WEST -> Shapes.or(box(5, 0, 6, 10, 4, 16), box(8, 0, 2, 13, 4, 4));
				default -> Shapes.or(box(6, 0, 6, 16, 4, 11), box(2, 0, 3, 4, 4, 8));
			};
		});
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return shapes.apply(state);
	}

	@Override
	public boolean propagatesSkylightDown(BlockState state) {
		return true;
	}

	@Override
	public int getLightDampening(BlockState state) {
		return 0;
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FACING, EATEN);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockState state = super.getStateForPlacement(context);
		if (state == null)
			return null;
		return state.setValue(FACING, context.getHorizontalDirection().getOpposite()).setValue(EATEN, 0);
	}

	public BlockState rotate(BlockState state, Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}

	public BlockState mirror(BlockState state, Mirror mirrorIn) {
		return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
	}

	@Override
	public InteractionResult useWithoutItem(BlockState blockstate, Level world, BlockPos pos, Player entity, BlockHitResult hit) {
		super.useWithoutItem(blockstate, world, pos, entity, hit);
		int x = pos.getX();
		int y = pos.getY();
		int z = pos.getZ();
		double hitX = hit.getLocation().x;
		double hitY = hit.getLocation().y;
		double hitZ = hit.getLocation().z;
		Direction direction = hit.getDirection();
		AppleStrudelPlacedOnBlockRightclickedProcedure.execute(world, x, y, z, blockstate, entity);
		return InteractionResult.SUCCESS;
	}
}