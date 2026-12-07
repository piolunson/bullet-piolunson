package com.bulletclient.client.util.cart;

import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_310;
import org.slf4j.LoggerFactory;

public final class bdyoawrbljahdmcyqqi {
   private static final List<bvgzgwrclrwtmyyzdmz> buhrprzyqrrdxjpkrom = new ArrayList(3);
   private static Object bjusblpmrpgggbdmrzy;
   private static Object bqvfnbleutdmpguxhqn;
   private static Object bssjifcbliuubueddkh;

   private bdyoawrbljahdmcyqqi() {
   }

   public static void bprnrggxkjavxdbroxw(bvgzgwrclrwtmyyzdmz var0) {
      buhrprzyqrrdxjpkrom.removeIf(var1 -> var1.bdfnjbzvbabjyfsolbg().equals(var0.bdfnjbzvbabjyfsolbg()));
      buhrprzyqrrdxjpkrom.add(var0);
   }

   public static bvgzgwrclrwtmyyzdmz bkngrkaadpparrzpgxq() {
      for (bvgzgwrclrwtmyyzdmz var1 : buhrprzyqrrdxjpkrom) {
         if (var1.bxcmzwtescimhyxpjlm()) {
            return var1;
         }
      }

      return null;
   }

   public static boolean bwpafkljuwyhygpojzm() {
      for (bvgzgwrclrwtmyyzdmz var1 : buhrprzyqrrdxjpkrom) {
         if (var1.bpezdujbwnhatchftmy()) {
            return true;
         }
      }

      return false;
   }

   public static void bnneprlrupbkvkfxngf() {
      for (bvgzgwrclrwtmyyzdmz var1 : buhrprzyqrrdxjpkrom) {
         if (var1.bpezdujbwnhatchftmy()) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var2 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg(var1.bbmhjtpwzmcvrguvfwy())) {
               var1.bwpzofoshymoslchkgz();
            }
         }
      }
   }

   public static void bzcptrubxxmzgfvfzvx() {
      for (bvgzgwrclrwtmyyzdmz var1 : buhrprzyqrrdxjpkrom) {
         if (var1.bpezdujbwnhatchftmy()) {
            var1.bkfqmqijedgpmktcrmm();
         }
      }
   }

   public static void buxyfycxppiodhswssr() {
      class_310 var0 = class_310.method_1551();
      if (var0.method_18854()) {
         boolean var1 = bjusblpmrpgggbdmrzy != var0.field_1724 || bqvfnbleutdmpguxhqn != var0.field_1687 || bssjifcbliuubueddkh != var0.method_1562();
         if (var1 || com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
            for (bvgzgwrclrwtmyyzdmz var3 : buhrprzyqrrdxjpkrom) {
               bdmvtagzavpyabgrtov(var3);
            }

            com.bulletclient.client.util.cart.bssjifcbliuubueddkh.btewvctgzwuxdhjclwb();
            bjusblpmrpgggbdmrzy = var0.field_1724;
            bqvfnbleutdmpguxhqn = var0.field_1687;
            bssjifcbliuubueddkh = var0.method_1562();
         }

         if (!com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
            for (bvgzgwrclrwtmyyzdmz var8 : buhrprzyqrrdxjpkrom) {
               try {
                  var8.bggnebwdedsewjirkpm();
               } catch (RuntimeException var5) {
                  LoggerFactory.getLogger("BulletCart").warn("{} maintenance stopped", var8.bbmhjtpwzmcvrguvfwy(), var5);
                  bdmvtagzavpyabgrtov(var8);
               }
            }

            com.bulletclient.client.module.modules.combat.bjbuqboszjjecjhwvtr var7 = com.bulletclient.client.module.modules.combat.bjbuqboszjjecjhwvtr.btiyqnifuxqhiqzrzja();
            if (var7 != null) {
               var7.bupcrpzhajjdsrkbiyv();
            }
         }
      }
   }

   private static void bdmvtagzavpyabgrtov(bvgzgwrclrwtmyyzdmz var0) {
      try {
         var0.bwtghsayshivojwmokj();
      } catch (RuntimeException var2) {
         LoggerFactory.getLogger("BulletCart").warn("{} session cleanup failed", var0.bbmhjtpwzmcvrguvfwy(), var2);
      }
   }

   public static void blmwbvaypessfybache() {
      class_310 var0 = class_310.method_1551();
      if (var0.method_18854()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && !com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.bytiqqkkzskhbxwjkai()) {
         com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn var1 = com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
         if (var1 != null) {
            var1.bhdgvqetsdzqplrfmnx();
         }

         for (bvgzgwrclrwtmyyzdmz var3 : buhrprzyqrrdxjpkrom) {
            var3.bfpgyjxsvcgzerzyqwl();
         }
      }
   }
}
