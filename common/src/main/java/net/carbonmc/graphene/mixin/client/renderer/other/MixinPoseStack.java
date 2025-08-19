package net.carbonmc.graphene.mixin.client.renderer.other;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

@Mixin(PoseStack.class)
public class MixinPoseStack {

    @Shadow @Final private List<PoseStack.Pose> poses;
    private final Deque<PoseStack.Pose> pool = new ArrayDeque<>();
    @Inject(method = "pushPose", at = @At("HEAD"), cancellable = true)
    private void onPush(CallbackInfo ci) {
        PoseStack.Pose top = this.poses.getLast();
        PoseStack.Pose reused = this.pool.pollLast();

        if (reused == null) {
            Matrix4f newPos = new Matrix4f().set(top.pose());
            Matrix3f newNorm = new Matrix3f().set(top.normal());
            reused = createPose(newPos, newNorm);
        } else {
            reused.pose().set(top.pose());
            reused.normal().set(top.normal());
        }

        this.poses.addLast(reused);
        ci.cancel();
    }
    @Inject(method = "popPose", at = @At("HEAD"), cancellable = true)
    private void onPop(CallbackInfo ci) {
        this.pool.addLast(this.poses.removeLast());
        ci.cancel();
    }
    private static PoseStack.Pose createPose(Matrix4f pose, Matrix3f normal) {
        try {
            PoseStack.Pose posed = new PoseStack.Pose();
            Field  p = posed.getClass().getDeclaredField("pose");
            Field n = posed.getClass().getDeclaredField("normal");
            p.setAccessible(true);
            n.setAccessible(true);
            p.set(posed,pose);
            n.set(posed,normal);
            return posed;
        } catch (Exception e) {
            throw new RuntimeException("Failed to create PoseStack.Pose", e);
        }
    }
}