package net.carbonmc.graphene.mixin.client.renderer.skip;

import com.mojang.blaze3d.opengl.GlCommandEncoder;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import net.carbonmc.graphene.config.CoolConfig;
import net.carbonmc.graphene.mixin.client.accessors.GLCommandEncoderAccessor;
import org.lwjgl.opengl.GL30;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;
import java.util.Objects;


@Mixin(RenderTarget.class)
public abstract class GameRendererMixin {

    @Shadow public int width;

    @Shadow public int height;

    @Shadow @Nullable public abstract GpuTexture getColorTexture();

    @Inject(
            method = "blitToScreen",
            at = @At("HEAD"),
            cancellable = true
    )
    private void graphene$fastBlit(CallbackInfo ci) {
        if (CoolConfig.fpsoo.get() == Boolean.FALSE) {
            return;
        }

        CommandEncoder target = RenderSystem.getDevice().createCommandEncoder();

        int srcFbo = 0;
        if(target instanceof GlCommandEncoder glCommandEncoder){
            srcFbo = ((GLCommandEncoderAccessor) glCommandEncoder).getReadFbo();
        }

        GlStateManager._glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, srcFbo);
        GlStateManager._glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, 0);

        GL30.glBlitFramebuffer(
                0, 0, width, height,
                0, 0, width, height,
                GL30.GL_COLOR_BUFFER_BIT,
                GL30.GL_NEAREST
        );

        GlStateManager._glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0);
        ci.cancel();
    }
}