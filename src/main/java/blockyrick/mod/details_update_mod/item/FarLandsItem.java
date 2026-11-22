package blockyrick.mod.details_update_mod.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import blockyrick.mod.details_update_mod.DetailsUpdateModMod;

public class FarLandsItem extends Item {
	public FarLandsItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).stacksTo(1).fireResistant().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath(DetailsUpdateModMod.MODID, "far_lands"))));
	}

	@Override
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}
}