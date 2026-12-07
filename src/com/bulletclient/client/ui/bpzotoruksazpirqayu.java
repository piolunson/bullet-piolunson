package com.bulletclient.client.ui;

import com.bulletclient.client.util.bpbmvyjjasllmwxqosu;
import com.bulletclient.client.util.bwssdshpmgxymetfwqn;
import com.bulletclient.client.util.bxnuxyapljbjsoudumb;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import java.io.IOException;
import java.io.InputStream;
import java.lang.System.Logger.Level;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_11241;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_1011.class_1012;
import org.joml.Matrix3x2f;

public final class bpzotoruksazpirqayu {
   private static class_1043 texture;
   private static bpzotoruksazpirqayu.bkctflqpmnptkckehdv bgmfzkwzvqsxnixcyfh;
   private static bpzotoruksazpirqayu.bkctflqpmnptkckehdv bldohqtmreaebontgkk;
   private static RenderPipeline bxkehyvzkusxiouqotn;
   private static boolean biqvudtanedsnozwoet;
   private static boolean bmseucwdlbaxidxxwnu;
   private static boolean bghmoylwlclwjlqlgty;
   private static com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx bwpgllijsqlrzjesqjg;
   private static long bmeloikkjylijnazkbh;
   private static double bpnephslzkkmhvudvcx;

   private bpzotoruksazpirqayu() {
   }

