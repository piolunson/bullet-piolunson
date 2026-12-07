package com.bulletclient.client.util;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;

public final class bdqzlcmwkbbevfmrztw<P> {
   private static final int bhzukskodvderylwqkv = 64;
   private final bdqzlcmwkbbevfmrztw.bgwhwihbukxgcmfkmlw<P> bsygdqqzxmlzzktibbu;
   private final Map<Object, bdqzlcmwkbbevfmrztw.bvvjsfohvxmiundfxqx> bfazvglufclufuxjxoi = new IdentityHashMap();
   private bdqzlcmwkbbevfmrztw.bfxqezogxjgsojjjzvw bpedvmyvnqcbykxqvrf;
   private bdqzlcmwkbbevfmrztw.bsxubcxqdnuuobulofm<P> bcftabtdzxcpcllnngq;
   private Integer bfgfwkugaksafrjhmwv;
   private Long bdyaofshckmahtmendb;

   public bdqzlcmwkbbevfmrztw(bdqzlcmwkbbevfmrztw.bgwhwihbukxgcmfkmlw<P> var1) {
      this.bsygdqqzxmlzzktibbu = (bdqzlcmwkbbevfmrztw.bgwhwihbukxgcmfkmlw<P>)Objects.requireNonNull(var1);
   }

   public void bqpvaovsqrawospqdup() {
      if (this.bsjkwhcsboophojdsub()) {
         if (this.bcftabtdzxcpcllnngq == null) {
            this.bnxqbtunmjgirewueqy();
         }

         if (this.bcftabtdzxcpcllnngq != null && !this.bsygdqqzxmlzzktibbu.bimobfjadcpavqmkrgb(this.bcftabtdzxcpcllnngq.candidate.plan())) {
            this.bvihasdfavzrquznzvy();
         }
      }
   }

