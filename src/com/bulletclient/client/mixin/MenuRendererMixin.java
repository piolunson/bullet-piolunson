package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.bygcbzhhqfasvdhrspw;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexFormat.class_5595;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.class_11228;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_11246;
import net.minecraft.class_276;
import net.minecraft.class_287;
import net.minecraft.class_8030;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_11228.class})
public class MenuRendererMixin {
   @Shadow
   @Final
   private class_11246 field_59914;
   @Shadow
   @Final
   private List<?> field_59915;
   @Shadow
   @Final
   private List<?> field_60310;
   @Shadow
   private class_287 field_60037;
   @Shadow
   private RenderPipeline field_60035;
   @Shadow
   private class_11231 field_60036;
   @Shadow
   private class_8030 field_60034;
   @Unique
   private final List<Boolean> bullet$meshOwners = new ArrayList();
   @Unique
   private final List<Boolean> bullet$drawOwners = new ArrayList();
   @Unique
   private boolean bullet$batchOwner;
   @Unique
   private int bullet$meshCount;
   @Unique
   private boolean bullet$tracking;

   @Shadow
   private void method_71286(class_287 builder, RenderPipeline pipeline, class_11231 texture, class_8030 scissor) {
      throw new AssertionError();
   }

   @WrapMethod(
      method = {"method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"}
   )
   private void bullet$menuFrame(GpuBufferSlice parameters, Operation<Void> original) {
      bygcbzhhqfasvdhrspw.bgnozgroakceonuqchl();
      this.bullet$meshOwners.clear();
      this.bullet$drawOwners.clear();
      this.bullet$batchOwner = false;
      this.bullet$tracking = bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv(this.field_59914);
      bygcbzhhqfasvdhrspw.bfxqezogxjgsojjjzvw(this.field_59914);
      boolean complete = false;

      try {
         original.call(new Object[]{parameters});
         complete = true;
      } finally {
         bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv(this.field_59914, complete);
         this.bullet$meshOwners.clear();
         this.bullet$drawOwners.clear();
         this.bullet$tracking = false;
      }
   }

   @Inject(
      method = {"method_71287"},
      at = {@At("HEAD")}
   )
   private void bullet$splitMenuBatch(class_11244 state, CallbackInfo ci) {
      if (this.bullet$tracking) {
         boolean owner = bygcbzhhqfasvdhrspw.benumylyzzmtucdkghr(this.field_59914);
         if (owner != this.bullet$batchOwner && this.field_60037 != null) {
            this.method_71286(this.field_60037, this.field_60035, this.field_60036, this.field_60034);
            this.field_60037 = null;
            this.field_60035 = null;
            this.field_60036 = null;
            this.field_60034 = null;
         }

         this.bullet$batchOwner = owner;
      }
   }

   @Inject(
      method = {"method_71286"},
      at = {@At("HEAD")}
   )
   private void bullet$beforeMesh(class_287 builder, RenderPipeline pipeline, class_11231 texture, class_8030 scissor, CallbackInfo ci) {
      if (this.bullet$tracking) {
         this.bullet$meshCount = this.field_60310.size();
      }
   }

   @Inject(
      method = {"method_71286"},
      at = {@At("TAIL")}
   )
   private void bullet$afterMesh(class_287 builder, RenderPipeline pipeline, class_11231 texture, class_8030 scissor, CallbackInfo ci) {
      if (this.bullet$tracking) {
         for (int i = this.bullet$meshCount; i < this.field_60310.size(); i++) {
            this.bullet$meshOwners.add(this.bullet$batchOwner);
         }
      }
   }

   @Inject(
      method = {"method_71292"},
      at = {@At("TAIL")}
   )
   private void bullet$drawOwnership(CallbackInfo ci) {
      if (this.bullet$tracking) {
         this.bullet$drawOwners.clear();
         if (this.bullet$meshOwners.size() == this.field_59915.size()) {
            this.bullet$drawOwners.addAll(this.bullet$meshOwners);
         }
      }
   }

   @WrapOperation(
      method = {"method_71291"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11228;method_71289(Ljava/util/function/Supplier;Lnet/minecraft/class_276;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;II)V"
      )}
   )
   private void bullet$mirrorMenuDraws(
      class_11228 renderer,
      Supplier<String> name,
      class_276 main,
      GpuBufferSlice projection,
      GpuBufferSlice transforms,
      GpuBuffer indices,
      class_5595 indexType,
      int from,
      int to,
      Operation<Void> original
   ) {
      original.call(new Object[]{renderer, name, main, projection, transforms, indices, indexType, from, to});
      if (bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv(this.field_59914) && this.bullet$drawOwners.size() == this.field_59915.size()) {
         try {
            int start = from;

            while (start < to) {
               if (!(Boolean)this.bullet$drawOwners.get(start)) {
                  start++;
               } else {
                  int end = start + 1;

                  while (end < to && this.bullet$drawOwners.get(end)) {
                     end++;
                  }

                  class_276 target = bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv(this.field_59914, main);
                  if (target == null) {
                     return;
                  }

                  original.call(
                     new Object[]{renderer, (Supplier)() -> "Bullet menu-only snapshot", target, projection, transforms, indices, indexType, start, end}
                  );
                  bygcbzhhqfasvdhrspw.bshwwpgljfkkiuwxkov();
                  start = end;
               }
            }
         } catch (RuntimeException var14) {
            bygcbzhhqfasvdhrspw.benumylyzzmtucdkghr(var14);
         }
      }
   }
}
