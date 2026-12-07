package com.bulletclient.client.util;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;

public final class bcrzzofeumkoltukdab {
   private static final int baxxguzgrugqnncfejj = 32768;
   private static final int bfsccwjjhmxoqsmhmoq = 4096;
   private static final double bwbkbentuisxaphohru = 9216.0;
   private static final double blblhtllsedtcuqxber = Math.sqrt(3.0) * 0.5;
   private static final long bvrviktcsodmmkycqss = 100000000L;
   private static final int bzwzfkduyzrarpraboh = -10033409;
   private static bngkmnybykltjerwmep bgxdigmnocbomvzfhnu;
   private static WeakReference<Object> bxndssopucitemhccgp = new WeakReference(null);
   private static class_2338 bhhadgnyhkupdgcbvdl;
   private static List<bcrzzofeumkoltukdab.bfxqezogxjgsojjjzvw> bfnbbrwrcrcsyrgqkws = List.of();
   private static List<bcrzzofeumkoltukdab.bkctflqpmnptkckehdv> bsxdqcquufwhzukignn = List.of();
   private static int[] baeqqtrrbugtdgwlzim = new int[0];
   private static int bqpuoqucbujjqxehllj;
   private static final List<class_243> bdsuzwtjibarqhxzuby = new ArrayList();

   private bcrzzofeumkoltukdab() {
   }

