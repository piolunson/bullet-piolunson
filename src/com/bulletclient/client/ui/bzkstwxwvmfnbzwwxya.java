package com.bulletclient.client.ui;

import com.bulletclient.client.util.bdzzsdelnrxpmwxmmmu;
import com.bulletclient.client.util.bhwfqjppgafybrdswnz;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_10444;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1306;
import net.minecraft.class_1664;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_5602;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_7920;
import net.minecraft.class_811;
import net.minecraft.class_9334;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class bzkstwxwvmfnbzwwxya {
   public static final float bwgpfazgsnpzqznnbuz = 70.0F;
   private static final int bovmprsnjavksutisdo = 15728880;
   private static final class_1799 bzutqkqfzbfiephidrb = new class_1799(class_1802.field_22022);
   private static final class_1799 bibtzgkjeaygunbatej = new class_1799(class_1802.field_8288);
   private static final class_2960 butdtqfabbamtodkzfg = class_2960.method_60655("bulletclient", "animation_preview_shield_blocking");

   private bzkstwxwvmfnbzwwxya() {
   }

   public static boolean bkctflqpmnptkckehdv(
      class_332 var0, com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr var1, double var2, boolean var4, int var5, int var6, int var7, int var8
   ) {
      class_310 var9 = class_310.method_1551();
      if (var9.field_1724 != null && var9.field_1687 != null && var7 > 0 && var8 > 0) {
         bhxqotgssmnhsolyerz var10 = bkctflqpmnptkckehdv(var9, var1, var2, var4);
         bkctflqpmnptkckehdv(var0, var10, var5, var6, var7, var8);
         return true;
      } else {
         return false;
      }
   }

   public static boolean bkctflqpmnptkckehdv(
      class_332 var0,
      com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp var1,
      float var2,
      boolean var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10,
      int var11
   ) {
      if (var10 > 0 && var11 > 0) {
         class_310 var12 = class_310.method_1551();
         boolean var13 = var12.field_1724 == null || var12.field_1724.method_6068() == class_1306.field_6183;
         float var14 = Math.clamp((float)var10 / var11 / 1.48F, 0.78F, 1.1F);
         if (var1.busjeufeepkgdzadmze()) {
            class_1799 var26 = var12.field_1724 == null ? class_1799.field_8037 : var12.field_1724.method_6047();
            class_1799 var27 = var12.field_1724 == null ? class_1799.field_8037 : var12.field_1724.method_6079();
            boolean var17 = var1.bjxisbcfjrojpkedwag() && var12.field_1724 != null && var26.method_7960() && !var27.method_7960();
            class_1799 var18 = var26.method_7960() && !var17 ? bzutqkqfzbfiephidrb : var26;
            class_1799 var19 = var27.method_7960() ? bibtzgkjeaygunbatej : var27;
            class_10444 var20 = bkctflqpmnptkckehdv(var12, var18, var13, var18 == var26);
            class_10444 var21 = bkctflqpmnptkckehdv(var12, var19, !var13, var19 == var27);
            ArrayList var22 = new ArrayList(2);
            if (!var20.method_65606()) {
               bhwfqjppgafybrdswnz.benumylyzzmtucdkghr var23 = bhwfqjppgafybrdswnz.bwhkeubfxxvlrrnioru(var18)
                  ? var1.grip()
                  : bhwfqjppgafybrdswnz.benumylyzzmtucdkghr.DEFAULT;
               var22.add(new bhxqotgssmnhsolyerz.benumylyzzmtucdkghr(var20, var23, var13, var2, false));
            }

            if (!var21.method_65606()) {
               boolean var28 = var19.method_31574(class_1802.field_8288)
                  && var1.btgfreeculmphtltgme()
                  && var1.bivxhckfviugjioackl() == bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw.SIDEWAYS;
               var22.add(new bhxqotgssmnhsolyerz.benumylyzzmtucdkghr(var21, bhwfqjppgafybrdswnz.benumylyzzmtucdkghr.DEFAULT, !var13, 0.0F, var28));
            }

            if (var22.isEmpty() && !var17) {
               return false;
            } else {
               bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var29 = var17 ? bkctflqpmnptkckehdv(var12, var13 ? 1.0F : -1.0F) : null;
               bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw var24 = new bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw(
                  var22, var4, var5, var6, var7, var14, var29, var13 ? 1.0F : -1.0F, var2
               );
               bhxqotgssmnhsolyerz var25 = new bhxqotgssmnhsolyerz(var24, var3 ? var1.bsiexmagmqtrzfnlnvs() : null);
               bkctflqpmnptkckehdv(var0, var25, var8, var9, var10, var11);
               return true;
            }
         } else if (var12.field_1724 == null) {
            return false;
         } else {
            bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var15 = bkctflqpmnptkckehdv(var12, var13 ? 1.0F : -1.0F);
            bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw var16 = new bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw(
               List.of(), var4, var5, var6, var7, var14, var15, var13 ? 1.0F : -1.0F, var2
            );
            bkctflqpmnptkckehdv(var0, new bhxqotgssmnhsolyerz(var16, var3 ? var1.bsiexmagmqtrzfnlnvs() : null), var8, var9, var10, var11);
            return true;
         }
      } else {
         return false;
      }
   }

   private static class_10444 bkctflqpmnptkckehdv(class_310 var0, class_1799 var1, boolean var2, boolean var3) {
      class_10444 var4 = new class_10444();
      class_811 var5 = var2 ? class_811.field_4322 : class_811.field_4321;
      class_746 var6 = var3 ? var0.field_1724 : null;
      var0.method_65386().method_65598(var4, var1, var5, var0.field_1687, var6, var6 == null ? 0 : var6.method_5628() + var5.ordinal());
      return var4;
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, bhxqotgssmnhsolyerz var1, int var2, int var3, int var4, int var5) {
      Matrix3x2fStack var6 = var0.method_51448();
      float var7 = var6.m00() * var2 + var6.m10() * var3 + var6.m20();
      float var8 = var6.m01() * var2 + var6.m11() * var3 + var6.m21();
      float var9 = var6.m00() * (var2 + var4) + var6.m10() * (var3 + var5) + var6.m20();
      float var10 = var6.m01() * (var2 + var4) + var6.m11() * (var3 + var5) + var6.m21();
      var0.method_70856(
         var1, 1.0F, new Vector3f(), new Quaternionf(), null, (int)Math.floor(var7), (int)Math.floor(var8), (int)Math.ceil(var9), (int)Math.ceil(var10)
      );
   }

   private static bhxqotgssmnhsolyerz bkctflqpmnptkckehdv(
      class_310 var0, com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr var1, double var2, boolean var4
   ) {
      var2 = Double.isFinite(var2) ? Math.clamp(var2, 0.0, 1.0) : 0.0;
      boolean var5 = var1.bxxkpkayzulcntystie().equals("Use");
      float var6 = var0.field_1724.method_6068() == class_1306.field_6183 ? 1.0F : -1.0F;
      ArrayList var7 = new ArrayList();
      class_1799 var8 = var4
         ? class_1799.field_8037
         : new class_1799(var5 ? class_1802.field_8255 : (var1.bxxkpkayzulcntystie().equals("Mine") ? class_1802.field_8377 : class_1802.field_8802));
      if (var5 && !var8.method_7960()) {
         var8.method_57379(class_9334.field_54199, butdtqfabbamtodkzfg);
      }

      var7.add(bkctflqpmnptkckehdv(var0, var1, var8, var2, var6, false, true, var5));
      return new bhxqotgssmnhsolyerz(var7);
   }

   private static bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      class_310 var0,
      com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr var1,
      class_1799 var2,
      double var3,
      float var5,
      boolean var6,
      boolean var7,
      boolean var8
   ) {
      class_10444 var9 = new class_10444();
      if (!var2.method_7960()) {
         var0.method_65386().method_65598(var9, var2, var5 > 0.0F ? class_811.field_4322 : class_811.field_4321, var0.field_1687, null, 0);
      }

      bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var10 = var2.method_7960() && !var6 ? bkctflqpmnptkckehdv(var0, var5) : null;
      boolean var11 = var1.bkctflqpmnptkckehdv(var2, var6, var7, var8);
      return new bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx(
         var9, var10, var1.bkctflqpmnptkckehdv(var3, var5, var6, var7, var8, var11), var5, var7 && !var8 ? (float)var3 : 0.0F, var8, var11
      );
   }

   private static bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_310 var0, float var1) {
      boolean var2 = var0.field_1724.method_52814().comp_1629() == class_7920.field_41122;
      class_591 var3 = new class_591(var0.method_31974().method_32072(var2 ? class_5602.field_27581 : class_5602.field_27577), var2);
      var3.field_27433.field_3674 = -0.1F;
      var3.field_3401.field_3674 = 0.1F;
      var3.field_3484.field_3665 = var0.field_1724.method_74091(class_1664.field_7568);
      var3.field_3486.field_3665 = var0.field_1724.method_74091(class_1664.field_7570);
      class_630 var4 = var1 > 0.0F ? var3.field_3401 : var3.field_27433;
      class_1921 var5 = class_12249.method_76000(var0.field_1724.method_52814().comp_1626().comp_3627());
      return (var2x, var3x) -> var3x.method_73491(var4, var2x, var5, 15728880, class_4608.field_21444, null);
   }

   public static void bkctflqpmnptkckehdv(bhxqotgssmnhsolyerz var0, class_11659 var1) {
      if (var0.bbrabeaymctlghfcuob() != null) {
         bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw var8 = var0.bbrabeaymctlghfcuob();
         if (var8.arm() != null) {
            class_4587 var9 = new class_4587();
            var9.method_46416(var8.sway(), 0.16F + var8.bob(), -0.34F / var8.zoom());
            var9.method_22907(class_7833.field_40714.rotationDegrees(var8.pitch()));
            var9.method_22907(class_7833.field_40716.rotationDegrees(var8.yaw()));
            bkctflqpmnptkckehdv(var9, var8.armSide(), var8.armSwing());
            var8.arm().submit(var9, var1);
         }

         for (bhxqotgssmnhsolyerz.benumylyzzmtucdkghr var11 : var8.items()) {
            bkctflqpmnptkckehdv(var11, var8, var1);
         }
      } else {
         class_4587 var2 = new class_4587();

         for (bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx var4 : var0.bwocuodagclmgbkatct()) {
            var2.method_22903();

            try {
               bkctflqpmnptkckehdv(var2, var4.motion());
               if (var4.arm() != null) {
                  bkctflqpmnptkckehdv(var2, var4.side(), var4.swing());
                  var4.arm().submit(var2, var1);
               } else if (!var4.item().method_65606()) {
                  if (var4.referenceItemPose()) {
                     var2.method_46416(var4.side() * 0.56F, -0.52F, -0.72F);
                  } else {
                     bkctflqpmnptkckehdv(var2, var4.side(), var4.swing(), var4.blocking());
                  }

                  var4.item().method_65604(var2, var1, 15728880, class_4608.field_21444, 0);
               }
            } finally {
               var2.method_22909();
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(bhxqotgssmnhsolyerz.benumylyzzmtucdkghr var0, bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw var1, class_11659 var2) {
      var0.item().method_65604(bkctflqpmnptkckehdv(var0, var1), var2, 15728880, class_4608.field_21444, 0);
   }

   private static class_4587 bkctflqpmnptkckehdv(bhxqotgssmnhsolyerz.benumylyzzmtucdkghr var0, bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw var1) {
      class_4587 var2 = new class_4587();
      float var3 = var0.right() ? 1.0F : -1.0F;
      var2.method_46416(var1.sway(), 0.18F + var1.bob(), -0.31F / var1.zoom());
      var2.method_22907(class_7833.field_40714.rotationDegrees(var1.pitch()));
      var2.method_22907(class_7833.field_40716.rotationDegrees(var1.yaw()));
      var2.method_46416(-0.2F * var3, 0.0F, 0.0F);
      if (var0.sidewaysTotem()) {
         bdzzsdelnrxpmwxmmmu.bkctflqpmnptkckehdv(var2, var0.right());
      }

      if (var0.grip().preset() == bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw.SIDEWAYS) {
         var0.grip().applySideways(var2, var0.right(), var0.swing());
      } else {
         var0.grip().applyDefaultAdjustment(var2, var0.right());
         bkctflqpmnptkckehdv(var2, var3, var0.swing(), false);
      }

      return var2;
   }

   static Vector2f bkctflqpmnptkckehdv(bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw var0, int var1, int var2) {
      if (var0.items().isEmpty()) {
         return new Vector2f(0.5F, 0.5F);
      } else {
         Matrix4f var3 = new Matrix4f().perspective(1.2217305F, (float)var1 / var2, 0.05F, 100.0F);
         class_4587 var4 = bkctflqpmnptkckehdv((bhxqotgssmnhsolyerz.benumylyzzmtucdkghr)var0.items().getFirst(), var0);
         Vector4f var5 = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
         var4.method_23760().method_23761().transform(var5);
         var3.transform(var5);
         return !(var5.w <= 0.0F) && Float.isFinite(var5.w)
            ? new Vector2f(var5.x / var5.w * 0.5F + 0.5F, var5.y / var5.w * 0.5F + 0.5F)
            : new Vector2f(0.5F, 0.5F);
      }
   }

   private static void bkctflqpmnptkckehdv(class_4587 var0, com.bulletclient.client.util.byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv var1) {
      if (var1 != null && var1.isFinite()) {
         var0.method_22904(var1.x(), var1.y(), var1.z());
         var0.method_22907(class_7833.field_40714.rotationDegrees((float)var1.pitch()));
         var0.method_22907(class_7833.field_40716.rotationDegrees((float)var1.yaw()));
         var0.method_22907(class_7833.field_40718.rotationDegrees((float)var1.roll()));
         var0.method_22905((float)var1.scale(), (float)var1.scale(), (float)var1.scale());
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, float var1, float var2, boolean var3) {
      float var4 = class_3532.method_15355(Math.clamp(var2, 0.0F, 1.0F));
      if (!var3) {
         var0.method_46416(
            var1 * -0.4F * class_3532.method_15374(var4 * (float) Math.PI),
            0.2F * class_3532.method_15374(var4 * 2.0F * (float) Math.PI),
            -0.2F * class_3532.method_15374(var2 * (float) Math.PI)
         );
      }

      var0.method_46416(var1 * 0.56F, -0.52F, -0.72F);
      if (!var3) {
         float var5 = class_3532.method_15374(var2 * var2 * (float) Math.PI);
         float var6 = class_3532.method_15374(var4 * (float) Math.PI);
         var0.method_22907(class_7833.field_40716.rotationDegrees(var1 * (45.0F - var5 * 20.0F)));
         var0.method_22907(class_7833.field_40718.rotationDegrees(var1 * var6 * -20.0F));
         var0.method_22907(class_7833.field_40714.rotationDegrees(var6 * -80.0F));
         var0.method_22907(class_7833.field_40716.rotationDegrees(var1 * -45.0F));
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, float var1, float var2) {
      float var3 = class_3532.method_15355(Math.clamp(var2, 0.0F, 1.0F));
      var0.method_46416(
         var1 * (-0.3F * class_3532.method_15374(var3 * (float) Math.PI) + 0.64000005F),
         0.4F * class_3532.method_15374(var3 * 2.0F * (float) Math.PI) - 0.6F,
         -0.4F * class_3532.method_15374(var2 * (float) Math.PI) - 0.71999997F
      );
      var0.method_22907(class_7833.field_40716.rotationDegrees(var1 * 45.0F));
      var0.method_22907(class_7833.field_40716.rotationDegrees(var1 * class_3532.method_15374(var3 * (float) Math.PI) * 70.0F));
      var0.method_22907(class_7833.field_40718.rotationDegrees(var1 * class_3532.method_15374(var2 * var2 * (float) Math.PI) * -20.0F));
      var0.method_46416(var1 * -1.0F, 3.6F, 3.5F);
      var0.method_22907(class_7833.field_40718.rotationDegrees(var1 * 120.0F));
      var0.method_22907(class_7833.field_40714.rotationDegrees(200.0F));
      var0.method_22907(class_7833.field_40716.rotationDegrees(var1 * -135.0F));
      var0.method_46416(var1 * 5.6F, 0.0F, 0.0F);
   }
}
