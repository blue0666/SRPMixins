package srpmixins.mixin.deterrenttweaks;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPStationaryArchitect;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityPStationaryArchitect.class)
public abstract class BeckonInfestationFix {
    @WrapOperation(
            method = "onDeath",
            at = @At(value = "INVOKE", target = "Lcom/dhanantry/scapeandrunparasites/util/ParasiteEventEntity;getRSchance(Lnet/minecraft/world/World;)D", remap = false),
            remap = false
    )
    private double srpmixins_stopBlockReversion(World world, Operation<Double> original) {
        // Use non-evolution chance if evolution is disabled
        if(!SRPConfigSystems.useEvolution) return SRPConfigSystems.rschance;
        return original.call(world);
    }
}