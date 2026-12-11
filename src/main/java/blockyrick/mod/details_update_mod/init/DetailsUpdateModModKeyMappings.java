/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import com.mojang.blaze3d.platform.InputConstants;

import blockyrick.mod.details_update_mod.network.DetailsUpdateSpecialKeyMessage;

@EventBusSubscriber(Dist.CLIENT)
public class DetailsUpdateModModKeyMappings {
	public static final KeyMapping DETAILS_UPDATE_SPECIAL_KEY = new KeyMapping("key.details_update_mod.details_update_special_key",

			InputConstants.KEY_LCONTROL, KeyMapping.Category.GAMEPLAY) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new DetailsUpdateSpecialKeyMessage(0, 0));
				DetailsUpdateSpecialKeyMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				DETAILS_UPDATE_SPECIAL_KEY_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - DETAILS_UPDATE_SPECIAL_KEY_LASTPRESS);
				ClientPacketDistributor.sendToServer(new DetailsUpdateSpecialKeyMessage(1, dt));
				DetailsUpdateSpecialKeyMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	private static long DETAILS_UPDATE_SPECIAL_KEY_LASTPRESS = 0;

	@SubscribeEvent
	public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
		event.register(DETAILS_UPDATE_SPECIAL_KEY);
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class KeyEventListener {
		@SubscribeEvent
		public static void onClientTick(ClientTickEvent.Post event) {
			if (Minecraft.getInstance().gui.screen() == null) {
				DETAILS_UPDATE_SPECIAL_KEY.consumeClick();
			}
		}
	}
}