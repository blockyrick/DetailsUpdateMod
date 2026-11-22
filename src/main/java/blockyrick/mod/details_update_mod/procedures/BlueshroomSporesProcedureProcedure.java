package blockyrick.mod.details_update_mod.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.BlockTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import javax.annotation.Nullable;

import blockyrick.mod.details_update_mod.init.DetailsUpdateModModParticleTypes;

@EventBusSubscriber
public class BlueshroomSporesProcedureProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double posX = 0;
		double posY = 0;
		double posZ = 0;
		double randomChance = 0;
		if (!world.isClientSide()) {
			randomChance = Math.random();
		}
		if (randomChance >= 0.95) {
			if ((entity.level().dimension()) == Level.OVERWORLD || (entity.level().dimension()) == Level.NETHER || (entity.level().dimension()) == Level.END) {
				posX = x - 8;
				posY = y - 8;
				posZ = z - 8;
				for (int _i1 = 0; _i1 < 33; _i1++) {
					for (int _i2 = 0; _i2 < 33; _i2++) {
						for (int _i3 = 0; _i3 < 33; _i3++) {
							if ((world.getBlockState(BlockPos.containing(posX, posY, posZ))).is(BlockTags.create(Identifier.parse("details_update_mod:surface/spores")))) {
								if (world instanceof ServerLevel _level)
									_level.sendParticles((SimpleParticleType) (DetailsUpdateModModParticleTypes.BLUESHROOM_SPORES.get()), posX, posY, posZ, 2, 0.5, 3, 0.5, 0.1);
							}
							posX = posX + 1;
						}
						posX = x - 8;
						posZ = posZ + 1;
					}
					posX = x - 8;
					posZ = z - 8;
					posY = posY + 1;
				}
			}
		}
	}
}