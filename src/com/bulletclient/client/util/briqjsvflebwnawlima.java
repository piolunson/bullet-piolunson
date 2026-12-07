package com.bulletclient.client.util;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_746;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;

public final class briqjsvflebwnawlima {
   private static boolean bqlsmdgrhsqhhnquxqx;
   private static boolean bxyaixffzafkkphzdyh;

   private briqjsvflebwnawlima() {
   }

   public static com.bulletclient.client.module.bvvjsfohvxmiundfxqx owner() {
      com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn var0 = com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
      if (var0 != null && var0.bunokvyogiufdmobzwy()) {
         return var0;
      } else {
         com.bulletclient.client.module.modules.combat.bxncoqjatpdqxpxgouc var1 = com.bulletclient.client.module.modules.combat.bxncoqjatpdqxpxgouc.bkrzsxcayzhjejoyebv();
         return com.bulletclient.client.util.cart.bdyoawrbljahdmcyqqi.bkngrkaadpparrzpgxq();
      }
   }

   public static boolean active() {
      return owner() != null;
   }

   public static void bnfpdsexmajwddpgmkv() {
      if (class_310.method_1551().method_18854()) {
         com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn var0 = com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
         if (var0 != null && var0.bsgjhcgcrotdlheiueq()) {
            var0.blcwdvpxlckicsblkrx();
         }

         com.bulletclient.client.module.modules.combat.bxncoqjatpdqxpxgouc var1 = com.bulletclient.client.module.modules.combat.bxncoqjatpdqxpxgouc.bkrzsxcayzhjejoyebv();
         com.bulletclient.client.util.cart.bdyoawrbljahdmcyqqi.bzcptrubxxmzgfvfzvx();
      }
   }

   public static boolean bwpafkljuwyhygpojzm() {
      com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn var0 = com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
      com.bulletclient.client.module.modules.combat.bxncoqjatpdqxpxgouc var1 = com.bulletclient.client.module.modules.combat.bxncoqjatpdqxpxgouc.bkrzsxcayzhjejoyebv();
      return var0 != null && var0.bsgjhcgcrotdlheiueq() || com.bulletclient.client.util.cart.bdyoawrbljahdmcyqqi.bwpafkljuwyhygpojzm();
   }

   public static boolean budasbeqxckzzvorotz() {
      return bxyaixffzafkkphzdyh;
   }

