package com.bulletclient.client.util;

import com.bulletclient.client.mixin.RenderTypeInvoker;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.OptionalInt;
import java.util.WeakHashMap;
import net.minecraft.class_10042;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_12246;
import net.minecraft.class_12247;
import net.minecraft.class_1297;
import net.minecraft.class_1921;
import net.minecraft.class_2561;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4588;
import net.minecraft.class_6367;
import net.minecraft.class_9801;
import org.joml.Matrix4fc;

public final class bjribsytoelitunvykw {
   public static final int btiufzhnqofwfgiptkl = 96;
   private static final int bofjsbrcyzsaomlgdyh = 128;
   private static final class_310 bhrnbcnlajxgwtinibj = class_310.method_1551();
   private static final RenderPipeline briuhmgjrwtzocynmss = RenderPipeline.builder(new Snippet[0])
      .withLocation(class_2960.method_60655("bulletclient", "pipeline/chams_mask"))
      .withVertexShader(class_2960.method_60655("bulletclient", "core/chams_mask"))
      .withFragmentShader(class_2960.method_60655("bulletclient", "core/chams_mask"))
      .withUniform("DynamicTransforms", class_10789.field_60031)
      .withUniform("Projection", class_10789.field_60031)
      .withSampler("Sampler0")
      .withVertexFormat(class_290.field_1580, class_5596.field_27382)
      .withoutBlend()
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthWrite(true)
      .withCull(false)
      .build();
   private static final RenderPipeline bavtydykzjuvecqpgor = bhchzcpptyvoksmewkr("chams_blur", false);
   private static final RenderPipeline bbntqzxlworspqmaequ = bhchzcpptyvoksmewkr("chams_compose", true);
   private static final LinkedHashMap<bjribsytoelitunvykw.bvvjsfohvxmiundfxqx, class_1921> bezgntjzdlvlljnjcik = new LinkedHashMap(16, 0.75F, true);
   private static final Map<class_1921, bjribsytoelitunvykw.bvvjsfohvxmiundfxqx> bpunxghrpsoudqvuowb = new WeakHashMap();
   private static final bjribsytoelitunvykw.bkctflqpmnptkckehdv bohoivflgvtslejqgsq = new bjribsytoelitunvykw.bkctflqpmnptkckehdv("world");
   private static final bjribsytoelitunvykw.bkctflqpmnptkckehdv byotejoxfrhyytbpolq = new bjribsytoelitunvykw.bkctflqpmnptkckehdv("preview");
   private static final ByteBuffer bsqydpblsujqqzfcyfy = ByteBuffer.allocateDirect(96).order(ByteOrder.nativeOrder());
   private static GpuBuffer bxycsehqptckbalssuw;
   private static bjribsytoelitunvykw.bfxqezogxjgsojjjzvw bztuwarnidrjcihdfxq;
   private static Object bqvfnbleutdmpguxhqn;
   private static long bmfjrvjmomhjzpcpyue;
   private static long btrilzmivmrjvvpcojo;
   private static int btxtnywumdfuyghvsjc;
   private static final class_4588 bwylregwrwoigsdenys = new class_4588() {
      public class_4588 method_22912(float var1, float var2, float var3) {
         return this;
      }

      public class_4588 method_1336(int var1, int var2, int var3, int var4) {
         return this;
      }

      public class_4588 method_39415(int var1) {
         return this;
      }

      public class_4588 method_22913(float var1, float var2) {
         return this;
      }

      public class_4588 method_60796(int var1, int var2) {
         return this;
      }

      public class_4588 method_22921(int var1, int var2) {
         return this;
      }

      public class_4588 method_22914(float var1, float var2, float var3) {
         return this;
      }

      public class_4588 method_75298(float var1) {
         return this;
      }
   };

   private bjribsytoelitunvykw() {
   }

   public static bjribsytoelitunvykw.benumylyzzmtucdkghr bgbjwvtqnbjnpkxqrjx() {
      bjribsytoelitunvykw.bfxqezogxjgsojjjzvw var0 = bztuwarnidrjcihdfxq;
      int var1 = btxtnywumdfuyghvsjc;
      bztuwarnidrjcihdfxq = null;
      btxtnywumdfuyghvsjc = var1 + 1;
      return new bjribsytoelitunvykw.benumylyzzmtucdkghr(var0, var1);
   }