   public bdqzlcmwkbbevfmrztw.bkctflqpmnptkckehdv bwnbjzbnbnzzzsxcfrj() {
      if (this.bsjkwhcsboophojdsub() && (this.bfgfwkugaksafrjhmwv == null || this.bfgfwkugaksafrjhmwv != this.bpedvmyvnqcbykxqvrf.tick())) {
         if (this.bcftabtdzxcpcllnngq == null) {
            this.bnxqbtunmjgirewueqy();
            if (this.bcftabtdzxcpcllnngq == null || !this.bsygdqqzxmlzzktibbu.bimobfjadcpavqmkrgb(this.bcftabtdzxcpcllnngq.candidate.plan())) {
               this.bvihasdfavzrquznzvy();
               return bdqzlcmwkbbevfmrztw.bkctflqpmnptkckehdv.NONE;
            }
         }

         if (!this.bsygdqqzxmlzzktibbu.bzujzkwqutjsgvveokp(this.bcftabtdzxcpcllnngq.candidate.plan())) {
            return bdqzlcmwkbbevfmrztw.bkctflqpmnptkckehdv.AIM_WAIT;
         } else {
            bdqzlcmwkbbevfmrztw.benumylyzzmtucdkghr var1 = this.bcftabtdzxcpcllnngq.candidate;
            int var2 = this.bsygdqqzxmlzzktibbu.befdkyxdvwlsgqbwruu((P)var1.plan());
            if (var2 <= 0) {
               this.bvihasdfavzrquznzvy();
               return bdqzlcmwkbbevfmrztw.bkctflqpmnptkckehdv.NONE;
            } else {
               this.bfgfwkugaksafrjhmwv = this.bpedvmyvnqcbykxqvrf.tick();

               bdqzlcmwkbbevfmrztw.bkctflqpmnptkckehdv var5;
               try {
                  bscbsoeskdkygfawxam.bkctflqpmnptkckehdv var3 = (bscbsoeskdkygfawxam.bkctflqpmnptkckehdv)Objects.requireNonNull(
                     this.bsygdqqzxmlzzktibbu.batqmzqcbmuzfjtbnmu((P)var1.plan())
                  );
                  boolean var4 = var3 == bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.SUBMITTED;
                  if (var4 || var3 == bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.CHANCE_DENIED) {
                     this.bdyaofshckmahtmendb = (long)this.bpedvmyvnqcbykxqvrf.tick() + var2;
                     if (this.bfazvglufclufuxjxoi.size() == 64 && !this.bfazvglufclufuxjxoi.containsKey(var1.target())) {
                        this.bfwwjddrbecyqsisqdg();
                     }

                     this.bfazvglufclufuxjxoi
                        .put(
                           var1.target(),
                           new bdqzlcmwkbbevfmrztw.bvvjsfohvxmiundfxqx(
                              this.bpedvmyvnqcbykxqvrf.tick(), var2, Math.max(var1.useTicks(), this.bsygdqqzxmlzzktibbu.bowcxqfcmiqxuqqpbbc(var1.target()))
                           )
                        );
                  }

                  var5 = new bdqzlcmwkbbevfmrztw.bkctflqpmnptkckehdv(true, var4, true, var3);
               } finally {
                  this.bvihasdfavzrquznzvy();
               }

               return var5;
            }
         }
      } else {
         return bdqzlcmwkbbevfmrztw.bkctflqpmnptkckehdv.NONE;
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bvihasdfavzrquznzvy();
      this.bfazvglufclufuxjxoi.clear();
      this.bpedvmyvnqcbykxqvrf = null;
      this.bfgfwkugaksafrjhmwv = null;
      this.bdyaofshckmahtmendb = null;
   }

   private boolean bsjkwhcsboophojdsub() {
      bdqzlcmwkbbevfmrztw.bfxqezogxjgsojjjzvw var1 = this.bsygdqqzxmlzzktibbu.context();
      if (var1 == null) {
         this.bvihasdfavzrquznzvy();
         return false;
      } else {
         if (!var1.sameSession(this.bpedvmyvnqcbykxqvrf) || var1.tick() < this.bpedvmyvnqcbykxqvrf.tick()) {
            this.bobwzwehhhdsnmvhjhg();
         }

         this.bpedvmyvnqcbykxqvrf = var1;
         this.bfazvglufclufuxjxoi.entrySet().removeIf(var2 -> {
            bdqzlcmwkbbevfmrztw.bvvjsfohvxmiundfxqx var3 = (bdqzlcmwkbbevfmrztw.bvvjsfohvxmiundfxqx)var2.getValue();
            int var4 = this.bsygdqqzxmlzzktibbu.bowcxqfcmiqxuqqpbbc(var2.getKey());
            long var5 = (long)var1.tick() - var3.bsocshadizcjbabicyo;
            if (this.bsygdqqzxmlzzktibbu.btaomodwytqnozbssan(var2.getKey()) && var4 >= var3.biliaeuirlwjnyhtgad && var5 < var3.bazvmrootrdvnjpxfil) {
               var3.biliaeuirlwjnyhtgad = var4;
               return false;
            } else {
               return true;
            }
         });
         if (!this.bsygdqqzxmlzzktibbu.busy() && !this.bsygdqqzxmlzzktibbu.bhzdkiqbdfipmovvqhd()) {
            if (this.bdyaofshckmahtmendb != null) {
               if (var1.tick() < this.bdyaofshckmahtmendb) {
                  this.bvihasdfavzrquznzvy();
                  return false;
               }

               this.bdyaofshckmahtmendb = null;
            }

            if (this.bcftabtdzxcpcllnngq != null
               && (
                  !var1.sameSelection(this.bcftabtdzxcpcllnngq.context)
                     || (long)var1.tick() - this.bcftabtdzxcpcllnngq.context.tick() >= this.brejshsjzbwxgakxwpo()
                     || !this.bsygdqqzxmlzzktibbu.bkctflqpmnptkckehdv(this.bcftabtdzxcpcllnngq.candidate)
               )) {
               this.bvihasdfavzrquznzvy();
            }

            return true;
         } else {
            this.bvihasdfavzrquznzvy();
            return false;
         }
      }
   }

   private void bnxqbtunmjgirewueqy() {
      bdqzlcmwkbbevfmrztw.benumylyzzmtucdkghr var1 = null;

      for (bdqzlcmwkbbevfmrztw.benumylyzzmtucdkghr var3 : this.bsygdqqzxmlzzktibbu.bwkycvbafsjsfltnjea()) {
         if (var3 != null
            && var3.plan() != null
            && var3.target() != null
            && var3.useTicks() >= 0
            && Double.isFinite(var3.distance())
            && !(var3.distance() < 0.0)
            && !this.bfazvglufclufuxjxoi.containsKey(var3.target())
            && this.bsygdqqzxmlzzktibbu.bkctflqpmnptkckehdv(var3)
            && (var1 == null || var3.distance() < var1.distance())) {
            var1 = var3;
         }
      }

      if (var1 != null) {
         this.bcftabtdzxcpcllnngq = new bdqzlcmwkbbevfmrztw.bsxubcxqdnuuobulofm<>(this.bpedvmyvnqcbykxqvrf, var1);
      }
   }

   private int brejshsjzbwxgakxwpo() {
      return Math.max(5, Math.min(120, this.bsygdqqzxmlzzktibbu.bohdomgrrhbewwdxxci()));
   }

   private void bvihasdfavzrquznzvy() {
      this.bcftabtdzxcpcllnngq = null;
      this.bsygdqqzxmlzzktibbu.bibsxvlzlgtktscjvou();
   }

   private void bfwwjddrbecyqsisqdg() {
      Object var1 = null;
      int var2 = Integer.MAX_VALUE;

      for (Entry var4 : this.bfazvglufclufuxjxoi.entrySet()) {
         if (var1 == null || ((bdqzlcmwkbbevfmrztw.bvvjsfohvxmiundfxqx)var4.getValue()).bsocshadizcjbabicyo < var2) {
            var1 = var4.getKey();
            var2 = ((bdqzlcmwkbbevfmrztw.bvvjsfohvxmiundfxqx)var4.getValue()).bsocshadizcjbabicyo;
         }
      }

      if (var1 != null) {
         this.bfazvglufclufuxjxoi.remove(var1);
      }
   }

   public record benumylyzzmtucdkghr<P>(P plan, Object target, int useTicks, double distance) {
   }

   public record bfxqezogxjgsojjjzvw(Object player, Object level, Object connection, int tick, int sourceSlot, String stamp) {
      public bfxqezogxjgsojjjzvw(Object player, Object level, Object connection, int tick, int sourceSlot, String stamp) {
         Objects.requireNonNull(player);
         Objects.requireNonNull(level);
         Objects.requireNonNull(connection);
         Objects.requireNonNull(stamp);
         this.player = player;
         this.level = level;
         this.connection = connection;
         this.tick = tick;
         this.sourceSlot = sourceSlot;
         this.stamp = stamp;
      }

      private boolean sameSession(bdqzlcmwkbbevfmrztw.bfxqezogxjgsojjjzvw var1) {
         return var1 != null && this.player == var1.player && this.level == var1.level && this.connection == var1.connection;
      }

      private boolean sameSelection(bdqzlcmwkbbevfmrztw.bfxqezogxjgsojjjzvw var1) {
         return this.sameSession(var1) && this.sourceSlot == var1.sourceSlot && this.stamp.equals(var1.stamp);
      }
   }

   public interface bgwhwihbukxgcmfkmlw<P> {
      bdqzlcmwkbbevfmrztw.bfxqezogxjgsojjjzvw context();

      boolean busy();

      boolean bhzdkiqbdfipmovvqhd();

      Iterable<bdqzlcmwkbbevfmrztw.benumylyzzmtucdkghr<P>> bwkycvbafsjsfltnjea();

      boolean bkctflqpmnptkckehdv(bdqzlcmwkbbevfmrztw.benumylyzzmtucdkghr<P> var1);

      boolean btaomodwytqnozbssan(Object var1);

      int bowcxqfcmiqxuqqpbbc(Object var1);

      boolean bimobfjadcpavqmkrgb(P var1);

      boolean bzujzkwqutjsgvveokp(P var1);

      bscbsoeskdkygfawxam.bkctflqpmnptkckehdv batqmzqcbmuzfjtbnmu(P var1);

      int befdkyxdvwlsgqbwruu(P var1);

      void bibsxvlzlgtktscjvou();

      int bohdomgrrhbewwdxxci();
   }

   public record bkctflqpmnptkckehdv(boolean attempted, boolean admitted, boolean handled, bscbsoeskdkygfawxam.bkctflqpmnptkckehdv outcome) {
      private static final bdqzlcmwkbbevfmrztw.bkctflqpmnptkckehdv NONE = new bdqzlcmwkbbevfmrztw.bkctflqpmnptkckehdv(
         false, false, false, bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.WAIT
      );
      private static final bdqzlcmwkbbevfmrztw.bkctflqpmnptkckehdv AIM_WAIT = new bdqzlcmwkbbevfmrztw.bkctflqpmnptkckehdv(
         false, false, true, bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.WAIT
      );
   }

   private record bsxubcxqdnuuobulofm<P>(bdqzlcmwkbbevfmrztw.bfxqezogxjgsojjjzvw context, bdqzlcmwkbbevfmrztw.benumylyzzmtucdkghr<P> candidate) {
   }

   private static final class bvvjsfohvxmiundfxqx {
      final int bsocshadizcjbabicyo;
      final int bazvmrootrdvnjpxfil;
      int biliaeuirlwjnyhtgad;

      bvvjsfohvxmiundfxqx(int var1, int var2, int var3) {
         this.bsocshadizcjbabicyo = var1;
         this.bazvmrootrdvnjpxfil = var2;
         this.biliaeuirlwjnyhtgad = var3;
      }
   }
}
