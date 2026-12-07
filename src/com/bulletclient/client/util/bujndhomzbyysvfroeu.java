package com.bulletclient.client.util;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import java.nio.file.Path;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_742;
import net.minecraft.class_7923;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public final class bujndhomzbyysvfroeu {
   private static final blktsufochzcejrakav bfbbmqiojxqvgtlduld = new blktsufochzcejrakav();
   private static bsqtgabosjesszyvzql btafjnfamnwbqywhglo;
   private static Object brtrqdjaojhkiehriqq;
   private static Object bqvfnbleutdmpguxhqn;
   private static Object bssjifcbliuubueddkh;
   private static class_1792 bohehvktfcjhbypnimb;
   private static Path bimsmrnbxtkryeqdyep;
   private static ExecutorService bvhmelgsguaffuwkyqj;
   private static int bcrwtifoiiccybbgmhf;
   private static String bxzshxmhngwxxrqfdxj = "manual";
   private static String owner = "Vanilla";

   private bujndhomzbyysvfroeu() {
   }

   public static void bvfdkggjqddsjbfwtoe(String var0) {
      if (btafjnfamnwbqywhglo == null && bcrwtifoiiccybbgmhf < 4 && !bfbbmqiojxqvgtlduld.bxawwhejgcxwudkgcbm()) {
         class_310 var1 = class_310.method_1551();
         if (var1.method_18854() && var1.field_1724 != null && var1.field_1687 != null && var1.method_1562() != null) {
            brtrqdjaojhkiehriqq = var1.field_1724;
            bqvfnbleutdmpguxhqn = var1.field_1687;
            bssjifcbliuubueddkh = var1.method_1562().method_48296();
            bimsmrnbxtkryeqdyep = var1.field_1697.toPath().resolve("logs/bulletclient-spear-reach-trace.jsonl");
            bxzshxmhngwxxrqfdxj = "manual";
            owner = "Vanilla";
            bohehvktfcjhbypnimb = null;
            btafjnfamnwbqywhglo = new bsqtgabosjesszyvzql(++bcrwtifoiiccybbgmhf, var1.field_1724.field_6012, System.nanoTime(), bsyfbbcmziiejvzepzp(var1), var0);
         }
      }
   }

   public static void bszckwcugsbsuzhekpq(String var0, String var1) {
      if (btafjnfamnwbqywhglo != null) {
         class_310 var2 = bpuqyrfgnuklvlfbyeh();
         if (var2 != null) {
            bxzshxmhngwxxrqfdxj = var0;
            owner = var1;
            btafjnfamnwbqywhglo.bkctflqpmnptkckehdv(var2.field_1724.field_6012, System.nanoTime(), bsyfbbcmziiejvzepzp(var2));
            bxanwbcouimjidkeoit();
         }
      }
   }

   public static void bzujzkwqutjsgvveokp(String var0, String var1) {
      if (btafjnfamnwbqywhglo != null) {
         class_310 var2 = bpuqyrfgnuklvlfbyeh();
         if (var2 != null) {
            owner = var1;
            btafjnfamnwbqywhglo.bkctflqpmnptkckehdv(var0, var2.field_1724.field_6012, System.nanoTime(), bsyfbbcmziiejvzepzp(var2), Integer.MIN_VALUE, false);
            bxanwbcouimjidkeoit();
         }
      }
   }

   public static void bkctflqpmnptkckehdv(int var0, String var1, boolean var2) {
      if (btafjnfamnwbqywhglo != null) {
         class_310 var3 = bpuqyrfgnuklvlfbyeh();
         if (var3 != null) {
            owner = var1;
            btafjnfamnwbqywhglo.bkctflqpmnptkckehdv("slot_attempt", var3.field_1724.field_6012, System.nanoTime(), bsyfbbcmziiejvzepzp(var3), var0, var2);
            bxanwbcouimjidkeoit();
         }
      }
   }

   public static void bslpuyiphvidqjaiefw(String var0) {
      bzujzkwqutjsgvveokp("native_start", var0);
   }

   public static void benumylyzzmtucdkghr(class_742 var0, class_1268 var1, class_1799 var2, float var3, float var4) {
      if (btafjnfamnwbqywhglo != null) {
         if (var1 == class_1268.field_5808 && var0 == brtrqdjaojhkiehriqq) {
            class_310 var5 = bpuqyrfgnuklvlfbyeh();
            if (var5 != null) {
               class_1792 var6 = var2.method_7909();
               if (var6 != bohehvktfcjhbypnimb) {
                  bohehvktfcjhbypnimb = var6;
                  btafjnfamnwbqywhglo.bkctflqpmnptkckehdv(bibtpzeosqcslbgzcnv(var2), var5.field_1724.field_6012, System.nanoTime(), bsyfbbcmziiejvzepzp(var5));
                  bxanwbcouimjidkeoit();
                  if (btafjnfamnwbqywhglo == null) {
                     return;
                  }
               }

               btafjnfamnwbqywhglo.byjelzpbojcrbjcccwc(var3, var4);
            }
         }
      }
   }

   public static void bimobfjadcpavqmkrgb(String var0) {
      if (btafjnfamnwbqywhglo != null && class_310.method_1551().method_18854()) {
         btafjnfamnwbqywhglo.bupjcdexpmkvgzzrtxp(var0, btafjnfamnwbqywhglo.bucvhtfzklkhjcenoby());
         bxanwbcouimjidkeoit();
      }
   }

   private static class_310 bpuqyrfgnuklvlfbyeh() {
      class_310 var0 = class_310.method_1551();
      if (!var0.method_18854()) {
         return null;
      } else if (var0.field_1724 != brtrqdjaojhkiehriqq
         || var0.field_1687 != bqvfnbleutdmpguxhqn
         || var0.method_1562() == null
         || var0.method_1562().method_48296() != bssjifcbliuubueddkh) {
         bimobfjadcpavqmkrgb("context_change");
         return null;
      } else if (btafjnfamnwbqywhglo.bvgzgwrclrwtmyyzdmz(var0.field_1724.field_6012, System.nanoTime())) {
         bxanwbcouimjidkeoit();
         return null;
      } else {
         return var0;
      }
   }

   private static bsqtgabosjesszyvzql.bkctflqpmnptkckehdv bsyfbbcmziiejvzepzp(class_310 var0) {
      boolean var1 = false;
      boolean var2 = false;

      try {
         class_306 var3 = ((KeyMappingAccessor)var0.field_1690.field_1886).getKey();
         if (var3.method_1442() == class_307.field_1672 && var3.method_1444() >= 0 && var3.method_1444() <= 7) {
            var2 = true;
            var1 = GLFW.glfwGetMouseButton(var0.method_22683().method_4490(), var3.method_1444()) == 1;
         } else if (var3.method_1442() == class_307.field_1668 && var3.method_1444() >= 0) {
            var2 = true;
            var1 = class_3675.method_15987(var0.method_22683(), var3.method_1444());
         }
      } catch (RuntimeException var4) {
         var2 = false;
      }

      return new bsqtgabosjesszyvzql.bkctflqpmnptkckehdv(
         var0.field_1724.method_31548().method_67532(),
         bibtpzeosqcslbgzcnv(var0.field_1724.method_6047()),
         owner,
         bxzshxmhngwxxrqfdxj,
         var1,
         var2,
         var0.field_1690.field_1886.method_1434(),
         var0.field_1690.field_1904.method_1434(),
         var0.field_1724.method_24828(),
         var0.field_1724.method_6115(),
         var0.field_1724.field_6017,
         var0.field_1724.method_7261(0.0F)
      );
   }

   private static String bibtpzeosqcslbgzcnv(class_1799 var0) {
      return class_7923.field_41178.method_10221(var0.method_7909()).toString();
   }

   private static void bxanwbcouimjidkeoit() {
      if (btafjnfamnwbqywhglo != null && btafjnfamnwbqywhglo.bstwjckmfdbcnraegbs()) {
         String var0 = btafjnfamnwbqywhglo.bldzqamghmfzqkhgiuf();
         Path var1 = bimsmrnbxtkryeqdyep;
         btafjnfamnwbqywhglo = null;
         bssjifcbliuubueddkh = null;
         bqvfnbleutdmpguxhqn = null;
         brtrqdjaojhkiehriqq = null;
         bohehvktfcjhbypnimb = null;
         bimsmrnbxtkryeqdyep = null;
         if (!bfbbmqiojxqvgtlduld.bxawwhejgcxwudkgcbm()) {
            try {
               if (bvhmelgsguaffuwkyqj == null) {
                  bvhmelgsguaffuwkyqj = Executors.newSingleThreadExecutor(var0x -> {
                     Thread var1x = new Thread(var0x, "bullet-spear-trace");
                     var1x.setDaemon(true);
                     return var1x;
                  });
               }

               bvhmelgsguaffuwkyqj.execute(() -> bfbbmqiojxqvgtlduld.bsxubcxqdnuuobulofm(var1, var0));
            } catch (RuntimeException var3) {
               bfbbmqiojxqvgtlduld.fail();
            }
         }
      }
   }
}
