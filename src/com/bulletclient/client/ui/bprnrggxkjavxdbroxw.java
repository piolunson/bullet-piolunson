package com.bulletclient.client.ui;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_332;

public final class bprnrggxkjavxdbroxw {
   private static class_1799 bgmoeoffhxwcdcmzbhz;

   private bprnrggxkjavxdbroxw() {
   }

   public static void benumylyzzmtucdkghr(class_332 var0, String var1, int var2, int var3, int var4, int var5) {
      if (var4 > 0) {
         if (var1.equals("watermark")) {
            brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(var0, var2, var3, var4, (var5 >>> 24) / 255.0F);
         } else if (var1.equals("armor")) {
            if (bgmoeoffhxwcdcmzbhz == null) {
               bgmoeoffhxwcdcmzbhz = new class_1799(class_1802.field_22028);
            }

            var0.method_51448().pushMatrix();

            try {
               var0.method_51448().translate(var2, var3);
               var0.method_51448().scale(var4 / 16.0F, var4 / 16.0F);
               var0.method_51427(bgmoeoffhxwcdcmzbhz, 0, 0);
            } finally {
               var0.method_51448().popMatrix();
            }
         } else {
            String var6 = switch (var1) {
               case "radar" -> "ping";
               case "targethud", "regionmap" -> "coords";
               case "keystrokes" -> "keybinds";
               case "fps", "ping", "coords", "inventory", "effects", "cooldowns", "modules", "keybinds", "server", "edit", "layout", "spotify" -> var1;
               default -> "modules";
            };
            bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv(var0, "bullet_hud_" + var6, var2, var3, var4, var5);
         }
      }
   }
}
