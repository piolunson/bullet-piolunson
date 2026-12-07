package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bjribsytoelitunvykw;
import com.bulletclient.client.util.bobizisocmaoizclpec;
import com.bulletclient.client.util.bxjghkznnnepmfnhrcp;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_10042;
import net.minecraft.class_1058;
import net.minecraft.class_11659;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_922;
import net.minecraft.class_11683.class_11792;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_922.class})
public abstract class ChamsModelSubmitMixin {
   @Shadow
   public abstract class_2960 method_3885(class_10042 var1);

   @WrapOperation(
      method = {"method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11659;method_73490(Lnet/minecraft/class_3879;Ljava/lang/Object;Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;IIILnet/minecraft/class_1058;ILnet/minecraft/class_11683$class_11792;)V",
         ordinal = 0
      )}
   )
   private <S> void bullet$ownMaskNode(
      class_11659 collector,
      class_3879<? super S> model,
      S rawState,
      class_4587 pose,
      class_1921 nativeType,
      int light,
      int overlay,
      int tint,
      class_1058 sprite,
      int outline,
      class_11792 crumbling,
      Operation<Void> original
   ) {
      original.call(new Object[]{collector, model, rawState, pose, nativeType, light, overlay, tint, sprite, outline, crumbling});
      if (!bxjghkznnnepmfnhrcp.bzczwtgioeqvyxrgpkr() && rawState instanceof class_10042 state) {
         bobizisocmaoizclpec tagged = (bobizisocmaoizclpec)state;
         class_1921 mask = bjribsytoelitunvykw.bkctflqpmnptkckehdv(
            this.method_3885(state), tagged.bullet$getChamsAppearance(), tagged.bullet$getChamsRenderSnapshot()
         );
         if (mask != null) {
            collector.method_73490(model, rawState, pose, mask, light, overlay, tint & 0xFF000000 | 16777215, sprite, 0, null);
         }
      }
   }
}
