package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.resources.Identifier;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

public class PottedBlueshroomBlock extends FlowerPotBlock {
	public PottedBlueshroomBlock(BlockBehaviour.Properties properties) {
		super(() -> (FlowerPotBlock) Blocks.FLOWER_POT, () -> DetailsUpdateModModBlocks.BLUESHROOM_FUNGUS.get(), properties.instabreak().noOcclusion().pushReaction(PushReaction.DESTROY).isRedstoneConductor((bs, br, bp) -> false));
		((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(Identifier.parse("details_update_mod:blueshroom_fungus"), () -> this);
	}
}