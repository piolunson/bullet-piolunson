package com.bulletclient.client.util;

import net.minecraft.class_238;
import net.minecraft.class_243;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class bvirssefzjundvfevqr {
   private static final double bzitrxzbybtvghoilsb = 1.0E-5;
   public static final double bxnewfzecmrsxdrxwxk = 0.45;
   public static final double bqxickrvgmehqzwjvvw = 149.4;
   public static final double bthjemqedgmzennykbj = 0.9;
   private static final double bmclimvizkympxxklav = 33.615;
   public static final bvirssefzjundvfevqr.bkctflqpmnptkckehdv bsgzeywpvufsaopjkmq = new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(-33.615, -74.7, 33.615, 74.7);

   private bvirssefzjundvfevqr() {
   }

   public static bvirssefzjundvfevqr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var0, bvirssefzjundvfevqr.bkctflqpmnptkckehdv var1
   ) {
      double var2 = Math.min(1.0, Math.min(var1.width() / var0.width(), var1.height() / var0.height()));
      double var4 = var0.width() * var2 * 0.5;
      double var6 = var0.height() * var2 * 0.5;
      double var8 = Math.max(var1.left() + var4, Math.min(var0.centerX(), var1.right() - var4));
      double var10 = Math.max(var1.top() + var6, Math.min(var0.centerY(), var1.bottom() - var6));
      return new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var8 - var4, var10 - var6, var8 + var4, var10 + var6);
   }

   public static bvirssefzjundvfevqr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(Matrix4f var0, class_238 var1, class_243 var2, int var3, int var4) {
      return bkctflqpmnptkckehdv(benumylyzzmtucdkghr(var0, var1, var2, var3, var4), var3, var4);
   }

   public static bvirssefzjundvfevqr.bkctflqpmnptkckehdv benumylyzzmtucdkghr(Matrix4f var0, class_238 var1, class_243 var2, int var3, int var4) {
      if (var0 != null && var1 != null && var2 != null && var3 > 0 && var4 > 0) {
         Vector4f[] var5 = new Vector4f[8];

         for (int var6 = 0; var6 < 8; var6++) {
            var5[var6] = var0.transform(
               new Vector4f(
                  (float)(((var6 & 1) == 0 ? var1.field_1323 : var1.field_1320) - var2.field_1352),
                  (float)(((var6 & 2) == 0 ? var1.field_1322 : var1.field_1325) - var2.field_1351),
                  (float)(((var6 & 4) == 0 ? var1.field_1321 : var1.field_1324) - var2.field_1350),
                  1.0F
               )
            );
            if (!var5[var6].isFinite()) {
               return null;
            }
         }

         double var36 = Double.POSITIVE_INFINITY;
         double var8 = Double.POSITIVE_INFINITY;
         double var10 = Double.NEGATIVE_INFINITY;
         double var12 = Double.NEGATIVE_INFINITY;

         for (int var14 = 0; var14 < 8; var14++) {
            for (int var18 : new int[]{1, 2, 4}) {
               if ((var14 & var18) == 0) {
                  Vector4f var19 = var5[var14];
                  Vector4f var20 = var5[var14 | var18];
                  double var21 = 0.0;
                  double var23 = 1.0;

                  for (int var25 = 0; var25 < 3; var25++) {
                     double var26 = var25 == 0 ? var19.w + var19.z : (var25 == 1 ? var19.w - var19.z : var19.w - 1.0E-5);
                     double var28 = var25 == 0 ? var20.w + var20.z : (var25 == 1 ? var20.w - var20.z : var20.w - 1.0E-5);
                     if (var26 < 0.0 && var28 < 0.0) {
                        var21 = 1.0;
                        var23 = 0.0;
                        break;
                     }

                     if (var26 < 0.0) {
                        var21 = Math.max(var21, -var26 / (var28 - var26));
                     }

                     if (var28 < 0.0) {
                        var23 = Math.min(var23, -var26 / (var28 - var26));
                     }
                  }

                  if (!(var21 > var23)) {
                     for (double var40 : new double[]{var21, var23}) {
                        double var30 = var19.w + (var20.w - var19.w) * var40;
                        if (!(var30 < 9.9E-6)) {
                           double var32 = ((var19.x + (var20.x - var19.x) * var40) / var30 * 0.5 + 0.5) * var3;
                           double var34 = (0.5 - (var19.y + (var20.y - var19.y) * var40) / var30 * 0.5) * var4;
                           if (!Double.isFinite(var32) || !Double.isFinite(var34)) {
                              return null;
                           }

                           var36 = Math.min(var36, var32);
                           var10 = Math.max(var10, var32);
                           var8 = Math.min(var8, var34);
                           var12 = Math.max(var12, var34);
                        }
                     }
                  }
               }
            }
         }

         bvirssefzjundvfevqr.bkctflqpmnptkckehdv var37 = new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var36, var8, var10, var12);
         return bkctflqpmnptkckehdv(var37, var3, var4) == null ? null : var37;
      } else {
         return null;
      }
   }

   public static bvirssefzjundvfevqr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bvirssefzjundvfevqr.bkctflqpmnptkckehdv var0, int var1, int var2) {
      if (var0 != null
         && var1 > 0
         && var2 > 0
         && Double.isFinite(var0.left())
         && Double.isFinite(var0.top())
         && Double.isFinite(var0.right())
         && Double.isFinite(var0.bottom())) {
         double var3 = Math.max(0.0, var0.left());
         double var5 = Math.max(0.0, var0.top());
         double var7 = Math.min(var1, var0.right());
         double var9 = Math.min(var2, var0.bottom());
         return var7 > var3 && var9 > var5 ? new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var3, var5, var7, var9) : null;
      } else {
         return null;
      }
   }

   public static double btaykxshdwqketntxcm(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2) && !(var0 < 0.0) && !(var2 <= 0.0) ? Math.max(0.0, Math.min(1.0, var0 / var2)) : -1.0;
   }

   public static float bkctflqpmnptkckehdv(float var0, float var1, double var2, double var4) {
      if (Float.isFinite(var0) && Float.isFinite(var1) && Double.isFinite(var2) && Double.isFinite(var4) && !(var2 < 0.0) && !(var4 < 0.0)) {
         double var6 = var4 > 0.0 ? Math.min(1.0, var2 / var4) : 1.0;
         return var6 <= 0.075 ? 0.0F : (float)(Math.max(0.0F, Math.min(1.0F, var0)) * Math.max(0.0F, Math.min(1.0F, var1)) * var6);
      } else {
         return 0.0F;
      }
   }

   public static final class benumylyzzmtucdkghr {
      private static final double blywiksgroxnvdcmpad = 0.002;
      private static final double bufzaojwoxsddanwgts = 0.02;
      private bvirssefzjundvfevqr.bsxubcxqdnuuobulofm bmqybaycjqblckzzdib;
      private Object baqgujjydzckdzuloxi;
      private bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw placement;
      private class_243 bpcgsojemnfklhsekoq;
      private float yaw;
      private float pitch;
      private int buotnvejqeebwyeojlm;

      public bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(bvirssefzjundvfevqr.bvvjsfohvxmiundfxqx var1, class_243 var2) {
         if (this.benumylyzzmtucdkghr(var1, var2)) {
            return this.placement;
         } else {
            this.placement = var1.project(var2);
            this.bmqybaycjqblckzzdib = var1.viewport();
            this.baqgujjydzckdzuloxi = var1.cameraMode();
            this.bpcgsojemnfklhsekoq = var2;
            this.yaw = var1.yaw();
            this.pitch = var1.pitch();
            this.buotnvejqeebwyeojlm = var1.configuredFov();
            return this.placement;
         }
      }

      public boolean benumylyzzmtucdkghr(bvirssefzjundvfevqr.bvvjsfohvxmiundfxqx var1, class_243 var2) {
         return this.placement != null
            && this.bmqybaycjqblckzzdib.equals(var1.viewport())
            && this.baqgujjydzckdzuloxi == var1.cameraMode()
            && this.buotnvejqeebwyeojlm == var1.configuredFov()
            && Math.abs(Math.IEEEremainder(var1.yaw() - this.yaw, 360.0)) <= 0.02
            && Math.abs(var1.pitch() - this.pitch) <= 0.02
            && var2 != null
            && this.bpcgsojemnfklhsekoq.method_1025(var2) <= 4.0E-6;
      }
   }

   public record bfxqezogxjgsojjjzvw(
      float x, float y, float scaleX, float scaleY, bvirssefzjundvfevqr.bkctflqpmnptkckehdv canvas, bvirssefzjundvfevqr.bkctflqpmnptkckehdv body
   ) {
      public bfxqezogxjgsojjjzvw(float var1, float var2, float var3, float var4, bvirssefzjundvfevqr.bkctflqpmnptkckehdv var5) {
         this(var1, var2, var3, var4, var5, bvirssefzjundvfevqr.bsgzeywpvufsaopjkmq);
      }

      public bvirssefzjundvfevqr.bkctflqpmnptkckehdv bodyInGui() {
         return this.toGui(this.body);
      }

      public bvirssefzjundvfevqr.bkctflqpmnptkckehdv toGui(bvirssefzjundvfevqr.bkctflqpmnptkckehdv var1) {
         return new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(
            this.x + var1.left() * this.scaleX, this.y + var1.top() * this.scaleY, this.x + var1.right() * this.scaleX, this.y + var1.bottom() * this.scaleY
         );
      }
   }

   public record bkctflqpmnptkckehdv(double left, double top, double right, double bottom) {
      public double width() {
         return this.right - this.left;
      }

      public double height() {
         return this.bottom - this.top;
      }

      public double centerX() {
         return (this.left + this.right) * 0.5;
      }

      public double centerY() {
         return (this.top + this.bottom) * 0.5;
      }

      public boolean intersects(bvirssefzjundvfevqr.bkctflqpmnptkckehdv var1) {
         return this.left < var1.right && this.right > var1.left && this.top < var1.bottom && this.bottom > var1.top;
      }

      public double overlapFraction(bvirssefzjundvfevqr.bkctflqpmnptkckehdv var1) {
         if (!this.intersects(var1)) {
            return 0.0;
         } else {
            double var2 = Math.min(this.right, var1.right) - Math.max(this.left, var1.left);
            double var4 = Math.min(this.bottom, var1.bottom) - Math.max(this.top, var1.top);
            return var2 * var4 / (this.width() * this.height());
         }
      }

      public bvirssefzjundvfevqr.bkctflqpmnptkckehdv translated(double var1, double var3) {
         return new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(this.left + var1, this.top + var3, this.right + var1, this.bottom + var3);
      }
   }

   public record bsxubcxqdnuuobulofm(int width, int height, int pixelWidth, int pixelHeight, double density) {
      public bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw follow(Matrix4f var1, class_238 var2, class_243 var3) {
         if (this.width > 0 && this.height > 0 && this.pixelWidth > 0 && this.pixelHeight > 0 && Double.isFinite(this.density) && !(this.density <= 0.0)) {
            bvirssefzjundvfevqr.bkctflqpmnptkckehdv var4 = bvirssefzjundvfevqr.benumylyzzmtucdkghr(var1, var2, var3, this.width, this.height);
            if (var4 != null && bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var4, this.width, this.height) != null) {
               double var5 = var4.height() * this.pixelHeight / (this.height * 149.4);
               float var7 = (float)(var5 * this.width / this.pixelWidth);
               float var8 = (float)(var5 * this.height / this.pixelHeight);
               if (Float.isFinite(var7) && Float.isFinite(var8) && !(var7 <= 0.0F) && !(var8 <= 0.0F)) {
                  float var9 = (float)var4.left();
                  float var10 = (float)var4.top();
                  bvirssefzjundvfevqr.bkctflqpmnptkckehdv var11 = new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(
                     0.0, 0.0, var4.width() / var7, var4.height() / var8
                  );
                  bvirssefzjundvfevqr.bkctflqpmnptkckehdv var12 = new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(
                     (double)(-var9) / var7, (double)(-var10) / var8, (this.width - var9) / var7, (this.height - var10) / var8
                  );
                  return new bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw(var9, var10, var7, var8, var12, var11);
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

      public bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw place(Matrix4f var1, class_243 var2, class_243 var3) {
         if (var1 != null
            && var2 != null
            && var3 != null
            && this.width > 0
            && this.height > 0
            && this.pixelWidth > 0
            && this.pixelHeight > 0
            && Double.isFinite(this.density)
            && !(this.density <= 0.0)) {
            Vector4f var4 = var1.transform(
               new Vector4f(
                  (float)(var2.field_1352 - var3.field_1352), (float)(var2.field_1351 - var3.field_1351), (float)(var2.field_1350 - var3.field_1350), 1.0F
               )
            );
            if (var4.isFinite() && !(var4.w <= 1.0E-5) && !(Math.abs(var4.z) > var4.w)) {
               double var5 = (1.0 + (double)var4.x / var4.w) * this.pixelWidth * 0.5;
               double var7 = (1.0 - (double)var4.y / var4.w) * this.pixelHeight * 0.5;
               int var9 = fitAnchor(var5, this.pixelWidth, 94.0 * this.density, 112.0 * this.density);
               int var10 = fitAnchor(var7, this.pixelHeight, 147.0 * this.density, 210.0 * this.density);
               float var11 = (float)this.width / this.pixelWidth;
               float var12 = (float)this.height / this.pixelHeight;
               bvirssefzjundvfevqr.bkctflqpmnptkckehdv var13 = new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(
                  -var9 / this.density, -var10 / this.density, (this.pixelWidth - var9) / this.density, (this.pixelHeight - var10) / this.density
               );
               return new bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw(
                  var9 * var11, var10 * var12, (float)(this.density * var11), (float)(this.density * var12), var13
               );
            } else {
               return null;
            }
         } else {
            return null;
         }
      }

      private static int fitAnchor(double var0, int var2, double var3, double var5) {
         return var3 + var5 >= var2 ? var2 / 2 : (int)Math.round(Math.max(var3, Math.min(var0, var2 - var5)));
      }
   }

   public record bvvjsfohvxmiundfxqx(
      bvirssefzjundvfevqr.bsxubcxqdnuuobulofm viewport, Matrix4f projection, class_243 camera, float yaw, float pitch, int configuredFov, Object cameraMode
   ) {
      public bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw project(class_243 var1) {
         return this.viewport.place(this.projection, var1, this.camera);
      }
   }
}
