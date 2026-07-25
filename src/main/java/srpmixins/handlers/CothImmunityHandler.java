package srpmixins.handlers;

import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.entity.living.PotionEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class CothImmunityHandler {
    @SubscribeEvent
    public static void blockCothOnImmune(PotionEvent.PotionApplicableEvent event) {
        if (event.getEntityLiving().world.isRemote) return;
        if (event.getPotionEffect().getPotion() != SRPPotions.COTH_E) return;

        NBTTagCompound data = event.getEntityLiving().getEntityData();
        if (data.hasKey("srpcothimmunity") && data.getInteger("srpcothimmunity") == 0) {
            event.setResult(Event.Result.DENY); // 任何来源的 addPotionEffect(COTH) 都会被拒
        }
    }
}
