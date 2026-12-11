package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceBlock;

public class MagentaTintedBlueshroomFibersFenceBlock extends FenceBlock {
	public MagentaTintedBlueshroomFibersFenceBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.STEM).strength(2f, 3f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}