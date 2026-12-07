package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd;
import com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq;
import com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr;
import com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_310.class})
public class MinecraftAttackMixin {
   @Unique
   private boolean bullet$deferredManualSwing;

   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")}
   )
   private void bullet$observeAttackInput(CallbackInfoReturnable<Boolean> cir) {
      if (!bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()) {
         benumylyzzmtucdkghr.bkctflqpmnptkckehdv(class_1268.field_5808);
      }
   }

   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$beginManualAttack(CallbackInfoReturnable<Boolean> cir) {
      this.bullet$deferredManualSwing = false;
      if (!bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb() && !bullet$freecamActive()) {
         brtrqdjaojhkiehriqq swap = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         if (swap != null) {
            swap.bolssaliyilmnwgkebm();
         }
      } else {
         cir.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_1536"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_636;method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V",
         shift = Shift.AFTER
      )}
   )
   private void bullet$captureDeferredManualAttack(CallbackInfoReturnable<Boolean> cir) {
      brtrqdjaojhkiehriqq swap = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      boolean breachDeferred = swap != null && swap.bolssaliyilmnwgkebm();
      this.bullet$deferredManualSwing = breachDeferred;
   }

   @Redirect(
      method = {"method_1536"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_6104(Lnet/minecraft/class_1268;)V",
         ordinal = 1
      )
   )
   private void bullet$manualAttackSwing(class_746 player, class_1268 hand) {
      boolean deferred = this.bullet$deferredManualSwing;
      this.bullet$deferredManualSwing = false;
      if (!deferred) {
         player.method_6104(hand);
      }
   }

   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$lungeSwapPre(CallbackInfoReturnable<Boolean> cir) {
      if (bullet$freecamActive()) {
         cir.setReturnValue(false);
      } else {
         class_310 mc = class_310.method_1551();
         if (barmyywqevseuzkmjfd.bzkstwxwvmfnbzwwxya(mc.field_1724)) {
            cir.setReturnValue(false);
         } else {
            brtrqdjaojhkiehriqq module = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
            if (brtrqdjaojhkiehriqq.btfompmldbwcphupwbq()) {
               cir.setReturnValue(false);
            } else if (bvgzgwrclrwtmyyzdmz.bamlyporgcrlsldxtee()) {
               class_1297 ownTarget = mc.field_1765 instanceof class_3966 hit ? hit.method_17782() : null;
               if (!bvgzgwrclrwtmyyzdmz.bvzncaqippgtpxglfhg(ownTarget)) {
                  cir.setReturnValue(false);
               }
            } else if (module != null && module.blnkycjhotsdbmeggss()) {
               if (mc.field_1771 <= 0) {
                  if (!module.bxnxhaoyagjvjddwaik()) {
                     module.bgnwxtktobqxbadfiuo();
                     cir.setReturnValue(false);
                  }
               }
            }
         }
      }
   }

   @Unique
   private static boolean bullet$freecamActive() {
      bzkstwxwvmfnbzwwxya freecam = bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      return freecam != null && freecam.blnkycjhotsdbmeggss();
   }

   @Inject(
      method = {"method_1583()V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$freecamStartUseItem(CallbackInfo ci) {
      if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb() || bullet$freecamActive()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_1590(Z)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$freecamContinueAttack(boolean held, CallbackInfo ci) {
      if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb() || bullet$freecamActive()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_1536"},
      at = {@At("RETURN")}
   )
   private void bullet$lungeSwapPost(CallbackInfoReturnable<Boolean> cir) {
      if (!bvgzgwrclrwtmyyzdmz.bamlyporgcrlsldxtee()) {
         brtrqdjaojhkiehriqq module = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         if (module != null) {
            module.bgnwxtktobqxbadfiuo();
         }
      }
   }
}
