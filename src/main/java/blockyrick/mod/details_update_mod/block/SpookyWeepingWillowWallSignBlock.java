package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.SoundType;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModWoodTypes;
import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

public class SpookyWeepingWillowWallSignBlock extends WallSignBlock {
	public SpookyWeepingWillowWallSignBlock(BlockBehaviour.Properties properties) {
		super(DetailsUpdateModModWoodTypes.SPOOKY_WEEPING_WILLOW_SIGN_WOOD_TYPE, properties.sound(SoundType.WOOD).strength(1f, 0f).noCollision().ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn()
				.overrideLootTable(DetailsUpdateModModBlocks.SPOOKY_WEEPING_WILLOW_SIGN.get().getLootTable()).overrideDescription(DetailsUpdateModModBlocks.SPOOKY_WEEPING_WILLOW_SIGN.get().getDescriptionId()));
	}
}