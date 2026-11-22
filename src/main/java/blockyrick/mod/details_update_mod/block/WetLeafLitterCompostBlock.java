package blockyrick.mod.details_update_mod.block;

import net.neoforged.neoforge.common.util.DeferredSoundType;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;

public class WetLeafLitterCompostBlock extends Block {
	public WetLeafLitterCompostBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(new DeferredSoundType(1.0f, 1.0f, () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.rooted_dirt.break")), () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.rooted_dirt.step")),
				() -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.wet_grass.place")), () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.rooted_dirt.hit")),
				() -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.rooted_dirt.fall")))).strength(0.85f, 0.5f));
	}
}