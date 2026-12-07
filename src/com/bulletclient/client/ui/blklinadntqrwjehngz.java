package com.bulletclient.client.ui;

import java.util.Map;
import java.util.Set;

public final class blklinadntqrwjehngz {
   private static final Map<String, String> bfpgbqgkvxdllvgdvnz = Map.ofEntries(
      Map.entry("fill_mode", "Material Style"),
      Map.entry("fill_effect", "Item Overlay"),
      Map.entry("fill_theme", "Match Theme"),
      Map.entry("fill_tint", "Energy Color"),
      Map.entry("fill_opacity", "Opacity"),
      Map.entry("effect_speed", "Animation Speed"),
      Map.entry("glow_effect", "Glow"),
      Map.entry("outline_enabled", "Outline"),
      Map.entry("glow_item_color", "Use Item Colors"),
      Map.entry("glow_theme", "Match Theme"),
      Map.entry("glow_gradient", "Two Colors"),
      Map.entry("glow_tint", "Glow Color"),
      Map.entry("glow_top", "Top Color"),
      Map.entry("glow_bottom", "Bottom Color"),
      Map.entry("my_kills_only", "Only My Kills"),
      Map.entry("hit_memory", "Remember Hits"),
      Map.entry("through_walls", "Show Through Walls"),
      Map.entry("detail", "Detail Level"),
      Map.entry("show_stats", "Show FPS Details"),
      Map.entry("scan_budget_ms", "Scan Time (ms)"),
      Map.entry("optimize_client", "Full Quality Optimizations"),
      Map.entry("frustum_culling", "Skip Offscreen Objects"),
      Map.entry("world_burst", "World Effect"),
      Map.entry("hit_marker", "Crosshair Effect"),
      Map.entry("match_theme", "Match Theme"),
      Map.entry("custom_color", "Use Custom Color"),
      Map.entry("inventory_extra_delay_ms", "Inventory Wait (ms)"),
      Map.entry("inventory_click_delay_ms", "Click Delay (ms)"),
      Map.entry("response_timeout_ms", "Confirm Timeout (ms)"),
      Map.entry("post_swap_aim_window_ticks", "Swap Aim (ticks)"),
      Map.entry("automatically_unequip_elytra", "Remove Elytra"),
      Map.entry("work_with_mace_swap", "Use Mace Swap"),
      Map.entry("target_priority", "Target Order"),
      Map.entry("show_held_item", "Held Item"),
      Map.entry("tracer_gradient", "Tracer Fade"),
      Map.entry("stars_amount", "Star Count"),
      Map.entry("max_distance", "Range")
   );
   private static final Set<String> bnswcrhcfgylhhuekos = Set.of(
      "auto_aim",
      "aim_vector",
      "aim_math",
      "aim_mode",
      "aim_speed",
      "silent_rotations",
      "instant_silent_aim",
      "silent_fov",
      "yaw_fov",
      "pitch_fov",
      "horizontal_speed",
      "vertical_speed",
      "rotation_mode",
      "rotation_speed",
      "turn_speed",
      "smooth_mode",
      "movement_correction",
      "rotation_smoothing",
      "aim_smoothness"
   );

   private blklinadntqrwjehngz() {
   }

   public static String btktsyzjpevueiiqpxe(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var0) {
      return var0 == null ? "" : (String)bfpgbqgkvxdllvgdvnz.getOrDefault(var0.id().replace('-', '_'), var0.bbmhjtpwzmcvrguvfwy());
   }

   public static boolean bkctflqpmnptkckehdv(String var0, com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1) {
      String var2 = var1.id().replace('-', '_');
      return Set.of("advanced", "advanced_motion", "storage_advanced", "combat_advanced", "settings_page").contains(var2)
         || var0.equals("HitEffect") && var2.equals("settings");
   }

   public static String btewvctgzwuxdhjclwb(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var0) {
      String var1 = var0.id().replace('-', '_');
      if (bnswcrhcfgylhhuekos.contains(var1)) {
         return "Rotations";
      } else if (var1.startsWith("marker_") || var1.equals("hit_marker")) {
         return "Crosshair";
      } else if (var1.startsWith("burst_") || var1.startsWith("impact_") || var1.equals("world_burst")) {
         return "Impact";
      } else if (var1.startsWith("particle_") || var1.equals("particles")) {
         return "Particles";
      } else if (var1.contains("sound") || var1.equals("volume") || var1.equals("pitch")) {
         return "Sound";
      } else if (var1.contains("delay") || var1.contains("timeout") || var1.contains("interval") || var1.contains("reaction") || var1.contains("cooldown")) {
         return "Timing";
      } else if (var1.contains("target")
         || var1.contains("range")
         || var1.contains("reach")
         || var1.contains("fov")
         || var1.contains("team")
         || var1.contains("player")
         || var1.contains("weapon")) {
         return "Target";
      } else if (var1.contains("damage") || var1.contains("health") || var1.contains("safe") || var1.contains("pause") || var1.contains("protect")) {
         return "Protection";
      } else {
         return !var1.contains("style")
               && !var1.contains("opacity")
               && !var1.contains("alpha")
               && !var1.contains("animation")
               && !var1.contains("fade")
               && !var1.contains("color")
               && !var1.contains("theme")
            ? "General"
            : "Appearance";
      }
   }
}