   public static void benumylyzzmtucdkghr(class_4184 var0) {
      if (bqvfnbleutdmpguxhqn != bhrnbcnlajxgwtinibj.field_1687) {
         close();
         bqvfnbleutdmpguxhqn = bhrnbcnlajxgwtinibj.field_1687;
      }

      com.bulletclient.client.module.modules.render.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.render.brtrqdjaojhkiehriqq.beoxdgfxvqxqbqcxylh();
      if (bhrnbcnlajxgwtinibj.field_1687 != null && var1 != null && var1.blnkycjhotsdbmeggss()) {
         class_276 var2 = bhrnbcnlajxgwtinibj.method_1522();
         bztuwarnidrjcihdfxq = new bjribsytoelitunvykw.bfxqezogxjgsojjjzvw(
            bhrnbcnlajxgwtinibj.field_1687,
            bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.WORLD,
            var1.bigjymcbvfatzkisakq(),
            bohoivflgvtslejqgsq,
            var2.method_71639(),
            var2.method_71640(),
            var2.field_1482,
            var2.field_1481,
            1.0F,
            1.0F,
            var0.method_71156().field_1351
         );
      } else {
         bztuwarnidrjcihdfxq = null;
         bohoivflgvtslejqgsq.close();
      }
   }

   public static busbuyzahblgicbusjp.bkctflqpmnptkckehdv benumylyzzmtucdkghr(class_1297 var0, float var1) {
      if (bztuwarnidrjcihdfxq == null || bztuwarnidrjcihdfxq.byeukgstjarhbhuphqn) {
         return null;
      } else if (bztuwarnidrjcihdfxq.bjkgqrwupgkecwyprek == bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.PREVIEW) {
         return bztuwarnidrjcihdfxq.bvupeyiagcvxbwzgziw;
      } else {
         com.bulletclient.client.module.modules.render.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.render.brtrqdjaojhkiehriqq.beoxdgfxvqxqbqcxylh();
         return var2 == null ? null : var2.benumylyzzmtucdkghr(var0, var1);
      }
   }

   public static bmcblrgjpntwwfbjydt bkctflqpmnptkckehdv(class_10042 var0) {
      if (bztuwarnidrjcihdfxq == null) {
         return null;
      } else {
         boolean var1 = bztuwarnidrjcihdfxq.bjkgqrwupgkecwyprek == bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.PREVIEW;
         return new bmcblrgjpntwwfbjydt(
            bztuwarnidrjcihdfxq.bftdkslkgsvmrtflsbx,
            bztuwarnidrjcihdfxq.bjbtrzvyzdshklpwayq,
            bztuwarnidrjcihdfxq.beywfflymhatptgqjca,
            var1 ? bztuwarnidrjcihdfxq.bvvulanvthrjcuwuuqg : var0.field_53326,
            var1 ? bztuwarnidrjcihdfxq.bkaxuepkvhcpvpavbsm : var0.field_53330,
            bztuwarnidrjcihdfxq.bjkgqrwupgkecwyprek,
            var1 ? bztuwarnidrjcihdfxq.bjswpvphhsvvwxmrjie : 1.0
         );
      }
   }

   public static void bkctflqpmnptkckehdv(bobizisocmaoizclpec var0, busbuyzahblgicbusjp.bkctflqpmnptkckehdv var1) {
      var0.bullet$setChamsAppearance(var1);
      var0.bullet$setChamsRenderSnapshot(
         var1 == null ? null : new bmcblrgjpntwwfbjydt(-1L, var0, 0.0, 0.0, 0.0, bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.PREVIEW)
      );
   }

