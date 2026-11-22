package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceBlock;

public class WaxedOxidizedCopperFenceBlock extends FenceBlock {
	public WaxedOxidizedCopperFenceBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.COPPER).strength(3f, 6f).requiresCorrectToolForDrops().forceSolidOn());
	}
}