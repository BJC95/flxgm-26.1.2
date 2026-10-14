package net.fluxedmod.gnawedmajiks.entity.client;

import net.fluxedmod.gnawedmajiks.GnawedMajiks;
import net.fluxedmod.gnawedmajiks.entity.custom.PalacaqueEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class PalacaqueRenderer extends MobRenderer<PalacaqueEntity, PalacaqueRenderState, PalacaqueModel> {

    public PalacaqueRenderer(EntityRendererProvider.Context context) {
        super(context, new PalacaqueModel(context.bakeLayer(ModModelLayerLocations.PALACAQUE)), 1.5f);
    }

    @Override
    public Identifier getTextureLocation(PalacaqueRenderState state) {
        return Identifier.fromNamespaceAndPath(GnawedMajiks.MOD_ID, "textures/entity/palacaque.png");
    }

    @Override
    public PalacaqueRenderState createRenderState() {
        return new PalacaqueRenderState();
    }

    @Override
    public void extractRenderState(PalacaqueEntity entity, PalacaqueRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }
}
