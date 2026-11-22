package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class CrackedPolishedCalciteBricksBlock extends Block {
	public CrackedPolishedCalciteBricksBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.CALCITE).strength(3f, 10f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}