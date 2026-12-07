package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;

public final class bgyaegmefovrwsyzqoh {
   public static final int bawcopdennqxlgxroyb = 4;
   public static final int buhbxsawwbpqysqbozw = 8;
   public static final int bozbfmtfzwvomccapwp = 32;
   public static final int bbmlhnyzlxccuclxkdl = 256;
   private static final btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bkczxbqtjpzbnjgqwpq = new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, 0.0, 0.0);
   private static final btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bmjksswqmjrjddsjcij = new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(
      Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY
   );
   private static final double boghutjggtylljqzoxi = 0.99F;
   private static final double byyavenyajovuozkorr = 0.98F;

   private bgyaegmefovrwsyzqoh() {
   }

   public static bgyaegmefovrwsyzqoh.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(float var0, float var1, bgyaegmefovrwsyzqoh.brtrqdjaojhkiehriqq var2) {
      if (Float.isFinite(var0) && Float.isFinite(var1) && !(Math.abs(var1) > 90.0F) && var2 != null) {
         float var3 = var1 * (float) (Math.PI / 180.0);
         float var4 = -var0 * (float) (Math.PI / 180.0);
         float var5 = var2.bucoluonrhhcgfjnzzy(var3);
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var6 = new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(
            var2.bpzotoruksazpirqayu(var4) * var5, -var2.bpzotoruksazpirqayu(var3), var2.bucoluonrhhcgfjnzzy(var4) * var5
         );
         float var7 = var2.bpzotoruksazpirqayu(var3);
         return var6.finite() && Float.isFinite(var7) ? new bgyaegmefovrwsyzqoh.bvvjsfohvxmiundfxqx(var0, var1, var6, var3, var7, var2) : null;
      } else {
         return null;
      }
   }

   public static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0, bgyaegmefovrwsyzqoh.bvvjsfohvxmiundfxqx var1, double var2
   ) {
      if (var0 != null
         && var0.finite()
         && var1 != null
         && var1.direction() != null
         && var1.direction().finite()
         && Float.isFinite(var1.radians())
         && Float.isFinite(var1.pitchSin())
         && bzasaihdbjxonxhsoky(var2)) {
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var4 = var1.direction();
         double var5 = Math.sqrt(var4.x() * var4.x() + var4.z() * var4.z());
         double var7 = Math.sqrt(var0.x() * var0.x() + var0.z() * var0.z());
         double var9 = Math.cos(var1.radians());
         var9 *= var9;
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var11 = var0.add(new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, var2 * (-1.0 + var9 * 0.75), 0.0));
         if (var11.y() < 0.0 && var5 > 0.0) {
            double var12 = var11.y() * -0.1 * var9;
            var11 = var11.add(new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var4.x() * var12 / var5, var12, var4.z() * var12 / var5));
         }

         if (var1.radians() < 0.0F && var5 > 0.0) {
            double var15 = var7 * -var1.pitchSin() * 0.04;
            var11 = var11.add(new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(-var4.x() * var15 / var5, var15 * 3.2, -var4.z() * var15 / var5));
         }

         if (var5 > 0.0) {
            var11 = var11.add(
               new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz((var4.x() / var5 * var7 - var11.x()) * 0.1, 0.0, (var4.z() / var5 * var7 - var11.z()) * 0.1)
            );
         }

         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var16 = new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var11.x() * 0.99F, var11.y() * 0.98F, var11.z() * 0.99F);
         return var16.finite() ? var16 : null;
      } else {
         return null;
      }
   }

   private static bgyaegmefovrwsyzqoh.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0, bgyaegmefovrwsyzqoh.bvvjsfohvxmiundfxqx var1, double var2, int var4
   ) {
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var5 = bkczxbqtjpzbnjgqwpq;

      for (int var6 = 0; var6 < var4; var6++) {
         var0 = bkctflqpmnptkckehdv(var0, var1, var2);
         if (var0 == null) {
            return null;
         }

         var5 = var5.add(var0);
      }

      return new bgyaegmefovrwsyzqoh.benumylyzzmtucdkghr(var5, var0);
   }

   public static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0, int var1, bgyaegmefovrwsyzqoh.bvvjsfohvxmiundfxqx var2, double var3
   ) {
      if (var0 != null && var0.finite() && var1 >= 1 && var1 <= 8 && var2 != null && bzasaihdbjxonxhsoky(var3)) {
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var5 = var0.scale(1.0 / var1);
         int var6 = 0;

         while (var6 < 10) {
            bgyaegmefovrwsyzqoh.benumylyzzmtucdkghr var7 = bkctflqpmnptkckehdv(var5, var2, var3, var1);
            if (var7 == null) {
               return null;
            }

            btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var8 = var0.subtract(var7.displacement());
            if (var8.length() < 1.0E-8) {
               return var7.terminal();
            }

            double var9 = 1.0E-5 * Math.max(1.0, var5.length());
            btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz[] var11 = new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz[3];

            for (int var12 = 0; var12 < 3; var12++) {
               btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var13 = var12 == 0
                  ? new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var9, 0.0, 0.0)
                  : (var12 == 1 ? new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, var9, 0.0) : new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, 0.0, var9));
               bgyaegmefovrwsyzqoh.benumylyzzmtucdkghr var14 = bkctflqpmnptkckehdv(var5.add(var13), var2, var3, var1);
               if (var14 == null) {
                  return null;
               }

               var11[var12] = var14.displacement().subtract(var7.displacement()).scale(1.0 / var9);
            }

            btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var16 = bkctflqpmnptkckehdv(var11, var8);
            if (var16 != null && !(var16.length() > 32.0)) {
               var5 = var5.add(var16);
               if (var5.finite() && !(var5.length() > 16.0)) {
                  var6++;
                  continue;
               }

               return null;
            }

            return null;
         }

         bgyaegmefovrwsyzqoh.benumylyzzmtucdkghr var15 = bkctflqpmnptkckehdv(var5, var2, var3, var1);
         return var15 != null && var0.subtract(var15.displacement()).length() < 1.0E-6 ? var15.terminal() : null;
      } else {
         return null;
      }
   }

   private static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz[] var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1
   ) {
      double[][] var2 = new double[][]{
         {var0[0].x(), var0[1].x(), var0[2].x(), var1.x()},
         {var0[0].y(), var0[1].y(), var0[2].y(), var1.y()},
         {var0[0].z(), var0[1].z(), var0[2].z(), var1.z()}
      };

      for (int var3 = 0; var3 < 3; var3++) {
         int var4 = var3;

         for (int var5 = var3 + 1; var5 < 3; var5++) {
            if (Math.abs(var2[var5][var3]) > Math.abs(var2[var4][var3])) {
               var4 = var5;
            }
         }

         if (!Double.isFinite(var2[var4][var3]) || Math.abs(var2[var4][var3]) < 1.0E-9) {
            return null;
         }

         double[] var13 = var2[var3];
         var2[var3] = var2[var4];
         var2[var4] = var13;
         double var6 = var2[var3][var3];

         for (int var8 = var3; var8 < 4; var8++) {
            var2[var3][var8] = var2[var3][var8] / var6;
         }

         for (int var14 = 0; var14 < 3; var14++) {
            if (var14 != var3) {
               double var9 = var2[var14][var3];

               for (int var11 = var3; var11 < 4; var11++) {
                  var2[var14][var11] = var2[var14][var11] - var9 * var2[var3][var11];
               }
            }
         }
      }

      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var12 = new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var2[0][3], var2[1][3], var2[2][3]);
      return var12.finite() ? var12 : null;
   }

   public static bgyaegmefovrwsyzqoh.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm var0, int var1, bgyaegmefovrwsyzqoh.bkctflqpmnptkckehdv var2
   ) {
      if (var0 != null
         && var0.usable()
         && var2 != null
         && var0.velocity() != null
         && var0.velocity().finite()
         && bkctflqpmnptkckehdv(var0.bounds())
         && var0.errorEnvelope() != null
         && var0.errorEnvelope().finite()
         && !(var0.errorEnvelope().x() < 0.0)
         && !(var0.errorEnvelope().y() < 0.0)
         && !(var0.errorEnvelope().z() < 0.0)
         && var0.look() != null
         && var0.look().trig() != null
         && Double.isFinite(var0.turnRate())
         && !(var0.turnRate() < 0.0)) {
         ArrayList var3 = new ArrayList();
         ArrayList var4 = new ArrayList();
         var3.add(var0.bounds());
         var4.add(var0.errorEnvelope().add(new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.025, 0.025, 0.025)));
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var5 = var0.velocity();
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var6 = bkczxbqtjpzbnjgqwpq;
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz[] var7 = new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz[8];
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz[] var8 = new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz[8];

         for (int var9 = 0; var9 < 8; var9++) {
            var7[var9] = var5;
            var8[var9] = bkczxbqtjpzbnjgqwpq;
         }

         int[][] var26 = new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
         String var10 = "Ready";
         int var11 = 1;

         while (var11 <= Math.max(0, Math.min(32, var1))) {
            var5 = bkctflqpmnptkckehdv(var5, var0.look(), var0.gravity());
            if (var5 == null) {
               var10 = "Invalid glide trajectory";
               break;
            }

            btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var12;
            try {
               var12 = var2.clip((btpkmxecjrciiqegmmu.benumylyzzmtucdkghr)var3.get(var3.size() - 1), var5);
            } catch (RuntimeException var25) {
               var12 = null;
            }

            if (var12 != null && var12.finite() && !(var12.subtract(var5).length() > 1.0E-6)) {
               var6 = var6.add(var5);
               btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var13 = bkczxbqtjpzbnjgqwpq;
               double var14 = Math.min(45.0, (0.35 + var0.turnRate()) * var11);

               for (int var16 = 0; var16 < 8; var16++) {
                  bgyaegmefovrwsyzqoh.bvvjsfohvxmiundfxqx var17 = bkctflqpmnptkckehdv(
                     (float)(var0.look().yaw() + var26[var16][0] * var14),
                     (float)Math.max(-90.0, Math.min(90.0, var0.look().pitch() + var26[var16][1] * var14)),
                     var0.look().trig()
                  );
                  var7[var16] = bkctflqpmnptkckehdv(var7[var16], var17, var0.gravity());
                  if (var7[var16] == null) {
                     return new bgyaegmefovrwsyzqoh.bfxqezogxjgsojjjzvw(List.of(), List.of(), false, "Invalid glide steering envelope");
                  }

                  var8[var16] = var8[var16].add(var7[var16]);
                  var13 = bkctflqpmnptkckehdv(var13, bfxqezogxjgsojjjzvw(var8[var16].subtract(var6)));
               }

               double var27 = 1.0 + (double)var11 / Math.max(1, var0.packetGap());
               double var18 = 0.025 + 0.012 * var11;
               btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var20 = var0.errorEnvelope()
                  .scale(var27)
                  .add(var13)
                  .add(new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var18, var18, var18));
               btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var21 = benumylyzzmtucdkghr(
                  (btpkmxecjrciiqegmmu.benumylyzzmtucdkghr)var3.get(var3.size() - 1),
                  bkctflqpmnptkckehdv((btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz)var4.get(var4.size() - 1), var20)
               );

               btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var22;
               try {
                  var22 = var2.clip(var21, var5);
               } catch (RuntimeException var24) {
                  var22 = null;
               }

               if (var20.finite() && var22 != null && var22.finite() && !(var22.subtract(var5).length() > 1.0E-6)) {
                  var4.add(var20);
                  var3.add(bkctflqpmnptkckehdv(var0.bounds(), var6));
                  var11++;
                  continue;
               }

               var10 = "Glide trajectory reaches a block or unloaded area";
               break;
            }

            var10 = "Glide trajectory reaches a block or unloaded area";
            break;
         }

         return new bgyaegmefovrwsyzqoh.bfxqezogxjgsojjjzvw(var3, var4, var3.size() >= 3, var10);
      } else {
         return new bgyaegmefovrwsyzqoh.bfxqezogxjgsojjjzvw(List.of(), List.of(), false, var0 == null ? "Waiting for received glide motion" : var0.reason());
      }
   }

   private static boolean bzasaihdbjxonxhsoky(double var0) {
      return Double.isFinite(var0) && var0 >= 0.0 && var0 <= 1.0;
   }

   private static boolean bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var0) {
      return var0 != null
         && Double.isFinite(var0.minX())
         && Double.isFinite(var0.minY())
         && Double.isFinite(var0.minZ())
         && Double.isFinite(var0.maxX())
         && Double.isFinite(var0.maxY())
         && Double.isFinite(var0.maxZ())
         && var0.maxX() > var0.minX()
         && var0.maxY() > var0.minY()
         && var0.maxZ() > var0.minZ();
   }

   private static boolean bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var0, btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var1) {
      return bkctflqpmnptkckehdv(var0)
         && bkctflqpmnptkckehdv(var1)
         && Math.abs(var0.maxX() - var0.minX() - (var1.maxX() - var1.minX())) < 1.0E-5
         && Math.abs(var0.maxY() - var0.minY() - (var1.maxY() - var1.minY())) < 1.0E-5
         && Math.abs(var0.maxZ() - var0.minZ() - (var1.maxZ() - var1.minZ())) < 1.0E-5;
   }

   private static double bkctflqpmnptkckehdv(bgyaegmefovrwsyzqoh.bvvjsfohvxmiundfxqx var0, bgyaegmefovrwsyzqoh.bvvjsfohvxmiundfxqx var1) {
      double var2 = ((double)var1.yaw() - var0.yaw()) % 360.0;
      if (var2 >= 180.0) {
         var2 -= 360.0;
      }

      if (var2 < -180.0) {
         var2 += 360.0;
      }

      return Math.hypot(var2, (double)var1.pitch() - var0.pitch());
   }

   private static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bfxqezogxjgsojjjzvw(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0) {
      return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(Math.abs(var0.x()), Math.abs(var0.y()), Math.abs(var0.z()));
   }

   private static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1
   ) {
      return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(Math.max(var0.x(), var1.x()), Math.max(var0.y(), var1.y()), Math.max(var0.z(), var1.z()));
   }

   private static double btaomodwytqnozbssan(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private static btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1
   ) {
      return new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(
         var0.minX() + var1.x(), var0.minY() + var1.y(), var0.minZ() + var1.z(), var0.maxX() + var1.x(), var0.maxY() + var1.y(), var0.maxZ() + var1.z()
      );
   }

   private static btpkmxecjrciiqegmmu.benumylyzzmtucdkghr benumylyzzmtucdkghr(
      btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1
   ) {
      return new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(
         var0.minX() - var1.x(), var0.minY() - var1.y(), var0.minZ() - var1.z(), var0.maxX() + var1.x(), var0.maxY() + var1.y(), var0.maxZ() + var1.z()
      );
   }

   private record benumylyzzmtucdkghr(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz displacement, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz terminal) {
   }

   public static final class bfxqezogxjgsojjjzvw implements btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx {
      private final List<btpkmxecjrciiqegmmu.benumylyzzmtucdkghr> bpcesfhvjpsatvrcqst;
      private final List<btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz> bxttykkgrykmqakmmvc;
      private final boolean bmenreqdscfmmsnmpae;
      private final String begfqoeaooilufaegph;

      private bfxqezogxjgsojjjzvw(
         List<btpkmxecjrciiqegmmu.benumylyzzmtucdkghr> var1, List<btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz> var2, boolean var3, String var4
      ) {
         this.bpcesfhvjpsatvrcqst = List.copyOf(var1);
         this.bxttykkgrykmqakmmvc = List.copyOf(var2);
         this.bmenreqdscfmmsnmpae = var3;
         this.begfqoeaooilufaegph = var4;
      }

      public boolean usable() {
         return this.bmenreqdscfmmsnmpae;
      }

      public String reason() {
         return this.begfqoeaooilufaegph;
      }

      public int bqvccexelrcubvofkdf() {
         return this.bpcesfhvjpsatvrcqst.size() - 1;
      }

      @Override
      public boolean btqrcmqinkfxbqptkfu(double var1) {
         return this.bmenreqdscfmmsnmpae && Double.isFinite(var1) && var1 >= 0.0 && var1 <= this.bqvccexelrcubvofkdf();
      }

      @Override
      public btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bdyoawrbljahdmcyqqi(double var1) {
         if (Double.isFinite(var1) && !(var1 < 0.0) && !(var1 > this.bqvccexelrcubvofkdf())) {
            int var3 = (int)Math.floor(var1);
            int var4 = (int)Math.ceil(var1);
            btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var5 = (btpkmxecjrciiqegmmu.benumylyzzmtucdkghr)this.bpcesfhvjpsatvrcqst.get(var3);
            btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var6 = (btpkmxecjrciiqegmmu.benumylyzzmtucdkghr)this.bpcesfhvjpsatvrcqst.get(var4);
            double var7 = var1 - var3;
            return new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(
               bgyaegmefovrwsyzqoh.btaomodwytqnozbssan(var5.minX(), var6.minX(), var7),
               bgyaegmefovrwsyzqoh.btaomodwytqnozbssan(var5.minY(), var6.minY(), var7),
               bgyaegmefovrwsyzqoh.btaomodwytqnozbssan(var5.minZ(), var6.minZ(), var7),
               bgyaegmefovrwsyzqoh.btaomodwytqnozbssan(var5.maxX(), var6.maxX(), var7),
               bgyaegmefovrwsyzqoh.btaomodwytqnozbssan(var5.maxY(), var6.maxY(), var7),
               bgyaegmefovrwsyzqoh.btaomodwytqnozbssan(var5.maxZ(), var6.maxZ(), var7)
            );
         } else {
            return null;
         }
      }

      @Override
      public btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bzkstwxwvmfnbzwwxya(double var1) {
         return Double.isFinite(var1) && !(var1 < 0.0) && !(var1 > this.bqvccexelrcubvofkdf())
            ? bgyaegmefovrwsyzqoh.bkctflqpmnptkckehdv(
               (btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz)this.bxttykkgrykmqakmmvc.get((int)Math.floor(var1)),
               (btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz)this.bxttykkgrykmqakmmvc.get((int)Math.ceil(var1))
            )
            : bgyaegmefovrwsyzqoh.bmjksswqmjrjddsjcij;
      }
   }

   public static final class bgwhwihbukxgcmfkmlw {
      private final bgyaegmefovrwsyzqoh.brtrqdjaojhkiehriqq bnygcbsonulgyfchxsj;
      private final Map<Object, bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv> bwkhsibgluxxjiyveck = new LinkedHashMap<Object, bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv>(
         16, 0.75F, true
      ) {
         protected boolean removeEldestEntry(Entry<Object, bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv> var1) {
            return this.size() > 256;
         }
      };
      private Object bqvfnbleutdmpguxhqn;
      private Object bbguifrdppydfgpheaf;
      private Object bssjifcbliuubueddkh;

      public bgwhwihbukxgcmfkmlw(bgyaegmefovrwsyzqoh.brtrqdjaojhkiehriqq var1) {
         this.bnygcbsonulgyfchxsj = var1;
      }

      public void bxncoqjatpdqxpxgouc(Object var1, Object var2, Object var3) {
         if (this.bqvfnbleutdmpguxhqn != var1 || this.bbguifrdppydfgpheaf != var2 || this.bssjifcbliuubueddkh != var3) {
            this.bupjcdexpmkvgzzrtxp();
         }

         this.bqvfnbleutdmpguxhqn = var1;
         this.bbguifrdppydfgpheaf = var2;
         this.bssjifcbliuubueddkh = var3;
      }

      public void bupjcdexpmkvgzzrtxp() {
         this.bwkhsibgluxxjiyveck.clear();
      }

      public int size() {
         return this.bwkhsibgluxxjiyveck.size();
      }

      public void bfxqezogxjgsojjjzvw(Collection<?> var1) {
         this.bwkhsibgluxxjiyveck.keySet().retainAll(var1);
      }

      public void brtrqdjaojhkiehriqq(Predicate<Object> var1) {
         this.bwkhsibgluxxjiyveck.keySet().removeIf(var1);
      }

      public void bxlrbwggitbjmynjyzm(Object var1) {
         this.bwkhsibgluxxjiyveck.remove(var1);
      }

      public void bfxqezogxjgsojjjzvw(Object var1, String var2) {
         bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var3 = (bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)this.bwkhsibgluxxjiyveck
            .get(var1);
         if (var3 != null) {
            var3.byftmgakldmpgqdzitf = null;
            var3.bhoqwapqimbfmsydqhi = var2;
         }
      }

      public void bkctflqpmnptkckehdv(Object var1, int var2, float var3, float var4, boolean var5) {
         if (var1 != null) {
            bgyaegmefovrwsyzqoh.bvvjsfohvxmiundfxqx var6 = bgyaegmefovrwsyzqoh.bkctflqpmnptkckehdv(var3, var4, this.bnygcbsonulgyfchxsj);
            if (var6 == null) {
               this.bxlrbwggitbjmynjyzm(var1);
            } else {
               bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var7 = (bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)this.bwkhsibgluxxjiyveck
                  .computeIfAbsent(var1, var0 -> new bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv());
               double var8 = var7.look == null ? 0.0 : bgyaegmefovrwsyzqoh.bkctflqpmnptkckehdv(var7.look, var6);
               if (var2 < var7.biaqwsjwlpwuwlwjote || var8 > 3.0 || !var5 && var8 > 1.0E-5) {
                  var7.byftmgakldmpgqdzitf = null;
                  var7.bhoqwapqimbfmsydqhi = "Received glide look changed";
               }

               if (var7.look == null || var8 > 1.0E-5) {
                  var7.look = var6;
               }

               var7.biaqwsjwlpwuwlwjote = var2;
            }
         }
      }

      public bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(
         Object var1,
         int var2,
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var3,
         btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var4,
         boolean var5,
         boolean var6,
         double var7
      ) {
         if (var1 != null && var3 != null && var3.finite() && bgyaegmefovrwsyzqoh.bkctflqpmnptkckehdv(var4) && bgyaegmefovrwsyzqoh.bzasaihdbjxonxhsoky(var7)) {
            bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var9 = (bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)this.bwkhsibgluxxjiyveck
               .computeIfAbsent(var1, var0 -> new bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv());
            if (!var5 || var6) {
               this.bfxqezogxjgsojjjzvw(var1, "Target is not in supported glide flight");
               return null;
            } else if (var9.look == null) {
               var9.bhoqwapqimbfmsydqhi = "Waiting for received body look";
               return null;
            } else {
               bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm var10 = var9.byftmgakldmpgqdzitf;
               if (var10 != null && (Math.abs(var10.gravity() - var7) >= 1.0E-9 || !bgyaegmefovrwsyzqoh.bkctflqpmnptkckehdv(var10.bounds(), var4))) {
                  var10 = null;
                  var9.byftmgakldmpgqdzitf = null;
               }

               if (var10 != null && var2 == var10.observedTick()) {
                  return var10;
               } else if (var10 != null && var3.subtract(var10.position()).length() < 1.0E-10) {
                  return var10;
               } else {
                  int var11 = var10 == null ? 0 : var2 - var10.observedTick();
                  if (var10 != null && var11 >= 1 && var11 <= 8) {
                     btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var12 = bgyaegmefovrwsyzqoh.bkctflqpmnptkckehdv(
                        var3.subtract(var10.position()), var11, var9.look, var7
                     );
                     if (var12 != null && !(var12.length() > 8.0)) {
                        btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var13 = bgyaegmefovrwsyzqoh.bkczxbqtjpzbnjgqwpq;
                        int var14 = var10.comparisons();
                        if (var10.samples() >= 2) {
                           bgyaegmefovrwsyzqoh.benumylyzzmtucdkghr var15 = bgyaegmefovrwsyzqoh.bkctflqpmnptkckehdv(
                              var10.velocity(), var10.look(), var10.gravity(), var11
                           );
                           if (var15 == null) {
                              return this.bkctflqpmnptkckehdv(var9, var2, var3, var4, var7);
                           }

                           var13 = var3.subtract(var10.position().add(var15.displacement()));
                           var14++;
                        }

                        btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var23 = bgyaegmefovrwsyzqoh.bkctflqpmnptkckehdv(
                           bgyaegmefovrwsyzqoh.bfxqezogxjgsojjjzvw(var13), bgyaegmefovrwsyzqoh.bfxqezogxjgsojjjzvw(var10.residual())
                        );
                        double var16 = Math.max(bgyaegmefovrwsyzqoh.bkctflqpmnptkckehdv(var10.look(), var9.look) / var11, var10.turnRate() * 0.5);
                        double var18 = Math.max(0.0, 0.96 - var23.length() * 3.0 - var16 * 0.08);
                        boolean var20 = var10.samples() >= 2 && var14 >= 1 && var18 >= 0.7;
                        String var21 = var20 ? "Ready" : (var10.samples() < 2 ? "Warming received glide motion" : "Received glide prediction is uncertain");
                        bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm var22 = new bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm(
                           var2, var3, var12, var4, var9.look, var7, var13, var23, var16, var11, Math.min(32, var10.samples() + 1), var14, var18, var20, var21
                        );
                        var9.byftmgakldmpgqdzitf = var22;
                        var9.bhoqwapqimbfmsydqhi = var21;
                        return var22;
                     } else {
                        return this.bkctflqpmnptkckehdv(var9, var2, var3, var4, var7);
                     }
                  } else {
                     return this.bkctflqpmnptkckehdv(var9, var2, var3, var4, var7);
                  }
               }
            }
         } else {
            this.bxlrbwggitbjmynjyzm(var1);
            return null;
         }
      }

      private bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(
         bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var1,
         int var2,
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var3,
         btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var4,
         double var5
      ) {
         bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm var7 = new bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm(
            var2,
            var3,
            bgyaegmefovrwsyzqoh.bkczxbqtjpzbnjgqwpq,
            var4,
            var1.look,
            var5,
            bgyaegmefovrwsyzqoh.bkczxbqtjpzbnjgqwpq,
            bgyaegmefovrwsyzqoh.bkczxbqtjpzbnjgqwpq,
            0.0,
            0,
            1,
            0,
            0.0,
            false,
            "Warming received glide motion"
         );
         var1.byftmgakldmpgqdzitf = var7;
         var1.bhoqwapqimbfmsydqhi = var7.reason();
         return var7;
      }

      public bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm btewvctgzwuxdhjclwb(Object var1, int var2) {
         bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var3 = (bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)this.bwkhsibgluxxjiyveck
            .get(var1);
         if (var3 != null && var3.byftmgakldmpgqdzitf != null && var3.byftmgakldmpgqdzitf.look() == var3.look) {
            long var4 = (long)var2 - var3.byftmgakldmpgqdzitf.observedTick();
            return var4 >= 0L && var4 <= 4L ? var3.byftmgakldmpgqdzitf : null;
         } else {
            return null;
         }
      }

      public boolean bkctflqpmnptkckehdv(Object var1, double var2, btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var4, boolean var5) {
         bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var6 = (bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)this.bwkhsibgluxxjiyveck
            .get(var1);
         if (var6 != null && var6.byftmgakldmpgqdzitf != null) {
            if (var5
               && bgyaegmefovrwsyzqoh.bzasaihdbjxonxhsoky(var2)
               && !(Math.abs(var6.byftmgakldmpgqdzitf.gravity() - var2) >= 1.0E-9)
               && bgyaegmefovrwsyzqoh.bkctflqpmnptkckehdv(var6.byftmgakldmpgqdzitf.bounds(), var4)) {
               return true;
            } else {
               this.bfxqezogxjgsojjjzvw(var1, "Received glide source changed");
               return false;
            }
         } else {
            return false;
         }
      }

      public String bdyoawrbljahdmcyqqi(Object var1, int var2) {
         bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var3 = (bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)this.bwkhsibgluxxjiyveck
            .get(var1);
         if (var3 != null && var3.look != null) {
            return var3.byftmgakldmpgqdzitf != null && (long)var2 - var3.byftmgakldmpgqdzitf.observedTick() > 4L
               ? "Received glide position is stale"
               : var3.bhoqwapqimbfmsydqhi;
         } else {
            return "Waiting for received body look";
         }
      }

      private static final class bkctflqpmnptkckehdv {
         bgyaegmefovrwsyzqoh.bvvjsfohvxmiundfxqx look;
         int biaqwsjwlpwuwlwjote = Integer.MIN_VALUE;
         bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm byftmgakldmpgqdzitf;
         String bhoqwapqimbfmsydqhi = "Warming received glide motion";
      }
   }

   public interface bkctflqpmnptkckehdv {
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz clip(btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var1, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var2);
   }

   public interface brtrqdjaojhkiehriqq {
      float bpzotoruksazpirqayu(double var1);

      float bucoluonrhhcgfjnzzy(double var1);
   }

   public record bsxubcxqdnuuobulofm(
      int observedTick,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz position,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz velocity,
      btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bounds,
      bgyaegmefovrwsyzqoh.bvvjsfohvxmiundfxqx look,
      double gravity,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz residual,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz errorEnvelope,
      double turnRate,
      int packetGap,
      int samples,
      int comparisons,
      double confidence,
      boolean usable,
      String reason
   ) {
   }

   public record bvvjsfohvxmiundfxqx(
      float yaw, float pitch, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz direction, float radians, float pitchSin, bgyaegmefovrwsyzqoh.brtrqdjaojhkiehriqq trig
   ) {
   }
}
