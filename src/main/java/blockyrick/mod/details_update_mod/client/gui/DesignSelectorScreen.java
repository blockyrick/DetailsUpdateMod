package blockyrick.mod.details_update_mod.client.gui;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import com.mojang.blaze3d.platform.InputConstants;

import blockyrick.mod.details_update_mod.world.inventory.DesignSelectorMenu;
import blockyrick.mod.details_update_mod.network.DesignSelectorButtonMessage;
import blockyrick.mod.details_update_mod.init.DetailsUpdateModModScreens;

public class DesignSelectorScreen extends AbstractContainerScreen<DesignSelectorMenu> implements DetailsUpdateModModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private EditBox design_chooser;
	private Button button_set;
	private static final Identifier BACKGROUND = Identifier.parse("details_update_mod:textures/screens/design_selector.png");

	public DesignSelectorScreen(DesignSelectorMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 176, 49);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		if (elementType == 0 && elementState instanceof String stringState) {
			if (name.equals("design_chooser"))
				design_chooser.setValue(stringState);
		}
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
		design_chooser.extractWidgetRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		int key = InputConstants.getKey(event).getValue();
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		if (design_chooser.isFocused())
			return design_chooser.keyPressed(event);
		return super.keyPressed(event);
	}

	@Override
	public void resize(int width, int height) {
		String design_chooserValue = design_chooser.getValue();
		super.resize(width, height);
		design_chooser.setValue(design_chooserValue);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		guiGraphics.text(this.font, Component.translatable("gui.details_update_mod.design_selector.label_chiseling_method_selector"), 19, 5, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		design_chooser = new EditBox(this.font, this.leftPos + 6, this.topPos + 21, 120, 20, Component.translatable("gui.details_update_mod.design_selector.design_chooser"));
		design_chooser.setMaxLength(8192);
		design_chooser.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "design_chooser", content, false);
		});
		design_chooser.setHint(Component.translatable("gui.details_update_mod.design_selector.design_chooser"));
		this.addWidget(this.design_chooser);
		button_set = Button.builder(Component.translatable("gui.details_update_mod.design_selector.button_set"), e -> {
			int x = DesignSelectorScreen.this.x;
			int y = DesignSelectorScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new DesignSelectorButtonMessage(0, x, y, z));
				DesignSelectorButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 129, this.topPos + 21, 40, 20).build();
		this.addRenderableWidget(button_set);
	}
}