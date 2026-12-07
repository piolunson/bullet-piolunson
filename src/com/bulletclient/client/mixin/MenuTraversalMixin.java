package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.bygcbzhhqfasvdhrspw;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.function.Consumer;
import net.minecraft.class_11246;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;

@Mixin({class_11246.class})
public class MenuTraversalMixin {
   @WrapOperation(
      method = {"method_71074(Ljava/util/function/Consumer;Lnet/minecraft/class_11246$class_11325;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11246;method_71061(Lnet/minecraft/class_11246$class_11276;Ljava/util/function/Consumer;)V"
      )}
   )
   private void bullet$tagMenuRoot(class_11246 state, @Coerce Object root, Consumer<?> consumer, Operation<Void> original) {
      if (!bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv(state)) {
         original.call(new Object[]{state, root, consumer});
      } else {
         bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv previous = bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv(state, root);

         try {
            original.call(new Object[]{state, root, consumer});
         } finally {
            bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv(previous);
         }
      }
   }
}
