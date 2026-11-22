package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SlabBlock;

public class StrippedCrimsonHyphaeSlabBlock extends SlabBlock {
	public StrippedCrimsonHyphaeSlabBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.STEM).strength(3f, 2f).instrument(NoteBlockInstrument.BASS));
	}
}