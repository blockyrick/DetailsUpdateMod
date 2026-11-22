package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SlabBlock;

public class GlowingObsidianBricksSlabBlock extends SlabBlock {
	public GlowingObsidianBricksSlabBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(50f, 1200f).lightLevel(blockstate -> 10).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}