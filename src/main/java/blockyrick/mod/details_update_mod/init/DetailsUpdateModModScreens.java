/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import blockyrick.mod.details_update_mod.client.gui.*;

@EventBusSubscriber(Dist.CLIENT)
public class DetailsUpdateModModScreens {
	@SubscribeEvent
	public static void clientLoad(RegisterMenuScreensEvent event) {
		event.register(DetailsUpdateModModMenus.IRON_PLATE_PIPE_GUI.get(), IronPlatePipeGuiScreen::new);
		event.register(DetailsUpdateModModMenus.WAXED_COPPER_PIPE_GUI.get(), WaxedCopperPipeGuiScreen::new);
		event.register(DetailsUpdateModModMenus.WAXED_EXPOSED_COPPER_PIPE_GUI.get(), WaxedExposedCopperPipeGuiScreen::new);
		event.register(DetailsUpdateModModMenus.WAXED_WEATHERED_COPPER_PIPE_GUI.get(), WaxedWeatheredCopperPipeGuiScreen::new);
		event.register(DetailsUpdateModModMenus.WAXED_OXIDIZED_COPPER_PIPE_GUI.get(), WaxedOxidizedCopperPipeGuiScreen::new);
		event.register(DetailsUpdateModModMenus.DESIGN_SELECTOR.get(), DesignSelectorScreen::new);
		event.register(DetailsUpdateModModMenus.ACACIA_BARREL_GUI.get(), AcaciaBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.AZALEA_BARREL_GUI.get(), AzaleaBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.BIRCH_BARREL_GUI.get(), BirchBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.CORK_OAK_BARREL_GUI.get(), CorkOakBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.CHERRY_BARREL_GUI.get(), CherryBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.CRIMSON_BARREL_GUI.get(), CrimsonBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.DARK_OAK_BARREL_GUI.get(), DarkOakBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.JUNGLE_BARREL_GUI.get(), JungleBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.MANGROVE_BARREL_GUI.get(), MangroveBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.OAK_BARREL_GUI.get(), OakBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.PALE_OAK_BARREL_GUI.get(), PaleOakBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.SPOOKY_WEEPING_WILLOW_BARREL_GUI.get(), SpookyWeepingWillowBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.WARPED_BARREL_GUI.get(), WarpedBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.WINDY_CYPRESS_BARREL_GUI.get(), WindyCypressBarrelGuiScreen::new);
		event.register(DetailsUpdateModModMenus.POPLAR_BARREL_GUI.get(), PoplarBarrelGuiScreen::new);
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}
}