package net.carbonmc.graphene.mixin.client.accessors;

import com.mojang.blaze3d.opengl.GlCommandEncoder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * &#064;Author: KSmc_brigade
 * &#064;Date: 2025/8/19 下午2:20
 */
@Mixin(GlCommandEncoder.class)
public interface GLCommandEncoderAccessor {
    @Accessor("readFbo")
    int getReadFbo();
}
