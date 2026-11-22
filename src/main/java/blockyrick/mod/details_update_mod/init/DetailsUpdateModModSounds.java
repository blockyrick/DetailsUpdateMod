/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import blockyrick.mod.details_update_mod.DetailsUpdateModMod;

public class DetailsUpdateModModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(Registries.SOUND_EVENT, DetailsUpdateModMod.MODID);
	public static final DeferredHolder<SoundEvent, SoundEvent> PIPE_AIR_FLOWING = REGISTRY.register("pipe_air_flowing", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("details_update_mod", "pipe_air_flowing")));
	public static final DeferredHolder<SoundEvent, SoundEvent> DISC_MECHYL = REGISTRY.register("disc_mechyl", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("details_update_mod", "disc_mechyl")));
	public static final DeferredHolder<SoundEvent, SoundEvent> DISC_ALIVE = REGISTRY.register("disc_alive", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("details_update_mod", "disc_alive")));
	public static final DeferredHolder<SoundEvent, SoundEvent> DISC_FAR_LANDS = REGISTRY.register("disc_far_lands", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("details_update_mod", "disc_far_lands")));
}