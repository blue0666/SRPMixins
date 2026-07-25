package srpmixins.config.folders;

import fermiumbooter.annotations.MixinConfig;
import net.minecraftforge.common.config.Config;
import srpmixins.SRPMixins;

@MixinConfig(name = SRPMixins.MODID)
public class MorePhasesConfig {
    @Config.Comment({
            "SRP uses a fixed max phase of 10. Increase or decrease it with this value.",
            "If using this for the first time, the SRPMixins config will look awful on first start, fixes itself on restart.",
            "Using this will disable the base SRP configs for the values that are listed here.",
            "If you want to modify the \"Max Phase\" your best workflow is to enable this first, start the game, close it, then change max phase and only then modify the then filled lists here."
    })
    @Config.Name("Enable More Phases")
    @Config.RequiresMcRestart
    @MixinConfig.MixinToggle(lateMixin = "mixins.srpmixins.morephases.json", defaultValue = false)
    public boolean enableMorePhases = false;

    @Config.Comment("SRP uses a fixed max phase of 10. Increase or decrease it with this value.")
    @Config.Name("Max Phase")
    public byte maxEvolutionPhase = 10;
    
    //Points
    @Config.Comment("Number of points required to reach each phase (first entry for phase 0). Clear this list if you want SRPMixins to re-copy over your SRP config values.")
    @Config.Name("Phase Points")
    public int[] phaseKills = {};

    @Config.Comment("Each second the killcount of each parasite will go up by this amount for each phase (first entry for phase 0)")
    @Config.Name("Phase Killcount Plus")
    public double[] phaseKillCountPlus = {};

    @Config.Comment("Message sent to all players in the current world when parasites reach each Phase (first entry for phase 0)")
    @Config.Name("Phase Warning Message")
    public String[] phaseWarning = {};

    @Config.Comment("Parasites will not be able to earn points until this time (seconds) has passed after a phase has started, working like a lure cooldown (first entry for phase 0)")
    @Config.Name("Phase Delay")
    public int[] cooldownSeconds = {};

    @Config.Comment("Number of points gained when skipping the night (first entry for phase 0)")
    @Config.Name("Sleep Penalty")
    public int[] sleepPenalty = {};
    
    //Spawning
    @Config.Comment("Only used if Custom Phase Spawner is disabled, otherwise the spawn list is used. If a parasite type ID is less than or equal to this number, the parasite will not spawn (first entry for phase 0)")
    @Config.Name("Spawning - Minimum Parasite Type ID")
    public int[] phaseMinParasiteID = {};

    @Config.Comment("Only used if Custom Phase Spawner is disabled, otherwise the spawn list is used. If a parasite type ID is equal to or greater than this number, the parasite will not spawn (first entry for phase 0)")
    @Config.Name("Spawning - Maximum Parasite Type ID")
    public int[] phaseMaxParasiteID = {};

