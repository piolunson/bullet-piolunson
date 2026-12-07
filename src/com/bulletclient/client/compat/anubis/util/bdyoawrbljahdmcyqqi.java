package com.bulletclient.client.compat.anubis.util;

import com.bulletclient.client.mixin.AnubisGameRendererFovAccessor;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.joml.Vector3fc;

@Environment(EnvType.CLIENT)
public final class bdyoawrbljahdmcyqqi {
   private static final double bmzqrxjvpcuhldmcxir = 0.05;
   private final class_243 bawvtffadfcpkbrhvbi;
   private final Vector3fc bfimlireiifagsinjtg;
   private final double bokimfcussvjxalrpgh;

   private bdyoawrbljahdmcyqqi(class_243 var1, Vector3fc var2, double var3) {
      this.bawvtffadfcpkbrhvbi = var1;
      this.bfimlireiifagsinjtg = var2;
      this.bokimfcussvjxalrpgh = var3;
   }

   public static bdyoawrbljahdmcyqqi bhxqotgssmnhsolyerz(float var0) {
      class_4184 var1 = class_310.method_1551().field_1773.method_19418();
      return new bdyoawrbljahdmcyqqi(var1.method_71156(), var1.method_19335(), bjbuqboszjjecjhwvtr(var0));
   }

   public static double bjbuqboszjjecjhwvtr(float var0) {
      class_310 var1 = class_310.method_1551();
      class_4184 var2 = var1.field_1773.method_19418();
      float var3 = ((AnubisGameRendererFovAccessor)var1.field_1773).anubis$getFov(var2, var0, true);
      return 2.0 * Math.tan(Math.toRadians(var3) * 0.5) / Math.max(1, var1.method_22683().method_4506());
   }

   public static bdyoawrbljahdmcyqqi bkctflqpmnptkckehdv(class_243 var0, Vector3fc var1, double var2) {
      return new bdyoawrbljahdmcyqqi(var0, var1, var2);
   }

   public void bkctflqpmnptkckehdv(class_243 var1, class_243 var2, int var3, float var4) {
      this.bkctflqpmnptkckehdv(var1.field_1352, var1.field_1351, var1.field_1350, var2.field_1352, var2.field_1351, var2.field_1350, var3, var4);
   }

   public void bkctflqpmnptkckehdv(double var1, double var3, double var5, double var7, double var9, double var11, int var13, float var14) {
      double var15 = this.bkctflqpmnptkckehdv(var1, var3, var5);
      double var17 = this.bkctflqpmnptkckehdv(var7, var9, var11);
      if (!(var15 < 0.05) || !(var17 < 0.05)) {
         if (var15 < 0.05) {
            double var19 = (0.05 - var15) / (var17 - var15);
            var1 += (var7 - var1) * var19;
            var3 += (var9 - var3) * var19;
            var5 += (var11 - var5) * var19;
            var15 = 0.05;
         } else if (var17 < 0.05) {
            double var45 = (0.05 - var17) / (var15 - var17);
            var7 += (var1 - var7) * var45;
            var9 += (var3 - var9) * var45;
            var11 += (var5 - var11) * var45;
            var17 = 0.05;
         }

         double var46 = var1 - this.bawvtffadfcpkbrhvbi.field_1352;
         double var21 = var3 - this.bawvtffadfcpkbrhvbi.field_1351;
         double var23 = var5 - this.bawvtffadfcpkbrhvbi.field_1350;
         double var25 = var7 - var1;
         double var27 = var9 - var3;
         double var29 = var11 - var5;
         double var31 = var21 * var29 - var23 * var27;
         double var33 = var23 * var25 - var46 * var29;
         double var35 = var46 * var27 - var21 * var25;
         double var37 = Math.sqrt(var31 * var31 + var33 * var33 + var35 * var35);
         if (!(var37 < 1.0E-9)) {
            double var39 = var14 * 0.5 * this.bokimfcussvjxalrpgh / var37;
            double var41 = var39 * var15;
            double var43 = var39 * var17;
            bzujzkwqutjsgvveokp.bhxqotgssmnhsolyerz(true)
               .benumylyzzmtucdkghr(
                  var1 + var31 * var41,
                  var3 + var33 * var41,
                  var5 + var35 * var41,
                  var7 + var31 * var43,
                  var9 + var33 * var43,
                  var11 + var35 * var43,
                  var7 - var31 * var43,
                  var9 - var33 * var43,
                  var11 - var35 * var43,
                  var1 - var31 * var41,
                  var3 - var33 * var41,
                  var5 - var35 * var41,
                  var13
               );
         }
      }
   }

   public void bkctflqpmnptkckehdv(class_238 var1, int var2, float var3) {
      double var4 = var1.field_1323;
      double var6 = var1.field_1322;
      double var8 = var1.field_1321;
      double var10 = var1.field_1320;
      double var12 = var1.field_1325;
      double var14 = var1.field_1324;

      for (double var19 : new double[]{var6, var12}) {
         this.bkctflqpmnptkckehdv(new class_243(var4, var19, var8), new class_243(var10, var19, var8), var2, var3);
         this.bkctflqpmnptkckehdv(new class_243(var10, var19, var8), new class_243(var10, var19, var14), var2, var3);
         this.bkctflqpmnptkckehdv(new class_243(var10, var19, var14), new class_243(var4, var19, var14), var2, var3);
         this.bkctflqpmnptkckehdv(new class_243(var4, var19, var14), new class_243(var4, var19, var8), var2, var3);
      }

      this.bkctflqpmnptkckehdv(new class_243(var4, var6, var8), new class_243(var4, var12, var8), var2, var3);
      this.bkctflqpmnptkckehdv(new class_243(var10, var6, var8), new class_243(var10, var12, var8), var2, var3);
      this.bkctflqpmnptkckehdv(new class_243(var10, var6, var14), new class_243(var10, var12, var14), var2, var3);
      this.bkctflqpmnptkckehdv(new class_243(var4, var6, var14), new class_243(var4, var12, var14), var2, var3);
   }

   private double bkctflqpmnptkckehdv(double var1, double var3, double var5) {
      return (var1 - this.bawvtffadfcpkbrhvbi.field_1352) * this.bfimlireiifagsinjtg.x()
         + (var3 - this.bawvtffadfcpkbrhvbi.field_1351) * this.bfimlireiifagsinjtg.y()
         + (var5 - this.bawvtffadfcpkbrhvbi.field_1350) * this.bfimlireiifagsinjtg.z();
   }
}
