package com.bulletclient.client.util;

public final class bdibcdiylgblhqvgqrd {
   public static final double bsbnztpnicrtctedzlr = 0.99F;
   public static final double bofprhkgyrognfxihye = 0.8F;
   public static final double bodmwrbgdkpkvpcqfka = 0.05;
   public static final double boxinmkiprgamgwvdtr = 0.5;
   public static final double brszoqobehupmjshxns = 0.0172275;
   public static final double banxtpjaeoyjaavzpdu = 0.25;

   private bdibcdiylgblhqvgqrd() {
   }

   private static double bsyfbbcmziiejvzepzp(double var0) {
      return var0 * var0;
   }

   public static bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx[] bsxdqsmvmvjnsafnbtz() {
      bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx[] var0 = new bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx[9];
      var0[0] = new bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx(0.0, 0.0, 0.0);

      for (int var1 = 0; var1 < 8; var1++) {
         var0[var1 + 1] = new bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx(
            (var1 & 1) == 0 ? -0.0172275 : 0.0172275, (var1 & 2) == 0 ? -0.0172275 : 0.0172275, (var1 & 4) == 0 ? -0.0172275 : 0.0172275
         );
      }

      return var0;
   }

   public static bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      float var0, float var1, bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var2, boolean var3, bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var4
   ) {
      double var5 = Math.toRadians(var0);
      double var7 = Math.toRadians(var1);
      double var9 = -Math.sin(var5) * Math.cos(var7);
      double var11 = -Math.sin(Math.toRadians(var1 - 20.0));
      double var13 = Math.cos(var5) * Math.cos(var7);
      double var15 = Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13);
      bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var17 = new bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx(var9 / var15, var11 / var15, var13 / var15)
         .add(var4)
         .scale(0.5);
      return var17.add(new bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx(var2.x, var3 ? 0.0 : var2.y, var2.z));
   }

   public static bdibcdiylgblhqvgqrd.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var0, bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var1, bdibcdiylgblhqvgqrd.bsxubcxqdnuuobulofm var2, int var3
   ) {
      bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var4 = var0;

      for (int var5 = 1; var5 <= var3; var5++) {
         var1 = new bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx(var1.x, var1.y - 0.05, var1.z).scale(var2.benumylyzzmtucdkghr(var4) ? 0.8F : 0.99F);
         bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var6 = var4.add(var1);
         bdibcdiylgblhqvgqrd.benumylyzzmtucdkghr var7 = var2.bkctflqpmnptkckehdv(var4, var6, var5);
         if (var7 != null) {
            return new bdibcdiylgblhqvgqrd.bfxqezogxjgsojjjzvw(var7.position, var5, var7.entity);
         }

         var4 = var6;
      }

      return null;
   }

   public static double bqrxejadqphhzhnpirb(int var0) {
      return Math.max(0.0, Math.min(0.3, (var0 - 2) / 20.0));
   }

   public static bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var0) {
      return new bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv(var0.x - 0.125, var0.y, var0.z - 0.125, var0.x + 0.125, var0.y + 0.25, var0.z + 0.125);
   }

   public static double bkctflqpmnptkckehdv(bdibcdiylgblhqvgqrd.bfxqezogxjgsojjjzvw var0, bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv var1) {
      if (var0 == null) {
         return 0.0;
      } else {
         bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv var2 = bfxqezogxjgsojjjzvw(var0.position);
         if (!var2.inflate(4.0, 2.0, 4.0).intersects(var1)) {
            return 0.0;
         } else {
            bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv var3 = var1.inflate(bqrxejadqphhzhnpirb(var0.ticks));
            double var4 = Math.sqrt(
               bsyfbbcmziiejvzepzp(bdyoawrbljahdmcyqqi(var2.minX, var2.maxX, var3.minX, var3.maxX))
                  + bsyfbbcmziiejvzepzp(bdyoawrbljahdmcyqqi(var2.minY, var2.maxY, var3.minY, var3.maxY))
                  + bsyfbbcmziiejvzepzp(bdyoawrbljahdmcyqqi(var2.minZ, var2.maxZ, var3.minZ, var3.maxZ))
            );
            return var4 < 4.0 ? 1.0 - var4 / 4.0 : 0.0;
         }
      }
   }

   private static double bdyoawrbljahdmcyqqi(double var0, double var2, double var4, double var6) {
      return Math.max(0.0, Math.max(var4 - var2, var0 - var6));
   }

   public record benumylyzzmtucdkghr(bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx position, Object entity) {
   }

   public record bfxqezogxjgsojjjzvw(bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx position, int ticks, Object entity) {
   }

   public record bkctflqpmnptkckehdv(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
      public bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv inflate(double var1) {
         return new bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv(
            this.minX - var1, this.minY - var1, this.minZ - var1, this.maxX + var1, this.maxY + var1, this.maxZ + var1
         );
      }

      public bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv inflate(double var1, double var3, double var5) {
         return new bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv(
            this.minX - var1, this.minY - var3, this.minZ - var5, this.maxX + var1, this.maxY + var3, this.maxZ + var5
         );
      }

      public bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv move(bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var1) {
         return new bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv(
            this.minX + var1.x, this.minY + var1.y, this.minZ + var1.z, this.maxX + var1.x, this.maxY + var1.y, this.maxZ + var1.z
         );
      }

      public boolean intersects(bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv var1) {
         return this.maxX > var1.minX
            && this.minX < var1.maxX
            && this.maxY > var1.minY
            && this.minY < var1.maxY
            && this.maxZ > var1.minZ
            && this.minZ < var1.maxZ;
      }
   }

   public interface bsxubcxqdnuuobulofm {
      boolean benumylyzzmtucdkghr(bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var1);

      bdibcdiylgblhqvgqrd.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
         bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var1, bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var2, int var3
      );
   }

   public record bvvjsfohvxmiundfxqx(double x, double y, double z) {
      public bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx add(bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var1) {
         return new bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx(this.x + var1.x, this.y + var1.y, this.z + var1.z);
      }

      public bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx scale(double var1) {
         return new bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx(this.x * var1, this.y * var1, this.z * var1);
      }

      public double distanceSquared(bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var1) {
         return bdibcdiylgblhqvgqrd.bsyfbbcmziiejvzepzp(this.x - var1.x)
            + bdibcdiylgblhqvgqrd.bsyfbbcmziiejvzepzp(this.y - var1.y)
            + bdibcdiylgblhqvgqrd.bsyfbbcmziiejvzepzp(this.z - var1.z);
      }
   }
}
