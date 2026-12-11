package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.ButtonBlock;

public class CinnabarButtonBlock extends ButtonBlock {
	public CinnabarButtonBlock(BlockBehaviour.Properties properties) {
		super(BlockSetType.STONE, 20, properties.sound(SoundType.CINNABAR).strength(1.25f, 4.2f).requiresCorrectToolForDrops().noCollision().instrument(NoteBlockInstrument.BASEDRUM));
	}
}