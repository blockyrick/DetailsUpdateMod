package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.SoundType;

public class PaleMossyPolishedCalciteBricksWallBlock extends WallBlock {
	public PaleMossyPolishedCalciteBricksWallBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.CALCITE).strength(3f, 10f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM).forceSolidOn());
	}
}