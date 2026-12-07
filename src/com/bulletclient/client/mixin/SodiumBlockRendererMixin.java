package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.brjmflnnuwtobramjjj;
import net.caffeinemc.mods.sodium.client.render.model.MutableQuadViewImpl;
import net.minecraft.class_1087;
import net.minecraft.class_11515;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   targets = {"net/caffeinemc/mods/sodium/client/render/chunk/compile/pipeline/BlockRenderer"},
   remap = false
)
public class SodiumBlockRendererMixin {
   @Unique
   private static final ThreadLocal<Integer> BULLET_ALPHA = ThreadLocal.withInitial(() -> -1);

   @Inject(
      method = {"renderModel"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$xray(class_1087 model, class_2680 state, class_2338 pos, class_2338 origin, CallbackInfo ci) {
      brjmflnnuwtobramjjj xray = brjmflnnuwtobramjjj.bveqewouumgwhktgftm();
      if (xray != null && xray.blnkycjhotsdbmeggss()) {
         if (xray.bvgzgwrclrwtmyyzdmz(state.method_26204())) {
            BULLET_ALPHA.set(-1);
         } else {
            int op = xray.bajhojjupvjvtwzyjgk();
            if (op <= 0) {
               ci.cancel();
            } else {
               BULLET_ALPHA.set(op);
            }
         }
      }
   }

   @Inject(
      method = {"processQuad"},
      at = {@At("HEAD")}
   )
   private void bullet$xrayQuad(MutableQuadViewImpl quad, CallbackInfo ci) {
      int op = (Integer)BULLET_ALPHA.get();
      if (op > 0 && op < 255) {
         for (int i = 0; i < 4; i++) {
            int c = quad.getColor(i);
            int a = c >>> 24 & 0xFF;
            if (a != 0) {
               int na = a * op / 255;
               quad.setColor(i, c & 16777215 | na << 24);
            }
         }

         quad.setRenderType(class_11515.field_60926);
      }
   }
}
