package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bjbuqboszjjecjhwvtr;
import com.bulletclient.client.module.modules.combat.bzmjafghqhyoewxwcdt;
import com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.module.modules.misc.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm;
import com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.module.modules.render.batqmzqcbmuzfjtbnmu;
import com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bfyoefwtzwryvbrwncu;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import net.minecraft.class_1297;
import net.minecraft.class_2663;
import net.minecraft.class_2664;
import net.minecraft.class_2708;
import net.minecraft.class_2724;
import net.minecraft.class_2743;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_8143;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public class ClientPacketBarrierMixin {
   @Inject(
      method = {"method_11135"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1661;method_61496(I)V"
      )}
   )
   private void bullet$applyAuthoritativeHeldSlot(CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (client.method_18854() && client.method_1562() == this) {
         briqjsvflebwnawlima.bnfpdsexmajwddpgmkv();
      }
   }

   @ModifyArg(
      method = {"method_11135"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1661;method_61496(I)V"
      )
   )
   private int bullet$observeCorrectedTotemSlot(int slot) {
      class_310 client = class_310.method_1551();
      if (client.method_18854() && client.method_1562() == this) {
         class_634 listener = (class_634)this;
         bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(listener.method_48296(), slot);
      }

      return slot;
   }

   @Inject(
      method = {"method_11148"},
      at = {@At("HEAD")}
   )
   private void bullet$observeLifeEvent(class_2663 packet, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (client.method_18854() && client.field_1687 != null && client.method_1562() == this) {
         int status = packet.method_11470();
         if (status == 35 || status == 3) {
            class_1297 entity = packet.method_11469(client.field_1687);
            bfyoefwtzwryvbrwncu.bkctflqpmnptkckehdv(client, entity, status);
            if (status == 35) {
               bjbuqboszjjecjhwvtr.bcfpuxispeuznnnukaq(entity);
            }

            if (status == 3) {
               batqmzqcbmuzfjtbnmu.babahzfpygqcotfqyis(entity);
               bqvfnbleutdmpguxhqn.babahzfpygqcotfqyis(entity);
            }

            bzmjafghqhyoewxwcdt counter = bzmjafghqhyoewxwcdt.byjpjojnwwxvkuqvqhp();
            if (counter != null) {
               counter.benumylyzzmtucdkghr(entity, status);
            }

            bprnrggxkjavxdbroxw playerEsp = bprnrggxkjavxdbroxw.bvazrrsbjmxoignupan();
            if (playerEsp != null) {
               playerEsp.bsxubcxqdnuuobulofm(entity, status);
            }
         }
      }
   }

   @Inject(
      method = {"method_49034"},
      at = {@At("TAIL")}
   )
   private void bullet$observeSoulDamage(class_8143 packet, CallbackInfo ci) {
      batqmzqcbmuzfjtbnmu.bdweqfedteebsuatzjt(packet.comp_1267(), packet.comp_1269());
   }

   @Inject(
      method = {"method_11148"},
      at = {@At("TAIL")}
   )
   private void bullet$observeTotemPop(class_2663 packet, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (packet.method_11470() == 35 && client.field_1724 != null && client.field_1687 != null) {
         class_1297 entity = packet.method_11469(client.field_1687);
         bvgzgwrclrwtmyyzdmz.bidrlttswdcdyftowfe(entity);
         bvvjsfohvxmiundfxqx autoTotem = bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
         if (autoTotem != null && entity == client.field_1724) {
            autoTotem.bqxnpeqcjtzsnnivdcq(client.field_1724);
         }
      }
   }

   @Inject(
      method = {"method_11157"},
      at = {@At("HEAD")}
   )
   private void bullet$invalidatePosition(class_2708 packet, CallbackInfo ci) {
      if (class_310.method_1551().method_18854()) {
         bdouxrpiozhfqfxdiem.bzatmtgbbgwglpohznt();
      }
   }

   @Inject(
      method = {"method_11117"},
      at = {@At("HEAD")}
   )
   private void bullet$invalidateRespawn(class_2724 packet, CallbackInfo ci) {
      if (class_310.method_1551().method_18854()) {
         bdouxrpiozhfqfxdiem.bzatmtgbbgwglpohznt();
      }
   }

   @Inject(
      method = {"method_11157"},
      at = {@At("TAIL")}
   )
   private void bullet$fakeLagPosition(class_2708 packet, CallbackInfo ci) {
      bsxubcxqdnuuobulofm.brasoysvqxzxjcknkbc();
   }

   @Inject(
      method = {"method_11132"},
      at = {@At("HEAD")}
   )
   private void bullet$fakeLagVelocity(class_2743 packet, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (client.method_18854() && client.field_1724 != null && packet.method_11818() == client.field_1724.method_5628()) {
         bsxubcxqdnuuobulofm.bufeyknpsbpyigasfcc();
      }
   }

   @Inject(
      method = {"method_11124"},
      at = {@At("HEAD")}
   )
   private void bullet$fakeLagExplosion(class_2664 packet, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (client.method_18854() && packet.comp_2884().filter(knockback -> knockback.method_1027() > 1.0E-12).isPresent()) {
         bsxubcxqdnuuobulofm.bufeyknpsbpyigasfcc();
      }
   }

   @Inject(
      method = {"method_11117"},
      at = {@At("TAIL")}
   )
   private void bullet$fakeLagRespawn(class_2724 packet, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (client.method_18854() && client.method_1562() == this) {
         bfyoefwtzwryvbrwncu.bqyxddazzmwxujpdztu(client);
      }

      bsxubcxqdnuuobulofm.brasoysvqxzxjcknkbc();
      bzmjafghqhyoewxwcdt counter = bzmjafghqhyoewxwcdt.byjpjojnwwxvkuqvqhp();
      if (counter != null) {
         counter.brebvnopddiiytweaic();
      }
   }
}
