package com.bulletclient.client.util;

import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bbavkrqgdspgwpuplyz {
   private static bbavkrqgdspgwpuplyz bnwrsemoajhkeitsizb;
   private final com.bulletclient.client.module.bvvjsfohvxmiundfxqx bvcdftdlwyqiotjscpu;
   private final bdyoawrbljahdmcyqqi bsvuhnjcsqvpkxhdpgv = new bdyoawrbljahdmcyqqi();
   private final bqyxddazzmwxujpdztu bmgtpknmfalpylyofcw = new bqyxddazzmwxujpdztu();
   private class_746 bzovqxpfdeampmnceco;
   private Object bhlirdpwiycwfdxdtar;
   private Object bssjifcbliuubueddkh;
   private class_243 point;
   private double btuwoscraljtozksbra;
   private int bpeclzjwrzyedypivzc;
   private float brbysfzcgpqgrvibqcw;
   private float bjxmhdfphnkdexfyjjp;
   private int bjztrdxohukumwplcrf = Integer.MIN_VALUE;
   private bqyxddazzmwxujpdztu.benumylyzzmtucdkghr bphekbpksfgkmtlhqar;

   public bbavkrqgdspgwpuplyz(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1) {
      this.bvcdftdlwyqiotjscpu = var1;
   }

   public bqyxddazzmwxujpdztu.benumylyzzmtucdkghr bkctflqpmnptkckehdv(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.bsyhlvelqenpiagtptt();
      int var7 = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
      if (var7 == this.bjztrdxohukumwplcrf && this.bphekbpksfgkmtlhqar != null) {
         return this.bphekbpksfgkmtlhqar;
      } else {
         double var8 = bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq();
         if (this.bphekbpksfgkmtlhqar != null
            && (
               Math.abs(class_3532.method_15338(var1 - this.bphekbpksfgkmtlhqar.yaw())) > var8 * 0.5
                  || Math.abs(var2 - this.bphekbpksfgkmtlhqar.pitch()) > var8 * 0.5
            )) {
            this.bmgtpknmfalpylyofcw.bobwzwehhhdsnmvhjhg();
         }

         this.bjztrdxohukumwplcrf = var7;
         bqyxddazzmwxujpdztu.benumylyzzmtucdkghr var10 = this.bmgtpknmfalpylyofcw
            .bkctflqpmnptkckehdv(var1, var2, var3, var4, var5 / 3.0, var6 / 3.0, var8, "Natural");
         double var11 = var10.yaw();
         double var13 = var10.pitch();
         if (Math.abs(class_3532.method_15338(var3 - var11)) <= var8) {
            var11 = var1 + Math.round(class_3532.method_15393(var3 - var1) / var8) * var8;
         }

         if (Math.abs(var4 - var13) <= var8) {
            var13 = class_3532.method_15350(var2 + Math.round((var4 - var2) / var8) * var8, -90.0, 90.0);
         }

         this.bphekbpksfgkmtlhqar = new bqyxddazzmwxujpdztu.benumylyzzmtucdkghr(var11, var13);
         return this.bphekbpksfgkmtlhqar;
      }
   }

   public boolean bgwhwihbukxgcmfkmlw(class_243 var1, double var2) {
      class_310 var4 = class_310.method_1551();
      class_746 var5 = var4.field_1724;
      class_634 var6 = var4.method_1562();
      if (var1 != null
         && var5 != null
         && var6 != null
         && var4.method_1569()
         && var4.field_1755 == null
         && var4.method_1560() == var5
         && !var4.method_1493()
         && bkctflqpmnptkckehdv(var5, var1, var2)) {
         if (bnwrsemoajhkeitsizb != this
            || this.bzovqxpfdeampmnceco != var5
            || this.bhlirdpwiycwfdxdtar != var4.field_1687
            || this.bssjifcbliuubueddkh != var6.method_48296()) {
            this.bsvuhnjcsqvpkxhdpgv.bobwzwehhhdsnmvhjhg();
            this.brbysfzcgpqgrvibqcw = var5.method_36454();
            this.bjxmhdfphnkdexfyjjp = var5.method_36455();
         }

         if (bnwrsemoajhkeitsizb != null && bnwrsemoajhkeitsizb != this) {
            bnwrsemoajhkeitsizb.bsyhlvelqenpiagtptt();
         }

         bnwrsemoajhkeitsizb = this;
         this.bzovqxpfdeampmnceco = var5;
         this.bhlirdpwiycwfdxdtar = var4.field_1687;
         this.bssjifcbliuubueddkh = var6.method_48296();
         this.point = var1;
         this.btuwoscraljtozksbra = var2;
         this.bpeclzjwrzyedypivzc = var5.field_6012;
         return true;
      } else {
         this.bsyhlvelqenpiagtptt();
         return false;
      }
   }

   public boolean bbeclmjlnezrndupigq() {
      class_310 var1 = class_310.method_1551();
      class_634 var2 = var1.method_1562();
      return bnwrsemoajhkeitsizb == this
         && var1.field_1724 == this.bzovqxpfdeampmnceco
         && var1.field_1687 == this.bhlirdpwiycwfdxdtar
         && this.bzovqxpfdeampmnceco != null
         && var2 != null
         && var2.method_48296() == this.bssjifcbliuubueddkh
         && this.bzovqxpfdeampmnceco.field_6012 >= this.bpeclzjwrzyedypivzc
         && this.bzovqxpfdeampmnceco.field_6012 - this.bpeclzjwrzyedypivzc <= 1;
   }

   public static void bizabzxhlulkifglzyv(class_1297 var0) {
      bbavkrqgdspgwpuplyz var1 = bnwrsemoajhkeitsizb;
      if (var1 != null) {
         class_310 var2 = class_310.method_1551();
         if (var1.bbeclmjlnezrndupigq()
            && var1.bvcdftdlwyqiotjscpu.blnkycjhotsdbmeggss()
            && !briqjsvflebwnawlima.bdmvtagzavpyabgrtov(var1.bvcdftdlwyqiotjscpu)
            && var0 == var2.field_1724
            && var2.method_1560() == var0
            && var2.field_1755 == null
            && var2.method_1569()
            && !var2.method_1493()
            && var2.field_1724.method_5805()
            && !var2.field_1724.method_7325()
            && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()
            && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null
            && bkctflqpmnptkckehdv(var1.bzovqxpfdeampmnceco, var1.point, var1.btuwoscraljtozksbra)) {
            var1.bidrlttswdcdyftowfe(System.nanoTime());
         } else {
            var1.bsyhlvelqenpiagtptt();
         }
      }
   }

   private void bidrlttswdcdyftowfe(long var1) {
      float var3 = this.bzovqxpfdeampmnceco.method_36454();
      float var4 = this.bzovqxpfdeampmnceco.method_36455();
      class_243 var5 = this.point.method_1020(this.bzovqxpfdeampmnceco.method_33571());
      double var6 = Math.toDegrees(Math.atan2(var5.field_1350, var5.field_1352)) - 90.0;
      double var8 = -Math.toDegrees(Math.atan2(var5.field_1351, Math.hypot(var5.field_1352, var5.field_1350)));
      bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw var10 = this.bsvuhnjcsqvpkxhdpgv
         .bkctflqpmnptkckehdv(
            var1,
            var6 - var3,
            var8 - var4,
            class_3532.method_15393(var3 - this.brbysfzcgpqgrvibqcw),
            var4 - this.bjxmhdfphnkdexfyjjp,
            120.0,
            75.0,
            bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq(),
            bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr.SMOOTH,
            true
         );
      if (var10.yaw() != 0.0 || var10.pitch() != 0.0) {
         this.bzovqxpfdeampmnceco.method_5872(var10.yaw() / 0.15, var10.pitch() / 0.15);
      }

      this.brbysfzcgpqgrvibqcw = this.bzovqxpfdeampmnceco.method_36454();
      this.bjxmhdfphnkdexfyjjp = this.bzovqxpfdeampmnceco.method_36455();
   }

   private static boolean bkctflqpmnptkckehdv(class_746 var0, class_243 var1, double var2) {
      class_243 var4 = var0.method_33571();
      return bscesnbzsvqjaftmpal.bkctflqpmnptkckehdv(
         var0.method_36454(), var0.method_36455(), var4.field_1352, var4.field_1351, var4.field_1350, var1.field_1352, var1.field_1351, var1.field_1350, var2
      );
   }

   public static class_3965 bkctflqpmnptkckehdv(class_3965 var0, bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1, double var2, boolean var4) {
      class_310 var5 = class_310.method_1551();
      class_634 var6 = var5.method_1562();
      class_746 var7 = var5.field_1724;
      if (var0 != null
         && var7 != null
         && var5.field_1687 != null
         && var1 != null
         && var6 != null
         && var1.connection() == var6.method_48296()
         && var1.player() == var7
         && var1.level() == var5.field_1687
         && Double.isFinite(var1.x())
         && Double.isFinite(var1.y())
         && Double.isFinite(var1.z())
         && Float.isFinite(var1.yaw())
         && Float.isFinite(var1.pitch())
         && Double.isFinite(var1.eyeHeight())
         && !(Math.abs(var1.eyeHeight() - var7.method_5751()) > 1.0E-4)) {
         double var8 = Math.min(var2, var7.method_55754());
         if (Double.isFinite(var8) && !(var8 <= 0.0)) {
            class_243 var10 = new class_243(var1.x(), var1.y() + var1.eyeHeight(), var1.z());
            class_243 var11 = var10.method_1019(class_243.method_1030(var1.pitch(), var1.yaw()).method_1021(var8));
            class_3965 var12 = var5.field_1687.method_17742(new class_3959(var10, var11, class_3960.field_17559, class_242.field_1348, var7));
            if (!bkctflqpmnptkckehdv(var0, var12)) {
               return null;
            } else if (!var4) {
               return var12;
            } else if (var5.method_1560() == var7 && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null) {
               var5.field_1773.method_3190(1.0F);
               return var5.field_1765 instanceof class_3965 var13 && bkctflqpmnptkckehdv(var0, var13) ? var13 : null;
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_3965 var0, class_3965 var1) {
      return var1.method_17783() == class_240.field_1332
         && !var1.method_17781()
         && var1.method_17777().equals(var0.method_17777())
         && var1.method_17780() == var0.method_17780();
   }

   public void bsyhlvelqenpiagtptt() {
      if (bnwrsemoajhkeitsizb == this) {
         bnwrsemoajhkeitsizb = null;
         this.bzovqxpfdeampmnceco = null;
         this.bhlirdpwiycwfdxdtar = this.bssjifcbliuubueddkh = null;
         this.point = null;
         this.bsvuhnjcsqvpkxhdpgv.bobwzwehhhdsnmvhjhg();
      }
   }

   public void blnkvolfmxdzzhsqkee() {
      this.bphekbpksfgkmtlhqar = null;
      this.bmgtpknmfalpylyofcw.bobwzwehhhdsnmvhjhg();
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bsyhlvelqenpiagtptt();
      this.blnkvolfmxdzzhsqkee();
   }
}
