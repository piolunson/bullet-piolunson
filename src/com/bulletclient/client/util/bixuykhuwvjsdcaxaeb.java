package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class bixuykhuwvjsdcaxaeb {
   private static final int bckghrxgvkvqsssobqn = 16;
   private static final int bxpaswqcjipysxssowu = 256;
   private static final long bsbsgpemjwxwsnuwhrq = 2000000000L;
   private bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw bfmsfqjaabqndfovgzl;
   private final ArrayDeque<bixuykhuwvjsdcaxaeb.bkctflqpmnptkckehdv> bcbuahttoyjaohtztdb = new ArrayDeque();
   private final ArrayDeque<bixuykhuwvjsdcaxaeb.bfxqezogxjgsojjjzvw> bwsougtsuomvftkpigz = new ArrayDeque();
   private final ArrayDeque<bixuykhuwvjsdcaxaeb.bsxubcxqdnuuobulofm> bmiaalmivresieuqjal = new ArrayDeque();
   private final Set<bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx> bobcjllnecercnndcpz = new HashSet();

   public synchronized void bkctflqpmnptkckehdv(bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw var1) {
      this.bfmsfqjaabqndfovgzl = var1;
      this.bcbuahttoyjaohtztdb.clear();
      this.bwsougtsuomvftkpigz.clear();
      this.bmiaalmivresieuqjal.clear();
      this.bobcjllnecercnndcpz.clear();
   }

   public synchronized void bkctflqpmnptkckehdv(
      bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw var1, long var2, int var4, List<bixuykhuwvjsdcaxaeb.benumylyzzmtucdkghr> var5, long var6
   ) {
      this.bmmkgxmjvlxlvmqsszn(var6);
      if (this.bfmsfqjaabqndfovgzl != null && this.bfmsfqjaabqndfovgzl.same(var1) && var5.size() <= 256 && var4 >= 0 && var4 <= 1) {
         while (this.bcbuahttoyjaohtztdb.size() >= 16) {
            this.bcbuahttoyjaohtztdb.removeFirst();
         }

         HashSet var8 = new HashSet();

         for (bixuykhuwvjsdcaxaeb.benumylyzzmtucdkghr var10 : var5) {
            var8.add(var10.key);
         }

         this.bcbuahttoyjaohtztdb.addLast(new bixuykhuwvjsdcaxaeb.bkctflqpmnptkckehdv(this.bfmsfqjaabqndfovgzl, var2, var4, var6, Set.copyOf(var8)));
      }
   }

   public synchronized void byrwhmzbjomexggsddl() {
      this.bcbuahttoyjaohtztdb.clear();
   }

   public synchronized void bkctflqpmnptkckehdv(Object var1, long var2, int var4, Object var5, long var6) {
      this.bmmkgxmjvlxlvmqsszn(var6);
      if (var5 != null && this.bfmsfqjaabqndfovgzl != null && this.bfmsfqjaabqndfovgzl.connection() == var1) {
         Iterator var8 = this.bcbuahttoyjaohtztdb.iterator();

         while (var8.hasNext()) {
            bixuykhuwvjsdcaxaeb.bkctflqpmnptkckehdv var9 = (bixuykhuwvjsdcaxaeb.bkctflqpmnptkckehdv)var8.next();
            if (var9.scene.same(this.bfmsfqjaabqndfovgzl) && var9.block == var2 && var9.hand == var4) {
               var8.remove();

               while (this.bwsougtsuomvftkpigz.size() >= 16) {
                  this.bwsougtsuomvftkpigz.removeFirst();
               }

               this.bwsougtsuomvftkpigz.addLast(new bixuykhuwvjsdcaxaeb.bfxqezogxjgsojjjzvw(var9, var5));
               return;
            }
         }
      }
   }

   public synchronized void bkctflqpmnptkckehdv(Object var1, Object var2, long var3) {
      this.bmmkgxmjvlxlvmqsszn(var3);
      if (var2 != null && this.bfmsfqjaabqndfovgzl != null && this.bfmsfqjaabqndfovgzl.connection() == var1) {
         Iterator var5 = this.bwsougtsuomvftkpigz.iterator();

         while (var5.hasNext()) {
            bixuykhuwvjsdcaxaeb.bfxqezogxjgsojjjzvw var6 = (bixuykhuwvjsdcaxaeb.bfxqezogxjgsojjjzvw)var5.next();
            if (var6.packet == var2) {
               var5.remove();

               while (this.bmiaalmivresieuqjal.size() >= 16) {
                  this.bmiaalmivresieuqjal.removeFirst();
               }

               this.bmiaalmivresieuqjal.addLast(new bixuykhuwvjsdcaxaeb.bsxubcxqdnuuobulofm(var6.attempt, var3));
               return;
            }
         }
      }
   }

   public synchronized Set<bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx> bkctflqpmnptkckehdv(
      bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw var1, List<bixuykhuwvjsdcaxaeb.benumylyzzmtucdkghr> var2, int var3, long var4
   ) {
      this.bmmkgxmjvlxlvmqsszn(var4);
      if (this.bfmsfqjaabqndfovgzl != null && this.bfmsfqjaabqndfovgzl.same(var1)) {
         if (var2.size() > 256) {
            this.bcbuahttoyjaohtztdb.clear();
            this.bwsougtsuomvftkpigz.clear();
            this.bmiaalmivresieuqjal.clear();
            this.bobcjllnecercnndcpz.clear();
            return Set.of();
         } else {
            HashSet var6 = new HashSet();

            for (bixuykhuwvjsdcaxaeb.benumylyzzmtucdkghr var8 : var2) {
               var6.add(var8.key);
            }

            this.bobcjllnecercnndcpz.retainAll(var6);
            Iterator var21 = this.bmiaalmivresieuqjal.iterator();

            while (var21.hasNext()) {
               bixuykhuwvjsdcaxaeb.bsxubcxqdnuuobulofm var22 = (bixuykhuwvjsdcaxaeb.bsxubcxqdnuuobulofm)var21.next();
               ArrayList var9 = new ArrayList();
               int var10 = bjjgvjuycdfylyejgkz(var22.bcrdgwckieyrbhmnveg.block);
               int var11 = bcejmfqorgdenoemocy(var22.bcrdgwckieyrbhmnveg.block);
               int var12 = bsmeqzoihnuefmyjogr(var22.bcrdgwckieyrbhmnveg.block);

               for (bixuykhuwvjsdcaxaeb.benumylyzzmtucdkghr var14 : var2) {
                  if (!var22.bcrdgwckieyrbhmnveg.baseline.contains(var14.key)) {
                     double var15 = var14.x - (var10 + 0.5);
                     double var17 = var14.y - (var11 + 0.5);
                     double var19 = var14.z - (var12 + 0.5);
                     if (Double.isFinite(var15)
                        && Double.isFinite(var17)
                        && Double.isFinite(var19)
                        && var15 * var15 + var19 * var19 <= 2.25
                        && Math.abs(var17) <= 1.5) {
                        var9.add(var14.key);
                     }
                  }
               }

               if (var9.size() > 1) {
                  var21.remove();
               } else if (var9.size() == 1) {
                  if (!((bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx)var9.getFirst()).equals(var22.bhslpxkbseemmnfdxlg)) {
                     var22.bhslpxkbseemmnfdxlg = (bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx)var9.getFirst();
                     var22.bsvemobqjweaafoyqfl = var3;
                  } else if (var3 > var22.bsvemobqjweaafoyqfl) {
                     this.bobcjllnecercnndcpz.add((bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx)var9.getFirst());
                     var21.remove();
                  }
               } else {
                  var22.bhslpxkbseemmnfdxlg = null;
                  var22.bsvemobqjweaafoyqfl = Integer.MIN_VALUE;
               }
            }

            return Set.copyOf(this.bobcjllnecercnndcpz);
         }
      } else {
         return Set.of();
      }
   }

   public synchronized Set<bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx> bkctflqpmnptkckehdv(
      bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw var1, Set<bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx> var2
   ) {
      if (this.bfmsfqjaabqndfovgzl != null && this.bfmsfqjaabqndfovgzl.same(var1) && !this.bmiaalmivresieuqjal.isEmpty()) {
         HashSet var3 = new HashSet(var2);

         for (bixuykhuwvjsdcaxaeb.bsxubcxqdnuuobulofm var5 : this.bmiaalmivresieuqjal) {
            if (var5.bhslpxkbseemmnfdxlg != null) {
               var3.add(var5.bhslpxkbseemmnfdxlg);
            }
         }

         return var3;
      } else {
         return var2;
      }
   }

   public synchronized int bhyjbvmdbusyktsroac() {
      return this.bcbuahttoyjaohtztdb.size() + this.bwsougtsuomvftkpigz.size() + this.bmiaalmivresieuqjal.size();
   }

   private void bmmkgxmjvlxlvmqsszn(long var1) {
      this.bcbuahttoyjaohtztdb.removeIf(var2 -> bdyoawrbljahdmcyqqi(var1, var2.nanos));
      this.bwsougtsuomvftkpigz.removeIf(var2 -> bdyoawrbljahdmcyqqi(var1, var2.attempt.nanos));
      this.bmiaalmivresieuqjal.removeIf(var2 -> bdyoawrbljahdmcyqqi(var1, var2.bwjjeorijzdhwxagoyb));
   }

   private static boolean bdyoawrbljahdmcyqqi(long var0, long var2) {
      long var4 = var0 - var2;
      return var4 < 0L || var4 > 2000000000L;
   }

   private static int bjjgvjuycdfylyejgkz(long var0) {
      return (int)(var0 >> 38);
   }

   private static int bcejmfqorgdenoemocy(long var0) {
      return (int)(var0 << 52 >> 52);
   }

   private static int bsmeqzoihnuefmyjogr(long var0) {
      return (int)(var0 << 26 >> 38);
   }

   public record benumylyzzmtucdkghr(bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx key, double x, double y, double z) {
   }

   private record bfxqezogxjgsojjjzvw(bixuykhuwvjsdcaxaeb.bkctflqpmnptkckehdv attempt, Object packet) {
   }

   private record bkctflqpmnptkckehdv(
      bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw scene, long block, int hand, long nanos, Set<bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx> baseline
   ) {
   }

   private static final class bsxubcxqdnuuobulofm {
      final bixuykhuwvjsdcaxaeb.bkctflqpmnptkckehdv bcrdgwckieyrbhmnveg;
      final long bwjjeorijzdhwxagoyb;
      int bsvemobqjweaafoyqfl = Integer.MIN_VALUE;
      bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx bhslpxkbseemmnfdxlg;

      bsxubcxqdnuuobulofm(bixuykhuwvjsdcaxaeb.bkctflqpmnptkckehdv var1, long var2) {
         this.bcrdgwckieyrbhmnveg = var1;
         this.bwjjeorijzdhwxagoyb = var2;
      }
   }

   public record bvvjsfohvxmiundfxqx(int id, UUID uuid) {
   }
}
