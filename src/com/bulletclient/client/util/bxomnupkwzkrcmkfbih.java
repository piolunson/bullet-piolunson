package com.bulletclient.client.util;

public final class bxomnupkwzkrcmkfbih {
   private static final double bjfkitpwdglwnvimoxt = 6.0;
   private static final double bhsxdscxhsqjynyxjjp = 10.0;
   private static final double bkopavmcvekwncgrxeu = 0.3;
   private static final double byfuclvrnsztjeageua = 0.1;
   private static final double bykabudbrewspmwzcbv = Math.toRadians(0.1);
   private boolean bbyqkpbgykuxfyclqxa;
   private boolean brzlkgiuzmcdbmriozu;
   private boolean bpxehtnbwtvdqvemcfl;
   private double bbxiscaddybmqdbxtju;
   private double bafcoabuhgewyyotzwx;
   private bxomnupkwzkrcmkfbih.benumylyzzmtucdkghr bthkcteeulmxdlanhmx;
   private double bqqsbohwdqrmumigsak;

   public boolean bkctflqpmnptkckehdv(double var1, double var3, double var5, double var7, bxomnupkwzkrcmkfbih.benumylyzzmtucdkghr var9, double var10) {
      this.bobwzwehhhdsnmvhjhg();
      double var12 = var5 - var1;
      double var14 = var7 - var3;
      if (var9 != null
         && bjbuqboszjjecjhwvtr(var1, var3, var5, var7)
         && Double.isFinite(var10)
         && !(var10 < 0.0)
         && !(var10 > 90.0)
         && bhlnjkjecynkkuuajfo(var12, var14)) {
         this.bbxiscaddybmqdbxtju = Math.atan2(var14, var12);
         this.bbyqkpbgykuxfyclqxa = true;
         return this.bkctflqpmnptkckehdv(var9, var10);
      } else {
         return false;
      }
   }

   public boolean bkctflqpmnptkckehdv(bxomnupkwzkrcmkfbih.benumylyzzmtucdkghr var1, double var2) {
      if (!this.bbyqkpbgykuxfyclqxa || var1 == null || !Double.isFinite(var2) || var2 < 0.0 || var2 > 90.0) {
         return false;
      } else if (var1 == this.bthkcteeulmxdlanhmx && var2 == this.bqqsbohwdqrmumigsak) {
         return true;
      } else {
         this.bafcoabuhgewyyotzwx = bxqaqxbggecehklvviz(
            this.bbxiscaddybmqdbxtju + Math.toRadians(var2) * (var1 == bxomnupkwzkrcmkfbih.benumylyzzmtucdkghr.LEFT ? -1 : 1)
         );
         this.bthkcteeulmxdlanhmx = var1;
         this.bqqsbohwdqrmumigsak = var2;
         this.brzlkgiuzmcdbmriozu = var2 == 0.0;
         this.bpxehtnbwtvdqvemcfl = this.brzlkgiuzmcdbmriozu;
         return true;
      }
   }

   public bxomnupkwzkrcmkfbih.bkctflqpmnptkckehdv bgwhwihbukxgcmfkmlw(double var1, double var3, double var5, double var7, double var9) {
      return this.bkctflqpmnptkckehdv(var1, var3, var5, var7, var9, false, 0.2);
   }

