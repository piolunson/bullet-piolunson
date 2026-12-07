package com.bulletclient.client.util.sky;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_9799;
import net.minecraft.class_9801;

public final class bjbuqboszjjecjhwvtr implements AutoCloseable {
   private static final float bugsvsewaerdfnnullb = 100.0F;
   private final GpuBuffer bdmflmoxtfcdwmiriib;
   private final int butgdsymdqyavjyungm;

   public bjbuqboszjjecjhwvtr() {
      class_9799 var1 = class_9799.method_72201(class_290.field_1575.getVertexSize() * 24);

      try {
         class_287 var2 = new class_287(var1, class_5596.field_27382, class_290.field_1575);

         for (int var3 = 0; var3 < 6; var3++) {
            float[] var4 = bxncoqjatpdqxpxgouc.buorvgnxbbbvqhnhvju[var3];
            float var5 = var3 % 3 / 3.0F;
            float var6 = var3 / 3 / 2.0F;
            float var7 = var5 + 0.33333334F;
            float var8 = var6 + 0.5F;
            var2.method_22912(var4[0] * 100.0F, var4[1] * 100.0F, var4[2] * 100.0F).method_22913(var5, var6).method_39415(-1);
            var2.method_22912(var4[3] * 100.0F, var4[4] * 100.0F, var4[5] * 100.0F).method_22913(var5, var8).method_39415(-1);
            var2.method_22912(var4[6] * 100.0F, var4[7] * 100.0F, var4[8] * 100.0F).method_22913(var7, var8).method_39415(-1);
            var2.method_22912(var4[9] * 100.0F, var4[10] * 100.0F, var4[11] * 100.0F).method_22913(var7, var6).method_39415(-1);
         }

         class_9801 var13 = var2.method_60800();

         try {
            this.butgdsymdqyavjyungm = var13.method_60822().comp_751();
            this.bdmflmoxtfcdwmiriib = RenderSystem.getDevice().createBuffer(() -> "bullet ambience preview cube", 40, var13.method_60818());
         } catch (Throwable var11) {
            if (var13 != null) {
               try {
                  var13.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (var13 != null) {
            var13.close();
         }
      } catch (Throwable var12) {
         if (var1 != null) {
            try {
               var1.close();
            } catch (Throwable var9) {
               var12.addSuppressed(var9);
            }
         }

         throw var12;
      }

      if (var1 != null) {
         var1.close();
      }
   }

   public GpuBuffer bsdndfmxzopiluwhgpq() {
      return this.bdmflmoxtfcdwmiriib;
   }

   public int bmtwiphtuufidyrbzpw() {
      return this.butgdsymdqyavjyungm;
   }

   public void close() {
      this.bdmflmoxtfcdwmiriib.close();
   }
}