   public static void bckipyeezrozxhdqzvm(int var0) {
      if (!bxomnupkwzkrcmkfbih(var0)) {
         com.bulletclient.client.module.modules.combat.bupjcdexpmkvgzzrtxp.brfbfuvabklfvlzwdct();
      }

      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1 = owner();
      if (var1 != null && !var1.bzasaihdbjxonxhsoky(var0) && !bxomnupkwzkrcmkfbih(var0)) {
         com.bulletclient.client.module.modules.combat.bxncoqjatpdqxpxgouc var2 = com.bulletclient.client.module.modules.combat.bxncoqjatpdqxpxgouc.bkrzsxcayzhjejoyebv();
         if (var2 == null || var2 != var1 || !var2.bxgooclidzwohpzvqfu(var0)) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var3 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg(var1.bbmhjtpwzmcvrguvfwy())) {
               if (var1 instanceof com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn var4) {
                  var4.bnxogeinsoxepwjjoqw();
               } else {
                  ((com.bulletclient.client.util.cart.bvgzgwrclrwtmyyzdmz)var1).bruxnzeufbjchjrjvpg();
               }
            }
         }
      }
   }

   private static boolean bxomnupkwzkrcmkfbih(int var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.method_18854() && var1.field_1724 != null && var1.field_1690 != null && var1.field_1755 == null && !bgemblwshnypeptdttb()) {
         class_315 var2 = var1.field_1690;
         boolean var3 = false;

         for (class_304 var7 : new class_304[]{var2.field_1894, var2.field_1881, var2.field_1913, var2.field_1849}) {
            class_306 var8 = ((KeyMappingAccessor)var7).getKey();
            if (var8.method_1442() == class_307.field_1668 && var8.method_1444() == var0) {
               var3 = true;
            }
         }

         if (!var3) {
            return false;
         } else {
            for (class_304 var12 : var2.field_1839) {
               if (var12 != var2.field_1894 && var12 != var2.field_1881 && var12 != var2.field_1913 && var12 != var2.field_1849) {
                  class_306 var13 = ((KeyMappingAccessor)var12).getKey();
                  if (var13.method_1442() == class_307.field_1668 && var13.method_1444() == var0) {
                     return false;
                  }
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean bdmvtagzavpyabgrtov(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1 = owner();
      if (var1 == null) {
         return bwpafkljuwyhygpojzm() && var0 instanceof com.bulletclient.client.module.modules.combat.bxdqzobyltkxlokvcvp;
      } else {
         return var0 != null && var0 != var1 && !var0.bdfnjbzvbabjyfsolbg().equals("AutoTotem") && !var0.bdfnjbzvbabjyfsolbg().equals("AutoDoubleHand")
            ? var0 instanceof bwyxqucrouvbvtureoc
               || var0 instanceof com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan
               || var0.bdfnjbzvbabjyfsolbg().equals("AttributeSwap")
               || (
                  var1 instanceof com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn var2
                     ? var2.bxncoqjatpdqxpxgouc(var0)
                     : ((com.bulletclient.client.util.cart.bvgzgwrclrwtmyyzdmz)var1).brjmflnnuwtobramjjj(var0)
               )
            : false;
      }
   }

   public static boolean bwjlffzemnhnupsisbb(String var0) {
      if (!active()) {
         return false;
      } else {
         return !var0.equals("AttributeSwap") && !var0.equals("AnchorMacro")
            ? bdmvtagzavpyabgrtov(com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu(var0))
            : true;
      }
   }

   public static boolean bfnkwwwhfdcyoszhmlh() {
      if (com.bulletclient.client.module.modules.combat.bupjcdexpmkvgzzrtxp.bfnkwwwhfdcyoszhmlh()) {
         return true;
      } else {
         com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0 = owner();
         return var0 != null && !bqlsmdgrhsqhhnquxqx && bgemblwshnypeptdttb()
            ? true
            : var0 != null && !byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(byulykeufmoxkldhaiw.owner(), var0.bbmhjtpwzmcvrguvfwy());
      }
   }

   public static boolean bgemblwshnypeptdttb() {
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var0 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      return com.bulletclient.client.module.modules.combat.bhchzcpptyvoksmewkr.bfjaiivbrgrehccgryb()
         || com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()
         || var0 != null && var0.bykvcgbspnnsftomkng();
   }

   public static void bfxbelhrweqodgiqxdn() {
      if (!bqlsmdgrhsqhhnquxqx) {
         bqlsmdgrhsqhhnquxqx = true;

         try {
            com.bulletclient.client.module.modules.combat.bupjcdexpmkvgzzrtxp.bpwkpivezyyzwpyoxfq();
            com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn var0 = com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
            if (var0 != null && var0.bsgjhcgcrotdlheiueq()) {
               try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var1 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AutoCart")) {
                  var0.bpcbkftkfbsefexicuo();
               }
            }

            com.bulletclient.client.util.cart.bdyoawrbljahdmcyqqi.bnneprlrupbkvkfxngf();
         } finally {
            bqlsmdgrhsqhhnquxqx = false;
         }
      }
   }

   public static String bhoieyajvuojncgnudy() {
      if (bgemblwshnypeptdttb()) {
         return "totem protection";
      } else if (com.bulletclient.client.module.modules.combat.bssjifcbliuubueddkh.bbtvrttvahvdqcervva()) {
         return "city tool return";
      } else if (com.bulletclient.client.module.modules.combat.bupjcdexpmkvgzzrtxp.bbtvrttvahvdqcervva()) {
         return "cart cover return";
      } else if (com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb()) {
         return "inventory transaction";
      } else if (com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()) {
         return "queued packets";
      } else if (com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bluacvgjigfvupdhwhz()
         || com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq()) {
         return "weapon transaction";
      } else if (com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd.bsqmmbcjctbuskzmnlp()) {
         return "equipment transaction";
      } else {
         com.bulletclient.client.module.modules.combat.bdmvtagzavpyabgrtov var0 = com.bulletclient.client.module.modules.combat.bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
         if (var0 != null && var0.bagwytfhleawkxnkliu()) {
            return "pearl transaction";
         } else {
            com.bulletclient.client.module.modules.combat.bylqppvrivjcegolaag var1 = com.bulletclient.client.module.modules.combat.bylqppvrivjcegolaag.buotqjgwwzmqrrvmudm();
            if (var1 != null && var1.bfatqxrsgwaxcpapxre()) {
               return "pearl interception";
            } else {
               com.bulletclient.client.module.modules.combat.bsnsgoscledcgljnroo var2 = com.bulletclient.client.module.modules.combat.bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
               if (var2 != null && var2.blnkycjhotsdbmeggss() && var2.buwzispvqkjblldhina()) {
                  return "healing transaction";
               } else {
                  class_746 var3 = class_310.method_1551().field_1724;
                  return var3 != null && var3.method_6115() ? "item use" : bevgxaccbnkrjdacekc();
               }
            }
         }
      }
   }

   private static String bevgxaccbnkrjdacekc() {
      if (!com.bulletclient.client.module.modules.combat.bvvjsfohvxmiundfxqx.bbtvrttvahvdqcervva()
         && !com.bulletclient.client.module.modules.combat.bygcbzhhqfasvdhrspw.bbtvrttvahvdqcervva()) {
         boolean var0 = bxyaixffzafkkphzdyh;
         bxyaixffzafkkphzdyh = true;

         String var2;
         try {
            com.bulletclient.client.module.modules.combat.bxdqzobyltkxlokvcvp var1 = com.bulletclient.client.module.modules.combat.bxdqzobyltkxlokvcvp.bscferwjwnntxpnxsfr();
            if (var1 == null || var1.binppfnnjhilyirkaqr()) {
               return null;
            }

            var2 = "crystal hotbar return";
         } finally {
            bxyaixffzafkkphzdyh = var0;
         }

         return var2;
      } else {
         return "anchor slot transaction";
      }
   }
}
