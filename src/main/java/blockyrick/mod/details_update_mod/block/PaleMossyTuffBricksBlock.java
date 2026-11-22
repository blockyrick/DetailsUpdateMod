package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class PaleMossyTuffBricksBlock extends Block {
	public PaleMossyTuffBricksBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.TUFF_BRICKS).strength(1.5f, 6f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}