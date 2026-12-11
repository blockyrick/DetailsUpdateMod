package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.SoundType;

public class PaleMossyCinnabarBricksWallBlock extends WallBlock {
	public PaleMossyCinnabarBricksWallBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.CINNABAR).strength(1.25f, 4.2f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM).forceSolidOn());
	}
}