    @Config.Comment("List for parasites that will spawn at each phase. Pattern: [startPhase - endPhase, otherPhase, anotherPhase, etc]; modid:mobname; minGroupCount; maxGroupCount; weight")
    @Config.Name("Spawning - Phase Spawn List")
    public String[] phaseSpawnList = {
            "[0 - 2]; srparasites:buglin;2;6;30",
            "[1 - 5]; srparasites:rupter;3;6;30",
            "[2 - 4]; srparasites:sim_bigspider;3;5;25",
            "[2 - 4]; srparasites:sim_human;3;5;25",
            "[2 - 4]; srparasites:sim_cow;3;5;25",
            "[2 - 4]; srparasites:sim_sheep;3;5;25",
            "[2 - 4]; srparasites:sim_wolf;3;5;25",
            "[2 - 4]; srparasites:sim_pig;3;5;25",
            "[2 - 4]; srparasites:sim_villager;3;5;25",
            "[2 - 4]; srparasites:sim_adventurer;3;5;25",
            "[2 - 4]; srparasites:sim_horse;3;5;25",
            "[2 - 4]; srparasites:sim_bear;3;5;25",
            "[3 - 4]; srparasites:sim_enderman;1;1;1",
            "[4 - 6]; srparasites:pri_longarms;2;3;15",
            "[4 - 6]; srparasites:pri_manducater;2;3;15",
            "[4 - 6]; srparasites:pri_reeker;2;3;15",
            "[4 - 6]; srparasites:pri_yelloweye;2;3;15",
            "[4 - 6]; srparasites:pri_summoner;2;3;15",
            "[4 - 6]; srparasites:pri_bolster;2;3;15",
            "[4 - 6]; srparasites:pri_arachnida;2;3;15",
            "[4 - 6]; srparasites:thrall;3;5;25",
            "[4 - 5]; srparasites:sim_squid;1;4;20",
            "[5 - 8]; srparasites:fer_human;4;5;25",
            "[5 - 8]; srparasites:fer_cow;3;6;25",
            "[5 - 8]; srparasites:fer_sheep;4;5;25",
            "[5 - 8]; srparasites:fer_pig;3;5;25",
            "[5 - 8]; srparasites:fer_villager;3;5;25",
            "[5 - 8]; srparasites:fer_horse;3;5;25",
            "[5 - 8]; srparasites:fer_enderman;3;5;15",
            "[5 - 8]; srparasites:mar_human;3;4;15",
            "[5 - 8]; srparasites:mar_cow;3;6;15",
            "[5 - 8]; srparasites:mar_sheep;3;4;15",
            "[5 - 8]; srparasites:mar_villager;3;4;15",
            "[5 - 8]; srparasites:mar_bear;3;4;15",
            "[5 - 8]; srparasites:mar_enderman;2;3;15",
            "[6 - 8]; srparasites:mangler;3;6;30",
            "[6 - 8, 10]; srparasites:ada_longarms;2;3;15",
            "[6 - 8, 10]; srparasites:ada_manducater;2;3;15",
            "[6 - 8, 10]; srparasites:ada_reeker;2;3;15",
            "[6 - 8, 10]; srparasites:ada_yelloweye;2;3;15",
            "[6 - 8, 10]; srparasites:ada_summoner;2;3;15",
            "[6 - 8, 10]; srparasites:ada_bolster;2;3;15",
            "[6 - 8, 10]; srparasites:ada_arachnida;2;3;15",
            "[7]; srparasites:overseer;1;2;15",
            "[7]; srparasites:vigilante;1;2;15",
            "[7]; srparasites:warden;1;1;15",
            "[7]; srparasites:bomber_light;1;3;15",
            "[7]; srparasites:marauder;1;1;10",
            "[7 - 8]; srparasites:grunt;2;3;20",
            "[7]; srparasites:monarch;1;2;15",
            "[8 - 10]; srparasites:hostii;1;2;15",
            "[8 - 10]; srparasites:vigilante;1;2;10",
            "[8 - 10]; srparasites:bomber_light;1;3;10",
            "[8 - 10]; srparasites:marauder;1;2;10",
            "[8 - 10]; srparasites:monarch;1;2;10",
            "[8]; srparasites:bomber_heavy;1;1;1",
            "[8]; srparasites:wraith;1;1;1",
            "[8]; srparasites:bogle;1;1;1",
            "[8]; srparasites:haunter;1;1;1",
            "[8]; srparasites:carrier_colony;1;1;1",
            "[8]; srparasites:sim_dragone;1;1;4",
            "[8]; srparasites:anc_dreadnaut;1;1;4",
            "[8]; srparasites:anc_overlord;1;1;4",
            "[8]; srparasites:draconite;1;1;5",
            "[8]; srparasites:kirin;1;1;5",
            "[9 - 10]; srparasites:fer_enderman;3;5;30",
            "[9 - 10]; srparasites:mangler;3;6;15",
            "[9]; srparasites:ada_longarms;2;3;20",
            "[9]; srparasites:ada_manducater;2;3;20",
            "[9]; srparasites:ada_reeker;2;3;20",
            "[9]; srparasites:ada_yelloweye;2;3;20",
            "[9]; srparasites:ada_summoner;2;3;20",
            "[9]; srparasites:ada_bolster;2;3;20",
            "[9]; srparasites:ada_arachnida;2;3;20",
            "[9 - 10]; srparasites:warden;1;2;10",
            "[9 - 10]; srparasites:overseer;1;2;10",
            "[9]; srparasites:grunt;6;10;20",
            "[9]; srparasites:bomber_heavy;1;2;5",
            "[9]; srparasites:wraith;1;2;5",
            "[9]; srparasites:bogle;1;2;5",
            "[9]; srparasites:haunter;1;2;5",
            "[9]; srparasites:carrier_colony;1;2;5",
            "[9]; srparasites:sim_dragone;1;1;1",
            "[9]; srparasites:anc_dreadnaut;1;1;1",
            "[9]; srparasites:anc_overlord;1;1;1",
            "[10]; srparasites:bomber_heavy;1;1;5",
            "[10]; srparasites:wraith;1;1;5",
            "[10]; srparasites:bogle;1;1;5",
            "[10]; srparasites:haunter;1;1;5",
            "[10]; srparasites:carrier_colony;1;1;5",
            "[10]; srparasites:sim_dragone;1;1;5",
            "[10]; srparasites:anc_dreadnaut;1;1;5",
            "[10]; srparasites:anc_overlord;1;1;5",
            "[11]; srparasites:sim_human; 3; 5; 10",
            "[11]; srparasites:sim_bear; 1; 1; 10",
            "[11]; srparasites:sim_cow; 1; 3; 10",
            "[11]; srparasites:sim_sheep; 1; 3; 10",
            "[11]; srparasites:sim_wolf; 3; 6; 10",
            "[11]; srparasites:sim_pig; 3; 6; 10",
            "[11]; srparasites:sim_villager; 3; 6; 10",
            "[11]; srparasites:sim_horse; 3; 6; 10",
            "[11]; srparasites:sim_squid; 2; 3; 10",
            "[11]; srparasites:sim_adventurer; 3; 6; 10",
            "[11]; srparasites:sim_bigspider; 1; 1; 10",
            "[11]; srparasites:sim_enderman; 1; 1; 5",
            "[11]; srparasites:incompleteform_small; 2; 5; 10",
            "[11]; srparasites:incompleteform_medium; 2; 5; 10",
            "[11]; srparasites:host; 1; 1; 10",
            "[11]; srparasites:crux; 1; 1; 10",
            "[11]; srparasites:heed; 1; 1; 10",
            "[11]; srparasites:hostii; 1; 1; 15",
            "[11]; srparasites:thrall; 1; 1; 15",
            "[11]; srparasites:mangler; 1; 1; 20",
            "[11]; srparasites:rupter; 3; 6; 5",
            "[11]; srparasites:carrier_flying; 1; 2; 15",
            "[11]; srparasites:carrier_light; 1; 2; 10",
            "[11]; srparasites:carrier_heavy; 1; 2; 10",
            "[11]; srparasites:fer_cow; 3; 6; 15",
            "[11]; srparasites:fer_horse; 3; 6; 15",
            "[11]; srparasites:fer_human; 3; 6; 15",
            "[11]; srparasites:fer_pig; 3; 6; 15",
            "[11]; srparasites:fer_sheep; 3; 6; 15",
            "[11]; srparasites:fer_villager; 3; 6; 15",
            "[11]; srparasites:fer_bear; 3; 6; 15",
            "[11]; srparasites:fer_wolf; 3; 6; 15",
            "[11]; srparasites:fer_enderman; 1; 2; 5",
            "[11]; srparasites:mar_cow; 3; 6; 10",
            "[11]; srparasites:mar_human; 3; 6; 10",
            "[11]; srparasites:mar_sheep; 3; 6; 10",
            "[11]; srparasites:mar_villager; 3; 6; 10",
            "[11]; srparasites:mar_bear; 3; 6; 10",
            "[11]; srparasites:mar_enderman; 1; 2; 5",
            "[11]; srparasites:pri_manducater; 1; 2; 15",
            "[11]; srparasites:pri_longarms; 1; 2; 15",
            "[11]; srparasites:pri_devourer; 1; 2; 15",
            "[11]; srparasites:pri_yelloweye; 1; 2; 15",
            "[11]; srparasites:pri_reeker; 1; 2; 15",
            "[11]; srparasites:pri_bolster; 1; 2; 15",
            "[11]; srparasites:pri_tozoon; 1; 2; 15",
            "[11]; srparasites:pri_arachnida; 1; 2; 15",
            "[11]; srparasites:pri_vermin; 1; 2; 15",
            "[11]; srparasites:pri_summoner; 1; 2; 15",
            "[11]; srparasites:pri_viscera; 1; 2; 15",
            "[11]; srparasites:pri_burrower; 1; 2; 15",
            "[11]; srparasites:ada_manducater; 1; 3; 25",
            "[11]; srparasites:ada_longarms; 1; 3; 25",
            "[11]; srparasites:ada_reeker; 1; 3; 25",
            "[11]; srparasites:ada_yelloweye; 1; 3; 25",
            "[11]; srparasites:ada_bolster; 1; 3; 25",
            "[11]; srparasites:ada_arachnida; 1; 3; 25",
            "[11]; srparasites:ada_summoner; 1; 3; 25",
            "[11]; srparasites:ada_viscera; 1; 3; 25",
            "[11]; srparasites:ada_devourer; 1; 3; 25",
            "[11]; srparasites:ada_vermin; 1; 3; 25",
            "[11]; srparasites:hi_golem; 1; 3; 25",
            "[11]; srparasites:hi_blaze; 1; 3; 25",
            "[11]; srparasites:hi_skeleton; 1; 3; 25",
            "[11]; srparasites:abo_bodies; 1; 3; 25",
            "[11]; srparasites:overseer; 1; 1; 5",
            "[11]; srparasites:vigilante; 2; 2; 5",
            "[11]; srparasites:warden; 1; 1; 5",
            "[11]; srparasites:bomber_light; 2; 2; 10",
            "[11]; srparasites:marauder; 1; 1; 5",
            "[11]; srparasites:grunt; 3; 6; 5",
            "[11]; srparasites:monarch; 1; 1; 5",
            "[11]; srparasites:bomber_heavy; 1; 2; 2",
            "[11]; srparasites:wraith; 1; 2; 2",
            "[11]; srparasites:bogle; 1; 2; 2",
            "[11]; srparasites:haunter; 1; 2; 2",
            "[11]; srparasites:carrier_colony; 1; 2; 2",
            "[11]; srparasites:airscrew; 1; 2; 2",
            "[11]; srparasites:anc_overlord; 1; 1; 1",
            "[11]; srparasites:anc_dreadnaut; 1; 1; 1",
            "[11]; srparasites:sim_dragone; 1; 1; 1",
            "[11]; srparasites:kirin; 1; 1; 2",
            "[11]; srparasites:draconite; 1; 1; 2"
    };

