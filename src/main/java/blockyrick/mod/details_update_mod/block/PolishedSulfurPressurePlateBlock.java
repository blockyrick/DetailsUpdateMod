package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.PressurePlateBlock;

public class PolishedSulfurPressurePlateBlock extends PressurePlateBlock {
	public PolishedSulfurPressurePlateBlock(BlockBehaviour.Properties properties) {
		super(BlockSetType.STONE, properties.sound(SoundType.SULFUR).strength(1.25f, 4.2f).requiresCorrectToolForDrops().noCollision().instrument(NoteBlockInstrument.BASEDRUM).forceSolidOn());
	}
}