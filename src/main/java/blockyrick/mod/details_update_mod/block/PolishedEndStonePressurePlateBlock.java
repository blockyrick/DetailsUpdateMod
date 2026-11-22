package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.PressurePlateBlock;

public class PolishedEndStonePressurePlateBlock extends PressurePlateBlock {
	public PolishedEndStonePressurePlateBlock(BlockBehaviour.Properties properties) {
		super(BlockSetType.STONE, properties.strength(3f, 9f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM).forceSolidOn());
	}
}