   public static com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx btynwvdoqrwnguipxcf() {
      if (bwpgllijsqlrzjesqjg == null
         && com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("ClickGUI") instanceof com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var0
         )
       {
         bwpgllijsqlrzjesqjg = var0;
      }

      return bwpgllijsqlrzjesqjg;
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv var3, float var4) {
      com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var5 = btynwvdoqrwnguipxcf();
      if (var5 != null && var5.besznjznsdnhwwwhovo.bzasaihdbjxonxhsoky("Smoke") && !(var4 <= 0.0F)) {
         boolean var6 = bltwqciqcovcvzbxyit();
         if (var6 || bxkhaqprspkmeeskkgc()) {
            if (!bghmoylwlclwjlqlgty) {
               long var7 = System.nanoTime();
               long var9 = bmeloikkjylijnazkbh == 0L ? 0L : var7 - bmeloikkjylijnazkbh;
               bpnephslzkkmhvudvcx = var6
                  ? bxnuxyapljbjsoudumb.bkctflqpmnptkckehdv(
                     bpnephslzkkmhvudvcx, var9, var5.bsvlnyzvjsmpkvjymhn.bmwcsftxhkayxvxszyk(), var5.bsjrhrzqqaqwydnreqf.bhjfvyxsgudcgswdbor()
                  )
                  : bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv(
                     bpnephslzkkmhvudvcx, var9, var5.bsvlnyzvjsmpkvjymhn.bmwcsftxhkayxvxszyk(), var5.bsjrhrzqqaqwydnreqf.bhjfvyxsgudcgswdbor()
                  );
               bmeloikkjylijnazkbh = var7;
            }

            double var21 = bpnephslzkkmhvudvcx;
            int var22 = var5.bojjjuknghuvgrjleqd.bzasaihdbjxonxhsoky("Custom")
               ? 0xFF000000
                  | Math.round(var5.bxcaiqfpnmteojbtvch.bpvqghyyqcbnbqxnzhb() * 255.0F) << 16
                  | Math.round(var5.bxcaiqfpnmteojbtvch.bdbvqfgrrnlykvtdejv() * 255.0F) << 8
                  | Math.round(var5.bxcaiqfpnmteojbtvch.bceshbgawqaxmizvrdy() * 255.0F)
               : bxlrbwggitbjmynjyzm.accent();
            if (var6) {
               bkctflqpmnptkckehdv(
                  var0, var3, var4, var22, var5.bquljnmluatwfwrfwib.bhjfvyxsgudcgswdbor(), var5.bsjrhrzqqaqwydnreqf.bhjfvyxsgudcgswdbor(), var1, var2
               );
            } else {
               bwssdshpmgxymetfwqn.benumylyzzmtucdkghr[] var10 = bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv(var3, var1, var2, var21);

               for (bwssdshpmgxymetfwqn.benumylyzzmtucdkghr var14 : var10) {
                  float var15 = (float)Math.min(
                     1.0, var4 * var5.bquljnmluatwfwrfwib.bhjfvyxsgudcgswdbor() * var14.opacity() * bwssdshpmgxymetfwqn.biqfthtworrceqtofua(var14.layer())
                  );
                  if (!(var15 <= 0.0F)) {
                     int var16 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(
                        var14.layer() == 0 ? var22 : bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var22, -1, 0.12F + 0.36F * var14.opacity()), var15
                     );
                     var0.method_51448().pushMatrix();

                     try {
                        var0.method_51448().translate((float)var14.x(), (float)var14.y());
                        var0.method_51448().rotate((float)var14.angle());
                        var0.method_51448().scale((float)var14.size() / 256.0F, (float)var14.normalSize() / 256.0F);
                        var0.method_51448().translate(-128.0F, -128.0F);
                        float var17 = var14.layer() * 0.5F;
                        var0.field_59826
                           .method_70919(
                              new class_11241(
                                 class_10799.field_56883,
                                 class_11231.method_70900(texture.method_71659(), texture.method_75484()),
                                 new Matrix3x2f(var0.method_51448()),
                                 0,
                                 0,
                                 256,
                                 256,
                                 var17,
                                 var17 + 0.5F,
                                 0.0F,
                                 1.0F,
                                 var16,
                                 var0.field_44659.method_70863()
                              )
                           );
                        bghmoylwlclwjlqlgty = true;
                     } finally {
                        var0.method_51448().popMatrix();
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, float var3, double var4) {
      if (var1 >= 1 && var2 >= 1 && Float.isFinite(var3) && Double.isFinite(var4)) {
         if (var3 <= 0.0F) {
            return true;
         } else if (!bxkhaqprspkmeeskkgc()) {
            return false;
         } else {
            float var6 = Math.min(1.0F, var3);
            double var7 = Math.max(0.0, Math.min(1.0, var4));
            class_11231 var9 = class_11231.method_70900(texture.method_71659(), texture.method_75484());

            for (int var10 = 0; var10 < 6; var10++) {
               boolean var11 = var10 >= 3;
               double var12 = var10 * 1.73;
               double var14 = var12 + var7 * (var11 ? -7.4 : 4.8);
               float var16 = (float)Math.sin(var14 * 0.76);
               float var17 = var1 * (0.11F + var10 % 3 * 0.39F + (float)Math.sin(var14) * (var11 ? 0.16F : 0.1F));
               float var18 = var2 * ((var11 ? 0.66F : 0.4F) + (float)Math.cos(var14 + var12) * (var11 ? 0.15F : 0.12F));
               float var19 = var1 * (var11 ? 0.53F + 0.07F * var16 : 0.76F + 0.09F * var16);
               float var20 = var2 * (var11 ? 0.54F + 0.06F * var16 : 0.7F + 0.08F * var16);
               int var21 = var11 ? 15607111 : 9832743;
               float var22 = (var11 ? 0.28F : 0.37F) + 0.07F * var16;
               int var23 = Math.round(255.0F * var6 * var22) << 24 | var21;
               float var24 = (var10 & 1) * 0.5F;
               var0.method_51448().pushMatrix();

               try {
                  var0.method_51448().translate(var17, var18);
                  var0.method_51448().rotate((float)Math.sin(var14 * 0.63) * (var11 ? 0.42F : 0.28F));
                  var0.method_51448().scale(var19 / 256.0F, var20 / 256.0F);
                  var0.method_51448().translate(-128.0F, -128.0F);
                  var0.field_59826
                     .method_70919(
                        new class_11241(
                           class_10799.field_56883,
                           var9,
                           new Matrix3x2f(var0.method_51448()),
                           0,
                           0,
                           256,
                           256,
                           var24,
                           var24 + 0.5F,
                           0.0F,
                           1.0F,
                           var23,
                           var0.field_44659.method_70863()
                        )
                     );
               } finally {
                  var0.method_51448().popMatrix();
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public static void bfxqezogxjgsojjjzvw(class_332 var0, int var1, int var2, float var3) {
      if (bghmoylwlclwjlqlgty) {
         bghmoylwlclwjlqlgty = false;
         var0.method_71048();
         int var4 = Math.max(8, Math.min(24, Math.min(var1, var2) / 22));
         int var5 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-16777216, Math.min(1.0F, var3 * 0.9F));
         bdluwaykotlusfilabl.bvvjsfohvxmiundfxqx(var0, 0, 0, var1, var4, var5, 0);
         bdluwaykotlusfilabl.bvvjsfohvxmiundfxqx(var0, 0, var2 - var4, var1, var4, 0, var5);
         var0.method_51448().pushMatrix();

         try {
            var0.method_51448().translate(var4, 0.0F);
            var0.method_51448().rotate((float) (Math.PI / 2));
            bdluwaykotlusfilabl.bvvjsfohvxmiundfxqx(var0, 0, 0, var2, var4, 0, var5);
         } finally {
            var0.method_51448().popMatrix();
         }

         var0.method_51448().pushMatrix();

         try {
            var0.method_51448().translate(var1, 0.0F);
            var0.method_51448().rotate((float) (Math.PI / 2));
            bdluwaykotlusfilabl.bvvjsfohvxmiundfxqx(var0, 0, 0, var2, var4, var5, 0);
         } finally {
            var0.method_51448().popMatrix();
         }

         var0.method_71048();
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0, bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv var1, float var2, int var3, double var4, double var6, int var8, int var9
   ) {
      bucoluonrhhcgfjnzzy.bkctflqpmnptkckehdv(var1, var6, var8, var9);
      int var10 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var3, Math.max(0.0F, Math.min(1.0F, var2)) * bxnuxyapljbjsoudumb.botfyukitwjxupepajb(var4));
      class_11231 var11 = class_11231.method_70901(
         bgmfzkwzvqsxnixcyfh.method_71659(), bgmfzkwzvqsxnixcyfh.method_75484(), bldohqtmreaebontgkk.method_71659(), bldohqtmreaebontgkk.method_75484()
      );

      for (bxnuxyapljbjsoudumb.bkctflqpmnptkckehdv var15 : bxnuxyapljbjsoudumb.bkctflqpmnptkckehdv(var1)) {
         bxnuxyapljbjsoudumb.benumylyzzmtucdkghr var16 = bxnuxyapljbjsoudumb.bkctflqpmnptkckehdv(var15, bpnephslzkkmhvudvcx);
         var0.method_51448().pushMatrix();

         try {
            var0.method_51448().translate((float)var15.x(), (float)var15.y());
            var0.method_51448().scale((float)var15.width() / 256.0F, (float)var15.height() / 256.0F);
            var0.field_59826
               .method_70919(
                  new class_11241(
                     bxkehyvzkusxiouqotn,
                     var11,
                     new Matrix3x2f(var0.method_51448()),
                     0,
                     0,
                     256,
                     256,
                     var16.u0(),
                     var16.u1(),
                     var16.v0(),
                     var16.v1(),
                     var10,
                     var0.field_44659.method_70863()
                  )
               );
            bghmoylwlclwjlqlgty = true;
         } finally {
            var0.method_51448().popMatrix();
         }
      }
   }

   private static boolean bltwqciqcovcvzbxyit() {
      if (bgmfzkwzvqsxnixcyfh != null && bldohqtmreaebontgkk != null) {
         return true;
      } else if (biqvudtanedsnozwoet) {
         return false;
      } else {
         biqvudtanedsnozwoet = true;
         bpzotoruksazpirqayu.bkctflqpmnptkckehdv var0 = null;
         bpzotoruksazpirqayu.bkctflqpmnptkckehdv var1 = null;
         class_2960 var2 = null;
         class_2960 var3 = null;
         boolean var4 = false;
         boolean var5 = false;
         boolean var6 = false;
         String var7 = "pipeline";

         boolean var9;
         try {
            class_310 var8 = class_310.method_1551();
            if (RenderSystem.getDevice().getMaxTextureSize() < Math.max(3840, 3300)) {
               throw new IllegalStateException("Recorded smoke atlas exceeds the device texture limit");
            }

            if (bxkehyvzkusxiouqotn == null) {
               bxkehyvzkusxiouqotn = biwzzcptwarlwsbpttu(var8);
            }

            var7 = "atlas-0";
            var0 = bqxnpeqcjtzsnnivdcq(0);
            var7 = "atlas-1";
            var1 = bqxnpeqcjtzsnnivdcq(1);
            var2 = class_2960.method_60655("bullet-client", "menu_smoke_reference_0");
            var3 = class_2960.method_60655("bullet-client", "menu_smoke_reference_1");
            var7 = "registration";
            var8.method_1531().method_4616(var2, var0);
            var4 = true;
            var8.method_1531().method_4616(var3, var1);
            var5 = true;
            bgmfzkwzvqsxnixcyfh = var0;
            bldohqtmreaebontgkk = var1;
            var6 = true;
            bucoluonrhhcgfjnzzy.bfxqezogxjgsojjjzvw(true, "pipeline-valid-textures-uploaded");
            return true;
         } catch (LinkageError | Exception var13) {
            bucoluonrhhcgfjnzzy.bfxqezogxjgsojjjzvw(false, var7 + ":" + var13.getClass().getSimpleName());
            System.getLogger("Bullet").log(Level.WARNING, "Recorded menu smoke unavailable; using the procedural fallback", var13);
            var9 = false;
         } finally {
            if (!var6) {
               bkctflqpmnptkckehdv(var3, var1, var5);
               bkctflqpmnptkckehdv(var2, var0, var4);
            }
         }

         return var9;
      }
   }

   private static RenderPipeline biwzzcptwarlwsbpttu(class_310 var0) {
      RenderPipeline var1 = class_10799.field_56883;
      RenderPipeline var2 = RenderPipeline.builder(new Snippet[]{bpbmvyjjasllmwxqosu.benumylyzzmtucdkghr(var1)})
         .withLocation("bullet-client/menu_smoke_atlas")
         .withVertexShader(class_2960.method_60655("bullet-client", "core/menu_smoke_atlas"))
         .withFragmentShader(class_2960.method_60655("bullet-client", "core/menu_smoke_atlas"))
         .withSampler("Sampler1")
         .build();
      if (!RenderSystem.getDevice().precompilePipeline(var2, var0.method_62887()::method_68496).isValid()) {
         throw new IllegalStateException("Recorded smoke shader did not compile");
      } else {
         return var2;
      }
   }

   private static void bkctflqpmnptkckehdv(class_2960 var0, bpzotoruksazpirqayu.bkctflqpmnptkckehdv var1, boolean var2) {
      if (var2) {
         class_310.method_1551().method_1531().method_4615(var0);
      } else if (var1 != null) {
         var1.close();
      }
   }

   private static bpzotoruksazpirqayu.bkctflqpmnptkckehdv bqxnpeqcjtzsnnivdcq(int var0) throws IOException {
      class_2960 var1 = class_2960.method_60655("bullet-client", "textures/menu_smoke/reference-density-" + var0 + ".png");
      InputStream var2 = class_310.method_1551().method_1478().open(var1);

      bpzotoruksazpirqayu.bkctflqpmnptkckehdv var4;
      try {
         class_1011 var3 = class_1011.method_4310(class_1012.field_4998, var2);

         try {
            if (var3.method_4318() != class_1012.field_4998 || var3.method_4307() != 3840 || var3.method_4323() != 3300) {
               throw new IllegalStateException("Unexpected recorded smoke density dimensions or format");
            }

            var4 = new bpzotoruksazpirqayu.bkctflqpmnptkckehdv(var3, var0);
         } catch (Throwable var8) {
            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         if (var3 != null) {
            var3.close();
         }
      } catch (Throwable var9) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var6) {
               var9.addSuppressed(var6);
            }
         }

         throw var9;
      }

      if (var2 != null) {
         var2.close();
      }

      return var4;
   }

   private static boolean bxkhaqprspkmeeskkgc() {
      if (bmseucwdlbaxidxxwnu) {
         return false;
      } else if (texture != null) {
         return true;
      } else {
         class_310 var0 = class_310.method_1551();
         class_1011 var1 = null;
         bpzotoruksazpirqayu.benumylyzzmtucdkghr var2 = null;

         try {
            var1 = bxlmatrogqhhngijwkl();
            var2 = new bpzotoruksazpirqayu.benumylyzzmtucdkghr(var1);
            var0.method_1531().method_4616(class_2960.method_60655("bullet", "menu_smoke_clouds_v2"), var2);
            texture = var2;
            return true;
         } catch (Throwable var4) {
            if (var2 != null) {
               var2.close();
            } else if (var1 != null) {
               var1.close();
            }

            bmseucwdlbaxidxxwnu = true;
            return false;
         }
      }
   }

   private static class_1011 bxlmatrogqhhngijwkl() {
      byte var0 = 64;
      int[] var1 = bwssdshpmgxymetfwqn.bewdjcrnvacfjnhmgbi(var0);
      class_1011 var2 = new class_1011(var0 * 2, var0, false);

      try {
         for (int var3 = 0; var3 < var0; var3++) {
            for (int var4 = 0; var4 < var0 * 2; var4++) {
               var2.method_61941(var4, var3, var1[var3 * var0 * 2 + var4]);
            }
         }

         return var2;
      } catch (Error | RuntimeException var5) {
         var2.close();
         throw var5;
      }
   }

   private static final class benumylyzzmtucdkghr extends class_1043 {
      benumylyzzmtucdkghr(class_1011 var1) {
         super(() -> "Bullet menu smoke", var1);
         this.field_63613 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
      }
   }

   private static final class bkctflqpmnptkckehdv extends class_1044 {
      bkctflqpmnptkckehdv(class_1011 var1, int var2) {
         try {
            this.field_56974 = RenderSystem.getDevice()
               .createTexture(() -> "Bullet recorded smoke " + var2, 5, TextureFormat.RED8, var1.method_4307(), var1.method_4323(), 1, 1);
            this.field_60597 = RenderSystem.getDevice().createTextureView(this.field_56974);
            this.field_63613 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
            RenderSystem.getDevice().createCommandEncoder().writeToTexture(this.field_56974, var1);
         } catch (Error | RuntimeException var4) {
            this.close();
            throw var4;
         }
      }
   }
}
