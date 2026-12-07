package com.bulletclient.client.compat.anubis.config;

import com.bulletclient.client.module.bsxubcxqdnuuobulofm;
import com.bulletclient.client.module.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr;
import com.bulletclient.client.module.setting.bssjifcbliuubueddkh;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public final class bkctflqpmnptkckehdv {
   private static final bkctflqpmnptkckehdv brdmrfeixepxqautxdi = new bkctflqpmnptkckehdv();
   private String bqvdvpmbaqjnapcphxm;
   private Set<String> bmxhdmsyyewusypwexs = Set.of();

   private bkctflqpmnptkckehdv() {
   }

   public static bkctflqpmnptkckehdv bjbuqboszjjecjhwvtr() {
      return brdmrfeixepxqautxdi;
   }

   public boolean bhchzcpptyvoksmewkr(String var1) {
      if (var1 == null) {
         return false;
      } else {
         bvvjsfohvxmiundfxqx var2 = bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("Friends");
         if (var2 != null && var2.blnkycjhotsdbmeggss()) {
            String var3 = "";

            for (bssjifcbliuubueddkh var5 : var2.brunfjlqjtmxsooqzzx()) {
               if (var5 instanceof bhchzcpptyvoksmewkr var6 && var5.bbmhjtpwzmcvrguvfwy().equals("Names")) {
                  var3 = var6.bftnhtyrririhlmzfns();
                  break;
               }
            }

            if (!var3.equals(this.bqvdvpmbaqjnapcphxm)) {
               HashSet var9 = new HashSet();

               for (String var8 : var3.split("[,\\s]+")) {
                  if (!var8.isBlank()) {
                     var9.add(var8.toLowerCase(Locale.ROOT));
                  }
               }

               this.bmxhdmsyyewusypwexs = Set.copyOf(var9);
               this.bqvdvpmbaqjnapcphxm = var3;
            }

            return this.bmxhdmsyyewusypwexs.contains(var1.strip().toLowerCase(Locale.ROOT));
         } else {
            return false;
         }
      }
   }
}
