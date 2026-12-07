package com.bulletclient.client.compat.anubis.util.seedscan;

import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1923;
import net.minecraft.class_2338;

@Environment(EnvType.CLIENT)
public final class bvgzgwrclrwtmyyzdmz {
   public static final int bbnwpmemyqficfxgmer = 1;
   public static final int bzjrjullzniqtnqjcgm = 8;
   public static final int bsiuraufwfeptxipayk = 26;
   private final bssjifcbliuubueddkh bsspbyrqvskpdcelmuf;
   private final Long2ObjectOpenHashMap<btktsyzjpevueiiqpxe> brtixwuugpeqffqgnkg = new Long2ObjectOpenHashMap();
   private final Long2ObjectOpenHashMap<bhchzcpptyvoksmewkr> buqmkmrjxvtvxplxuho = new Long2ObjectOpenHashMap();
   private final Long2ObjectOpenHashMap<bfxqezogxjgsojjjzvw> btsfclkazmcucnuqyzp = new Long2ObjectOpenHashMap();
   private final Long2ObjectOpenHashMap<bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr> byekwunxsppelzjdkxy = new Long2ObjectOpenHashMap();
   private final Long2ObjectOpenHashMap<bsxubcxqdnuuobulofm> bfvkyfjjdnjioxrxszp = new Long2ObjectOpenHashMap();
   private final bvvjsfohvxmiundfxqx bwdptldtyczmbilgwuo = new bvvjsfohvxmiundfxqx();
   private final Long2IntOpenHashMap bbcwzvyjxutelopzkys = new Long2IntOpenHashMap();
   private LongOpenHashSet bljwaugilrrbshnzmoe = new LongOpenHashSet();
   private LongOpenHashSet bmwkkjymcxbshmfcyhb = new LongOpenHashSet();
   private final LongOpenHashSet bxabbzlzsxaskzketbv = new LongOpenHashSet();
   private final LongOpenHashSet bcgqldqizlbcpnxcuvv = new LongOpenHashSet();
   private final Long2ObjectOpenHashMap<bdyoawrbljahdmcyqqi> bvyzndvumdiohfaseng = new Long2ObjectOpenHashMap();
   private final LongOpenHashSet bbkkwrfyhaoueroxmzo = new LongOpenHashSet();
   private final LongOpenHashSet bwnlnkfzvtbghbfkgfd = new LongOpenHashSet();
   private final ArrayDeque<bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv> babuhdgxcvstfjenupv = new ArrayDeque();
   private final LongOpenHashSet bqiwvxspncekrhnmzxe = new LongOpenHashSet();
   private final Long2LongOpenHashMap bmpjidsbtaeyknohonl = new Long2LongOpenHashMap();
   private int bxunmztkpjmbjhnbnsv;
   private int bijnusujqtkanclprwi;
   private int bluscouohkwbrviewdl;
   private int bopqwuyperxywhjnrwr;

   public bvgzgwrclrwtmyyzdmz(bssjifcbliuubueddkh var1) {
      this.bsspbyrqvskpdcelmuf = var1;
      this.bbcwzvyjxutelopzkys.defaultReturnValue(-1);
   }

   public void bkctflqpmnptkckehdv(LongCollection var1, int var2, int var3) {
      this.bxunmztkpjmbjhnbnsv = var2;
      this.bijnusujqtkanclprwi = var3;
      LongOpenHashSet var6 = new LongOpenHashSet(var1);
      LongOpenHashSet var7 = new LongOpenHashSet();
      byte var8 = 2;
      LongIterator var9 = var6.iterator();

      while (var9.hasNext()) {
         long var4 = var9.nextLong();
         int var10 = class_1923.method_8325(var4);
         int var11 = class_1923.method_8332(var4);

         for (int var12 = -var8; var12 <= var8; var12++) {
            for (int var13 = -var8; var13 <= var8; var13++) {
               var7.add(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var10 + var12, var11 + var13));
            }
         }
      }

      var9 = var7.iterator();

      while (var9.hasNext()) {
         long var14 = var9.nextLong();
         if (!this.btsfclkazmcucnuqyzp.containsKey(var14)) {
            this.bxabbzlzsxaskzketbv.add(var14);
         }
      }

