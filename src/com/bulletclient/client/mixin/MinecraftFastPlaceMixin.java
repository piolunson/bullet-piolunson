package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bobwzwehhhdsnmvhjhg;
import com.bulletclient.client.module.modules.movement.bvvjsfohvxmiundfxqx;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public class MinecraftFastPlaceMixin {
   @Inject(
      method = {"method_1583"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$scaffoldUse(CallbackInfo ci) {
      bvvjsfohvxmiundfxqx scaffold = bvvjsfohvxmiundfxqx.bnfzgyepmwkfytncqnv();
      if (scaffold != null && scaffold.bnqwlbgtswoezrxufrb()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_1583"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$fastPlaceSuppress(CallbackInfo ci) {
      bobwzwehhhdsnmvhjhg fastPlace = bobwzwehhhdsnmvhjhg.byfsgdxrollutceygtc();
      if (fastPlace != null && fastPlace.bnqwlbgtswoezrxufrb()) {
         ci.cancel();
      }
   }
}
