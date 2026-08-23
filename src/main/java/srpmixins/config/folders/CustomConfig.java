package srpmixins.config.folders;

import net.minecraftforge.common.config.Config;

public class CustomConfig {
    @Config.Comment("Disable darkness immunity for Cosmical/Derived entities (Heblu(Draconite), Kirin, etc.).")
    @Config.Name("disableDarknessImmunity")
    @Config.RequiresMcRestart
    public boolean disableDarknessImmunity = true;

    @Config.Comment("Disable derived Parasites' instant-clear ability on player's all positive effects")
    @Config.Name("disableEffectClear")
    @Config.RequiresMcRestart
    public boolean skipSurvivalPlayersEffectClear = true;

    @Config.Comment("Remove VOMIT's screen overlay effect(only client side).")
    @Config.Name("removeVomitScreenEffect")
    public boolean disableVomitScreenEffect = true;

    @Config.Comment("Disable DISTORTED_ENLIGHTENMENT effect when wearing full Sentient Armor.")
    @Config.Name("DisableDistortedEnlightenmentWithSentientArmor")
    public boolean disableDistortedEnlightenmentWithSentientArmor = true;

    @Config.Comment("Fix those bad effects deliberately marked as neutral buff(COTH,Feral,etc.), causing potion sickness")
    @Config.Name("MakePotionsBad")
    public boolean makePotionsBad = true;

    @Config.Comment("Custom the DistortedEnlightenment Bonus Value")
    @Config.Name("CustomDistortedEnlightenmentValue")
    public float customDistortedEnlightenmentValue = 2.0F;

}
