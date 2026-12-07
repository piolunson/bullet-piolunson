package com.bulletclient.client.ui;

import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class boywqhgueiwfaisthrc {
   public static final int bfjfhiidqmoiehtlunw = 84;
   private static final int bxivnscpkykmfyakafh = 18;
   private static final int blvofbgaggyralpkvri = 13;
   private static final String[] bmavwaetjxdpfqxrvvt = new String[]{"Filter", "Friends", "Macros"};
   private static final String[] bqzvknanlpwbyfdstge = new String[]{"All", "Enabled", "Off"};
   public static String search = "";
   public static boolean bcnjqbyyeglelpxsewy;
   public static int bemwnwqlzgctbderucw;
   private static final int bgwutzzczvlyirehwbl = 24;

   private boywqhgueiwfaisthrc() {
   }

   public static int x(int var0) {
      return var0 - 8 - 84;
   }

   public static int top() {
      return Math.max(69, bxlrbwggitbjmynjyzm.bxeccjobrwyuovffpqd - 8 - blxacicyixygsgivybl());
   }

   private static int bodyTop() {
      return top() + 15 + 3;
   }

   public static int[] bxrvlhdblkyivcucihw(int var0) {
      return new int[]{x(var0) + 4, bodyTop() + 2, 76, 13};
   }

   public static int[] bxqegnymqbwnrqvpjqo(int var0, int var1) {
      int[] var2 = bxrvlhdblkyivcucihw(var0);
      return new int[]{var2[0], var2[1] + var2[3] + 4 + var1 * 18, var2[2], 17};
   }

   private static int blxacicyixygsgivybl() {
      return 37 + bmavwaetjxdpfqxrvvt.length * 18 + 4;
   }

   public static boolean befdkyxdvwlsgqbwruu(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      if (bemwnwqlzgctbderucw == 1 && !var0.blnkycjhotsdbmeggss()) {
         return false;
      } else if (bemwnwqlzgctbderucw == 2 && var0.blnkycjhotsdbmeggss()) {
         return false;
      } else {
         return search.isEmpty()
            ? true
            : var0.bbmhjtpwzmcvrguvfwy().toLowerCase(Locale.ROOT).contains(search.toLowerCase(Locale.ROOT))
               || com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var0.bbmhjtpwzmcvrguvfwy())
                  .toLowerCase(Locale.ROOT)
                  .contains(search.toLowerCase(Locale.ROOT));
      }
   }

   public static boolean bkctflqpmnptkckehdv(int var0, int var1, int var2, Consumer<com.bulletclient.client.module.bkctflqpmnptkckehdv> var3) {
      int[] var4 = bxrvlhdblkyivcucihw(var2);
      if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, var4[0], var4[1], var4[2], var4[3])) {
         bcnjqbyyeglelpxsewy = true;
         return true;
      } else {
         for (int var5 = 0; var5 < bmavwaetjxdpfqxrvvt.length; var5++) {
            int[] var6 = bxqegnymqbwnrqvpjqo(var2, var5);
            if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, var6[0], var6[1], var6[2], var6[3])) {
               bcnjqbyyeglelpxsewy = false;
               if (var5 == 0) {
                  bemwnwqlzgctbderucw = (bemwnwqlzgctbderucw + 1) % bqzvknanlpwbyfdstge.length;
               }

               return true;
            }
         }

         int var7 = x(var2);
         return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, var7, top(), 84, blxacicyixygsgivybl());
      }
   }

   public static boolean bcyeaqzclempixplgps(int var0) {
      if (!bcnjqbyyeglelpxsewy) {
         return false;
      } else {
         if (var0 == 256) {
            bcnjqbyyeglelpxsewy = false;
         } else if (var0 == 257 || var0 == 335) {
            bcnjqbyyeglelpxsewy = false;
         } else if (var0 == 259 && !search.isEmpty()) {
            search = search.substring(0, search.length() - 1);
         }

         return true;
      }
   }

   public static boolean bemadpbezbjpanvlflj(String var0) {
      if (!bcnjqbyyeglelpxsewy) {
         return false;
      } else {
         if (!var0.isEmpty() && var0.charAt(0) >= ' ' && search.length() < 24) {
            search = search + var0;
         }

         return true;
      }
   }

   public static void bvvjsfohvxmiundfxqx(class_332 var0, class_327 var1, int var2, int var3, int var4) {
      int var5 = x(var2);
      int var6 = top();
      int var7 = blxacicyixygsgivybl();
      bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var0, var5, var6, 84, var7, 4, -2013265920);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var5, var6, 84, 15, 3, bxlrbwggitbjmynjyzm.bcbqlqxprgilaoyqcgq(false));
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var5, var6 + 15 - 3, 84, 3, bxlrbwggitbjmynjyzm.bcbqlqxprgilaoyqcgq(false));
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var5, var6 + 15, 84, var7 - 15, bxlrbwggitbjmynjyzm.betbfvufhnuzvmfefye);
      bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var0, var5, var6, 84, var7, bxlrbwggitbjmynjyzm.blbtosjysqujtgjqppi);
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
         var0, var1, "NAV", var5 + 5, bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var6, 15), bxlrbwggitbjmynjyzm.bjbxvjehhxmecnuytko
      );
      int[] var8 = bxrvlhdblkyivcucihw(var2);
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var8[0], var8[1], var8[2], var8[3], bxlrbwggitbjmynjyzm.bjrnfrqvsmpvjlanzfw);
      bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(
         var0, var8[0], var8[1], var8[2], var8[3], bcnjqbyyeglelpxsewy ? bxlrbwggitbjmynjyzm.accent() : bxlrbwggitbjmynjyzm.bcylwizizcgheuwuaoh
      );
      String var9 = search.isEmpty() && !bcnjqbyyeglelpxsewy
         ? "Search..."
         : bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, search, var8[2] - 8) + (bcnjqbyyeglelpxsewy ? "_" : "");
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
         var0,
         var1,
         var9,
         var8[0] + 4,
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var8[1], var8[3]),
         search.isEmpty() && !bcnjqbyyeglelpxsewy ? bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml : bxlrbwggitbjmynjyzm.bxlfjdloqnygmvtycjf
      );

      for (int var10 = 0; var10 < bmavwaetjxdpfqxrvvt.length; var10++) {
         int[] var11 = bxqegnymqbwnrqvpjqo(var2, var10);
         boolean var12 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, var11[0], var11[1], var11[2], var11[3]);
         boolean var13 = var10 == 0 && bemwnwqlzgctbderucw != 0;
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var11[0], var11[1], var11[2], var11[3], var12 ? bxlrbwggitbjmynjyzm.bkhlcytzkpbfgqrczvs : 855638016);
         bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(
            var0, var11[0], var11[1], var11[2], var11[3], var13 ? bxlrbwggitbjmynjyzm.accent() : bxlrbwggitbjmynjyzm.bcylwizizcgheuwuaoh
         );
         bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
            var0,
            var1,
            bmavwaetjxdpfqxrvvt[var10],
            var11[0] + 5,
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var11[1], var11[3]),
            var13 ? bxlrbwggitbjmynjyzm.accent() : (var12 ? bxlrbwggitbjmynjyzm.bxlfjdloqnygmvtycjf : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml)
         );
         if (var10 == 0) {
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
               var0,
               var1,
               bqzvknanlpwbyfdstge[bemwnwqlzgctbderucw],
               var11[0] + var11[2] - 4,
               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var11[1], var11[3]),
               bxlrbwggitbjmynjyzm.bxnyntnzjxkugzqzbhv
            );
         }

         if (var12) {
            bxanmmhnpahbrczmxmt.benumylyzzmtucdkghr(switch (var10) {
               case 0 -> "Show all modules, only the enabled ones, or only the disabled ones.";
               case 1 -> "Friends list - not wired up yet.";
               default -> "Macros - not wired up yet.";
            }, var3, var4);
         }
      }
   }
}
