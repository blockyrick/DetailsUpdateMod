package blockyrick.mod.details_update_mod.procedures;

import net.minecraft.world.entity.Entity;

import blockyrick.mod.details_update_mod.network.DetailsUpdateModModVariables;

public class DetailsUpdateSpecialKeyOnKeyReleasedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			DetailsUpdateModModVariables.PlayerVariables _vars = entity.getData(DetailsUpdateModModVariables.PLAYER_VARIABLES);
			_vars.special_key = 0;
			_vars.markSyncDirty();
		}
	}
}