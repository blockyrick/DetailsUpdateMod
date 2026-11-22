package blockyrick.mod.details_update_mod.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import blockyrick.mod.details_update_mod.network.DetailsUpdateModModVariables;
import blockyrick.mod.details_update_mod.init.DetailsUpdateModModMenus;

public class DesignSelectorButtonClickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		{
			DetailsUpdateModModVariables.PlayerVariables _vars = entity.getData(DetailsUpdateModModVariables.PLAYER_VARIABLES);
			_vars.chiseling_method_global_number = parseDouble((entity instanceof Player _entity0 && _entity0.containerMenu instanceof DetailsUpdateModModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(0, "design_chooser", "") : "");
			_vars.markSyncDirty();
		}
		if (entity.getData(DetailsUpdateModModVariables.PLAYER_VARIABLES).chiseling_method_global_number <= 12) {
			if (entity instanceof Player _player)
				_player.closeContainer();
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(
						new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
						"title @p actionbar {\"text\":\"Design selected\",\"color\":\"white\"}");
		}
	}

	private static double parseDouble(String s) {
		try {
			return Double.parseDouble(s.trim());
		} catch (Exception e) {
			return 0;
		}
	}
}