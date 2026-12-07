package com.bulletclient.client.util;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public final class bsjkwhcsboophojdsub {
   public static final int buixfzuwxzocnslxrxl = 4;
   public static final int bevxsosmitttagvkfqr = 256;
   public static final int bcizcisgiltxielnyxf = 128;
   public static final double bonurjhiyyjgsjssxaj = 0.5;
   public static final double bpirkwqfqexlmhmolxw = 0.35;
   private static final double bdjwyeshcwfotfqdtwm = 0.2;
   private static final double bukikgzazzjyqmwtdgl = 0.06;
   private static final double btltahztfknmdmwezhq = 0.04;
   private static final bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz bzadpnbzbqrnqcdvpwr = new bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz(0.0, 0.0, 0.0);
   private final LinkedHashMap<Long, bsjkwhcsboophojdsub.bkctflqpmnptkckehdv> bkximpdoifiqzvincad = new LinkedHashMap();
   private final LinkedHashMap<bsjkwhcsboophojdsub.bfxqezogxjgsojjjzvw, bsjkwhcsboophojdsub.bvvjsfohvxmiundfxqx> bcbrmygesxsavlavjjp = new LinkedHashMap(
      16, 0.75F, true
   );
   private long bxagadsvrhnbemsipju;
   private long biveqctkoiwddjeydqz;
   private long baqiiytzawlfpixfzqp;
   private long baijxkolmkndptyxldh;
   private long bdvehcngtckyinnfkez;
   private long bsiujgvgfpoatfnnuuc;
   private long blecgznbkmaybnkpdvm;
   private long bijdztvxydvsqctpack;

   public synchronized long birqkdxmdcrmeumeazn() {
      long var1 = ++this.bxagadsvrhnbemsipju;
      this.bkximpdoifiqzvincad.put(var1, new bsjkwhcsboophojdsub.bkctflqpmnptkckehdv());

      while (this.bkximpdoifiqzvincad.size() > 256) {
         Iterator var3 = this.bkximpdoifiqzvincad.entrySet().iterator();
         bsjkwhcsboophojdsub.bkctflqpmnptkckehdv var4 = (bsjkwhcsboophojdsub.bkctflqpmnptkckehdv)((Entry)var3.next()).getValue();
         if (var4.btllygiynfbdfvxqwqc && !var4.bjxlljggnzhgawblydx) {
            this.blecgznbkmaybnkpdvm++;
         }

         var3.remove();
      }

      return var1;
   }

   public synchronized boolean bhchzcpptyvoksmewkr(long var1, boolean var3) {
      bsjkwhcsboophojdsub.bkctflqpmnptkckehdv var4 = (bsjkwhcsboophojdsub.bkctflqpmnptkckehdv)this.bkximpdoifiqzvincad.get(var1);
      if (var4 != null && !var4.bjxlljggnzhgawblydx) {
         var4.bjxlljggnzhgawblydx = true;
         if (var4.btllygiynfbdfvxqwqc) {
            this.blecgznbkmaybnkpdvm++;
         } else {
            this.baqiiytzawlfpixfzqp++;
            if (var3) {
               this.baijxkolmkndptyxldh++;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(long var1, bsjkwhcsboophojdsub.benumylyzzmtucdkghr var3) {
      bsjkwhcsboophojdsub.bkctflqpmnptkckehdv var4 = (bsjkwhcsboophojdsub.bkctflqpmnptkckehdv)this.bkximpdoifiqzvincad.get(var1);
      if (var4 != null && !var4.bjxlljggnzhgawblydx && !var4.btllygiynfbdfvxqwqc && bkctflqpmnptkckehdv(var3)) {
         var4.btllygiynfbdfvxqwqc = true;
         var4.bayctagptgahrrddfdb = var3;
         this.biveqctkoiwddjeydqz++;
         return true;
      } else {
         return false;
      }
   }

   public synchronized bsjkwhcsboophojdsub.bqvfnbleutdmpguxhqn bkctflqpmnptkckehdv(bsjkwhcsboophojdsub.bsxubcxqdnuuobulofm var1) {
      if (var1 == null) {
         return balwrixlgbbrjfkglna("Missing observation");
      } else {
         bsjkwhcsboophojdsub.bkctflqpmnptkckehdv var2 = (bsjkwhcsboophojdsub.bkctflqpmnptkckehdv)this.bkximpdoifiqzvincad.get(var1.shotId);
         if (var2 != null && var2.btllygiynfbdfvxqwqc && !var2.bjxlljggnzhgawblydx) {
            var2.bjxlljggnzhgawblydx = true;
            boolean var3 = var1.ownedProjectile
               && var1.sameContext
               && var1.completeTrack
               && var1.observedSegments >= 2
               && var1.receivedTargetSamples >= 2
               && var2.bayctagptgahrrddfdb.equals(var1.features);
            bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw var4 = var3 && var1.outcome != null ? var1.outcome : bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN;
            if (var4 == bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.OBSERVED_CONTACT) {
               this.bdvehcngtckyinnfkez++;
            } else if (var4 == bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.OBSERVED_MISS) {
               this.bsiujgvgfpoatfnnuuc++;
            } else {
               this.blecgznbkmaybnkpdvm++;
            }

            if (var4 == bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN) {
               return balwrixlgbbrjfkglna("Outcome has insufficient linked evidence");
            } else if (Double.isFinite(var1.comparedTicks)
               && !(var1.comparedTicks < 2.0)
               && !(var1.comparedTicks > 40.0)
               && bfxqezogxjgsojjjzvw(var1.basePrediction)
               && bfxqezogxjgsojjjzvw(var1.observedTarget)) {
               bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var5 = benumylyzzmtucdkghr(var1.observedTarget, var1.basePrediction);
               if (bfxqezogxjgsojjjzvw(var5) && !(Math.hypot(var5.x, var5.z) > 2.0) && !(Math.abs(var5.y) > 1.5)) {
                  bsjkwhcsboophojdsub.bfxqezogxjgsojjjzvw var6 = benumylyzzmtucdkghr(var2.bayctagptgahrrddfdb);
                  bsjkwhcsboophojdsub.bvvjsfohvxmiundfxqx var7 = (bsjkwhcsboophojdsub.bvvjsfohvxmiundfxqx)this.bcbrmygesxsavlavjjp
                     .computeIfAbsent(var6, var0 -> new bsjkwhcsboophojdsub.bvvjsfohvxmiundfxqx());

                  while (this.bcbrmygesxsavlavjjp.size() > 128) {
                     this.bcbrmygesxsavlavjjp.remove(this.bcbrmygesxsavlavjjp.keySet().iterator().next());
                  }

                  var7.bgwhwihbukxgcmfkmlw(bkctflqpmnptkckehdv(bkctflqpmnptkckehdv(var5, 1.0 / var1.comparedTicks), 0.06, 0.04));
                  this.bijdztvxydvsqctpack++;
                  return new bsjkwhcsboophojdsub.bqvfnbleutdmpguxhqn(
                     var4,
                     true,
                     var7.active(),
                     var7.samples,
                     var7.bhdnzfogeqlxauqdrws,
                     var7.active() ? "Bounded prediction correction updated" : "Collecting consistent prediction samples"
                  );
               } else {
                  return new bsjkwhcsboophojdsub.bqvfnbleutdmpguxhqn(var4, false, false, 0, bzadpnbzbqrnqcdvpwr, "Prediction comparison is an outlier");
               }
            } else {
               return new bsjkwhcsboophojdsub.bqvfnbleutdmpguxhqn(var4, false, false, 0, bzadpnbzbqrnqcdvpwr, "Prediction comparison is unavailable");
            }
         } else {
            return balwrixlgbbrjfkglna("Unmatched or repeated result");
         }
      }
   }

   public synchronized bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(bsjkwhcsboophojdsub.benumylyzzmtucdkghr var1, double var2) {
      if (bkctflqpmnptkckehdv(var1) && Double.isFinite(var2) && !(var2 < 0.0) && !(var2 > 40.0)) {
         bsjkwhcsboophojdsub.bvvjsfohvxmiundfxqx var4 = (bsjkwhcsboophojdsub.bvvjsfohvxmiundfxqx)this.bcbrmygesxsavlavjjp.get(benumylyzzmtucdkghr(var1));
         return var4 != null && var4.active() ? bkctflqpmnptkckehdv(bkctflqpmnptkckehdv(var4.bhdnzfogeqlxauqdrws, var2), 0.5, 0.35) : bzadpnbzbqrnqcdvpwr;
      } else {
         return bzadpnbzbqrnqcdvpwr;
      }
   }

   public synchronized void bfmtwyfyiykalzmsxfp() {
      for (bsjkwhcsboophojdsub.bkctflqpmnptkckehdv var2 : this.bkximpdoifiqzvincad.values()) {
         if (var2.btllygiynfbdfvxqwqc && !var2.bjxlljggnzhgawblydx) {
            this.blecgznbkmaybnkpdvm++;
         }
      }

      this.bkximpdoifiqzvincad.clear();
      this.bcbrmygesxsavlavjjp.clear();
   }

   public synchronized bsjkwhcsboophojdsub.brtrqdjaojhkiehriqq bhzytqqjwqhbryjrurl() {
      int var1 = 0;

      for (bsjkwhcsboophojdsub.bkctflqpmnptkckehdv var3 : this.bkximpdoifiqzvincad.values()) {
         if (var3.btllygiynfbdfvxqwqc && !var3.bjxlljggnzhgawblydx) {
            var1++;
         }
      }

      return new bsjkwhcsboophojdsub.brtrqdjaojhkiehriqq(
         this.bxagadsvrhnbemsipju,
         this.biveqctkoiwddjeydqz,
         this.baqiiytzawlfpixfzqp,
         this.baijxkolmkndptyxldh,
         this.bdvehcngtckyinnfkez,
         this.bsiujgvgfpoatfnnuuc,
         this.blecgznbkmaybnkpdvm,
         this.bijdztvxydvsqctpack,
         var1,
         this.bcbrmygesxsavlavjjp.size()
      );
   }

   private static bsjkwhcsboophojdsub.bqvfnbleutdmpguxhqn balwrixlgbbrjfkglna(String var0) {
      return new bsjkwhcsboophojdsub.bqvfnbleutdmpguxhqn(bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN, false, false, 0, bzadpnbzbqrnqcdvpwr, var0);
   }

   private static boolean bkctflqpmnptkckehdv(bsjkwhcsboophojdsub.benumylyzzmtucdkghr var0) {
      return var0 != null
         && var0.targetId != null
         && !var0.targetId.isBlank()
         && var0.targetId.length() <= 80
         && bfxqezogxjgsojjjzvw(var0.ownVelocity)
         && bfxqezogxjgsojjjzvw(var0.opponentVelocity)
         && bsxubcxqdnuuobulofm(var0.ownVelocity) <= 16.0
         && bsxubcxqdnuuobulofm(var0.opponentVelocity) <= 16.0;
   }

   private static boolean bfxqezogxjgsojjjzvw(bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var0) {
      return var0 != null && Double.isFinite(var0.x) && Double.isFinite(var0.y) && Double.isFinite(var0.z);
   }

   private static bsjkwhcsboophojdsub.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(bsjkwhcsboophojdsub.benumylyzzmtucdkghr var0) {
      return new bsjkwhcsboophojdsub.bfxqezogxjgsojjjzvw(
         var0.targetId,
         bppcmjrmxvophcgjrur(Math.hypot(var0.ownVelocity.x, var0.ownVelocity.z)),
         bvvjsfohvxmiundfxqx(var0.ownVelocity),
         bghnyqmsipbfbcztnyh(var0.ownVelocity.y),
         bppcmjrmxvophcgjrur(Math.hypot(var0.opponentVelocity.x, var0.opponentVelocity.z)),
         bvvjsfohvxmiundfxqx(var0.opponentVelocity),
         bghnyqmsipbfbcztnyh(var0.opponentVelocity.y)
      );
   }

   private static int bppcmjrmxvophcgjrur(double var0) {
      return var0 <= 0.08 ? 0 : (var0 <= 0.4 ? 1 : 2);
   }

   private static int bghnyqmsipbfbcztnyh(double var0) {
      return var0 < -0.08 ? -1 : (var0 > 0.08 ? 1 : 0);
   }

   private static int bvvjsfohvxmiundfxqx(bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var0) {
      return Math.hypot(var0.x, var0.z) <= 0.08 ? -1 : (int)Math.floor(Math.atan2(var0.z, var0.x) / (Math.PI / 4) + 0.5) & 7;
   }

   private static double bsxubcxqdnuuobulofm(bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var0) {
      return Math.hypot(Math.hypot(var0.x, var0.z), var0.y);
   }

   private static bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var0, bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var1
   ) {
      return new bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz(var0.x + var1.x, var0.y + var1.y, var0.z + var1.z);
   }

   private static bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz benumylyzzmtucdkghr(
      bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var0, bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var1
   ) {
      return new bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz(var0.x - var1.x, var0.y - var1.y, var0.z - var1.z);
   }

   private static bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var0, double var1) {
      return new bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz(var0.x * var1, var0.y * var1, var0.z * var1);
   }

   private static bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var0, double var1, double var3) {
      double var5 = Math.hypot(var0.x, var0.z);
      double var7 = var5 > var1 ? var1 / var5 : 1.0;
      return new bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz(var0.x * var7, Math.max(-var3, Math.min(var3, var0.y)), var0.z * var7);
   }

   public record benumylyzzmtucdkghr(
      String targetId, bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz ownVelocity, bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz opponentVelocity
   ) {
   }

   private record bfxqezogxjgsojjjzvw(
      String targetId, int ownHorizontal, int ownHeading, int ownVertical, int opponentHorizontal, int opponentHeading, int opponentVertical
   ) {
   }

   public static enum bgwhwihbukxgcmfkmlw {
      OBSERVED_CONTACT,
      OBSERVED_MISS,
      UNKNOWN;
   }

   private static final class bkctflqpmnptkckehdv {
      bsjkwhcsboophojdsub.benumylyzzmtucdkghr bayctagptgahrrddfdb;
      boolean btllygiynfbdfvxqwqc;
      boolean bjxlljggnzhgawblydx;
   }

   public record bqvfnbleutdmpguxhqn(
      bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw outcome,
      boolean accepted,
      boolean active,
      int qualifiedSamples,
      bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz velocityCorrection,
      String reason
   ) {
   }

   public record brtrqdjaojhkiehriqq(
      long presses, long launches, long rejected, long noRoute, long contacts, long misses, long unknown, long calibrated, int pending, int models
   ) {
   }

   public record bsxubcxqdnuuobulofm(
      long shotId,
      bsjkwhcsboophojdsub.benumylyzzmtucdkghr features,
      boolean ownedProjectile,
      boolean sameContext,
      boolean completeTrack,
      int observedSegments,
      int receivedTargetSamples,
      double comparedTicks,
      bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz basePrediction,
      bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz observedTarget,
      bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw outcome
   ) {
   }

   public record bvgzgwrclrwtmyyzdmz(double x, double y, double z) {
   }

   private static final class bvvjsfohvxmiundfxqx {
      int samples;
      bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz bhdnzfogeqlxauqdrws = bsjkwhcsboophojdsub.bzadpnbzbqrnqcdvpwr;
      bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz brllmxnvaauwcwglcmv = bsjkwhcsboophojdsub.bzadpnbzbqrnqcdvpwr;

      void bgwhwihbukxgcmfkmlw(bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var1) {
         if (this.samples == 0) {
            this.bhdnzfogeqlxauqdrws = var1;
         } else {
            bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var2 = this.bhdnzfogeqlxauqdrws;
            this.bhdnzfogeqlxauqdrws = bsjkwhcsboophojdsub.bkctflqpmnptkckehdv(
               var2, bsjkwhcsboophojdsub.bkctflqpmnptkckehdv(bsjkwhcsboophojdsub.benumylyzzmtucdkghr(var1, var2), 0.2)
            );
            bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var3 = bsjkwhcsboophojdsub.benumylyzzmtucdkghr(var1, var2);
            bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var4 = bsjkwhcsboophojdsub.benumylyzzmtucdkghr(var1, this.bhdnzfogeqlxauqdrws);
            this.brllmxnvaauwcwglcmv = new bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz(
               0.8 * this.brllmxnvaauwcwglcmv.x + 0.2 * var3.x * var4.x,
               0.8 * this.brllmxnvaauwcwglcmv.y + 0.2 * var3.y * var4.y,
               0.8 * this.brllmxnvaauwcwglcmv.z + 0.2 * var3.z * var4.z
            );
         }

         if (this.samples < Integer.MAX_VALUE) {
            this.samples++;
         }
      }

      boolean active() {
         return this.samples >= 4
            && Math.sqrt(Math.max(0.0, this.brllmxnvaauwcwglcmv.x + this.brllmxnvaauwcwglcmv.z)) <= 0.035
            && Math.sqrt(Math.max(0.0, this.brllmxnvaauwcwglcmv.y)) <= 0.025;
      }
   }
}
