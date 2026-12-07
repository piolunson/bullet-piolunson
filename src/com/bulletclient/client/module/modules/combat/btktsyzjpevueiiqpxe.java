package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bqkqvgrdkneczhplnqo;
import net.minecraft.class_1511;
import net.minecraft.class_3966;

public final class btktsyzjpevueiiqpxe extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static btktsyzjpevueiiqpxe bkxqplvqmptioktyvol;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpdcuyvbwbwphkwaxdr = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Hit Interval (ms)", 80.0, 0.0, 1000.0, true)
   );
   private long bdaiqftawgkksvhgufc;

   public btktsyzjpevueiiqpxe() {
      super(
         "Auto Hit Crystal",
         "Breaks the end crystal under your crosshair",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT
      );
      bkxqplvqmptioktyvol = this;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bdaiqftawgkksvhgufc = 0L;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bdaiqftawgkksvhgufc = 0L;
   }

   public static void bdieixyvklotphwlzvb() {
      btktsyzjpevueiiqpxe var0 = bkxqplvqmptioktyvol;
      bxdqzobyltkxlokvcvp var1 = bxdqzobyltkxlokvcvp.bscferwjwnntxpnxsfr();
      if (var0 != null && var0.blnkycjhotsdbmeggss() && var1 != null && !var1.blnkycjhotsdbmeggss()) {
         var0.bkctflqpmnptkckehdv(var1);
      }
   }

   private void bkctflqpmnptkckehdv(bxdqzobyltkxlokvcvp var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && bqkqvgrdkneczhplnqo.bwcbrvfhmvzyjpyvrqy()
         && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var2
         && var2.method_17782() instanceof class_1511 var3) {
         long var7 = System.nanoTime();
         if (this.bdaiqftawgkksvhgufc == 0L || var7 - this.bdaiqftawgkksvhgufc >= this.bpdcuyvbwbwphkwaxdr.bgchnprwtirmjdwzuhn() * 1000000L) {
            if (bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv(
               var1,
               var2,
               () -> this.blnkycjhotsdbmeggss()
                  && !var3.method_31481()
                  && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var2x
                  && var2x.method_17782() == var3
            )) {
               this.bdaiqftawgkksvhgufc = var7;
            }
         }
      }
   }
}
