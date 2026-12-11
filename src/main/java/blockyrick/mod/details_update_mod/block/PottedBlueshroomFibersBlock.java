package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.Blocks;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

public class PottedBlueshroomFibersBlock extends FlowerPotBlock {
	public PottedBlueshroomFibersBlock(BlockBehaviour.Properties properties) {
		super(() -> (FlowerPotBlock) Blocks.FLOWER_POT, () -> DetailsUpdateModModBlocks.BLUESHROOM_FIBERS.get(), properties.instabreak().noOcclusion().pushReaction(PushReaction.POPPED).isRedstoneConductor((bs, br, bp) -> false));
	}
}