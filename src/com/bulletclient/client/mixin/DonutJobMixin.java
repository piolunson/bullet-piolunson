package com.bulletclient.client.mixin;

import com.bulletclient.client.module.bsxubcxqdnuuobulofm;
import com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_310.class})
public abstract class DonutJobMixin {
   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")}
   )
   private void bullet$manualDonutAttack(CallbackInfoReturnable<Boolean> cir) {
      bullet$preemptDonutJobs();
   }

   @Inject(
      method = {"method_1583"},
      at = {@At("HEAD")}
   )
   private void bullet$manualDonutUse(CallbackInfo ci) {
      bullet$preemptDonutJobs();
   }

   @Unique
   private static void bullet$preemptDonutJobs() {
      benumylyzzmtucdkghr builder = benumylyzzmtucdkghr.bkofnggkjcwfvtdicfb();
      if (builder != null && builder.blnkycjhotsdbmeggss() && builder.bpqqekgcizmwugbjhgx()) {
         builder.bbcjzsqvhmuwyulqhpe();
      }

      com.bulletclient.client.module.modules.player.benumylyzzmtucdkghr miner = com.bulletclient.client.module.modules.player.benumylyzzmtucdkghr.bujwarymikkdnbxvqdb();
      if (miner != null && miner.blnkycjhotsdbmeggss() && miner.bpqqekgcizmwugbjhgx()) {
         miner.btbtzivbzvkhofwcpyp();
      }
   }

   @Inject(
      method = {"method_1590"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$ownedDonutMining(boolean attacking, CallbackInfo ci) {
      if (!bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
         && com.bulletclient.client.module.modules.player.benumylyzzmtucdkghr.bpzaafsnkqgwgfozqzt()) {
         ci.cancel();
      }
   }
}
