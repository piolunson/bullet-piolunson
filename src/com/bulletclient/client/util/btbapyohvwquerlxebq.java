package com.bulletclient.client.util;

import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class btbapyohvwquerlxebq {
   private double yawError;
   private double bruxsejclgvaahhlxgy;
   private class_243 boeepjlzkixpnqhwgsl;
   private int bylfeoeildpfrivbtef = -1;
   private float bbuxcktcobikjhxkfph = Float.NaN;

   public btbapyohvwquerlxebq.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(float var1, int var2, float var3, float var4, float var5, float var6) {
      if (!Float.isFinite(var1 + var3 + var4 + var5 + var6)) {
         return new btbapyohvwquerlxebq.bkctflqpmnptkckehdv(var3, var4);
      } else {
         if (this.bylfeoeildpfrivbtef < 0
            || !Float.isFinite(this.bbuxcktcobikjhxkfph)
            || Math.abs(class_3532.method_15393(var1 - this.bbuxcktcobikjhxkfph)) > 5.0F) {
            this.yawError = 0.0;
            this.bruxsejclgvaahhlxgy = 0.0;
            this.boeepjlzkixpnqhwgsl = null;
         }

         this.bylfeoeildpfrivbtef = var2;
         this.bbuxcktcobikjhxkfph = var1;
         float var7 = var3 + class_3532.method_15393(var1 + var2 * 45.0F - var3);
         if (var6 <= 0.0F) {
            return new btbapyohvwquerlxebq.bkctflqpmnptkckehdv(var7, class_3532.method_15363(var5, -90.0F, 90.0F));
         } else {
            float var8 = class_3532.method_15393(var7 - var3);
            float var9 = btktsyzjpevueiiqpxe(var3, var3 + (float)Math.floor(var8 / var6) * var6, var6);
            float var10 = btktsyzjpevueiiqpxe(var3, var3 + (float)Math.ceil(var8 / var6) * var6, var6);
            double var11 = class_3532.method_15393(var9 - var7);
            double var13 = class_3532.method_15393(var10 - var7);
            float var15 = Math.abs(this.yawError + var11) <= Math.abs(this.yawError + var13) ? var9 : var10;
            float var16 = class_3532.method_15363(var4 + Math.round((var5 - var4) / var6) * var6, -90.0F, 90.0F);
            return new btbapyohvwquerlxebq.bkctflqpmnptkckehdv(var15, var16);
         }
      }
   }

   public btbapyohvwquerlxebq.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(float var1, int var2, float var3, float var4, float var5, float var6, boolean var7) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var7 ? var5 : var4, var6);
   }

   private static float btktsyzjpevueiiqpxe(float var0, float var1, float var2) {
      return var0 + Math.round(class_3532.method_15393(var1 - var0) / var2) * var2;
   }

   public btbapyohvwquerlxebq.bkctflqpmnptkckehdv benumylyzzmtucdkghr(float var1, int var2, float var3, float var4, float var5, float var6) {
      double var7 = this.yawError;
      double var9 = this.bruxsejclgvaahhlxgy;
      class_243 var11 = this.boeepjlzkixpnqhwgsl;
      int var12 = this.bylfeoeildpfrivbtef;
      float var13 = this.bbuxcktcobikjhxkfph;

      btbapyohvwquerlxebq.bkctflqpmnptkckehdv var14;
      try {
         var14 = this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6);
      } finally {
         this.yawError = var7;
         this.bruxsejclgvaahhlxgy = var9;
         this.boeepjlzkixpnqhwgsl = var11;
         this.bylfeoeildpfrivbtef = var12;
         this.bbuxcktcobikjhxkfph = var13;
      }

      return var14;
   }

   public void bfxqezogxjgsojjjzvw(float var1, int var2, float var3) {
      if (Float.isFinite(var1 + var3)) {
         this.yawError = this.yawError + class_3532.method_15393(var3 - (var1 + var2 * 45.0F));
      }
   }

   public void btewvctgzwuxdhjclwb(class_243 var1, class_243 var2) {
      if (var1 != null && var2 != null && Double.isFinite(var1.field_1352 + var1.field_1350 + var2.field_1352 + var2.field_1350)) {
         if (this.boeepjlzkixpnqhwgsl != null && this.boeepjlzkixpnqhwgsl.method_1026(var2) < Math.cos(Math.toRadians(5.0))) {
            this.yawError = this.bruxsejclgvaahhlxgy = 0.0;
         }

         this.boeepjlzkixpnqhwgsl = var2;
         double var3 = Math.sqrt(var1.field_1352 * var1.field_1352 + var1.field_1350 * var1.field_1350);
         if (var3 > 1.0) {
            this.bobwzwehhhdsnmvhjhg();
         } else if (!(var3 < 1.0E-8) && !(var2.method_37268() < 0.5)) {
            this.bruxsejclgvaahhlxgy = this.bruxsejclgvaahhlxgy + (var2.field_1352 * var1.field_1350 - var2.field_1350 * var1.field_1352);
            this.yawError = Math.toDegrees(Math.atan2(this.bruxsejclgvaahhlxgy, Math.max(0.03, var3)));
         }
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.yawError = this.bruxsejclgvaahhlxgy = 0.0;
      this.boeepjlzkixpnqhwgsl = null;
      this.bylfeoeildpfrivbtef = -1;
      this.bbuxcktcobikjhxkfph = Float.NaN;
   }

   public record bkctflqpmnptkckehdv(float yaw, float pitch) {
   }
}