   public bxomnupkwzkrcmkfbih.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      double var1, double var3, double var5, double var7, double var9, boolean var11, double var12
   ) {
      return this.bkctflqpmnptkckehdv(var1, var3, var5, var7, var9, var9, var11, var12);
   }

   public bxomnupkwzkrcmkfbih.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, double var14
   ) {
      double var16 = var5 - var1;
      double var18 = var7 - var3;
      if (!this.bbyqkpbgykuxfyclqxa
         || !bjbuqboszjjecjhwvtr(var1, var3, var5, var7)
         || !bhlnjkjecynkkuuajfo(var16, var18)
         || !Double.isFinite(var9)
         || !Double.isFinite(var11)
         || !Double.isFinite(var14)
         || var14 <= 0.0
         || var14 > 1.0) {
         return new bxomnupkwzkrcmkfbih.bkctflqpmnptkckehdv(bxomnupkwzkrcmkfbih.bfxqezogxjgsojjjzvw.NONE, Double.NaN, false);
      } else if (this.brzlkgiuzmcdbmriozu) {
         return new bxomnupkwzkrcmkfbih.bkctflqpmnptkckehdv(bxomnupkwzkrcmkfbih.bfxqezogxjgsojjjzvw.NONE, 0.0, true);
      } else {
         double var20 = bxqaqxbggecehklvviz(this.bafcoabuhgewyyotzwx - Math.atan2(var18, var16));
         double var22 = Math.toDegrees(Math.abs(var20));
         if (!(var22 <= 6.0) && (!this.bpxehtnbwtvdqvemcfl || !(var22 <= 10.0))) {
            this.bpxehtnbwtvdqvemcfl = false;
            btaeezyvjthnyopwyhc.bkctflqpmnptkckehdv var24 = btaeezyvjthnyopwyhc.benumylyzzmtucdkghr(var9, var11, var13, false, true, false);
            btaeezyvjthnyopwyhc.bkctflqpmnptkckehdv var25 = btaeezyvjthnyopwyhc.benumylyzzmtucdkghr(var9, var11, var13, false, false, true);
            double var26 = this.bgwhwihbukxgcmfkmlw(var16, var18, var20, var24.worldX(), var24.worldZ(), var14);
            double var28 = this.bgwhwihbukxgcmfkmlw(var16, var18, var20, var25.worldX(), var25.worldZ(), var14);
            bxomnupkwzkrcmkfbih.bfxqezogxjgsojjjzvw var30 = !Double.isFinite(var26) && !Double.isFinite(var28)
               ? bxomnupkwzkrcmkfbih.bfxqezogxjgsojjjzvw.NONE
               : (var26 <= var28 ? bxomnupkwzkrcmkfbih.bfxqezogxjgsojjjzvw.LEFT : bxomnupkwzkrcmkfbih.bfxqezogxjgsojjjzvw.RIGHT);
            return new bxomnupkwzkrcmkfbih.bkctflqpmnptkckehdv(var30, var22, false);
         } else {
            this.bpxehtnbwtvdqvemcfl = true;
            return new bxomnupkwzkrcmkfbih.bkctflqpmnptkckehdv(bxomnupkwzkrcmkfbih.bfxqezogxjgsojjjzvw.NONE, var22, true);
         }
      }
   }

   private double bgwhwihbukxgcmfkmlw(double var1, double var3, double var5, double var7, double var9, double var11) {
      double var13 = Math.hypot(var1, var3);
      double var15 = (var3 * var7 - var1 * var9) / var13;
      if (!(Math.abs(var15) < 0.1) && !(var15 * var5 <= 0.0)) {
         double var17 = Math.max(0.0, Math.min(var11, var1 * var7 + var3 * var9));
         if (!bhlnjkjecynkkuuajfo(var1 - var7 * var17, var3 - var9 * var17)) {
            return Double.POSITIVE_INFINITY;
         } else {
            double var19 = Math.abs(bxqaqxbggecehklvviz(this.bafcoabuhgewyyotzwx - Math.atan2(var3 - var9 * var11, var1 - var7 * var11)));
            return var19 + bykabudbrewspmwzcbv < Math.abs(var5) ? var19 : Double.POSITIVE_INFINITY;
         }
      } else {
         return Double.POSITIVE_INFINITY;
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bbyqkpbgykuxfyclqxa = false;
      this.brzlkgiuzmcdbmriozu = false;
      this.bpxehtnbwtvdqvemcfl = false;
      this.bbxiscaddybmqdbxtju = 0.0;
      this.bafcoabuhgewyyotzwx = 0.0;
      this.bthkcteeulmxdlanhmx = null;
      this.bqqsbohwdqrmumigsak = 0.0;
   }

   private static double bxqaqxbggecehklvviz(double var0) {
      return Math.IEEEremainder(var0, Math.PI * 2);
   }

   private static boolean bjbuqboszjjecjhwvtr(double var0, double var2, double var4, double var6) {
      return Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && Double.isFinite(var6);
   }

   private static boolean bhlnjkjecynkkuuajfo(double var0, double var2) {
      double var4 = Math.hypot(var0, var2);
      return Double.isFinite(var4) && var4 >= 0.3;
   }

   public static enum benumylyzzmtucdkghr {
      LEFT,
      RIGHT;
   }

   public static enum bfxqezogxjgsojjjzvw {
      NONE,
      LEFT,
      RIGHT;
   }

   public record bkctflqpmnptkckehdv(bxomnupkwzkrcmkfbih.bfxqezogxjgsojjjzvw strafe, double remainingDegrees, boolean settled) {
   }
}
