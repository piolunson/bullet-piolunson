package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.util.bpbmvyjjasllmwxqosu;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Properties;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.imageio.ImageIO;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_10799;
import net.minecraft.class_276;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class bssjifcbliuubueddkh {
   private static final float bhhupzsdbmzjjrixiua = 100.0F;
   private static final float bxcjngaeymqywfjovzp = (float) Math.PI;
   private static final int brtqasflulhsjznaczo = 24000;
   private static final int bmlfnzitiehbaikgzjn = 0;
   private static final int bwdlvdxaxztiqnupolx = 1;
   private static final int bzlbgsopttgxbpapmhc = 2;
   private static final DepthTestFunction beqwyegszpqkazvgzni = DepthTestFunction.NO_DEPTH_TEST;
   private static final List<bssjifcbliuubueddkh.bkctflqpmnptkckehdv> bnngkwsyyvadnsohics = new ArrayList();
   private static final RenderPipeline[] bqzfhijipyvrborxhro = new RenderPipeline[3];
   private static final RenderPipeline[] bejdlbzvcazgdkrzkzx = new RenderPipeline[3];
   private static final String bsgkwbbvnnzkosrbrui = "Pack Folder";
   private static final int bbtobmmdwqtyyozoflj = 1024;
   private static final com.bulletclient.client.util.sky.bsxubcxqdnuuobulofm bftlixrqbulsxqowpjz = new com.bulletclient.client.util.sky.bsxubcxqdnuuobulofm(
      bssjifcbliuubueddkh::bkctflqpmnptkckehdv
   );
   private static boolean byynbmiatilcwykbfbj;
   private static GpuBuffer bxbemvfzstmlpprpzzp;
   private static int buodgjftcexdqqkxkfv;
   private static String bacmdmdpugqvgqkrvso;
   private static int bpfjpzlopwrrxyzvwqg;
   private static float bocdtzrywwtkmwsnorf;
   private static float btqmvydveflhbbgvxba;
   private static boolean bqtypxbyzvfihevhtrc;

   private bssjifcbliuubueddkh() {
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, float var1) {
      float var2 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bknrlhapzikgueeqksy();
      if (var2 <= 0.0F) {
         byynbmiatilcwykbfbj = false;
         bftlixrqbulsxqowpjz.bupjcdexpmkvgzzrtxp();
         bftlixrqbulsxqowpjz.bvxgpcudsjjbvrwneum(System.nanoTime());
         com.bulletclient.client.util.sky.bxdqzobyltkxlokvcvp.bwifmgrvlwuvclayism();
      } else {
         String var3 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.skyboxStyle();
         if (!com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bunwilgfxpnagnelzyy()
            && !com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bbqvvzhiginufktzlsu()
            && !com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bxytpnzzngcxnehbjye()) {
            com.bulletclient.client.util.sky.bxdqzobyltkxlokvcvp.bwifmgrvlwuvclayism();
         }

         int var4 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.buidtmvolmwrbzbyxfb();
         float var5 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.btiepzoqoqetuoseypu();
         float var6 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.btwgvfyemkrvopwjror();
         if (!byynbmiatilcwykbfbj
            || !var3.equals(bacmdmdpugqvgqkrvso)
            || var4 != bpfjpzlopwrrxyzvwqg
            || var5 != bocdtzrywwtkmwsnorf
            || var6 != btqmvydveflhbbgvxba) {
            byynbmiatilcwykbfbj = true;
            bacmdmdpugqvgqkrvso = var3;
            bpfjpzlopwrrxyzvwqg = var4;
            bocdtzrywwtkmwsnorf = var5;
            btqmvydveflhbbgvxba = var6;
            if ("Pack Folder".equals(var3)) {
               bftlixrqbulsxqowpjz.bupjcdexpmkvgzzrtxp();
               bkbesybggvtuznqcbpf();
               basqxdqdlvrszfjmgxh();
               bqtypxbyzvfihevhtrc = true;
            } else {
               bftlixrqbulsxqowpjz.bkctflqpmnptkckehdv(
                  new com.bulletclient.client.util.sky.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var3, var4, var5, var6), System.nanoTime()
               );
            }
         }

         byte[] var7 = bftlixrqbulsxqowpjz.bvxgpcudsjjbvrwneum(System.nanoTime());
         if (var7 != null) {
            bgwhwihbukxgcmfkmlw(var7);
         }

         class_638 var8 = class_310.method_1551().field_1687;
         if (var8 != null) {
            if (bxbemvfzstmlpprpzzp == null || bxbemvfzstmlpprpzzp.isClosed()) {
               bujtlrmkspwrnqadiln();
            }

            int var9 = (int)Math.floorMod(var8.method_8532(), 24000L);
            float var10 = var9 / 24000.0F;
            boolean var11 = bqtypxbyzvfihevhtrc;

            for (bssjifcbliuubueddkh.bkctflqpmnptkckehdv var13 : bnngkwsyyvadnsohics) {
               float var14 = Math.min(1.0F, var1 * 2.0F);
               float var15 = (var11 ? bkctflqpmnptkckehdv(var13, var9) : var14) * var2;
               if (!(var15 <= 0.004F)) {
                  bkctflqpmnptkckehdv(var0, var13, var15, var10);
               }
            }

            if (com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bunwilgfxpnagnelzyy()
               || com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bbqvvzhiginufktzlsu()
               || com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bxytpnzzngcxnehbjye()) {
               com.bulletclient.client.util.sky.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(
                  var0,
                  bxbemvfzstmlpprpzzp,
                  buodgjftcexdqqkxkfv,
                  com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bupfepsjcoyshwasbwd(),
                  var2,
                  var1,
                  var8.method_8532()
               );
            }
         }
      }
   }

   private static byte[] bkctflqpmnptkckehdv(com.bulletclient.client.util.sky.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var0) {
      if (com.bulletclient.client.util.sky.bdyoawrbljahdmcyqqi.bceshbgawqaxmizvrdy(var0.style())) {
         try {
            return com.bulletclient.client.util.sky.bdyoawrbljahdmcyqqi.bjzqsejjujtkgvjsxha(var0.style());
         } catch (IOException var5) {
            return new byte[0];
         }
      } else {
         int[] var1 = com.bulletclient.client.util.sky.bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv(var0.style(), 1024, var0.seed(), var0.stars(), var0.glow());
         BufferedImage var2 = new BufferedImage(3072, 2048, 1);
         var2.setRGB(0, 0, 3072, 2048, var1, 0, 3072);
         ByteArrayOutputStream var3 = new ByteArrayOutputStream(4194304);

         try {
            ImageIO.write(var2, "png", var3);
         } catch (IOException var6) {
            return new byte[0];
         }

         return var3.toByteArray();
      }
   }

   private static void bgwhwihbukxgcmfkmlw(byte[] var0) {
      if (var0.length != 0) {
         try {
            class_1011 var1 = class_1011.method_4309(new ByteArrayInputStream(var0));
            class_1043 var2 = new class_1043(() -> "bullet painted sky", var1);
            bkbesybggvtuznqcbpf();
            bqtypxbyzvfihevhtrc = com.bulletclient.client.util.sky.bdyoawrbljahdmcyqqi.bceshbgawqaxmizvrdy(bacmdmdpugqvgqkrvso);
            if (bqtypxbyzvfihevhtrc) {
               bnngkwsyyvadnsohics.add(new bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var2, 2, false, new Vector3f(0.0F, 1.0F, 0.0F), 0.0F, -1, 0, 0, 0));
               return;
            }

            bnngkwsyyvadnsohics.add(new bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var2, 0, true, new Vector3f(0.358F, -0.934F, 0.0F), 0.5F, -1, 0, 0, 0));
         } catch (IOException var3) {
         }
      }
   }

   private static void basqxdqdlvrszfjmgxh() {
      File var0 = new File(class_310.method_1551().field_1697, "bullet/sky");
      if (var0.isDirectory() || var0.mkdirs()) {
         File[] var1 = var0.listFiles();
         if (var1 != null) {
            Arrays.sort(var1, Comparator.comparing(File::getName));

            for (File var5 : var1) {
               try {
                  if (var5.isDirectory()) {
                     benumylyzzmtucdkghr(var5);
                  } else if (var5.getName().toLowerCase(Locale.ROOT).endsWith(".zip")) {
                     bkctflqpmnptkckehdv(var5);
                  }
               } catch (Exception var7) {
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(File var0) throws IOException {
      ZipFile var1 = new ZipFile(var0);

      try {
         for (String var4 : var1.stream().map(ZipEntry::getName).filter(bssjifcbliuubueddkh::biqpjuekgrglvqebftg).sorted().toList()) {
            ZipEntry var5 = var1.getEntry(var4);
            if (var5 != null) {
               Properties var6 = new Properties();
               InputStream var7 = var1.getInputStream(var5);

               try {
                  var6.load(var7);
               } catch (Throwable var16) {
                  if (var7 != null) {
                     try {
                        var7.close();
                     } catch (Throwable var14) {
                        var16.addSuppressed(var14);
                     }
                  }

                  throw var16;
               }

               if (var7 != null) {
                  var7.close();
               }

               String var18 = bxdqzobyltkxlokvcvp(var4, var6.getProperty("source"));
               ZipEntry var8 = var18 == null ? null : var1.getEntry(var18);
               if (var8 != null) {
                  InputStream var9 = var1.getInputStream(var8);

                  try {
                     bkctflqpmnptkckehdv(var6, var9);
                  } catch (Throwable var15) {
                     if (var9 != null) {
                        try {
                           var9.close();
                        } catch (Throwable var13) {
                           var15.addSuppressed(var13);
                        }
                     }

                     throw var15;
                  }

                  if (var9 != null) {
                     var9.close();
                  }
               }
            }
         }
      } catch (Throwable var17) {
         try {
            var1.close();
         } catch (Throwable var12) {
            var17.addSuppressed(var12);
         }

         throw var17;
      }

      var1.close();
   }

   private static void benumylyzzmtucdkghr(File var0) throws IOException {
      Path var1 = var0.toPath();
      Stream var3 = Files.walk(var1);

      List var2;
      try {
         var2 = var3.filter(var0x -> Files.isRegularFile(var0x, new LinkOption[0]))
            .filter(var1x -> biqpjuekgrglvqebftg(bkctflqpmnptkckehdv(var1, var1x)))
            .sorted()
            .toList();
      } catch (Throwable var16) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var13) {
               var16.addSuppressed(var13);
            }
         }

         throw var16;
      }

      if (var3 != null) {
         var3.close();
      }

      for (Path var4 : var2) {
         Properties var5 = new Properties();
         InputStream var6 = Files.newInputStream(var4);

         try {
            var5.load(var6);
         } catch (Throwable var15) {
            if (var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var12) {
                  var15.addSuppressed(var12);
               }
            }

            throw var15;
         }

         if (var6 != null) {
            var6.close();
         }

         String var18 = bxdqzobyltkxlokvcvp(bkctflqpmnptkckehdv(var1, var4), var5.getProperty("source"));
         if (var18 != null) {
            Path var7 = var1.resolve(var18);
            if (Files.isRegularFile(var7, new LinkOption[0])) {
               InputStream var8 = Files.newInputStream(var7);

               try {
                  bkctflqpmnptkckehdv(var5, var8);
               } catch (Throwable var14) {
                  if (var8 != null) {
                     try {
                        var8.close();
                     } catch (Throwable var11) {
                        var14.addSuppressed(var11);
                     }
                  }

                  throw var14;
               }

               if (var8 != null) {
                  var8.close();
               }
            }
         }
      }
   }

   private static String bkctflqpmnptkckehdv(Path var0, Path var1) {
      return var0.relativize(var1).toString().replace('\\', '/');
   }

   private static boolean biqpjuekgrglvqebftg(String var0) {
      return var0.endsWith(".properties") && (var0.contains("sky/world0/") || var0.contains("sky/world"));
   }

   private static String bxdqzobyltkxlokvcvp(String var0, String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().replace('\\', '/');

         while (var2.startsWith("./")) {
            var2 = var2.substring(2);
         }

         if (var2.startsWith("/")) {
            var2 = var2.substring(1);
         }

         if (var2.startsWith("assets/")) {
            return var2;
         } else {
            int var3 = var0.lastIndexOf(47);
            return var3 < 0 ? var2 : var0.substring(0, var3 + 1) + var2;
         }
      } else {
         return null;
      }
   }

   private static void bkctflqpmnptkckehdv(Properties var0, InputStream var1) throws IOException {
      class_1011 var2 = class_1011.method_4309(var1);
      class_1043 var3 = new class_1043(() -> "bullet custom sky", var2);
      String var5 = var0.getProperty("blend", "add").trim().toLowerCase(Locale.ROOT);

      byte var4 = switch (var5) {
         case "multiply" -> 1;
         case "replace", "alpha", "overlay" -> 2;
         default -> 0;
      };
      boolean var12 = !"false".equalsIgnoreCase(var0.getProperty("rotate", "true").trim());
      Vector3f var13 = bbyqkpbgykuxfyclqxa(var0.getProperty("axis"));
      float var7 = bfxqezogxjgsojjjzvw(var0.getProperty("speed"), 1.0F);
      int var8 = bvhdjmsvuhqqcqkrway(var0.getProperty("startFadeIn"));
      int var9 = bvhdjmsvuhqqcqkrway(var0.getProperty("endFadeIn"));
      int var10 = bvhdjmsvuhqqcqkrway(var0.getProperty("endFadeOut"));
      int var11 = bvhdjmsvuhqqcqkrway(var0.getProperty("startFadeOut"));
      if (var8 < 0 || var9 < 0 || var10 < 0) {
         var8 = -1;
      } else if (var11 < 0) {
         var11 = Math.floorMod(var10 - Math.floorMod(var9 - var8, 24000), 24000);
      }

      bnngkwsyyvadnsohics.add(new bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var3, var4, var12, var13, var7, var8, var9, var11, var10));
   }

   private static Vector3f bbyqkpbgykuxfyclqxa(String var0) {
      Vector3f var1 = new Vector3f(1.0F, 0.0F, 0.0F);
      if (var0 == null) {
         return var1;
      } else {
         String[] var2 = var0.trim().split("\\s+");
         if (var2.length != 3) {
            return var1;
         } else {
            Vector3f var3 = new Vector3f(bfxqezogxjgsojjjzvw(var2[0], 0.0F), bfxqezogxjgsojjjzvw(var2[1], 0.0F), bfxqezogxjgsojjjzvw(var2[2], 0.0F));
            return var3.lengthSquared() < 1.0E-6F ? var1 : var3.normalize();
         }
      }
   }

   private static int bvhdjmsvuhqqcqkrway(String var0) {
      if (var0 == null) {
         return -1;
      } else {
         String[] var1 = var0.trim().split(":");
         if (var1.length != 2) {
            return -1;
         } else {
            try {
               int var2 = Integer.parseInt(var1[0].trim());
               int var3 = Integer.parseInt(var1[1].trim());
               return Math.floorMod((var2 - 6) * 1000 + var3 * 1000 / 60, 24000);
            } catch (NumberFormatException var4) {
               return -1;
            }
         }
      }
   }

   private static float bfxqezogxjgsojjjzvw(String var0, float var1) {
      if (var0 == null) {
         return var1;
      } else {
         try {
            return Float.parseFloat(var0.trim());
         } catch (NumberFormatException var3) {
            return var1;
         }
      }
   }

   private static float bkctflqpmnptkckehdv(bssjifcbliuubueddkh.bkctflqpmnptkckehdv var0, int var1) {
      if (var0.startFadeIn() < 0) {
         return 1.0F;
      } else {
         int var2 = Math.floorMod(var0.endFadeOut() - var0.startFadeIn(), 24000);
         int var3 = Math.floorMod(var1 - var0.startFadeIn(), 24000);
         if (var3 > var2) {
            return 0.0F;
         } else {
            int var4 = Math.floorMod(var0.endFadeIn() - var0.startFadeIn(), 24000);
            if (var3 < var4) {
               return var4 == 0 ? 1.0F : (float)var3 / var4;
            } else {
               int var5 = Math.floorMod(var0.startFadeOut() - var0.startFadeIn(), 24000);
               if (var3 < var5) {
                  return 1.0F;
               } else {
                  int var6 = var2 - var5;
                  return var6 <= 0 ? 1.0F : 1.0F - (float)(var3 - var5) / var6;
               }
            }
         }
      }
   }

   private static void bujtlrmkspwrnqadiln() {
      class_9799 var0 = class_9799.method_72201(class_290.field_1575.getVertexSize() * 24);

      try {
         class_287 var1 = new class_287(var0, class_5596.field_27382, class_290.field_1575);

         for (int var2 = 0; var2 < 6; var2++) {
            float[] var3 = com.bulletclient.client.util.sky.bxncoqjatpdqxpxgouc.buorvgnxbbbvqhnhvju[var2];
            float var4 = var2 % 3 / 3.0F;
            float var5 = var2 / 3 / 2.0F;
            float var6 = var4 + 0.33333334F;
            float var7 = var5 + 0.5F;
            var1.method_22912(var3[0] * 100.0F, var3[1] * 100.0F, var3[2] * 100.0F).method_22913(var4, var5).method_39415(-1);
            var1.method_22912(var3[3] * 100.0F, var3[4] * 100.0F, var3[5] * 100.0F).method_22913(var4, var7).method_39415(-1);
            var1.method_22912(var3[6] * 100.0F, var3[7] * 100.0F, var3[8] * 100.0F).method_22913(var6, var7).method_39415(-1);
            var1.method_22912(var3[9] * 100.0F, var3[10] * 100.0F, var3[11] * 100.0F).method_22913(var6, var5).method_39415(-1);
         }

         class_9801 var12 = var1.method_60800();

         try {
            buodgjftcexdqqkxkfv = var12.method_60822().comp_751();
            bxbemvfzstmlpprpzzp = RenderSystem.getDevice().createBuffer(() -> "bullet custom sky", 40, var12.method_60818());
         } catch (Throwable var10) {
            if (var12 != null) {
               try {
                  var12.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         if (var12 != null) {
            var12.close();
         }
      } catch (Throwable var11) {
         if (var0 != null) {
            try {
               var0.close();
            } catch (Throwable var8) {
               var11.addSuppressed(var8);
            }
         }

         throw var11;
      }

      if (var0 != null) {
         var0.close();
      }
   }

   private static void bkctflqpmnptkckehdv(class_4587 var0, bssjifcbliuubueddkh.bkctflqpmnptkckehdv var1, float var2, float var3) {
      Matrix4fStack var4 = RenderSystem.getModelViewStack();
      var4.pushMatrix();

      try {
         var4.mul(var0.method_23760().method_23761());
         if (var1.rotate()) {
            var4.rotate(var3 * var1.speed() * 2.0F * (float) Math.PI, var1.axis().x, var1.axis().y, var1.axis().z);
         }

         float var5 = var1.blend() == 1 ? var2 : 1.0F;
         Vector4f var6 = new Vector4f(var5, var5, var5, var2);
         if (com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.buemkuaruwwchramfnj()) {
            class_310 var7 = class_310.method_1551();
            class_4184 var8 = var7.field_1773.method_19418();
            double var9 = var7.field_1724 == null ? 0.0 : var7.field_1724.method_18798().method_37267();
            com.bulletclient.client.util.sky.bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var11 = com.bulletclient.client.util.sky.bupjcdexpmkvgzzrtxp.befdkyxdvwlsgqbwruu(
               System.nanoTime() * 1.0E-9, var8.method_19330(), var8.method_19329(), var9
            );
            var4.rotateY(var11.yaw()).rotateX(var11.pitch());
            var6.set(var5 * var11.red(), var5 * var11.green(), var5 * var11.blue(), var2);
         }

         float var21 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bkupfmaqqwrdhvxhndp();
         var6.x *= var21;
         var6.y *= var21;
         var6.z *= var21;
         GpuBufferSlice var22 = RenderSystem.getDynamicUniforms()
            .method_71106(
               var4,
               var6,
               new Vector3f(),
               com.bulletclient.client.util.sky.bdyoawrbljahdmcyqqi.bceshbgawqaxmizvrdy(bacmdmdpugqvgqkrvso)
                  ? com.bulletclient.client.util.sky.barmyywqevseuzkmjfd.bjbuqboszjjecjhwvtr(
                     com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bzzakxdhzyvsnqyldcd(),
                     com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bqzhtvfbshyxhuzudjg()
                  )
                  : new Matrix4f()
            );
         class_5590 var23 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         class_276 var10 = class_310.method_1551().method_1522();
         RenderPass var24 = RenderSystem.getDevice()
            .createCommandEncoder()
            .createRenderPass(() -> "bullet custom sky", var10.method_71639(), OptionalInt.empty(), var10.method_71640(), OptionalDouble.empty());

         try {
            var24.setPipeline(bvvjsfohvxmiundfxqx(var1.blend(), com.bulletclient.client.util.sky.bdyoawrbljahdmcyqqi.bceshbgawqaxmizvrdy(bacmdmdpugqvgqkrvso)));
            RenderSystem.bindDefaultUniforms(var24);
            var24.setUniform("DynamicTransforms", var22);
            var24.bindTexture(
               "Sampler0",
               var1.texture().method_71659(),
               com.bulletclient.client.util.sky.bdyoawrbljahdmcyqqi.bceshbgawqaxmizvrdy(bacmdmdpugqvgqkrvso)
                  ? RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR)
                  : var1.texture().method_75484()
            );
            var24.setVertexBuffer(0, bxbemvfzstmlpprpzzp);
            var24.setIndexBuffer(var23.method_68274(buodgjftcexdqqkxkfv), var23.method_31924());
            var24.drawIndexed(0, 0, buodgjftcexdqqkxkfv, 1);
         } catch (Throwable var19) {
            if (var24 != null) {
               try {
                  var24.close();
               } catch (Throwable var18) {
                  var19.addSuppressed(var18);
               }
            }

            throw var19;
         }

         if (var24 != null) {
            var24.close();
         }
      } finally {
         var4.popMatrix();
      }
   }

   private static RenderPipeline bvvjsfohvxmiundfxqx(int var0, boolean var1) {
      if (!var1) {
         return bapaeqawaqkrfczvifo(var0);
      } else {
         if (bejdlbzvcazgdkrzkzx[var0] == null) {
            bejdlbzvcazgdkrzkzx[var0] = RenderPipeline.builder(new Snippet[]{bpbmvyjjasllmwxqosu.benumylyzzmtucdkghr(bapaeqawaqkrfczvifo(var0))})
               .withLocation("bulletclient/owned_sky_" + var0)
               .withVertexShader(class_2960.method_60655("bulletclient", "core/bullet_skybox"))
               .withFragmentShader(class_2960.method_60655("bulletclient", "core/bullet_skybox"))
               .build();
         }

         return bejdlbzvcazgdkrzkzx[var0];
      }
   }

   private static RenderPipeline bapaeqawaqkrfczvifo(int var0) {
      if (bqzfhijipyvrborxhro[var0] != null) {
         return bqzfhijipyvrborxhro[var0];
      } else {
         BlendFunction var1 = switch (var0) {
            case 1 -> new BlendFunction(SourceFactor.DST_COLOR, DestFactor.ONE_MINUS_SRC_ALPHA);
            case 2 -> new BlendFunction(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA);
            default -> new BlendFunction(SourceFactor.SRC_ALPHA, DestFactor.ONE);
         };
         RenderPipeline var2 = class_10799.field_56875;
         bqzfhijipyvrborxhro[var0] = RenderPipeline.builder(new Snippet[]{bpbmvyjjasllmwxqosu.benumylyzzmtucdkghr(var2)})
            .withLocation("bulletclient/custom_sky_" + var0)
            .withBlend(var1)
            .withDepthTestFunction(beqwyegszpqkazvgzni)
            .withDepthWrite(false)
            .withCull(false)
            .build();
         return bqzfhijipyvrborxhro[var0];
      }
   }

   private static void bkbesybggvtuznqcbpf() {
      for (bssjifcbliuubueddkh.bkctflqpmnptkckehdv var1 : bnngkwsyyvadnsohics) {
         var1.texture().close();
      }

      bnngkwsyyvadnsohics.clear();
   }

   private record bkctflqpmnptkckehdv(
      class_1043 texture, int blend, boolean rotate, Vector3f axis, float speed, int startFadeIn, int endFadeIn, int startFadeOut, int endFadeOut
   ) {
   }
}
