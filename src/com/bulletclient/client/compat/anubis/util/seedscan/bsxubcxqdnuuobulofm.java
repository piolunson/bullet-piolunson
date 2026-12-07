package com.bulletclient.client.compat.anubis.util.seedscan;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bsxubcxqdnuuobulofm {
   public static final int boyhumaqcjyxgrrifqi = Integer.getInteger("anubis.treeAllowance", 20);
   public static final int bglxoulzjaojpypyppb = Integer.getInteger("anubis.tallTreeAllowance", 34);
   static final int blmmehtxzjmtszoravf = Integer.getInteger("anubis.landFloor", 57);
   static final int baymmlvzsqglzrtvgwn = 8;
   static final int bpyikqyccwtxvjswhbn = 40;
   private final short[] bkrzwlomnlttffwvpoh = new short[256];
   private final short[] bthmcikbbyjmkgxyjgw = new short[256];

   private bsxubcxqdnuuobulofm() {
   }

   public static bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(btktsyzjpevueiiqpxe var0, bhchzcpptyvoksmewkr var1, int var2, int var3) {
      bsxubcxqdnuuobulofm var4 = new bsxubcxqdnuuobulofm();

      for (int var5 = 0; var5 < 256; var5++) {
         int var8 = var5 & 15;
         int var9 = var5 >> 4;
         int var10 = var0.brdmrfeixepxqautxdi(var8, var9);
         int var6;
         int var7;
         if (var1 == null) {
            var7 = var10 - 8;
            var6 = var10 + 40;
         } else {
            int var11 = var1.bimobfjadcpavqmkrgb(var8, var9);
            var7 = Math.min(var10, var11);
            var6 = Math.max(var10, var11);
            if (var10 >= blmmehtxzjmtszoravf) {
               var6 = Math.max(var6, var10 + var3);
            }
         }

         var4.bkrzwlomnlttffwvpoh[var5] = (short)Math.max(var7 - var2, -32768);
         var4.bthmcikbbyjmkgxyjgw[var5] = (short)Math.min(var6 + var2, 32767);
      }

      return var4;
   }

   public int bjbuqboszjjecjhwvtr(int var1, int var2) {
      return this.bkrzwlomnlttffwvpoh[(var1 & 15) + 16 * (var2 & 15)];
   }

   public int bupjcdexpmkvgzzrtxp(int var1, int var2) {
      return this.bthmcikbbyjmkgxyjgw[(var1 & 15) + 16 * (var2 & 15)];
   }
}
