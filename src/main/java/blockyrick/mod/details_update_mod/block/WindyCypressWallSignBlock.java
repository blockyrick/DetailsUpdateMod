package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.SoundType;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModWoodTypes;
import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

public class WindyCypressWallSignBlock extends WallSignBlock {
	public WindyCypressWallSignBlock(BlockBehaviour.Properties properties) {
		super(DetailsUpdateModModWoodTypes.WINDY_CYPRESS_SIGN_WOOD_TYPE, properties.sound(SoundType.WOOD).strength(1f, 0f).noCollision().ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn()
				.overrideLootTable(DetailsUpdateModModBlocks.WINDY_CYPRESS_SIGN.get().getLootTable()).overrideDescription(DetailsUpdateModModBlocks.WINDY_CYPRESS_SIGN.get().getDescriptionId()));
	}
}