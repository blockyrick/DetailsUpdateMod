package blockyrick.mod.details_update_mod.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.util.Prediction;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import javax.annotation.Nullable;

import blockyrick.mod.details_update_mod.network.DetailsUpdateModModVariables;
import blockyrick.mod.details_update_mod.init.DetailsUpdateModModBlocks;

@EventBusSubscriber
public class CatchFirefliesProcedure {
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
		double damage = 0;
		double effects = 0;
		if ((world instanceof Level _lvl0 && _lvl0.isBrightOutside()) == false && entity.getData(DetailsUpdateModModVariables.PLAYER_VARIABLES).special_key == 1
				&& (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(Identifier.parse("details_update_mod:glass_jars")))
				&& (world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(Identifier.parse("details_update_mod:fireflies_bushes")))) {
			if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.BLACK_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.BLACK_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.BLUE_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.BLUE_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.BROWN_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.BROWN_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.CYAN_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.CYAN_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.GRAY_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.GRAY_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.GREEN_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.GREEN_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.LIGHT_BLUE_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.LIGHT_BLUE_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.LIGHT_GRAY_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.LIGHT_GRAY_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.LIME_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.LIME_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.MAGENTA_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.MAGENTA_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.ORANGE_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.ORANGE_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.PINK_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.PINK_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.PURPLE_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.PURPLE_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.RED_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.RED_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.WHITE_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.WHITE_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DetailsUpdateModModBlocks.YELLOW_STAINED_GLASS_JAR.get().asItem()) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(DetailsUpdateModModBlocks.YELLOW_STAINED_FIREFLIES_GLASS_JAR.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				damage = 1;
				effects = 1;
			}
			if (effects == 1) {
				if (entity instanceof LivingEntity _entity)
					_entity.swing(InteractionHand.MAIN_HAND, SwingAnimation.DEFAULT, true);
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.beehive.work")), SoundSource.BLOCKS, (float) 0.8, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.beehive.work")), SoundSource.BLOCKS, (float) 0.8, 1, false);
					}
				}
				effects = 0;
			}
			if (!(entity instanceof Player _plr58 && _plr58.getAbilities().instabuild) && damage == 1) {
				(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).shrink(1);
				damage = 0;
			}
		}
	}
}