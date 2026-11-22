package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import java.util.function.Function;

import blockyrick.mod.details_update_mod.procedures.OpuntiaFicusIndicaMobplayerCollidesWithPlantProcedure;
import blockyrick.mod.details_update_mod.procedures.OpuntiaFicusIndicaBlockValidPlacementConditionProcedure;
import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

public class OpuntiaFicusIndicaFruitsBlock extends Block {
	public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
	private final Function<BlockState, VoxelShape> shapes = this.makeShapes();

	public OpuntiaFicusIndicaFruitsBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.HARD_CROP).strength(0.5f, 5f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.BASEDRUM));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private Function<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(0, 10, 6, 5, 14, 10), box(4, 0, 4, 12, 8, 12), box(5, 8, 5, 11, 20, 11), box(11, 14, 6, 17, 18, 10), box(17, 14, 6, 21, 22, 10), box(-4, 10, 6, 0, 18, 10), box(10.77245, 12, 2.79039, 13.77245, 15, 5.79039),
						box(3.2501, 8, 10.49846, 6.2501, 11, 13.49846));
				case EAST -> Shapes.or(box(6, 10, 0, 10, 14, 5), box(4, 0, 4, 12, 8, 12), box(5, 8, 5, 11, 20, 11), box(6, 14, 11, 10, 18, 17), box(6, 14, 17, 10, 22, 21), box(6, 10, -4, 10, 18, 0),
						box(10.20961, 12, 10.77245, 13.20961, 15, 13.77245), box(2.50154, 8, 3.2501, 5.50154, 11, 6.2501));
				case WEST -> Shapes.or(box(6, 10, 11, 10, 14, 16), box(4, 0, 4, 12, 8, 12), box(5, 8, 5, 11, 20, 11), box(6, 14, -1, 10, 18, 5), box(6, 14, -5, 10, 22, -1), box(6, 10, 16, 10, 18, 20), box(2.79039, 12, 2.22755, 5.79039, 15, 5.22755),
						box(10.49846, 8, 9.7499, 13.49846, 11, 12.7499));
				default -> Shapes.or(box(11, 10, 6, 16, 14, 10), box(4, 0, 4, 12, 8, 12), box(5, 8, 5, 11, 20, 11), box(-1, 14, 6, 5, 18, 10), box(-5, 14, 6, -1, 22, 10), box(16, 10, 6, 20, 18, 10), box(2.22755, 12, 10.20961, 5.22755, 15, 13.20961),
						box(9.7499, 8, 2.50154, 12.7499, 11, 5.50154));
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
		builder.add(FACING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockState state = super.getStateForPlacement(context);
		if (state == null)
			return null;
		return state.setValue(FACING, context.getHorizontalDirection().getOpposite());
	}

	public BlockState rotate(BlockState state, Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}

	public BlockState mirror(BlockState state, Mirror mirrorIn) {
		return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
	}

	@Override
	public boolean canSurvive(BlockState blockstate, LevelReader worldIn, BlockPos pos) {
		if (worldIn instanceof LevelAccessor world) {
			int x = pos.getX();
			int y = pos.getY();
			int z = pos.getZ();
			return OpuntiaFicusIndicaBlockValidPlacementConditionProcedure.execute(world, x, y, z);
		}
		return super.canSurvive(blockstate, worldIn, pos);
	}

	@Override
	public BlockState updateShape(BlockState state, LevelReader world, ScheduledTickAccess scheduledTickAccess, BlockPos currentPos, Direction facing, BlockPos facingPos, BlockState facingState, RandomSource random) {
		return !state.canSurvive(world, currentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, world, scheduledTickAccess, currentPos, facing, facingPos, facingState, random);
	}

	@Override
	public ItemStack getCloneItemStack(LevelReader world, BlockPos pos, BlockState state, boolean includeData, Player entity) {
		return new ItemStack(DetailsUpdateModModBlocks.OPUNTIA_FICUS_INDICA.get());
	}

	@Override
	public void entityInside(BlockState blockstate, Level world, BlockPos pos, Entity entity, InsideBlockEffectApplier insideBlockEffectApplier, boolean isPrecise) {
		super.entityInside(blockstate, world, pos, entity, insideBlockEffectApplier, isPrecise);
		OpuntiaFicusIndicaMobplayerCollidesWithPlantProcedure.execute(world, entity);
	}

	@Override
	public void stepOn(Level world, BlockPos pos, BlockState blockstate, Entity entity) {
		super.stepOn(world, pos, blockstate, entity);
		OpuntiaFicusIndicaMobplayerCollidesWithPlantProcedure.execute(world, entity);
	}

	@Override
	public void fallOn(Level world, BlockState blockstate, BlockPos pos, Entity entity, double distance) {
		super.fallOn(world, blockstate, pos, entity, distance);
		OpuntiaFicusIndicaMobplayerCollidesWithPlantProcedure.execute(world, entity);
	}
}