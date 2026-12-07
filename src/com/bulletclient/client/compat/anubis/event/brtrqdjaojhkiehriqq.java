package com.bulletclient.client.compat.anubis.event;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class brtrqdjaojhkiehriqq<E extends bfxqezogxjgsojjjzvw> {
   private final ArrayBlockingQueue<E> bxhalziuoxdqhqptgba;
   private final Supplier<E> blklinadntqrwjehngz;

   public brtrqdjaojhkiehriqq(Supplier<E> var1, int var2) {
      this.blklinadntqrwjehngz = var1;
      this.bxhalziuoxdqhqptgba = new ArrayBlockingQueue(var2);
   }

   public E bprnrggxkjavxdbroxw() {
      bfxqezogxjgsojjjzvw var1 = (bfxqezogxjgsojjjzvw)this.bxhalziuoxdqhqptgba.poll();
      if (var1 == null) {
         var1 = (bfxqezogxjgsojjjzvw)this.blklinadntqrwjehngz.get();
      }

      return (E)var1;
   }

   public void bfxqezogxjgsojjjzvw(E var1) {
      this.bxhalziuoxdqhqptgba.offer(var1);
   }
}
