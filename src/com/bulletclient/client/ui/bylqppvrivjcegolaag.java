package com.bulletclient.client.ui;

import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import com.bulletclient.client.util.brldcjxawxwtrmxcasb;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bylqppvrivjcegolaag {
   private static final int bfdeqdkaltcwxougxfx = 224;
   private static final int behbictqmcvjmnkmtff = 58;
   private static final int bwqqqyvphogvztxhppr = 26;
   private static final int bquucbagndeftymklyh = 9;

   private bylqppvrivjcegolaag() {
   }

   public static int bvzncaqippgtpxglfhg(int var0) {
      return var0 - 8 - 58;
   }

   public static int bmpfzqxlgwzkovccidr(int var0) {
      return var0 - 8 - bcagoqqwlnidbzurbkg(var0);
   }

   private static int bcagoqqwlnidbzurbkg(int var0) {
      return Math.min(224, Math.max(120, var0 - 16));
   }

   public static void bsxubcxqdnuuobulofm(class_332 var0, class_327 var1, int var2, int var3, int var4, int var5) {
      int var6 = bmpfzqxlgwzkovccidr(var2);
      int var7 = bvzncaqippgtpxglfhg(var3);
      int var8 = bcagoqqwlnidbzurbkg(var2);
      bldjdlxieogqyxwrpra.bsxubcxqdnuuobulofm var9 = bldjdlxieogqyxwrpra.beyslfqxvvvkwthazxe();
      brldcjxawxwtrmxcasb var10 = var9.profile();
      int var11 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts, bxlrbwggitbjmynjyzm.bfakpgovapafljhfemt, 0.45F);
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var6, var7, var8, 58, 12, var11, bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts, true, true);
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
         var0, var6, var7, var8, 58, 12, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, 0.2F)
      );
      btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var0, var10, var6 + 11, var7 + 12, 34);
      int var12 = var6 + 55;
      int var13 = bguzchkgaerlcaaekld(var2) - var12 - 8;
      String var14 = var9.accountName();
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var0,
         var1,
         bvvjsfohvxmiundfxqx(var1, var14 == null ? "Name unavailable" : var14, var13),
         var12,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var7 + 8, 20),
         bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
      );
      String var15 = var9.verified() ? "Active · " + bhobugchdsaaunxcako(var9.licenseSecondsLeft()) : "Not verified";
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var0,
         var1,
         bvvjsfohvxmiundfxqx(var1, var15, var13),
         var12,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var7 + 29, 17),
         bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
      );
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var0, var6 + 38, var7 + 39, 9, 9, 4, bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts | 0xFF000000);
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var0, var6 + 40, var7 + 41, 5, 5, 2, var9.verified() ? -12854902 : -8027766);
      int var16 = bguzchkgaerlcaaekld(var2);
      int var17 = bllkcguuenhxypmoyyg(var3);
      boolean var18 = bqvfnbleutdmpguxhqn(var4, var5, var2, var3);
      int var19 = var18
         ? bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), 0.14F)
         : bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, 0.05F);
      int var20 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var18 ? bxlrbwggitbjmynjyzm.accent() : bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, 0.17F);
      bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(var0, var16, var17, 26, 26, 8, var19, var20);
      bzmjafghqhyoewxwcdt.bsxubcxqdnuuobulofm(
         var0, var16 + 6, var17 + 6, 14, var18 ? bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
      );
   }

   private static int bguzchkgaerlcaaekld(int var0) {
      return var0 - 8 - 9 - 26;
   }

   private static int bllkcguuenhxypmoyyg(int var0) {
      return bvzncaqippgtpxglfhg(var0) + 16;
   }

   public static boolean bqvfnbleutdmpguxhqn(int var0, int var1, int var2, int var3) {
      return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, bguzchkgaerlcaaekld(var2), bllkcguuenhxypmoyyg(var3), 26, 26);
   }

   public static String bvvjsfohvxmiundfxqx(class_327 var0, String var1, int var2) {
      if (var1 != null && var2 > 0) {
         if (var0.method_1727(var1) <= var2) {
            return var1;
         } else {
            int var3 = var2 - var0.method_1727("…");
            if (var3 <= 0) {
               return var0.method_27523(var1, var2);
            } else {
               String var4 = var0.method_27523(var1, var3);
               return var4.isEmpty() ? var0.method_27523(var1, var2) : var4 + "…";
            }
         }
      } else {
         return "";
      }
   }

   public static String bhobugchdsaaunxcako(long var0) {
      if (var0 == Long.MAX_VALUE) {
         return "Lifetime";
      } else if (var0 <= 0L) {
         return "0m";
      } else {
         long var2 = var0 / 86400L;
         long var4 = var0 / 3600L % 24L;
         long var6 = var0 / 60L % 60L;
         if (var2 > 0L) {
            return var2 + "d " + var4 + "h";
         } else if (var4 > 0L) {
            return var4 + "h " + var6 + "m";
         } else {
            return var6 == 0L ? "<1m" : var6 + "m";
         }
      }
   }
}
