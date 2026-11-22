package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceGateBlock;

public class WaxedOxidizedCopperFenceGateBlock extends FenceGateBlock {
	public WaxedOxidizedCopperFenceGateBlock(BlockBehaviour.Properties properties) {
		super(WoodType.OAK, properties.sound(SoundType.COPPER).strength(3f, 6f).requiresCorrectToolForDrops().forceSolidOn());
	}
}