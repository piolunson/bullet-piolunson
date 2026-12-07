package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.bimobfjadcpavqmkrgb;
import com.bulletclient.client.module.modules.render.btaomodwytqnozbssan;
import com.bulletclient.client.ui.StreamProofOverlay;
import com.bulletclient.client.ui.bygcbzhhqfasvdhrspw;
import com.bulletclient.client.util.barhzyuezaudmtvsglg;
import com.bulletclient.client.util.bgchnprwtirmjdwzuhn;
import com.bulletclient.client.util.bjribsytoelitunvykw;
import com.bulletclient.client.util.bjyedcqanizftwwfnec;
import com.bulletclient.client.util.sky.bhchzcpptyvoksmewkr;
import com.bulletclient.client.util.sky.bzkstwxwvmfnbzwwxya;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_4184;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_9922;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public class ChamsFrameMixin {
   @Inject(
      method = {"method_22710(Lnet/minecraft/class_9922;Lnet/minecraft/class_9779;ZLnet/minecraft/class_4184;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"},
      at = {@At("HEAD")}
   )
   private void bullet$beginMaskFrame(
      class_9922 allocator,
      class_9779 delta,
      boolean outline,
      class_4184 camera,
      Matrix4f modelView,
      Matrix4f projection,
      Matrix4f cullingProjection,
      GpuBufferSlice fogBuffer,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo ci
   ) {
      if (!StreamProofOverlay.bavhimnlfcrmflefsyc()) {
         bjribsytoelitunvykw.benumylyzzmtucdkghr(camera);
         bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv(camera, modelView, projection);
         bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr(camera, modelView, projection);
         bgchnprwtirmjdwzuhn.benumylyzzmtucdkghr(camera, modelView, projection);
         barhzyuezaudmtvsglg.benumylyzzmtucdkghr(camera, modelView, projection);
         bjyedcqanizftwwfnec.benumylyzzmtucdkghr(camera, modelView, projection);
         bygcbzhhqfasvdhrspw.benumylyzzmtucdkghr(camera, modelView, projection);
      }
   }

   @Inject(
      method = {"method_22710(Lnet/minecraft/class_9922;Lnet/minecraft/class_9779;ZLnet/minecraft/class_4184;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"},
      at = {@At("TAIL")}
   )
   private void bullet$composeMaskFrame(CallbackInfo ci) {
      if (!StreamProofOverlay.bavhimnlfcrmflefsyc()) {
         bjribsytoelitunvykw.bpiloaylvflochsztxh();
         bzkstwxwvmfnbzwwxya.bpiloaylvflochsztxh();
         bjyedcqanizftwwfnec.bpiloaylvflochsztxh();
         barhzyuezaudmtvsglg.bpiloaylvflochsztxh();
         bgchnprwtirmjdwzuhn.bpiloaylvflochsztxh();
         bygcbzhhqfasvdhrspw.bmbzndomzvxzenmnavl();
      }
   }

   @Inject(
      method = {"close()V", "method_3244(Lnet/minecraft/class_638;)V"},
      at = {@At("HEAD")}
   )
   private void bullet$releaseMaskTargets(CallbackInfo ci) {
      bjribsytoelitunvykw.close();
      bimobfjadcpavqmkrgb.bwgxbwumvrtziiufqyd();
      bzkstwxwvmfnbzwwxya.close();
      bhchzcpptyvoksmewkr.bupjcdexpmkvgzzrtxp();
      bgchnprwtirmjdwzuhn.close();
      barhzyuezaudmtvsglg.close();
      bjyedcqanizftwwfnec.close();
      bygcbzhhqfasvdhrspw.close();
      btaomodwytqnozbssan circles = btaomodwytqnozbssan.bthmcikbbyjmkgxyjgw();
      if (circles != null) {
         circles.bupjcdexpmkvgzzrtxp();
      }
   }
}
