package com.bulletclient.client.mixin;

import com.bulletclient.client.module.bsxubcxqdnuuobulofm;
import com.bulletclient.client.module.modules.player.bfxqezogxjgsojjjzvw;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class DonutMiningToolMixin {
   @Inject(
      method = {"method_2910", "method_2902"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$donutMiningTool(class_2338 pos, class_2350 direction, CallbackInfoReturnable<Boolean> cir) {
      if (!bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
         && !bfxqezogxjgsojjjzvw.bszckwcugsbsuzhekpq(pos)) {
         cir.setReturnValue(false);
      }
   }
}
