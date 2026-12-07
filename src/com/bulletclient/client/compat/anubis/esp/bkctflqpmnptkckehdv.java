package com.bulletclient.client.compat.anubis.esp;

import com.bulletclient.client.compat.anubis.event.impl.bdyoawrbljahdmcyqqi;
import com.bulletclient.client.compat.anubis.util.batqmzqcbmuzfjtbnmu;
import com.bulletclient.client.compat.anubis.util.brtrqdjaojhkiehriqq;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.function.LongPredicate;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_12179;
import net.minecraft.class_12180;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4604;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv {
   private static final long bprnrggxkjavxdbroxw = 380000000L;
   private static final double bdmvtagzavpyabgrtov = 64.0;
   private static final double bvdpwmeksstpuskuqac = 256.0;
   private static final float bhvdvppnlbjgaonttre = 0.45F;
   private final com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw bylqppvrivjcegolaag;
   private final Supplier<Object> bzmjafghqhyoewxwcdt;
   private final Map<Object, com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw> bszckwcugsbsuzhekpq = new HashMap();

   public bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw var1, Supplier<Object> var2) {
      this.bylqppvrivjcegolaag = var1;
      this.bzmjafghqhyoewxwcdt = var2;
   }

   public void benumylyzzmtucdkghr(long var1, Object var3) {
      com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw var4 = this.bfxqezogxjgsojjjzvw(true);
      if (var4 != null) {
         com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var5 = (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.benumylyzzmtucdkghr)var4.byjelzpbojcrbjcccwc
            .get(var1);
         if (var5 == null || !Objects.equals(var5.kind(), var3)) {
            var4.byjelzpbojcrbjcccwc.put(var1, new com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.benumylyzzmtucdkghr(var3, System.nanoTime()));
            ((LongOpenHashSet)var4.bygcbzhhqfasvdhrspw.computeIfAbsent(benumylyzzmtucdkghr(var1), var0 -> new LongOpenHashSet())).add(var1);
            bkctflqpmnptkckehdv(var4, var1);
         }
      }
   }

   public void bkctflqpmnptkckehdv(long var1) {
      com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw var3 = this.bfxqezogxjgsojjjzvw(false);
      if (var3 != null && var3.byjelzpbojcrbjcccwc.remove(var1) != null) {
         long var4 = benumylyzzmtucdkghr(var1);
         LongOpenHashSet var6 = (LongOpenHashSet)var3.bygcbzhhqfasvdhrspw.get(var4);
         if (var6 != null && var6.remove(var1) && var6.isEmpty()) {
            var3.bygcbzhhqfasvdhrspw.remove(var4);
         }

         bkctflqpmnptkckehdv(var3, var1);
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bszckwcugsbsuzhekpq.clear();
   }

   public void bkctflqpmnptkckehdv(long var1, LongPredicate var3) {
      com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw var4 = this.bfxqezogxjgsojjjzvw(false);
      if (var4 != null) {
         LongOpenHashSet var5 = (LongOpenHashSet)var4.bygcbzhhqfasvdhrspw.get(var1);
         if (var5 != null) {
            for (long var9 : var5.toLongArray()) {
               if (!var3.test(var9)) {
                  this.bkctflqpmnptkckehdv(var9);
               }
            }
         }
      }
   }

   public List<com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bsxubcxqdnuuobulofm> bxncoqjatpdqxpxgouc() {
      com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw var1 = this.bfxqezogxjgsojjjzvw(false);
      if (var1 == null) {
         return List.of();
      } else {
         this.benumylyzzmtucdkghr(var1);
         if (var1.bpzotoruksazpirqayu) {
            var1.bsnsgoscledcgljnroo = bfxqezogxjgsojjjzvw(var1);
            var1.bpzotoruksazpirqayu = false;
         }

         return var1.bsnsgoscledcgljnroo;
      }
   }

   private com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw bfxqezogxjgsojjjzvw(boolean var1) {
      Object var2 = this.bzmjafghqhyoewxwcdt.get();
      if (var2 == null) {
         return null;
      } else {
         return var1
            ? (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw)this.bszckwcugsbsuzhekpq
               .computeIfAbsent(var2, var0 -> new com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw())
            : (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw)this.bszckwcugsbsuzhekpq.get(var2);
      }
   }

   private static long bkctflqpmnptkckehdv(int var0, int var1) {
      return var0 & 4294967295L | (long)var1 << 32;
   }

   private static long benumylyzzmtucdkghr(long var0) {
      return bkctflqpmnptkckehdv(class_2338.method_10061(var0) >> 4, class_2338.method_10083(var0) >> 4);
   }

   private static long bfxqezogxjgsojjjzvw(long var0) {
      return bkctflqpmnptkckehdv((int)var0 >> 4, (int)(var0 >> 32) >> 4);
   }

   private static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw var0, long var1) {
      com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.benumylyzzmtucdkghr var3 = com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bxdqzobyltkxlokvcvp();
      LongOpenHashSet var4 = var0.bhlnjkjecynkkuuajfo;
      if (var3 != null && !var3.bcifyccxyqvmcodcekh) {
         if (var0.biwzzcptwarlwsbpttu != var3) {
            bkctflqpmnptkckehdv(var0);
         }

         var0.biwzzcptwarlwsbpttu = var3;
         var4 = var0.brjmflnnuwtobramjjj;
      }

      int var5 = class_2338.method_10061(var1);
      int var6 = class_2338.method_10083(var1);
      int var7 = var5 >> 4;
      int var8 = var6 >> 4;
      var4.add(bkctflqpmnptkckehdv(var7, var8));
      if ((var5 & 15) == 0) {
         var4.add(bkctflqpmnptkckehdv(var7 - 1, var8));
      }

      if ((var5 & 15) == 15) {
         var4.add(bkctflqpmnptkckehdv(var7 + 1, var8));
      }

      if ((var6 & 15) == 0) {
         var4.add(bkctflqpmnptkckehdv(var7, var8 - 1));
      }

      if ((var6 & 15) == 15) {
         var4.add(bkctflqpmnptkckehdv(var7, var8 + 1));
      }
   }

   private static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw var0) {
      var0.bhlnjkjecynkkuuajfo.addAll(var0.brjmflnnuwtobramjjj);
      var0.brjmflnnuwtobramjjj.clear();
      var0.biwzzcptwarlwsbpttu = null;
   }

   private void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw var1) {
      if (var1.biwzzcptwarlwsbpttu != null
         && (
            var1.biwzzcptwarlwsbpttu.bcifyccxyqvmcodcekh || !com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bfohbwvyecykoggyrai()
         )) {
         bkctflqpmnptkckehdv(var1);
      }

      if (!var1.bhlnjkjecynkkuuajfo.isEmpty()) {
         LongIterator var2 = var1.bhlnjkjecynkkuuajfo.iterator();

         while (var2.hasNext()) {
            long var3 = var2.nextLong();
            this.benumylyzzmtucdkghr(var1, var3);
         }

         var1.bhlnjkjecynkkuuajfo.clear();
         var1.bpzotoruksazpirqayu = true;
      }
   }

   private void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw var1, long var2) {
      LongOpenHashSet var4 = (LongOpenHashSet)var1.bygcbzhhqfasvdhrspw.get(var2);
      if (var4 == null) {
         if (var1.bmmkgxmjvlxlvmqsszn.remove(var2) != null) {
            LongOpenHashSet var23 = (LongOpenHashSet)var1.bekojfbgwtaepmklxhk.get(bfxqezogxjgsojjjzvw(var2));
            if (var23 != null && var23.remove(var2) && var23.isEmpty()) {
               var1.bekojfbgwtaepmklxhk.remove(bfxqezogxjgsojjjzvw(var2));
            }

            var1.bucoluonrhhcgfjnzzy++;
         }
      } else {
         LinkedHashMap var5 = new LinkedHashMap();
         int var6 = Integer.MAX_VALUE;
         int var7 = Integer.MAX_VALUE;
         int var8 = Integer.MAX_VALUE;
         int var9 = Integer.MIN_VALUE;
         int var10 = Integer.MIN_VALUE;
         int var11 = Integer.MIN_VALUE;
         LongIterator var12 = var4.iterator();

         while (var12.hasNext()) {
            long var13 = var12.nextLong();
            class_2338 var15 = class_2338.method_10092(var13);
            ((List)var5.computeIfAbsent(
                  ((com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.benumylyzzmtucdkghr)var1.byjelzpbojcrbjcccwc.get(var13)).kind(),
                  var0 -> new ArrayList()
               ))
               .add(var15);
            var6 = Math.min(var6, var15.method_10263());
            var9 = Math.max(var9, var15.method_10263());
            var7 = Math.min(var7, var15.method_10264());
            var10 = Math.max(var10, var15.method_10264());
            var8 = Math.min(var8, var15.method_10260());
            var11 = Math.max(var11, var15.method_10260());
         }

         int var24 = (int)var2;
         int var14 = (int)(var2 >> 32);
         ArrayList var25 = new ArrayList();

         for (Entry var17 : var5.entrySet()) {
            Object var18 = var17.getKey();
            brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var19 = (var2x, var3, var4x) -> {
               com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var5x = (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.benumylyzzmtucdkghr)var1.byjelzpbojcrbjcccwc
                  .get(class_2338.method_10064(var2x, var3, var4x));
               return var5x != null && Objects.equals(var5x.kind(), var18);
            };
            List var20 = (List)var17.getValue();
            if (var20.size() == 1) {
               var25.add(bkctflqpmnptkckehdv(var1, var18, var20, var19, var24, var14));
            } else {
               for (List var22 : brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var20)) {
                  var25.add(bkctflqpmnptkckehdv(var1, var18, var22, var19, var24, var14));
               }
            }
         }

         var1.bmmkgxmjvlxlvmqsszn
            .put(
               var2,
               new com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(
                  var25, new class_238(var6 - 1, var7 - 1, var8 - 1, var9 + 2, var10 + 2, var11 + 2)
               )
            );
         ((LongOpenHashSet)var1.bekojfbgwtaepmklxhk.computeIfAbsent(bfxqezogxjgsojjjzvw(var2), var0 -> new LongOpenHashSet())).add(var2);
         var1.bucoluonrhhcgfjnzzy++;
      }
   }

   private static Iterable<com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw var0, class_243 var1, double var2
   ) {
      if (!com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bfohbwvyecykoggyrai()) {
         return var0.bmmkgxmjvlxlvmqsszn.values();
      } else {
         int var4 = (int)Math.floor(var1.field_1352) >> 4;
         int var5 = (int)Math.floor(var1.field_1350) >> 4;
         if (var0.bdweqfedteebsuatzjt == var0.bucoluonrhhcgfjnzzy
            && var0.buyqnnfipfccvsmjvwp == var4
            && var0.btaykxshdwqketntxcm == var5
            && var0.boywqhgueiwfaisthrc == var2) {
            return var0.buildzptucejjuytrjl;
         } else {
            var0.buildzptucejjuytrjl.clear();
            int var6 = (int)Math.ceil(var2 / 16.0) + 1;

            for (int var7 = var4 - var6 >> 4; var7 <= var4 + var6 >> 4; var7++) {
               for (int var8 = var5 - var6 >> 4; var8 <= var5 + var6 >> 4; var8++) {
                  LongOpenHashSet var9 = (LongOpenHashSet)var0.bekojfbgwtaepmklxhk.get(bkctflqpmnptkckehdv(var7, var8));
                  if (var9 != null) {
                     LongIterator var10 = var9.iterator();

                     while (var10.hasNext()) {
                        long var12 = var10.nextLong();
                        com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var11;
                        if (Math.abs((long)((int)var12) - var4) <= var6
                           && Math.abs((long)((int)(var12 >> 32)) - var5) <= var6
                           && (var11 = (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx)var0.bmmkgxmjvlxlvmqsszn.get(var12))
                              != null) {
                           var0.buildzptucejjuytrjl.add(var11);
                        }
                     }
                  }
               }
            }

            var0.bdweqfedteebsuatzjt = var0.bucoluonrhhcgfjnzzy;
            var0.buyqnnfipfccvsmjvwp = var4;
            var0.btaykxshdwqketntxcm = var5;
            var0.boywqhgueiwfaisthrc = var2;
            return var0.buildzptucejjuytrjl;
         }
      }
   }

   private static com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw var0,
      Object var1,
      List<class_2338> var2,
      brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var3,
      int var4,
      int var5
   ) {
      long[] var6 = new long[var2.size()];
      LongArrayList var7 = new LongArrayList(0);
      double var8 = 0.0;
      double var10 = 0.0;
      double var12 = 0.0;
      long var14 = Long.MAX_VALUE;

      for (int var16 = 0; var16 < var6.length; var16++) {
         class_2338 var17 = (class_2338)var2.get(var16);
         var6[var16] = var17.method_10063();
         int var18 = var17.method_10263();
         int var19 = var17.method_10264();
         int var20 = var17.method_10260();
         var8 += var18 + 0.5;
         var10 += var19 + 0.5;
         var12 += var20 + 0.5;
         var14 = Math.min(
            var14, ((com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.benumylyzzmtucdkghr)var0.byjelzpbojcrbjcccwc.get(var6[var16])).bornAt()
         );
         if (var18 + 1 >> 4 != var4 && var3.contains(var18 + 1, var19, var20)) {
            var7.add(class_2338.method_10064(var18 + 1, var19, var20));
         }

         if (var18 - 1 >> 4 != var4 && var3.contains(var18 - 1, var19, var20)) {
            var7.add(class_2338.method_10064(var18 - 1, var19, var20));
         }

         if (var20 + 1 >> 4 != var5 && var3.contains(var18, var19, var20 + 1)) {
            var7.add(class_2338.method_10064(var18, var19, var20 + 1));
         }

         if (var20 - 1 >> 4 != var5 && var3.contains(var18, var19, var20 - 1)) {
            var7.add(class_2338.method_10064(var18, var19, var20 - 1));
         }
      }

      int var21 = var6.length;
      return new com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
         var1, var6, new class_243(var8 / var21, var10 / var21, var12 / var21), var14, brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var2, var3), var7.toLongArray()
      );
   }

   private static List<com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bsxubcxqdnuuobulofm> bfxqezogxjgsojjjzvw(
      com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw var0
   ) {
      ArrayList var1 = new ArrayList();
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();
      ObjectIterator var3 = var0.bmmkgxmjvlxlvmqsszn.values().iterator();

      while (var3.hasNext()) {
         com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var4 = (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx)var3.next();

         for (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var6 : var4.clusters()) {
            var1.add(var6);
            if (var6.links().length != 0) {
               for (long var10 : var6.positions()) {
                  int var12 = class_2338.method_10061(var10) & 15;
                  int var13 = class_2338.method_10083(var10) & 15;
                  if (var12 == 0 || var12 == 15 || var13 == 0 || var13 == 15) {
                     var2.put(var10, var6);
                  }
               }
            }
         }
      }

      IdentityHashMap var14 = new IdentityHashMap();

      for (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var18 : var1) {
         var14.put(var18, var18);
      }

      for (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var19 : var1) {
         for (long var31 : var19.links()) {
            com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var11 = (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv)var2.get(
               var31
            );
            if (var11 != null) {
               var14.put(bkctflqpmnptkckehdv(var14, var19), bkctflqpmnptkckehdv(var14, var11));
            }
         }
      }

      IdentityHashMap var17 = new IdentityHashMap();

      for (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var23 : var1) {
         double[] var26 = (double[])var17.computeIfAbsent(bkctflqpmnptkckehdv(var14, var23), var0x -> new double[4]);
         int var29 = var23.positions().length;
         var26[0] += var23.center().field_1352 * var29;
         var26[1] += var23.center().field_1351 * var29;
         var26[2] += var23.center().field_1350 * var29;
         var26[3] += var29;
      }

      ArrayList var21 = new ArrayList(var17.size());

      for (Entry var27 : var17.entrySet()) {
         double[] var30 = (double[])var27.getValue();
         var21.add(
            new com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bsxubcxqdnuuobulofm(
               ((com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv)var27.getKey()).kind(),
               new class_243(var30[0] / var30[3], var30[1] / var30[3], var30[2] / var30[3])
            )
         );
      }

      return var21;
   }

   private static com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      Map<com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv, com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> var0,
      com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1
   ) {
      com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var2 = var1;

      while (var0.get(var2) != var2) {
         var2 = (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv)var0.get(var2);
      }

      while (var0.get(var1) != var2) {
         com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var3 = (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv)var0.get(
            var1
         );
         var0.put(var1, var2);
         var1 = var3;
      }

      return var2;
   }

   public void bkctflqpmnptkckehdv(bdyoawrbljahdmcyqqi var1, com.bulletclient.client.compat.anubis.esp.bfxqezogxjgsojjjzvw var2) {
      class_310 var3 = class_310.method_1551();
      com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bgwhwihbukxgcmfkmlw var4 = this.bfxqezogxjgsojjjzvw(false);
      if (var3.field_1724 != null && var4 != null) {
         this.benumylyzzmtucdkghr(var4);
         class_4604 var5 = com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bgvhmxwsciufdwwectb() ? var1.bcrzzofeumkoltukdab : null;
         long var6 = System.nanoTime();
         class_243 var8 = var3.field_1724.method_5836(var1.bnrixwrapfitbahpkvn);
         boolean var9 = var2.outline();
         boolean var10 = var2.bclvscjiupdqljjgubw.bmwcsftxhkayxvxszyk();
         boolean var11 = var2.bziigdqomabhegwdmdh.bmwcsftxhkayxvxszyk();
         boolean var12 = var2.botfyukitwjxupepajb.bmwcsftxhkayxvxszyk();
         float var13 = var2.bxdxajmsfkjpujdopoo.bxnuxyapljbjsoudumb();
         float var14 = var2.bmwotcneisoiblmrzis.bxnuxyapljbjsoudumb();
         float var15 = var2.bdratrbhkavtflktchi.bxnuxyapljbjsoudumb();
         double var16 = var2.bxjhsnyjtpyjapqaewa.bxnuxyapljbjsoudumb();

         for (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var19 : bkctflqpmnptkckehdv(var4, var8, var16)) {
            if (var5 == null || var5.method_23093(var19.bounds())) {
               for (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var21 : var19.clusters()) {
                  double var23 = var8.method_1022(var21.center());
                  if (!(var23 > var16)) {
                     float var25 = var11 ? bkctflqpmnptkckehdv(var23) : 1.0F;
                     float var26 = var12 ? Math.min(1.0F, (float)(var6 - var21.bornAt()) / 3.8E8F) : 1.0F;
                     if (!((var25 = var25 * bkctflqpmnptkckehdv(var26)) < 0.02F)) {
                        float var27 = var26 < 1.0F ? 0.55F + 0.45F * benumylyzzmtucdkghr(var26) : 1.0F;
                        float var28 = var11 ? var13 * (1.0F - 0.3F * (float)Math.min(1.0, var23 / 256.0)) : var13;
                        int var29 = this.bylqppvrivjcegolaag.bvgzgwrclrwtmyyzdmz(var21.kind());
                        int var30 = benumylyzzmtucdkghr(var29, var25);
                        int var22 = var14 > 0.0F ? bkctflqpmnptkckehdv(var29, var14 * var25) : 0;
                        if (var9) {
                           bkctflqpmnptkckehdv(var21, var30, var22, var28, var10, var27);
                        } else {
                           bkctflqpmnptkckehdv(var21, var30, var22, var28, var15 * var27);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var0, int var1, int var2, float var3, boolean var4, float var5
   ) {
      class_243 var6 = var0.center();
      brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var7 = var0.mesh();
      if (var2 >>> 24 > 0) {
         class_12179 var8 = class_12179.method_75539(var2);

         for (brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var10 : var7.faces()) {
            class_12180.method_75547(
                  bkctflqpmnptkckehdv(var10.a(), var6, var5),
                  bkctflqpmnptkckehdv(var10.b(), var6, var5),
                  bkctflqpmnptkckehdv(var10.c(), var6, var5),
                  bkctflqpmnptkckehdv(var10.d(), var6, var5),
                  var8
               )
               .method_75533();
         }
      }

      int var13 = var4 ? benumylyzzmtucdkghr(var1, 0.18F) : 0;

      for (brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx var15 : var7.edges()) {
         class_243 var11 = bkctflqpmnptkckehdv(var15.a(), var6, var5);
         class_243 var12 = bkctflqpmnptkckehdv(var15.b(), var6, var5);
         if (var4) {
            class_12180.method_75546(var11, var12, var13, var3 * 3.0F).method_75533();
         }

         class_12180.method_75546(var11, var12, var1, var3).method_75533();
      }
   }

   private static void bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var0, int var1, int var2, float var3, float var4
   ) {
      class_12179 var5 = var2 >>> 24 > 0 ? class_12179.method_75537(var1, var3, var2) : class_12179.method_75536(var1, var3);

      for (long var9 : var0.positions()) {
         class_238 var11 = com.bulletclient.client.compat.anubis.util.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv(class_2338.method_10092(var9), var4);
         class_12180.method_75541(var11, var5).method_75533();
      }
   }

   private static class_243 bkctflqpmnptkckehdv(class_243 var0, class_243 var1, float var2) {
      return var2 == 1.0F ? var0 : var1.method_1019(var0.method_1020(var1).method_1021(var2));
   }

   private static float bkctflqpmnptkckehdv(double var0) {
      if (var0 <= 64.0) {
         return 1.0F;
      } else {
         float var2 = (float)Math.min(1.0, (var0 - 64.0) / 192.0);
         return 1.0F - 0.55F * var2 * var2;
      }
   }

   public void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.esp.bfxqezogxjgsojjjzvw var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null) {
         class_243 var3 = var2.field_1724.method_5836(1.0F);
         double var4 = (double)var1.bxjhsnyjtpyjapqaewa.bxnuxyapljbjsoudumb() * var1.bxjhsnyjtpyjapqaewa.bxnuxyapljbjsoudumb();

         for (com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bsxubcxqdnuuobulofm var7 : this.bxncoqjatpdqxpxgouc()) {
            int var8;
            if (!(var3.method_1025(var7.center()) > var4) && (var8 = this.bylqppvrivjcegolaag.bssjifcbliuubueddkh(var7.kind())) >>> 24 != 0) {
               batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(var7.center(), var8);
            }
         }
      }
   }

   private static int bkctflqpmnptkckehdv(int var0, float var1) {
      return Math.round(255.0F * Math.max(0.0F, Math.min(1.0F, var1))) << 24 | var0 & 16777215;
   }

   private static int benumylyzzmtucdkghr(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24) * Math.max(0.0F, Math.min(1.0F, var1)));
      return var2 << 24 | var0 & 16777215;
   }

   private static float bkctflqpmnptkckehdv(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private static float benumylyzzmtucdkghr(float var0) {
      float var1 = 1.70158F;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   @Environment(EnvType.CLIENT)
   private record benumylyzzmtucdkghr(Object kind, long bornAt) {
   }

   @Environment(EnvType.CLIENT)
   public interface bfxqezogxjgsojjjzvw {
      int bvgzgwrclrwtmyyzdmz(Object var1);

      int bssjifcbliuubueddkh(Object var1);
   }

   @Environment(EnvType.CLIENT)
   private static final class bgwhwihbukxgcmfkmlw {
      final Long2ObjectOpenHashMap<com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.benumylyzzmtucdkghr> byjelzpbojcrbjcccwc = new Long2ObjectOpenHashMap();
      final Long2ObjectOpenHashMap<LongOpenHashSet> bygcbzhhqfasvdhrspw = new Long2ObjectOpenHashMap();
      final Long2ObjectOpenHashMap<com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> bmmkgxmjvlxlvmqsszn = new Long2ObjectOpenHashMap();
      final Long2ObjectOpenHashMap<LongOpenHashSet> bekojfbgwtaepmklxhk = new Long2ObjectOpenHashMap();
      final LongOpenHashSet bhlnjkjecynkkuuajfo = new LongOpenHashSet();
      final LongOpenHashSet brjmflnnuwtobramjjj = new LongOpenHashSet();
      com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.benumylyzzmtucdkghr biwzzcptwarlwsbpttu;
      List<com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bsxubcxqdnuuobulofm> bsnsgoscledcgljnroo = List.of();
      boolean bpzotoruksazpirqayu;
      long bucoluonrhhcgfjnzzy;
      long bdweqfedteebsuatzjt = -1L;
      int buyqnnfipfccvsmjvwp;
      int btaykxshdwqketntxcm;
      double boywqhgueiwfaisthrc;
      final List<com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> buildzptucejjuytrjl = new ArrayList();
   }

   @Environment(EnvType.CLIENT)
   private record bkctflqpmnptkckehdv(Object kind, long[] positions, class_243 center, long bornAt, brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw mesh, long[] links) {
   }

   @Environment(EnvType.CLIENT)
   public record bsxubcxqdnuuobulofm(Object kind, class_243 center) {
   }

   @Environment(EnvType.CLIENT)
   private record bvvjsfohvxmiundfxqx(List<com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> clusters, class_238 bounds) {
   }
}
