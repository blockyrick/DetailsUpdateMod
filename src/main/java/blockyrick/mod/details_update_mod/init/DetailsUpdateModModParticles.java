/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import blockyrick.mod.details_update_mod.client.particle.FirefliesParticle;
import blockyrick.mod.details_update_mod.client.particle.DustPuffOutParticleParticle;
import blockyrick.mod.details_update_mod.client.particle.BlueshroomSporesParticle;

@EventBusSubscriber(Dist.CLIENT)
public class DetailsUpdateModModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(DetailsUpdateModModParticleTypes.FIREFLIES.get(), FirefliesParticle::provider);
		event.registerSpriteSet(DetailsUpdateModModParticleTypes.BLUESHROOM_SPORES.get(), BlueshroomSporesParticle::provider);
		event.registerSpriteSet(DetailsUpdateModModParticleTypes.DUST_PUFF_OUT_PARTICLE.get(), DustPuffOutParticleParticle::provider);
	}
}