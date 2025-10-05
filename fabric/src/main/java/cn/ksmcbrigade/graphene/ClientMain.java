package cn.ksmcbrigade.graphene;

import cn.ksmcbrigade.graphene.gui.ClothConfigScreenFactory;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

/**
 * &#064;Author: KSmc_brigade
 * &#064;Date: 2025/8/18 下午2:41
 */
public class ClientMain implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
    }

    public static Screen getConfigScreen(){
        return ClothConfigScreenFactory.create(Minecraft.getInstance().screen);
    }
}
