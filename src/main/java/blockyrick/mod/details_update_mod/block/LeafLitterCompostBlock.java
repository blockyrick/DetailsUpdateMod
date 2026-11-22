package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class LeafLitterCompostBlock extends Block {
	public LeafLitterCompostBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.ROOTED_DIRT).strength(0.6f, 0.5f));
	}
}