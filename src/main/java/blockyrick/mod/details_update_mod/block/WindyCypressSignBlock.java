package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.SoundType;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModWoodTypes;

public class WindyCypressSignBlock extends StandingSignBlock {
	public WindyCypressSignBlock(BlockBehaviour.Properties properties) {
		super(DetailsUpdateModModWoodTypes.WINDY_CYPRESS_SIGN_WOOD_TYPE, properties.sound(SoundType.WOOD).strength(1f, 0f).noCollision().ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}