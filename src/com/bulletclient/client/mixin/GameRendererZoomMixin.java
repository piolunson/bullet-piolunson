package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.biwzzcptwarlwsbpttu;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.class_4184;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_757.class})
public abstract class GameRendererZoomMixin {
   @ModifyReturnValue(
      method = {"method_3196(Lnet/minecraft/class_4184;FZ)F"},
      at = {@At("TAIL")},
      require = 1
   )
   private float bullet$zoomWorld(float original, class_4184 camera, float partialTick, boolean worldProjection) {
      return worldProjection ? biwzzcptwarlwsbpttu.bszckwcugsbsuzhekpq(original) : original;
   }
}
