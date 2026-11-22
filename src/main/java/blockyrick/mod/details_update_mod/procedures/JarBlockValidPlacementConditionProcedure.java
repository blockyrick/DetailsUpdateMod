package blockyrick.mod.details_update_mod.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.BlockPos;

public class JarBlockValidPlacementConditionProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		boolean placement = false;
		if (!(world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(Identifier.parse("details_update_mod:fireflies_bushes")))) {
			placement = true;
		} else if (!world.getBlockState(BlockPos.containing(x, y - 1, z)).canOcclude() && (world.getBlockState(BlockPos.containing(x, y + 1, z))).is(BlockTags.create(Identifier.parse("details_update_mod:chains_like")))
				&& (world.getBlockState(BlockPos.containing(x, y + 1, z))) == (blockStateWithEnum((world.getBlockState(BlockPos.containing(x, y + 1, z))), "axis", "y"))) {
			placement = true;
		}
		return placement;
	}

	private static BlockState blockStateWithEnum(BlockState blockState, String property, String newValue) {
		Property<?> prop = blockState.getBlock().getStateDefinition().getProperty(property);
		return prop instanceof EnumProperty ep && ep.getValue(newValue).isPresent() ? blockState.setValue(ep, (Enum) ep.getValue(newValue).get()) : blockState;
	}
}