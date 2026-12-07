package com.bulletclient.client.util;

import java.time.Duration;
import java.time.Instant;

public final class bmbgtfexqjmlowzobzx {
   private static volatile Object bepxwsuvwmdliczzjkh = new Object();
   private static volatile bmbgtfexqjmlowzobzx.bsxubcxqdnuuobulofm btwjcreuyhrwfxqhgvx;
   private static bmbgtfexqjmlowzobzx.bvvjsfohvxmiundfxqx bijnhocavnwrjbbjzss;

   private bmbgtfexqjmlowzobzx() {
   }

   static bmbgtfexqjmlowzobzx.bfxqezogxjgsojjjzvw bjwsmbgtsvumzxlghis() {
      return new bmbgtfexqjmlowzobzx.bfxqezogxjgsojjjzvw(bepxwsuvwmdliczzjkh, bagcqakzyzyuhkdqlkv.bwwqpvttbiuxascwqzs(), System.nanoTime());
   }

   static bmbgtfexqjmlowzobzx.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bmbgtfexqjmlowzobzx.bfxqezogxjgsojjjzvw var0, String var1, long var2) {
      synchronized (bmbgtfexqjmlowzobzx.class) {
         if (var0 == null || var0.bjgugfjhhjhsybrnqsi != bepxwsuvwmdliczzjkh || var0.bbglrtlipbekfoorinl) {
            return null;
         }

         var0.bbglrtlipbekfoorinl = true;
      }

      bsbkrnouqymfxuvyujk var7 = bsbkrnouqymfxuvyujk.bvaostvfijgvljikbyh(var1);
      return var7 != null && var7.buesjrobizwfydsvhgk > 0L
         ? new bmbgtfexqjmlowzobzx.benumylyzzmtucdkghr(
            var0, var7, var2, bsnsgoscledcgljnroo.benumylyzzmtucdkghr(var7.bhntzilmaklwqoiwlhb, var7.bshfwncbgwbuqkqdycw, var7.bxbxoagtntyyoqvktnp)
         )
         : null;
   }

   static synchronized boolean bkctflqpmnptkckehdv(bmbgtfexqjmlowzobzx.benumylyzzmtucdkghr var0, String var1, long var2) {
      if (var0 != null && !var0.biudceahtxyuucwbphv && var0.brrmewmhqdglvoqdrgz.bjgugfjhhjhsybrnqsi == bepxwsuvwmdliczzjkh) {
         var0.biudceahtxyuucwbphv = true;
         if (var0.bbxhqgyrwqnkwpfnzef && var0.bcvonubxfuyatxjcsxo == var2 && var0.behumluxtvblonnwien.bydrjvpkqjtakpldrhm.equals(var1)) {
            bmbgtfexqjmlowzobzx.bfxqezogxjgsojjjzvw var4 = var0.brrmewmhqdglvoqdrgz;
            bsbkrnouqymfxuvyujk var5 = var0.behumluxtvblonnwien;
            long var6 = System.nanoTime();
            long var8 = var6 - var4.bvvvnfgzwsogmporkug;
            if (var8 < 0L) {
               return false;
            } else {
               Instant var10 = Instant.ofEpochSecond(var5.buesjrobizwfydsvhgk).plusNanos(var8);
               if (bijnhocavnwrjbbjzss != null) {
                  Instant var11 = bijnhocavnwrjbbjzss.serverTime.plusNanos(var6 - bijnhocavnwrjbbjzss.nanoTime);
                  if (var11.isAfter(var10)) {
                     var10 = var11;
                  }
               }

               long var20 = var10.getEpochSecond() + (var10.getNano() == 0 ? 0 : 1);
               String var13 = bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns();
               String var14 = bagcqakzyzyuhkdqlkv.sessionId();
               if (!var5.bkctflqpmnptkckehdv(var2, var13, var14, var4.bpkoxxtnyguezebejzp, var20)) {
                  return false;
               } else {
                  Instant var15 = Instant.ofEpochSecond(var5.btnjsdbyfhklzbboygu() - 1L);
                  long var16 = Duration.between(var10, var15).toNanos();
                  if (var16 <= 0L) {
                     return false;
                  } else {
                     bmbgtfexqjmlowzobzx.bsxubcxqdnuuobulofm var18 = btwjcreuyhrwfxqhgvx;
                     bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv var19 = var18 != null
                           && var18.isLive(var6)
                           && var18.continuity.bkctflqpmnptkckehdv(var2, var5.btpoziypwrjkfmedzft, var13, var14)
                        ? var18.continuity
                        : new bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv(var2, var5.btpoziypwrjkfmedzft, var13, var14);
                     bijnhocavnwrjbbjzss = new bmbgtfexqjmlowzobzx.bvvjsfohvxmiundfxqx(var10, var6);
                     btwjcreuyhrwfxqhgvx = new bmbgtfexqjmlowzobzx.bsxubcxqdnuuobulofm(var6, var16, var19);
                     return true;
                  }
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static boolean benumylyzzmtucdkghr(bmbgtfexqjmlowzobzx.bfxqezogxjgsojjjzvw var0, String var1, long var2) {
      return bkctflqpmnptkckehdv(bkctflqpmnptkckehdv(var0, var1, var2), var1, var2);
   }

   static synchronized void bupjcdexpmkvgzzrtxp() {
      btwjcreuyhrwfxqhgvx = null;
      bepxwsuvwmdliczzjkh = new Object();
   }

   public static boolean blhslmpueihbeyxeqbf() {
      bmbgtfexqjmlowzobzx.bsxubcxqdnuuobulofm var0 = btwjcreuyhrwfxqhgvx;
      return var0 != null && var0.isLive(System.nanoTime());
   }

   public static bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv bxmggqplyvxurqxhhye() {
      bmbgtfexqjmlowzobzx.bsxubcxqdnuuobulofm var0 = btwjcreuyhrwfxqhgvx;
      return var0 != null && var0.isLive(System.nanoTime()) ? var0.continuity : null;
   }

   static final class benumylyzzmtucdkghr {
      private final bmbgtfexqjmlowzobzx.bfxqezogxjgsojjjzvw brrmewmhqdglvoqdrgz;
      private final bsbkrnouqymfxuvyujk behumluxtvblonnwien;
      private final long bcvonubxfuyatxjcsxo;
      private final boolean bbxhqgyrwqnkwpfnzef;
      private boolean biudceahtxyuucwbphv;

      private benumylyzzmtucdkghr(bmbgtfexqjmlowzobzx.bfxqezogxjgsojjjzvw var1, bsbkrnouqymfxuvyujk var2, long var3, boolean var5) {
         this.brrmewmhqdglvoqdrgz = var1;
         this.behumluxtvblonnwien = var2;
         this.bcvonubxfuyatxjcsxo = var3;
         this.bbxhqgyrwqnkwpfnzef = var5;
      }

      boolean boxsdkdrwrgnczklwic() {
         return this.bbxhqgyrwqnkwpfnzef;
      }
   }

   static final class bfxqezogxjgsojjjzvw {
      private final Object bjgugfjhhjhsybrnqsi;
      private final String bpkoxxtnyguezebejzp;
      private final long bvvvnfgzwsogmporkug;
      private boolean bbglrtlipbekfoorinl;

      private bfxqezogxjgsojjjzvw(Object var1, String var2, long var3) {
         this.bjgugfjhhjhsybrnqsi = var1;
         this.bpkoxxtnyguezebejzp = var2;
         this.bvvvnfgzwsogmporkug = var3;
      }

      String nonce() {
         return this.bpkoxxtnyguezebejzp;
      }

      long startedAt() {
         return this.bvvvnfgzwsogmporkug;
      }
   }

   public static final class bkctflqpmnptkckehdv {
      private final long bmeqktfbjscfkrabdsg;
      private final long bsfdazrlnveeebrjiqw;
      private final String bhauuftwgbaxjmmpcjs;
      private final String bvgethyvvjpagyviqpr;

      private bkctflqpmnptkckehdv(long var1, long var3, String var5, String var6) {
         this.bmeqktfbjscfkrabdsg = var1;
         this.bsfdazrlnveeebrjiqw = var3;
         this.bhauuftwgbaxjmmpcjs = var5;
         this.bvgethyvvjpagyviqpr = var6;
      }

      private boolean bkctflqpmnptkckehdv(long var1, long var3, String var5, String var6) {
         return this.bmeqktfbjscfkrabdsg == var1
            && this.bsfdazrlnveeebrjiqw == var3
            && this.bhauuftwgbaxjmmpcjs.equals(var5)
            && this.bvgethyvvjpagyviqpr.equals(var6);
      }

      public boolean bvsrsbxwseagvdixsoh() {
         bmbgtfexqjmlowzobzx.bsxubcxqdnuuobulofm var1 = bmbgtfexqjmlowzobzx.btwjcreuyhrwfxqhgvx;
         return var1 != null && var1.continuity == this && var1.isLive(System.nanoTime());
      }
   }

   private record bsxubcxqdnuuobulofm(long receivedAt, long remainingNanos, bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv continuity) {
      boolean isLive(long var1) {
         long var3 = var1 - this.receivedAt;
         return var3 >= 0L && var3 < this.remainingNanos;
      }
   }

   private record bvvjsfohvxmiundfxqx(Instant serverTime, long nanoTime) {
   }
}
