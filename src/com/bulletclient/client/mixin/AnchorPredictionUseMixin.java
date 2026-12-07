package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bsxubcxqdnuuobulofm;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({class_636.class})
public abstract class AnchorPredictionUseMixin {
   @WrapMethod(
      method = {"method_2896"}
   )
   private class_1269 bullet$observeAnchorUse(class_746 actor, class_1268 hand, class_3965 hit, Operation<class_1269> original) {
      class_1269 var7;
      try (bsxubcxqdnuuobulofm.benumylyzzmtucdkghr scope = bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv((class_636)this, actor, hand, hit)) {
         class_1269 result = (class_1269)original.call(new Object[]{actor, hand, hit});

         try {
            scope.bkctflqpmnptkckehdv(result);
         } catch (RuntimeException var9) {
         }

         var7 = result;
      }

      return var7;
   }
}
