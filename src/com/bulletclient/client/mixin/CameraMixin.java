package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd;
import com.bulletclient.client.module.modules.combat.bdmvtagzavpyabgrtov;
import com.bulletclient.client.module.modules.combat.benumylyzzmtucdkghr;
import com.bulletclient.client.module.modules.combat.bsnsgoscledcgljnroo;
import com.bulletclient.client.module.modules.combat.bzkstwxwvmfnbzwwxya;
import com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv;
import com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi;
import com.bulletclient.client.util.bbavkrqgdspgwpuplyz;
import com.bulletclient.client.util.bjkmskpllaomkbxbxin;
import com.bulletclient.client.util.cart.bfxqezogxjgsojjjzvw;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_4184;
import net.minecraft.class_5498;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_4184.class})
public abstract class CameraMixin {
   @Shadow
   protected abstract void method_19327(double var1, double var3, double var5);

   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @ModifyExpressionValue(
      method = {"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1297;method_5705(F)F"
      )}
   )
   private float bullet$coverYaw(float vanilla, class_1937 level, class_1297 cameraEntity, boolean detached, boolean mirrored, float partialTick) {
      return bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(vanilla, level, cameraEntity);
   }

   @ModifyExpressionValue(
      method = {"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1297;method_5695(F)F"
      )}
   )
   private float bullet$coverPitch(float vanilla, class_1937 level, class_1297 cameraEntity, boolean detached, boolean mirrored, float partialTick) {
      return bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr(vanilla, level, cameraEntity);
   }

   @Inject(
      method = {"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"},
      at = {@At("HEAD")}
   )
   private void bullet$autoMlgPayout(class_1937 level, class_1297 cameraEntity, boolean detached, boolean mirrored, float partialTick, CallbackInfo ci) {
      bkctflqpmnptkckehdv autoMace = bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
      if (autoMace != null) {
         autoMace.byhzqiokxcfipcvrzfs();
      }

      com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv clutch = com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
      if (clutch != null) {
         clutch.bkpefkmgeeakteiscpn();
      }

      bzkstwxwvmfnbzwwxya bow = bzkstwxwvmfnbzwwxya.brudlfwzpghapzuzjgw();
      if (bow != null) {
         bow.bkpefkmgeeakteiscpn();
      }

      barmyywqevseuzkmjfd dive = barmyywqevseuzkmjfd.btymdqxjkevqtrjoquf();
      if (dive != null) {
         dive.bxdqzobyltkxlokvcvp(partialTick);
      }

      benumylyzzmtucdkghr aimbot = benumylyzzmtucdkghr.blepuqwyfdsicahylvr();
      if (aimbot != null) {
         aimbot.brdjbwlxalwzjhxlhzb();
      }

      com.bulletclient.client.module.modules.combat.bkctflqpmnptkckehdv assist = com.bulletclient.client.module.modules.combat.bkctflqpmnptkckehdv.bjcrziyjvlrbrxhqnou();
      if (assist != null && assist.blnkycjhotsdbmeggss()) {
         assist.bxdqzobyltkxlokvcvp(partialTick);
      }

      bbavkrqgdspgwpuplyz.bizabzxhlulkifglzyv(cameraEntity);
   }

   @Inject(
      method = {"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"},
      at = {@At("TAIL")}
   )
   private void bullet$cameraPose(class_1937 level, class_1297 cameraEntity, boolean detached, boolean mirrored, float partialTick, CallbackInfo ci) {
      if (!detached) {
         float[] pearlView = bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv(cameraEntity, partialTick);
         if (pearlView != null) {
            this.method_19325(pearlView[0], pearlView[1]);
         }
      }

      this.bullet$freecam(partialTick);
      this.bullet$freeLook(partialTick);
      this.bullet$throwpot();
   }

   @Unique
   private void bullet$freecam(float partialTick) {
      com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya freecam = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      if (freecam != null && freecam.blnkycjhotsdbmeggss()) {
         class_310 mc = class_310.method_1551();
         if (mc.field_1724 != null) {
            this.method_19325(freecam.bfvpiiyqivdlacirlnb(), freecam.bozgtuqsciwaxlezjmf());
            bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv position = freecam.bqvdvpmbaqjnapcphxm(partialTick);
            this.method_19327(position.x(), position.y(), position.z());
         }
      }
   }

   @Inject(
      method = {"method_19333"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$freecamDetached(CallbackInfoReturnable<Boolean> cir) {
      com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya freecam = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      if (freecam != null && freecam.blnkycjhotsdbmeggss()) {
         cir.setReturnValue(true);
      }
   }

   @Unique
   private void bullet$freeLook(float partialTick) {
      bdyoawrbljahdmcyqqi look = bdyoawrbljahdmcyqqi.btscrllywmtuiyionwn();
      if (look != null && look.bzczwtgioeqvyxrgpkr()) {
         com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya freecam = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
         if (freecam == null || !freecam.blnkycjhotsdbmeggss()) {
            class_310 mc = class_310.method_1551();
            if (mc.field_1724 != null && mc.field_1690 != null) {
               class_5498 type = mc.field_1690.method_31044();
               if (type.method_31034()) {
                  this.method_19325(look.bfvpiiyqivdlacirlnb(), look.bozgtuqsciwaxlezjmf());
               } else {
                  boolean front = type == class_5498.field_26666;
                  float yaw = front ? look.bfvpiiyqivdlacirlnb() + 180.0F : look.bfvpiiyqivdlacirlnb();
                  float pitch = front ? -look.bozgtuqsciwaxlezjmf() : look.bozgtuqsciwaxlezjmf();
                  double cosPitch = class_3532.method_15362(pitch * (float) (Math.PI / 180.0));
                  class_243 back = new class_243(
                     class_3532.method_15374(yaw * (float) (Math.PI / 180.0)) * cosPitch,
                     class_3532.method_15374(pitch * (float) (Math.PI / 180.0)),
                     -class_3532.method_15362(yaw * (float) (Math.PI / 180.0)) * cosPitch
                  );
                  class_243 eye = mc.field_1724.method_5836(partialTick);
                  double dist = bullet$clipDistance(mc, eye, back, look.bhubcjtuikebiccmlwi());
                  this.method_19325(yaw, pitch);
                  this.method_19327(eye.field_1352 + back.field_1352 * dist, eye.field_1351 + back.field_1351 * dist, eye.field_1350 + back.field_1350 * dist);
               }
            }
         }
      }
   }

   @Unique
   private void bullet$throwpot() {
      bsnsgoscledcgljnroo pot = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
      if (pot != null && pot.blnkycjhotsdbmeggss() && pot.bprmzetjgznnaqdnnik()) {
         class_310 mc = class_310.method_1551();
         if (mc.field_1724 != null && mc.field_1690.method_31044().method_31034()) {
            com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya freecam = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
            if (freecam == null || !freecam.blnkycjhotsdbmeggss()) {
               bdyoawrbljahdmcyqqi look = bdyoawrbljahdmcyqqi.btscrllywmtuiyionwn();
               if (look == null || !look.bzczwtgioeqvyxrgpkr()) {
                  this.method_19325(mc.field_1724.method_36454(), pot.bqzaslafasgweaaxirw());
               }
            }
         }
      }
   }

   private static double bullet$clipDistance(class_310 mc, class_243 eye, class_243 back, double want) {
      if (mc.field_1687 == null) {
         return want;
      } else {
         for (int i = 0; i < 8; i++) {
            class_243 from = eye.method_1031(((i & 1) * 2 - 1) * 0.1, ((i >> 1 & 1) * 2 - 1) * 0.1, ((i >> 2 & 1) * 2 - 1) * 0.1);
            class_243 to = from.method_1019(back.method_1021(want));
            class_239 hit = mc.field_1687.method_17742(new class_3959(from, to, class_3960.field_23142, class_242.field_1348, mc.field_1724));
            if (hit.method_17783() != class_240.field_1333) {
               double d = hit.method_17784().method_1022(eye);
               if (d < want) {
                  want = d;
               }
            }
         }

         return want;
      }
   }
}
