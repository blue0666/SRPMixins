package srpmixins.mixin.bluecustommixin.derive;

import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.potion.PotionDistortedEnlightenment;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import srpmixins.config.SRPMixinsConfigHandler;

import java.util.Arrays;
import java.util.List;

@Mixin(PotionDistortedEnlightenment.class)
public class PotionDistortedEnlightenmentMixin {
    @Inject(
            method = "performEffect",
            at = @At("HEAD"),
            remap = false,
            cancellable = true
    )
    private void srpmixins_blockDistortedIfSentientArmor(EntityLivingBase entity, int amplifier, CallbackInfo ci) {
        if (!SRPMixinsConfigHandler.custom.disableDistortedEnlightenmentWithSentientArmor) {
            return;
        }

        if (entity instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) entity;
            if (sRPMixins$hasFullSentientArmor(player)) {
                player.removePotionEffect(SRPPotions.DISTORTED_ENLIGHTENMENT_E);
                ci.cancel();
            }
        }
    }

    @Unique
    private static boolean sRPMixins$hasFullSentientArmor(EntityPlayer player) {
        int sentientCount=0;
        for (ItemStack stack : player.getArmorInventoryList()) {
            if (stack.isEmpty()) {
                return false;
            }
            // 检查注册名（因为EagleMixin重写了觉知套，不能简单的使用原本的类型直接匹配）
            String registryName = stack.getItem().getRegistryName().toString().toLowerCase();
            // 检查类名
            String className = stack.getItem().getClass().getName().toLowerCase();

            boolean isSentient = registryName.contains("sentient")
                    || registryName.contains("armor_sentient")
                    || className.contains("sentient")
                    || className.contains("armor_sentient");

            if (!isSentient) {
                return false;
            }
            sentientCount++;
        }
        return sentientCount == 4;
    }

    @Unique
    private static boolean srpmixins$hasFullSentientArmor(EntityPlayer player) {
        Item helm = Item.REGISTRY.getObject(new ResourceLocation("srparasites:armor_helm_sentient"));
        Item chest = Item.REGISTRY.getObject(new ResourceLocation("srparasites:armor_chest_sentient"));
        Item legs = Item.REGISTRY.getObject(new ResourceLocation("srparasites:armor_pants_sentient"));
        Item boots = Item.REGISTRY.getObject(new ResourceLocation("srparasites:armor_boots_sentient"));

        if (helm == null || chest == null || legs == null || boots == null) {
            return false;
        }

        List<Item> expected = Arrays.asList(helm, chest, legs, boots);
        int index = 0;
        for (ItemStack stack : player.getArmorInventoryList()) {
            if (stack.isEmpty()) {
                return false;
            }
            if (stack.getItem() != expected.get(index)) {
                return false;
            }
            index++;
        }
        return true;
    }

}