      this.bljwaugilrrbshnzmoe = var6;
      this.bmwkkjymcxbshmfcyhb = var7;
      this.bcgqldqizlbcpnxcuvv.retainAll(var6);
      this.bvyzndvumdiohfaseng.keySet().retainAll(var6);
      this.bbkkwrfyhaoueroxmzo.retainAll(var6);
      this.bwnlnkfzvtbghbfkgfd.retainAll(var6);
      this.bxabbzlzsxaskzketbv.retainAll(var7);
      this.bkctflqpmnptkckehdv(var7);
   }

   private void bkctflqpmnptkckehdv(LongOpenHashSet var1) {
      LongOpenHashSet var2 = new LongOpenHashSet();
      LongIterator var3 = var1.iterator();

      while (var3.hasNext()) {
         long var4 = var3.nextLong();
         int var6 = class_1923.method_8325(var4);
         int var7 = class_1923.method_8332(var4);

         for (int var8 = -1; var8 <= 1; var8++) {
            for (int var9 = -1; var9 <= 1; var9++) {
               var2.add(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var6 + var8, var7 + var9));
            }
         }
      }

      this.brtixwuugpeqffqgnkg.keySet().retainAll(var2);
      this.buqmkmrjxvtvxplxuho.keySet().retainAll(var2);
      this.bfvkyfjjdnjioxrxszp.keySet().retainAll(var2);
      this.bbcwzvyjxutelopzkys.keySet().retainAll(var2);
      this.btsfclkazmcucnuqyzp.keySet().retainAll(var1);
      this.byekwunxsppelzjdkxy.keySet().retainAll(var1);
      this.bqiwvxspncekrhnmzxe.retainAll(var1);
      this.bmpjidsbtaeyknohonl.keySet().retainAll(var1);
   }

   public void bkctflqpmnptkckehdv(bhchzcpptyvoksmewkr var1) {
      long var4 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1.brgjcundbzchlqrmhhd, var1.bfhbngzmpyblyxhetmu);
      this.buqmkmrjxvtvxplxuho.put(var4, var1);
      this.bbcwzvyjxutelopzkys.remove(var4);
      this.bfvkyfjjdnjioxrxszp.remove(var4);

      for (int var3 = -3; var3 <= 3; var3++) {
         for (int var2 = -3; var2 <= 3; var2++) {
            this.bqiwvxspncekrhnmzxe
               .remove(
                  com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(
                     var1.brgjcundbzchlqrmhhd + var3, var1.bfhbngzmpyblyxhetmu + var2
                  )
               );
         }
      }

      for (int var9 = -1; var9 <= 1; var9++) {
         for (int var8 = -1; var8 <= 1; var8++) {
            long var6 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(
               var1.brgjcundbzchlqrmhhd + var9, var1.bfhbngzmpyblyxhetmu + var8
            );
            if (this.bmwkkjymcxbshmfcyhb.contains(var6)) {
               this.bgwhohbsujpuiemlvcw(var6);
            }
         }
      }
   }

   public boolean bynbjgzgcihkvggelze() {
      if (this.bxabbzlzsxaskzketbv.isEmpty() && this.babuhdgxcvstfjenupv.isEmpty() && this.bbkkwrfyhaoueroxmzo.isEmpty()) {
         LongIterator var1 = this.bljwaugilrrbshnzmoe.iterator();

         while (var1.hasNext()) {
            if (!this.bcgqldqizlbcpnxcuvv.contains(var1.nextLong())) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public int bqphhqtohbryyowmcak() {
      return this.bluscouohkwbrviewdl;
   }

   public int bukivcxuiijvocurgwn() {
      return this.bopqwuyperxywhjnrwr;
   }

   public bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv bujndhomzbyysvfroeu() {
      if (!this.babuhdgxcvstfjenupv.isEmpty()) {
         return (bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv)this.babuhdgxcvstfjenupv.poll();
      } else {
         LongOpenHashSet var3 = new LongOpenHashSet();
         LongIterator var4 = this.bxabbzlzsxaskzketbv.iterator();

         while (var4.hasNext()) {
            long var5 = var4.nextLong();
            if (!this.btsfclkazmcucnuqyzp.containsKey(var5)) {
               var3.add(var5);
            }
         }

         long var20 = this.benumylyzzmtucdkghr(var3.isEmpty() ? this.bxabbzlzsxaskzketbv : var3);
         if (var20 != Long.MIN_VALUE) {
            int var21 = class_1923.method_8325(var20);
            int var22 = class_1923.method_8332(var20);

            for (int var24 = -1; var24 <= 1; var24++) {
               for (int var10 = -1; var10 <= 1; var10++) {
                  long var25 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var21 + var24, var22 + var10);
                  if (!this.brtixwuugpeqffqgnkg.containsKey(var25)) {
                     this.brtixwuugpeqffqgnkg.put(var25, this.bsspbyrqvskpdcelmuf.terrain(var21 + var24, var22 + var10));
                     return null;
                  }
               }
            }

            this.bcbqlqxprgilaoyqcgq(var20);
            return null;
         } else {
            LongOpenHashSet var7 = new LongOpenHashSet();
            LongIterator var8 = this.bljwaugilrrbshnzmoe.iterator();

            while (var8.hasNext()) {
               long var1 = var8.nextLong();
               if (!this.bcgqldqizlbcpnxcuvv.contains(var1)) {
                  var7.add(var1);
               }
            }

            while (!var7.isEmpty()) {
               long var9 = this.benumylyzzmtucdkghr(var7);
               var7.remove(var9);
               if (this.bpskbznkvmhcbkdfnsl(var9)) {
                  int var11 = class_1923.method_8325(var9);
                  int var12 = class_1923.method_8332(var9);
                  bfxqezogxjgsojjjzvw[] var13 = new bfxqezogxjgsojjjzvw[9];

                  for (int var14 = -1; var14 <= 1; var14++) {
                     for (int var15 = -1; var15 <= 1; var15++) {
                        var13[(var14 + 1) * 3 + var15 + 1] = (bfxqezogxjgsojjjzvw)this.btsfclkazmcucnuqyzp
                           .get(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var11 + var14, var12 + var15));
                     }
                  }

                  bdyoawrbljahdmcyqqi var26 = bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(
                     (btktsyzjpevueiiqpxe)this.brtixwuugpeqffqgnkg.get(var9), var13, this.bwdptldtyczmbilgwuo
                  );
                  this.bcgqldqizlbcpnxcuvv.add(var9);
                  this.bvyzndvumdiohfaseng.put(var9, var26);

                  for (int var27 = -2; var27 <= 2; var27++) {
                     for (int var16 = -2; var16 <= 2; var16++) {
                        long var17 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var11 + var27, var12 + var16);
                        if (this.bljwaugilrrbshnzmoe.contains(var17)) {
                           this.bbkkwrfyhaoueroxmzo.add(var17);
                        }
                     }
                  }

                  return null;
               }
            }

            LongOpenHashSet var23 = new LongOpenHashSet(this.bbkkwrfyhaoueroxmzo);

            while (!var23.isEmpty()) {
               long var19 = this.benumylyzzmtucdkghr(var23);
               var23.remove(var19);
               if (this.bebkbgiicfwcoxzhjvh(var19)) {
                  this.bbkkwrfyhaoueroxmzo.remove(var19);
                  this.bwnlnkfzvtbghbfkgfd.add(var19);
                  return new bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(
                     var19,
                     List.copyOf(
                        com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(
                           class_1923.method_8325(var19),
                           class_1923.method_8332(var19),
                           (var1x, var2) -> (bdyoawrbljahdmcyqqi)this.bvyzndvumdiohfaseng
                              .get(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1x, var2))
                        )
                     )
                  );
               }
            }

            return null;
         }
      }
   }

   private boolean bebkbgiicfwcoxzhjvh(long var1) {
      if (!this.bvyzndvumdiohfaseng.containsKey(var1)) {
         return false;
      } else {
         int var3 = class_1923.method_8325(var1);
         int var4 = class_1923.method_8332(var1);

         for (int var5 = -1; var5 <= 1; var5++) {
            for (int var6 = -1; var6 <= 1; var6++) {
               long var7 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3 + var5, var4 + var6);
               if (this.bljwaugilrrbshnzmoe.contains(var7) && !this.bvyzndvumdiohfaseng.containsKey(var7)) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private void bkqwgsrictoqtiazwbn(long var1) {
      if (this.bcgqldqizlbcpnxcuvv.remove(var1)) {
         this.bvyzndvumdiohfaseng.remove(var1);
         int var3 = class_1923.method_8325(var1);
         int var4 = class_1923.method_8332(var1);

         for (int var5 = -2; var5 <= 2; var5++) {
            for (int var6 = -2; var6 <= 2; var6++) {
               long var7 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3 + var5, var4 + var6);
               if (this.bwnlnkfzvtbghbfkgfd.remove(var7)) {
                  this.babuhdgxcvstfjenupv.add(new bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(var7, null));
               }

               if (this.bljwaugilrrbshnzmoe.contains(var7)) {
                  this.bbkkwrfyhaoueroxmzo.add(var7);
               }
            }
         }
      }
   }

   private boolean bpskbznkvmhcbkdfnsl(long var1) {
      int var5 = class_1923.method_8325(var1);
      int var6 = class_1923.method_8332(var1);

      for (int var4 = -1; var4 <= 1; var4++) {
         for (int var3 = -1; var3 <= 1; var3++) {
            if (!this.btsfclkazmcucnuqyzp
               .containsKey(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var5 + var4, var6 + var3))) {
               return false;
            }
         }
      }

      if (!this.brtixwuugpeqffqgnkg.containsKey(var1)) {
         return false;
      } else {
         for (int var8 = -3; var8 <= 3; var8++) {
            for (int var7 = -3; var7 <= 3; var7++) {
               if (this.bxabbzlzsxaskzketbv
                  .contains(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var5 + var8, var6 + var7))) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private void bgwhohbsujpuiemlvcw(long var1) {
      if (this.bmwkkjymcxbshmfcyhb.contains(var1)) {
         this.bxabbzlzsxaskzketbv.add(var1);
         int var3 = class_1923.method_8325(var1);
         int var4 = class_1923.method_8332(var1);

         for (int var5 = -1; var5 <= 1; var5++) {
            for (int var6 = -1; var6 <= 1; var6++) {
               this.bkqwgsrictoqtiazwbn(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3 + var5, var4 + var6));
            }
         }
      }
   }

   private void bcbqlqxprgilaoyqcgq(long var1) {
      int var3 = class_1923.method_8325(var1);
      int var4 = class_1923.method_8332(var1);
      bfxqezogxjgsojjjzvw var5 = bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv(this.bsspbyrqvskpdcelmuf, var3, var4, this.bobwzwehhhdsnmvhjhg(var3, var4));
      this.bxabbzlzsxaskzketbv.remove(var1);
      bfxqezogxjgsojjjzvw var6 = var5.bkctflqpmnptkckehdv(-16, 63, true);
      bfxqezogxjgsojjjzvw var7 = (bfxqezogxjgsojjjzvw)this.btsfclkazmcucnuqyzp.put(var1, var6);

      for (int var8 = -1; var8 <= 1; var8++) {
         for (int var9 = -1; var9 <= 1; var9++) {
            this.bkqwgsrictoqtiazwbn(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3 + var8, var4 + var9));
         }
      }

      bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr var24 = (bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr)this.byekwunxsppelzjdkxy
         .computeIfAbsent(var1, var2 -> new bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr(var3, var4));
      if (var24.benumylyzzmtucdkghr(var5)) {
         for (int var25 = -2; var25 <= 2; var25++) {
            for (int var10 = -2; var10 <= 2; var10++) {
               if (var25 != 0 || var10 != 0) {
                  this.bgwhohbsujpuiemlvcw(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3 + var25, var4 + var10));
               }
            }
         }
      }

      long var26 = bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var6);
      boolean var11 = var7 == null || this.bmpjidsbtaeyknohonl.get(var1) != var26 || !this.bqiwvxspncekrhnmzxe.contains(var1);
      this.bmpjidsbtaeyknohonl.put(var1, var26);
      ArrayList var12 = new ArrayList();

      for (int var13 = -2; var13 <= 2; var13++) {
         for (int var14 = -2; var14 <= 2; var14++) {
            long var15 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3 + var13, var4 + var14);
            bfxqezogxjgsojjjzvw var17 = (bfxqezogxjgsojjjzvw)this.btsfclkazmcucnuqyzp.get(var15);
            if (var17 != null && this.bwhkeubfxxvlrrnioru(var15) && (var11 || !this.bqiwvxspncekrhnmzxe.contains(var15))) {
               var12.addAll(this.bwdptldtyczmbilgwuo.bkctflqpmnptkckehdv(var17, this.btsfclkazmcucnuqyzp, this::bgqurtxjxahwllrsdlj, this::bupjcdexpmkvgzzrtxp));
               this.bqiwvxspncekrhnmzxe.add(var15);
            }
         }
      }

      Iterator var27 = var12.iterator();

      while (var27.hasNext()) {
         for (long var18 : (long[])var27.next()) {
            int var20 = class_1923.method_8325(var18);
            int var21 = class_1923.method_8332(var18);

            for (int var22 = -2; var22 <= 2; var22++) {
               for (int var23 = -2; var23 <= 2; var23++) {
                  this.bgwhohbsujpuiemlvcw(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var20 + var22, var21 + var23));
               }
            }
         }
      }
   }

   private boolean bwhkeubfxxvlrrnioru(long var1) {
      int var3 = class_1923.method_8325(var1);
      int var4 = class_1923.method_8332(var1);

      for (int var5 = -2; var5 <= 2; var5++) {
         for (int var6 = -2; var6 <= 2; var6++) {
            long var7 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3 + var5, var4 + var6);
            if (this.bmwkkjymcxbshmfcyhb.contains(var7) && !this.btsfclkazmcucnuqyzp.containsKey(var7)) {
               return false;
            }
         }
      }

      return true;
   }

   private btktsyzjpevueiiqpxe bgqurtxjxahwllrsdlj(int var1, int var2) {
      return (btktsyzjpevueiiqpxe)this.brtixwuugpeqffqgnkg.get(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1, var2));
   }

   private byte bupjcdexpmkvgzzrtxp(int var1, int var2, int var3) {
      bhchzcpptyvoksmewkr var4 = (bhchzcpptyvoksmewkr)this.buqmkmrjxvtvxplxuho
         .get(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1 >> 4, var3 >> 4));
      return var4 == null ? 15 : var4.kind(var1, var2, var3);
   }

   private int bkctflqpmnptkckehdv(long var1, btktsyzjpevueiiqpxe var3, bhchzcpptyvoksmewkr var4) {
      int var5 = this.bbcwzvyjxutelopzkys.get(var1);
      if (var5 != -1) {
         return var5;
      } else {
         int var6 = 0;
         int var7 = 0;
         int var8 = class_1923.method_8325(var1);
         int var9 = class_1923.method_8332(var1);

         for (int var10 = 0; var10 < 16; var10++) {
            for (int var11 = 0; var11 < 16; var11++) {
               int var12 = (var8 << 4) + var11;
               int var13 = (var9 << 4) + var10;
               int var14 = var4.bzujzkwqutjsgvveokp(var12, var13);
               if (var14 != Integer.MIN_VALUE) {
                  var7++;
                  if (Math.abs(var14 - var3.brdmrfeixepxqautxdi(var12, var13)) > 2) {
                     var6++;
                  }
               }
            }
         }

         int var15 = var7 >= 64 && var6 * 256 > 26 * var7 ? 8 : 0;
         this.bbcwzvyjxutelopzkys.put(var1, var15);
         if (var7 >= 64) {
            this.bluscouohkwbrviewdl++;
            if (var15 == 8) {
               this.bopqwuyperxywhjnrwr++;
            }
         }

         return var15;
      }
   }

   private bsxubcxqdnuuobulofm bxncoqjatpdqxpxgouc(int var1, int var2) {
      long var4 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1, var2);
      bsxubcxqdnuuobulofm var6 = (bsxubcxqdnuuobulofm)this.bfvkyfjjdnjioxrxszp.get(var4);
      if (var6 != null) {
         return var6;
      } else {
         btktsyzjpevueiiqpxe var7 = (btktsyzjpevueiiqpxe)this.brtixwuugpeqffqgnkg.get(var4);
         bhchzcpptyvoksmewkr var3 = (bhchzcpptyvoksmewkr)this.buqmkmrjxvtvxplxuho.get(var4);
         var6 = bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
            var7, var3, var3 == null ? 0 : this.bkctflqpmnptkckehdv(var4, var7, var3), this.bsspbyrqvskpdcelmuf.bowcxqfcmiqxuqqpbbc(var1, var2)
         );
         this.bfvkyfjjdnjioxrxszp.put(var4, var6);
         return var6;
      }
   }

   private bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr bobwzwehhhdsnmvhjhg(int var1, int var2) {
      final long var3 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1, var2);
      return new bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr() {
         @Override
         public btktsyzjpevueiiqpxe terrain(int var1, int var2x) {
            return (btktsyzjpevueiiqpxe)bvgzgwrclrwtmyyzdmz.this.brtixwuugpeqffqgnkg
               .get(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1, var2x));
         }

         @Override
         public bsxubcxqdnuuobulofm bxncoqjatpdqxpxgouc(int var1, int var2x) {
            return bvgzgwrclrwtmyyzdmz.this.bxncoqjatpdqxpxgouc(var1, var2x);
         }

         @Override
         public boolean bhchzcpptyvoksmewkr(int var1, int var2x, int var3x) {
            int var4 = var1 >> 4;
            int var5 = var3x >> 4;

            for (int var6 = -1; var6 <= 1; var6++) {
               for (int var7 = -1; var7 <= 1; var7++) {
                  long var8 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var4 + var6, var5 + var7);
                  if (var8 != var3 && !bvgzgwrclrwtmyyzdmz.this.bwdptldtyczmbilgwuo.bvgzgwrclrwtmyyzdmz(var8, var3)) {
                     if (!bvgzgwrclrwtmyyzdmz.this.bmwkkjymcxbshmfcyhb.contains(var8)) {
                        return true;
                     }

                     bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr var10 = (bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr)bvgzgwrclrwtmyyzdmz.this.byekwunxsppelzjdkxy
                        .get(var8);
                     if (var10 != null && var10.bxdqzobyltkxlokvcvp(var1, var2x, var3x)) {
                        return true;
                     }
                  }
               }
            }

            return false;
         }

         @Override
         public byte btktsyzjpevueiiqpxe(int var1, int var2x, int var3x) {
            return bvgzgwrclrwtmyyzdmz.this.bupjcdexpmkvgzzrtxp(var1, var2x, var3x);
         }

         @Override
         public boolean btewvctgzwuxdhjclwb(int var1, int var2x, int var3x) {
            int var4 = var1 >> 4;
            int var5 = var3x >> 4;

            for (int var6 = -1; var6 <= 1; var6++) {
               for (int var7 = -1; var7 <= 1; var7++) {
                  bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr var8 = (bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr)bvgzgwrclrwtmyyzdmz.this.byekwunxsppelzjdkxy
                     .get(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var4 + var6, var5 + var7));
                  if (var8 != null && var8.bduerghvnfxovuowvek(var1, var2x, var3x)) {
                     return true;
                  }
               }
            }

            return false;
         }
      };
   }

   private long benumylyzzmtucdkghr(LongOpenHashSet var1) {
      long var2 = Long.MIN_VALUE;
      int var4 = Integer.MAX_VALUE;
      LongIterator var5 = var1.iterator();

      while (var5.hasNext()) {
         long var6 = var5.nextLong();
         int var8 = Math.max(
            Math.abs(class_1923.method_8325(var6) - this.bxunmztkpjmbjhnbnsv), Math.abs(class_1923.method_8332(var6) - this.bijnusujqtkanclprwi)
         );
         if (var8 < var4) {
            var4 = var8;
            var2 = var6;
         }
      }

      return var2;
   }

   @Environment(EnvType.CLIENT)
   static final class benumylyzzmtucdkghr {
      static final int bcrummrdciejgqtwyzp = 200;
      private final int bnszghbmiubopoewffo;
      private final int bhjlmvkugcuokviubql;
      private int[] bbyehgruiinagqbsylj = new int[0];
      private int[] bwrzdreadtajgjlxwlo = new int[0];
      private final List<bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr> bvrufdyoxqmgnmxlyam = new ArrayList();

      benumylyzzmtucdkghr(int var1, int var2) {
         this.bnszghbmiubopoewffo = var1 - 1 << 4;
         this.bhjlmvkugcuokviubql = var2 - 1 << 4;
      }

      private int bxncoqjatpdqxpxgouc(int var1, int var2, int var3) {
         int var4 = var1 - this.bnszghbmiubopoewffo;
         int var5 = var3 - this.bhjlmvkugcuokviubql;
         return var4 >= 0 && var4 < 48 && var5 >= 0 && var5 < 48 && var2 >= -64 && var2 <= 200 ? ((var2 - -64) * 48 + var5) * 48 + var4 : -1;
      }

      boolean benumylyzzmtucdkghr(bfxqezogxjgsojjjzvw var1) {
         IntOpenHashSet var2 = new IntOpenHashSet();
         IntOpenHashSet var3 = new IntOpenHashSet();

         for (int var4 = 0; var4 < var1.size(); var4++) {
            long var5 = var1.bpskbznkvmhcbkdfnsl(var4);
            int var7 = this.bxncoqjatpdqxpxgouc(class_2338.method_10061(var5), class_2338.method_10071(var5), class_2338.method_10083(var5));
            if (var7 >= 0) {
               for (int var8 = 0; var8 < var1.bkqwgsrictoqtiazwbn(var4); var8++) {
                  byte var9 = bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var1.bhxqotgssmnhsolyerz(var4, var8));
                  if (!btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var9)) {
                     if (Arrays.binarySearch(this.bbyehgruiinagqbsylj, var7) < 0) {
                        var2.add(var7);
                     }

                     if (var9 == 11 && Arrays.binarySearch(this.bwrzdreadtajgjlxwlo, var7) < 0) {
                        var3.add(var7);
                     }
                  }
               }
            }
         }

         boolean var10 = !var2.isEmpty() || !var3.isEmpty();
         this.bbyehgruiinagqbsylj = bkctflqpmnptkckehdv(this.bbyehgruiinagqbsylj, var2);
         this.bwrzdreadtajgjlxwlo = bkctflqpmnptkckehdv(this.bwrzdreadtajgjlxwlo, var3);

         for (bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var6 : var1.bjqqeimdrhocnvjgysu()) {
            if (!btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var6.kind()) && !this.bvrufdyoxqmgnmxlyam.contains(var6)) {
               this.bvrufdyoxqmgnmxlyam.add(var6);
               var10 = true;
            }
         }

         return var10;
      }

      private static int[] bkctflqpmnptkckehdv(int[] var0, IntOpenHashSet var1) {
         if (var1.isEmpty()) {
            return var0;
         } else {
            int[] var2 = Arrays.copyOf(var0, var0.length + var1.size());
            int var3 = var0.length;
            IntIterator var4 = var1.iterator();

            while (var4.hasNext()) {
               var2[var3++] = var4.nextInt();
            }

            Arrays.sort(var2);
            return var2;
         }
      }

      boolean bxdqzobyltkxlokvcvp(int var1, int var2, int var3) {
         int var4 = this.bxncoqjatpdqxpxgouc(var1, var2, var3);
         if (var4 >= 0 && Arrays.binarySearch(this.bbyehgruiinagqbsylj, var4) >= 0) {
            return true;
         } else {
            for (bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var6 : this.bvrufdyoxqmgnmxlyam) {
               if (var6.contains(var1, var2, var3)) {
                  return true;
               }
            }

            return false;
         }
      }

      boolean bduerghvnfxovuowvek(int var1, int var2, int var3) {
         int var4 = this.bxncoqjatpdqxpxgouc(var1, var2, var3);
         if (var4 >= 0 && Arrays.binarySearch(this.bwrzdreadtajgjlxwlo, var4) >= 0) {
            return true;
         } else {
            for (bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var6 : this.bvrufdyoxqmgnmxlyam) {
               if (var6.kind() == 11 && var6.contains(var1, var2, var3)) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   @Environment(EnvType.CLIENT)
   public record bkctflqpmnptkckehdv(long chunk, List<com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw> clusters) {
   }
}
