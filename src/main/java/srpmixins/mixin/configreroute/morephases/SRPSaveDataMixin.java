package srpmixins.mixin.configreroute.morephases;

import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import srpmixins.SRPMixinsPlugin;
import srpmixins.config.SRPMixinsConfigHandler;
import srpmixins.network.PhaseWarningOverhaul;
import srpmixins.util.customphasemechanics.SRPSaveDataInterface;

import java.util.UUID;

@Mixin(SRPSaveData.class)
public abstract class SRPSaveDataMixin {
    @Shadow(remap = false)
    public abstract byte getEvolutionPhase(int id);

    @Shadow(remap = false)
    public abstract boolean setEvolutionPhase(int id, byte in, boolean override, World worldIn);

    @Shadow(remap = false)
    public abstract boolean setTotalKills(int id, int in, boolean plus, World worldIn, boolean canChangePhase, int srcID);

    @WrapMethod(method = "checkKills", remap = false)
    private boolean srpmixins_checkKills(int dimId, int currPoints, World worldIn, byte currPhase, Operation<Boolean> original) {
        UUID playerUUID = SRPMixinsPlugin.areCustomPhasesEnabled() ? ((SRPSaveDataInterface) this).srpmixins$getUUID() : null;

        if (currPhase >= -1 && currPhase < SRPMixinsConfigHandler.morephases.maxEvolutionPhase && currPoints >= SRPMixinsConfigHandler.morephases.phaseKills[currPhase + 1]) {
            if (setEvolutionPhase(dimId, (byte) (currPhase + 1), false, worldIn)) {
                PhaseWarningOverhaul.alertOnePlayer(worldIn, playerUUID, SRPMixinsConfigHandler.morephases.phaseWarning[currPhase + 1], currPhase + 1);
                return false;
            }
        }
        else if (currPhase > 0 && currPhase <= SRPMixinsConfigHandler.morephases.maxEvolutionPhase && currPoints < SRPMixinsConfigHandler.morephases.phaseKills[currPhase]) {
            if (setEvolutionPhase(dimId, (byte) (currPhase - 1), false, worldIn)) {
                PhaseWarningOverhaul.alertOnePlayer(worldIn, playerUUID, "Phase decreased", -7);
                return true;
            }
        }
        return false;
    }

    @WrapMethod(method = "checkPhase", remap = false)
    private void srpmixins_checkPhase(int dimId, byte phase, World worldIn, Operation<Void> original) {
        if (phase == -1) {
            this.setTotalKills(dimId, -10, false, worldIn, true, 4);
        } else if (phase >= 0 && phase <= SRPMixinsConfigHandler.morephases.maxEvolutionPhase) {
            this.setTotalKills(dimId, SRPMixinsConfigHandler.morephases.phaseKills[phase], false, worldIn, true, 4);
        }
    }

    @WrapMethod(method = "getDelay", remap = false)
    private int srpmixins_getDelay(byte phase, Operation<Integer> original) {
        if (phase < 0 || phase > SRPMixinsConfigHandler.morephases.maxEvolutionPhase) return 0;
        return SRPMixinsConfigHandler.morephases.cooldownSeconds[phase];
    }
}
