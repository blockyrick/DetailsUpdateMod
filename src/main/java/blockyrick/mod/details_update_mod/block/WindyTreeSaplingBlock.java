package blockyrick.mod.details_update_mod.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.util.random.WeightedList;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class WindyTreeSaplingBlock extends SaplingBlock {
	public static final TreeGrower TREE_GROWER = new TreeGrower("windy_cypress_sapling", WeightedList.of(getFeatureKey("details_update_mod:windy_tree_feature")), WeightedList.of(),
			WeightedList.of(getFeatureKey("details_update_mod:windy_tree_feature")), getFeatureKey("details_update_mod:windy_tree_feature"));

	public WindyTreeSaplingBlock(BlockBehaviour.Properties properties) {
		super(TREE_GROWER, properties.mapColor(MapColor.PLANT).randomTicks().sound(SoundType.AZALEA).instabreak().noCollision().pushReaction(PushReaction.POPPED));
	}

	private static ResourceKey<Feature> getFeatureKey(String feature) {
		return ResourceKey.create(Registries.FEATURE, Identifier.parse(feature));
	}
}