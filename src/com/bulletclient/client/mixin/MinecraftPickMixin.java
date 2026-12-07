package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_757.class})
public class MinecraftPickMixin {
   @WrapOperation(
      method = {"method_3190"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_76762(FLnet/minecraft/class_1297;)Lnet/minecraft/class_239;"
      )}
   )
   private class_239 bullet$backtrackRaycast(class_746 self, float partialTicks, class_1297 camera, Operation<class_239> original) {
      class_310 mc = class_310.method_1551();
      bdyoawrbljahdmcyqqi backTrack = bdyoawrbljahdmcyqqi.blvadojgfekqcyalidg();
      if (backTrack == null || !backTrack.blnkycjhotsdbmeggss() || mc.field_1687 == null || mc.field_1724 == null) {
         return (class_239)original.call(new Object[]{self, partialTicks, camera});
      } else if (backTrack.bvjrgiquxecitvorsbi()) {
         return bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw(() -> (class_239)original.call(new Object[]{self, partialTicks, camera}));
      } else {
         bdyoawrbljahdmcyqqi.bgqurtxjxahwllrsdlj(partialTicks);
         Map<class_1297, class_243> savedPos = new HashMap();
         Map<class_1297, class_238> savedBb = new HashMap();

         class_239 var20;
         try {
            for (class_1297 player : bdyoawrbljahdmcyqqi.bfmplbqjielppdyllvd()) {
               class_243 live = player.method_73189();
               class_243 past = bdyoawrbljahdmcyqqi.bvophianfmxfommakaa(player);
               if (past != null && !past.equals(live)) {
                  EntityAccessor accessor = (EntityAccessor)player;
                  class_238 liveBb = accessor.bullet$getBoundingBox();
                  savedPos.put(player, accessor.bullet$getPosition());
                  savedBb.put(player, liveBb);
                  accessor.bullet$setPosition(past);
                  accessor.bullet$setBoundingBox(bdyoawrbljahdmcyqqi.bxqegnymqbwnrqvpjqo(player));
               }
            }

            var20 = (class_239)original.call(new Object[]{self, partialTicks, camera});
         } finally {
            for (Entry<class_1297, class_243> entry : savedPos.entrySet()) {
               ((EntityAccessor)entry.getKey()).bullet$setPosition((class_243)entry.getValue());
            }

            for (Entry<class_1297, class_238> entry : savedBb.entrySet()) {
               ((EntityAccessor)entry.getKey()).bullet$setBoundingBox((class_238)entry.getValue());
            }
         }

         return var20;
      }
   }
}
