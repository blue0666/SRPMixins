package srpmixins.mixin.adaptationoverhaul;

import com.dhanantry.scapeandrunparasites.util.handlers.SRPEventHandlerBus;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.ArrayList;
import java.util.Random;


@Mixin(SRPEventHandlerBus.class)
public abstract class ArmorAdaptationCancel {
    @Redirect(
            method = "playerArmor",
            at = @At(value = "INVOKE", target = "Lcom/dhanantry/scapeandrunparasites/util/handlers/SRPEventHandlerBus;hasResistance(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;ZLjava/util/Random;B)I"),
            remap = false
    )
    private int srpmixins_cancelResistance(SRPEventHandlerBus instance, String damage, ArrayList<String> resistanceS, ArrayList<Integer> resistanceI, boolean stage, Random rand, byte type) {
        return 0; // 直接返回 0，完全跳过护甲适应检查
    }
}
