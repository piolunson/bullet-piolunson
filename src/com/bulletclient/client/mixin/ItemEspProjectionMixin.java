package com.bulletclient.client.mixin;

import com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv;
import com.bulletclient.client.module.modules.combat.bzmjafghqhyoewxwcdt;
import com.bulletclient.client.module.modules.render.bmxhdmsyyewusypwexs;
import com.bulletclient.client.module.modules.render.bobwzwehhhdsnmvhjhg;
import com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw;
import com.bulletclient.client.ui.StreamProofOverlay;
import com.bulletclient.client.util.bkdxymtukwmadcugxhg;
import com.bulletclient.client.util.bpcylktsnloejmpukwm;
import net.minecraft.class_11246;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class ItemEspProjectionMixin {
   @Shadow
   @Final
   private class_11246 field_59966;

   @Inject(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"
      )}
   )
   private void bullet$extractCurrentItemLabels(class_9779 deltaTracker, boolean advanceGameTime, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (client.method_53466() && advanceGameTime && client.field_1687 != null && client.field_1755 == null && !client.field_1690.field_1842) {
         long start = bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.PROJECTED_HUD.bympmmfejkiupmgcybq();

         try {
            this.drawProjectedHud(client);
         } finally {
            bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.PROJECTED_HUD.bqvfnbleutdmpguxhqn(start);
         }
      } else {
         bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.PROJECTED_HUD.bgzuybapmtnvyoriaaq();
      }
   }

   @Unique
   private void drawProjectedHud(class_310 client) {
      bobwzwehhhdsnmvhjhg module = bobwzwehhhdsnmvhjhg.bpyikqyccwtxvjswhbn();
      boolean items = module != null && module.blnkycjhotsdbmeggss();
      bprnrggxkjavxdbroxw playerModule = bprnrggxkjavxdbroxw.bvazrrsbjmxoignupan();
      boolean players = playerModule != null && playerModule.blnkycjhotsdbmeggss();
      bzmjafghqhyoewxwcdt counter = bzmjafghqhyoewxwcdt.byjpjojnwwxvkuqvqhp();
      boolean pops = counter != null && counter.bwkuqlxrhasilazeeka();
      bmxhdmsyyewusypwexs pearls = bmxhdmsyyewusypwexs.bqysktywrxpwncyqgsp;
      boolean predictions = pearls != null && pearls.bgxgmbjmhwcoyiatwbq();
      if (items || players || pops || predictions || bpcylktsnloejmpukwm.bxwbeinnouzmmqpryqu()) {
         class_332 graphics = new class_332(
            client, this.field_59966, (int)client.field_1729.method_68879(client.method_22683()), (int)client.field_1729.method_68883(client.method_22683())
         );
         graphics = StreamProofOverlay.bkctflqpmnptkckehdv(client, graphics);
         if (graphics != null) {
            if (items) {
               module.bfxqezogxjgsojjjzvw(graphics);
            }

            if (players) {
               playerModule.bfxqezogxjgsojjjzvw(graphics);
            }

            if (pops) {
               counter.bfxqezogxjgsojjjzvw(graphics);
            }

            if (predictions) {
               pearls.bfxqezogxjgsojjjzvw(graphics);
            }

            bpcylktsnloejmpukwm.bjbuqboszjjecjhwvtr(graphics);
         }
      }
   }

   @ModifyArg(
      method = {"method_3188"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11286;method_71123(Lorg/joml/Matrix4f;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;",
         ordinal = 0
      ),
      index = 0
   )
   private Matrix4f bullet$observeItemEspProjection(Matrix4f projection) {
      bkdxymtukwmadcugxhg.benumylyzzmtucdkghr(projection);
      return projection;
   }
}
