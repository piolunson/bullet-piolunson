package com.bulletclient.client.compat.anubis.module.impl.misc;

import com.bulletclient.client.compat.anubis.util.batqmzqcbmuzfjtbnmu;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1109;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_5819;

@Environment(EnvType.CLIENT)
final class bhchzcpptyvoksmewkr {
   static final String bqqkkzfnuupfrysduyo = "Dots";
   static final String bflmtnqexsfbuzopolm = "Cubes";
   static final String byvzcbvtygluesjzkrd = "Pulses";
   private static final long bkpbwpzzamgjtafhxfe = 1400000000L;
   private static final float bstjnesibdytmyqvbvf = 0.9F;
   private static final int bhfgilbabsdjgdizhdg = 12;
   private static final int btsodkwiuaumjqekjgx = 32;
   private static final int bjseptxjpxetfonkurj = 3;
   private static final int bsqmmbcjctbuskzmnlp = 8;
   private static final double blfmulxdanivghoxamx = 12.0;
   private static final int bzhfsndpilievxlatsf = 1800;
   private static final int byfsgdxrollutceygtc = 450;
   private static final double bnqwlbgtswoezrxufrb = 32.0;
   private static final int bbimxwcsblsqybbnfuv = 1600;
   private static final float bhgyawpfqicykyedihl = 14.0F;
   private static final float[] bchdnmirsukhmedafnc = new float[]{0.06F, 0.16F, 0.3F};
   private static final float[] bbuczoviumwryvomuvj = new float[]{0.16F, 0.08F, 0.04F};
   private final com.bulletclient.client.compat.anubis.util.glyph.bkctflqpmnptkckehdv btcomddewgavktaujnq = new com.bulletclient.client.compat.anubis.util.glyph.bkctflqpmnptkckehdv();
   private final com.bulletclient.client.compat.anubis.util.glyph.bfxqezogxjgsojjjzvw bkisukdeenfdijxpifs = new com.bulletclient.client.compat.anubis.util.glyph.bfxqezogxjgsojjjzvw(
      128
   );
   private final class_5819 bdnkcvznynblntyagif = class_5819.method_43047();
   private final List<bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx> blnjkapbkadgcowcnuq = new ArrayList();
   private final List<bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv> bviaqbjsfofaonbfwma = new ArrayList();
   private long bpwzdcruzbvwmflizif;
   private double bzmsllbjpgwqjcipvyo;

   void bupjcdexpmkvgzzrtxp() {
      this.bkisukdeenfdijxpifs.bupjcdexpmkvgzzrtxp();
      this.blnjkapbkadgcowcnuq.clear();
      this.bviaqbjsfofaonbfwma.clear();
      this.bpwzdcruzbvwmflizif = 0L;
   }

