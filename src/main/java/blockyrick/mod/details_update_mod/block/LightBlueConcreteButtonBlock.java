package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.ButtonBlock;

public class LightBlueConcreteButtonBlock extends ButtonBlock {
	public LightBlueConcreteButtonBlock(BlockBehaviour.Properties properties) {
		super(BlockSetType.STONE, 20, properties.strength(1.5f, 6f).requiresCorrectToolForDrops().noCollision().instrument(NoteBlockInstrument.BASEDRUM));
	}
}