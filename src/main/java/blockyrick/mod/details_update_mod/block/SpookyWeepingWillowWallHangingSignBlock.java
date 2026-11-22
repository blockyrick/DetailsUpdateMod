package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModWoodTypes;
import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

public class SpookyWeepingWillowWallHangingSignBlock extends WallHangingSignBlock {
	public SpookyWeepingWillowWallHangingSignBlock(BlockBehaviour.Properties properties) {
		super(DetailsUpdateModModWoodTypes.SPOOKY_WEEPING_WILLOW_HANGING_SIGN_WOOD_TYPE, properties.sound(SoundType.WOOD).strength(1f, 0f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn()
				.overrideLootTable(DetailsUpdateModModBlocks.SPOOKY_WEEPING_WILLOW_HANGING_SIGN.get().getLootTable()).overrideDescription(DetailsUpdateModModBlocks.SPOOKY_WEEPING_WILLOW_HANGING_SIGN.get().getDescriptionId()));
	}

	@Override
	public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
		return 20;
	}
}