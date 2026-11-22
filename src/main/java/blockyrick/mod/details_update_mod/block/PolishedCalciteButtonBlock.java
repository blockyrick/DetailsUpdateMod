package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.ButtonBlock;

public class PolishedCalciteButtonBlock extends ButtonBlock {
	public PolishedCalciteButtonBlock(BlockBehaviour.Properties properties) {
		super(BlockSetType.STONE, 20, properties.sound(SoundType.CALCITE).strength(1.75f, 10f).requiresCorrectToolForDrops().noCollision().instrument(NoteBlockInstrument.BASEDRUM));
	}
}