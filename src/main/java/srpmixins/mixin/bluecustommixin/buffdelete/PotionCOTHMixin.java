package srpmixins.mixin.bluecustommixin.buffdelete;

import com.dhanantry.scapeandrunparasites.potion.PotionCOTH;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PotionCOTH.class)
public class PotionCOTHMixin {
    @Inject(
            method = "effectCOTHextendDuration",
            at = @At("HEAD"),
            remap = false,
            cancellable = true
    )
    private void srpmixins_preventPlayerCOTHStacking(
            int duration, int durationCheck, EntityLivingBase entity,
            int amplifier, boolean flagPr, boolean origin, boolean evoPoints,
            CallbackInfo ci
    ) {
        if (entity instanceof EntityPlayer) {
            ci.cancel();
        }
    }
}
