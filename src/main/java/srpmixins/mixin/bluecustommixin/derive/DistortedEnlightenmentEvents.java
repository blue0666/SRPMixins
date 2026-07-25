package srpmixins.mixin.bluecustommixin.derive;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(com.dhanantry.scapeandrunparasites.potion.DistortedEnlightenmentEvents.class)
public class DistortedEnlightenmentEvents {
    @ModifyConstant(
            method = "onLivingHurt",
            constant = @Constant(floatValue = 5.0F),
            remap = false
    )
    private static float srpmixins_reduceDraconiteMultiplier(float original) {
        return 2.0F;
    }
}
