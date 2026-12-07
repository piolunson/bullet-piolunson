package com.bulletclient.client.compat.anubis.util.staff;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv {
   private static final int bkridyonlpbpxwyrruu = Integer.MIN_VALUE;
   private class_638 bsgjhcgcrotdlheiueq;
   private class_746 bafevplonfziefhftbe;
   private String btgxnasqqudfuhpnusd;
   private int bxenybbhxjkuqzaayyg = Integer.MIN_VALUE;

   public boolean bhvdvppnlbjgaonttre(class_310 var1) {
      class_638 var2 = var1.field_1687;
      class_746 var3 = var1.field_1724;
      if (var2 != null && var3 != null) {
         class_634 var4 = var1.method_1562();
         String var5 = var4 == null ? null : var4.method_52790();
         int var6 = bkctflqpmnptkckehdv(var2, var3);
         boolean var7 = this.bsgjhcgcrotdlheiueq != null
            && (
               var2 != this.bsgjhcgcrotdlheiueq
                  || var3 != this.bafevplonfziefhftbe && !this.bafevplonfziefhftbe.method_29504()
                  || var6 != this.bxenybbhxjkuqzaayyg
                  || var5 != null && this.btgxnasqqudfuhpnusd != null && !var5.equals(this.btgxnasqqudfuhpnusd)
            );
         this.bsgjhcgcrotdlheiueq = var2;
         this.bafevplonfziefhftbe = var3;
         this.btgxnasqqudfuhpnusd = var5;
         this.bxenybbhxjkuqzaayyg = var6;
         return var7;
      } else {
         this.bupjcdexpmkvgzzrtxp();
         return false;
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bsgjhcgcrotdlheiueq = null;
      this.bafevplonfziefhftbe = null;
      this.btgxnasqqudfuhpnusd = null;
      this.bxenybbhxjkuqzaayyg = Integer.MIN_VALUE;
   }

   private static int bkctflqpmnptkckehdv(class_638 var0, class_746 var1) {
      return var0.method_27983() != class_1937.field_25179
         ? Integer.MIN_VALUE
         : com.bulletclient.client.compat.anubis.gui.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var1.method_23317(), var1.method_23321());
   }
}
