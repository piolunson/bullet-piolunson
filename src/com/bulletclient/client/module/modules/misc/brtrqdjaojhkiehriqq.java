package com.bulletclient.client.module.modules.misc;

import com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr;
import net.minecraft.class_2561;
import net.minecraft.class_2588;
import net.minecraft.class_310;
import net.minecraft.class_5250;
import net.minecraft.class_7417;
import net.minecraft.class_8828;

public class brtrqdjaojhkiehriqq extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static brtrqdjaojhkiehriqq bopktsmlvfuozdfvsll;
   private final bhchzcpptyvoksmewkr bmkjkqqhjxaizohgzhr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bkxppnavuopfenpvlga;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmdlmdlhsunpxftaoyb;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnrjehxmfqnufmpflmk;

   public brtrqdjaojhkiehriqq() {
      super(
         "HideNick",
         "Shows a fake name instead of your own, on this client only",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      this.bmkjkqqhjxaizohgzhr = this.add(new bhchzcpptyvoksmewkr("Name", "BULLETCLIENT", 16));
      this.bkxppnavuopfenpvlga = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Chat", true));
      this.bmdlmdlhsunpxftaoyb = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Name Tag", true));
      this.bnrjehxmfqnufmpflmk = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Tab List", true));
      bopktsmlvfuozdfvsll = this;
   }

   public static boolean bpqnqpznrivyxutnemv() {
      return blrbnoccvlxczrzqkzt() && bopktsmlvfuozdfvsll.bkxppnavuopfenpvlga.bmwcsftxhkayxvxszyk();
   }

   public static boolean bsmblroutyoznjudlzt() {
      return blrbnoccvlxczrzqkzt() && bopktsmlvfuozdfvsll.bmdlmdlhsunpxftaoyb.bmwcsftxhkayxvxszyk();
   }

   public static boolean bsqiiblhwytddlqyjkv() {
      return blrbnoccvlxczrzqkzt() && bopktsmlvfuozdfvsll.bnrjehxmfqnufmpflmk.bmwcsftxhkayxvxszyk();
   }

   private static boolean blrbnoccvlxczrzqkzt() {
      return bopktsmlvfuozdfvsll != null && bopktsmlvfuozdfvsll.blnkycjhotsdbmeggss();
   }

   private static String bxomvxgmixmyigzsase() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1724 == null ? null : var0.field_1724.method_7334().name();
   }

   private static String btmttkxqiidxripoyyw() {
      return bopktsmlvfuozdfvsll == null ? "" : bopktsmlvfuozdfvsll.bmkjkqqhjxaizohgzhr.bftnhtyrririhlmzfns().trim();
   }

   public static String bobizisocmaoizclpec(String var0) {
      String var1 = bxomvxgmixmyigzsase();
      String var2 = btmttkxqiidxripoyyw();
      if (var0 != null && var1 != null && !var1.isEmpty() && !var2.isEmpty() && !var2.equals(var1)) {
         return var0.contains(var1) ? var0.replace(var1, var2) : var0;
      } else {
         return var0;
      }
   }

   public static class_2561 btktsyzjpevueiiqpxe(class_2561 var0) {
      String var1 = bxomvxgmixmyigzsase();
      if (var0 != null && var1 != null && !var1.isEmpty()) {
         String var2 = btmttkxqiidxripoyyw();
         if (!var2.isEmpty() && !var2.equals(var1)) {
            return var0.getString().contains(var1) ? btewvctgzwuxdhjclwb(var0) : var0;
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }

   private static class_2561 btewvctgzwuxdhjclwb(class_2561 var0) {
      class_7417 var1 = var0.method_10851();
      class_5250 var2;
      if (var1 instanceof class_8828 var3) {
         var2 = class_2561.method_43470(bobizisocmaoizclpec(var3.comp_737()));
      } else if (var1 instanceof class_2588 var4) {
         Object[] var5 = (Object[])var4.method_11023().clone();

         for (int var6 = 0; var6 < var5.length; var6++) {
            if (var5[var6] instanceof class_2561 var7) {
               var5[var6] = btewvctgzwuxdhjclwb(var7);
            } else if (var5[var6] instanceof String var8) {
               var5[var6] = bobizisocmaoizclpec(var8);
            }
         }

         var2 = class_5250.method_43477(new class_2588(var4.method_11022(), var4.method_48323(), var5));
      } else {
         var2 = class_5250.method_43477(var1);
      }

      var2.method_10862(var0.method_10866());

      for (class_2561 var11 : var0.method_10855()) {
         var2.method_10852(btewvctgzwuxdhjclwb(var11));
      }

      return var2;
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.blnkycjhotsdbmeggss() ? btmttkxqiidxripoyyw() : null;
   }
}
