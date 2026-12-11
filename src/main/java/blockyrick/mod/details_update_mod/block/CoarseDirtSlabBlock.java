package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SlabBlock;

public class CoarseDirtSlabBlock extends SlabBlock {
	public CoarseDirtSlabBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.GRAVEL).strength(0.5f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
	}
}