package com.bulletclient.client.util;

public final class byfnjfmkbleuhqaqkar {
   private byfnjfmkbleuhqaqkar() {
   }

   public static byfnjfmkbleuhqaqkar.bkctflqpmnptkckehdv benumylyzzmtucdkghr(int var0, int var1, boolean var2) {
      return var2 && var0 >= 0 && var1 >= 0 ? new byfnjfmkbleuhqaqkar.bkctflqpmnptkckehdv(var0, var1) : null;
   }

   public static boolean bkctflqpmnptkckehdv(byfnjfmkbleuhqaqkar.bkctflqpmnptkckehdv var0, int var1, boolean var2) {
      if (var0 != null && var2 && var1 >= 0 && var0.beforeDamage() >= 0 && var0.nativeCost() >= 0) {
         long var3 = (long)var1 - var0.beforeDamage();
         return var3 >= 0L && var3 <= var0.nativeCost();
      } else {
         return false;
      }
   }

   public record bkctflqpmnptkckehdv(int beforeDamage, int nativeCost) {
   }
}
