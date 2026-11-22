package blockyrick.mod.details_update_mod.block;

import net.neoforged.neoforge.common.ItemAbility;
import net.neoforged.neoforge.common.ItemAbilities;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.item.context.UseOnContext;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

public class CrimsonStemWallBlock extends WallBlock {
	public CrimsonStemWallBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.STEM).strength(2f, 3f).instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}

	@Override
	public BlockState getToolModifiedState(BlockState blockstate, UseOnContext context, ItemAbility itemAbility, boolean simulate) {
		if (ItemAbilities.AXE_STRIP == itemAbility && context.getItemInHand().canPerformAction(itemAbility)) {
			return DetailsUpdateModModBlocks.STRIPPED_CRIMSON_STEM_WALL.get().withPropertiesOf(blockstate);
		}
		return super.getToolModifiedState(blockstate, context, itemAbility, simulate);
	}
}