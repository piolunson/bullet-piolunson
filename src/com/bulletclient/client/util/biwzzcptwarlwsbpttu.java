package com.bulletclient.client.util;

public final class biwzzcptwarlwsbpttu {
   public static final int bhkcgmaevpdxmeqmwqn = 4;
   public static final long bfnkgovomcambzjtauk = 5000000000L;
   public static final double bnshaqtgertnkpycqcv = 5.0;
   private final biwzzcptwarlwsbpttu.bsxubcxqdnuuobulofm baygtgsiejkjxrsahdz = new biwzzcptwarlwsbpttu.bsxubcxqdnuuobulofm();
   private final biwzzcptwarlwsbpttu.bsxubcxqdnuuobulofm btipxxukpxixtbumjud = new biwzzcptwarlwsbpttu.bsxubcxqdnuuobulofm();
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private Object brtrqdjaojhkiehriqq;
   private Object bekndsrkmrhbmssedij;

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3) {
      if (var1 == null || var2 == null || var3 == null) {
         boolean var4 = this.bsmtpduhnxcfocumwen();
         this.bobwzwehhhdsnmvhjhg();
         return var4;
      } else if (this.bqvfnbleutdmpguxhqn == var1 && this.bssjifcbliuubueddkh == var2 && this.brtrqdjaojhkiehriqq == var3) {
         return false;
      } else {
         this.bobwzwehhhdsnmvhjhg();
         this.bqvfnbleutdmpguxhqn = var1;
         this.bssjifcbliuubueddkh = var2;
         this.brtrqdjaojhkiehriqq = var3;
         return true;
      }
   }

   public boolean bsmtpduhnxcfocumwen() {
      return this.bqvfnbleutdmpguxhqn != null && this.bssjifcbliuubueddkh != null && this.brtrqdjaojhkiehriqq != null;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bqvfnbleutdmpguxhqn = null;
      this.bssjifcbliuubueddkh = null;
      this.brtrqdjaojhkiehriqq = null;
      this.bekndsrkmrhbmssedij = null;
      this.baygtgsiejkjxrsahdz.bobwzwehhhdsnmvhjhg();
      this.btipxxukpxixtbumjud.bobwzwehhhdsnmvhjhg();
   }

   public biwzzcptwarlwsbpttu.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      biwzzcptwarlwsbpttu.bfxqezogxjgsojjjzvw[] var1, Object var2, biwzzcptwarlwsbpttu.bfxqezogxjgsojjjzvw[] var3, double var4, long var6
   ) {
      if (!this.bsmtpduhnxcfocumwen()) {
         return biwzzcptwarlwsbpttu.benumylyzzmtucdkghr.NONE;
      } else {
         if (this.bekndsrkmrhbmssedij != var2) {
            this.bekndsrkmrhbmssedij = var2;
            this.btipxxukpxixtbumjud.boravnplcaaepcmxsep();
         }

         double var8 = Double.isFinite(var4) ? Math.max(1.0, Math.min(95.0, var4)) : 20.0;
         return new biwzzcptwarlwsbpttu.benumylyzzmtucdkghr(
            this.baygtgsiejkjxrsahdz.bkctflqpmnptkckehdv(var1, var8, var6),
            this.btipxxukpxixtbumjud.bkctflqpmnptkckehdv(var2 == null ? null : var3, var8, var6)
         );
      }
   }

   public record benumylyzzmtucdkghr(biwzzcptwarlwsbpttu.bkctflqpmnptkckehdv own, biwzzcptwarlwsbpttu.bkctflqpmnptkckehdv target) {
      public static final biwzzcptwarlwsbpttu.benumylyzzmtucdkghr NONE = new biwzzcptwarlwsbpttu.benumylyzzmtucdkghr(
         biwzzcptwarlwsbpttu.bkctflqpmnptkckehdv.NONE, biwzzcptwarlwsbpttu.bkctflqpmnptkckehdv.NONE
      );
   }

   public record bfxqezogxjgsojjjzvw(Object key, boolean damageable, int maximumDamage, int damage) {
      public boolean present() {
         return this.key != null && this.damageable && this.maximumDamage > 0;
      }

      public double remainingPercent() {
         if (!this.present()) {
            return -1.0;
         } else {
            int var1 = Math.max(0, Math.min(this.maximumDamage, this.damage));
            return 100.0 * (this.maximumDamage - var1) / this.maximumDamage;
         }
      }
   }

   public record bkctflqpmnptkckehdv(int slotMask, int minimumPercent) {
      public static final biwzzcptwarlwsbpttu.bkctflqpmnptkckehdv NONE = new biwzzcptwarlwsbpttu.bkctflqpmnptkckehdv(0, 0);

      public boolean present() {
         return this.slotMask != 0;
      }
   }

   private static final class bsxubcxqdnuuobulofm {
      final biwzzcptwarlwsbpttu.bvvjsfohvxmiundfxqx[] bbqjsubjdhpizewiwex = new biwzzcptwarlwsbpttu.bvvjsfohvxmiundfxqx[4];
      boolean bzxxgsgypliznbdgpby;
      long bmivstnosbdcjpwoxyp;

      bsxubcxqdnuuobulofm() {
         for (int var1 = 0; var1 < this.bbqjsubjdhpizewiwex.length; var1++) {
            this.bbqjsubjdhpizewiwex[var1] = new biwzzcptwarlwsbpttu.bvvjsfohvxmiundfxqx();
         }
      }

      void boravnplcaaepcmxsep() {
         for (biwzzcptwarlwsbpttu.bvvjsfohvxmiundfxqx var4 : this.bbqjsubjdhpizewiwex) {
            var4.bupjcdexpmkvgzzrtxp();
         }
      }

      void bobwzwehhhdsnmvhjhg() {
         this.boravnplcaaepcmxsep();
         this.bzxxgsgypliznbdgpby = false;
         this.bmivstnosbdcjpwoxyp = 0L;
      }

      biwzzcptwarlwsbpttu.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(biwzzcptwarlwsbpttu.bfxqezogxjgsojjjzvw[] var1, double var2, long var4) {
         int var6 = 0;
         int var7 = 100;
         double var8 = Math.min(100.0, var2 + 5.0);

         for (int var10 = 0; var10 < this.bbqjsubjdhpizewiwex.length; var10++) {
            biwzzcptwarlwsbpttu.bvvjsfohvxmiundfxqx var11 = this.bbqjsubjdhpizewiwex[var10];
            biwzzcptwarlwsbpttu.bfxqezogxjgsojjjzvw var12 = var1 != null && var10 < var1.length ? var1[var10] : null;
            if (var12 != null && var12.present()) {
               if (var11.key != var12.key() || var11.maximumDamage != var12.maximumDamage()) {
                  var11.bupjcdexpmkvgzzrtxp();
                  var11.key = var12.key();
                  var11.maximumDamage = var12.maximumDamage();
               }

               double var13 = var12.remainingPercent();
               if (var13 >= var8) {
                  var11.bekcbkvfqyhwcdobybf = false;
               }

               if (!var11.bekcbkvfqyhwcdobybf && var13 <= var2) {
                  var6 |= 1 << var10;
                  var7 = Math.min(var7, (int)Math.floor(var13));
               }
            } else {
               var11.bupjcdexpmkvgzzrtxp();
            }
         }

         if (var6 == 0) {
            return biwzzcptwarlwsbpttu.bkctflqpmnptkckehdv.NONE;
         } else if (this.bzxxgsgypliznbdgpby && var4 - this.bmivstnosbdcjpwoxyp < 5000000000L) {
            return biwzzcptwarlwsbpttu.bkctflqpmnptkckehdv.NONE;
         } else {
            for (int var15 = 0; var15 < this.bbqjsubjdhpizewiwex.length; var15++) {
               if ((var6 & 1 << var15) != 0) {
                  this.bbqjsubjdhpizewiwex[var15].bekcbkvfqyhwcdobybf = true;
               }
            }

            this.bzxxgsgypliznbdgpby = true;
            this.bmivstnosbdcjpwoxyp = var4;
            return new biwzzcptwarlwsbpttu.bkctflqpmnptkckehdv(var6, var7);
         }
      }
   }

   private static final class bvvjsfohvxmiundfxqx {
      Object key;
      int maximumDamage;
      boolean bekcbkvfqyhwcdobybf;

      void bupjcdexpmkvgzzrtxp() {
         this.key = null;
         this.maximumDamage = 0;
         this.bekcbkvfqyhwcdobybf = false;
      }
   }
}
