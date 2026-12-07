package com.bulletclient.client.mixin;

import com.bulletclient.client.module.bsxubcxqdnuuobulofm;
import com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr;
import com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.module.modules.render.befdkyxdvwlsgqbwruu;
import com.bulletclient.client.ui.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.util.bdbvqfgrrnlykvtdejv;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import net.minecraft.class_11910;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_3540;
import net.minecraft.class_490;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public class MouseMixin {
   @Shadow
   private double field_1789;
   @Shadow
   private double field_1787;
   @Shadow
   @Final
   private class_3540 field_1793;
   @Shadow
   @Final
   private class_3540 field_1782;

   @Inject(
      method = {"method_55793"},
      at = {@At("HEAD")}
   )
   private void bullet$totemMouseMovement(CallbackInfo ci) {
      if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()) {
         this.field_1789 = this.field_1787 = 0.0;
         this.field_1793.method_15428();
         this.field_1782.method_15428();
      }
   }

   @Inject(
      method = {"method_1598"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$totemScroll(long window, double horizontal, double vertical, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (window == client.method_22683().method_4490()) {
         if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()) {
            ci.cancel();
         } else if (benumylyzzmtucdkghr.bxdqzobyltkxlokvcvp(vertical)) {
            ci.cancel();
         } else {
            if (horizontal != 0.0 || vertical != 0.0) {
               briqjsvflebwnawlima.bckipyeezrozxhdqzvm(Integer.MIN_VALUE);
            }
         }
      }
   }

   @Inject(
      method = {"method_1601"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onBulletMouseButton(long window, class_11910 info, int action, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (window == client.method_22683().method_4490()) {
         bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bmxhdmsyyewusypwexs(bdbvqfgrrnlykvtdejv.bnjcsecaoskfwygvasg(info.comp_4801()), action);
         if (bvvjsfohvxmiundfxqx.bygcbzhhqfasvdhrspw(info.comp_4801(), action)) {
            ci.cancel();
         } else if (benumylyzzmtucdkghr.bzmjafghqhyoewxwcdt(info.comp_4801(), action)) {
            ci.cancel();
         } else if (action == 1) {
            befdkyxdvwlsgqbwruu.bucoluonrhhcgfjnzzy(info.comp_4801(), action);
            if (!bdbvqfgrrnlykvtdejv.bcbazzibbyehjggodax(info.comp_4801())) {
               int code = bdbvqfgrrnlykvtdejv.bnjcsecaoskfwygvasg(info.comp_4801());
               if (client.field_1755 instanceof bqvfnbleutdmpguxhqn gui && gui.bmrnedzqxyqkpollxku()) {
                  gui.bsmeqzoihnuefmyjogr(code);
                  ci.cancel();
               } else if (client.field_1755 != null
                  && client.field_1755.getClass() == class_490.class
                  && bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bghnyqmsipbfbcztnyh(code)) {
                  ci.cancel();
               } else if (client.field_1755 == null) {
                  if (bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.befdkyxdvwlsgqbwruu(code, 0, 0)) {
                     ci.cancel();
                  }
               }
            }
         }
      }
   }
}
