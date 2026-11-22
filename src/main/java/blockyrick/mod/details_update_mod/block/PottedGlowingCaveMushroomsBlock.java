package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.resources.Identifier;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

public class PottedGlowingCaveMushroomsBlock extends FlowerPotBlock {
	public PottedGlowingCaveMushroomsBlock(BlockBehaviour.Properties properties) {
		super(() -> (FlowerPotBlock) Blocks.FLOWER_POT, () -> DetailsUpdateModModBlocks.GLOWING_CAVE_MUSHROOMS.get(),
				properties.instabreak().noOcclusion().pushReaction(PushReaction.DESTROY).postProcess((bs, br, bp) -> bp).emissiveRendering((bs, br, bp) -> true).isRedstoneConductor((bs, br, bp) -> false));
		((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(Identifier.parse("details_update_mod:glowing_cave_mushrooms"), () -> this);
	}
}