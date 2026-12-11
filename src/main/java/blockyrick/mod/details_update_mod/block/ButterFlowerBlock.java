package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.effect.MobEffects;

public class ButterFlowerBlock extends FlowerBlock {
	public ButterFlowerBlock(BlockBehaviour.Properties properties) {
		super(MobEffects.INSTANT_HEALTH, 100, properties.mapColor(MapColor.PLANT).sound(SoundType.PINK_PETALS).instabreak().noCollision().offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.POPPED));
	}
}