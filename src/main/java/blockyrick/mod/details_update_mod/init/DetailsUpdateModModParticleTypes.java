/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

import blockyrick.mod.details_update_mod.DetailsUpdateModMod;

public class DetailsUpdateModModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, DetailsUpdateModMod.MODID);
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> FIREFLIES = REGISTRY.register("fireflies", () -> new SimpleParticleType(true));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> BLUESHROOM_SPORES = REGISTRY.register("blueshroom_spores", () -> new SimpleParticleType(true));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> DUST_PUFF_OUT_PARTICLE = REGISTRY.register("dust_puff_out_particle", () -> new SimpleParticleType(false));
}