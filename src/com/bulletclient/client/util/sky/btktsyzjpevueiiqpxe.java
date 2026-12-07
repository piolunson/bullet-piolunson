package com.bulletclient.client.util.sky;

import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.ByteBuffer;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_2902.class_2903;

final class btktsyzjpevueiiqpxe implements AutoCloseable {
   private static final class_2960 bnubsdenwdhbosrgebk = class_2960.method_60655("bulletclient", "reference/rain_roof");
   private class_1043 texture;
   private class_1011 bmbqnksmawfwmtjpjab;
   private Object bqvfnbleutdmpguxhqn;
   private class_243 bkxxtkxjcpakhepimhb;
   private long bbyylxwukhxvzjmigix;

   void benumylyzzmtucdkghr(class_310 var1, class_243 var2) {
      long var3 = System.nanoTime();
      if (this.bqvfnbleutdmpguxhqn != var1.field_1687
         || this.texture == null
         || this.bkxxtkxjcpakhepimhb == null
         || !(Math.abs(var2.field_1352 - this.bkxxtkxjcpakhepimhb.field_1352 - 96.0) <= 8.0)
         || !(Math.abs(var2.field_1350 - this.bkxxtkxjcpakhepimhb.field_1350 - 96.0) <= 8.0)
         || var3 - this.bbyylxwukhxvzjmigix >= 500000000L) {
         if (this.bqvfnbleutdmpguxhqn != var1.field_1687) {
            this.close();
         }

         this.bkxxtkxjcpakhepimhb = new class_243(var2.field_1352 - 96.0, var2.field_1351, var2.field_1350 - 96.0);
         this.bqvfnbleutdmpguxhqn = var1.field_1687;
         this.bbyylxwukhxvzjmigix = var3;
         boolean var5 = this.texture == null;
         class_1011 var6 = var5 ? new class_1011(96, 96, false) : this.bmbqnksmawfwmtjpjab;
         class_1043 var7 = null;

         try {
            boolean var8 = var5;

            for (int var9 = 0; var9 < 96; var9++) {
               for (int var10 = 0; var10 < 96; var10++) {
                  int var11 = (int)Math.floor(this.bkxxtkxjcpakhepimhb.field_1352 + var10 * 2);
                  int var12 = (int)Math.floor(this.bkxxtkxjcpakhepimhb.field_1350 + var9 * 2);
                  int var13 = var1.field_1687.method_8624(class_2903.field_13197, var11, var12);
                  int var14 = Math.clamp(Math.round(var13 - (float)this.bkxxtkxjcpakhepimhb.field_1351) + 128, 0, 255);
                  int var15 = 0xFF000000 | var14 << 16 | var14 << 8 | var14;
                  if (var5 || var6.method_61940(var10, var9) != var15) {
                     var6.method_61941(var10, var9, var15);
                     var8 = true;
                  }
               }
            }

            if (var5) {
               var7 = new class_1043(() -> "Bullet rain roof", var6);
               var1.method_1531().method_4616(bnubsdenwdhbosrgebk, var7);
               this.texture = var7;
               this.bmbqnksmawfwmtjpjab = var6;
            } else if (var8) {
               this.texture.method_4524();
            }
         } catch (LinkageError | RuntimeException var16) {
            if (var5) {
               if (var7 != null) {
                  var7.close();
               } else {
                  var6.close();
               }
            }

            this.close();
            throw var16;
         }
      }
   }

   GpuTextureView bylvongaelxygqxdqtu() {
      return this.texture.method_71659();
   }

   void bfxqezogxjgsojjjzvw(ByteBuffer var1, int var2) {
      var1.putFloat(var2, (float)this.bkxxtkxjcpakhepimhb.field_1352)
         .putFloat(var2 + 4, (float)this.bkxxtkxjcpakhepimhb.field_1350)
         .putFloat(var2 + 8, (float)this.bkxxtkxjcpakhepimhb.field_1351)
         .putFloat(var2 + 12, 1.0F);
   }

   public void close() {
      if (this.texture != null) {
         class_310.method_1551().method_1531().method_4615(bnubsdenwdhbosrgebk);
      }

      this.texture = null;
      this.bmbqnksmawfwmtjpjab = null;
      this.bqvfnbleutdmpguxhqn = null;
      this.bkxxtkxjcpakhepimhb = null;
      this.bbyylxwukhxvzjmigix = 0L;
   }
}
