package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.CeilingHangingSignBlock;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModWoodTypes;

public class SpookyWeepingWillowHangingSignBlock extends CeilingHangingSignBlock {
	public SpookyWeepingWillowHangingSignBlock(BlockBehaviour.Properties properties) {
		super(DetailsUpdateModModWoodTypes.SPOOKY_WEEPING_WILLOW_HANGING_SIGN_WOOD_TYPE, properties.sound(SoundType.WOOD).strength(1f, 0f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}