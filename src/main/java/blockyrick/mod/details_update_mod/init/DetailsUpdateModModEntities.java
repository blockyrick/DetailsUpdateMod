/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import blockyrick.mod.details_update_mod.entity.*;
import blockyrick.mod.details_update_mod.DetailsUpdateModMod;

@EventBusSubscriber
public class DetailsUpdateModModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, DetailsUpdateModMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<WindyCypressBoatEntity>> WINDY_CYPRESS_BOAT = register("windy_cypress_boat",
			EntityType.Builder.<WindyCypressBoatEntity>of(WindyCypressBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<WindyCypressBoatChestEntity>> WINDY_CYPRESS_BOAT_CHEST = register("windy_cypress_boat_chest",
			EntityType.Builder.<WindyCypressBoatChestEntity>of(WindyCypressBoatChestEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<SpookyWeepingWillowBoatEntity>> SPOOKY_WEEPING_WILLOW_BOAT = register("spooky_weeping_willow_boat",
			EntityType.Builder.<SpookyWeepingWillowBoatEntity>of(SpookyWeepingWillowBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<SpookyWeepingWillowBoatChestEntity>> SPOOKY_WEEPING_WILLOW_BOAT_CHEST = register("spooky_weeping_willow_boat_chest",
			EntityType.Builder.<SpookyWeepingWillowBoatChestEntity>of(SpookyWeepingWillowBoatChestEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<CorkOakBoatEntity>> CORK_OAK_BOAT = register("cork_oak_boat",
			EntityType.Builder.<CorkOakBoatEntity>of(CorkOakBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<CorkOakBoatChestEntity>> CORK_OAK_BOAT_CHEST = register("cork_oak_boat_chest",
			EntityType.Builder.<CorkOakBoatChestEntity>of(CorkOakBoatChestEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<AzaleaBoatEntity>> AZALEA_BOAT = register("azalea_boat",
			EntityType.Builder.<AzaleaBoatEntity>of(AzaleaBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<AzaleaBoatChestEntity>> AZALEA_BOAT_CHEST = register("azalea_boat_chest",
			EntityType.Builder.<AzaleaBoatChestEntity>of(AzaleaBoatChestEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<MoobloomEntity>> MOOBLOOM = register("moobloom",
			EntityType.Builder.<MoobloomEntity>of(MoobloomEntity::new, MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(DetailsUpdateModMod.MODID, registryname))));
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		MoobloomEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(MOOBLOOM.get(), MoobloomEntity.createAttributes().build());
	}
}