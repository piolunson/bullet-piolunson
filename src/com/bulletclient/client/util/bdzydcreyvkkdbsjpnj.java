package com.bulletclient.client.util;

import java.util.Locale;

final class bdzydcreyvkkdbsjpnj {
   private bdzydcreyvkkdbsjpnj() {
   }

   static bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv brdqckocfdwwcmyszmu() {
      String var0 = System.getenv("ANDROID_ROOT");
      return bkctflqpmnptkckehdv(
         System.getProperty("os.name", ""),
         System.getProperty("java.runtime.name", ""),
         System.getenv("DALVIK_JAVAVM") != null,
         var0 != null && (var0.equals("/system") || var0.startsWith("/system/"))
      );
   }

   static bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(String var0, String var1, boolean var2, boolean var3) {
      String var4 = var0.toLowerCase(Locale.ROOT);
      if (var4.startsWith("windows")) {
         return bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.WINDOWS;
      } else if (!var4.equals("android") && (!var4.contains("linux") || !var2 && !var3 && !var1.toLowerCase(Locale.ROOT).contains("android"))) {
         if (var4.startsWith("mac") || var4.equals("darwin")) {
            return bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.MAC;
         } else {
            return var4.contains("linux") ? bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.LINUX : bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.UNSUPPORTED;
         }
      } else {
         return bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.ANDROID;
      }
   }

   static enum bkctflqpmnptkckehdv {
      WINDOWS,
      ANDROID,
      MAC,
      LINUX,
      UNSUPPORTED;
   }
}
