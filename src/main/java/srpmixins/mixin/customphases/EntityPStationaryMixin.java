package srpmixins.mixin.customphases;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPStationary;
import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import srpmixins.util.customphasemechanics.SRPSaveDataInterface;

@Mixin(EntityPStationary.class)
public abstract class EntityPStationaryMixin extends Entity {
    public EntityPStationaryMixin(World worldIn) {
        super(worldIn);
    }

    @Redirect(
            method = "onDeathDislo",  // ← 改成 onDeathDislo
            at = @At(value = "INVOKE", target = "Lcom/dhanantry/scapeandrunparasites/world/SRPSaveData;get(Lnet/minecraft/world/World;I)Lcom/dhanantry/scapeandrunparasites/world/SRPSaveData;", remap = false),
            remap = false
    )
    public SRPSaveData srpmixins_getPlayerData(World world, int dimId){
        return SRPSaveDataInterface.get(world, null, this.getPosition());
    }
}