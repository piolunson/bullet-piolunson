package com.bulletclient.client.util;

public final class bykurqvtgscargricvr {
   private final bqyxddazzmwxujpdztu bgihhlsxircvkmxpypi = new bqyxddazzmwxujpdztu();

   public bqyxddazzmwxujpdztu.benumylyzzmtucdkghr bssjifcbliuubueddkh(double var1, double var3, double var5, double var7, double var9) {
      bqyxddazzmwxujpdztu.benumylyzzmtucdkghr var11 = this.bgihhlsxircvkmxpypi.bkctflqpmnptkckehdv(var1, var3, var5, var7, 8.0, 8.0, var9, "Natural");
      if (Double.isFinite(var1 + var3 + var5 + var7 + var9) && !(var9 <= 0.0) && !(Math.abs(var3) > 90.0) && !(Math.abs(var7) > 90.0)) {
         double var12 = var9 * 1.001 + 1.0E-5;
         double var14 = Math.abs(bdfzwhievrfwaznlkmt.bxqaqxbggecehklvviz(var5 - var1)) <= var12 ? var5 : var11.yaw();
         double var16 = Math.abs(var7 - var3) <= var12 ? var7 : var11.pitch();
         return new bqyxddazzmwxujpdztu.benumylyzzmtucdkghr(var14, var16);
      } else {
         return var11;
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bgihhlsxircvkmxpypi.bobwzwehhhdsnmvhjhg();
   }
}
