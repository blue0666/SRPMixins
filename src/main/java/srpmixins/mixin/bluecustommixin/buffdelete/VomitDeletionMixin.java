package srpmixins.mixin.bluecustommixin.buffdelete;

import com.dhanantry.scapeandrunparasites.client.renderer.ScreenOverlayRenderer;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import srpmixins.config.SRPMixinsConfigHandler;

@Mixin(ScreenOverlayRenderer.class)
public class VomitDeletionMixin {
    @Inject(
            method = "renderOverlay",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/dhanantry/scapeandrunparasites/client/renderer/ScreenOverlayRenderer;screenEffectVomit(Lnet/minecraft/client/Minecraft;Lnet/minecraft/util/ResourceLocation;II)V",
                    shift = At.Shift.BEFORE
            ),
            remap = false,
            cancellable = true
    )
    private void srpmixins_removeVomitEffect(RenderGameOverlayEvent.Post event, CallbackInfo ci) {
        if (SRPMixinsConfigHandler.custom.disableVomitScreenEffect) {
            ci.cancel();
        }
    }
}
