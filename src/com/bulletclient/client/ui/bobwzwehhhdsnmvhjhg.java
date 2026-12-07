package com.bulletclient.client.ui;

import com.bulletclient.client.util.bsuarjermwysahufyfd;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class bobwzwehhhdsnmvhjhg {
   public static final int bnytwjxzbqlfncbezkg = 102;
   public static final int bouxkuvhldeeonesqhm = 23;

   private bobwzwehhhdsnmvhjhg() {
   }

   public static boolean available() {
      return bmxhdmsyyewusypwexs.allowed() && class_310.method_1551().field_1724 != null;
   }

   public static boolean bgwhwihbukxgcmfkmlw(int var0, int var1, int var2, int var3) {
      return var2 >= var0 - 102 && var2 < var0 && var3 >= var1 && var3 < var1 + 23;
   }

   public static void bsxubcxqdnuuobulofm(class_332 var0, class_327 var1, int var2, int var3, int var4, int var5) {
      boolean var6 = available();
      boolean var7 = bgwhwihbukxgcmfkmlw(var2, var3, var4, var5);
      int var8 = var2 - 102;
      int var9 = var6
         ? bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-14081991, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), 0.55F), var7 ? 0.7F : 0.3F)
         : bxlrbwggitbjmynjyzm.bfakpgovapafljhfemt;
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var8, var3 + 1, 102, 23, 8, 570425344, 2);
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var0,
         var8,
         var3,
         102,
         23,
         8,
         var9,
         var9,
         var6
            ? bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk(), var7 ? 0.7F : 0.38F)
            : bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc()
      );
      class_327 var10 = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(11.0F, var1);
      String var11 = "Edit HUD";
      int var12 = var8 + (82 - var10.method_1727(var11)) / 2;
      bprnrggxkjavxdbroxw.benumylyzzmtucdkghr(
         var0, "edit", var12, var3 + 5, 12, var6 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
      );
      bsuarjermwysahufyfd.bqvfnbleutdmpguxhqn(
         var0, var10, var11, var12 + 20, var3, 23, var6 ? bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
      );
   }

   public static void bqrxhpsaozpwxzounvn() {
      class_310 var0 = class_310.method_1551();
      if (available() && var0.field_1755 != null) {
         class_437 var1 = var0.field_1755;
         bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
         var0.method_1507(new bdmvtagzavpyabgrtov(var1));
      }
   }
}
