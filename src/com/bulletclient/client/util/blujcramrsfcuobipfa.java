package com.bulletclient.client.util;

import java.util.function.IntFunction;
import java.util.function.IntPredicate;

public final class blujcramrsfcuobipfa {
   private blujcramrsfcuobipfa() {
   }

   public static blujcramrsfcuobipfa.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(String var0, int var1, int var2, int var3) {
      int var4;
      int var5;
      switch (var0) {
         case "totem_of_undying":
         case "enchanted_golden_apple":
         case "elytra":
         case "mace":
         case "netherite_ingot":
         case "netherite_scrap":
         case "netherite_block":
         case "netherite_upgrade_smithing_template":
         case "ancient_debris":
         case "nether_star":
            var4 = 7;

            byte var10 = switch (var0) {
               case "totem_of_undying" -> 100;
               case "enchanted_golden_apple" -> 95;
               case "elytra" -> 90;
               case "mace" -> 85;
               case "netherite_upgrade_smithing_template" -> 80;
               case "netherite_ingot", "netherite_block" -> 75;
               case "nether_star" -> 70;
               default -> 65;
            };
            var5 = var10 * 100;
            if (var0.equals("mace") || var0.equals("elytra")) {
               var5 += Math.min(100, Math.max(0, var1)) * 12;
            }
            break;
         default:
            int var8 = bacfhdstxyiqhxfsfqv(var0);
            if (var8 > 0) {
               var4 = var8 < 60 && var1 <= 0 ? 4 : 6;
               var5 = var8 * 100 + Math.min(100, Math.max(0, var1)) * 12;
            } else if ((var5 = bvzgyzjmcuzfmfsvxpr(var0)) > 0) {
               var4 = 5;
            } else if (bytimnvlaavncqdpmdv(var0)) {
               var4 = 4;
               var5 = !var0.endsWith("potion") && !var0.equals("enchanted_book") ? 50 : 80;
            } else if (!var0.equals("spider_eye") && !var0.equals("fermented_spider_eye")) {
               var4 = boorjxxdnozvezwwcah(var0) ? 1 : 3;
               var5 = 0;
            } else {
               var4 = 2;
               var5 = 0;
            }
      }

      return new blujcramrsfcuobipfa.bkctflqpmnptkckehdv(var4, var5, Math.max(0, Math.min(1000, var2)), Math.max(0, var3));
   }

   public static int bkctflqpmnptkckehdv(blujcramrsfcuobipfa.bkctflqpmnptkckehdv var0, blujcramrsfcuobipfa.bkctflqpmnptkckehdv var1) {
      int var2 = Integer.compare(var0.category(), var1.category());
      if (var2 == 0) {
         var2 = Integer.compare(var0.quality(), var1.quality());
      }

      if (var2 == 0) {
         var2 = Integer.compare(var0.condition(), var1.condition());
      }

      if (var2 == 0) {
         var2 = Integer.compare(var0.count(), var1.count());
      }

      return var2;
   }

   public static int bkctflqpmnptkckehdv(int var0, IntPredicate var1, IntFunction<blujcramrsfcuobipfa.bkctflqpmnptkckehdv> var2) {
      int var3 = -1;
      blujcramrsfcuobipfa.bkctflqpmnptkckehdv var4 = null;

      for (int var5 = 0; var5 < var0; var5++) {
         if (var1.test(var5)) {
            blujcramrsfcuobipfa.bkctflqpmnptkckehdv var6 = (blujcramrsfcuobipfa.bkctflqpmnptkckehdv)var2.apply(var5);
            if (var4 == null || bkctflqpmnptkckehdv(var6, var4) > 0) {
               var3 = var5;
               var4 = var6;
            }
         }
      }

      return var3;
   }

   public static boolean benumylyzzmtucdkghr(int var0, int var1, boolean var2, boolean var3) {
      return var1 > 0 && (var2 || var3 && var0 < var1);
   }

   public static boolean bxrkehpoffnnhtwvapd(String var0) {
      return bfxqezogxjgsojjjzvw(var0, 0, 1000, 1).category() >= 5;
   }

