package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bnfiksxhvqhbkefhdec;
import net.minecraft.class_10017;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_897.class})
public abstract class FriendsNameTagMixin {
   @Inject(
      method = {"method_62354(Lnet/minecraft/class_1297;Lnet/minecraft/class_10017;F)V"},
      at = {@At("RETURN")}
   )
   private void bullet$appendFriendBadge(class_1297 entity, class_10017 state, float delta, CallbackInfo callback) {
      if (state.field_53337 != null && entity instanceof class_1657 player && bnfiksxhvqhbkefhdec.bygcbzhhqfasvdhrspw(player)) {
         state.field_53337 = bnfiksxhvqhbkefhdec.bzkstwxwvmfnbzwwxya(state.field_53337);
      }
   }
}
