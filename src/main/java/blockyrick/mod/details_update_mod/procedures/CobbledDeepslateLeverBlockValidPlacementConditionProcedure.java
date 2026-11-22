package blockyrick.mod.details_update_mod.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class CobbledDeepslateLeverBlockValidPlacementConditionProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		boolean placement = false;
		if (world.getBlockState(BlockPos.containing(x, y - 1, z)).canOcclude()) {
			placement = true;
		} else if (world.getBlockState(BlockPos.containing(x - 1, y, z)).canOcclude()) {
			placement = true;
		} else if (world.getBlockState(BlockPos.containing(x + 1, y, z)).canOcclude()) {
			placement = true;
		} else if (world.getBlockState(BlockPos.containing(x, y, z + 1)).canOcclude()) {
			placement = true;
		} else if (world.getBlockState(BlockPos.containing(x, y, z - 1)).canOcclude()) {
			placement = true;
		} else if (world.getBlockState(BlockPos.containing(x, y + 1, z)).canOcclude()) {
			placement = true;
		}
		return placement;
	}
}