package com.bulletclient.client.util;

public final class byjelzpbojcrbjcccwc {
   private static final String[] bcoeyyjfxgskovcfixs = new String[]{
      "Vanilla",
      "Smooth",
      "Slide",
      "Push",
      "Spin",
      "Stab",
      "Exhibition",
      "Slash",
      "Chop",
      "Uppercut",
      "Recoil",
      "Whip",
      "Orbit",
      "Drill",
      "Wave",
      "Pendulum",
      "Backswing",
      "Bounce",
      "Flourish",
      "Float",
      "Sway"
   };
   private static final String[] bsguvqfjmjaoixqudfh = new String[]{"Linear", "Smooth", "Sine In Out", "Cubic In", "Cubic Out", "Quad In Out", "Snap"};

   private byjelzpbojcrbjcccwc() {
   }

   public static String[] burjkqbbxldtwgcjfcg() {
      return (String[])bcoeyyjfxgskovcfixs.clone();
   }

   public static String[] bnlyifamaeelcocrmxk() {
      String[] var0 = new String[bcoeyyjfxgskovcfixs.length + 1];
      var0[0] = "Inherit";
      System.arraycopy(bcoeyyjfxgskovcfixs, 0, var0, 1, bcoeyyjfxgskovcfixs.length);
      return var0;
   }

   public static String[] blsyaxhxhjbngxphrcb() {
      return (String[])bsguvqfjmjaoixqudfh.clone();
   }

   public static boolean bmptaypabtwkqrzonfw(String var0) {
      return "Vanilla".equals(var0)
         || "Smooth".equals(var0)
         || "Slide".equals(var0)
         || "Push".equals(var0)
         || "Spin".equals(var0)
         || "Stab".equals(var0)
         || "Exhibition".equals(var0);
   }

   public static double batqmzqcbmuzfjtbnmu(double var0, double var2) {
      return Double.isFinite(var0) ? var0 : var2;
   }

   public static double bgwhwihbukxgcmfkmlw(double var0, double var2, double var4, double var6) {
      return Math.max(var2, Math.min(var4, batqmzqcbmuzfjtbnmu(var0, var6)));
   }

   public static double bzujzkwqutjsgvveokp(double var0, double var2) {
      double var4 = bgwhwihbukxgcmfkmlw(var2, 1.0, 60.0, 6.0);
      return var0 > 0.0 && Double.isFinite(var0) ? bgwhwihbukxgcmfkmlw(var0, 1.0, 60.0, var4) : var4;
   }

   public static double bfxqezogxjgsojjjzvw(String var0, double var1) {
      double var3 = bgwhwihbukxgcmfkmlw(var1, 0.0, 1.0, 0.0);
      String var5 = var0 == null ? "Linear" : var0;

      return switch (var5) {
         case "Smooth" -> var3 * var3 * (3.0 - 2.0 * var3);
         case "Sine In Out" -> (1.0 - Math.cos(Math.PI * var3)) * 0.5;
         case "Cubic In" -> var3 * var3 * var3;
         case "Cubic Out" -> 1.0 - Math.pow(1.0 - var3, 3.0);
         case "Quad In Out" -> var3 < 0.5 ? 2.0 * var3 * var3 : 1.0 - Math.pow(-2.0 * var3 + 2.0, 2.0) * 0.5;
         case "Snap" -> Math.sqrt(var3);
         default -> var3;
      };
   }

   public static float bkctflqpmnptkckehdv(float var0, double var1, String var3, boolean var4) {
      if (var4) {
         return 0.0F;
      } else {
         double var5 = bgwhwihbukxgcmfkmlw(var0, 0.0, 1.0, 0.0);
         return (float)bgwhwihbukxgcmfkmlw(bfxqezogxjgsojjjzvw(var3, var5) * bgwhwihbukxgcmfkmlw(var1, 0.0, 1.5, 1.0), 0.0, 1.5, 0.0);
      }
   }

