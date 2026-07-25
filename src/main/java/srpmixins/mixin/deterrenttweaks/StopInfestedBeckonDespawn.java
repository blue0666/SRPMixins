package srpmixins.mixin.deterrenttweaks;

import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.EntityVenkrol;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventWorld;
import com.dhanantry.scapeandrunparasites.util.convert.BeckonBlockInfestation;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BeckonBlockInfestation.class)
public abstract class StopInfestedBeckonDespawn {
    @WrapWithCondition(
            method = "spawnBeckonFromInfestation",
            at = @At(value = "INVOKE", target = "Lcom/dhanantry/scapeandrunparasites/entity/monster/deterrent/nexus/EntityVenkrol;cannotDespawn(Z)V", remap = false),
            remap = false
    )
    private static boolean srpmixins_stopInfestedBeckonDespawn(EntityVenkrol instance, boolean b){
        return false; // 感染方块生成的节点也可以自然消失
    }
}
