package com.bulletclient.client.compat.anubis.util.playerbypass;

import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.function.LongPredicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
final class benumylyzzmtucdkghr {
   private final LongOpenHashSet bgzqgwinkzcgjukdahy = new LongOpenHashSet();
   private boolean baqufmqibzhmeoptdlf;
   private long chunk;
   private boolean bjdelnezbvmzbrgikaj;

   void bobwzwehhhdsnmvhjhg() {
      this.baqufmqibzhmeoptdlf = false;
      this.bjdelnezbvmzbrgikaj = false;
      this.bgzqgwinkzcgjukdahy.clear();
   }

   void bkctflqpmnptkckehdv(long var1, LongPredicate var3, LongPredicate var4, bqvfnbleutdmpguxhqn var5) {
      if (!this.baqufmqibzhmeoptdlf || var1 != this.chunk) {
         this.baqufmqibzhmeoptdlf = true;
         this.chunk = var1;
         this.bjdelnezbvmzbrgikaj = true;
         this.bgzqgwinkzcgjukdahy.clear();
      }

      if (this.bjdelnezbvmzbrgikaj) {
         if (var3.test(var1)) {
            this.bjdelnezbvmzbrgikaj = false;
            if (!var4.test(var1)) {
               bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(bqvfnbleutdmpguxhqn.bcudvbdttacvnqiwvuu(var1), bqvfnbleutdmpguxhqn.bvophianfmxfommakaa(var1), var4x -> {
                  if (!var3.test(var4x)) {
                     this.bgzqgwinkzcgjukdahy.add(var4x);
                  } else if (!var4.test(var4x)) {
                     var5.bsxpjigvdpogcwoeawd(var4x);
                  }
               });
            }
         }
      } else if (!this.bgzqgwinkzcgjukdahy.isEmpty()) {
         LongIterator var6 = this.bgzqgwinkzcgjukdahy.iterator();

         while (var6.hasNext()) {
            long var7 = var6.nextLong();
            if (var3.test(var7)) {
               var6.remove();
               if (!var4.test(var7)) {
                  var5.bsxpjigvdpogcwoeawd(var7);
               }
            }
         }
      }
   }
}
