package srpmixins.mixin.bluecustommixin.derive;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPCosmical;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import srpmixins.config.SRPMixinsConfigHandler;

@Mixin(EntityPCosmical.class)
public class EntityPCosmicalEffectClearMixin {
    @Redirect(
            method = "cosmicHacking",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/player/EntityPlayer;isCreative()Z",
                    ordinal = 0
            )
    )
    private boolean srpmixins_skipAllPlayers(EntityPlayer player) {
        if (SRPMixinsConfigHandler.custom.skipSurvivalPlayersEffectClear) {
            return true;
        }
        return player.isCreative();
    }
}
