package blockyrick.mod.details_update_mod.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.tags.BlockTags;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import javax.annotation.Nullable;

import blockyrick.mod.details_update_mod.network.DetailsUpdateModModVariables;

@EventBusSubscriber
public class SeatingProcedureProcedure {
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
		if (!world.isClientSide()) {
			if (entity.getData(DetailsUpdateModModVariables.PLAYER_VARIABLES).special_key == 1 && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ItemStack.EMPTY.getItem()
					&& (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == ItemStack.EMPTY.getItem() && world.getBlockState(BlockPos.containing(x, y + 1, z)).canOcclude() == false
					&& world.getBlockState(BlockPos.containing(x, y + 2, z)).canOcclude() == false && world.getBlockState(BlockPos.containing(x, y, z)).canOcclude()
					&& (world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(Identifier.parse("details_update_mod:not_seats"))) == false) {
				if (entity instanceof LivingEntity _entity)
					_entity.swing(InteractionHand.MAIN_HAND, SwingAnimation.DEFAULT, true);
				if (world instanceof ServerLevel _level)
					_level.getServer().getCommands().performPrefixedCommand(
							new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
							("kill @e[type=armor_stand,tag=seat,x=" + x + ",y=" + y + ",z=" + z + ",distance=..1.5]"));
				if (((world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(Identifier.parse("minecraft:stairs")))
						|| (world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(Identifier.parse("minecraft:slabs")))) == true) {
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(
								new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
								("summon armor_stand " + (x + 0.5) + " " + (y + 0.5) + " " + (z + 0.5) + " {Tags:[\"seat\"],Invisible:1b,NoGravity:1b,Marker:1b}"));
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.level().getServer() != null) {
							_ent.level().getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null,
									LevelBasedPermissionSet.OWNER, _ent.level().getServer(), _ent), "ride @s mount @e[type=armor_stand,tag=seat,distance=..4,limit=1,sort=nearest]");
						}
					}
				} else {
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(
								new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
								("summon armor_stand " + (x + 0.5) + " " + (y + 1.01) + " " + (z + 0.5) + " {Tags:[\"seat\"],Invisible:1b,NoGravity:1b,Marker:1b}"));
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.level().getServer() != null) {
							_ent.level().getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null,
									LevelBasedPermissionSet.OWNER, _ent.level().getServer(), _ent), "ride @s mount @e[type=armor_stand,tag=seat,distance=..4,limit=1,sort=nearest]");
						}
					}
				}
			}
		}
	}
}