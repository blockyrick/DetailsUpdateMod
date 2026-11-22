package blockyrick.mod.details_update_mod.block;

import net.neoforged.neoforge.common.util.DeferredSoundType;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.util.RandomSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import blockyrick.mod.details_update_mod.procedures.FrozenBushOnTickUpdateProcedure;

public class FrozenBushBlock extends FlowerBlock {
	private static final VoxelShape SHAPE = box(0, 0, 0, 16, 13, 16);

	public FrozenBushBlock(BlockBehaviour.Properties properties) {
		super(MobEffects.SLOW_FALLING, 100, properties.mapColor(MapColor.SNOW).randomTicks()
				.sound(new DeferredSoundType(1.0f, 1.0f, () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.sweet_berry_bush.break")), () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.azalea_leaves.step")),
						() -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.azalea_leaves.place")), () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.azalea_leaves.hit")),
						() -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.azalea_leaves.fall"))))
				.instabreak().noCollision().pushReaction(PushReaction.DESTROY));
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
		return groundState.is(BlockTags.create(Identifier.parse("details_update_mod:forzen_bush_placement"))) || groundState.is(BlockTags.create(Identifier.parse("minecraft:dirt"))) || groundState.is(Blocks.MOSS_BLOCK)
				|| groundState.is(Blocks.PALE_MOSS_BLOCK);
	}

	@Override
	public boolean canSurvive(BlockState blockstate, LevelReader worldIn, BlockPos pos) {
		BlockPos blockpos = pos.below();
		BlockState groundState = worldIn.getBlockState(blockpos);
		return this.mayPlaceOn(groundState, worldIn, blockpos);
	}

	@Override
	public void randomTick(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
		FrozenBushOnTickUpdateProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}
}