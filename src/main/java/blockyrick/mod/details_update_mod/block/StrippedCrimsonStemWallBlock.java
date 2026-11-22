package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.SoundType;

public class StrippedCrimsonStemWallBlock extends WallBlock {
	public StrippedCrimsonStemWallBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.STEM).strength(2f, 3f).instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}