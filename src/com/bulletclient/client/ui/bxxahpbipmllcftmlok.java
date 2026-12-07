package com.bulletclient.client.ui;

import com.bulletclient.client.util.bytouiyweukmstghybp;
import net.minecraft.class_332;

public final class bxxahpbipmllcftmlok {
   private bxxahpbipmllcftmlok() {
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, String var1, int var2, int var3, int var4, int var5, int var6, double var7, int var9, int var10) {
      if (var9 >>> 24 != 0 || var10 >>> 24 != 0) {
         bytouiyweukmstghybp.bkctflqpmnptkckehdv((var6x, var7x, var8, var9x) -> {
            int var10x = bytouiyweukmstghybp.btewvctgzwuxdhjclwb(var9, var10, var7x, var5);
            int var11 = bytouiyweukmstghybp.btewvctgzwuxdhjclwb(var9, var10, var9x - 1, var5);
            if (var10x == var11) {
               var0.method_25294(var2 + var6x, var3 + var7x, var2 + var8, var3 + var9x, var10x);
            } else {
               var0.method_25296(var2 + var6x, var3 + var7x, var2 + var8, var3 + var9x, var10x, var11);
            }
         }, var1, var4, var5, var6, var7);
      }
   }
}
