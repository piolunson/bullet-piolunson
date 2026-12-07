package com.bulletclient.client.util;

import java.util.LinkedHashSet;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents.AfterClientWorldChange;

public final class bcowusaehrwlnnsyvyr {
   private static final Set<Long> bizbdphftteklwwixwu = new LinkedHashSet();
   private static Object bhlirdpwiycwfdxdtar;
   private static boolean bzkstwxwvmfnbzwwxya;

   private bcowusaehrwlnnsyvyr() {
   }

   public static void initialize() {
      if (!bzkstwxwvmfnbzwwxya) {
         bzkstwxwvmfnbzwwxya = true;
         ClientWorldEvents.AFTER_CLIENT_WORLD_CHANGE.register((AfterClientWorldChange)(var0, var1) -> {
            bhlirdpwiycwfdxdtar = var1;
            bizbdphftteklwwixwu.clear();
         });
         ClientChunkEvents.CHUNK_LOAD.register((Load)(var0, var1) -> benumylyzzmtucdkghr(var0, var1.method_12004().field_9181, var1.method_12004().field_9180));
         ClientChunkEvents.CHUNK_UNLOAD
            .register((Unload)(var0, var1) -> benumylyzzmtucdkghr(var0, var1.method_12004().field_9181, var1.method_12004().field_9180));
      }
   }

   public static void benumylyzzmtucdkghr(Object var0, int var1, int var2) {
      if (bhlirdpwiycwfdxdtar == null) {
         bhlirdpwiycwfdxdtar = var0;
      }

      if (var0 == bhlirdpwiycwfdxdtar) {
         long var3 = buphptjzjlldxmodtra.bhchzcpptyvoksmewkr(var1, var2);
         bizbdphftteklwwixwu.remove(var3);
         bizbdphftteklwwixwu.add(var3);
         if (bizbdphftteklwwixwu.size() > 4096) {
            bizbdphftteklwwixwu.remove(bizbdphftteklwwixwu.iterator().next());
         }
      }
   }

   public static Set<Long> bxxahpbipmllcftmlok(Object var0) {
      if (var0 != bhlirdpwiycwfdxdtar) {
         bhlirdpwiycwfdxdtar = var0;
         bizbdphftteklwwixwu.clear();
         return Set.of();
      } else {
         Set var1 = Set.copyOf(bizbdphftteklwwixwu);
         bizbdphftteklwwixwu.clear();
         return var1;
      }
   }
}
