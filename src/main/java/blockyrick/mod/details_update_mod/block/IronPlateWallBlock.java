package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.SoundType;

public class IronPlateWallBlock extends WallBlock {
	public IronPlateWallBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.COPPER).strength(3f, 6f).requiresCorrectToolForDrops().forceSolidOn());
	}
}