   public static void bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var0, class_4587 var1, class_4597 var2) {
      class_310 var3 = class_310.method_1551();
      if (var0.bmnlazfyiniofvblrgj() && var3.field_1724 != null && var3.field_1687 != null && var1 != null && var2 != null) {
         class_2338 var4 = var0.bgzvrxfezketqqsmfir();
         bngkmnybykltjerwmep var5 = var0.bbyuxtrxsfyvpegpdtn();
         if (var4 != null && var5 != null) {
            if (bgxdigmnocbomvzfhnu != var5 || bxndssopucitemhccgp.get() != var3.field_1687 || !var4.equals(bhhadgnyhkupdgcbvdl)) {
               bkctflqpmnptkckehdv(var0, var5, var4, var3.field_1687);
            }

            boolean var6 = var0.bqxedammwhjmhbpqkrm().equals("Solid");
            float var7 = var6 ? 0.58F : 0.43F;
            int var8 = com.bulletclient.client.ui.bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-10033409, var6 ? 0.9F : 0.82F);
            int var9 = com.bulletclient.client.ui.bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-10104833, 0.2F);
            long var10 = System.nanoTime();
            bdsuzwtjibarqhxzuby.clear();
            if (++bqpuoqucbujjqxehllj == 0) {
               Arrays.fill(baeqqtrrbugtdgwlzim, 0);
               bqpuoqucbujjqxehllj = 1;
            }

            boolean var12 = bgcwxjkavapwgrndxbe.bbhfrprvqiqlkbkfkru();

            try {
               bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(false);
               int var13 = 0;

               for (bcrzzofeumkoltukdab.bfxqezogxjgsojjjzvw var15 : bfnbbrwrcrcsyrgqkws) {
                  if (var13 >= 4096) {
                     break;
                  }

                  if (!(
                        var3.field_1724
                              .method_5649(var15.bzmifxipqnqiniadmar.field_1352, var15.bzmifxipqnqiniadmar.field_1351, var15.bzmifxipqnqiniadmar.field_1350)
                           > 9216.0
                     )
                     && bgcwxjkavapwgrndxbe.brtrqdjaojhkiehriqq(var15.bzmifxipqnqiniadmar, blblhtllsedtcuqxber)) {
                     if (!var15.byqljomrcmxmlmzfzkd || var10 - var15.bbciyzmsepxoledwyik >= 100000000L) {
                        var15.beskosecwzeodbjixox = var15.bfcjxpkcsqloamsviyc != null
                           && bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw(var3.field_1687.method_8320(var15.bfyhfomkdqzmoodkmvy), var15.bfcjxpkcsqloamsviyc);
                        var15.byqljomrcmxmlmzfzkd = true;
                        var15.bbciyzmsepxoledwyik = var10;
                     }

                     if (!var15.beskosecwzeodbjixox) {
                        var13++;
                        boolean var16 = var15.bfcjxpkcsqloamsviyc != null
                           && buqnhhqfbobpqigaewe.bkctflqpmnptkckehdv(var1, var2, var15.bfyhfomkdqzmoodkmvy, var15.bfcjxpkcsqloamsviyc, var7);
                        if (!var16 && var15.bfcjxpkcsqloamsviyc != null && !var15.bfcjxpkcsqloamsviyc.method_26227().method_15769()) {
                           bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var1, var2, var15.bwpirtbhwkutmxleeqc, var9);
                        }

                        for (int var20 : var15.bnpbruwvlfwvbezrvmo) {
                           if (baeqqtrrbugtdgwlzim[var20] != bqpuoqucbujjqxehllj) {
                              baeqqtrrbugtdgwlzim[var20] = bqpuoqucbujjqxehllj;
                              bcrzzofeumkoltukdab.bkctflqpmnptkckehdv var21 = (bcrzzofeumkoltukdab.bkctflqpmnptkckehdv)bsxdqcquufwhzukignn.get(var20);
                              bdsuzwtjibarqhxzuby.add(var21.from());
                              bdsuzwtjibarqhxzuby.add(var21.to());
                           }
                        }
                     }
                  }
               }

               bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var1, var2, bdsuzwtjibarqhxzuby, var8, 1.0F);
            } finally {
               bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var12);
            }
         }
      } else {
         bupjcdexpmkvgzzrtxp();
      }
   }

   private static void bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var0, bngkmnybykltjerwmep var1, class_2338 var2, Object var3
   ) {
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      HashMap var6 = new HashMap();

      for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var8 : var1.cells()) {
         if (var4.size() >= 32768) {
            break;
         }

         class_2338 var9 = var2.method_10069(var8.x(), var8.y(), var8.z());
         int[] var10 = new int[12];
         int var11 = 0;

         for (int var12 = 0; var12 < 3; var12++) {
            for (int var13 = 0; var13 < 2; var13++) {
               for (int var14 = 0; var14 < 2; var14++) {
                  int var15 = var9.method_10263() + (var12 == 0 ? 0 : var13);
                  int var16 = var9.method_10264() + (var12 == 0 ? var13 : (var12 == 1 ? 0 : var14));
                  int var17 = var9.method_10260() + (var12 == 2 ? 0 : var14);
                  bcrzzofeumkoltukdab.benumylyzzmtucdkghr var18 = new bcrzzofeumkoltukdab.benumylyzzmtucdkghr(var15, var16, var17, var12);
                  Integer var19 = (Integer)var6.get(var18);
                  if (var19 == null) {
                     var19 = var5.size();
                     var6.put(var18, var19);
                     var5.add(
                        new bcrzzofeumkoltukdab.bkctflqpmnptkckehdv(
                           new class_243(var15, var16, var17),
                           new class_243(var15 + (var12 == 0 ? 1 : 0), var16 + (var12 == 1 ? 1 : 0), var17 + (var12 == 2 ? 1 : 0))
                        )
                     );
                  }

                  var10[var11++] = var19;
               }
            }
         }

         var4.add(new bcrzzofeumkoltukdab.bfxqezogxjgsojjjzvw(var9, var0.bkctflqpmnptkckehdv(var8), var10));
      }

      bfnbbrwrcrcsyrgqkws = List.copyOf(var4);
      bsxdqcquufwhzukignn = List.copyOf(var5);
      baeqqtrrbugtdgwlzim = new int[var5.size()];
      bqpuoqucbujjqxehllj = 0;
      bdsuzwtjibarqhxzuby.clear();
      bhhadgnyhkupdgcbvdl = var2;
      bxndssopucitemhccgp = new WeakReference(var3);
      bgxdigmnocbomvzfhnu = var1;
   }

   private static void bupjcdexpmkvgzzrtxp() {
      bgxdigmnocbomvzfhnu = null;
      bxndssopucitemhccgp.clear();
      bhhadgnyhkupdgcbvdl = null;
      bfnbbrwrcrcsyrgqkws = List.of();
      bsxdqcquufwhzukignn = List.of();
      baeqqtrrbugtdgwlzim = new int[0];
      bdsuzwtjibarqhxzuby.clear();
      bqpuoqucbujjqxehllj = 0;
   }

   private record benumylyzzmtucdkghr(int x, int y, int z, int axis) {
   }

   private static final class bfxqezogxjgsojjjzvw {
      final class_2338 bfyhfomkdqzmoodkmvy;
      final class_2680 bfcjxpkcsqloamsviyc;
      final class_238 bwpirtbhwkutmxleeqc;
      final class_243 bzmifxipqnqiniadmar;
      final int[] bnpbruwvlfwvbezrvmo;
      boolean byqljomrcmxmlmzfzkd;
      boolean beskosecwzeodbjixox;
      long bbciyzmsepxoledwyik;

      bfxqezogxjgsojjjzvw(class_2338 var1, class_2680 var2, int[] var3) {
         this.bfyhfomkdqzmoodkmvy = var1;
         this.bfcjxpkcsqloamsviyc = var2;
         this.bnpbruwvlfwvbezrvmo = var3;
         this.bwpirtbhwkutmxleeqc = new class_238(var1);
         this.bzmifxipqnqiniadmar = new class_243(var1.method_10263() + 0.5, var1.method_10264() + 0.5, var1.method_10260() + 0.5);
      }
   }

   private record bkctflqpmnptkckehdv(class_243 from, class_243 to) {
   }
}
