package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.Blocks;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

public class PottedButterFlowerBlock extends FlowerPotBlock {
	public PottedButterFlowerBlock(BlockBehaviour.Properties properties) {
		super(() -> (FlowerPotBlock) Blocks.FLOWER_POT, () -> DetailsUpdateModModBlocks.BUTTER_FLOWER.get(), properties.instabreak().noOcclusion().pushReaction(PushReaction.POPPED).isRedstoneConductor((bs, br, bp) -> false));
	}

	@Override
	public int getLightDampening(BlockState state) {
		return 0;
	}
}