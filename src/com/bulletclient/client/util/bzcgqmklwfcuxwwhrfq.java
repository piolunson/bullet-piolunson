package com.bulletclient.client.util;

import com.bulletclient.client.config.ConfigManager;

public final class bzcgqmklwfcuxwwhrfq {
   private bzcgqmklwfcuxwwhrfq() {
   }

   public static boolean beawpqcoiegylnlhouy(String var0) {
      return "Showcase".equals(var0) || "Competitive".equals(var0) || "Minimal".equals(var0);
   }

   public static String bdmizwyjecsguokvlbl() {
      return com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("ClickGUI") instanceof com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var1
         ? var1.boylpjefmhrtsfcrxrf.bftnhtyrririhlmzfns()
         : "Showcase";
   }

   public static String bcvjlemkkbiiycfguep(String var0) {
      if (var0 == null) {
         return null;
      } else {
         return switch (var0) {
            case "Blood" -> "Bullet";
            case "Amethyst", "Rose", "Sakura" -> "Nebula";
            case "Ice", "Void", "Mono" -> "Void";
            case "Gold", "Ember" -> "Ember";
            case "Emerald" -> "Emerald";
            default -> null;
         };
      }
   }

   public static boolean bhxqotgssmnhsolyerz(String var0, boolean var1) {
      if (!beawpqcoiegylnlhouy(var0)) {
         return false;
      } else {
         String var3 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("ClickGUI") instanceof com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var4
            ? bcvjlemkkbiiycfguep(var4.biarcnhhhsigwlbtaol.bftnhtyrririhlmzfns())
            : "Bullet";
         boolean var12 = false;

         for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var6 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
            .bzcgqmklwfcuxwwhrfq()) {
            boolean var7 = false;
            if (var6 instanceof com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv var8) {
               var7 = var8.bxncoqjatpdqxpxgouc(var0, var3);
            } else if (var6 instanceof com.bulletclient.client.module.modules.render.bzmjafghqhyoewxwcdt var9) {
               var7 = var9.bdleevxvshvexibubff(var0);
            } else if (var6 instanceof com.bulletclient.client.module.modules.render.bgwhwihbukxgcmfkmlw var10) {
               var7 = var10.bdleevxvshvexibubff(var0);
            } else if (var6 instanceof com.bulletclient.client.module.modules.render.batqmzqcbmuzfjtbnmu var11) {
               var7 = var11.bdleevxvshvexibubff(var0);
            }

            if (var7) {
               if (var1 && !var6.blnkycjhotsdbmeggss()) {
                  var6.setEnabled(true);
               }

               var12 = true;
            }
         }

         if (var12) {
            ConfigManager.save();
         }

         return var12;
      }
   }
}
