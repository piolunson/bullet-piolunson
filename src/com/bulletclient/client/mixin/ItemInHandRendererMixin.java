package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr;
import com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp;
import com.bulletclient.client.ui.StreamProofOverlay;
import com.bulletclient.client.util.bdzzsdelnrxpmwxmmmu;
import com.bulletclient.client.util.bhwfqjppgafybrdswnz;
import com.bulletclient.client.util.blhnfaxcigroisqupvr;
import com.bulletclient.client.util.bomsyzuxunriwsnfchy;
import com.bulletclient.client.util.bujndhomzbyysvfroeu;
import com.bulletclient.client.util.byjelzpbojcrbjcccwc;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_11659;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_759;
import net.minecraft.class_811;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_759.class})
public abstract class ItemInHandRendererMixin {
   @Unique
   private boolean bullet$armPosePushed;
   @Unique
   private final bomsyzuxunriwsnfchy bullet$handSwing = new bomsyzuxunriwsnfchy();

   @Shadow
   public abstract void method_3233(class_1309 var1, class_1799 var2, class_811 var3, class_4587 var4, class_11659 var5, int var6);

   @WrapOperation(
      method = {"method_22976"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_6055(F)F"
      )}
   )
   private float bullet$renderSwing(class_746 player, float partialTick, Operation<Float> original) {
      float nativePhase = (Float)original.call(new Object[]{player, partialTick});
      if (!StreamProofOverlay.biamoxwlmgdpsuevgpy()) {
         return nativePhase;
      } else {
         bupjcdexpmkvgzzrtxp effects = bupjcdexpmkvgzzrtxp.borqdtoevdruvscsqcc();
         double speed = effects != null && effects.blnkycjhotsdbmeggss() ? effects.bvyqlazrwgwlaklooaz() : 1.0;
         class_310 mc = class_310.method_1551();
         if (!(speed >= 1.0)
            && player == mc.field_1724
            && mc.field_1687 != null
            && player.field_6266 != class_1268.field_5810
            && !player.method_6115()
            && (mc.field_1761 == null || !mc.field_1761.method_2923())) {
            this.bullet$handSwing.bfxqezogxjgsojjjzvw(player, mc.field_1687, player.method_6047().method_7909());
            return this.bullet$handSwing
               .bkctflqpmnptkckehdv(player.field_6012, partialTick, player.field_6252, player.field_6279, nativePhase, player.field_6251, speed);
         } else {
            this.bullet$handSwing.bobwzwehhhdsnmvhjhg();
            return nativePhase;
         }
      }
   }

   @Inject(
      method = {"method_3228"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$animationsPush(
      class_742 player,
      float partialTick,
      float pitch,
      class_1268 hand,
      float swingProgress,
      class_1799 stack,
      float equipProgress,
      class_4587 pose,
      class_11659 collector,
      int light,
      CallbackInfo ci
   ) {
      this.bullet$armPosePushed = false;
      bujndhomzbyysvfroeu.benumylyzzmtucdkghr(player, hand, stack, swingProgress, equipProgress);
      if (StreamProofOverlay.biamoxwlmgdpsuevgpy()) {
         bhwfqjppgafybrdswnz.benumylyzzmtucdkghr grip = bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv(player, hand, stack);
         boolean right = player.method_6068() == class_1306.field_6183;
         boolean sideways = grip.preset() == bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw.SIDEWAYS;
         byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv reference = sideways
            ? null
            : benumylyzzmtucdkghr.bkctflqpmnptkckehdv(player, hand, stack, swingProgress, partialTick);
         if (!sideways && reference == null) {
            pose.method_22903();
            this.bullet$armPosePushed = true;
            grip.applyDefaultAdjustment(pose, right);
            benumylyzzmtucdkghr.bkctflqpmnptkckehdv(pose, player, hand, swingProgress, partialTick, stack, equipProgress);
         } else {
            pose.method_22903();

            try {
               if (sideways) {
                  grip.applySideways(pose, right, swingProgress);
               } else {
                  grip.applyDefaultAdjustment(pose, right);
                  benumylyzzmtucdkghr.bkctflqpmnptkckehdv(pose, reference);
                  pose.method_46416(right ? 0.56F : -0.56F, -0.52F, -0.72F);
               }

               this.method_3233(player, stack, right ? class_811.field_4322 : class_811.field_4321, pose, collector, light);
            } finally {
               pose.method_22909();
            }

            ci.cancel();
         }
      }
   }

   @Inject(
      method = {"method_3228"},
      at = {@At("RETURN")}
   )
   private void bullet$animationsPop(
      class_742 player,
      float partialTick,
      float pitch,
      class_1268 hand,
      float swingProgress,
      class_1799 stack,
      float equipProgress,
      class_4587 pose,
      class_11659 collector,
      int light,
      CallbackInfo ci
   ) {
      if (this.bullet$armPosePushed) {
         pose.method_22909();
         this.bullet$armPosePushed = false;
      }
   }

   @ModifyVariable(
      method = {"method_3228"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 3
   )
   private float bullet$equipProgress(float equipProgress) {
      return StreamProofOverlay.biamoxwlmgdpsuevgpy() ? benumylyzzmtucdkghr.bimobfjadcpavqmkrgb(equipProgress) : equipProgress;
   }

   @WrapMethod(
      method = {"method_3228"}
   )
   private void bullet$tiltOffhandTotem(
      class_742 player,
      float partialTick,
      float pitch,
      class_1268 hand,
      float swing,
      class_1799 stack,
      float equip,
      class_4587 pose,
      class_11659 collector,
      int light,
      Operation<Void> original
   ) {
      bupjcdexpmkvgzzrtxp effects = bupjcdexpmkvgzzrtxp.borqdtoevdruvscsqcc();
      if (StreamProofOverlay.biamoxwlmgdpsuevgpy()
         && hand == class_1268.field_5810
         && stack.method_31574(class_1802.field_8288)
         && player == class_310.method_1551().field_1724
         && effects != null
         && effects.blnkycjhotsdbmeggss()
         && effects.btgfreeculmphtltgme()
         && effects.busjeufeepkgdzadmze()
         && effects.bivxhckfviugjioackl() == bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw.SIDEWAYS) {
         pose.method_22903();

         try {
            bdzzsdelnrxpmwxmmmu.bkctflqpmnptkckehdv(pose, player.method_6068() != class_1306.field_6183);
            original.call(new Object[]{player, partialTick, pitch, hand, swing, stack, equip, pose, collector, light});
         } finally {
            pose.method_22909();
         }
      } else {
         original.call(new Object[]{player, partialTick, pitch, hand, swing, stack, equip, pose, collector, light});
      }
   }

   @WrapMethod(
      method = {"method_3219"}
   )
   private void bullet$capturePlayerArm(class_4587 pose, class_11659 collector, int light, float equip, float swing, class_1306 arm, Operation<Void> original) {
      boolean capture = blhnfaxcigroisqupvr.bkirhobnllvmhzdjejn();
      original.call(new Object[]{pose, collector, light, equip, swing, arm});
      if (capture) {
         blhnfaxcigroisqupvr.bsvyacvxyckcihquccn();
      }
   }

   @WrapMethod(
      method = {"method_3216"}
   )
   private void bullet$captureMapHand(class_4587 pose, class_11659 collector, int light, class_1306 arm, Operation<Void> original) {
      boolean capture = blhnfaxcigroisqupvr.bkirhobnllvmhzdjejn();
      original.call(new Object[]{pose, collector, light, arm});
      if (capture) {
         blhnfaxcigroisqupvr.bsvyacvxyckcihquccn();
      }
   }

   @WrapMethod(
      method = {"method_3223"}
   )
   private void bullet$captureMap(class_4587 pose, class_11659 collector, int light, class_1799 stack, Operation<Void> original) {
      boolean capture = blhnfaxcigroisqupvr.beybycpfvondznhayja();
      original.call(new Object[]{pose, collector, light, stack});
      if (capture) {
         blhnfaxcigroisqupvr.bjcbpyfwlykhumdxbqq();
      }
   }

   @Inject(
      method = {"method_3233"},
      at = {@At("HEAD")}
   )
   private void bullet$referenceItemBegin(
      class_1309 entity, class_1799 stack, class_811 context, class_4587 pose, class_11659 collector, int light, CallbackInfo ci
   ) {
      blhnfaxcigroisqupvr.bkctflqpmnptkckehdv(entity, stack, context, pose);
   }

   @Inject(
      method = {"method_3233"},
      at = {@At("RETURN")}
   )
   private void bullet$referenceItemEnd(
      class_1309 entity, class_1799 stack, class_811 context, class_4587 pose, class_11659 collector, int light, CallbackInfo ci
   ) {
      blhnfaxcigroisqupvr.bkctflqpmnptkckehdv(entity, stack, context);
   }
}
