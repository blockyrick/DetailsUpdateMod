package blockyrick.mod.details_update_mod.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import blockyrick.mod.details_update_mod.DetailsUpdateModMod;

public class AliveItem extends Item {
	public AliveItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE).stacksTo(1).jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath(DetailsUpdateModMod.MODID, "alive"))));
	}
}