package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.ButtonBlock;

public class WaxedWeatheredCopperButtonBlock extends ButtonBlock {
	public WaxedWeatheredCopperButtonBlock(BlockBehaviour.Properties properties) {
		super(BlockSetType.IRON, 20, properties.sound(SoundType.COPPER).strength(3f, 6f).requiresCorrectToolForDrops().noCollision());
	}
}