package com.bulletclient.client.util;

public final class btxzuiqqmmlveplkuvt {
   public static final int bryypejcpypqeroxgqq = 2048;
   public static final int bkcqodmrefmprlfyfqh = 6144;
   private static final btxzuiqqmmlveplkuvt.benumylyzzmtucdkghr[] bdrkhjvfkcqhixemyvi = btxzuiqqmmlveplkuvt.benumylyzzmtucdkghr.values();
   private static final double baraelvugmjlzmucbbz = Math.PI * 2;
   private static final btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw baqhckhhyiadwnugolh = new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(-0.35, 0.8, 0.45).unit();

   private btxzuiqqmmlveplkuvt() {
   }

   public static btxzuiqqmmlveplkuvt.benumylyzzmtucdkghr bmyfemfxfasanleibfs(String var0) {
      for (btxzuiqqmmlveplkuvt.benumylyzzmtucdkghr var4 : bdrkhjvfkcqhixemyvi) {
         if (var4.label.equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   public static String[] bjmgdewlwmelijbjdhk() {
      String[] var0 = new String[4 + bdrkhjvfkcqhixemyvi.length];
      System.arraycopy(new String[]{"Wisps", "Helix", "Halo", "Drift"}, 0, var0, 0, 4);

      for (int var1 = 0; var1 < bdrkhjvfkcqhixemyvi.length; var1++) {
         var0[var1 + 4] = bdrkhjvfkcqhixemyvi[var1].label;
      }

      return var0;
   }

   public static boolean blcsokaikwksabgyjem(String var0) {
      return "Wisps".equals(var0) || "Helix".equals(var0) || "Halo".equals(var0) || "Drift".equals(var0) || bmyfemfxfasanleibfs(var0) != null;
   }

   public static void bkctflqpmnptkckehdv(
      bgolqzmnimxmyfggbns var0,
      bgolqzmnimxmyfggbns var1,
      btxzuiqqmmlveplkuvt.benumylyzzmtucdkghr var2,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var3,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      int var14,
      int var15
   ) {
      if (var0 != null) {
         var0.bupjcdexpmkvgzzrtxp();
      }

      if (var1 != null) {
         var1.bupjcdexpmkvgzzrtxp();
      }

      if (var0 != null
         && var1 != null
         && var2 != null
         && var3 != null
         && var14 >>> 24 != 0
         && Double.isFinite(var4 + var6 + var8 + var10 + var12)
         && Double.isFinite(var3.x() + var3.y() + var3.z() + var3.rightX() + var3.rightY() + var3.rightZ() + var3.upX() + var3.upY() + var3.upZ())
         && !(var4 <= 0.0)
         && !(var6 <= 0.0)
         && !(var10 <= 0.0)) {
         btxzuiqqmmlveplkuvt.bkctflqpmnptkckehdv var16 = new btxzuiqqmmlveplkuvt.bkctflqpmnptkckehdv(
            var0,
            var1,
            var3,
            Math.clamp(var4, 0.15, 3.5),
            Math.clamp(var6, 0.25, 4.0),
            Math.IEEEremainder(var8, Math.PI * 2),
            Math.clamp(var10, 0.35, 1.75),
            Math.clamp(var12, 0.0, 1.5),
            var14,
            Math.clamp(var15, 0, 2)
         );
         switch (var2) {
            case PRISM_BLOOM:
               var16.brcgzyqhfxdbhqszjyv();
               break;
            case KINETIC_TILES:
               var16.bmzfdoliazvdrrgzgpt();
         }
      }
   }

   public static enum benumylyzzmtucdkghr {
      PRISM_BLOOM("Prism Bloom"),
      KINETIC_TILES("Kinetic Tiles");

      private final String label;

      private benumylyzzmtucdkghr(String var3) {
         this.label = var3;
      }

      public String label() {
         return this.label;
      }
   }

   private record bfxqezogxjgsojjjzvw(double x, double y, double z) {
      btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw add(btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1) {
         return new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(this.x + var1.x, this.y + var1.y, this.z + var1.z);
      }

      btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw sub(btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1) {
         return new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(this.x - var1.x, this.y - var1.y, this.z - var1.z);
      }

      btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw mul(double var1) {
         return new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(this.x * var1, this.y * var1, this.z * var1);
      }

      double dot(btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1) {
         return this.x * var1.x + this.y * var1.y + this.z * var1.z;
      }

      btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw cross(btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1) {
         return new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(
            this.y * var1.z - this.z * var1.y, this.z * var1.x - this.x * var1.z, this.x * var1.y - this.y * var1.x
         );
      }

      btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw unit() {
         double var1 = Math.sqrt(this.dot(this));
         return var1 > 1.0E-9 ? this.mul(1.0 / var1) : new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(1.0, 0.0, 0.0);
      }
   }

   private static final class bkctflqpmnptkckehdv {
      final bgolqzmnimxmyfggbns bowupkxnafdrjqnntne;
      final bgolqzmnimxmyfggbns buoagdtbgypltcvrkhg;
      final bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr bamidjopdpvldysvwoj;
      final btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw btbiuhwfukhwwylaxjl;
      final double blvkgetnymesqhwugml;
      final double baqgivgymftbtihbnnu;
      final double bsaygccozdcnqctrzci;
      final double btdlltnxchgvjfapqgd;
      final double bfxiaikwwzwzynbzfit;
      final int bvhqhzdbuqoioxybkhd;
      final int boyeuswghixytkllnge;

      bkctflqpmnptkckehdv(
         bgolqzmnimxmyfggbns var1,
         bgolqzmnimxmyfggbns var2,
         bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var3,
         double var4,
         double var6,
         double var8,
         double var10,
         double var12,
         int var14,
         int var15
      ) {
         this.bowupkxnafdrjqnntne = var1;
         this.buoagdtbgypltcvrkhg = var2;
         this.bamidjopdpvldysvwoj = var3;
         this.btbiuhwfukhwwylaxjl = new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(var3.x(), var3.y(), var3.z());
         this.blvkgetnymesqhwugml = var4;
         this.baqgivgymftbtihbnnu = var6;
         this.bsaygccozdcnqctrzci = var8;
         this.btdlltnxchgvjfapqgd = var10;
         this.bfxiaikwwzwzynbzfit = var12;
         this.bvhqhzdbuqoioxybkhd = var14;
         this.boyeuswghixytkllnge = var15;
      }

      int bpywisneejwqpwojmfi(double var1, double var3) {
         int var5 = (int)Math.round((this.bvhqhzdbuqoioxybkhd >>> 24) * Math.clamp(var3, 0.0, 1.0));
         int var6 = (int)Math.clamp((this.bvhqhzdbuqoioxybkhd >>> 16 & 0xFF) * var1, 0.0, 255.0);
         int var7 = (int)Math.clamp((this.bvhqhzdbuqoioxybkhd >>> 8 & 0xFF) * var1, 0.0, 255.0);
         int var8 = (int)Math.clamp((this.bvhqhzdbuqoioxybkhd & 0xFF) * var1, 0.0, 255.0);
         return var5 << 24 | var6 << 16 | var7 << 8 | var8;
      }

      void bkctflqpmnptkckehdv(
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1,
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var2,
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var3,
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var4,
         boolean var5
      ) {
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var6 = var3.sub(var2).cross(var4.sub(var2));
         if (!(var6.dot(var6) < 1.0E-14)) {
            btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var7 = var2.add(var3).add(var4).mul(0.3333333333333333);
            if (var6.dot(var7.sub(var1)) < 0.0) {
               btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var8 = var3;
               var3 = var4;
               var4 = var8;
               var6 = var6.mul(-1.0);
            }

            if (!(var6.dot(this.btbiuhwfukhwwylaxjl.sub(var7)) <= 0.0) && this.bowupkxnafdrjqnntne.size() < 2048) {
               double var11 = 0.28 + 0.75 * Math.max(0.0, var6.unit().dot(btxzuiqqmmlveplkuvt.baqhckhhyiadwnugolh));
               int var10 = var5
                  ? (int)((this.bvhqhzdbuqoioxybkhd >>> 24) * 0.97) << 24
                     | 8 + (int)(6.0 * var11) << 16
                     | 6 + (int)(4.0 * var11) << 8
                     | 12 + (int)(8.0 * var11)
                  : this.bpywisneejwqpwojmfi(var11, 0.76);
               this.bowupkxnafdrjqnntne.bkctflqpmnptkckehdv(var2.x, var2.y, var2.z, var10, var3.x, var3.y, var3.z, var10, var4.x, var4.y, var4.z, var10);
            }
         }
      }

      void bkctflqpmnptkckehdv(
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1, btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var2, btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var3
      ) {
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var4 = var2.sub(var1).cross(var3.sub(var1));
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var5 = var1.add(var2).add(var3).mul(0.3333333333333333);
         if (!(var4.dot(var4) < 1.0E-14) && this.bowupkxnafdrjqnntne.size() < 2048) {
            if (var4.dot(this.btbiuhwfukhwwylaxjl.sub(var5)) < 0.0) {
               btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var6 = var2;
               var2 = var3;
               var3 = var6;
               var4 = var4.mul(-1.0);
            }

            int var7 = this.bpywisneejwqpwojmfi(0.28 + 0.75 * Math.max(0.0, var4.unit().dot(btxzuiqqmmlveplkuvt.baqhckhhyiadwnugolh)), 0.76);
            this.bowupkxnafdrjqnntne.bkctflqpmnptkckehdv(var1.x, var1.y, var1.z, var7, var2.x, var2.y, var2.z, var7, var3.x, var3.y, var3.z, var7);
         }
      }

      void bkctflqpmnptkckehdv(btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1, btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var2, double var3, double var5) {
         if (this.buoagdtbgypltcvrkhg.size() + 8 <= 6144 && !(var5 <= 0.0)) {
            btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var7 = var2.sub(var1);
            if (!(var7.dot(var7) < 1.0E-14)) {
               btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var8 = var7.cross(this.btbiuhwfukhwwylaxjl.sub(var1.add(var2).mul(0.5)));
               if (var8.dot(var8) < 1.0E-14) {
                  btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var9 = var7.unit();
                  btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var10 = new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(
                     this.bamidjopdpvldysvwoj.rightX(), this.bamidjopdpvldysvwoj.rightY(), this.bamidjopdpvldysvwoj.rightZ()
                  );
                  var8 = var10.sub(var9.mul(var10.dot(var9)));
                  if (var8.dot(var8) < 1.0E-14) {
                     var8 = var9.cross(new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(0.0, 1.0, 0.0));
                  }

                  if (var8.dot(var8) < 1.0E-14) {
                     var8 = var9.cross(new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(0.0, 0.0, 1.0));
                  }
               }

               var8 = var8.unit();
               int var15 = this.bpywisneejwqpwojmfi(1.0, var5);
               double var16 = Math.sqrt(this.btbiuhwfukhwwylaxjl.sub(var1.add(var2).mul(0.5)).dot(this.btbiuhwfukhwwylaxjl.sub(var1.add(var2).mul(0.5))));
               double var12 = Math.max(var3 * 2.4, Math.min(0.05, var16 * 0.00125));
               this.buoagdtbgypltcvrkhg
                  .bkctflqpmnptkckehdv(
                     var1.x,
                     var1.y,
                     var1.z,
                     var2.x,
                     var2.y,
                     var2.z,
                     var8.x,
                     var8.y,
                     var8.z,
                     Math.clamp(var12, 0.008, 0.1),
                     var15,
                     var15,
                     this.bfxiaikwwzwzynbzfit
                  );
            }
         }
      }

      void bkctflqpmnptkckehdv(btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1, double var2, double var4) {
         if (this.buoagdtbgypltcvrkhg.size() + 48 <= 6144 && this.bfxiaikwwzwzynbzfit > 0.0) {
            this.buoagdtbgypltcvrkhg
               .bkctflqpmnptkckehdv(
                  this.bamidjopdpvldysvwoj,
                  var1.x,
                  var1.y,
                  var1.z,
                  var2,
                  this.bpywisneejwqpwojmfi(1.15, var4 * Math.min(1.0, this.bfxiaikwwzwzynbzfit)),
                  this.bfxiaikwwzwzynbzfit
               );
         }
      }

      btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw bzmjafghqhyoewxwcdt(double var1, double var3, double var5) {
         return new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(Math.cos(var1) * var5, var3, Math.sin(var1) * var5);
      }

      btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw bzkstwxwvmfnbzwwxya(double var1, double var3, double var5, double var7, double var9) {
         double var11 = Math.cos(var1) * var3;
         double var13 = Math.sin(var1) * var3;
         double var15 = var13 * Math.sin(var7);
         var13 *= Math.cos(var7);
         return new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(
            var11 * Math.cos(var9) - var13 * Math.sin(var9), var5 + var15, var11 * Math.sin(var9) + var13 * Math.cos(var9)
         );
      }

      void bkctflqpmnptkckehdv(
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1, btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var2, double var3, double var5, double var7, double var9
      ) {
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var11 = var2.unit();
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var12 = var11.cross(new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(0.0, 0.0, 1.0)).unit();
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var13 = var11.cross(var12).unit();
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var14 = var12.mul(Math.cos(var7)).add(var13.mul(Math.sin(var7)));
         var13 = var11.cross(var14).unit();
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var15 = var1.add(var11.mul(var3 * 0.5));
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var16 = var1.sub(var11.mul(var3 * 0.5));
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw[] var17 = new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw[]{
            var1.add(var14.mul(var5)), var1.add(var13.mul(var5)), var1.sub(var14.mul(var5)), var1.sub(var13.mul(var5))
         };

         for (int var18 = 0; var18 < 4; var18++) {
            this.bkctflqpmnptkckehdv(var1, var15, var17[var18], var17[(var18 + 1) % 4], var18);
            this.bkctflqpmnptkckehdv(var1, var16, var17[(var18 + 1) % 4], var17[var18], var18 + 4);
         }

         this.bkctflqpmnptkckehdv(var15, var17[0], 0.004 * this.btdlltnxchgvjfapqgd, var9 * 0.28);
         this.bkctflqpmnptkckehdv(var16, var17[2], 0.004 * this.btdlltnxchgvjfapqgd, var9 * 0.2);
         this.bkctflqpmnptkckehdv(var1, var5 * 1.15, var9 * 0.12);
      }

      void bkctflqpmnptkckehdv(
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1,
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var2,
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var3,
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var4,
         int var5
      ) {
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var6 = var3.sub(var2).cross(var4.sub(var2));
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var7 = var2.add(var3).add(var4).mul(0.3333333333333333);
         if (!(var6.dot(var6) < 1.0E-14) && this.bowupkxnafdrjqnntne.size() < 2048) {
            if (var6.dot(var7.sub(var1)) < 0.0) {
               btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var8 = var3;
               var3 = var4;
               var4 = var8;
               var6 = var6.mul(-1.0);
            }

            if (!(var6.dot(this.btbiuhwfukhwwylaxjl.sub(var7)) <= 0.0)) {
               double var13 = 0.43 + 0.72 * Math.max(0.0, var6.unit().dot(btxzuiqqmmlveplkuvt.baqhckhhyiadwnugolh));
               double var10 = var5 % 4 == 0 ? 1.1 : (var5 % 4 == 1 ? 0.88 : (var5 % 4 == 2 ? 0.7 : 0.98));
               int var12 = this.bpywisneejwqpwojmfi(var13 * var10, 0.94);
               this.bowupkxnafdrjqnntne.bkctflqpmnptkckehdv(var2.x, var2.y, var2.z, var12, var3.x, var3.y, var3.z, var12, var4.x, var4.y, var4.z, var12);
            }
         }
      }

      void bkctflqpmnptkckehdv(
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1, btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var2, double var3, double var5, double var7
      ) {
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var9 = var2.unit();
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var10 = var9.cross(new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(0.0, 1.0, 0.0)).unit();
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var11 = var9.cross(var10).unit();
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var12 = var1.add(var9.mul(var3));
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var13 = var1.sub(var9.mul(var3 * 0.4));
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw[] var14 = new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw[]{
            var12, var13.add(var10.mul(var5)), var13.sub(var10.mul(var5)).add(var11.mul(var5 * 0.7)), var13.sub(var11.mul(var5 * 0.75))
         };
         this.bkctflqpmnptkckehdv(var1, var14[0], var14[1], var14[2], false);
         this.bkctflqpmnptkckehdv(var1, var14[0], var14[2], var14[3], false);
         this.bkctflqpmnptkckehdv(var1, var14[0], var14[3], var14[1], false);
         this.bkctflqpmnptkckehdv(var1, var14[1], var14[3], var14[2], false);
         this.bkctflqpmnptkckehdv(var14[0], var14[1], 0.005 * this.btdlltnxchgvjfapqgd, var7);
         this.bkctflqpmnptkckehdv(var14[0], var14[2], 0.005 * this.btdlltnxchgvjfapqgd, var7 * 0.75);
         this.bkctflqpmnptkckehdv(var14[0], var14[3], 0.004 * this.btdlltnxchgvjfapqgd, var7 * 0.6);
      }

      void bkctflqpmnptkckehdv(btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1, double var2, double var4, double var6, double var8) {
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var10 = new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(Math.cos(var4), Math.sin(var4), 0.0);
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var11 = new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(
            -Math.sin(var4) * Math.cos(var6), Math.cos(var4) * Math.cos(var6), Math.sin(var6)
         );
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var12 = var10.cross(var11).unit();
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var13 = var1.add(var12.mul(var2 * 0.2));
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var14 = var1.sub(var12.mul(var2 * 0.12));
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw[] var15 = new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw[]{
            var1.add(var10.mul(var2)), var1.add(var11.mul(var2)), var1.sub(var10.mul(var2)), var1.sub(var11.mul(var2))
         };

         for (int var16 = 0; var16 < 4; var16++) {
            int var17 = (var16 + 1) % 4;
            this.bkctflqpmnptkckehdv(var1, var13, var15[var16], var15[var17], false);
            this.bkctflqpmnptkckehdv(var1, var14, var15[var17], var15[var16], false);
            this.bkctflqpmnptkckehdv(var15[var16], var15[var17], 0.006 * this.btdlltnxchgvjfapqgd, var8);
            if (this.boyeuswghixytkllnge > 0 && var16 % 2 == 0) {
               this.bkctflqpmnptkckehdv(var13, var15[var16], 0.004 * this.btdlltnxchgvjfapqgd, var8 * 0.45);
            }
         }
      }

      void bkctflqpmnptkckehdv(btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1, double var2) {
         int var4 = 4 + this.boyeuswghixytkllnge;
         int var5 = 8 + this.boyeuswghixytkllnge * 2;

         for (int var6 = 0; var6 < var4; var6++) {
            for (int var7 = 0; var7 < var5; var7++) {
               double var8 = var6 * Math.PI / var4;
               double var10 = (var6 + 1) * Math.PI / var4;
               double var12 = (Math.PI * 2) * var7 / var5 + this.bsaygccozdcnqctrzci;
               double var14 = (Math.PI * 2) * (var7 + 1) / var5 + this.bsaygccozdcnqctrzci;
               btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var16 = this.bkctflqpmnptkckehdv(var1, var2, var8, var12);
               btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var17 = this.bkctflqpmnptkckehdv(var1, var2, var8, var14);
               btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var18 = this.bkctflqpmnptkckehdv(var1, var2, var10, var12);
               btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var19 = this.bkctflqpmnptkckehdv(var1, var2, var10, var14);
               this.bkctflqpmnptkckehdv(var1, var16, var18, var19, true);
               this.bkctflqpmnptkckehdv(var1, var16, var19, var17, true);
               if ((var6 * 3 + var7) % 4 == 0) {
                  this.bkctflqpmnptkckehdv(var16.add(var16.sub(var1).mul(0.015)), var19.add(var19.sub(var1).mul(0.015)), 0.004 * this.btdlltnxchgvjfapqgd, 0.7);
               }
            }
         }
      }

      btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var1, double var2, double var4, double var6) {
         return var1.add(
            new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(Math.sin(var4) * Math.cos(var6), Math.cos(var4), Math.sin(var4) * Math.sin(var6)).mul(var2)
         );
      }

      void brcgzyqhfxdbhqszjyv() {
         int var1 = this.boyeuswghixytkllnge == 0 ? 5 : 6;
         btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var2 = new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(0.0, this.baqgivgymftbtihbnnu * 0.54, 0.0);

         for (int var3 = 0; var3 < var1; var3++) {
            double var4 = (Math.PI * 2) * var3 / var1;
            double var6 = this.bsaygccozdcnqctrzci + var4;
            double var8 = 1.0 + 0.12 * Math.sin(this.bsaygccozdcnqctrzci * 2.0 + var4);
            double var10 = this.blvkgetnymesqhwugml * (0.95 + 0.08 * Math.sin(this.bsaygccozdcnqctrzci * 2.0 + var4));
            double var12 = this.baqgivgymftbtihbnnu * (0.55 + 0.2 * Math.sin(var6 * 2.0 + var3 * 0.7));
            btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var14 = this.bzmjafghqhyoewxwcdt(var6, var12, var10);
            btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var15 = var2.sub(var14)
               .add(new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(0.0, 0.12 * Math.sin(this.bsaygccozdcnqctrzci * 2.0 + var4), 0.0))
               .unit();
            double var16 = (0.155 + 0.018 * Math.cos(var4)) * this.btdlltnxchgvjfapqgd * var8;
            double var18 = var16 * (3.15 + 0.18 * Math.sin(this.bsaygccozdcnqctrzci * 2.0 + var4));
            double var20 = 0.78 + 0.16 * Math.sin(this.bsaygccozdcnqctrzci * 2.0 + var4);
            this.bkctflqpmnptkckehdv(var14, var15, var18, var16, this.bsaygccozdcnqctrzci + var4 * 0.5, var20);
            this.bkctflqpmnptkckehdv(var14.add(var15.mul(var18 * 0.5)), var16 * 0.48, 0.22);
            this.bkctflqpmnptkckehdv(var14.sub(var15.mul(var18 * 0.5)), var16 * 0.38, 0.13);
            int var22 = this.boyeuswghixytkllnge == 0 ? 2 : 4;

            for (int var23 = 1; var23 <= var22; var23++) {
               double var24 = var23 * 0.065;
               double var26 = var6 - var24;
               btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var28 = this.bzmjafghqhyoewxwcdt(
                     var26, this.baqgivgymftbtihbnnu * (0.55 + 0.2 * Math.sin(var26 * 2.0 + var3 * 0.7)), var10
                  )
                  .add(new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(0.0, var23 * 0.018 * this.btdlltnxchgvjfapqgd, 0.0));
               this.bkctflqpmnptkckehdv(var28, var16 * (1.05 + var23 * 0.19), (0.1 - var23 * 0.014) * var20);
            }
         }
      }

      void bmzfdoliazvdrrgzgpt() {
         int var1 = this.boyeuswghixytkllnge == 0 ? 6 : 8;

         for (int var2 = 0; var2 < var1; var2++) {
            double var3 = (Math.PI * 2) * var2 / var1;
            double var5 = this.bsaygccozdcnqctrzci + var3;
            double var7 = 1.0 + 0.13 * Math.sin(this.bsaygccozdcnqctrzci * 2.0 + var3);
            double var9 = this.baqgivgymftbtihbnnu * (0.48 + 0.29 * Math.sin(var3 + this.bsaygccozdcnqctrzci));
            double var11 = this.blvkgetnymesqhwugml * (0.94 + 0.12 * Math.cos(this.bsaygccozdcnqctrzci * 2.0 + var3));
            btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var13 = this.bzmjafghqhyoewxwcdt(var5, var9, var11);
            double var14 = (0.16 + 0.018 * (var2 % 2)) * this.btdlltnxchgvjfapqgd * var7;
            double var16 = 0.4 * Math.sin(this.bsaygccozdcnqctrzci * 2.0 + var3);
            this.bkctflqpmnptkckehdv(var13, var14, var5 + (Math.PI / 2), (Math.PI / 4) + var16, 0.9);
            btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var18 = var13.add(
               new btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw(Math.cos(var5) * var14 * 1.55, var14 * 0.7, Math.sin(var5) * var14 * 1.55)
            );
            this.bkctflqpmnptkckehdv(var18, var14 * 0.38, -var5, (Math.PI / 4) - var16, 0.62);
            this.bkctflqpmnptkckehdv(var13, var14 * 0.8, 0.13 + 0.05 * Math.sin(this.bsaygccozdcnqctrzci * 2.0 + var3));

            for (int var19 = 1; var19 <= (this.boyeuswghixytkllnge == 0 ? 2 : 3); var19++) {
               btxzuiqqmmlveplkuvt.bfxqezogxjgsojjjzvw var20 = this.bzmjafghqhyoewxwcdt(
                  var5 - var19 * 0.055, var9 + var19 * 0.012 * this.btdlltnxchgvjfapqgd, var11
               );
               this.bkctflqpmnptkckehdv(var20, var14 * (0.85 + var19 * 0.22), 0.075 - var19 * 0.014);
            }
         }
      }
   }
}
