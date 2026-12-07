package com.bulletclient.client.ui;

import java.util.Set;

public final class bjbuqboszjjecjhwvtr {
   private bjbuqboszjjecjhwvtr() {
   }

   public static boolean bkctflqpmnptkckehdv(String var0, String var1, int var2) {
      Set var3 = switch (var0) {
         case "Ambience" -> Set.of("Skybox", "Skybox Style", "Time", "Hour", "Brightness", "Sky Shaders", "Shader Preset");
         case "TargetAura" -> Set.of("Aura Style", "Palette", "Radius", "Speed", "Opacity", "Glow Strength", "Aura Color");
         case "Breadcrumbs" -> Set.of(
            "Style",
            "Palette",
            "Lifetime",
            "Comet Width",
            "Ring Radius",
            "Ribbon Height",
            "Energy Radius",
            "Particle Size",
            "Line Width",
            "Glow Strength",
            "Jump Impacts",
            "Color"
         );
         case "ClickGUISettings" -> Set.of("Theme", "Accent", "Animations", "Background Blur", "Menu Background", "Smoke Strength", "Smoke Speed");
         case "AutoTotem" -> Set.of("Mode", "Strategy", "Offhand Only", "Reaction");
         case "PlayerESP" -> Set.of("Box", "Box Style", "Health Bar", "Tracker", "Max Distance");
         default -> Set.of();
      };
      return var3.isEmpty() ? var2 >= 0 && var2 < 7 : var3.contains(var1);
   }

   public static boolean bstanxjapjwmvqeufmk(String var0) {
      return var0.equals("Ambience") || var0.equals("TargetAura") || var0.equals("Breadcrumbs");
   }
}