   public static byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      String var0, double var1, double var3, String var5, double var6, double var8, double var10, double var12, boolean var14
   ) {
      if (Double.isFinite(var1) && !(var1 <= 0.0) && !(var1 >= 1.0)) {
         double var15 = bfxqezogxjgsojjjzvw(var5, var14 ? 1.0 - var1 : var1);
         double var17 = Math.sin(var15 * Math.PI);
         double var19 = Math.sin(Math.sqrt(var15) * Math.PI);
         double var21 = Math.sin(var15 * Math.PI * 2.0);
         double var23 = Math.sin(var15 * Math.PI * 4.0);
         double var25 = var3 < 0.0 ? -1.0 : 1.0;
         double var27 = bgwhwihbukxgcmfkmlw(var6, 0.0, 12.0, 1.0);
         if (var27 == 0.0) {
            return byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv.IDENTITY;
         } else {
            double var29 = 0.0;
            double var31 = 0.0;
            double var33 = 0.0;
            double var35 = 0.0;
            double var37 = 0.0;
            double var39 = 0.0;
            String var41 = var0 == null ? "Vanilla" : var0;
            switch (var41) {
               case "Smooth":
                  var29 = -var25 * var19 * 0.05;
                  var31 = var19 * 0.06;
                  var33 = var19 * 0.05;
                  var35 = -var19 * 25.0;
                  var39 = -var25 * var19 * 12.0;
                  break;
               case "Slide":
                  var29 = -var25 * var17 * 0.18;
                  var31 = -var17 * 0.08;
                  var33 = var17 * 0.12;
                  var37 = var25 * var17 * 20.0;
                  var39 = var25 * var17 * 30.0;
                  break;
               case "Push":
                  var31 = -var19 * 0.05;
                  var33 = -var19 * 0.28;
                  var35 = var19 * 22.0;
                  break;
               case "Spin":
                  var31 = var19 * 0.04;
                  var39 = var25 * var15 * var17 * 360.0;
                  break;
               case "Stab":
                  var29 = var25 * var19 * 0.06;
                  var31 = -var19 * 0.04;
                  var33 = -var19 * 0.38;
                  var35 = var19 * 8.0;
                  var37 = var25 * var19 * 10.0;
                  break;
               case "Exhibition":
                  var29 = var25 * var19 * 0.08;
                  var31 = var19 * 0.1;
                  var33 = -var19 * 0.15;
                  var35 = -var19 * 15.0;
                  var37 = var25 * var19 * 28.0;
                  var39 = var25 * var19 * 18.0;
                  break;
               case "Slash":
                  var29 = -var25 * var19 * 0.2;
                  var31 = var17 * 0.08;
                  var33 = -var17 * 0.1;
                  var35 = -var17 * 15.0;
                  var37 = var25 * var17 * 40.0;
                  var39 = -var25 * var17 * 95.0;
                  break;
               case "Chop":
                  var29 = var25 * var17 * 0.03;
                  var31 = -var19 * 0.28;
                  var33 = -var19 * 0.1;
                  var35 = var19 * 70.0;
                  var39 = -var25 * var17 * 15.0;
                  break;
               case "Uppercut":
                  var31 = var19 * 0.3;
                  var33 = -var17 * 0.12;
                  var35 = -var19 * 60.0;
                  var39 = var25 * var17 * 20.0;
                  break;
               case "Recoil":
                  var31 = -var19 * 0.04;
                  var33 = var19 * 0.22;
                  var35 = -var19 * 18.0;
                  break;
               case "Whip":
                  var29 = -var25 * var21 * var17 * 0.3;
                  var33 = -var17 * 0.18;
                  var37 = var25 * var17 * 45.0;
                  var39 = var25 * var21 * var17 * 100.0;
                  break;
               case "Orbit":
                  var29 = var25 * var21 * var17 * 0.16;
                  var31 = (Math.cos(var15 * Math.PI * 2.0) - 1.0) * var17 * 0.14;
                  var33 = -var17 * 0.08;
                  var39 = var25 * var21 * var17 * 60.0;
                  break;
               case "Drill":
                  var33 = -var17 * 0.16;
                  var35 = var23 * var17 * 10.0;
                  var39 = var25 * var15 * var17 * 720.0;
                  break;
               case "Wave":
                  var29 = var25 * var21 * var17 * 0.08;
                  var31 = var23 * var17 * 0.1;
                  var39 = var25 * var23 * var17 * 20.0;
                  break;
               case "Pendulum":
                  var29 = var25 * var21 * var17 * 0.18;
                  var39 = -var25 * var21 * var17 * 45.0;
                  break;
               case "Backswing":
                  double var49 = Math.sin(Math.sqrt(1.0 - var15) * Math.PI);
                  var29 = var25 * var49 * 0.08;
                  var31 = -var49 * 0.06;
                  var33 = -var49 * 0.2;
                  var35 = -var49 * 35.0;
                  break;
               case "Bounce":
                  double var48 = Math.sin(var15 * Math.PI * 3.0);
                  var31 = Math.abs(var48) * var17 * 0.18;
                  var35 = -var48 * var17 * 15.0;
                  var39 = var25 * Math.sin(var15 * Math.PI * 6.0) * var17 * 10.0;
                  break;
               case "Flourish":
                  var29 = var25 * var21 * var17 * 0.12;
                  var31 = var17 * 0.16;
                  var33 = -var17 * 0.12;
                  var35 = var21 * var17 * 40.0;
                  var37 = var25 * var23 * var17 * 65.0;
                  var39 = var25 * var21 * var17 * 180.0;
                  break;
               case "Float":
                  var31 = var21 * 0.045;
                  var35 = var21 * 3.0;
                  var39 = var25 * var21 * 4.0;
                  break;
               case "Sway":
                  double var43 = var17 * var17 * var17 * var17;
                  var29 = var25 * var43 * 0.14;
                  var31 = -var43 * 0.025;
                  var33 = -var21 * var43 * 0.055;
                  var35 = var21 * var43 * 6.0;
                  var37 = var25 * var21 * var43 * 18.0;
                  var39 = -var25 * var43 * 10.0;
            }

            double var47 = var27 * bgwhwihbukxgcmfkmlw(var8, 0.0, 9.0, 1.0);
            double var50 = var27 * bgwhwihbukxgcmfkmlw(var10, 0.0, 9.0, 1.0);
            double var45 = 1.0 + bgwhwihbukxgcmfkmlw(var12, -0.5, 0.5, 0.0) * var17 * var27;
            return new byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv(
               bgwhwihbukxgcmfkmlw(var29 * var47, -4.0, 4.0, 0.0),
               bgwhwihbukxgcmfkmlw(var31 * var47, -4.0, 4.0, 0.0),
               bgwhwihbukxgcmfkmlw(var33 * var47, -4.0, 4.0, 0.0),
               bgwhwihbukxgcmfkmlw(var35 * var50, -4320.0, 4320.0, 0.0),
               bgwhwihbukxgcmfkmlw(var37 * var50, -4320.0, 4320.0, 0.0),
               bgwhwihbukxgcmfkmlw(var39 * var50, -4320.0, 4320.0, 0.0),
               bgwhwihbukxgcmfkmlw(var45, 0.25, 3.0, 1.0)
            );
         }
      } else {
         return byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv.IDENTITY;
      }
   }

   public record bkctflqpmnptkckehdv(double x, double y, double z, double pitch, double yaw, double roll, double scale) {
      public static final byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv IDENTITY = new byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0);

      public boolean isFinite() {
         return Double.isFinite(this.x)
            && Double.isFinite(this.y)
            && Double.isFinite(this.z)
            && Double.isFinite(this.pitch)
            && Double.isFinite(this.yaw)
            && Double.isFinite(this.roll)
            && Double.isFinite(this.scale);
      }
   }
}
