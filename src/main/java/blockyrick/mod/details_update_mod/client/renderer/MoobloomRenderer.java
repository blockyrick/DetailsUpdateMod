package blockyrick.mod.details_update_mod.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.mojang.blaze3d.vertex.PoseStack;

import blockyrick.mod.details_update_mod.entity.MoobloomEntity;
import blockyrick.mod.details_update_mod.client.model.Modelmoobloom;

public class MoobloomRenderer extends MobRenderer<MoobloomEntity, LivingEntityRenderState, Modelmoobloom> {
	private final Identifier entityTexture = Identifier.parse("details_update_mod:textures/entities/moobloom.png");

	public MoobloomRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelmoobloom(context.bakeLayer(Modelmoobloom.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(MoobloomEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(state.ageScale, state.ageScale, state.ageScale);
	}
}