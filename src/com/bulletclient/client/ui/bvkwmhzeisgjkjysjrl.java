package com.bulletclient.client.ui;

import com.bulletclient.client.util.bplqzitsvjxtbyiqjgk;
import com.bulletclient.client.util.bxrvlhdblkyivcucihw;
import java.math.BigDecimal;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public final class bvkwmhzeisgjkjysjrl {
   public static final float bchuzgexqruxfojkeaz = 10.5F;
   public static final float bogdgrvunsujtbnknif = 12.0F;
   private static final Map<class_327, Float> bvffluhzignmfeopsbm = new IdentityHashMap();

   private bvkwmhzeisgjkjysjrl() {
   }

   public static int bncrmdplrtlckzatdao() {
      return bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc;
   }

   public static int bxryywwofbdhwcudvqo() {
      return bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify;
   }

   public static int botxgrqcogytllcvcrl() {
      return bxlrbwggitbjmynjyzm.btliwmdhugeyluupibm;
   }

   public static void btktsyzjpevueiiqpxe(class_332 var0, int var1, int var2, int var3, int var4) {
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var0,
         var1,
         var2,
         var3,
         var4,
         9,
         bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bwktssblxjidiusrrdb, 0.96F),
         bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo, 0.94F),
         bgjhoigqladbdbpwxzc()
      );
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var0, var1 + 1, var2 + 1, var3 - 2, Math.min(36, var4 - 2), 8, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-1, 0.025F), 16777215, true, false
      );
   }

   public static int bgjhoigqladbdbpwxzc() {
      return bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts, bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, 0.15F);
   }

   public static int bxktfcvzatnapwmxtet() {
      return bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, 0.11F);
   }

   public static class_327 bkctflqpmnptkckehdv(float var0, class_327 var1) {
      return bkctflqpmnptkckehdv(var0, 2.0F, var1);
   }

   public static class_327 bkctflqpmnptkckehdv(float var0, float var1, class_327 var2) {
      class_327 var3 = bxrvlhdblkyivcucihw.bzujzkwqutjsgvveokp(var0, var1);
      if (var3 == null) {
         var3 = bxrvlhdblkyivcucihw.bdyoawrbljahdmcyqqi(var0);
      }

      if (var3 == null) {
         return var2;
      } else {
         bvffluhzignmfeopsbm.put(var3, var0);
         return var3;
      }
   }

   public static class_327 benumylyzzmtucdkghr(float var0, class_327 var1) {
      class_327 var2 = bxrvlhdblkyivcucihw.bimobfjadcpavqmkrgb(var0, 4.0F);
      if (var2 == null) {
         return bkctflqpmnptkckehdv(var0, var1);
      } else {
         bvffluhzignmfeopsbm.put(var2, var0);
         return var2;
      }
   }

   public static int bkctflqpmnptkckehdv(bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw var0) {
      return var0 == bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.STUDIO ? 32 : 24;
   }

   public static int benumylyzzmtucdkghr(bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw var0) {
      return var0 == bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.STUDIO ? 22 : 18;
   }

   public static int btktsyzjpevueiiqpxe(class_327 var0) {
      Float var1 = (Float)bvffluhzignmfeopsbm.get(var0);
      return var1 == null ? 9 : bxrvlhdblkyivcucihw.bxxahpbipmllcftmlok(var1);
   }

   public static int bfxqezogxjgsojjjzvw(class_327 var0, int var1, int var2) {
      return var1 + Math.max(0, (var2 - btktsyzjpevueiiqpxe(var0)) / 2) + 1;
   }

   public static void bfxqezogxjgsojjjzvw(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5) {
      Float var6 = (Float)bvffluhzignmfeopsbm.get(var1);
      int var7 = var6 == null ? var4 : bxrvlhdblkyivcucihw.brdmrfeixepxqautxdi(var6, var4);
      if (!bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv(var0, var1, var2, (float)var3, (float)var7, var5, false)) {
         var0.method_51448().pushMatrix();

         try {
            bjbuqboszjjecjhwvtr(var0, var3, var7);
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var1, var2, var3, var7, var5, false);
         } finally {
            var0.method_51448().popMatrix();
         }
      }
   }

   public static float bdyoawrbljahdmcyqqi(class_332 var0) {
      return var0.method_51448().m00() * class_310.method_1551().method_22683().method_4495();
   }

   public static void bjbuqboszjjecjhwvtr(class_332 var0, int var1, int var2) {
      Matrix3x2fStack var3 = var0.method_51448();
      if (!(Math.abs(var3.m01()) > 1.0E-4F) && !(Math.abs(var3.m10()) > 1.0E-4F)) {
         double var4 = class_310.method_1551().method_22683().method_4495();
         double var6 = var3.m00() * var4;
         double var8 = var3.m11() * var4;
         if (!(var6 <= 1.0E-4) && !(var8 <= 1.0E-4) && Double.isFinite(var6) && Double.isFinite(var8)) {
            double var10 = var1 * var6 + var3.m20() * var4;
            double var12 = var2 * var8 + var3.m21() * var4;
            var3.translate((float)((Math.rint(var10) - var10) / var6), (float)((Math.rint(var12) - var12) / var8));
         }
      }
   }

   public static void bvvjsfohvxmiundfxqx(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5, int var6) {
      bfxqezogxjgsojjjzvw(var0, var1, var2, var3 + (var4 - var1.method_1727(var2)) / 2, var5, var6);
   }

   public static void brtrqdjaojhkiehriqq(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5) {
      if (bvffluhzignmfeopsbm.containsKey(var1)) {
         bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var4, var5);
      } else {
         if (bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv(var0, var1, var2, (float)var3, (float)var4, var5, true)) {
            return;
         }

         var0.method_51448().pushMatrix();

         try {
            bjbuqboszjjecjhwvtr(var0, var3, var4);
            bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var4, var5);
         } finally {
            var0.method_51448().popMatrix();
         }
      }
   }

   public static void bqvfnbleutdmpguxhqn(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5) {
      bfxqezogxjgsojjjzvw(var0, var1, var2, var3 - var1.method_1727(var2), var4, var5);
   }

   public static void bvgzgwrclrwtmyyzdmz(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5) {
      bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var4, var5, true);
   }

   public static void bfxqezogxjgsojjjzvw(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5, boolean var6) {
      if (!bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv(var0, var1, var2, (float)var3, (float)var4, var5, var6)) {
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var5, var6);
      }
   }

   public static void bsxubcxqdnuuobulofm(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5, int var6) {
      bvgzgwrclrwtmyyzdmz(var0, var1, var2, var3 + (var4 - var1.method_1727(var2)) / 2, var5, var6);
   }

   public static void bssjifcbliuubueddkh(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5) {
      bvgzgwrclrwtmyyzdmz(var0, var1, var2, var3 - var1.method_1727(var2), var4, var5);
   }

   public static void bssjifcbliuubueddkh(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var3 >= 3 && var4 >= 3) {
         bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, 9, var5, var6, bgjhoigqladbdbpwxzc());
      }
   }

   public static void bfxqezogxjgsojjjzvw(class_332 var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, class_327 var1, int var2, int var3, int var4, int var5, String var6, boolean var7, boolean var8) {
      bfxqezogxjgsojjjzvw(var0, var2, var3, var4, var5, var7, var8);
      bfxqezogxjgsojjjzvw(var0, var1, var6, var2 + (var4 - var1.method_1727(var6)) / 2, bfxqezogxjgsojjjzvw(var1, var3, var5), bncrmdplrtlckzatdao());
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, boolean var3, boolean var4) {
      bsxubcxqdnuuobulofm(var0, var1, var2, var3 ? 1.0F : 0.0F, var4 ? 1.0F : 0.0F);
   }

   public static void bsxubcxqdnuuobulofm(class_332 var0, int var1, int var2, float var3, float var4) {
      bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv(var0, var1, var2, var3, var4);
   }

   public static String bmxhdmsyyewusypwexs(double var0) {
      return BigDecimal.valueOf(var0).stripTrailingZeros().toPlainString();
   }
}
