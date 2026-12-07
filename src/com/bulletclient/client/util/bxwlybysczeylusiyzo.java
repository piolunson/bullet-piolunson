package com.bulletclient.client.util;

import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents.AfterClientWorldChange;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;

public final class bxwlybysczeylusiyzo {
   private static final buphptjzjlldxmodtra bzzxbgwivnvbuhwgade = new buphptjzjlldxmodtra();
   private static boolean bwhuwxwhsasuqeukpdj;

   private bxwlybysczeylusiyzo() {
   }

   public static synchronized void initialize() {
      if (!bwhuwxwhsasuqeukpdj) {
         ClientChunkEvents.CHUNK_LOAD
            .register((Load)(var0, var1) -> bzzxbgwivnvbuhwgade.bsxubcxqdnuuobulofm(var0, var1.method_12004().field_9181, var1.method_12004().field_9180));
         ClientChunkEvents.CHUNK_UNLOAD
            .register((Unload)(var0, var1) -> bzzxbgwivnvbuhwgade.bgwhwihbukxgcmfkmlw(var0, var1.method_12004().field_9181, var1.method_12004().field_9180));
         ClientWorldEvents.AFTER_CLIENT_WORLD_CHANGE.register((AfterClientWorldChange)(var0, var1) -> bzzxbgwivnvbuhwgade.btqrcmqinkfxbqptkfu(var1));
         ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1) -> bzzxbgwivnvbuhwgade.bupjcdexpmkvgzzrtxp());
         bwhuwxwhsasuqeukpdj = true;
      }
   }

   public static Set<Long> botfyukitwjxupepajb(Object var0) {
      return bzzxbgwivnvbuhwgade.botfyukitwjxupepajb(var0);
   }

   public static long bxjhsnyjtpyjapqaewa(Object var0) {
      return bzzxbgwivnvbuhwgade.bxjhsnyjtpyjapqaewa(var0);
   }
}
