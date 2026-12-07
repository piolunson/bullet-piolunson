package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bobwzwehhhdsnmvhjhg;
import com.bulletclient.client.module.modules.combat.bpzotoruksazpirqayu;
import com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq;
import com.bulletclient.client.module.modules.combat.btewvctgzwuxdhjclwb;
import com.bulletclient.client.module.modules.combat.btktsyzjpevueiiqpxe;
import com.bulletclient.client.module.modules.combat.bxdqzobyltkxlokvcvp;
import com.bulletclient.client.module.modules.combat.bxncoqjatpdqxpxgouc;
import com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw;
import com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw;
import com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv;
import com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr;
import com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.util.bmqmfqogakvudmvtccj;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_2596;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public class MinecraftKeybindTickMixin {
   @WrapOperation(
      method = {"method_1508"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_304;method_1436()Z"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/class_315;field_1831:Lnet/minecraft/class_304;"
         ),
         to = @At(
            value = "FIELD",
            target = "Lnet/minecraft/class_315;field_1869:Lnet/minecraft/class_304;"
         )
      )},
      require = 1,
      allow = 1
   )
   private boolean bullet$consumeOffhandInput(class_304 mapping, Operation<Boolean> original) {
      boolean owned = bvvjsfohvxmiundfxqx.byeyrcdgoiebgsjfhil();
      boolean manual = (Boolean)original.call(new Object[]{mapping});
      return owned || manual;
   }

   @WrapOperation(
      method = {"method_1508"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/class_315;field_1831:Lnet/minecraft/class_304;"
         ),
         to = @At(
            value = "FIELD",
            target = "Lnet/minecraft/class_315;field_1869:Lnet/minecraft/class_304;"
         )
      )},
      require = 1,
      allow = 1
   )
   private void bullet$sendOffhandInput(class_634 connection, class_2596<?> packet, Operation<Void> original) {
      bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(connection, packet, () -> original.call(new Object[]{connection, packet}));
   }

   @Inject(
      method = {"method_1508"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$builderBackgroundOnly(CallbackInfo ci) {
      if (benumylyzzmtucdkghr.bytiqqkkzskhbxwjkai()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_1508"},
      at = {@At("HEAD")}
   )
   private void bullet$lungeActionInput(CallbackInfo ci) {
      bfxqezogxjgsojjjzvw lunge = bfxqezogxjgsojjjzvw.botveuuasytuxfjhbuf();
      if (lunge != null) {
         lunge.bwynslzddyzdxspldtl();
      }
   }

   @Inject(
      method = {"method_1508"},
      at = {@At("HEAD")}
   )
   private void bullet$autoCartPrepare(CallbackInfo ci) {
      if (!benumylyzzmtucdkghr.bytiqqkkzskhbxwjkai()) {
         bvvjsfohvxmiundfxqx.bvfsbhtlrevzoewodss();
         bqvfnbleutdmpguxhqn cart = bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
         if (cart != null) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignored = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AutoCart")) {
               cart.bugimznfmffoxmhhdcy();
            }
         }

         bxncoqjatpdqxpxgouc crossbow = bxncoqjatpdqxpxgouc.bkrzsxcayzhjejoyebv();
         if (crossbow != null) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignored = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("CrossbowCart")) {
               crossbow.bbhqqosknqepkqqssgz();
            }
         }
      }
   }

   @Unique
   private void bullet$reportTriggerBlock(String owner) {
      bpzotoruksazpirqayu triggerBot = bpzotoruksazpirqayu.bnxrmoqujmckcqrgirl();
      if (triggerBot != null && triggerBot.blnkycjhotsdbmeggss()) {
         triggerBot.bcyeaqzclempixplgps(owner);
      }
   }

   @Inject(
      method = {"method_1508"},
      at = {@At("TAIL")}
   )
   private void bullet$automatedAttackTick(CallbackInfo ci) {
      if (!benumylyzzmtucdkghr.bytiqqkkzskhbxwjkai()) {
         bqvfnbleutdmpguxhqn cart = bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
         if (cart != null) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignored = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AutoCart")) {
               if (cart.bzszyxyyfxuuqsfgisx()) {
                  this.bullet$reportTriggerBlock("AutoCart");
                  return;
               }
            }
         }

         bxncoqjatpdqxpxgouc crossbow = bxncoqjatpdqxpxgouc.bkrzsxcayzhjejoyebv();
         if (crossbow != null) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignoredx = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("CrossbowCart")) {
               if (crossbow.bqjfyhntfjhdkjxiixk()) {
                  this.bullet$reportTriggerBlock("CrossbowCart");
                  return;
               }
            }
         }

         bxdqzobyltkxlokvcvp crystal = bxdqzobyltkxlokvcvp.bscferwjwnntxpnxsfr();
         if (crystal != null && crystal.blnkycjhotsdbmeggss() && !briqjsvflebwnawlima.bdmvtagzavpyabgrtov(crystal)) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignoredxx = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("CrystalAura")) {
               crystal.blsnnyntrptmmqnjjnx();
            }
         }

         btktsyzjpevueiiqpxe.bdieixyvklotphwlzvb();
         if (bvgzgwrclrwtmyyzdmz.bzszyxyyfxuuqsfgisx()) {
            this.bullet$reportTriggerBlock("SpearDTapCharge");
         } else {
            bkctflqpmnptkckehdv autoMaceAim = bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
            if (autoMaceAim != null) {
               autoMaceAim.bwkbdovgdihcydpctbp();
            }

            brtrqdjaojhkiehriqq swap = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
            if (swap != null && swap.blnkycjhotsdbmeggss()) {
               try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignoredxx = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AttributeSwap")) {
                  if (swap.bzszyxyyfxuuqsfgisx()) {
                     this.bullet$reportTriggerBlock("AttributeSwap");
                     return;
                  }
               }
            }

            bfxqezogxjgsojjjzvw lunge = bfxqezogxjgsojjjzvw.botveuuasytuxfjhbuf();
            if (lunge != null && lunge.blnkycjhotsdbmeggss() && lunge.bzszyxyyfxuuqsfgisx()) {
               this.bullet$reportTriggerBlock("Lunge Swap");
            } else if ((swap == null || !swap.bcemvkesfeamijzwbec())
               && com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.bzszyxyyfxuuqsfgisx()) {
               this.bullet$reportTriggerBlock("MaceDTap");
            } else {
               boolean shieldHandled = false;
               bgwhwihbukxgcmfkmlw shield = bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
               if (shield != null && shield.blnkycjhotsdbmeggss()) {
                  try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignoredxxx = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("ShieldBreak")) {
                     shieldHandled = shield.bzszyxyyfxuuqsfgisx();
                     if (shieldHandled) {
                        this.bullet$reportTriggerBlock("ShieldBreak");
                     }
                  }
               }

               if (!shieldHandled && (swap == null || !swap.bcemvkesfeamijzwbec())) {
                  bkctflqpmnptkckehdv autoMace = bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
                  if (autoMace != null && autoMace.blnkycjhotsdbmeggss()) {
                     try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignoredxxxx = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AutoMace")) {
                        if (autoMace.bzszyxyyfxuuqsfgisx()) {
                           this.bullet$reportTriggerBlock("AutoMace");
                           return;
                        }
                     }
                  }

                  bpzotoruksazpirqayu triggerBot = bpzotoruksazpirqayu.bnxrmoqujmckcqrgirl();
                  if (triggerBot != null && triggerBot.blnkycjhotsdbmeggss()) {
                     com.bulletclient.client.module.bvvjsfohvxmiundfxqx cartOwner = briqjsvflebwnawlima.owner();
                     if (cartOwner != null) {
                        triggerBot.bcyeaqzclempixplgps(cartOwner.bbmhjtpwzmcvrguvfwy());
                     } else {
                        try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignoredxxxxx = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("TriggerBot")) {
                           triggerBot.bhgyawpfqicykyedihl();
                        }
                     }
                  }

                  com.bulletclient.client.module.modules.misc.benumylyzzmtucdkghr clicker = com.bulletclient.client.module.modules.misc.benumylyzzmtucdkghr.bcydsseiocsvyolilxl();
                  if (clicker != null && clicker.blnkycjhotsdbmeggss()) {
                     try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignoredxxxxx = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AutoClicker")) {
                        clicker.bzszyxyyfxuuqsfgisx();
                     }
                  }
               } else if (!shieldHandled) {
                  this.bullet$reportTriggerBlock("BreachSwap pending attack");
               }

               benumylyzzmtucdkghr builder = benumylyzzmtucdkghr.bkofnggkjcwfvtdicfb();
               if (builder == null || !builder.blnkycjhotsdbmeggss() || !builder.bzszyxyyfxuuqsfgisx()) {
                  com.bulletclient.client.module.modules.player.benumylyzzmtucdkghr miner = com.bulletclient.client.module.modules.player.benumylyzzmtucdkghr.bujwarymikkdnbxvqdb();
                  if (miner == null || !miner.blnkycjhotsdbmeggss() || !miner.bzszyxyyfxuuqsfgisx()) {
                     if (!bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(builder) && !bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(miner)) {
                        com.bulletclient.client.module.modules.movement.bvvjsfohvxmiundfxqx scaffold = com.bulletclient.client.module.modules.movement.bvvjsfohvxmiundfxqx.bnfzgyepmwkfytncqnv();
                        if (scaffold != null && scaffold.blnkycjhotsdbmeggss()) {
                           try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignoredxxxxx = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("Scaffold")) {
                              if (scaffold.bzszyxyyfxuuqsfgisx()) {
                                 return;
                              }
                           }
                        }

                        bobwzwehhhdsnmvhjhg fastPlace = bobwzwehhhdsnmvhjhg.byfsgdxrollutceygtc();
                        if (fastPlace != null && fastPlace.blnkycjhotsdbmeggss()) {
                           try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignoredxxxxxx = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("FastPlace")) {
                              fastPlace.bhgyawpfqicykyedihl();
                           }
                        }

                        btewvctgzwuxdhjclwb xp = btewvctgzwuxdhjclwb.bydvrqtkgvwybbxzcap();
                        if (xp != null && xp.blnkycjhotsdbmeggss()) {
                           try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv ignoredxxxxxx = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AutoXP")) {
                              xp.bzszyxyyfxuuqsfgisx();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
