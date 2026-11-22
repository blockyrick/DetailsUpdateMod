package blockyrick.mod.details_update_mod.block;

import net.neoforged.neoforge.common.util.DeferredSoundType;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

public class WaxedFrozenBushBlock extends FlowerBlock {
	private static final VoxelShape SHAPE = box(0, 0, 0, 16, 13, 16);

	public WaxedFrozenBushBlock(BlockBehaviour.Properties properties) {
		super(MobEffects.OOZING, 100, properties.mapColor(MapColor.SNOW).randomTicks()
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
}