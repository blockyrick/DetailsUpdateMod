/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.registries.Registries;
import net.minecraft.client.Minecraft;

import java.util.Map;

import blockyrick.mod.details_update_mod.world.inventory.*;
import blockyrick.mod.details_update_mod.network.MenuStateUpdateMessage;
import blockyrick.mod.details_update_mod.DetailsUpdateModMod;

public class DetailsUpdateModModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(Registries.MENU, DetailsUpdateModMod.MODID);
	public static final DeferredHolder<MenuType<?>, MenuType<IronPlatePipeGuiMenu>> IRON_PLATE_PIPE_GUI = REGISTRY.register("iron_plate_pipe_gui", () -> IMenuTypeExtension.create(IronPlatePipeGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<WaxedCopperPipeGuiMenu>> WAXED_COPPER_PIPE_GUI = REGISTRY.register("waxed_copper_pipe_gui", () -> IMenuTypeExtension.create(WaxedCopperPipeGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<WaxedExposedCopperPipeGuiMenu>> WAXED_EXPOSED_COPPER_PIPE_GUI = REGISTRY.register("waxed_exposed_copper_pipe_gui", () -> IMenuTypeExtension.create(WaxedExposedCopperPipeGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<WaxedWeatheredCopperPipeGuiMenu>> WAXED_WEATHERED_COPPER_PIPE_GUI = REGISTRY.register("waxed_weathered_copper_pipe_gui",
			() -> IMenuTypeExtension.create(WaxedWeatheredCopperPipeGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<WaxedOxidizedCopperPipeGuiMenu>> WAXED_OXIDIZED_COPPER_PIPE_GUI = REGISTRY.register("waxed_oxidized_copper_pipe_gui", () -> IMenuTypeExtension.create(WaxedOxidizedCopperPipeGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<DesignSelectorMenu>> DESIGN_SELECTOR = REGISTRY.register("design_selector", () -> IMenuTypeExtension.create(DesignSelectorMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<AcaciaBarrelGuiMenu>> ACACIA_BARREL_GUI = REGISTRY.register("acacia_barrel_gui", () -> IMenuTypeExtension.create(AcaciaBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<AzaleaBarrelGuiMenu>> AZALEA_BARREL_GUI = REGISTRY.register("azalea_barrel_gui", () -> IMenuTypeExtension.create(AzaleaBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<BirchBarrelGuiMenu>> BIRCH_BARREL_GUI = REGISTRY.register("birch_barrel_gui", () -> IMenuTypeExtension.create(BirchBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<CorkOakBarrelGuiMenu>> CORK_OAK_BARREL_GUI = REGISTRY.register("cork_oak_barrel_gui", () -> IMenuTypeExtension.create(CorkOakBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<CherryBarrelGuiMenu>> CHERRY_BARREL_GUI = REGISTRY.register("cherry_barrel_gui", () -> IMenuTypeExtension.create(CherryBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<CrimsonBarrelGuiMenu>> CRIMSON_BARREL_GUI = REGISTRY.register("crimson_barrel_gui", () -> IMenuTypeExtension.create(CrimsonBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<DarkOakBarrelGuiMenu>> DARK_OAK_BARREL_GUI = REGISTRY.register("dark_oak_barrel_gui", () -> IMenuTypeExtension.create(DarkOakBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<JungleBarrelGuiMenu>> JUNGLE_BARREL_GUI = REGISTRY.register("jungle_barrel_gui", () -> IMenuTypeExtension.create(JungleBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<MangroveBarrelGuiMenu>> MANGROVE_BARREL_GUI = REGISTRY.register("mangrove_barrel_gui", () -> IMenuTypeExtension.create(MangroveBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<OakBarrelGuiMenu>> OAK_BARREL_GUI = REGISTRY.register("oak_barrel_gui", () -> IMenuTypeExtension.create(OakBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<PaleOakBarrelGuiMenu>> PALE_OAK_BARREL_GUI = REGISTRY.register("pale_oak_barrel_gui", () -> IMenuTypeExtension.create(PaleOakBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<SpookyWeepingWillowBarrelGuiMenu>> SPOOKY_WEEPING_WILLOW_BARREL_GUI = REGISTRY.register("spooky_weeping_willow_barrel_gui",
			() -> IMenuTypeExtension.create(SpookyWeepingWillowBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<WarpedBarrelGuiMenu>> WARPED_BARREL_GUI = REGISTRY.register("warped_barrel_gui", () -> IMenuTypeExtension.create(WarpedBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<WindyCypressBarrelGuiMenu>> WINDY_CYPRESS_BARREL_GUI = REGISTRY.register("windy_cypress_barrel_gui", () -> IMenuTypeExtension.create(WindyCypressBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<PoplarBarrelGuiMenu>> POPLAR_BARREL_GUI = REGISTRY.register("poplar_barrel_gui", () -> IMenuTypeExtension.create(PoplarBarrelGuiMenu::new));

	public interface MenuAccessor {
		Map<String, Object> getMenuState();

		Map<Integer, Slot> getSlots();

		default void sendMenuStateUpdate(Player player, int elementType, String name, Object elementState, boolean needClientUpdate) {
			getMenuState().put(elementType + ":" + name, elementState);
			if (player instanceof ServerPlayer serverPlayer) {
				PacketDistributor.sendToPlayer(serverPlayer, new MenuStateUpdateMessage(elementType, name, elementState));
			} else if (player.level().isClientSide()) {
				if (Minecraft.getInstance().gui.screen() instanceof DetailsUpdateModModScreens.ScreenAccessor accessor && needClientUpdate)
					accessor.updateMenuState(elementType, name, elementState);
				ClientPacketDistributor.sendToServer(new MenuStateUpdateMessage(elementType, name, elementState));
			}
		}

		default <T> T getMenuState(int elementType, String name, T defaultValue) {
			try {
				return (T) getMenuState().getOrDefault(elementType + ":" + name, defaultValue);
			} catch (ClassCastException e) {
				return defaultValue;
			}
		}
	}

	public interface BoundBlock {
		Class<? extends AbstractContainerMenu> getBoundMenuClass();
	}
}