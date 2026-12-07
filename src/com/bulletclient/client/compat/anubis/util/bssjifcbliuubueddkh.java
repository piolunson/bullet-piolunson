package com.bulletclient.client.compat.anubis.util;

import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.Long2FloatMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1923;
import net.minecraft.class_9848;

@Environment(EnvType.CLIENT)
public final class bssjifcbliuubueddkh {
   public static final double bxwksxmldeehdeiuoec = 63.0;
   private static final float bzoxvxojdrvzztgdfho = 0.77F;
   private static final float bsnnduormvzdswzydlr = 1.5F;
   private static final double bweelrvybonrjjqqyod = 2.0;
   private static final int bayqxhefwgronweqpto = 4;
   private static final float bdnrfcwgtqrlwxamasr = 0.3F;
   private static final float bmsxppqrxfjnwzsoqva = 0.25F;
   private static final float byuhitpslpervsdbyyv = 0.25F;
   private static final float bjjehyhptrloydscpmy = 1.0F;
   private static final float batcwjigdnxpflpsoqp = 0.5F;
   private final Long2FloatOpenHashMap bdtldvbxpuqqjoufuuy = new Long2FloatOpenHashMap();
   private final LongOpenHashSet bcdbmwljwetuvaxhkho = new LongOpenHashSet();
   private final LongOpenHashSet bvnhtydzpvzmjcoiayt = new LongOpenHashSet();
   private final LongArrayFIFOQueue bukfskfqvdcyahgdxun = new LongArrayFIFOQueue();
   private final LongArrayList bdndwhzelngydzcuzxg = new LongArrayList();
   private long bxyuidkxzlflezkhphi;
   private long bvqziwfgbabgwuczhuw;
   private long brueluwwxltkwjnkolt;
   private static final double[] bpylqfadwypxolmlpqj = new double[40];
   private static int bqsipbrffdppvqmsonu;

   public void bkctflqpmnptkckehdv(LongSet var1, int var2, float var3) {
      long var4 = System.nanoTime();
      float var6 = this.bxyuidkxzlflezkhphi == 0L ? 0.0F : (float)(var4 - this.bxyuidkxzlflezkhphi) / 1.0E9F;
      this.bxyuidkxzlflezkhphi = var4;
      if (var6 > 0.5F) {
         this.bdtldvbxpuqqjoufuuy.clear();
         this.bcdbmwljwetuvaxhkho.clear();
      }

      this.benumylyzzmtucdkghr(var1, var4);
      this.bkctflqpmnptkckehdv(var1, var6);
      if (!this.bdtldvbxpuqqjoufuuy.isEmpty()) {
         int var7 = class_9848.method_61330(Math.min(255, class_9848.method_61320(var2) * 3 / 2), class_9848.method_61321(var2, 0.77F));
         bdyoawrbljahdmcyqqi var8 = bdyoawrbljahdmcyqqi.bhxqotgssmnhsolyerz(var3);
         this.bvnhtydzpvzmjcoiayt.clear();
         LongIterator var9 = this.bdtldvbxpuqqjoufuuy.keySet().iterator();

         while (var9.hasNext()) {
            long var10 = var9.nextLong();
            if (this.bvnhtydzpvzmjcoiayt.add(var10)) {
               this.bkctflqpmnptkckehdv(var8, var1, var10, var2, var7);
            }
         }
      }
   }

