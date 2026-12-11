package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SlabBlock;

public class PaleMossySulfurBricksSlabBlock extends SlabBlock {
	public PaleMossySulfurBricksSlabBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.SULFUR).strength(1.25f, 4.2f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}