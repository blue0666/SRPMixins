package srpmixins.mixin.cothtweaks;

import com.dhanantry.scapeandrunparasites.potion.PotionCOTH;
import com.dhanantry.scapeandrunparasites.potion.SRPEffectBase;
import net.minecraft.entity.EntityLivingBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import srpmixins.handlers.CothNoDropsOnConversion;

@Mixin(PotionCOTH.class)
public abstract class CothCallsOnDeath {
    @Inject(
            method = "effectCOTHTransform",
            at = @At(value = "INVOKE", target = "Lcom/dhanantry/scapeandrunparasites/util/ParasiteEventEntity;spawnInsider(Lnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/world/World;Lnet/minecraft/nbt/NBTTagCompound;)V", shift = At.Shift.AFTER),
            remap = false
    )
    private void srpmixins_callOnDeath_spawnInsider(EntityLivingBase entity, int duration, boolean tickFlag, boolean flagPr, boolean insider, CallbackInfoReturnable<Boolean> cir){
        if(entity != null && entity.isDead){
            entity.getCombatTracker().trackDamage(CothNoDropsOnConversion.COTH, entity.getHealth(), entity.getHealth());
            entity.onDeath(CothNoDropsOnConversion.COTH);
        }
    }

    @Inject(
            method = "effectCOTHTransform",
            at = @At(value = "INVOKE", target = "Lcom/dhanantry/scapeandrunparasites/util/ParasiteEventEntity;convertEntity(Lnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/nbt/NBTTagCompound;Z[Ljava/lang/String;)V", shift = At.Shift.AFTER),
            remap = false
    )
    private void srpmixins_callOnDeath_convertEntity(EntityLivingBase entity, int duration, boolean tickFlag, boolean flagPr, boolean insider, CallbackInfoReturnable<Boolean> cir){
        if(entity != null && entity.isDead){
            entity.getCombatTracker().trackDamage(CothNoDropsOnConversion.COTH, entity.getHealth(), entity.getHealth());
            entity.onDeath(CothNoDropsOnConversion.COTH);
        }
    }
}
