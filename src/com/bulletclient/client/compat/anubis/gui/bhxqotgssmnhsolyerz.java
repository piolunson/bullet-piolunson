package com.bulletclient.client.compat.anubis.gui;

public final class bhxqotgssmnhsolyerz {
   public static final int bmcrhxqphfgtfqrwrvy = -1;
   public static final int btugstcvpxyabfnqala = -1315861;

   private bhxqotgssmnhsolyerz() {
   }

   public static int bvkwmhzeisgjkjysjrl() {
      return bsxubcxqdnuuobulofm.accent();
   }

   public static void bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.support.benumylyzzmtucdkghr var0, float var1, float var2, String var3, String[] var4, int[] var5, float var6
   ) {
      float var7 = 13.0F;
      float var8 = 0.0F;

      for (String var12 : var4) {
         var8 += com.bulletclient.client.compat.anubis.support.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var12, var7);
      }

      float var13 = var2 - 2.0F - var7 - (var4.length == 0 ? 0.0F : var7 + 1.0F);
      var0.bkctflqpmnptkckehdv(
         var1 - com.bulletclient.client.compat.anubis.support.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var3, var7) * 0.5F,
         var13,
         bzkstwxwvmfnbzwwxya.bfxqezogxjgsojjjzvw(-1, var6),
         var3
      );
      float var14 = var1 - var8 * 0.5F;

      for (int var15 = 0; var15 < var4.length; var15++) {
         var0.bkctflqpmnptkckehdv(
            var14, var2 - 2.0F - var7, bzkstwxwvmfnbzwwxya.bfxqezogxjgsojjjzvw(var15 < var5.length ? var5[var15] : -1315861, var6), var4[var15]
         );
         var14 += com.bulletclient.client.compat.anubis.support.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var4[var15], var7);
      }
   }
}
