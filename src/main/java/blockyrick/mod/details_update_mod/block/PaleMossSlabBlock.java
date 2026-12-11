package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SlabBlock;

public class PaleMossSlabBlock extends SlabBlock {
	public PaleMossSlabBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.MOSS).strength(0.3f, 0.5f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
	}
}