package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.SoundType;

public class MossySmoothBasaltBricksWallBlock extends WallBlock {
	public MossySmoothBasaltBricksWallBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.BASALT).strength(1.25f, 4.2f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM).forceSolidOn());
	}
}