   public static bjribsytoelitunvykw.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(
      GpuTextureView var0,
      GpuTextureView var1,
      int var2,
      int var3,
      float var4,
      float var5,
      busbuyzahblgicbusjp.bkctflqpmnptkckehdv var6,
      double var7,
      double var9
   ) {
      bjribsytoelitunvykw.bfxqezogxjgsojjjzvw var11 = bztuwarnidrjcihdfxq;
      if (btxtnywumdfuyghvsjc <= 1
         && (var11 == null || var11.bjkgqrwupgkecwyprek != bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.PREVIEW)
         && var0 != null
         && var1 != null
         && var6 != null
         && bgpglwpfuqryfwhmwcz(var2, var3)
         && Float.isFinite(var4)
         && Float.isFinite(var5)
         && !(var4 <= 0.0F)
         && !(var5 <= 0.0F)
         && Double.isFinite(var7)
         && Double.isFinite(var9)
         && !(Math.abs(var9) < 1.0E-6)) {
         bztuwarnidrjcihdfxq = new bjribsytoelitunvykw.bfxqezogxjgsojjjzvw(
            var0,
            bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.PREVIEW,
            var6.params(),
            byotejoxfrhyytbpolq,
            var0,
            var1,
            var2,
            var3,
            Math.min(4.0F, var4),
            Math.min(4.0F, var5),
            0.0
         );
         bztuwarnidrjcihdfxq.bvupeyiagcvxbwzgziw = var6;
         bztuwarnidrjcihdfxq.bvvulanvthrjcuwuuqg = var7;
         bztuwarnidrjcihdfxq.bkaxuepkvhcpvpavbsm = Math.abs(var9);
         bztuwarnidrjcihdfxq.bjswpvphhsvvwxmrjie = Math.copySign(1.0, var9);
         return new bjribsytoelitunvykw.bsxubcxqdnuuobulofm(var11);
      } else {
         bztuwarnidrjcihdfxq = null;
         return new bjribsytoelitunvykw.bsxubcxqdnuuobulofm(var11);
      }
   }

   public static bjribsytoelitunvykw.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(
      GpuTextureView var0, GpuTextureView var1, int var2, int var3, float var4, float var5, busbuyzahblgicbusjp.bkctflqpmnptkckehdv var6
   ) {
      bjribsytoelitunvykw.bsxubcxqdnuuobulofm var7 = bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, 0.0, 1.0);
      if (var7.blnlzdhghcirbfnhrwr != null) {
         var7.blnlzdhghcirbfnhrwr.bkaxuepkvhcpvpavbsm = 0.0;
      }

