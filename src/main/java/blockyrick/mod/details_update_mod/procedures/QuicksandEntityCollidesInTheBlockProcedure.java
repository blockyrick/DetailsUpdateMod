package blockyrick.mod.details_update_mod.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.GameType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModMobEffects;
import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;
import blockyrick.mod.details_update_mod.DetailsUpdateModMod;

public class QuicksandEntityCollidesInTheBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player && entity instanceof Player _plr1 && _plr1.gameMode() == GameType.SURVIVAL) {
			if (DetailsUpdateModModBlocks.QUICKSAND.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() && DetailsUpdateModModBlocks.QUICKSAND.get() == (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock()) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(DetailsUpdateModModMobEffects.QUICKSAND_EFFECT, 10, 1, false, false));
				DetailsUpdateModMod.queueServerWork(25, () -> {
					{
						Entity _ent = entity;
						if (_ent.level() instanceof ServerLevel _serverLevel) {
							_ent.hurtServer(_serverLevel, new DamageSource(world.holderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.parse("details_update_mod:quicksand_damage")))), 1);
						}
					}
				});
			} else if (DetailsUpdateModModBlocks.QUICKSAND.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(DetailsUpdateModModMobEffects.QUICKSAND_EFFECT, 10, 1, false, false));
			} else {
				if (entity instanceof LivingEntity _entity)
					_entity.removeEffect(DetailsUpdateModModMobEffects.QUICKSAND_EFFECT);
			}
		}
	}
}