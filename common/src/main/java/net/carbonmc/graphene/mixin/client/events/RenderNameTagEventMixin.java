package net.carbonmc.graphene.mixin.client.events;

import net.carbonmc.graphene.client.ItemCountRenderer;
import net.carbonmc.graphene.client.TextR;
import net.minecraft.client.renderer.entity.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/**
 * &#064;Author:  KSmc_brigade
 * &#064;Date:  2025/8/18 下午2:20
 */
@Mixin(EntityRenderer.class)
public class RenderNameTagEventMixin {
    @ModifyArgs(method = "render",at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/EntityRenderer;renderNameTag(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"))
    private void modifyText(Args args){
        TextR textR = new TextR(args.get(1));
        ItemCountRenderer.onNameTagRender(args.get(0),textR);
        args.set(1,textR.text);
    }
}
