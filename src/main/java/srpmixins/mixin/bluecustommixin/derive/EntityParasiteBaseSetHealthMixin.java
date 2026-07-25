package srpmixins.mixin.bluecustommixin.derive;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPCosmical;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import srpmixins.config.SRPMixinsConfigHandler;

@Mixin(EntityParasiteBase.class)
public class EntityParasiteBaseSetHealthMixin {
    @Inject(
            method = "attackEntityAsMobMinimum",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/EntityLivingBase;setHealth(F)V",
                    shift = At.Shift.BEFORE
            ),
            remap = false,
            cancellable = true
    )
    private void srpmixins_convertToNormalDamage(
            EntityLivingBase target,
            float MinimumDamage,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!SRPMixinsConfigHandler.custom.useNormalDamageForMinimum) {
            return;
        }

        float currentHealth = target.getHealth();

        float damage = 0.0F;
        if (target.isPotionActive(SRPPotions.VIRA_E)) {
            damage = MinimumDamage * (float)(target.getActivePotionEffect(SRPPotions.VIRA_E).getAmplifier() + 1);
        }
        damage += MinimumDamage;

        float absorption = target.getAbsorptionAmount();
        if (absorption > 0) {
            float remaining = damage;
            if (absorption >= remaining) {
                target.setAbsorptionAmount(absorption - remaining);
                target.setHealth(currentHealth);
                cir.setReturnValue(true);
                return;
            } else {
                target.setAbsorptionAmount(0);
                remaining -= absorption;
                target.attackEntityFrom(DamageSource.causeMobDamage((EntityLivingBase) (Object) this), remaining);
                cir.setReturnValue(true);
                return;
            }
        }

        target.attackEntityFrom(DamageSource.causeMobDamage((EntityLivingBase) (Object) this), damage);
        cir.setReturnValue(true);
    }
}
