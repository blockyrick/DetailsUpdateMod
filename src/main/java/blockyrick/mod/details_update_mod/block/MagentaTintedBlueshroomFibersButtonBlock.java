package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.ButtonBlock;

public class MagentaTintedBlueshroomFibersButtonBlock extends ButtonBlock {
	public MagentaTintedBlueshroomFibersButtonBlock(BlockBehaviour.Properties properties) {
		super(BlockSetType.OAK, 30, properties.sound(SoundType.STEM).strength(2f, 3f).noCollision().ignitedByLava().instrument(NoteBlockInstrument.BASS));
	}
}