   public void bkctflqpmnptkckehdv(LongSet var1, int var2, int var3, float var4) {
      long var5 = System.nanoTime();
      float var7 = this.bxyuidkxzlflezkhphi == 0L ? 0.0F : (float)(var5 - this.bxyuidkxzlflezkhphi) / 1.0E9F;
      this.bxyuidkxzlflezkhphi = var5;
      if (var7 > 0.5F) {
         this.bdtldvbxpuqqjoufuuy.clear();
      }

      LongIterator var8 = var1.iterator();

      while (var8.hasNext()) {
         this.bdtldvbxpuqqjoufuuy.putIfAbsent(var8.nextLong(), 0.0F);
      }

      this.bkctflqpmnptkckehdv(var1, var7);
      if (!this.bdtldvbxpuqqjoufuuy.isEmpty()) {
         bdyoawrbljahdmcyqqi var9 = bdyoawrbljahdmcyqqi.bhxqotgssmnhsolyerz(var4);
         ObjectIterator var10 = this.bdtldvbxpuqqjoufuuy.long2FloatEntrySet().fastIterator();

         while (var10.hasNext()) {
            Entry var11 = (Entry)var10.next();
            float var12 = bzkstwxwvmfnbzwwxya(var11.getFloatValue());
            if (!(var12 <= 0.001F)) {
               long var13 = var11.getLongKey();
               int var15 = class_1923.method_8325(var13);
               int var16 = class_1923.method_8332(var13);
               if (!this.bkctflqpmnptkckehdv(var1, var13)) {
                  double var17 = 8.0 * var12;
                  double var19 = (var15 << 4) + 8.0;
                  double var21 = (var16 << 4) + 8.0;
                  bkctflqpmnptkckehdv(
                     var9,
                     var19 - var17,
                     var21 - var17,
                     var19 + var17,
                     var21 + var17,
                     2.0 * var12,
                     true,
                     true,
                     true,
                     true,
                     bfxqezogxjgsojjjzvw(var2, var12),
                     bfxqezogxjgsojjjzvw(var3, var12)
                  );
               } else {
                  double var29 = var15 << 4;
                  double var30 = var16 << 4;
                  double var31 = var29 + 16.0;
                  double var23 = var30 + 16.0;
                  boolean var25 = !this.bkctflqpmnptkckehdv(var1, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var15, var16 - 1));
                  boolean var26 = !this.bkctflqpmnptkckehdv(var1, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var15, var16 + 1));
                  boolean var27 = !this.bkctflqpmnptkckehdv(var1, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var15 - 1, var16));
                  boolean var28 = !this.bkctflqpmnptkckehdv(var1, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var15 + 1, var16));
                  bkctflqpmnptkckehdv(var9, var29, var30, var31, var23, 2.0, var25, var26, var27, var28, var2, var3);
               }
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(LongSet var1, long var2) {
      return this.bdtldvbxpuqqjoufuuy.get(var2) >= 1.0F && var1.contains(var2);
   }

   private void benumylyzzmtucdkghr(LongSet var1, long var2) {
      LongIterator var4 = var1.iterator();

      while (var4.hasNext()) {
         long var5 = var4.nextLong();
         if (!this.bdtldvbxpuqqjoufuuy.containsKey(var5) && !this.bcdbmwljwetuvaxhkho.contains(var5)) {
            if (this.bcdbmwljwetuvaxhkho.isEmpty()) {
               this.bvqziwfgbabgwuczhuw = var2;
            }

            this.bcdbmwljwetuvaxhkho.add(var5);
            this.brueluwwxltkwjnkolt = var2;
         }
      }

      var4 = this.bcdbmwljwetuvaxhkho.iterator();

      while (var4.hasNext()) {
         if (!var1.contains(var4.nextLong())) {
            var4.remove();
         }
      }

      if (!this.bcdbmwljwetuvaxhkho.isEmpty()) {
         if (!((float)(var2 - this.brueluwwxltkwjnkolt) / 1.0E9F < 0.25F) || !((float)(var2 - this.bvqziwfgbabgwuczhuw) / 1.0E9F < 1.0F)) {
            var4 = this.bcdbmwljwetuvaxhkho.iterator();

            while (var4.hasNext()) {
               this.bdtldvbxpuqqjoufuuy.put(var4.nextLong(), 0.0F);
            }

            this.bcdbmwljwetuvaxhkho.clear();
         }
      }
   }