   void bkctflqpmnptkckehdv(class_2338 var1, int var2) {
      double var4 = var1.method_10263() + 0.5;
      double var6 = var1.method_10264() + 0.5;
      double var8 = var1.method_10260() + 0.5;
      if (this.blnjkapbkadgcowcnuq.size() >= 12) {
         this.blnjkapbkadgcowcnuq.removeFirst();
      }

      this.blnjkapbkadgcowcnuq.add(new bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx(var4, var6, var8, System.nanoTime()));
      int var10 = com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bgwhwihbukxgcmfkmlw(var2, 0.55F);

      for (int var3 = 0; var3 < 2; var3++) {
         this.bkisukdeenfdijxpifs
            .bkctflqpmnptkckehdv(
               (byte)0,
               var4 + this.bvvjsfohvxmiundfxqx(0.3F),
               var6 + 0.6,
               var8 + this.bvvjsfohvxmiundfxqx(0.3F),
               this.bvvjsfohvxmiundfxqx(0.2F),
               1.1F,
               this.bvvjsfohvxmiundfxqx(0.2F),
               1.8F,
               0.22F,
               this.bvvjsfohvxmiundfxqx(0.3F),
               this.bvvjsfohvxmiundfxqx(0.5F),
               this.bdnkcvznynblntyagif.method_43057(),
               var10,
               128
            );
      }

      for (int var14 = 0; var14 < 10; var14++) {
         float var11 = this.bdnkcvznynblntyagif.method_43057() * (float) (Math.PI * 2);
         float var12 = 2.2F + this.bdnkcvznynblntyagif.method_43057() * 1.6F;
         int var13 = com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(
            var2, -1, this.bdnkcvznynblntyagif.method_43057() * 0.5F
         );
         this.bkisukdeenfdijxpifs
            .bkctflqpmnptkckehdv(
               (byte)3,
               var4,
               var6,
               var8,
               class_3532.method_15362(var11) * var12,
               1.2F + this.bdnkcvznynblntyagif.method_43057() * 1.5F,
               class_3532.method_15374(var11) * var12,
               0.8F,
               0.09F,
               var11,
               2.8F,
               this.bdnkcvznynblntyagif.method_43057(),
               var13,
               128
            );
      }

      class_310.method_1551().method_1483().method_4873(class_1109.method_4757(class_3417.field_26980, 1.3F, 0.9F));
   }

   void bkctflqpmnptkckehdv(
      class_310 var1,
      float var2,
      class_243 var3,
      List<bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw> var4,
      List<class_2338> var5,
      com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv var6,
      bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var7
   ) {
      long var8 = System.nanoTime();
      float var10 = this.bpwzdcruzbvwmflizif == 0L ? 0.0F : Math.min(0.1F, (float)(var8 - this.bpwzdcruzbvwmflizif) / 1.0E9F);
      this.bpwzdcruzbvwmflizif = var8;
      this.bkisukdeenfdijxpifs.bupjcdexpmkvgzzrtxp(var10);
      this.btcomddewgavktaujnq.bkctflqpmnptkckehdv(var1.field_1773.method_19418());
      this.bzmsllbjpgwqjcipvyo = com.bulletclient.client.compat.anubis.util.bdyoawrbljahdmcyqqi.bjbuqboszjjecjhwvtr(var2);
      int var11 = com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var7.near(), 1.0F);
      int var12 = com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bgwhwihbukxgcmfkmlw(var11, 0.55F);
      float var13 = 0.5F + 0.5F * class_3532.method_15374((float)(var8 % 1400000000L) / 1.4E9F * (float) (Math.PI * 2));
      this.bviaqbjsfofaonbfwma.clear();
      this.bkctflqpmnptkckehdv(var3, var5, var7, var11, var12, var13);
      this.bkctflqpmnptkckehdv(var8, var11, var12);
      if (var7.showProbes()) {
         this.bkctflqpmnptkckehdv(var3, var6, var7, var11, var12, var13);
      }

