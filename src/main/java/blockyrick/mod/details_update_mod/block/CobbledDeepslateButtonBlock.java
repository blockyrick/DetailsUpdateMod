package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.ButtonBlock;

public class CobbledDeepslateButtonBlock extends ButtonBlock {
	public CobbledDeepslateButtonBlock(BlockBehaviour.Properties properties) {
		super(BlockSetType.STONE, 20, properties.sound(SoundType.DEEPSLATE).strength(0.5f, 6f).requiresCorrectToolForDrops().noCollision().instrument(NoteBlockInstrument.BASEDRUM));
	}
}