    //Beckons
    @Config.Comment("Chance to spawn a Beckon when a parasite is killed (first entry for phase 0)")
    @Config.Name("Reinforcement System Chance")
    public double[] reinforcementSystemChance = {};

    @Config.Comment("Chance for nexus parasites to fail to grow (first entry for phase 0). Each line has pattern chanceStage1; chanceStage2; chanceStage3")
    @Config.Name("Nexus Grow Stun Chance")
    public String[] nexusGrowPenalty = {};

    @Config.Comment("One in X to spawn a Beckon on Infested Block Residue (first entry for phase 0)")
    @Config.Name("Odds Residue Spawns Beckon")
    public int[] phaseResidue = {};

    //Scents
    @Config.Comment("Death bonus value used if Collective Consciousness is enabled (first entry for phase 0)")
    @Config.Name("Scent Death Bonus")
    public int[] phaseScentBonus = {};

    @Config.Comment("Reaction bonus value used for a scent to go active (first entry for phase 0)")
    @Config.Name("Scent Reaction Bonus")
    public int[] phaseScentReaction = {};

    //Special effects
    @Config.Comment("Chance for an entity to spawn with COTH I (first entry for phase 0)")
    @Config.Name("Mobs Spawn With COTH Chance")
    public double[] mobSpawningCOTHChance = {};

    @Config.Comment("Chance for crop grow to be stunned (first entry for phase 0)")
    @Config.Name("Crop Grow Stunned")
    public double[] cropGrowStunned = {};
}
