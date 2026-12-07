package com.bulletclient.client.compat.anubis.config;

import com.bulletclient.client.module.bsxubcxqdnuuobulofm;
import com.bulletclient.client.module.bvvjsfohvxmiundfxqx;
import java.util.Locale;

public final class benumylyzzmtucdkghr {
   private benumylyzzmtucdkghr() {
   }

   public static String btktsyzjpevueiiqpxe(String var0) {
      if (var0 == null) {
         return null;
      } else if (!var0.equalsIgnoreCase("activity-bypass") && !var0.equalsIgnoreCase("Activity Bypass")) {
         String var1 = var0.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");

         for (bvvjsfohvxmiundfxqx var3 : bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bzcgqmklwfcuxwwhrfq()) {
            String var4 = var3.bbmhjtpwzmcvrguvfwy();
            String var5 = var3.bdfnjbzvbabjyfsolbg();
            if (var4.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "").equals(var1)
               || var5.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "").equals(var1)) {
               return var5;
            }
         }

         return null;
      } else {
         return "player-bypass";
      }
   }
}
