package blockyrick.mod.details_update_mod.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.BlockPos;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;
import blockyrick.mod.details_update_mod.DetailsUpdateModMod;

public class BlueshroomFibersEntityCollidesInTheBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((DetailsUpdateModModBlocks.BLUESHROOM_FIBERS.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()
				|| DetailsUpdateModModBlocks.GROWN_BLUESHROOM_FIBERS.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()
				|| DetailsUpdateModModBlocks.BLUESHROOM_FUNGUS.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) && entity instanceof Player) {
			DetailsUpdateModMod.queueServerWork(20, () -> {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 120, 0, false, false));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.POISON, 120, 1, false, false));
			});
		}
	}
}