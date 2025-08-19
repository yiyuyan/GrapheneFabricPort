package net.carbonmc.graphene.mixin.ex;

import net.minecraftforge.common.ForgeConfigSpec;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * &#064;Author: KSmc_brigade
 * &#064;Date: 2025/8/19 上午7:53
 */
@Mixin(value = ForgeConfigSpec.ConfigValue.class,remap = false)
public abstract class ForgeConfigSpecMixin<T> {
    @Shadow private ForgeConfigSpec spec;

    @Shadow public abstract T getDefault();

    @Inject(method = "get",at = @At("HEAD"),cancellable = true)
    private void get(CallbackInfoReturnable<T> cir){
        if(!this.spec.isLoaded()) cir.setReturnValue(this.getDefault());
    }
}
