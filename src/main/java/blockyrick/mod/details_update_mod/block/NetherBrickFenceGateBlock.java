package blockyrick.mod.details_update_mod.block;

import net.neoforged.neoforge.common.util.DeferredSoundType;

import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;

public class NetherBrickFenceGateBlock extends FenceGateBlock {
	public NetherBrickFenceGateBlock(BlockBehaviour.Properties properties) {
		super(WoodType.OAK,
				properties.sound(new DeferredSoundType(1.0f, 1.0f, () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.nether_bricks.break")),
						() -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.nether_bricks.step")), () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.nether_bricks.place")),
						() -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.nether_bricks.hit")), () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.nether_bricks.fall")))).strength(0.4f)
						.requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM).forceSolidOn());
	}
}