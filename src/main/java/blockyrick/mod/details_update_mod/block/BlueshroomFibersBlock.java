package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.util.RandomSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import blockyrick.mod.details_update_mod.procedures.BlueshroomFibersEntityCollidesInTheBlockProcedure;
import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

public class BlueshroomFibersBlock extends FlowerBlock implements BonemealableBlock {
	private static final VoxelShape SHAPE = box(2, 0, 2, 14, 14, 14);

	public BlueshroomFibersBlock(BlockBehaviour.Properties properties) {
		super(MobEffects.POISON, 100, properties.mapColor(MapColor.PLANT).sound(SoundType.ROOTS).instabreak().noCollision().offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY));
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
		return 100;
	}

	@Override
	public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
		return 60;
	}

	@Override
	public boolean mayPlaceOn(BlockState groundState, BlockGetter worldIn, BlockPos pos) {
		return groundState.is(Blocks.MOSS_BLOCK) || groundState.is(Blocks.COARSE_DIRT) || groundState.is(Blocks.MYCELIUM) || groundState.is(Blocks.STONE) || groundState.is(Blocks.ANDESITE) || groundState.is(Blocks.GRANITE)
				|| groundState.is(Blocks.DIORITE) || groundState.is(Blocks.DEEPSLATE) || groundState.is(DetailsUpdateModModBlocks.OVERWORLD_QUARTZ_ORE.get()) || groundState.is(Blocks.COAL_ORE) || groundState.is(Blocks.IRON_ORE)
				|| groundState.is(Blocks.REDSTONE_ORE) || groundState.is(Blocks.GOLD_ORE) || groundState.is(Blocks.LAPIS_ORE) || groundState.is(Blocks.DIAMOND_ORE) || groundState.is(Blocks.EMERALD_ORE) || groundState.is(Blocks.COPPER_ORE)
				|| groundState.is(Blocks.DEEPSLATE_COAL_ORE) || groundState.is(Blocks.DEEPSLATE_IRON_ORE) || groundState.is(Blocks.DEEPSLATE_REDSTONE_ORE) || groundState.is(Blocks.DEEPSLATE_GOLD_ORE) || groundState.is(Blocks.DEEPSLATE_LAPIS_ORE)
				|| groundState.is(Blocks.DEEPSLATE_DIAMOND_ORE) || groundState.is(Blocks.DEEPSLATE_EMERALD_ORE) || groundState.is(Blocks.DEEPSLATE_COPPER_ORE) || groundState.is(Blocks.CLAY) || groundState.is(Blocks.GRAVEL)
				|| groundState.is(DetailsUpdateModModBlocks.BLUESHROOM_STEM.get()) || groundState.is(DetailsUpdateModModBlocks.GLOWSHROOM_STEM.get()) || groundState.is(DetailsUpdateModModBlocks.BLUESHROOM_FIBERS_BLOCK.get())
				|| groundState.is(DetailsUpdateModModBlocks.BLUESHROOM_HYPHAE.get()) || groundState.is(Blocks.GRASS_BLOCK);
	}

	@Override
	public boolean canSurvive(BlockState blockstate, LevelReader worldIn, BlockPos pos) {
		BlockPos blockpos = pos.below();
		BlockState groundState = worldIn.getBlockState(blockpos);
		return this.mayPlaceOn(groundState, worldIn, blockpos);
	}

	@Override
	public void entityInside(BlockState blockstate, Level world, BlockPos pos, Entity entity, InsideBlockEffectApplier insideBlockEffectApplier, boolean isPrecise) {
		super.entityInside(blockstate, world, pos, entity, insideBlockEffectApplier, isPrecise);
		BlueshroomFibersEntityCollidesInTheBlockProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ(), entity);
	}

	@Override
	public boolean isValidBonemealTarget(LevelReader worldIn, BlockPos pos, BlockState blockstate) {
		return true;
	}

	@Override
	public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState blockstate) {
		return true;
	}

	@Override
	public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState blockstate) {
	}
}