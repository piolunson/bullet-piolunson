package com.bulletclient.client.util.sky;

import com.bulletclient.client.ui.StreamProofOverlay;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class bhchzcpptyvoksmewkr {
   private static final class_310 bceczcfsbisleqgusig = class_310.method_1551();
   private static Object bqvfnbleutdmpguxhqn;
   private static boolean bjwxebiyyyaxkxjgxly;
   private static boolean bffdthxzywfqzjzhzha;
   private static boolean bippqtxsumldgrldzcp;
   private static boolean builgjpcjarzgponldb;
   private static boolean bwweumhqqethmaefonn;
   private static long bcejmfqorgdenoemocy;
   private static double bgnshyigfhzvfdpgbeu;
   private static double bgrsuosmxaamwycpgio;

   private bhchzcpptyvoksmewkr() {
   }

   private static bvgzgwrclrwtmyyzdmz bxhnmplhpoluiidxxed() {
      return StreamProofOverlay.bgzxtxglarkaevurudn() ? com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bgdshvvloldoadaocef() : null;
   }

   public static void beixkrtpxtetdtwojqv() {
      boolean var0 = StreamProofOverlay.bqxfukxegieqlilrrzm();
      if (var0 != builgjpcjarzgponldb) {
         builgjpcjarzgponldb = var0;
         bwweumhqqethmaefonn = true;
         bssjifcbliuubueddkh.becwcijvkntprarvpxs(!var0);
      }
   }

   public static void tick() {
      beixkrtpxtetdtwojqv();
      bvgzgwrclrwtmyyzdmz var0 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bgdshvvloldoadaocef();
      if (bceczcfsbisleqgusig.field_1687 != null && bceczcfsbisleqgusig.field_1724 != null && var0 != null) {
         if (bqvfnbleutdmpguxhqn != bceczcfsbisleqgusig.field_1687) {
            bupjcdexpmkvgzzrtxp();
            bqvfnbleutdmpguxhqn = bceczcfsbisleqgusig.field_1687;
         }

         class_2338 var1 = class_2338.method_49638(bceczcfsbisleqgusig.field_1773.method_19418().method_71156());
         int var2 = bceczcfsbisleqgusig.field_1687.method_8314(class_1944.field_9284, var1);
         if (bceczcfsbisleqgusig.field_1687.method_8311(var1) || var2 >= 8) {
            bjwxebiyyyaxkxjgxly = false;
         } else if (var2 <= 4) {
            bjwxebiyyyaxkxjgxly = true;
         }

         boolean var3 = var0.bbsmgwambuisrazxprb.bmwcsftxhkayxvxszyk()
            && !var0.bimkvkmogjexqactham.bmwcsftxhkayxvxszyk()
            && (!var0.bjonshffqfledjmwnde.bmwcsftxhkayxvxszyk() || bjwxebiyyyaxkxjgxly);
         long var4 = System.nanoTime();
         if (var3 != bffdthxzywfqzjzhzha) {
            bgnshyigfhzvfdpgbeu = bqrxejadqphhzhnpirb(var4);
            bgrsuosmxaamwycpgio = var3 ? 1.0 : 0.0;
            bcejmfqorgdenoemocy = var4;
            bffdthxzywfqzjzhzha = var3;
         }

         float var6 = (float)bqrxejadqphhzhnpirb(var4);
         if (var0.bxtnoobamyfoprnkpbf.bzasaihdbjxonxhsoky("Dynamic") && var6 > 0.001F) {
            bssjifcbliuubueddkh.bkctflqpmnptkckehdv(
               bceczcfsbisleqgusig.field_1687,
               var1,
               (float)var0.bpnkrusnckarjrmerjt.bhjfvyxsgudcgswdbor(),
               Math.round((float)var0.bcpquitdjeneuadczka.bhjfvyxsgudcgswdbor() * var6)
            );
         } else {
            bssjifcbliuubueddkh.bupjcdexpmkvgzzrtxp();
         }
      } else {
         bupjcdexpmkvgzzrtxp();
      }
   }

   private static double bqrxejadqphhzhnpirb(long var0) {
      double var2 = Math.clamp((var0 - bcejmfqorgdenoemocy) / 4.5E8, 0.0, 1.0);
      return bgnshyigfhzvfdpgbeu + (bgrsuosmxaamwycpgio - bgnshyigfhzvfdpgbeu) * (0.5 - 0.5 * Math.cos(Math.PI * var2));
   }

   public static boolean bxxahpbipmllcftmlok(boolean var0) {
      if (StreamProofOverlay.burxgnnbjxvqlsgnfix()) {
         return true;
      } else {
         bvgzgwrclrwtmyyzdmz var1 = bxhnmplhpoluiidxxed();
         boolean var2 = var1 != null
            && (
               var1.bimkvkmogjexqactham.bmwcsftxhkayxvxszyk() && var1.bycoerxfxunkqvdjbqq.bhjfvyxsgudcgswdbor() > 0.0
                  || (bffdthxzywfqzjzhzha || bqrxejadqphhzhnpirb(System.nanoTime()) > 0.001) && !var1.bxtnoobamyfoprnkpbf.bzasaihdbjxonxhsoky("Dynamic")
            );
         boolean var3 = var0 || var2 || bippqtxsumldgrldzcp || bwweumhqqethmaefonn;
         bwweumhqqethmaefonn = false;
         bippqtxsumldgrldzcp = var2;
         return var3;
      }
   }

   public static double bztadlqujknlfqntywz(double var0) {
      bvgzgwrclrwtmyyzdmz var2 = bxhnmplhpoluiidxxed();
      return var2 != null && var2.bxtnoobamyfoprnkpbf.bzasaihdbjxonxhsoky("Gamma") && !var2.bimkvkmogjexqactham.bmwcsftxhkayxvxszyk()
         ? var0 + (1337.0 - var0) * bqrxejadqphhzhnpirb(System.nanoTime())
         : var0;
   }

   public static float bprnrggxkjavxdbroxw(float var0) {
      bvgzgwrclrwtmyyzdmz var1 = bxhnmplhpoluiidxxed();
      if (var1 == null) {
         return var0;
      } else if (var1.bimkvkmogjexqactham.bmwcsftxhkayxvxszyk() && var1.bycoerxfxunkqvdjbqq.bhjfvyxsgudcgswdbor() > 0.0) {
         return -((float)var1.bycoerxfxunkqvdjbqq.bhjfvyxsgudcgswdbor()) / 100.0F;
      } else {
         return var1.bxtnoobamyfoprnkpbf.bzasaihdbjxonxhsoky("Effect") && !var1.bimkvkmogjexqactham.bmwcsftxhkayxvxszyk()
            ? Math.max(var0, (float)bqrxejadqphhzhnpirb(System.nanoTime()))
            : var0;
      }
   }

   public static float biwzzcptwarlwsbpttu(float var0, float var1) {
      bvgzgwrclrwtmyyzdmz var2 = bxhnmplhpoluiidxxed();
      return var2 != null && var2.bimkvkmogjexqactham.bmwcsftxhkayxvxszyk() && var2.bycoerxfxunkqvdjbqq.bhjfvyxsgudcgswdbor() > 0.0 ? var0 : var1;
   }

   public static Vector3fc bkctflqpmnptkckehdv(Vector3fc var0) {
      bvgzgwrclrwtmyyzdmz var1 = bxhnmplhpoluiidxxed();
      if (var1 != null && var1.bimkvkmogjexqactham.bmwcsftxhkayxvxszyk() && !(var1.bycoerxfxunkqvdjbqq.bhjfvyxsgudcgswdbor() <= 0.0)) {
         int var2 = var1.bedfhxwstcrvrrxneci();
         return new Vector3f((var2 >> 16 & 0xFF) / 255.0F, (var2 >> 8 & 0xFF) / 255.0F, (var2 & 0xFF) / 255.0F);
      } else {
         return var0;
      }
   }

   public static void bupjcdexpmkvgzzrtxp() {
      bssjifcbliuubueddkh.bupjcdexpmkvgzzrtxp();
      bqvfnbleutdmpguxhqn = null;
      bffdthxzywfqzjzhzha = false;
      bjwxebiyyyaxkxjgxly = false;
      bgrsuosmxaamwycpgio = 0.0;
      bgnshyigfhzvfdpgbeu = 0.0;
      bcejmfqorgdenoemocy = System.nanoTime();
   }
}
