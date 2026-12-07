package com.bulletclient.client.util;

import java.lang.ref.WeakReference;
import org.joml.Matrix4f;

public final class bzdpibmjfwpbmhfeopr {
   public static final double bxhdkbcssyicvhmfmym = 1.0;
   public static final int bvjmpuefbsmniusbzmk = 16;
   public static final int baxhplemopzjxkwvtde = 24;
   private static final double bsjfcafumwmlvtprggj = 0.92;
   private static final double bqdtjwwolidkrcvipan = 0.085;
   private WeakReference<Object> beefrocldcposijvmzv = new WeakReference(null);
   private WeakReference<Object> bbejpqyumlqlypaxmso = new WeakReference(null);
   private Object perspective;
   private Matrix4f byhwtvrofhwvwusbdly;
   private Matrix4f blziwexvolfyvrulzmd;
   private double blxukksxebakfrxoidz;
   private double bxhkstxvivcvcytnsxb;
   private double bxuspiqzwhmubyhhirz;
   private long bxolkndflcktcwfxvui;
   private int width;
   private int height;
   private double bzvngtmyozvasnwarzp;
   private double bzrxavjhwihhvlvtuyw;

   public void bobwzwehhhdsnmvhjhg() {
      this.beefrocldcposijvmzv.clear();
      this.bbejpqyumlqlypaxmso.clear();
      this.perspective = null;
      this.byhwtvrofhwvwusbdly = null;
      this.blziwexvolfyvrulzmd = null;
      this.bxolkndflcktcwfxvui = 0L;
      this.bzvngtmyozvasnwarzp = 0.0;
      this.bzrxavjhwihhvlvtuyw = 0.0;
   }

   public bzdpibmjfwpbmhfeopr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      Object var1,
      Object var2,
      Object var3,
      Matrix4f var4,
      Matrix4f var5,
      double var6,
      double var8,
      double var10,
      int var12,
      int var13,
      long var14,
      double var16,
      double var18,
      double var20
   ) {
      if (var1 != null
         && var2 != null
         && var12 > 0
         && var13 > 0
         && bfxqezogxjgsojjjzvw(var4)
         && bfxqezogxjgsojjjzvw(var5)
         && Double.isFinite(var6 + var8 + var10)
         && Double.isFinite(var16 + var18 + var20)) {
         Matrix4f var22 = new Matrix4f(var4).mul(var5);
         float var23 = var22.determinant();
         if (var22.isFinite() && Float.isFinite(var23) && !(Math.abs(var23) < 1.0E-12F)) {
            double var24 = (var14 - this.bxolkndflcktcwfxvui) / 1.0E9;
            double var26 = var6 - this.blxukksxebakfrxoidz;
            double var28 = var8 - this.bxhkstxvivcvcytnsxb;
            double var30 = var10 - this.bxuspiqzwhmubyhhirz;
            boolean var32 = this.byhwtvrofhwvwusbdly == null
               || this.beefrocldcposijvmzv.get() != var1
               || this.bbejpqyumlqlypaxmso.get() != var2
               || this.perspective != var3
               || this.width != var12
               || this.height != var13
               || var24 < 5.0E-4
               || var24 > 0.12
               || var26 * var26 + var28 * var28 + var30 * var30 > 64.0
               || this.blziwexvolfyvrulzmd != null
                  && var5.m02() * this.blziwexvolfyvrulzmd.m02() + var5.m12() * this.blziwexvolfyvrulzmd.m12() + var5.m22() * this.blziwexvolfyvrulzmd.m22()
                     < 0.342;
            Matrix4f var33 = this.byhwtvrofhwvwusbdly;
            if (this.beefrocldcposijvmzv.get() != var1) {
               this.beefrocldcposijvmzv = new WeakReference(var1);
            }

            if (this.bbejpqyumlqlypaxmso.get() != var2) {
               this.bbejpqyumlqlypaxmso = new WeakReference(var2);
            }

            this.perspective = var3;
            this.width = var12;
            this.height = var13;
            this.bxolkndflcktcwfxvui = var14;
            this.blxukksxebakfrxoidz = var6;
            this.bxhkstxvivcvcytnsxb = var8;
            this.bxuspiqzwhmubyhhirz = var10;
            this.byhwtvrofhwvwusbdly = var22;
            this.blziwexvolfyvrulzmd = new Matrix4f(var5);
            if (var32) {
               this.bzvngtmyozvasnwarzp = 0.0;
               this.bzrxavjhwihhvlvtuyw = 0.0;
               return null;
            } else {
               double var34 = Math.clamp(var16, 0.0, 1.5);
               this.bzvngtmyozvasnwarzp = var34 + (this.bzvngtmyozvasnwarzp - var34) * Math.exp(-var24 / 0.045);
               this.bzrxavjhwihhvlvtuyw = this.bzrxavjhwihhvlvtuyw == 0.0 ? var24 : var24 + (this.bzrxavjhwihhvlvtuyw - var24) * Math.exp(-var24 / 0.085);
               if (!(var34 <= 0.0) && (!var22.equals(var33, 1.0E-6F) || !(var26 * var26 + var28 * var28 + var30 * var30 < 1.0E-12))) {
                  Matrix4f var36 = new Matrix4f(var22).invert();
                  if (!bfxqezogxjgsojjjzvw(var36)) {
                     this.bobwzwehhhdsnmvhjhg();
                     return null;
                  } else {
                     double var37 = Math.min(Math.clamp(var18, 2.0, 32.0) * 0.001, this.bzrxavjhwihhvlvtuyw * 0.92);
                     float var39 = (float)(Math.min(var37 / var24, 1.0) * this.bzvngtmyozvasnwarzp);
                     double var40 = var13 / 1080.0;
                     float var42 = (float)Math.clamp(Math.clamp(var20, 2.0, 64.0) * var40, 1.0, 64.0);
                     float var43 = (float)Math.clamp(0.35 * var40, 0.2, 0.9);
                     return new bzdpibmjfwpbmhfeopr.bkctflqpmnptkckehdv(
                        var36, var33, (float)var26, (float)var28, (float)var30, var39, var42, var43, var4.m22(), var4.m32()
                     );
                  }
               } else {
                  return null;
               }
            }
         } else {
            this.bobwzwehhhdsnmvhjhg();
            return null;
         }
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return null;
      }
   }

   private static boolean bfxqezogxjgsojjjzvw(Matrix4f var0) {
      return var0 != null && var0.isFinite();
   }

   public record bkctflqpmnptkckehdv(
      Matrix4f inverse,
      Matrix4f previous,
      float dx,
      float dy,
      float dz,
      float exposure,
      float maximumPixels,
      float thresholdPixels,
      float projectionA,
      float projectionB
   ) {
   }
}
