package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.UntintedParticleLeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.ColorParticleOption;

public class CorkOakLeavesBlock extends UntintedParticleLeavesBlock {
	public CorkOakLeavesBlock(BlockBehaviour.Properties properties) {
		super(0.035f, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -12678625), AmbientLeavesBlockSoundPlayer.noAmbientSound(),
				properties.sound(SoundType.AZALEA_LEAVES).strength(0.2f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).ignitedByLava().isSuffocating((bs, br, bp) -> false).isViewBlocking((bs, br, bp, aabb) -> false));
	}
}