   private void bkctflqpmnptkckehdv(LongSet var1, float var2) {
      ObjectIterator var3 = this.bdtldvbxpuqqjoufuuy.long2FloatEntrySet().fastIterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         if (var1.contains(var4.getLongKey())) {
            var4.setValue(Math.min(1.0F, var4.getFloatValue() + var2 / 0.3F));
         } else {
            float var5 = var4.getFloatValue() - var2 / 0.25F;
            if (var5 <= 0.0F) {
               var3.remove();
            } else {
               var4.setValue(var5);
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(bdyoawrbljahdmcyqqi var1, LongSet var2, long var3, int var5, int var6) {
      float var7 = this.bdtldvbxpuqqjoufuuy.get(var3);
      boolean var8 = var2.contains(var3);
      this.bdndwhzelngydzcuzxg.clear();
      this.bukfskfqvdcyahgdxun.enqueue(var3);
      double var9 = 0.0;
      double var11 = 0.0;

      while (!this.bukfskfqvdcyahgdxun.isEmpty()) {
         long var13 = this.bukfskfqvdcyahgdxun.dequeueLong();
         this.bdndwhzelngydzcuzxg.add(var13);
         int var15 = class_1923.method_8325(var13);
         int var16 = class_1923.method_8332(var13);
         var9 += (var15 << 4) + 8.0;
         var11 += (var16 << 4) + 8.0;
         this.bkctflqpmnptkckehdv(var2, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var15, var16 - 1), var7, var8);
         this.bkctflqpmnptkckehdv(var2, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var15, var16 + 1), var7, var8);
         this.bkctflqpmnptkckehdv(var2, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var15 - 1, var16), var7, var8);
         this.bkctflqpmnptkckehdv(var2, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var15 + 1, var16), var7, var8);
      }

