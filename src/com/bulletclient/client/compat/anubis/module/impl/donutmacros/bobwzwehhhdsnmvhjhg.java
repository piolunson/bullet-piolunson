package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_310;

@Environment(EnvType.CLIENT)
final class bobwzwehhhdsnmvhjhg {
   private static final long bhrjhaignfswvtycwuq = 3000L;
   private final com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv bidrdodlezthjxueijk;
   private Object bhfgwdctxcsnfbtdwxw;
   private boolean bekcbkvfqyhwcdobybf;
   private long bcnawrjixxbezfzwdiw;

   bobwzwehhhdsnmvhjhg(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var1) {
      this.bidrdodlezthjxueijk = var1;
   }

   void bobwzwehhhdsnmvhjhg() {
      this.bhfgwdctxcsnfbtdwxw = null;
      this.bekcbkvfqyhwcdobybf = false;
      this.bcnawrjixxbezfzwdiw = 0L;
   }

   void bftfkmpvfddwgqekpzz() {
      this.bcnawrjixxbezfzwdiw = System.currentTimeMillis();
   }

   boolean bdyoawrbljahdmcyqqi(class_310 var1) {
      bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var2 = bqvfnbleutdmpguxhqn.bssjifcbliuubueddkh(var1);
      if (var2 != null && var2.titled("teleport")) {
         if (var2.dialog() == this.bhfgwdctxcsnfbtdwxw) {
            return true;
         } else if (System.currentTimeMillis() - this.bcnawrjixxbezfzwdiw > 3000L) {
            return false;
         } else {
            bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var3 = var2.labelled("confirm", "yes");
            if (var3 == null) {
               return false;
            } else {
               if (!this.bekcbkvfqyhwcdobybf) {
                  this.bekcbkvfqyhwcdobybf = true;
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     this.bidrdodlezthjxueijk,
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bssjifcbliuubueddkh("Your teleport confirm menu is on")
                        .bgwhwihbukxgcmfkmlw(". Turn it off in /settings so requests go out faster. Confirming each one for now.")
                  );
               }

               if (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(this.bidrdodlezthjxueijk, var1, var2, var3, Map.of())) {
                  this.bhfgwdctxcsnfbtdwxw = var2.dialog();
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }
}
