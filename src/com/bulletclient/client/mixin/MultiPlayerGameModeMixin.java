package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd;
import com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi;
import com.bulletclient.client.module.modules.combat.bpzotoruksazpirqayu;
import com.bulletclient.client.module.modules.combat.bucoluonrhhcgfjnzzy;
import com.bulletclient.client.module.modules.combat.bupjcdexpmkvgzzrtxp;
import com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv;
import com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw;
import com.bulletclient.client.module.modules.player.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq;
import com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr;
import com.bulletclient.client.module.modules.render.brdmrfeixepxqautxdi;
import com.bulletclient.client.module.modules.render.bxncoqjatpdqxpxgouc;
import com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya;
import com.bulletclient.client.util.banxurrmxrbopijymph;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bcelhfldkdfsqcoxrsm;
import com.bulletclient.client.util.bduerghvnfxovuowvek;
import com.bulletclient.client.util.bixdjmcqmjqfaeqceiz;
import com.bulletclient.client.util.bjjgvjuycdfylyejgkz;
import com.bulletclient.client.util.bpibbbilqwospechzkq;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.bsyjzzrshnzueruampu;
import com.bulletclient.client.util.byqbuwazhmkfvahakzg;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_10185;
import net.minecraft.class_12125;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_1747;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2535;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_465;
import net.minecraft.class_490;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public class MultiPlayerGameModeMixin {
   @Unique
   private boolean bullet$animationsBlockItem;
   @Unique
   private final bpibbbilqwospechzkq.benumylyzzmtucdkghr bullet$crystalOptimizerAttackCalls = new bpibbbilqwospechzkq.benumylyzzmtucdkghr();
   @Unique
   private boolean bullet$wtapSprint;
   @Unique
   private boolean bullet$wtapCharged;

   @WrapMethod(
      method = {"method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V"}
   )
   private void bullet$historicalAttackScope(class_1657 player, class_1297 target, Operation<Void> original) {
      try (bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv scope = bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(player, target)) {
         original.call(new Object[]{player, target});
      }
   }

   @WrapMethod(
      method = {"method_2896"}
   )
   private class_1269 bullet$observeLocalCartUse(class_746 player, class_1268 hand, class_3965 hit, Operation<class_1269> original) {
      boolean localPlayer = player == class_310.method_1551().field_1724;

      class_1269 var6;
      try {
         if (localPlayer) {
            bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv(hand, hit);
         }

         var6 = (class_1269)original.call(new Object[]{player, hand, hit});
      } finally {
         if (localPlayer) {
            bupjcdexpmkvgzzrtxp.bdrrsdojwrmuwdkbfyn();
         }
      }

      return var6;
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("HEAD")}
   )
   private void bullet$animationsBeforeBlockUse(class_746 player, class_1268 hand, class_3965 hit, CallbackInfoReturnable<class_1269> cir) {
      this.bullet$animationsBlockItem = player == class_310.method_1551().field_1724 && player.method_5998(hand).method_7909() instanceof class_1747;
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("RETURN")}
   )
   private void bullet$animationsBlockUse(class_746 player, class_1268 hand, class_3965 hit, CallbackInfoReturnable<class_1269> cir) {
      if (player == class_310.method_1551().field_1724 && cir.getReturnValue() instanceof class_9860 success && success.method_61395()) {
         if (this.bullet$animationsBlockItem) {
            benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx(hand);
         } else {
            benumylyzzmtucdkghr.bsxubcxqdnuuobulofm(hand);
         }
      }
   }

   @Inject(
      method = {"method_2919"},
      at = {@At("RETURN")}
   )
   private void bullet$animationsItemUse(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      if (player == class_310.method_1551().field_1724 && cir.getReturnValue() != null && ((class_1269)cir.getReturnValue()).method_23665()) {
         benumylyzzmtucdkghr.bsxubcxqdnuuobulofm(hand);
      }
   }

   @Inject(
      method = {"method_2910"},
      at = {@At("RETURN")}
   )
   private void bullet$animationsMineStart(class_2338 pos, class_2350 direction, CallbackInfoReturnable<Boolean> cir) {
      if (Boolean.TRUE.equals(cir.getReturnValue())) {
         benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw(class_1268.field_5808);
      }
   }

   @Inject(
      method = {"method_2902"},
      at = {@At("RETURN")}
   )
   private void bullet$animationsMineContinue(class_2338 pos, class_2350 direction, CallbackInfoReturnable<Boolean> cir) {
      if (Boolean.TRUE.equals(cir.getReturnValue())) {
         benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw(class_1268.field_5808);
      }
   }

   @Inject(
      method = {"method_2906"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$invMoveSlotClick(int containerId, int slotNum, int button, class_1713 input, class_1657 player, CallbackInfo ci) {
      if (!bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(containerId, slotNum, button, input == class_1713.field_7791, player)) {
         ci.cancel();
      } else {
         bqvfnbleutdmpguxhqn.btfmionoxclyfeaudfd();
         brtrqdjaojhkiehriqq.btfmionoxclyfeaudfd();
         bfxqezogxjgsojjjzvw m = bfxqezogxjgsojjjzvw.bygtulsjgbsqftvtjzq();
         if (m != null && m.blnkycjhotsdbmeggss() && !m.bqsnigicpxetdqmcice()) {
            class_310 mc = class_310.method_1551();
            if (mc.field_1755 != null) {
               boolean allowed = m.beeqnmbxmvobylximjp() ? mc.field_1755 instanceof class_490 : mc.field_1755 instanceof class_465;
               if (allowed) {
                  m.blhvgpglcyogkjhesvn();
                  if (m.bekojfbgwtaepmklxhk(mc.field_1724)) {
                     mc.field_1724.field_3913.field_54155 = class_10185.field_54098;
                     mc.field_1724.method_5728(false);
                     m.bkctflqpmnptkckehdv(containerId, slotNum, button, input);
                     ci.cancel();
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = {"method_2919"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$totemGuardUse(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      if (bixdjmcqmjqfaeqceiz.owned() && !bjjgvjuycdfylyejgkz.bmavouzbqhuahgghffg()) {
         cir.setReturnValue(class_1269.field_5814);
      } else {
         if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb() || briqjsvflebwnawlima.bfnkwwwhfdcyoszhmlh()) {
            cir.setReturnValue(class_1269.field_5814);
         }
      }
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$totemGuardUseOn(class_746 player, class_1268 hand, class_3965 hit, CallbackInfoReturnable<class_1269> cir) {
      if (bixdjmcqmjqfaeqceiz.owned() && !bjjgvjuycdfylyejgkz.bmavouzbqhuahgghffg()) {
         cir.setReturnValue(class_1269.field_5814);
      } else {
         if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb() || briqjsvflebwnawlima.bfnkwwwhfdcyoszhmlh()) {
            cir.setReturnValue(class_1269.field_5814);
         }
      }
   }

   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$totemGuardAttack(class_1657 player, class_1297 target, CallbackInfo ci) {
      if (bixdjmcqmjqfaeqceiz.owned() && !bjjgvjuycdfylyejgkz.bmavouzbqhuahgghffg()) {
         ci.cancel();
      } else {
         if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb() || briqjsvflebwnawlima.bfnkwwwhfdcyoszhmlh()) {
            ci.cancel();
         }
      }
   }

   @Inject(
      method = {"method_2910"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$totemGuardMine(class_2338 pos, class_2350 direction, CallbackInfoReturnable<Boolean> cir) {
      if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()) {
         cir.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_2902"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$totemGuardContinueMine(class_2338 pos, class_2350 direction, CallbackInfoReturnable<Boolean> cir) {
      if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()) {
         cir.setReturnValue(false);
      }
   }

   @Unique
   private static boolean bullet$freecamActive() {
      bzkstwxwvmfnbzwwxya freecam = bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      return briqjsvflebwnawlima.bfnkwwwhfdcyoszhmlh() || freecam != null && freecam.blnkycjhotsdbmeggss();
   }

   @Inject(
      method = {"handleContainerInput", "method_2897"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$cartGuardOwnedInput(CallbackInfo ci) {
      if (briqjsvflebwnawlima.bfnkwwwhfdcyoszhmlh()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_2910(Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$freecamStartDestroyBlock(class_2338 pos, class_2350 direction, CallbackInfoReturnable<Boolean> cir) {
      if (bullet$freecamActive()) {
         cir.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_2917(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;Lnet/minecraft/class_3966;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$freecamInteract(class_1657 player, class_1297 target, class_3966 hit, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      if (bullet$freecamActive()) {
         cir.setReturnValue(class_1269.field_5814);
      }
   }

   @Inject(
      method = {"method_75407(Lnet/minecraft/class_12125;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$freecamPiercingAttack(class_12125 weapon, CallbackInfo ci) {
      if (bullet$freecamActive()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_2899"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$freecamDestroyBlock(class_2338 pos, CallbackInfoReturnable<Boolean> cir) {
      if (bullet$freecamActive()) {
         cir.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_2902"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$freecamContinueDestroyBlock(class_2338 pos, class_2350 direction, CallbackInfoReturnable<Boolean> cir) {
      if (bullet$freecamActive()) {
         cir.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$freecamUseItemOn(class_746 player, class_1268 hand, class_3965 hitResult, CallbackInfoReturnable<class_1269> cir) {
      if (bullet$freecamActive()) {
         cir.setReturnValue(class_1269.field_5814);
      }
   }

   @Inject(
      method = {"method_2919"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$freecamUseItem(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      if (bullet$freecamActive()) {
         cir.setReturnValue(class_1269.field_5814);
      }
   }

   @WrapMethod(
      method = {"method_2919"}
   )
   private class_1269 bullet$windChargeJump(class_1657 player, class_1268 hand, Operation<class_1269> original) {
      com.bulletclient.client.module.modules.movement.brtrqdjaojhkiehriqq module = com.bulletclient.client.module.modules.movement.brtrqdjaojhkiehriqq.blhftfkoyvpmlpiwwnd();
      com.bulletclient.client.module.modules.movement.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv attempt = null;

      try {
         if (module != null && !module.bpeddxlxajflmttphcs()) {
            attempt = module.bkctflqpmnptkckehdv(player, hand);
         }
      } catch (RuntimeException var9) {
      }

      class_1269 result = (class_1269)original.call(new Object[]{player, hand});

      try {
         if (module != null) {
            module.bkctflqpmnptkckehdv(attempt, result);
         }
      } catch (RuntimeException var8) {
      }

      return result;
   }

   @Inject(
      method = {"method_2918"},
      at = {@At("RETURN")}
   )
   private void bullet$recordHit(class_1657 player, class_1297 target, CallbackInfo ci) {
      if (player == class_310.method_1551().field_1724) {
         bduerghvnfxovuowvek.bjiyifoxqitfnmmvpoz(target);
      }

      brdmrfeixepxqautxdi.bllkcguuenhxypmoyyg(target);
   }

   @WrapMethod(
      method = {"method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V"}
   )
   private void bullet$crystalOptimizer(class_1657 player, class_1297 target, Operation<Void> original) {
      long call = this.bullet$crystalOptimizerAttackCalls.bcphnwzbmqeuamrxfyg();
      com.bulletclient.client.module.modules.combat.bduerghvnfxovuowvek optimizer = com.bulletclient.client.module.modules.combat.bduerghvnfxovuowvek.byrbaowwyxgnydrqiqn();
      class_310 client = class_310.method_1551();
      class_638 world = client == null ? null : client.field_1687;
      class_634 handler = client == null ? null : client.method_1562();
      class_2535 connection = handler == null ? null : handler.method_48296();
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv ticket = optimizer != null
            && optimizer.blnkycjhotsdbmeggss()
            && client != null
            && client.method_18854()
            && player == client.field_1724
            && world != null
            && connection != null
            && target instanceof class_1511
            && target.method_73183() == world
         ? bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg()
         : null;
      original.call(new Object[]{player, target});
      if (ticket != null
         && ticket.connection() == connection
         && this.bullet$crystalOptimizerAttackCalls.bcagoqqwlnidbzurbkg(call)
         && optimizer == com.bulletclient.client.module.modules.combat.bduerghvnfxovuowvek.byrbaowwyxgnydrqiqn()
         && client == class_310.method_1551()
         && player == client.field_1724
         && world == client.field_1687
         && target.method_73183() == world) {
         class_634 currentHandler = client.method_1562();
         if (currentHandler != null && currentHandler.method_48296() == connection && bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(ticket)) {
            optimizer.bkctflqpmnptkckehdv(target, true);
         }
      }
   }

   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$freecamAttack(class_1657 player, class_1297 target, CallbackInfo ci) {
      if (bullet$freecamActive()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$attributeSwapBefore(class_1657 player, class_1297 target, CallbackInfo ci) {
      if (player == class_310.method_1551().field_1724) {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq swap = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         if (swap != null && swap.btaomodwytqnozbssan(target)) {
            ci.cancel();
         } else if (com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.btfompmldbwcphupwbq()) {
            ci.cancel();
         } else if (barmyywqevseuzkmjfd.bzkstwxwvmfnbzwwxya(player)) {
            if (swap != null && !barmyywqevseuzkmjfd.btsodkwiuaumjqekjgx()) {
               swap.boqnikmeyawofemsnxu();
            }

            ci.cancel();
         } else {
            bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw divePreparation = barmyywqevseuzkmjfd.bdratrbhkavtflktchi(target);
            if (!divePreparation.allowed()) {
               ci.cancel();
            } else {
               boolean spearDtap = bvgzgwrclrwtmyyzdmz.bamlyporgcrlsldxtee();
               if (!spearDtap && swap != null && swap.blnkycjhotsdbmeggss()) {
                  try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignored = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AttributeSwap")) {
                     if (!swap.byjelzpbojcrbjcccwc(target)) {
                        if (divePreparation.bcmpyahchwwcvtpesog()) {
                           swap.boqnikmeyawofemsnxu();
                        }

                        ci.cancel();
                        return;
                     }
                  }

                  if (!bpzotoruksazpirqayu.bzabxccfmtvhlygaguo(target)
                     || !bkctflqpmnptkckehdv.bzabxccfmtvhlygaguo(target)
                     || !com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.bzabxccfmtvhlygaguo(target)
                     || !bvgzgwrclrwtmyyzdmz.bzabxccfmtvhlygaguo(target)
                     || !barmyywqevseuzkmjfd.bkctflqpmnptkckehdv(divePreparation, target)
                     || barmyywqevseuzkmjfd.bzkstwxwvmfnbzwwxya(player)
                     || bpzotoruksazpirqayu.bgfnbmapexybopiwsny(target)
                        && (!bpzotoruksazpirqayu.bbcnwnsagshdshpfueg(target) || !barmyywqevseuzkmjfd.botfyukitwjxupepajb(target))
                     || !banxurrmxrbopijymph.bsxubcxqdnuuobulofm(player, target)) {
                     swap.boqnikmeyawofemsnxu();
                     ci.cancel();
                  }
               } else {
                  if (divePreparation.bcmpyahchwwcvtpesog() || bpzotoruksazpirqayu.bgfnbmapexybopiwsny(target)) {
                     if (!spearDtap && swap != null && divePreparation.bcmpyahchwwcvtpesog()) {
                        swap.boqnikmeyawofemsnxu();
                     }

                     ci.cancel();
                  }

                  if (!bpzotoruksazpirqayu.bzabxccfmtvhlygaguo(target)
                     || !bkctflqpmnptkckehdv.bzabxccfmtvhlygaguo(target)
                     || !com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.bzabxccfmtvhlygaguo(target)
                     || !bvgzgwrclrwtmyyzdmz.bzabxccfmtvhlygaguo(target)
                     || !banxurrmxrbopijymph.bsxubcxqdnuuobulofm(player, target)) {
                     if (!spearDtap && swap != null) {
                        swap.boqnikmeyawofemsnxu();
                     }

                     ci.cancel();
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = {"method_2918"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V",
         shift = Shift.AFTER
      )}
   )
   private void bullet$backtrackShot(class_1657 player, class_1297 target, CallbackInfo ci) {
      if (player == class_310.method_1551().field_1724) {
         bdyoawrbljahdmcyqqi.bxqaqxbggecehklvviz(target);
      }
   }

   @Inject(
      method = {"method_2918"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V"
      )}
   )
   private void bullet$attributeSwapNativeSend(class_1657 player, class_1297 target, CallbackInfo ci) {
      if (player == class_310.method_1551().field_1724) {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq swap = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         if (swap != null) {
            swap.bmmkgxmjvlxlvmqsszn(target);
         }
      }
   }

   @Inject(
      method = {"method_2918"},
      at = {@At("RETURN")}
   )
   private void bullet$attributeSwapAfter(class_1657 player, class_1297 target, CallbackInfo ci) {
      if (player == class_310.method_1551().field_1724) {
         if (!bvgzgwrclrwtmyyzdmz.bamlyporgcrlsldxtee()) {
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq swap = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
            if (swap != null) {
               try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignored = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AttributeSwap")) {
                  swap.bekojfbgwtaepmklxhk(target);
               }
            }
         }
      }
   }

   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")}
   )
   private void bullet$wtapBefore(class_1657 player, class_1297 target, CallbackInfo ci) {
      this.bullet$wtapSprint = player == class_310.method_1551().field_1724 && player.method_5624();
      this.bullet$wtapCharged = player == class_310.method_1551().field_1724 && player.method_7261(0.5F) > 0.9F;
   }

   @Inject(
      method = {"method_2918"},
      at = {@At("RETURN")}
   )
   private void bullet$wtap(class_1657 player, class_1297 target, CallbackInfo ci) {
      if (player == class_310.method_1551().field_1724) {
         bucoluonrhhcgfjnzzy wtap = bucoluonrhhcgfjnzzy.bjsedkchztnigjpcqxa();
         if (wtap != null) {
            wtap.bkctflqpmnptkckehdv(target, this.bullet$wtapSprint, this.bullet$wtapCharged);
         }
      }
   }

   @Inject(
      method = {"method_75407"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$diveSwapPiercingGate(class_12125 weapon, CallbackInfo ci) {
      if (barmyywqevseuzkmjfd.btsodkwiuaumjqekjgx()
         || com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.btfompmldbwcphupwbq()
         || !com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.bztixpxygvynbbvbnwf()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_75407"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V",
         shift = Shift.AFTER
      )}
   )
   private void bullet$accountDispatchedPiercingAttack(class_12125 weapon, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (client.field_1724 != null && client.field_1687 != null) {
         bbyqkpbgykuxfyclqxa.bvgzgwrclrwtmyyzdmz(client.field_1724, client.field_1687, client.field_1724.field_6012);
      }

      benumylyzzmtucdkghr.benumylyzzmtucdkghr(class_1268.field_5808);
   }

   @Inject(
      method = {"method_2918"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V",
         shift = Shift.AFTER
      )}
   )
   private void bullet$noteDispatchedAttack(class_1657 player, class_1297 target, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (player == client.field_1724 && client.field_1687 != null) {
         bbyqkpbgykuxfyclqxa.bvgzgwrclrwtmyyzdmz(player, client.field_1687, player.field_6012);
         com.bulletclient.client.module.modules.misc.bqvfnbleutdmpguxhqn.bllkcguuenhxypmoyyg(target);
         barmyywqevseuzkmjfd.bxjhsnyjtpyjapqaewa(target);
         benumylyzzmtucdkghr.benumylyzzmtucdkghr(class_1268.field_5808);
         bxncoqjatpdqxpxgouc.bttayomqqdisfawluxa(target);
         bpzotoruksazpirqayu trigger = bpzotoruksazpirqayu.bnxrmoqujmckcqrgirl();
         if (trigger != null) {
            trigger.bttayomqqdisfawluxa(target);
         }
      }
   }
}
