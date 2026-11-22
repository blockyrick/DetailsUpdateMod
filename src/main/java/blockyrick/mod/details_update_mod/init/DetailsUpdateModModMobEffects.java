/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import blockyrick.mod.details_update_mod.potion.QuicksandEffectMobEffect;
import blockyrick.mod.details_update_mod.DetailsUpdateModMod;

public class DetailsUpdateModModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, DetailsUpdateModMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> QUICKSAND_EFFECT = REGISTRY.register("quicksand_effect", QuicksandEffectMobEffect::new);
}