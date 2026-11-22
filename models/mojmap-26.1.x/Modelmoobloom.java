// Made by BlockyRick

public class Modelmoobloom<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "moobloom"), "main");
	private final ModelPart head;
	private final ModelPart flower4;
	private final ModelPart body;
	private final ModelPart flower3;
	private final ModelPart flower2;
	private final ModelPart flower;
	private final ModelPart leg1;
	private final ModelPart leg2;
	private final ModelPart leg3;
	private final ModelPart leg4;

	public Modelmoobloom(ModelPart root) {
		this.head = root.getChild("head");
		this.flower4 = this.head.getChild("flower4");
		this.body = root.getChild("body");
		this.flower3 = this.body.getChild("flower3");
		this.flower2 = this.body.getChild("flower2");
		this.flower = this.body.getChild("flower");
		this.leg1 = root.getChild("leg1");
		this.leg2 = root.getChild("leg2");
		this.leg3 = root.getChild("leg3");
		this.leg4 = root.getChild("leg4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-4.0F, -4.0F, -6.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(4.0F, -5.0F, -5.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-5.0F, -5.0F, -5.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1, 33)
						.addBox(-3.0F, 1.0F, -7.0F, 6.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 4.0F, -8.0F));

		PartDefinition flower4 = head.addOrReplaceChild("flower4", CubeListBuilder.create(),
				PartPose.offsetAndRotation(1.0429F, -6.5F, -3.4571F, -3.1416F, 0.0F, 3.1416F));

		PartDefinition cube_r1 = flower4.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(2, 42).addBox(-3.0F, -7.0F, -1.0F, 4.0F, 7.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0429F, 3.5F, 1.4571F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r2 = flower4.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(2, 42).addBox(-3.0F, -7.0F, -1.0F, 4.0F, 7.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.4571F, 3.5F, -0.0429F, 0.0F, 0.7854F, 0.0F));

		PartDefinition body = partdefinition.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(18, 4)
						.addBox(-6.0F, -10.0F, -7.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-2.0F, 2.0F, -8.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition flower3 = body.addOrReplaceChild("flower3", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-0.9571F, 4.5429F, 6.5F, -1.5708F, 0.0F, -3.1416F));

		PartDefinition cube_r3 = flower3.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(2, 42).addBox(-3.0F, -7.0F, -1.0F, 4.0F, 7.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0429F, 3.5F, 1.4571F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r4 = flower3.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(2, 42).addBox(-3.0F, -7.0F, -1.0F, 4.0F, 7.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.4571F, 3.5F, -0.0429F, 0.0F, 0.7854F, 0.0F));

		PartDefinition flower2 = body.addOrReplaceChild("flower2", CubeListBuilder.create(),
				PartPose.offsetAndRotation(4.5F, -2.5F, 2.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r5 = flower2.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(2, 42).addBox(-3.0F, -7.0F, -1.0F, 4.0F, 7.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.5F, 0.0F, 1.5F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r6 = flower2
				.addOrReplaceChild("cube_r6",
						CubeListBuilder.create().texOffs(2, 42).addBox(-3.0F, -7.0F, -1.0F, 4.0F, 7.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition flower = body.addOrReplaceChild("flower", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-1.5F, -6.5F, 3.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r7 = flower.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(2, 42).addBox(-3.0F, -7.0F, -1.0F, 4.0F, 7.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.5F, 0.0F, 1.5F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r8 = flower
				.addOrReplaceChild("cube_r8",
						CubeListBuilder.create().texOffs(2, 42).addBox(-3.0F, -7.0F, -1.0F, 4.0F, 7.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition leg1 = partdefinition.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(0, 16).addBox(
				-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 12.0F, 7.0F));

		PartDefinition leg2 = partdefinition.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(0, 16).addBox(
				-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 12.0F, 7.0F));

		PartDefinition leg3 = partdefinition.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(0, 16)
				.addBox(-2.0F, 0.0F, -1.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-4.0F, 12.0F, -6.0F));

		PartDefinition leg4 = partdefinition.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(0, 16).addBox(
				-2.0F, 0.0F, -1.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 12.0F, -6.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
		this.head.yRot = netHeadYaw / (180F / (float) Math.PI);
		this.head.xRot = headPitch / (180F / (float) Math.PI);
		this.leg1.xRot = Mth.cos(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
		this.leg4.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
		this.leg2.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
		this.leg3.xRot = Mth.cos(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
	}
}