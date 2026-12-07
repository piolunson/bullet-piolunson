package com.bulletclient.client.module;

import java.util.List;

public final class bfxqezogxjgsojjjzvw {
   private static final List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> bxkhaqprspkmeeskkgc = List.of(
      new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv("modules", "Module List", "Your active Bullet modules", "ModuleList"),
      new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv("inventory", "Inventory", "A view of your inventory", "Inventory"),
      new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv("keybinds", "Keybinds", "Assigned module shortcuts", "Keybinds"),
      new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv("effects", "Potions", "Effects, levels and remaining time", "Effects"),
      new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv("cooldowns", "Cooldowns", "Item and attack cooldowns", "TimerCooldown"),
      new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv("spotify", "Spotify", "Your existing music player", "Spotify"),
      new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv("radar", "Radar", "Nearby players and recent activity", "Radar"),
      new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv("targethud", "Target HUD", "Your current target", "TargetHUD"),
      new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv("keystrokes", "Keystrokes", "Movement keys and mouse input", "Keystrokes"),
      new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv("regionmap", "Region Map", "Your recorded regions and local pins", "RegionMap")
   );

   private bfxqezogxjgsojjjzvw() {
   }

   public static List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> entries() {
      return bxkhaqprspkmeeskkgc;
   }

   public static boolean bzjtgsqmhfsoakmwffy(String var0) {
      if ("Info HUD".equals(var0)) {
         return true;
      } else {
         for (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var2 : bxkhaqprspkmeeskkgc) {
            if (var2.moduleName().equals(var0)) {
               return true;
            }
         }

         return false;
      }
   }

   public record bkctflqpmnptkckehdv(String id, String title, String detail, String moduleName) {
   }
}
