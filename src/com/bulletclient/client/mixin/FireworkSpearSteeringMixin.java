package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bhlnjkjecynkkuuajfo;
import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.util.bcelrbgusqneyedjyxk;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bskwywutpnxuphvwmiz;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_1309;
import net.minecraft.class_1671;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_1671.class})
public abstract class FireworkSpearSteeringMixin {
   @Shadow
   private class_1309 field_7616;

   @ModifyExpressionValue(
      method = {"method_5773"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1309;method_5720()Lnet/minecraft/class_243;"
      )},
      require = 1,
      expect = 1
   )
   private class_243 bullet$spearBoostLook(class_243 original) {
      class_310 client = class_310.method_1551();
      class_746 player = client.field_1724;
      class_634 handler = client.method_1562();
      if (player != null
         && this.field_7616 == player
         && client.field_1687 != null
         && player.method_73183() == client.field_1687
         && handler != null
         && player.method_6128()
         && bcelrbgusqneyedjyxk.bghnyqmsipbfbcztnyh(player.method_6047())
         && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()) {
         btaomodwytqnozbssan owner = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
         if (owner instanceof bhlnjkjecynkkuuajfo && owner.bfnsuzvcsbyccduijpu() && owner.boywyniczxrvimydlrx()) {
            bskwywutpnxuphvwmiz.bkctflqpmnptkckehdv look = bskwywutpnxuphvwmiz.bkctflqpmnptkckehdv(
               player,
               client.field_1687,
               handler.method_48296(),
               bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy(),
               bdouxrpiozhfqfxdiem.bmwnpivzwziobrkmugp(),
               bdouxrpiozhfqfxdiem.bxqfvzmycmxrbmljegc(),
               bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs()
            );
            return look == null ? original : class_243.method_1030(look.pitch(), look.yaw());
         } else {
            return original;
         }
      } else {
         return original;
      }
   }
}
