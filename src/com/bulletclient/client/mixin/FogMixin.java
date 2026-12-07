package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv;
import com.bulletclient.client.ui.StreamProofOverlay;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_7285;
import net.minecraft.class_758;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_758.class})
public class FogMixin {
   @Inject(
      method = {"method_62185"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void bullet$color(class_4184 camera, float partialTick, class_638 level, int renderDistance, float darkenWorld, CallbackInfoReturnable<Vector4f> cir) {
      if (StreamProofOverlay.bgzxtxglarkaevurudn()) {
         Vector4f vanilla = (Vector4f)cir.getReturnValue();
         Vector4f color = bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(vanilla);
         if (color != vanilla) {
            cir.setReturnValue(color);
         }
      }
   }

   @ModifyArgs(
      method = {"method_3211"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_758;method_71110(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"
      )
   )
   private void bullet$distances(Args args) {
      if (StreamProofOverlay.bgzxtxglarkaevurudn()) {
         class_7285 data = new class_7285();
         data.field_60582 = (Float)args.get(3);
         data.field_60584 = (Float)args.get(4);
         data.field_60583 = (Float)args.get(5);
         data.field_60585 = (Float)args.get(6);
         data.field_60099 = (Float)args.get(7);
         data.field_60100 = (Float)args.get(8);
         bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(data);
         args.set(3, data.field_60582);
         args.set(4, data.field_60584);
         args.set(5, data.field_60583);
         args.set(6, data.field_60585);
         args.set(7, data.field_60099);
         args.set(8, data.field_60100);
      }
   }
}
