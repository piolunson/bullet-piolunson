package com.bulletclient.client.ui;

import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public final class bmxhdmsyyewusypwexs {
   private bmxhdmsyyewusypwexs() {
   }

   public static boolean allowed() {
      return bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc() && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic();
   }

   public static List<bqvdvpmbaqjnapcphxm> entries() {
      LinkedHashMap var0 = new LinkedHashMap();
      if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("Info HUD") instanceof com.bulletclient.client.module.modules.render.barmyywqevseuzkmjfd var2
         )
       {
         for (bqvdvpmbaqjnapcphxm var4 : var2.bixqkekkgaznsufkfkp()) {
            var0.put(var4.id(), var4);
         }
      }

      for (com.bulletclient.client.module.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var10 : com.bulletclient.client.module.bfxqezogxjgsojjjzvw.entries()) {
         bkctflqpmnptkckehdv(var0, var10.id(), var10.title(), var10.detail(), var10.moduleName());
      }

      String[] var9 = new String[]{
         "watermark",
         "fps",
         "armor",
         "modules",
         "ping",
         "coords",
         "inventory",
         "keybinds",
         "effects",
         "server",
         "cooldowns",
         "spotify",
         "radar",
         "targethud",
         "keystrokes",
         "regionmap"
      };
      ArrayList var11 = new ArrayList();

      for (String var7 : var9) {
         if (var0.containsKey(var7)) {
            var11.add((bqvdvpmbaqjnapcphxm)var0.get(var7));
         }
      }

      return List.copyOf(var11);
   }

   private static void bkctflqpmnptkckehdv(LinkedHashMap<String, bqvdvpmbaqjnapcphxm> var0, String var1, String var2, String var3, String var4) {
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var5 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bxdxhihvtwqgjhczqsu(var4);
      if (var5 != null && var5.bhlbjwbsffigvldrbic() != null) {
         var0.put(var1, new bqvdvpmbaqjnapcphxm(var1, var2, var3, var5, null, var5.bhlbjwbsffigvldrbic()));
      }
   }
}
