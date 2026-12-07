package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class bqwldmlztkweodsmmvg {
   public static final int bhcrseqgecutzyvvafx = 256;
   public static final int bntdsmsnkurgjqrsney = 32;
   public static final int byihsmpwisyuucmpwak = 16;
   public static final int brrcfxibeizbbbquesp = 128;
   private final Map<Long, bqwldmlztkweodsmmvg.benumylyzzmtucdkghr> bcdmvhmwvqbbgphyyqi = new HashMap();
   private final ArrayDeque<Long> bvrveiytauxczalsjqm = new ArrayDeque();
   private Object bqvfnbleutdmpguxhqn;
   private Object brtrqdjaojhkiehriqq;
   private Object bssjifcbliuubueddkh;
   private bqwldmlztkweodsmmvg.bfxqezogxjgsojjjzvw bsmhcovqbxwbkwboreq;
   private int bxjhfgfrqcitzdhyfxg;
   private List<Long> byanqragogokwyqpofc = List.of();

   public void bobwzwehhhdsnmvhjhg() {
      this.bcdmvhmwvqbbgphyyqi.clear();
      this.bvrveiytauxczalsjqm.clear();
      this.byanqragogokwyqpofc = List.of();
      this.bsmhcovqbxwbkwboreq = null;
      this.bqvfnbleutdmpguxhqn = this.brtrqdjaojhkiehriqq = this.bssjifcbliuubueddkh = null;
      this.bxjhfgfrqcitzdhyfxg = 0;
   }

   private boolean bkctflqpmnptkckehdv(bqwldmlztkweodsmmvg.bsxubcxqdnuuobulofm var1, int var2) {
      if (var1 != null && var1.world() != null && var1.player() != null && var1.connection() != null) {
         int var3 = bprnrggxkjavxdbroxw(var2, 1, 32);
         if (this.bqvfnbleutdmpguxhqn != var1.world()
            || this.brtrqdjaojhkiehriqq != var1.player()
            || this.bssjifcbliuubueddkh != var1.connection()
            || this.bxjhfgfrqcitzdhyfxg != var3) {
            this.bobwzwehhhdsnmvhjhg();
            this.bqvfnbleutdmpguxhqn = var1.world();
            this.brtrqdjaojhkiehriqq = var1.player();
            this.bssjifcbliuubueddkh = var1.connection();
            this.bxjhfgfrqcitzdhyfxg = var3;
         }

         return true;
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      }
   }

   private void bkctflqpmnptkckehdv(bqwldmlztkweodsmmvg.bsxubcxqdnuuobulofm var1, int var2, int var3, int var4) {
      this.byanqragogokwyqpofc = bkctflqpmnptkckehdv(var1.bagpzunnytrytsxhbjc(), var2, var3, var4);
      HashSet var5 = new HashSet(this.byanqragogokwyqpofc);
      this.bcdmvhmwvqbbgphyyqi.keySet().removeIf(var1x -> !var5.contains(var1x));
      this.bvrveiytauxczalsjqm.removeIf(var1x -> !var5.contains(var1x));
      if (this.bsmhcovqbxwbkwboreq != null && !var5.contains(this.bsmhcovqbxwbkwboreq.buqefwoshvmwklbvnbt)) {
         this.bsmhcovqbxwbkwboreq = null;
      }

      for (long var7 : this.byanqragogokwyqpofc) {
         if (!this.bcdmvhmwvqbbgphyyqi.containsKey(var7)) {
            this.bcdmvhmwvqbbgphyyqi.put(var7, new bqwldmlztkweodsmmvg.benumylyzzmtucdkghr());
            this.bvrveiytauxczalsjqm.addLast(var7);
         }
      }
   }

   public static List<Long> bkctflqpmnptkckehdv(Set<Long> var0, int var1, int var2, int var3) {
      if (var0 != null && !var0.isEmpty()) {
         int var4 = bprnrggxkjavxdbroxw(var3, 2, 32);
         ArrayList var5 = new ArrayList();

         for (int var6 = -var4; var6 <= var4; var6++) {
            for (int var7 = -var4; var7 <= var4; var7++) {
               if (var7 * var7 + var6 * var6 <= var4 * var4) {
                  long var8 = (long)var1 + var7;
                  long var10 = (long)var2 + var6;
                  if (var8 >= -2147483648L && var8 <= 2147483647L && var10 >= -2147483648L && var10 <= 2147483647L) {
                     long var12 = bhchzcpptyvoksmewkr((int)var8, (int)var10);
                     if (var0.contains(var12)) {
                        var5.add(var12);
                     }
                  }
               }
            }
         }

         var5.sort(
            Comparator.comparingLong(var2x -> bgwhwihbukxgcmfkmlw(var2x, var1, var2))
               .thenComparingInt(bqwldmlztkweodsmmvg::buugagngkenshvqmngx)
               .thenComparingInt(bqwldmlztkweodsmmvg::bngkmnybykltjerwmep)
         );
         return List.copyOf(var5);
      } else {
         return List.of();
      }
   }

   public bqwldmlztkweodsmmvg.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      bqwldmlztkweodsmmvg.bsxubcxqdnuuobulofm var1, int var2, int var3, int var4, int var5, int var6, int var7
   ) {
      if (!this.bkctflqpmnptkckehdv(var1, var5)) {
         return new bqwldmlztkweodsmmvg.brtrqdjaojhkiehriqq(0, 0, 0, 0);
      } else {
         this.bkctflqpmnptkckehdv(var1, var2, var3, var4);
         int var8 = bprnrggxkjavxdbroxw(var6, 1, 32768);
         int var9 = bprnrggxkjavxdbroxw(var7, 1, 256);
         int var10 = 0;
         int var11 = 0;
         int var12 = 0;
         int var13 = 0;
         int var14 = Math.min(16, this.bcdmvhmwvqbbgphyyqi.size());

         while (var10 < var14 && var12 < var8 && var11 < var9) {
            bqwldmlztkweodsmmvg.bkctflqpmnptkckehdv var15;
            if (this.bsmhcovqbxwbkwboreq == null) {
               Long var16 = (Long)this.bvrveiytauxczalsjqm.pollFirst();
               if (var16 == null) {
                  break;
               }

               var15 = var1.bblkobqyldmotsdsxjm(var16);
               var10++;
               bqwldmlztkweodsmmvg.benumylyzzmtucdkghr var17 = (bqwldmlztkweodsmmvg.benumylyzzmtucdkghr)this.bcdmvhmwvqbbgphyyqi.get(var16);
               if (var15 == null || var15.identity() == null) {
                  var17.bxaoyblptrvxtjsfski = null;
                  var17.bcvdtwbrvmgijxaqzkn = List.of();
                  this.bvrveiytauxczalsjqm.addLast(var16);
                  continue;
               }

               this.bsmhcovqbxwbkwboreq = new bqwldmlztkweodsmmvg.bfxqezogxjgsojjjzvw(var16, var15);
            } else {
               var10++;
               var15 = var1.bblkobqyldmotsdsxjm(this.bsmhcovqbxwbkwboreq.buqefwoshvmwklbvnbt);
            }

            bqwldmlztkweodsmmvg.benumylyzzmtucdkghr var23 = (bqwldmlztkweodsmmvg.benumylyzzmtucdkghr)this.bcdmvhmwvqbbgphyyqi
               .get(this.bsmhcovqbxwbkwboreq.buqefwoshvmwklbvnbt);
            if (var15 != null && this.bsmhcovqbxwbkwboreq.bkctflqpmnptkckehdv(var15)) {
               if (var23.bxaoyblptrvxtjsfski != var15.identity()) {
                  var23.bxaoyblptrvxtjsfski = var15.identity();
                  var23.bcvdtwbrvmgijxaqzkn = List.of();
               }

               boolean var24 = false;

               while (this.bsmhcovqbxwbkwboreq.bnrmbxvsjmwczxbptgu < this.bsmhcovqbxwbkwboreq.bqpzdqboncadsfqccbz && var12 < var8) {
                  if (!this.bsmhcovqbxwbkwboreq.bcvclpgtrqdiruypztw) {
                     if (var11 >= var9) {
                        break;
                     }

                     var11++;
                     if (!var15.mayContainClusters(this.bsmhcovqbxwbkwboreq.bnrmbxvsjmwczxbptgu)) {
                        this.bsmhcovqbxwbkwboreq.bnrmbxvsjmwczxbptgu++;
                        this.bsmhcovqbxwbkwboreq.bpdhgjadcspqptdzkbq = 0;
                        continue;
                     }

                     this.bsmhcovqbxwbkwboreq.bcvclpgtrqdiruypztw = true;
                  }

                  int var18 = this.bsmhcovqbxwbkwboreq.bpdhgjadcspqptdzkbq++;
                  int var19 = var18 & 15;
                  int var20 = var18 >>> 4 & 15;
                  int var21 = var18 >>> 8;
                  int var22 = this.bsmhcovqbxwbkwboreq.bueecvndbnzdaviuwkd + (this.bsmhcovqbxwbkwboreq.bnrmbxvsjmwczxbptgu << 4) + var21;
                  var12++;
                  if (var22 >= this.bsmhcovqbxwbkwboreq.bueecvndbnzdaviuwkd
                     && var22 < this.bsmhcovqbxwbkwboreq.bajkfqsgaqmhgceofxw
                     && var15.cluster(this.bsmhcovqbxwbkwboreq.bnrmbxvsjmwczxbptgu, var19, var21, var20)) {
                     this.bsmhcovqbxwbkwboreq
                        .bralajaaujvjlpvjtkb
                        .add(new bqwldmlztkweodsmmvg.bgwhwihbukxgcmfkmlw(this.bsmhcovqbxwbkwboreq.bnrmbxvsjmwczxbptgu, var19, var21, var20));
                     if (this.bsmhcovqbxwbkwboreq.bralajaaujvjlpvjtkb.size() >= this.bxjhfgfrqcitzdhyfxg) {
                        var24 = true;
                        break;
                     }
                  }

                  if (this.bsmhcovqbxwbkwboreq.bpdhgjadcspqptdzkbq == 4096) {
                     this.bsmhcovqbxwbkwboreq.bnrmbxvsjmwczxbptgu++;
                     this.bsmhcovqbxwbkwboreq.bpdhgjadcspqptdzkbq = 0;
                     this.bsmhcovqbxwbkwboreq.bcvclpgtrqdiruypztw = false;
                  }
               }

               if (!var24 && this.bsmhcovqbxwbkwboreq.bnrmbxvsjmwczxbptgu < this.bsmhcovqbxwbkwboreq.bqpzdqboncadsfqccbz) {
                  break;
               }

               var23.minY = this.bsmhcovqbxwbkwboreq.bueecvndbnzdaviuwkd;
               var23.maxY = this.bsmhcovqbxwbkwboreq.bajkfqsgaqmhgceofxw;
               var23.bvsdlnpxqzqctvjtoju = this.bsmhcovqbxwbkwboreq.bqpzdqboncadsfqccbz;
               var23.bcvdtwbrvmgijxaqzkn = var24 ? List.copyOf(this.bsmhcovqbxwbkwboreq.bralajaaujvjlpvjtkb) : List.of();
               this.bvrveiytauxczalsjqm.addLast(this.bsmhcovqbxwbkwboreq.buqefwoshvmwklbvnbt);
               this.bsmhcovqbxwbkwboreq = null;
               var13++;
            } else {
               var23.bxaoyblptrvxtjsfski = null;
               var23.bcvdtwbrvmgijxaqzkn = List.of();
               this.bvrveiytauxczalsjqm.addLast(this.bsmhcovqbxwbkwboreq.buqefwoshvmwklbvnbt);
               this.bsmhcovqbxwbkwboreq = null;
            }
         }

         return new bqwldmlztkweodsmmvg.brtrqdjaojhkiehriqq(var10, var11, var12, var13);
      }
   }

   public List<bqwldmlztkweodsmmvg.bvvjsfohvxmiundfxqx> bkctflqpmnptkckehdv(
      bqwldmlztkweodsmmvg.bsxubcxqdnuuobulofm var1, int var2, int var3, int var4, int var5, int var6
   ) {
      if (!this.bkctflqpmnptkckehdv(var1, var5)) {
         return List.of();
      } else {
         this.bkctflqpmnptkckehdv(var1, var2, var3, var4);
         int var7 = bprnrggxkjavxdbroxw(var6, 1, 256);
         ArrayList var8 = new ArrayList();
         int var9 = 0;

         for (long var11 : this.byanqragogokwyqpofc) {
            bqwldmlztkweodsmmvg.benumylyzzmtucdkghr var13 = (bqwldmlztkweodsmmvg.benumylyzzmtucdkghr)this.bcdmvhmwvqbbgphyyqi.get(var11);
            if (var13.bcvdtwbrvmgijxaqzkn.size() >= this.bxjhfgfrqcitzdhyfxg) {
               if (var9++ >= 256) {
                  break;
               }

               bqwldmlztkweodsmmvg.bkctflqpmnptkckehdv var14 = var1.bblkobqyldmotsdsxjm(var11);
               boolean var15 = var14 != null
                  && var14.identity() == var13.bxaoyblptrvxtjsfski
                  && var14.minY() == var13.minY
                  && var14.maxY() == var13.maxY
                  && Math.max(0, Math.min(128, var14.sections())) == var13.bvsdlnpxqzqctvjtoju;
               int var16 = Integer.MAX_VALUE;
               int var17 = Integer.MIN_VALUE;
               if (var15) {
                  for (bqwldmlztkweodsmmvg.bgwhwihbukxgcmfkmlw var19 : var13.bcvdtwbrvmgijxaqzkn) {
                     if (!var14.cluster(var19.section, var19.x, var19.y, var19.z)) {
                        var15 = false;
                        break;
                     }

                     int var20 = var13.minY + (var19.section << 4) + var19.y;
                     var16 = Math.min(var16, var20);
                     var17 = Math.max(var17, var20 + 1);
                  }
               }

               if (!var15) {
                  var13.bcvdtwbrvmgijxaqzkn = List.of();
               } else {
                  var8.add(new bqwldmlztkweodsmmvg.bvvjsfohvxmiundfxqx(var11, var16, var17, var13.bcvdtwbrvmgijxaqzkn.size()));
                  if (var8.size() >= var7) {
                     break;
                  }
               }
            }
         }

         return List.copyOf(var8);
      }
   }

   public int bgbvawwsdhgslakewet() {
      return this.bcdmvhmwvqbbgphyyqi.size();
   }

   public Set<Long> blsrtwvipixayzfsdxk() {
      return Set.copyOf(this.bcdmvhmwvqbbgphyyqi.keySet());
   }

   public boolean bxdnvlatwcublwtoxbg() {
      return this.bsmhcovqbxwbkwboreq != null || !this.bvrveiytauxczalsjqm.isEmpty();
   }

   public static long bhchzcpptyvoksmewkr(int var0, int var1) {
      return (long)var1 << 32 | var0 & 4294967295L;
   }

   public static int buugagngkenshvqmngx(long var0) {
      return (int)var0;
   }

   public static int bngkmnybykltjerwmep(long var0) {
      return (int)(var0 >> 32);
   }

   private static long bgwhwihbukxgcmfkmlw(long var0, int var2, int var3) {
      long var4 = (long)buugagngkenshvqmngx(var0) - var2;
      long var6 = (long)bngkmnybykltjerwmep(var0) - var3;
      return var4 * var4 + var6 * var6;
   }

   private static int bprnrggxkjavxdbroxw(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static final class benumylyzzmtucdkghr {
      Object bxaoyblptrvxtjsfski;
      int minY;
      int maxY;
      int bvsdlnpxqzqctvjtoju;
      List<bqwldmlztkweodsmmvg.bgwhwihbukxgcmfkmlw> bcvdtwbrvmgijxaqzkn = List.of();
   }

   private static final class bfxqezogxjgsojjjzvw {
      final long buqefwoshvmwklbvnbt;
      final Object brgjqjnicmbarpbylpf;
      final int bueecvndbnzdaviuwkd;
      final int bajkfqsgaqmhgceofxw;
      final int bqpzdqboncadsfqccbz;
      final List<bqwldmlztkweodsmmvg.bgwhwihbukxgcmfkmlw> bralajaaujvjlpvjtkb = new ArrayList();
      int bnrmbxvsjmwczxbptgu;
      int bpdhgjadcspqptdzkbq;
      boolean bcvclpgtrqdiruypztw;

      bfxqezogxjgsojjjzvw(long var1, bqwldmlztkweodsmmvg.bkctflqpmnptkckehdv var3) {
         this.buqefwoshvmwklbvnbt = var1;
         this.brgjqjnicmbarpbylpf = var3.identity();
         this.bueecvndbnzdaviuwkd = var3.minY();
         this.bajkfqsgaqmhgceofxw = var3.maxY();
         this.bqpzdqboncadsfqccbz = Math.max(0, Math.min(128, var3.sections()));
      }

      boolean bkctflqpmnptkckehdv(bqwldmlztkweodsmmvg.bkctflqpmnptkckehdv var1) {
         return this.brgjqjnicmbarpbylpf == var1.identity()
            && this.bueecvndbnzdaviuwkd == var1.minY()
            && this.bajkfqsgaqmhgceofxw == var1.maxY()
            && this.bqpzdqboncadsfqccbz == Math.max(0, Math.min(128, var1.sections()));
      }
   }

   public record bgwhwihbukxgcmfkmlw(int section, int x, int y, int z) {
   }

   public interface bkctflqpmnptkckehdv {
      Object identity();

      int minY();

      int maxY();

      int sections();

      boolean mayContainClusters(int var1);

      boolean cluster(int var1, int var2, int var3, int var4);
   }

   public record brtrqdjaojhkiehriqq(int chunkLookups, int paletteChecks, int blockReads, int completedChunks) {
   }

   public interface bsxubcxqdnuuobulofm {
      Object world();

      Object player();

      Object connection();

      Set<Long> bagpzunnytrytsxhbjc();

      bqwldmlztkweodsmmvg.bkctflqpmnptkckehdv bblkobqyldmotsdsxjm(long var1);
   }

   public record bvvjsfohvxmiundfxqx(long key, int minY, int maxY, int witnessedClusters) {
   }
}
