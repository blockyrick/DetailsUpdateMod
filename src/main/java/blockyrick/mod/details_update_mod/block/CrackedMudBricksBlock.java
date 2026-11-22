package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class CrackedMudBricksBlock extends Block {
	public CrackedMudBricksBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.MUD_BRICKS).strength(1.5f, 3f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}