      return var7;
   }

   public static void bkctflqpmnptkckehdv(bobizisocmaoizclpec var0, class_10042 var1) {
      if (bztuwarnidrjcihdfxq != null
         && bztuwarnidrjcihdfxq.bjkgqrwupgkecwyprek == bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.PREVIEW
         && !(bztuwarnidrjcihdfxq.bkaxuepkvhcpvpavbsm <= 0.0)) {
         var0.bullet$setChamsAppearance(bztuwarnidrjcihdfxq.bvupeyiagcvxbwzgziw);
         var0.bullet$setChamsRenderSnapshot(bkctflqpmnptkckehdv(var1));
      }
   }

   public static void bkctflqpmnptkckehdv(bobizisocmaoizclpec var0, class_10042 var1, Matrix4fc var2) {
      if (bztuwarnidrjcihdfxq != null
         && bztuwarnidrjcihdfxq.bjkgqrwupgkecwyprek == bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.PREVIEW
         && var0.bullet$getChamsAppearance() == bztuwarnidrjcihdfxq.bvupeyiagcvxbwzgziw) {
         bizabzxhlulkifglzyv.bkctflqpmnptkckehdv var3 = bizabzxhlulkifglzyv.bkctflqpmnptkckehdv(var2, var1.field_53330);
         if (var3 == null) {
            var0.bullet$setChamsRenderSnapshot(null);
         } else {
            bztuwarnidrjcihdfxq.bvvulanvthrjcuwuuqg = var3.feetY();
            bztuwarnidrjcihdfxq.bkaxuepkvhcpvpavbsm = var3.height();
            bztuwarnidrjcihdfxq.bjswpvphhsvvwxmrjie = var3.direction();
            bkctflqpmnptkckehdv(var0, var1);
         }
      }
   }

   public static class_1921 bkctflqpmnptkckehdv(class_2960 var0, busbuyzahblgicbusjp.bkctflqpmnptkckehdv var1, bmcblrgjpntwwfbjydt var2) {
      if (bkctflqpmnptkckehdv(var1, var2) && bztuwarnidrjcihdfxq.bnbugsqwbvlmxgvteay < 96 && var0 != null) {
         busbuyzahblgicbusjp.benumylyzzmtucdkghr var3 = bztuwarnidrjcihdfxq.bhcvlrlbzukadypnuvo;
         if (!(var3.fillAlpha() <= 0.0F) || !(var3.outlineAlpha() <= 0.0F) || !(var3.glowRadius() <= 0.0F) && !(var3.glowIntensity() <= 0.0F)) {
            bjribsytoelitunvykw.bvvjsfohvxmiundfxqx var4 = new bjribsytoelitunvykw.bvvjsfohvxmiundfxqx(
               var0,
               bztuwarnidrjcihdfxq.bjkgqrwupgkecwyprek,
               bztuwarnidrjcihdfxq.bjkgqrwupgkecwyprek == bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.WORLD ? bqvfnbleutdmpguxhqn : null
            );
            class_1921 var5 = (class_1921)bezgntjzdlvlljnjcik.get(var4);
            if (var5 == null) {
               var5 = RenderTypeInvoker.bullet$create(
                  "bullet_chams_mask_" + var0 + "_" + bztuwarnidrjcihdfxq.bjkgqrwupgkecwyprek,
                  class_12247.method_75927(briuhmgjrwtzocynmss)
                     .method_75934("Sampler0", var0)
                     .method_75931(
                        new class_12246(
                           "Chams owned mask", () -> bztuwarnidrjcihdfxq == null ? null : bztuwarnidrjcihdfxq.bcjysnurqccwcloehvs.bqasbwqhxbspfkniufe
                        )
                     )
                     .method_75938()
               );
               bezgntjzdlvlljnjcik.put(var4, var5);
               bpunxghrpsoudqvuowb.put(var5, var4);
               if (bezgntjzdlvlljnjcik.size() > 128) {
                  bezgntjzdlvlljnjcik.remove(bezgntjzdlvlljnjcik.keySet().iterator().next());
               }
            }

            bztuwarnidrjcihdfxq.bnbugsqwbvlmxgvteay++;
            return var5;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_1921 var0) {
      return bpunxghrpsoudqvuowb.containsKey(var0);
   }

   public static class_4588 bkctflqpmnptkckehdv(class_1921 var0, class_4588 var1, bobizisocmaoizclpec var2) {
      if (!bkctflqpmnptkckehdv(var0)) {
         return var1;
      } else {
         busbuyzahblgicbusjp.bkctflqpmnptkckehdv var3 = var2.bullet$getChamsAppearance();
         bmcblrgjpntwwfbjydt var4 = var2.bullet$getChamsRenderSnapshot();
         return (class_4588)(bkctflqpmnptkckehdv(var3, var4) ? new bwneuuknicpsalbtyhj(var1, var3, var4) : bwylregwrwoigsdenys);
      }
   }

   private static boolean bkctflqpmnptkckehdv(busbuyzahblgicbusjp.bkctflqpmnptkckehdv var0, bmcblrgjpntwwfbjydt var1) {
      return bztuwarnidrjcihdfxq != null
         && !bztuwarnidrjcihdfxq.byeukgstjarhbhuphqn
         && var0 != null
         && var1 != null
         && var1.valid()
         && var1.frameId() == bztuwarnidrjcihdfxq.bftdkslkgsvmrtflsbx
         && var1.worldToken() == bztuwarnidrjcihdfxq.bjbtrzvyzdshklpwayq
         && var1.kind() == bztuwarnidrjcihdfxq.bjkgqrwupgkecwyprek;
   }

   public static void bkctflqpmnptkckehdv(class_1921 var0, class_9801 var1, Runnable var2) {
      bjribsytoelitunvykw.bvvjsfohvxmiundfxqx var3 = (bjribsytoelitunvykw.bvvjsfohvxmiundfxqx)bpunxghrpsoudqvuowb.get(var0);
      if (bztuwarnidrjcihdfxq != null
         && !bztuwarnidrjcihdfxq.byeukgstjarhbhuphqn
         && var3 != null
         && var3.kind == bztuwarnidrjcihdfxq.bjkgqrwupgkecwyprek
         && (var3.kind != bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.WORLD || var3.worldToken == bqvfnbleutdmpguxhqn)
         && var1.method_60822().comp_751() != 0) {
         bjribsytoelitunvykw.bfxqezogxjgsojjjzvw var4 = bztuwarnidrjcihdfxq;

         try {
            if (!bgpglwpfuqryfwhmwcz(var4.buffuuaucorllkbbolr, var4.bhxrssaonuwzeycyhqy)) {
               throw new IllegalStateException("Unsupported mask dimensions");
            }

            var4.bcjysnurqccwcloehvs.balpwbirdtcjsyomfzp(var4.buffuuaucorllkbbolr, var4.bhxrssaonuwzeycyhqy);
            if (!var4.bdrajityvsisgoqpzvy) {
               RenderSystem.getDevice()
                  .createCommandEncoder()
                  .clearColorAndDepthTextures(
                     var4.bcjysnurqccwcloehvs.bqasbwqhxbspfkniufe.method_30277(), 0, var4.bcjysnurqccwcloehvs.bqasbwqhxbspfkniufe.method_30278(), 1.0
                  );
               var4.bdrajityvsisgoqpzvy = true;
            }

            boolean var5 = bjsgadaoxdgypzjgjtj.bkctflqpmnptkckehdv(
               () -> RenderSystem.outputColorTextureOverride,
               () -> RenderSystem.outputDepthTextureOverride,
               var0x -> RenderSystem.outputColorTextureOverride = var0x,
               var0x -> RenderSystem.outputDepthTextureOverride = var0x,
               var4.bcjysnurqccwcloehvs.bqasbwqhxbspfkniufe.method_71639(),
               var4.bcjysnurqccwcloehvs.bqasbwqhxbspfkniufe.method_71640(),
               var2
            );
            if (var5) {
               var4.bakeyrramtehcabkzfu++;
            }
         } catch (LinkageError | RuntimeException var6) {
            var4.byeukgstjarhbhuphqn = true;
            var1.close();
            benumylyzzmtucdkghr(var6);
         }
      } else {
         var1.close();
      }
   }

   public static void bpiloaylvflochsztxh() {
      if (bztuwarnidrjcihdfxq != null && bztuwarnidrjcihdfxq.bjkgqrwupgkecwyprek == bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.WORLD) {
         try {
            baslxqtbkepyphpwjjd();
         } finally {
            bztuwarnidrjcihdfxq = null;
         }
      }
   }

   private static void baslxqtbkepyphpwjjd() {
      bjribsytoelitunvykw.bfxqezogxjgsojjjzvw var0 = bztuwarnidrjcihdfxq;
      if (var0 != null && !var0.byeukgstjarhbhuphqn && var0.bakeyrramtehcabkzfu != 0 && var0.bdrajityvsisgoqpzvy && var0.bvnkmudlljmfxwfnfuo != null) {
         try {
            if (var0.bvnkmudlljmfxwfnfuo.texture().getWidth(0) != var0.buffuuaucorllkbbolr
               || var0.bvnkmudlljmfxwfnfuo.texture().getHeight(0) != var0.bhxrssaonuwzeycyhqy) {
               return;
            }

            boolean var1 = var0.bhcvlrlbzukadypnuvo.glowRadius() > 0.0F && var0.bhcvlrlbzukadypnuvo.glowIntensity() > 0.0F;
            bjvqnojiszkxaonlyjy.bkctflqpmnptkckehdv var2 = bjvqnojiszkxaonlyjy.bcychykbhkvhpabaqdh(var0.buffuuaucorllkbbolr, var0.bhxrssaonuwzeycyhqy);
            if (var1) {
               var0.bcjysnurqccwcloehvs.bepdoysokkaokjgcnpg(var2.width(), var2.height());
               bkctflqpmnptkckehdv(
                  var0,
                  var0.bcjysnurqccwcloehvs.btyinmcdmvkscnqvjfq.method_71639(),
                  var0.bcjysnurqccwcloehvs.bqasbwqhxbspfkniufe.method_71639(),
                  bavtydykzjuvecqpgor,
                  0,
                  true,
                  var2
               );
               bkctflqpmnptkckehdv(
                  var0,
                  var0.bcjysnurqccwcloehvs.bpnegkaxyfyqncvwmec.method_71639(),
                  var0.bcjysnurqccwcloehvs.btyinmcdmvkscnqvjfq.method_71639(),
                  bavtydykzjuvecqpgor,
                  1,
                  true,
                  var2
               );
            }

            bkctflqpmnptkckehdv(
               var0,
               var0.bvnkmudlljmfxwfnfuo,
               var1 ? var0.bcjysnurqccwcloehvs.bpnegkaxyfyqncvwmec.method_71639() : var0.bcjysnurqccwcloehvs.bqasbwqhxbspfkniufe.method_71639(),
               bbntqzxlworspqmaequ,
               2,
               var1,
               var2
            );
         } catch (LinkageError | RuntimeException var3) {
            var0.byeukgstjarhbhuphqn = true;
            benumylyzzmtucdkghr(var3);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      bjribsytoelitunvykw.bfxqezogxjgsojjjzvw var0,
      GpuTextureView var1,
      GpuTextureView var2,
      RenderPipeline var3,
      int var4,
      boolean var5,
      bjvqnojiszkxaonlyjy.bkctflqpmnptkckehdv var6
   ) {
      if (bxycsehqptckbalssuw == null) {
         bxycsehqptckbalssuw = RenderSystem.getDevice().createBuffer(() -> "Chams screen parameters", 136, 96L);
      }

      bjvqnojiszkxaonlyjy.bkctflqpmnptkckehdv(
         bsqydpblsujqqzfcyfy,
         var0.bhcvlrlbzukadypnuvo,
         var0.buffuuaucorllkbbolr,
         var0.bhxrssaonuwzeycyhqy,
         var6.width(),
         var6.height(),
         var0.bdhgdoavmpeohngyimp,
         var0.benrmretaxfrmqvwdup,
         var4,
         var5
      );
      CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
      var7.writeToBuffer(bxycsehqptckbalssuw.slice(), bsqydpblsujqqzfcyfy);
      RenderPass var8 = var7.createRenderPass(() -> "Chams screen pass " + var4, var1, OptionalInt.empty());

      try {
         var8.setPipeline(var3);
         var8.setUniform("ChamsPost", bxycsehqptckbalssuw);
         class_12137 var9 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         class_12137 var10 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         var8.bindTexture("MaskSampler", var0.bcjysnurqccwcloehvs.bqasbwqhxbspfkniufe.method_71639(), var10);
         var8.bindTexture("SourceSampler", var2, var9);
         var8.bindTexture("MaskDepthSampler", var0.bcjysnurqccwcloehvs.bqasbwqhxbspfkniufe.method_71640(), var10);
         var8.bindTexture(
            "SceneDepthSampler",
            var0.bpsleeborufrjhruwvi == null ? var0.bcjysnurqccwcloehvs.bqasbwqhxbspfkniufe.method_71640() : var0.bpsleeborufrjhruwvi,
            var10
         );
         var8.draw(0, 3);
      } catch (Throwable var12) {
         if (var8 != null) {
            try {
               var8.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var8 != null) {
         var8.close();
      }
   }

   private static RenderPipeline bhchzcpptyvoksmewkr(String var0, boolean var1) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(class_2960.method_60655("bulletclient", "pipeline/" + var0))
         .withVertexShader(class_2960.method_60655("bulletclient", "core/chams_screen"))
         .withFragmentShader(class_2960.method_60655("bulletclient", "core/" + var0))
         .withUniform("ChamsPost", class_10789.field_60031)
         .withSampler("MaskSampler")
         .withSampler("SourceSampler")
         .withSampler("MaskDepthSampler")
         .withSampler("SceneDepthSampler")
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(var1 ? BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA : new BlendFunction(SourceFactor.ONE, DestFactor.ZERO))
         .withCull(false)
         .build();
   }

   private static boolean bgpglwpfuqryfwhmwcz(int var0, int var1) {
      return var0 > 0 && var1 > 0 && var0 <= 8192 && var1 <= 8192 && (long)var0 * var1 <= 33554432L;
   }

   public static void close() {
      bztuwarnidrjcihdfxq = null;
      bohoivflgvtslejqgsq.close();
      byotejoxfrhyytbpolq.close();
      bezgntjzdlvlljnjcik.clear();
      if (bxycsehqptckbalssuw != null) {
         bxycsehqptckbalssuw.close();
      }

      bxycsehqptckbalssuw = null;
   }

   private static void benumylyzzmtucdkghr(Throwable var0) {
      long var1 = System.nanoTime();
      if (btrilzmivmrjvvpcojo == 0L || var1 - btrilzmivmrjvvpcojo >= 30000000000L) {
         btrilzmivmrjvvpcojo = var1;
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Chams renderer skipped: " + var0);
         if (bhrnbcnlajxgwtinibj.field_1724 != null) {
            bhrnbcnlajxgwtinibj.field_1724.method_7353(class_2561.method_43470("Chams: rendering unavailable; effect skipped."), false);
         }
      }
   }

   public static final class benumylyzzmtucdkghr implements AutoCloseable {
      private final bjribsytoelitunvykw.bfxqezogxjgsojjjzvw bnivispwzjxjrwxnilu;
      private final int bssdpkdtlxzbxeinzhq;
      private boolean bcfrhaceimsewmwuilb;

      private benumylyzzmtucdkghr(bjribsytoelitunvykw.bfxqezogxjgsojjjzvw var1, int var2) {
         this.bnivispwzjxjrwxnilu = var1;
         this.bssdpkdtlxzbxeinzhq = var2;
      }

      public void close() {
         if (!this.bcfrhaceimsewmwuilb) {
            this.bcfrhaceimsewmwuilb = true;
            bjribsytoelitunvykw.bztuwarnidrjcihdfxq = this.bnivispwzjxjrwxnilu;
            bjribsytoelitunvykw.btxtnywumdfuyghvsjc = this.bssdpkdtlxzbxeinzhq;
         }
      }
   }

   private static final class bfxqezogxjgsojjjzvw {
      final long bftdkslkgsvmrtflsbx = ++bjribsytoelitunvykw.bmfjrvjmomhjzpcpyue;
      final Object bjbtrzvyzdshklpwayq;
      final bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv bjkgqrwupgkecwyprek;
      final busbuyzahblgicbusjp.benumylyzzmtucdkghr bhcvlrlbzukadypnuvo;
      final bjribsytoelitunvykw.bkctflqpmnptkckehdv bcjysnurqccwcloehvs;
      final GpuTextureView bvnkmudlljmfxwfnfuo;
      final GpuTextureView bpsleeborufrjhruwvi;
      final int buffuuaucorllkbbolr;
      final int bhxrssaonuwzeycyhqy;
      final float bdhgdoavmpeohngyimp;
      final float benrmretaxfrmqvwdup;
      final double beywfflymhatptgqjca;
      busbuyzahblgicbusjp.bkctflqpmnptkckehdv bvupeyiagcvxbwzgziw;
      double bvvulanvthrjcuwuuqg;
      double bkaxuepkvhcpvpavbsm;
      double bjswpvphhsvvwxmrjie = 1.0;
      int bnbugsqwbvlmxgvteay;
      int bakeyrramtehcabkzfu;
      boolean bdrajityvsisgoqpzvy;
      boolean byeukgstjarhbhuphqn;

      bfxqezogxjgsojjjzvw(
         Object var1,
         bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv var2,
         busbuyzahblgicbusjp.benumylyzzmtucdkghr var3,
         bjribsytoelitunvykw.bkctflqpmnptkckehdv var4,
         GpuTextureView var5,
         GpuTextureView var6,
         int var7,
         int var8,
         float var9,
         float var10,
         double var11
      ) {
         this.bjbtrzvyzdshklpwayq = var1;
         this.bjkgqrwupgkecwyprek = var2;
         this.bhcvlrlbzukadypnuvo = busbuyzahblgicbusjp.bkctflqpmnptkckehdv(var3);
         this.bcjysnurqccwcloehvs = var4;
         this.bvnkmudlljmfxwfnfuo = var5;
         this.bpsleeborufrjhruwvi = var6;
         this.buffuuaucorllkbbolr = var7;
         this.bhxrssaonuwzeycyhqy = var8;
         this.bdhgdoavmpeohngyimp = var9;
         this.benrmretaxfrmqvwdup = var10;
         this.beywfflymhatptgqjca = var11;
      }
   }

   private static final class bkctflqpmnptkckehdv {
      final String bjnxfjdmhzcazycaahz;
      class_6367 bqasbwqhxbspfkniufe;
      class_6367 btyinmcdmvkscnqvjfq;
      class_6367 bpnegkaxyfyqncvwmec;

      bkctflqpmnptkckehdv(String var1) {
         this.bjnxfjdmhzcazycaahz = var1;
      }

      void balpwbirdtcjsyomfzp(int var1, int var2) {
         if (this.bqasbwqhxbspfkniufe == null) {
            this.bqasbwqhxbspfkniufe = new class_6367("Chams " + this.bjnxfjdmhzcazycaahz + " mask", var1, var2, true);
         } else if (this.bqasbwqhxbspfkniufe.field_1482 != var1 || this.bqasbwqhxbspfkniufe.field_1481 != var2) {
            this.bqasbwqhxbspfkniufe.method_1234(var1, var2);
         }
      }

      void bepdoysokkaokjgcnpg(int var1, int var2) {
         if (this.btyinmcdmvkscnqvjfq == null) {
            this.btyinmcdmvkscnqvjfq = new class_6367("Chams " + this.bjnxfjdmhzcazycaahz + " horizontal", var1, var2, false);
         } else if (this.btyinmcdmvkscnqvjfq.field_1482 != var1 || this.btyinmcdmvkscnqvjfq.field_1481 != var2) {
            this.btyinmcdmvkscnqvjfq.method_1234(var1, var2);
         }

         if (this.bpnegkaxyfyqncvwmec == null) {
            this.bpnegkaxyfyqncvwmec = new class_6367("Chams " + this.bjnxfjdmhzcazycaahz + " vertical", var1, var2, false);
         } else if (this.bpnegkaxyfyqncvwmec.field_1482 != var1 || this.bpnegkaxyfyqncvwmec.field_1481 != var2) {
            this.bpnegkaxyfyqncvwmec.method_1234(var1, var2);
         }
      }

      void close() {
         if (this.bqasbwqhxbspfkniufe != null) {
            this.bqasbwqhxbspfkniufe.method_1238();
         }

         if (this.btyinmcdmvkscnqvjfq != null) {
            this.btyinmcdmvkscnqvjfq.method_1238();
         }

         if (this.bpnegkaxyfyqncvwmec != null) {
            this.bpnegkaxyfyqncvwmec.method_1238();
         }

         this.bqasbwqhxbspfkniufe = this.btyinmcdmvkscnqvjfq = this.bpnegkaxyfyqncvwmec = null;
      }
   }

   public static final class bsxubcxqdnuuobulofm implements AutoCloseable {
      private final bjribsytoelitunvykw.bfxqezogxjgsojjjzvw bhqjjpacitkroxfeawc;
      private final bjribsytoelitunvykw.bfxqezogxjgsojjjzvw blnlzdhghcirbfnhrwr;
      private boolean bcfrhaceimsewmwuilb;

      private bsxubcxqdnuuobulofm(bjribsytoelitunvykw.bfxqezogxjgsojjjzvw var1) {
         this.bhqjjpacitkroxfeawc = var1;
         this.blnlzdhghcirbfnhrwr = bjribsytoelitunvykw.bztuwarnidrjcihdfxq;
      }

      public void bcdvtkhbrcfutlhnfvj() {
         if (this.blnlzdhghcirbfnhrwr != null) {
            this.blnlzdhghcirbfnhrwr.byeukgstjarhbhuphqn = true;
         }
      }

      public void close() {
         if (!this.bcfrhaceimsewmwuilb) {
            this.bcfrhaceimsewmwuilb = true;

            try {
               if (this.blnlzdhghcirbfnhrwr != null && bjribsytoelitunvykw.bztuwarnidrjcihdfxq == this.blnlzdhghcirbfnhrwr) {
                  bjribsytoelitunvykw.baslxqtbkepyphpwjjd();
               }
            } finally {
               bjribsytoelitunvykw.bztuwarnidrjcihdfxq = this.bhqjjpacitkroxfeawc;
            }
         }
      }
   }

   private record bvvjsfohvxmiundfxqx(class_2960 texture, bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv kind, Object worldToken) {
   }
}
