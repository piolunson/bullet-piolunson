package com.bulletclient.client.ui;

import com.bulletclient.client.util.baxjewxvdqenxvdizle;
import com.bulletclient.client.util.biqfthtworrceqtofua;
import com.bulletclient.client.util.blsagclgmzaezhezdfp;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import com.mojang.logging.LogUtils;
import java.util.OptionalInt;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import org.joml.Vector2f;

public final class bgqurtxjxahwllrsdlj implements AutoCloseable {
   private static final RenderPipeline bxondeytvfozpiorkze = RenderPipeline.builder(new Snippet[0])
      .withLocation(class_2960.method_60655("bulletclient", "hand_preview_mask"))
      .withVertexShader(class_2960.method_60655("bulletclient", "core/hand_shaders"))
      .withFragmentShader(class_2960.method_60655("bulletclient", "core/hand_preview_mask"))
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .withSampler("PreviewColor")
      .withSampler("PreviewDepth")
      .withoutBlend()
      .build();
   private final biqfthtworrceqtofua brmfofjutckmerpenoy = new biqfthtworrceqtofua();
   private class_6367 bqasbwqhxbspfkniufe;
   private boolean byeukgstjarhbhuphqn;

   public void bkctflqpmnptkckehdv(GpuTextureView var1, GpuTextureView var2, bhxqotgssmnhsolyerz var3) {
      if (!this.byeukgstjarhbhuphqn && var1 != null && var2 != null) {
         int var4 = var1.getWidth(0);
         int var5 = var1.getHeight(0);
         if (blsagclgmzaezhezdfp.bgpglwpfuqryfwhmwcz(var4, var5)) {
            try {
               biqfthtworrceqtofua.bkctflqpmnptkckehdv var6 = var3.bifgduwnxntdxfbljnn();
               bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw var7 = var3.bbrabeaymctlghfcuob();
               if (var7 == null) {
                  return;
               }

               float var8 = 0.5F;
               float var9 = 0.5F;
               if (var6.overlayActive()) {
                  this.bkctflqpmnptkckehdv(var1, var2, var4, var5);
                  Vector2f var10 = bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(var7, var4, var5);
                  var8 = var10.x();
                  var9 = var10.y();
               }

               float var14 = Math.clamp(0.72F * var7.zoom(), 0.55F, 1.0F);
               GpuTextureView var11 = null;
               if (var6.material().style() == blsagclgmzaezhezdfp.benumylyzzmtucdkghr.CAUSTIC && var6.material().fill() > 0.0F) {
                  class_276 var12 = class_310.method_1551().method_1522();
                  var11 = baxjewxvdqenxvdizle.bgfnbmapexybopiwsny(var12.field_1482, var12.field_1481);
               }

               this.brmfofjutckmerpenoy.bkctflqpmnptkckehdv(var1, this.bqasbwqhxbspfkniufe, var2, var2, var2, var11, var6, var8, var9, var14);
            } catch (RuntimeException var13) {
               this.byeukgstjarhbhuphqn = true;
               this.close();
               LogUtils.getLogger().warn("Hand effects preview unavailable", var13);
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(GpuTextureView var1, GpuTextureView var2, int var3, int var4) {
      if (this.bqasbwqhxbspfkniufe != null && (this.bqasbwqhxbspfkniufe.field_1482 != var3 || this.bqasbwqhxbspfkniufe.field_1481 != var4)) {
         this.bqasbwqhxbspfkniufe.method_1238();
         this.bqasbwqhxbspfkniufe = null;
      }

      if (this.bqasbwqhxbspfkniufe == null) {
         this.bqasbwqhxbspfkniufe = new class_6367("Bullet hand preview silhouette", var3, var4, false);
      }

      class_12137 var5 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
      RenderPass var7 = var6.createRenderPass(() -> "Bullet hand preview mask", this.bqasbwqhxbspfkniufe.method_71639(), OptionalInt.empty());

      try {
         var7.setPipeline(bxondeytvfozpiorkze);
         var7.disableScissor();
         var7.bindTexture("PreviewColor", var1, var5);
         var7.bindTexture("PreviewDepth", var2, var5);
         var7.draw(0, 3);
      } catch (Throwable var11) {
         if (var7 != null) {
            try {
               var7.close();
            } catch (Throwable var10) {
               var11.addSuppressed(var10);
            }
         }

         throw var11;
      }

      if (var7 != null) {
         var7.close();
      }
   }

   public void close() {
      if (this.bqasbwqhxbspfkniufe != null) {
         this.bqasbwqhxbspfkniufe.method_1238();
      }

      this.bqasbwqhxbspfkniufe = null;
      this.brmfofjutckmerpenoy.close();
   }
}
