package com.bulletclient.client.compat.anubis.event;

import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public record btewvctgzwuxdhjclwb<E extends bfxqezogxjgsojjjzvw>(
   bvgzgwrclrwtmyyzdmz<E> type, bjbuqboszjjecjhwvtr stage, bqvfnbleutdmpguxhqn priority, Object owner, Consumer<E> callback
) {
   public btewvctgzwuxdhjclwb(bvgzgwrclrwtmyyzdmz<E> type, bjbuqboszjjecjhwvtr stage, bqvfnbleutdmpguxhqn priority, Object owner, Consumer<E> callback) {
      callback = var2x -> {
         if (!(var4 instanceof com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var3x && !var3x.blnkycjhotsdbmeggss())) {
            if (!(
               var4 instanceof com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var5x
                  && var2x instanceof com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya
                  && !com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var5x)
            )) {
               try {
                  var5.accept(var2x);
               } catch (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr var4x) {
               }
            }
         }
      };
      this.type = type;
      this.stage = stage;
      this.priority = priority;
      this.owner = owner;
      this.callback = callback;
   }

   public void unregister() {
      this.type.bfxqezogxjgsojjjzvw(this);
   }
}