   public static int bvvjsfohvxmiundfxqx(String var0, String var1, int var2) {
      String var3 = var1.substring(var1.indexOf(58) + 1);
      int var4 = 0;
      boolean var5 = var0.endsWith("_helmet") || var0.endsWith("_chestplate") || var0.endsWith("_leggings") || var0.endsWith("_boots");
      boolean var6 = var0.endsWith("_sword") || var0.endsWith("_axe");
      boolean var7 = var0.endsWith("_axe") || var0.endsWith("_pickaxe") || var0.endsWith("_shovel") || var0.endsWith("_hoe");
      boolean var8 = var5
         || var6
         || var7
         || var0.equals("bow")
         || var0.equals("crossbow")
         || var0.equals("shield")
         || var0.equals("trident")
         || var0.equals("mace")
         || var0.equals("elytra")
         || var0.equals("fishing_rod")
         || var0.endsWith("_spear");
      if (var8 && var3.equals("mending")) {
         var4 = 3;
      } else if (var8 && var3.equals("unbreaking")) {
         var4 = 2;
      } else if (var6) {
         var4 = switch (var3) {
            case "sharpness" -> 8;
            case "fire_aspect" -> 4;
            case "knockback", "smite", "bane_of_arthropods", "looting" -> 2;
            case "sweeping_edge" -> var0.endsWith("_sword") ? 3 : 0;
            default -> 0;
         };
      }

      if (var4 == 0 && var7) {
         var4 = switch (var3) {
            case "efficiency", "fortune", "silk_touch" -> 6;
            default -> 0;
         };
      }

      if (var4 == 0 && var5) {
         var4 = switch (var3) {
            case "protection" -> 8;
            case "blast_protection", "fire_protection", "projectile_protection" -> 4;
            case "thorns" -> 3;
            case "feather_falling" -> var0.endsWith("_boots") ? 6 : 0;
            case "depth_strider", "soul_speed" -> var0.endsWith("_boots") ? 3 : 0;
            case "frost_walker" -> var0.endsWith("_boots") ? 2 : 0;
            case "respiration", "aqua_affinity" -> var0.endsWith("_helmet") ? 3 : 0;
            case "swift_sneak" -> var0.endsWith("_leggings") ? 3 : 0;
            default -> 0;
         };
      }

      if (var4 == 0 && var0.equals("bow")) {
         var4 = switch (var3) {
            case "power" -> 8;
            case "flame", "infinity" -> 4;
            case "punch" -> 3;
            default -> 0;
         };
      }

      if (var4 == 0 && var0.equals("crossbow")) {
         var4 = switch (var3) {
            case "quick_charge" -> 6;
            case "multishot", "piercing" -> 5;
            default -> 0;
         };
      }

      if (var4 == 0 && var0.equals("trident")) {
         var4 = switch (var3) {
            case "impaling" -> 5;
            case "riptide", "loyalty" -> 4;
            case "channeling" -> 2;
            default -> 0;
         };
      }

      if (var4 == 0 && var0.equals("mace")) {
         var4 = switch (var3) {
            case "density", "breach" -> 8;
            case "wind_burst" -> 6;
            default -> 0;
         };
      }

      if (var4 == 0 && var0.endsWith("_spear") && var3.equals("lunge")) {
         var4 = 6;
      }

      if (var4 == 0 && var0.equals("fishing_rod")) {
         var4 = switch (var3) {
            case "luck_of_the_sea" -> 4;
            case "lure" -> 3;
            default -> 0;
         };
      }

      return var4 * Math.max(0, Math.min(10, var2));
   }

   private static int bacfhdstxyiqhxfsfqv(String var0) {
      if (var0.equals("trident")) {
         return 95;
      } else if (var0.equals("crossbow")) {
         return 75;
      } else if (var0.equals("bow")) {
         return 70;
      } else if (var0.equals("shield")) {
         return 65;
      } else {
         boolean var1 = var0.endsWith("_sword")
            || var0.endsWith("_axe")
            || var0.endsWith("_pickaxe")
            || var0.endsWith("_shovel")
            || var0.endsWith("_hoe")
            || var0.endsWith("_spear")
            || var0.endsWith("_helmet")
            || var0.endsWith("_chestplate")
            || var0.endsWith("_leggings")
            || var0.endsWith("_boots");
         if (!var1) {
            return 0;
         } else if (var0.startsWith("netherite_")) {
            return 100;
         } else if (var0.startsWith("diamond_")) {
            return 90;
         } else if (var0.startsWith("iron_")) {
            return 75;
         } else if (var0.startsWith("chainmail_")) {
            return 65;
         } else if (var0.startsWith("golden_")) {
            return 50;
         } else if (var0.startsWith("copper_")) {
            return 45;
         } else {
            return var0.startsWith("stone_") ? 30 : 15;
         }
      }
   }

   private static int bvzgyzjmcuzfmfsvxpr(String var0) {
      if (var0.equals("golden_apple")) {
         return 100;
      } else if (var0.startsWith("netherite_") || var0.equals("ancient_debris") || var0.equals("nether_star")) {
         return 110;
      } else if (var0.contains("diamond")) {
         return 95;
      } else if (var0.contains("emerald")) {
         return 90;
      } else if (!var0.contains("gold") || !var0.endsWith("_ore") && !var0.endsWith("_ingot") && !var0.endsWith("_block") && !var0.equals("raw_gold")) {
         if (!var0.contains("iron") || !var0.endsWith("_ore") && !var0.endsWith("_ingot") && !var0.endsWith("_block") && !var0.equals("raw_iron")) {
            if (!var0.contains("copper") || !var0.endsWith("_ore") && !var0.endsWith("_ingot") && !var0.endsWith("_block") && !var0.equals("raw_copper")) {
               return !var0.contains("lapis") && !var0.contains("redstone") && !var0.contains("quartz") ? 0 : 50;
            } else {
               return 60;
            }
         } else {
            return 70;
         }
      } else {
         return 80;
      }
   }

   private static boolean bytimnvlaavncqdpmdv(String var0) {
      return var0.endsWith("potion")
         || var0.equals("enchanted_book")
         || var0.equals("end_crystal")
         || var0.equals("ender_pearl")
         || var0.equals("wind_charge")
         || var0.equals("experience_bottle")
         || var0.endsWith("_bucket")
         || var0.equals("arrow")
         || var0.equals("spectral_arrow")
         || var0.equals("tipped_arrow")
         || var0.equals("obsidian")
         || var0.equals("crying_obsidian")
         || var0.equals("bread")
         || var0.startsWith("cooked_")
         || var0.equals("golden_carrot")
         || var0.equals("coal")
         || var0.equals("charcoal")
         || var0.equals("torch")
         || var0.equals("blaze_rod")
         || var0.equals("blaze_powder")
         || var0.equals("gunpowder");
   }

   private static boolean boorjxxdnozvezwwcah(String var0) {
      return var0.equals("dirt")
         || var0.equals("coarse_dirt")
         || var0.equals("cobblestone")
         || var0.equals("cobbled_deepslate")
         || var0.equals("gravel")
         || var0.equals("sand")
         || var0.equals("rotten_flesh")
         || var0.equals("poisonous_potato")
         || var0.endsWith("_seeds");
   }

   public record bkctflqpmnptkckehdv(int category, int quality, int condition, int count) {
   }
}
