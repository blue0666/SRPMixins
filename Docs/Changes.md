### 

# Additional Change List

### Derived Parasites Changes

* Kirin ability so-called `Nerual Link`(Instantly Clearing all the positive effects) skip survival mode player
* Draconite ability `distorted enlightment` damage multiplier is nerfed from 5.0 to 2.0
* Shadow status can be off even if in dark environment, lest they are unkillable in Underneath

### Other Changes

* The original development team deliberately set all debuff as positive, causing potion sickness when fighting with Parasites. Modifying ALL SRP debuff into (isBadEffect=true), such as COTH, VOMIT, FEAR etc.
* Fix COTH performance on player
* Totally REMOVE **Vomit** effect
* Fix COTH whitelist performance
* Fix Dimension-Multiplier on parasites(LCx4, Underneathx3, Overworldx1)
* Rollback naturally spawning functions of parasites, rebalancing it into past methods, so that flying parasites will not directly spawn in air
* Now new parasites will naturally spawn in LC&Underneath with a reasonable weight(which can all be customized in srpmixin.cfg, my default config is just an example)

### skipSurvivalPlayersEffectClear

The first nerf for derived parasites

Ban Derived from hacking player and instantly taking away all their buff, as this is so unreasonable for RLCraft

* Default Value: `true`
* Close Method: `skipSurvivalPlayersEffectClear=false`

### disableVomitScreenEffect

Disable the **VOMIT** Effect. No one like it in game.

* Default Value: `false`
* Close Method: `disableDarknessImmunity=false`

### disableDarknessImmunity

The original settings make cosmical parasites totally immune to all generic damages in darkness. This rule removed this requirement, so you can normally fight with it in Underneath.

* Default Value: `false`
* Close Method: `disableDarknessImmunity=false`
