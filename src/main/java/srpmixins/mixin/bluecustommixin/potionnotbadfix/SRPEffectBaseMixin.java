package srpmixins.mixin.bluecustommixin.potionnotbadfix;

import com.dhanantry.scapeandrunparasites.potion.SRPEffectBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import srpmixins.config.SRPMixinsConfigHandler;
import srpmixins.config.folders.CustomConfig;

@Mixin(SRPEffectBase.class)
public class SRPEffectBaseMixin {

    @ModifyArg(
            method = "<init>",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/potion/Potion;<init>(ZI)V"
            ),
            index = 0,
            remap = false
    )
    private static boolean srpmixins_forceBadEffect(boolean isBadEffect) {
        if (SRPMixinsConfigHandler.custom.makePotionsBad) {
            return true;
        }
        return isBadEffect;
    }
}