package net.carbonmc.graphene.mixin.client.lang;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.LanguageSelectScreen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.concurrent.CompletableFuture;

@Mixin(LanguageSelectScreen.class)
public abstract class uimixin extends OptionsSubScreen {

    public uimixin(Screen p_96284_, Options p_96285_, Component p_96286_) {
        super(p_96284_, p_96285_, p_96286_);
    }

    /*@Redirect(method = "init",at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/LanguageSelectScreen;addRenderableWidget(Lnet/minecraft/client/gui/components/events/GuiEventListener;)Lnet/minecraft/client/gui/components/events/GuiEventListener;",ordinal = 1))
    public <T extends GuiEventListener & Renderable & NarratableEntry> T notReloadResourcePacks(LanguageSelectScreen instance, T guiEventListener){
        if(guiEventListener instanceof Button button){
            final Button.OnPress fi = button.onPress;
            button.onPress = (p_96099_) -> {
                flang.langReload = true;
                fi.onPress(p_96099_);
            };
            this.addRenderableWidget(button);
        }
        return this.addRenderableWidget(guiEventListener);
    }*/

    @Redirect(method = "onDone",at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;reloadResourcePacks()Ljava/util/concurrent/CompletableFuture;"))
    public CompletableFuture<Void> reloadFont(Minecraft instance){
        instance.getLanguageManager().onResourceManagerReload(instance.getResourceManager());
        return CompletableFuture.allOf();
    }
}
