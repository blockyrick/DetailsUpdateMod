package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.resources.Identifier;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

public class PottedGrownBlueshroomFibersBlock extends FlowerPotBlock {
	public PottedGrownBlueshroomFibersBlock(BlockBehaviour.Properties properties) {
		super(() -> (FlowerPotBlock) Blocks.FLOWER_POT, () -> DetailsUpdateModModBlocks.GROWN_BLUESHROOM_FIBERS.get(),
				properties.instabreak().lightLevel(blockstate -> 2).noOcclusion().pushReaction(PushReaction.DESTROY).isRedstoneConductor((bs, br, bp) -> false));
		((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(Identifier.parse("details_update_mod:grown_blueshroom_fibers"), () -> this);
	}
}