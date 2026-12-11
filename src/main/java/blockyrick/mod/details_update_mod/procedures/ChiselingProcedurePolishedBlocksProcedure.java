package blockyrick.mod.details_update_mod.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import javax.annotation.Nullable;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModParticleTypes;
import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;
import blockyrick.mod.details_update_mod.DetailsUpdateModMod;

@EventBusSubscriber
public class ChiselingProcedurePolishedBlocksProcedure {
	@SubscribeEvent
	public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
		if (event.getHand() != InteractionHand.MAIN_HAND)
			return;
		execute(event, event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ(), event.getEntity());
		if (event.isCanceled())
			event.setCancellationResult(InteractionResult.FAIL);
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double effects = 0;
		double damage = 0;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(Identifier.parse("details_update_mod:chisels")))
				&& (world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(Identifier.parse("details_update_mod:chisellable_blocks")))) {
			if (DetailsUpdateModModBlocks.POLISHED_STONE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
				effects = 1;
				damage = 1;
				DetailsUpdateModMod.queueServerWork((int) 0.3, () -> {
					world.setBlock(BlockPos.containing(x, y, z), DetailsUpdateModModBlocks.CHISELED_POLISHED_STONE.get().defaultBlockState(), 3);
				});
			} else if (Blocks.POLISHED_ANDESITE == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
				effects = 1;
				damage = 1;
				DetailsUpdateModMod.queueServerWork((int) 0.3, () -> {
					world.setBlock(BlockPos.containing(x, y, z), DetailsUpdateModModBlocks.CHISELED_POLISHED_ANDESITE.get().defaultBlockState(), 3);
				});
			} else if (Blocks.POLISHED_DIORITE == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
				effects = 1;
				damage = 1;
				DetailsUpdateModMod.queueServerWork((int) 0.3, () -> {
					world.setBlock(BlockPos.containing(x, y, z), DetailsUpdateModModBlocks.CHISELED_POLISHED_DIORITE.get().defaultBlockState(), 3);
				});
			} else if (Blocks.POLISHED_GRANITE == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
				effects = 1;
				damage = 1;
				DetailsUpdateModMod.queueServerWork((int) 0.3, () -> {
					world.setBlock(BlockPos.containing(x, y, z), DetailsUpdateModModBlocks.CHISELED_POLISHED_GRANITE.get().defaultBlockState(), 3);
				});
			} else if (DetailsUpdateModModBlocks.POLISHED_STONE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
				effects = 1;
				damage = 1;
				DetailsUpdateModMod.queueServerWork((int) 0.3, () -> {
					world.setBlock(BlockPos.containing(x, y, z), DetailsUpdateModModBlocks.CHISELED_POLISHED_STONE.get().defaultBlockState(), 3);
				});
			} else if (DetailsUpdateModModBlocks.POLISHED_END_STONE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
				effects = 1;
				damage = 1;
				DetailsUpdateModMod.queueServerWork((int) 0.3, () -> {
					world.setBlock(BlockPos.containing(x, y, z), DetailsUpdateModModBlocks.CHISELED_POLISHED_END_STONE.get().defaultBlockState(), 3);
				});
			}
			if (effects == 1) {
				if (entity instanceof LivingEntity _entity)
					_entity.swing(InteractionHand.MAIN_HAND, SwingAnimation.DEFAULT, true);
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.polished_deepslate.hit")), SoundSource.BLOCKS, 1, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.polished_deepslate.hit")), SoundSource.BLOCKS, 1, 1, false);
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (DetailsUpdateModModParticleTypes.DUST_PUFF_OUT_PARTICLE.get()), x, y, z, 3, 0.5, 0.5, 0.5, 0.4);
				effects = 0;
			}
			if (!(entity instanceof Player _plr31 && _plr31.getAbilities().instabuild) && damage == 1) {
				if (world instanceof ServerLevel _level) {
					(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).hurtAndBreak(1, _level, null, _stkprov -> {
					});
				}
				damage = 0;
			}
		}
	}
}