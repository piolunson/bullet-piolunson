package com.bulletclient.client.ui;

import com.bulletclient.client.util.bcpyxyuobgyvcxqhceh;
import com.bulletclient.client.util.bozwsxjsnkzjfjjqxeo;
import com.bulletclient.client.util.bxrvlhdblkyivcucihw;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public final class bclvscjiupdqljjgubw {
   private static final String[] bdyfanvrjjysxksuwiq = new String[]{"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};
   private final bozwsxjsnkzjfjjqxeo bytbrbfxztexknkgmjy = new bozwsxjsnkzjfjjqxeo();
   private final bozwsxjsnkzjfjjqxeo bnfnxbbximvgmgxffay = new bozwsxjsnkzjfjjqxeo();
   private class_327 bkmdscrxdekjutdjjpb;
   private int bctdponpsgrwuveygrb;

   public void bkctflqpmnptkckehdv(class_332 var1, String var2, float var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
      bkctflqpmnptkckehdv(var1, var2, bkctflqpmnptkckehdv(var1, var3, 1.0, 12, var7), var4, var5, var6, var7, var8, var9, this.bytbrbfxztexknkgmjy);
   }

   public void benumylyzzmtucdkghr(class_332 var1, String var2, float var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
      bkctflqpmnptkckehdv(var1, var2, bkctflqpmnptkckehdv(var1, var3, 0.85, 11, var7), var4, var5, var6, var7, var8, var9, this.bnfnxbbximvgmgxffay);
   }

   private static bclvscjiupdqljjgubw.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_332 var0, float var1, double var2, int var4, int var5) {
      Matrix3x2fStack var6 = var0.method_51448();
      double var7 = bbjkewvgrilmpyhnbrh();
      double var9 = Math.max(1.0E-4, Math.hypot(var6.m00(), var6.m01()) * var7);
      double var11 = bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(var2) * var7 * 8.0;
      double var13 = Math.max(var4, Math.max(var11, var1 * var9));
      int var15 = Math.max(1, (int)Math.floor(var5 * var9 - 1.0));
      int var16 = Math.min(var15, (int)Math.round(var13));
      int var17 = var16 > 48 ? 24 : Math.max(5, var16);
      class_327 var18 = class_310.method_1551().field_1772;
      class_327 var19 = var16 > 48 ? bcpyxyuobgyvcxqhceh.bfxqezogxjgsojjjzvw(var17, var18) : bcpyxyuobgyvcxqhceh.bkctflqpmnptkckehdv(var17, var18);
      if (var19 == var18) {
         var17 = 8;
      }

      return new bclvscjiupdqljjgubw.bkctflqpmnptkckehdv(var19, var17, (float)(var16 / (var9 * var17)), var9);
   }

   public int bkctflqpmnptkckehdv(class_332 var1, String var2, String var3, float var4, int var5, int var6, int var7, boolean var8) {
      bclvscjiupdqljjgubw.bkctflqpmnptkckehdv var9 = bkctflqpmnptkckehdv(var1, var4, 0.78, 10, 20);
      class_327 var10 = var9.font();
      int var11 = var10.method_1727(var2);
      float var12 = var8 ? var5 - var11 * var9.zoom() : var5;
      bkctflqpmnptkckehdv(var1, var9, var2, var12, var6 + 10, var7, true);
      if (var10 != this.bkmdscrxdekjutdjjpb) {
         this.bkmdscrxdekjutdjjpb = var10;
         this.bctdponpsgrwuveygrb = 0;

         for (String var16 : bdyfanvrjjysxksuwiq) {
            this.bctdponpsgrwuveygrb = Math.max(this.bctdponpsgrwuveygrb, var10.method_1727(var16));
         }
      }

      int var17 = 0;

      for (int var18 = 0; var18 < var3.length(); var18++) {
         char var19 = var3.charAt(var18);
         var17 += var19 >= '0' && var19 <= '9' ? this.bctdponpsgrwuveygrb : var10.method_1727(String.valueOf(var19));
      }

      return (int)Math.ceil(Math.max(var11, var17) * var9.zoom() + 1.5 / var9.pixelsPerUnit());
   }

   private static double bbjkewvgrilmpyhnbrh() {
      return Math.max(0.5, class_310.method_1551().method_22683().method_4495());
   }

   private static float bkctflqpmnptkckehdv(float var0, float var1, float var2, double var3) {
      double var5 = var2 * var3;
      return Math.abs(var5) < 1.0E-4 ? var0 : (float)(var0 + (Math.rint(var1 * var3 + var0 * var5) - var1 * var3 - var0 * var5) / var5);
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0,
      String var1,
      bclvscjiupdqljjgubw.bkctflqpmnptkckehdv var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      boolean var8,
      bozwsxjsnkzjfjjqxeo var9
   ) {
      if (var1 != null && !var1.isEmpty() && var5 > 0 && var6 > 0) {
         class_327 var10 = var2.font();
         float var11 = var2.zoom();
         double var12 = var2.pixelsPerUnit();
         double var14 = Math.min(var5 * 0.1, 1.5 / var12);
         double var16 = Math.max(0.0, (var5 - var14 * 2.0) / var11);
         int var18 = var10.method_1727(var1);
         double var19 = var9.bkctflqpmnptkckehdv(var1, var18, var16, var12 * var11, System.nanoTime(), var8);
         boolean var21 = var8 && var18 > var16;
         String var22 = var1;
         if (var18 > var16 && !var8) {
            String var23 = "…";
            int var24 = var10.method_1727(var23);
            if (var16 < var24) {
               return;
            }

            var22 = var10.method_27523(var1, (int)Math.floor(var16) - var24) + var23;
         }

         float var28 = (float)(var3 + var14 - var19 * var11);
         if (var21) {
            bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var0, var3, var4, var5, var6);
         }

         try {
            bkctflqpmnptkckehdv(var0, var2, var22, var28, var4 + var6 * 0.5F, var7, var19 == 0.0);
         } finally {
            if (var21) {
               bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var0);
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0, bclvscjiupdqljjgubw.bkctflqpmnptkckehdv var1, String var2, float var3, float var4, int var5, boolean var6
   ) {
      Matrix3x2fStack var7 = var0.method_51448();
      class_327 var8 = var1.font();
      int var9 = var1.size();
      float var10 = var1.zoom();
      int var11 = -var9 / 2;
      if (Math.abs(var7.m01()) < 1.0E-4F && Math.abs(var7.m10()) < 1.0E-4F) {
         double var12 = bbjkewvgrilmpyhnbrh();
         int var14 = var8 == class_310.method_1551().field_1772 ? var11 : bxrvlhdblkyivcucihw.brdmrfeixepxqautxdi(var9, var11);
         if (var6) {
            var3 = bkctflqpmnptkckehdv(var3, var7.m20(), var7.m00(), var12);
         }

         var4 = bkctflqpmnptkckehdv(var4 + var14 * var10, var7.m21(), var7.m11(), var12) - var14 * var10;
      }

      var7.pushMatrix();

      try {
         var7.translate(var3, var4);
         var7.scale(var10, var10);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var0, var8, var2, var9, 0, var11, var5);
      } finally {
         var7.popMatrix();
      }
   }

   private record bkctflqpmnptkckehdv(class_327 font, int size, float zoom, double pixelsPerUnit) {
   }
}
