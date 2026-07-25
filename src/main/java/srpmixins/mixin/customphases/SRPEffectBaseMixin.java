package srpmixins.mixin.customphases;

import com.dhanantry.scapeandrunparasites.potion.PotionCOTH;
import com.dhanantry.scapeandrunparasites.potion.PotionPrey;
import com.dhanantry.scapeandrunparasites.potion.SRPEffectBase;
import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import srpmixins.util.customphasemechanics.SRPSaveDataInterface;

@Mixin({PotionCOTH.class, PotionPrey.class})
public abstract class SRPEffectBaseMixin {
    @Redirect(
            method = "performEffect",
            at = @At(value = "INVOKE", target = "Lcom/dhanantry/scapeandrunparasites/world/SRPSaveData;get(Lnet/minecraft/world/World;I)Lcom/dhanantry/scapeandrunparasites/world/SRPSaveData;", remap = false),
            remap = false
    )
    public SRPSaveData srpmixins_getPlayerData(World world, int dimId, @Local(argsOnly = true) EntityLivingBase entity){
        return SRPSaveDataInterface.get(world, null, entity.getPosition());
    }
}