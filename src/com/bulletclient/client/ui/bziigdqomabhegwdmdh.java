package com.bulletclient.client.ui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Ellipse2D.Double;
import java.awt.image.BufferedImage;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.IntUnaryOperator;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_1011.class_1012;

public final class bziigdqomabhegwdmdh {
   public static final int bxmkvommalnzyfqgsst = 76;
   public static final int bhowvzbhbkknaflczep = 14;
   private static final int bmmwnjanmibegonlwvy = 4;
   private static final int blgbmrmfqludyiicaoz = 304;
   private static final int bcqlhbfzghgatuhxzhk = 56;
   private static final AtomicInteger babkqyvvmoedgnlyzux = new AtomicInteger();
   private final class_310 bzeyfaxradplywalejo = class_310.method_1551();
   private final class_2960 bxnnkwrmbblavmiuefq = class_2960.method_60655("bullet", "textures/spotify_wordmark_" + babkqyvvmoedgnlyzux.incrementAndGet());
   private final AtomicLong besnzvlqnvkvgkytslt = new AtomicLong();
   private long bfasghqtkwncpdxhiju;
   private boolean btvrwoatcobuqfvjbvg;

   public void basqxdqdlvrszfjmgxh() {
      long var1 = this.besnzvlqnvkvgkytslt.incrementAndGet();
      CompletableFuture.runAsync(() -> {
         try {
            int[] var3 = bxgujlhhzjxhlinpxjd();
            if (this.besnzvlqnvkvgkytslt.get() != var1) {
               return;
            }

            this.bzeyfaxradplywalejo.execute(() -> this.bkctflqpmnptkckehdv(var1, var3));
         } catch (LinkageError | RuntimeException var4) {
         }
      });
   }

   public void bupjcdexpmkvgzzrtxp() {
      long var1 = this.besnzvlqnvkvgkytslt.incrementAndGet();
      this.bzeyfaxradplywalejo.execute(() -> {
         if (this.btvrwoatcobuqfvjbvg && this.bfasghqtkwncpdxhiju < var1) {
            this.bzeyfaxradplywalejo.method_1531().method_4615(this.bxnnkwrmbblavmiuefq);
            this.btvrwoatcobuqfvjbvg = false;
            this.bfasghqtkwncpdxhiju = 0L;
         }
      });
   }

   public boolean bkctflqpmnptkckehdv(class_332 var1, int var2, int var3, int var4, int var5, IntUnaryOperator var6) {
      if (this.btvrwoatcobuqfvjbvg && this.bfasghqtkwncpdxhiju == this.besnzvlqnvkvgkytslt.get() && var4 > 0 && var5 > 0) {
         int var7 = Math.min(32, var4);

         for (int var8 = 0; var8 < var7; var8++) {
            int var9 = var8 * var4 / var7;
            int var10 = (var8 + 1) * var4 / var7;
            int var11 = var9 * 304 / var4;
            int var12 = var10 * 304 / var4;
            int var13 = var6 == null ? -1 : var6.applyAsInt((var9 + var10) * 512 / var4);
            var1.method_25293(
               class_10799.field_56883, this.bxnnkwrmbblavmiuefq, var2 + var9, var3, var11, 0.0F, var10 - var9, var5, var12 - var11, 56, 304, 56, var13
            );
         }

         return true;
      } else {
         return false;
      }
   }

   private void bkctflqpmnptkckehdv(long var1, int[] var3) {
      if (this.besnzvlqnvkvgkytslt.get() == var1 && this.bzeyfaxradplywalejo.method_1531() != null) {
         class_1011 var4 = null;
         bziigdqomabhegwdmdh.bkctflqpmnptkckehdv var5 = null;

         try {
            var4 = new class_1011(class_1012.field_4997, 304, 56, false);

            for (int var6 = 0; var6 < 56; var6++) {
               for (int var7 = 0; var7 < 304; var7++) {
                  var4.method_61941(var7, var6, var3[var6 * 304 + var7]);
               }
            }

            var5 = new bziigdqomabhegwdmdh.bkctflqpmnptkckehdv(var4);
            this.bzeyfaxradplywalejo.method_1531().method_4616(this.bxnnkwrmbblavmiuefq, var5);
            this.bfasghqtkwncpdxhiju = var1;
            this.btvrwoatcobuqfvjbvg = true;
         } catch (LinkageError | RuntimeException var8) {
            if (var5 != null) {
               var5.close();
            } else if (var4 != null) {
               var4.close();
            }
         }
      }
   }

   private static int[] bxgujlhhzjxhlinpxjd() {
      BufferedImage var0 = new BufferedImage(304, 56, 2);
      Graphics2D var1 = var0.createGraphics();

      int[] var18;
      try {
         var1.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         var1.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         var1.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
         var1.scale(4.0, 4.0);
         var1.setColor(Color.WHITE);
         var1.fill(new Double(0.0, 0.0, 14.0, 14.0));
         var1.setComposite(AlphaComposite.Clear);
         var1.setStroke(new BasicStroke(1.05F, 1, 1));
         bkctflqpmnptkckehdv(var1, 3.0, 5.1, 11.0, 5.4, 1.8);
         bkctflqpmnptkckehdv(var1, 3.55, 7.45, 10.45, 7.65, 1.45);
         bkctflqpmnptkckehdv(var1, 4.1, 9.65, 9.9, 9.8, 1.05);
         var1.setComposite(AlphaComposite.SrcOver);
         Font var2 = new Font("Segoe UI Semibold", 0, 64);
         if (var2.getFamily(Locale.ROOT).equalsIgnoreCase("Dialog")) {
            var2 = new Font("SansSerif", 1, 64);
         }

         GlyphVector var3 = var2.createGlyphVector(var1.getFontRenderContext(), "Spotify");
         Shape var4 = var3.getOutline();
         Rectangle2D var5 = var4.getBounds2D();
         double var6 = 18.5;
         double var8 = Math.min(13.0 / var5.getHeight(), (76.0 - var6) / var5.getWidth());
         double var10 = (14.0 - var5.getHeight() * var8) / 2.0;
         AffineTransform var12 = new AffineTransform();
         var12.translate(var6 - var5.getX() * var8, var10 - var5.getY() * var8);
         var12.scale(var8, var8);
         var1.fill(var12.createTransformedShape(var4));
         int[] var13 = var0.getRGB(0, 0, 304, 56, null, 0, 304);

         for (int var14 = 0; var14 < var13.length; var14++) {
            var13[var14] |= 16777215;
         }

         var18 = var13;
      } finally {
         var1.dispose();
         var0.flush();
      }

      return var18;
   }

   private static void bkctflqpmnptkckehdv(Graphics2D var0, double var1, double var3, double var5, double var7, double var9) {
      var0.draw(new java.awt.geom.CubicCurve2D.Double(var1, var3, var1 + (var5 - var1) / 3.0, var3 - var9, var5 - (var5 - var1) / 3.0, var7 - var9, var5, var7));
   }

   private static final class bkctflqpmnptkckehdv extends class_1043 {
      bkctflqpmnptkckehdv(class_1011 var1) {
         super(() -> "bullet Spotify wordmark", var1);
         this.field_63613 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
      }
   }
}