      this.bkctflqpmnptkckehdv(var4, var7, var12, var13);
      this.bkctflqpmnptkckehdv(var4, var7);
      this.bkisukdeenfdijxpifs.bkctflqpmnptkckehdv(this.btcomddewgavktaujnq, 1.0F, true);
      this.btcomddewgavktaujnq.bjbuqboszjjecjhwvtr(true);
   }

   void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.support.benumylyzzmtucdkghr var1, float var2, float var3) {
      class_310 var4 = class_310.method_1551();

      for (bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv var6 : this.bviaqbjsfofaonbfwma) {
         float[] var7 = com.bulletclient.client.compat.anubis.gui.bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(var4, var6.pos(), var2, var3);
         if (var7 != null) {
            com.bulletclient.client.compat.anubis.gui.bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(var1, var7[0], var7[1], var6.primary(), var6.secondary(), 1.0F);
         }
      }
   }

   boolean bagcucvjsrtjjyvbiaa() {
      return !this.bviaqbjsfofaonbfwma.isEmpty();
   }

   private static int bkctflqpmnptkckehdv(bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var0, double var1) {
      float var3 = (float)class_3532.method_15350(var1 / var0.fade(), 0.0, 1.0);
      return com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(
         com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var0.near(), var0.far(), var3), 1.0F
      );
   }

   private void bkctflqpmnptkckehdv(List<bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw> var1, bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var2, int var3, float var4) {
      for (bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var6 : var1) {
         if (var6.progress() >= 0.0F) {
            this.bkctflqpmnptkckehdv(var6, var3, var4);
         }
      }

      for (bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var8 : var1) {
         if (var8.progress() < 0.0F) {
            this.bkctflqpmnptkckehdv(var8, var2);
         }
      }
   }

   private void bkctflqpmnptkckehdv(bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var1, bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var2) {
      double var3 = class_3532.method_15350(var1.distance() / var2.fade(), 0.0, 1.0);
      int var5 = bkctflqpmnptkckehdv(var2, var1.distance());
      this.bkctflqpmnptkckehdv(
         var1.box(),
         com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var5, (float)(0.95 - 0.3 * var3)),
         (float)(2.4 - 0.8 * var3)
      );
      this.bkctflqpmnptkckehdv(
         var1.box(), com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var5, (float)(0.07 - 0.03 * var3))
      );
   }

   private void bkctflqpmnptkckehdv(bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var1, int var2, float var3) {
      class_238 var4 = var1.box();
      this.bkctflqpmnptkckehdv(var4, com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var2, 0.6F + 0.4F * var3), 3.2F);
      this.bkctflqpmnptkckehdv(var4, com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var2, 0.05F));
      double var5 = var4.field_1322 + (var4.field_1325 - var4.field_1322) * var1.progress();
      int var7 = com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var2, 0.2F);
      this.btcomddewgavktaujnq
         .bfxqezogxjgsojjjzvw(
            var4.field_1323,
            var5,
            var4.field_1321,
            var4.field_1320,
            var5,
            var4.field_1321,
            var4.field_1320,
            var5,
            var4.field_1324,
            var4.field_1323,
            var5,
            var4.field_1324,
            var7
         );
      this.btcomddewgavktaujnq
         .bfxqezogxjgsojjjzvw(
            var4.field_1323,
            var5,
            var4.field_1321,
            var4.field_1323,
            var5,
            var4.field_1324,
            var4.field_1320,
            var5,
            var4.field_1324,
            var4.field_1320,
            var5,
            var4.field_1321,
            var7
         );
      int var8 = com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var2, 0.95F);
      this.bkctflqpmnptkckehdv(var4.field_1323, var5, var4.field_1321, var4.field_1320, var5, var4.field_1321, var8, 2.4F);
      this.bkctflqpmnptkckehdv(var4.field_1320, var5, var4.field_1321, var4.field_1320, var5, var4.field_1324, var8, 2.4F);
      this.bkctflqpmnptkckehdv(var4.field_1320, var5, var4.field_1324, var4.field_1323, var5, var4.field_1324, var8, 2.4F);
      this.bkctflqpmnptkckehdv(var4.field_1323, var5, var4.field_1324, var4.field_1323, var5, var4.field_1321, var8, 2.4F);
   }

   private void bkctflqpmnptkckehdv(List<bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw> var1, bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var2) {
      int var3 = 0;

      for (bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var5 : var1) {
         if (var3 >= var2.tracerCount()) {
            break;
         }

         if (!(var5.distance() < 1.0)) {
            class_243 var6 = var5.box().method_1005();
            batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
               var6,
               com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(bkctflqpmnptkckehdv(var2, var5.distance()), 0.85F)
            );
            String var7 = var5.progress() >= 0.0F ? Math.round(var5.progress() * 100.0F) + "%" : null;
            this.bviaqbjsfofaonbfwma.add(new bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv(var6, String.format(Locale.ROOT, "%.0fm", var5.distance()), var7));
            var3++;
         }
      }
   }

   private void bkctflqpmnptkckehdv(
      class_243 var1,
      com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv var2,
      bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var3,
      int var4,
      int var5,
      float var6
   ) {
      int var7 = com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var5, -1, 0.5F);
      var2.bkctflqpmnptkckehdv(
         var1,
         32.0,
         1600,
         var3.missingFrom(),
         (var3x, var4x, var5x) -> this.btcomddewgavktaujnq
            .bkctflqpmnptkckehdv(
               com.bulletclient.client.compat.anubis.util.glyph.benumylyzzmtucdkghr.bjbfxqfpqdkyiqjrarv,
               var3x + 0.5,
               var4x + 0.5,
               var5x + 0.5,
               0.11F + 0.05F * var6,
               0.0F,
               com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var7, 0.5F + 0.45F * var6)
            )
      );
      int var8 = com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var5, -1, 0.6F);
      String var9 = var3.probeStyle();
      int var10 = "Cubes".equals(var9) ? 450 : 1800;
      var2.bkctflqpmnptkckehdv(
         var1,
         12.0,
         var10,
         var3.missingFrom(),
         (var4x, var5x, var6x, var7x) -> {
            float var8x = Math.min(1.0F, var7x / 14.0F);
            int var9x = com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var8, var4, var8x);
            double var10x = var4x + 0.5;
            double var12 = var5x + 0.5;
            double var14 = var6x + 0.5;
            if ("Cubes".equals(var9)) {
               double var16 = 0.2 - 0.1 * var8x;
               this.bkctflqpmnptkckehdv(
                  new class_238(var10x - var16, var12 - var16, var14 - var16, var10x + var16, var12 + var16, var14 + var16),
                  com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var9x, 0.65F - 0.3F * var8x)
               );
            } else {
               this.btcomddewgavktaujnq
                  .bkctflqpmnptkckehdv(
                     com.bulletclient.client.compat.anubis.util.glyph.benumylyzzmtucdkghr.bjbfxqfpqdkyiqjrarv,
                     var10x,
                     var12,
                     var14,
                     0.13F - 0.06F * var8x,
                     0.0F,
                     com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var9x, 0.95F - 0.5F * var8x)
                  );
               if ("Pulses".equals(var9) && var8x < 1.0F) {
                  this.btcomddewgavktaujnq
                     .bkctflqpmnptkckehdv(
                        com.bulletclient.client.compat.anubis.util.glyph.benumylyzzmtucdkghr.bjjdgcicxqsunpbwtrq,
                        var10x,
                        var12,
                        var14,
                        0.15F + 0.55F * var8x,
                        0.0F,
                        com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var8, 0.55F * (1.0F - var8x) * (1.0F - var8x))
                     );
               }
            }
         }
      );
   }

   private void bkctflqpmnptkckehdv(class_243 var1, List<class_2338> var2, bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var3, int var4, int var5, float var6) {
      ArrayList var10 = new ArrayList(var2);
      var10.sort(Comparator.comparingDouble(var1x -> var1x.method_19770(var1)));

      class_2338 var7;
      double var8;
      for (int var11 = 0; var11 < var10.size() && !((var8 = Math.sqrt((var7 = (class_2338)var10.get(var11)).method_19770(var1))) > var3.range()); var11++) {
         class_238 var12 = new class_238(var7);
         if (var11 < 32) {
            for (int var13 = 0; var13 < bchdnmirsukhmedafnc.length; var13++) {
               this.bkctflqpmnptkckehdv(
                  var12.method_1014(bchdnmirsukhmedafnc[var13]),
                  com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(
                     var4, bbuczoviumwryvomuvj[var13] * (0.7F + 0.3F * var6)
                  )
               );
            }
         }

         this.bkctflqpmnptkckehdv(var12, com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var4, 0.3F));
         this.bkctflqpmnptkckehdv(var12, com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var5, 0.95F), 2.6F);
         class_243 var14 = var12.method_1005();
         if (var11 < 3) {
            batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(var14, com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var4, 0.8F));
         }

         if (var11 < 8) {
            this.bviaqbjsfofaonbfwma
               .add(new bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv(var14.method_1031(0.0, 0.9, 0.0), String.format(Locale.ROOT, "%.0fm", var8), null));
         }
      }
   }

   private void bkctflqpmnptkckehdv(long var1, int var3, int var4) {
      Iterator var5 = this.blnjkapbkadgcowcnuq.iterator();

      while (var5.hasNext()) {
         bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx var6 = (bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx)var5.next();
         float var7 = (float)(var1 - var6.born()) / 1.0E9F / 0.9F;
         if (var7 >= 1.0F) {
            var5.remove();
         } else {
            float var8 = 1.0F - (1.0F - var7) * (1.0F - var7) * (1.0F - var7);
            float var9 = 0.4F + 2.6F * var8;
            float var10 = (1.0F - var7) * (1.0F - var7);
            this.btcomddewgavktaujnq
               .bkctflqpmnptkckehdv(
                  var6.x(),
                  var6.y(),
                  var6.z(),
                  var9 * 0.86F,
                  var9,
                  48,
                  com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var4, var10 * 0.9F)
               );
            this.btcomddewgavktaujnq
               .bkctflqpmnptkckehdv(
                  var6.x(),
                  var6.y(),
                  var6.z(),
                  var9,
                  var9 * 1.25F,
                  48,
                  com.bulletclient.client.compat.anubis.util.glyph.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var3, var10 * 0.3F)
               );
         }
      }
   }

   private void bkctflqpmnptkckehdv(double var1, double var3, double var5, double var7, double var9, double var11, int var13, float var14) {
      this.btcomddewgavktaujnq.bkctflqpmnptkckehdv(var1, var3, var5, var7, var9, var11, var13, var14, this.bzmsllbjpgwqjcipvyo);
   }

   private void bkctflqpmnptkckehdv(class_238 var1, int var2, float var3) {
      this.bkctflqpmnptkckehdv(var1.field_1323, var1.field_1322, var1.field_1321, var1.field_1320, var1.field_1322, var1.field_1321, var2, var3);
      this.bkctflqpmnptkckehdv(var1.field_1320, var1.field_1322, var1.field_1321, var1.field_1320, var1.field_1322, var1.field_1324, var2, var3);
      this.bkctflqpmnptkckehdv(var1.field_1320, var1.field_1322, var1.field_1324, var1.field_1323, var1.field_1322, var1.field_1324, var2, var3);
      this.bkctflqpmnptkckehdv(var1.field_1323, var1.field_1322, var1.field_1324, var1.field_1323, var1.field_1322, var1.field_1321, var2, var3);
      this.bkctflqpmnptkckehdv(var1.field_1323, var1.field_1325, var1.field_1321, var1.field_1320, var1.field_1325, var1.field_1321, var2, var3);
      this.bkctflqpmnptkckehdv(var1.field_1320, var1.field_1325, var1.field_1321, var1.field_1320, var1.field_1325, var1.field_1324, var2, var3);
      this.bkctflqpmnptkckehdv(var1.field_1320, var1.field_1325, var1.field_1324, var1.field_1323, var1.field_1325, var1.field_1324, var2, var3);
      this.bkctflqpmnptkckehdv(var1.field_1323, var1.field_1325, var1.field_1324, var1.field_1323, var1.field_1325, var1.field_1321, var2, var3);
      this.bkctflqpmnptkckehdv(var1.field_1323, var1.field_1322, var1.field_1321, var1.field_1323, var1.field_1325, var1.field_1321, var2, var3);
      this.bkctflqpmnptkckehdv(var1.field_1320, var1.field_1322, var1.field_1321, var1.field_1320, var1.field_1325, var1.field_1321, var2, var3);
      this.bkctflqpmnptkckehdv(var1.field_1320, var1.field_1322, var1.field_1324, var1.field_1320, var1.field_1325, var1.field_1324, var2, var3);
      this.bkctflqpmnptkckehdv(var1.field_1323, var1.field_1322, var1.field_1324, var1.field_1323, var1.field_1325, var1.field_1324, var2, var3);
   }

   private void bkctflqpmnptkckehdv(class_238 var1, int var2) {
      this.bkctflqpmnptkckehdv(
         var1.field_1323,
         var1.field_1322,
         var1.field_1321,
         var1.field_1320,
         var1.field_1322,
         var1.field_1321,
         var1.field_1320,
         var1.field_1322,
         var1.field_1324,
         var1.field_1323,
         var1.field_1322,
         var1.field_1324,
         var2
      );
      this.bkctflqpmnptkckehdv(
         var1.field_1323,
         var1.field_1325,
         var1.field_1321,
         var1.field_1320,
         var1.field_1325,
         var1.field_1321,
         var1.field_1320,
         var1.field_1325,
         var1.field_1324,
         var1.field_1323,
         var1.field_1325,
         var1.field_1324,
         var2
      );
      this.bkctflqpmnptkckehdv(
         var1.field_1323,
         var1.field_1322,
         var1.field_1321,
         var1.field_1320,
         var1.field_1322,
         var1.field_1321,
         var1.field_1320,
         var1.field_1325,
         var1.field_1321,
         var1.field_1323,
         var1.field_1325,
         var1.field_1321,
         var2
      );
      this.bkctflqpmnptkckehdv(
         var1.field_1323,
         var1.field_1322,
         var1.field_1324,
         var1.field_1320,
         var1.field_1322,
         var1.field_1324,
         var1.field_1320,
         var1.field_1325,
         var1.field_1324,
         var1.field_1323,
         var1.field_1325,
         var1.field_1324,
         var2
      );
      this.bkctflqpmnptkckehdv(
         var1.field_1323,
         var1.field_1322,
         var1.field_1321,
         var1.field_1323,
         var1.field_1322,
         var1.field_1324,
         var1.field_1323,
         var1.field_1325,
         var1.field_1324,
         var1.field_1323,
         var1.field_1325,
         var1.field_1321,
         var2
      );
      this.bkctflqpmnptkckehdv(
         var1.field_1320,
         var1.field_1322,
         var1.field_1321,
         var1.field_1320,
         var1.field_1322,
         var1.field_1324,
         var1.field_1320,
         var1.field_1325,
         var1.field_1324,
         var1.field_1320,
         var1.field_1325,
         var1.field_1321,
         var2
      );
   }

   private void bkctflqpmnptkckehdv(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      int var25
   ) {
      this.btcomddewgavktaujnq.bfxqezogxjgsojjjzvw(var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25);
      this.btcomddewgavktaujnq.bfxqezogxjgsojjjzvw(var1, var3, var5, var19, var21, var23, var13, var15, var17, var7, var9, var11, var25);
   }

   private float bvvjsfohvxmiundfxqx(float var1) {
      return (this.bdnkcvznynblntyagif.method_43057() * 2.0F - 1.0F) * var1;
   }

   @Environment(EnvType.CLIENT)
   record benumylyzzmtucdkghr(int near, int far, double fade, double range, String probeStyle, float missingFrom, int tracerCount, boolean showProbes) {
   }

   @Environment(EnvType.CLIENT)
   record bfxqezogxjgsojjjzvw(class_238 box, double distance, float progress) {
   }

   @Environment(EnvType.CLIENT)
   private record bkctflqpmnptkckehdv(class_243 pos, String primary, String secondary) {
   }

   @Environment(EnvType.CLIENT)
   private record bvvjsfohvxmiundfxqx(double x, double y, double z, long born) {
   }
}
