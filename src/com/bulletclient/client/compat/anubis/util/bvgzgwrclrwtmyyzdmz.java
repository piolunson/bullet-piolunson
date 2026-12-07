package com.bulletclient.client.compat.anubis.util;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1923;
import net.minecraft.class_243;

@Environment(EnvType.CLIENT)
public final class bvgzgwrclrwtmyyzdmz {
   private final DoubleArrayList bdspoxsdjpbossfqufv = new DoubleArrayList();
   private final DoubleArrayList bndhrqvfmbbedtowrgh = new DoubleArrayList();
   private int bopsbluybfosrywxfqp = -1;
   private int bvgyrplesjrfikrnlan;
   private final LongOpenHashSet bedybgbnrhdugmwapha = new LongOpenHashSet();
   private final LongArrayFIFOQueue bijaoccqrjulvgqezyh = new LongArrayFIFOQueue();
   private final LongArrayList bkzktscbjeceothiigq = new LongArrayList();

   public void bkctflqpmnptkckehdv(LongSet var1, double var2, int var4) {
      if (!var1.isEmpty()) {
         this.bkctflqpmnptkckehdv(var1);

         for (int var5 = 0; var5 < this.bdspoxsdjpbossfqufv.size(); var5++) {
            batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
               new class_243(this.bdspoxsdjpbossfqufv.getDouble(var5), var2, this.bndhrqvfmbbedtowrgh.getDouble(var5)), var4
            );
         }
      }
   }

   private void bkctflqpmnptkckehdv(LongSet var1) {
      int var2 = var1.hashCode();
      if (var1.size() != this.bopsbluybfosrywxfqp || var2 != this.bvgyrplesjrfikrnlan) {
         this.bopsbluybfosrywxfqp = var1.size();
         this.bvgyrplesjrfikrnlan = var2;
         this.bdspoxsdjpbossfqufv.clear();
         this.bndhrqvfmbbedtowrgh.clear();
         this.bedybgbnrhdugmwapha.clear();
         LongIterator var3 = var1.iterator();

         while (var3.hasNext()) {
            long var4 = var3.next();
            if (this.bedybgbnrhdugmwapha.add(var4)) {
               this.bkzktscbjeceothiigq.clear();
               this.bijaoccqrjulvgqezyh.enqueue(var4);
               double var6 = 0.0;
               double var8 = 0.0;

               while (!this.bijaoccqrjulvgqezyh.isEmpty()) {
                  long var10 = this.bijaoccqrjulvgqezyh.dequeueLong();
                  this.bkzktscbjeceothiigq.add(var10);
                  int var12 = class_1923.method_8325(var10);
                  int var13 = class_1923.method_8332(var10);
                  var6 += (var12 << 4) + 8.0;
                  var8 += (var13 << 4) + 8.0;

                  for (int var14 = -1; var14 <= 1; var14++) {
                     for (int var15 = -1; var15 <= 1; var15++) {
                        long var16 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var12 + var14, var13 + var15);
                        if (var1.contains(var16) && this.bedybgbnrhdugmwapha.add(var16)) {
                           this.bijaoccqrjulvgqezyh.enqueue(var16);
                        }
                     }
                  }
               }

               double var29 = var6 / this.bkzktscbjeceothiigq.size();
               double var30 = var8 / this.bkzktscbjeceothiigq.size();
               if (!var1.contains(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv((int)Math.floor(var29) >> 4, (int)Math.floor(var30) >> 4))) {
                  double var31 = Double.MAX_VALUE;
                  double var32 = var29;
                  double var18 = var30;

                  for (int var20 = 0; var20 < this.bkzktscbjeceothiigq.size(); var20++) {
                     long var23 = this.bkzktscbjeceothiigq.getLong(var20);
                     double var25 = (class_1923.method_8325(var23) << 4) + 8.0;
                     double var21;
                     double var27 = (var25 - var29) * (var25 - var29) + ((var21 = (class_1923.method_8332(var23) << 4) + 8.0) - var30) * (var21 - var30);
                     if (var27 < var31) {
                        var31 = var27;
                        var32 = var25;
                        var18 = var21;
                     }
                  }

                  var29 = var32;
                  var30 = var18;
               }

               this.bdspoxsdjpbossfqufv.add(var29);
               this.bndhrqvfmbbedtowrgh.add(var30);
            }
         }
      }
   }
}
