package srpmixins.mixin.customphases;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import srpmixins.util.customphasemechanics.SRPSaveDataInterface;

@Mixin(ParasiteEventEntity.class)
public abstract class ParasiteEventEntityMixin {
    @Redirect(
            method = "spawnBeckonE",  // ← 移除 merge（不存在）
            at = @At(value = "INVOKE", target = "Lcom/dhanantry/scapeandrunparasites/world/SRPSaveData;get(Lnet/minecraft/world/World;I)Lcom/dhanantry/scapeandrunparasites/world/SRPSaveData;", remap = false),
            remap = false
    )
    private static SRPSaveData srpmixins_getPlayerData(World world, int dimId, @Local(argsOnly = true) EntityParasiteBase entityin) {
        return SRPSaveDataInterface.get(world, null, entityin.getPosition());
    }

    @Redirect(
            method = {"hijackEntity", "convertEntity", "convertEntityFeral"},
            at = @At(value = "INVOKE", target = "Lcom/dhanantry/scapeandrunparasites/world/SRPSaveData;get(Lnet/minecraft/world/World;I)Lcom/dhanantry/scapeandrunparasites/world/SRPSaveData;", remap = false),
            remap = false
    )
    private static SRPSaveData srpmixins_getPlayerData3(World world, int dimId, @Local(argsOnly = true) EntityLivingBase entityIn) {
        return SRPSaveDataInterface.get(world, null, entityIn.getPosition());
    }
}