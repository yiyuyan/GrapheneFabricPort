package net.carbonmc.graphene.mixin.client.culling;

import com.mojang.blaze3d.vertex.PoseStack;
import net.carbonmc.graphene.engine.cull.RenderOptimizer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin<T extends Entity,S extends EntityRenderState> {
    /*@Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void onRender(S p_364816_, PoseStack p_114488_, MultiBufferSource p_114489_, int p_114490_, CallbackInfo ci) {
        if (RenderOptimizer.shouldSkipEntity((Entity) p_364816_)) {
            ci.cancel();
        }
    }*/
}