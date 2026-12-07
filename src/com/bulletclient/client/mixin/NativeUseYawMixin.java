package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bobwzwehhhdsnmvhjhg;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.buxwgylesshlhtekqng;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({class_636.class})
public abstract class NativeUseYawMixin {
   @WrapMethod(
      method = {"method_2896(Lnet/minecraft/class_746;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;"}
   )
   private class_1269 bullet$continuousNativeBlockUseYaw(class_746 player, class_1268 hand, class_3965 hit, Operation<class_1269> original) {
      if (player == null) {
         return (class_1269)original.call(new Object[]{player, hand, hit});
      } else {
         bobwzwehhhdsnmvhjhg.bxncoqjatpdqxpxgouc(player);
         float physicalYaw = player.method_36454();
         if (!Float.isFinite(physicalYaw)) {
            return (class_1269)original.call(new Object[]{player, hand, hit});
         } else {
            buxwgylesshlhtekqng.bkctflqpmnptkckehdv projection = bdouxrpiozhfqfxdiem.bvvjsfohvxmiundfxqx(player, physicalYaw);
            if (projection.nativeYaw() == physicalYaw) {
               return (class_1269)original.call(new Object[]{player, hand, hit});
            } else {
               class_1269 var7;
               try {
                  player.method_36456(projection.nativeYaw());
                  var7 = (class_1269)original.call(new Object[]{player, hand, hit});
               } finally {
                  player.method_36456(projection.restore(player.method_36454()));
               }

               return var7;
            }
         }
      }
   }

   @WrapMethod(
      method = {"method_2919(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"}
   )
   private class_1269 bullet$continuousNativeUseYaw(class_1657 player, class_1268 hand, Operation<class_1269> original) {
      if (player == null) {
         return (class_1269)original.call(new Object[]{player, hand});
      } else {
         bobwzwehhhdsnmvhjhg.bxncoqjatpdqxpxgouc(player);
         float physicalYaw = player.method_36454();
         if (!Float.isFinite(physicalYaw)) {
            return (class_1269)original.call(new Object[]{player, hand});
         } else {
            buxwgylesshlhtekqng.bkctflqpmnptkckehdv projection = bdouxrpiozhfqfxdiem.bvvjsfohvxmiundfxqx(player, physicalYaw);
            if (projection.nativeYaw() == physicalYaw) {
               return (class_1269)original.call(new Object[]{player, hand});
            } else {
               class_1269 var6;
               try {
                  player.method_36456(projection.nativeYaw());
                  var6 = (class_1269)original.call(new Object[]{player, hand});
               } finally {
                  player.method_36456(projection.restore(player.method_36454()));
               }

               return var6;
            }
         }
      }
   }
}
