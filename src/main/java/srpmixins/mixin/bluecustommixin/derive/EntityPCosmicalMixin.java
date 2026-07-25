package srpmixins.mixin.bluecustommixin.derive;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPCosmical;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import srpmixins.config.SRPMixinsConfigHandler;

@Mixin(EntityPCosmical.class)
public abstract class EntityPCosmicalMixin {

    @ModifyExpressionValue(
            method = "attackEntityFrom",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/World;getLightBrightness(Lnet/minecraft/util/math/BlockPos;)F",
                    ordinal = 0
            )
    )
    private float srpmixins_overrideLightBrightness(float original) {
        System.out.println("12345");
        if (SRPMixinsConfigHandler.custom.disableDarknessImmunity) {
            return 100.0F;
        }
        return original;
    }

    @ModifyExpressionValue(
            method = "attackEntityFrom",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/World;getLightFor(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I",
                    ordinal = 0
            )
    )
    private int srpmixins_overrideLightFor(int original) {
        if (SRPMixinsConfigHandler.custom.disableDarknessImmunity) {
            return 100;
        }
        return original;
    }
}
