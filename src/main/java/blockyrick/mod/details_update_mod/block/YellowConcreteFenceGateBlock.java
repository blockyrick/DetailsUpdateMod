package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.FenceGateBlock;

public class YellowConcreteFenceGateBlock extends FenceGateBlock {
	public YellowConcreteFenceGateBlock(BlockBehaviour.Properties properties) {
		super(WoodType.OAK, properties.strength(1.5f, 6f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM).forceSolidOn());
	}
}