      float var37 = bzkstwxwvmfnbzwwxya(var7);
      if (!(var37 <= 0.001F)) {
         double var14 = var9 / this.bdndwhzelngydzcuzxg.size();
         double var38 = var11 / this.bdndwhzelngydzcuzxg.size();
         int var18 = var37 >= 1.0F ? var5 : bfxqezogxjgsojjjzvw(var5, var37);
         int var19 = var37 >= 1.0F ? var6 : bfxqezogxjgsojjjzvw(var6, var37);

         for (int var20 = 0; var20 < this.bdndwhzelngydzcuzxg.size(); var20++) {
            long var21 = this.bdndwhzelngydzcuzxg.getLong(var20);
            int var23 = class_1923.method_8325(var21);
            int var24 = class_1923.method_8332(var21);
            double var25 = var14 + ((var23 << 4) - var14) * var37;
            double var27 = var38 + ((var24 << 4) - var38) * var37;
            double var29 = var25 + 16.0 * var37;
            double var31 = var27 + 16.0 * var37;
            boolean var33 = !this.benumylyzzmtucdkghr(var2, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var23, var24 - 1), var7, var8);
            boolean var34 = !this.benumylyzzmtucdkghr(var2, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var23, var24 + 1), var7, var8);
            boolean var35 = !this.benumylyzzmtucdkghr(var2, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var23 - 1, var24), var7, var8);
            boolean var36 = !this.benumylyzzmtucdkghr(var2, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var23 + 1, var24), var7, var8);
            bkctflqpmnptkckehdv(var1, var25, var27, var29, var31, 2.0 * var37, var33, var34, var35, var36, var18, var19);
         }
      }
   }

   private void bkctflqpmnptkckehdv(LongSet var1, long var2, float var4, boolean var5) {
      if (this.benumylyzzmtucdkghr(var1, var2, var4, var5) && this.bvnhtydzpvzmjcoiayt.add(var2)) {
         this.bukfskfqvdcyahgdxun.enqueue(var2);
      }
   }

   private boolean benumylyzzmtucdkghr(LongSet var1, long var2, float var4, boolean var5) {
      return this.bdtldvbxpuqqjoufuuy.containsKey(var2) && this.bdtldvbxpuqqjoufuuy.get(var2) == var4 && var1.contains(var2) == var5;
   }

   private static void bkctflqpmnptkckehdv(
      bdyoawrbljahdmcyqqi var0,
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      int var15,
      int var16
   ) {
      double var17 = var11 && var13 ? var9 : 0.0;
      double var19 = var11 && var14 ? var9 : 0.0;
      double var21 = var12 && var14 ? var9 : 0.0;
      double var23 = var12 && var13 ? var9 : 0.0;
      bqsipbrffdppvqmsonu = 0;
      bkctflqpmnptkckehdv(var0, var1 + var17, var3 + var17, var17, 180.0, var16);
      bkctflqpmnptkckehdv(var0, var5 - var19, var3 + var19, var19, 270.0, var16);
      bkctflqpmnptkckehdv(var0, var5 - var21, var7 - var21, var21, 0.0, var16);
      bkctflqpmnptkckehdv(var0, var1 + var23, var7 - var23, var23, 90.0, var16);
      bzujzkwqutjsgvveokp var25 = bzujzkwqutjsgvveokp.bhxqotgssmnhsolyerz(true);
      double var26 = 63.0;

      for (int var28 = 1; var28 + 1 < bqsipbrffdppvqmsonu; var28++) {
         var25.benumylyzzmtucdkghr(
            bpylqfadwypxolmlpqj[0],
            var26,
            bpylqfadwypxolmlpqj[1],
            bpylqfadwypxolmlpqj[var28 * 2],
            var26,
            bpylqfadwypxolmlpqj[var28 * 2 + 1],
            bpylqfadwypxolmlpqj[var28 * 2 + 2],
            var26,
            bpylqfadwypxolmlpqj[var28 * 2 + 3],
            bpylqfadwypxolmlpqj[var28 * 2 + 2],
            var26,
            bpylqfadwypxolmlpqj[var28 * 2 + 3],
            var15
         );
      }

      if (var11) {
         benumylyzzmtucdkghr(var0, var1 + var17, var3, var5 - var19, var3, var16);
      }

      if (var12) {
         benumylyzzmtucdkghr(var0, var1 + var23, var7, var5 - var21, var7, var16);
      }

      if (var13) {
         benumylyzzmtucdkghr(var0, var1, var3 + var17, var1, var7 - var23, var16);
      }

      if (var14) {
         benumylyzzmtucdkghr(var0, var5, var3 + var19, var5, var7 - var21, var16);
      }
   }

   private static void bkctflqpmnptkckehdv(bdyoawrbljahdmcyqqi var0, double var1, double var3, double var5, double var7, int var9) {
      if (var5 <= 0.0) {
         bfxqezogxjgsojjjzvw(var1, var3);
      } else {
         double var10 = 0.0;
         double var12 = 0.0;

         for (int var14 = 0; var14 <= 4; var14++) {
            double var15 = Math.toRadians(var7 + 90.0 * var14 / 4.0);
            double var17 = var1 + Math.cos(var15) * var5;
            double var19 = var3 + Math.sin(var15) * var5;
            bfxqezogxjgsojjjzvw(var17, var19);
            if (var14 > 0) {
               var0.bkctflqpmnptkckehdv(var10, 63.0, var12, var17, 63.0, var19, var9, 1.5F);
            }

            var10 = var17;
            var12 = var19;
         }
      }
   }

   private static void bfxqezogxjgsojjjzvw(double var0, double var2) {
      bpylqfadwypxolmlpqj[bqsipbrffdppvqmsonu * 2] = var0;
      bpylqfadwypxolmlpqj[bqsipbrffdppvqmsonu * 2 + 1] = var2;
      bqsipbrffdppvqmsonu++;
   }

   private static float bzkstwxwvmfnbzwwxya(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private static int bfxqezogxjgsojjjzvw(int var0, float var1) {
      return class_9848.method_61330(Math.round(class_9848.method_61320(var0) * var1), var0);
   }

   private static void benumylyzzmtucdkghr(bdyoawrbljahdmcyqqi var0, double var1, double var3, double var5, double var7, int var9) {
      var0.bkctflqpmnptkckehdv(var1, 63.0, var3, var5, 63.0, var7, var9, 1.5F);
   }
}
