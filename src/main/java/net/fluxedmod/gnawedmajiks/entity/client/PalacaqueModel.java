package net.fluxedmod.gnawedmajiks.entity.client;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class PalacaqueModel extends EntityModel<PalacaqueRenderState> {	private final ModelPart body;
    private final ModelPart teeth;
    private final ModelPart top;
    private final ModelPart bottom;
    private final ModelPart legL;
    private final ModelPart legR;

    private final KeyframeAnimation walkingAnimation;
    private final KeyframeAnimation idleAnimation;

    public PalacaqueModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.teeth = this.body.getChild("Teeth");
        this.top = this.teeth.getChild("top");
        this.bottom = this.teeth.getChild("bottom");
        this.legL = root.getChild("legL");
        this.legR = root.getChild("legR");

        walkingAnimation = PalacaqueAnimation.WALK.bake(root);
        idleAnimation = PalacaqueAnimation.IDLE.bake(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-12.0F, -7.5F, -7.0F, 24.0F, 15.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 7.5F, 0.0F));

        PartDefinition Teeth = body.addOrReplaceChild("Teeth", CubeListBuilder.create(), PartPose.offset(-10.0F, 9.5F, 0.0F));

        PartDefinition top = Teeth.addOrReplaceChild("top", CubeListBuilder.create().texOffs(40, 55).addBox(-10.0F, 0.0F, 0.0F, 20.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, -15.0F, -7.0F, -0.0436F, 0.0F, 0.0F));

        PartDefinition bottom = Teeth.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(10.0F, -4.0F, -7.25F));

        PartDefinition cube_r1 = bottom.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 55).addBox(-10.0F, -6.0F, 0.0F, 20.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.25F, 0.0436F, 0.0F, 0.0F));

        PartDefinition legL = partdefinition.addOrReplaceChild("legL", CubeListBuilder.create().texOffs(32, 29).addBox(0.0F, -3.0F, -4.0F, 8.0F, 18.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(12.0F, 9.0F, 0.0F));

        PartDefinition legR = partdefinition.addOrReplaceChild("legR", CubeListBuilder.create().texOffs(0, 29).addBox(-8.0F, -3.0F, -4.0F, 8.0F, 18.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-12.0F, 9.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(PalacaqueRenderState state) {
        this.root.getAllParts().forEach(ModelPart::resetPose);

        this.walkingAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 2f, 2.5f);
        this.idleAnimation.apply(state.idleAnimationState, state.ageInTicks, 1f);
    }
}
