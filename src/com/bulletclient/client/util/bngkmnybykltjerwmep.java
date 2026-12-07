package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public record bngkmnybykltjerwmep(List<bngkmnybykltjerwmep.bkctflqpmnptkckehdv> cells, String description) {
   public static final int MAX_BLOCKS = 65536;
   private static final Set<String> INERT_SUPPORT = Set.of(
      "stone",
      "cobblestone",
      "mossy_cobblestone",
      "smooth_stone",
      "granite",
      "polished_granite",
      "diorite",
      "polished_diorite",
      "andesite",
      "polished_andesite",
      "deepslate",
      "tuff",
      "polished_tuff",
      "calcite",
      "dripstone_block",
      "dirt",
      "coarse_dirt",
      "rooted_dirt",
      "grass_block",
      "podzol",
      "mycelium",
      "mud",
      "packed_mud",
      "clay",
      "bricks",
      "netherrack",
      "end_stone",
      "obsidian",
      "crying_obsidian",
      "bedrock",
      "glass",
      "tinted_glass",
      "ice",
      "packed_ice",
      "blue_ice",
      "snow_block",
      "bone_block",
      "hay_block",
      "dried_kelp_block",
      "iron_block",
      "gold_block",
      "diamond_block",
      "emerald_block",
      "netherite_block",
      "lapis_block",
      "coal_block",
      "redstone_block",
      "raw_iron_block",
      "raw_gold_block",
      "raw_copper_block",
      "copper_block",
      "sandstone",
      "prismarine",
      "quartz_block",
      "quartz_pillar",
      "terracotta"
   );

   public bngkmnybykltjerwmep(List<bngkmnybykltjerwmep.bkctflqpmnptkckehdv> cells, String description) {
      if (cells != null && !cells.isEmpty() && cells.size() <= 65536) {
         HashSet var3 = new HashSet();
         ArrayList var4 = new ArrayList(cells.size());

         for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var6 : cells) {
            if (var6 == null
               || var6.state() == null
               || var6.state().isBlank()
               || Math.abs(var6.x()) > 4096L
               || Math.abs(var6.y()) > 4096L
               || Math.abs(var6.z()) > 4096L
               || air(var6.state())) {
               throw new IllegalArgumentException("Invalid non-air plan cell");
            }

            if (!var3.add(var6.position())) {
               throw new IllegalArgumentException("Duplicate plan position");
            }

            var4.add(var6);
         }

         var4.sort(
            Comparator.comparingInt(bngkmnybykltjerwmep.bkctflqpmnptkckehdv::y)
               .thenComparingInt(bngkmnybykltjerwmep.bkctflqpmnptkckehdv::z)
               .thenComparingInt(bngkmnybykltjerwmep.bkctflqpmnptkckehdv::x)
         );
         cells = List.copyOf(var4);
         description = description == null ? "Plan" : description;
         this.cells = cells;
         this.description = description;
      } else {
         throw new IllegalArgumentException("A plan needs 1 to 65536 non-air blocks");
      }
   }

   public static bngkmnybykltjerwmep shape(bngkmnybykltjerwmep.bfxqezogxjgsojjjzvw var0, int var1, int var2, int var3, String var4) {
      if (var0 != null
         && var1 >= 1
         && var1 <= 32
         && var2 >= 1
         && var2 <= 32
         && var3 >= 1
         && var3 <= 16
         && (var0 == bngkmnybykltjerwmep.bfxqezogxjgsojjjzvw.PLATFORM || var1 >= 2 && var2 >= 2)) {
         if (var0 == bngkmnybykltjerwmep.bfxqezogxjgsojjjzvw.HOLLOW_ROOM && var3 < 2) {
            throw new IllegalArgumentException("A hollow room needs a height of at least 2");
         } else {
            ArrayList var5 = new ArrayList();
            int var6 = var0 == bngkmnybykltjerwmep.bfxqezogxjgsojjjzvw.PLATFORM ? 1 : var3;

            for (int var7 = 0; var7 < var6; var7++) {
               for (int var8 = 0; var8 < var2; var8++) {
                  for (int var9 = 0; var9 < var1; var9++) {
                     boolean var10 = var9 == 0 || var9 == var1 - 1 || var8 == 0 || var8 == var2 - 1;
                     if (var0 == bngkmnybykltjerwmep.bfxqezogxjgsojjjzvw.PLATFORM
                        || var10
                        || var0 == bngkmnybykltjerwmep.bfxqezogxjgsojjjzvw.HOLLOW_ROOM && (var7 == 0 || var7 == var3 - 1)) {
                        var5.add(new bngkmnybykltjerwmep.bkctflqpmnptkckehdv(var9, var7, var8, var4));
                     }
                  }
               }
            }

            return new bngkmnybykltjerwmep(var5, var0.name().replace('_', ' ') + " " + var1 + "x" + var2 + "x" + var6);
         }
      } else {
         throw new IllegalArgumentException("Shapes need width/depth 1-32 (walls/room at least 2), height 1-16");
      }
   }

   public static boolean air(String var0) {
      int var1 = var0.indexOf(91);
      String var2 = var1 < 0 ? var0 : var0.substring(0, var1);
      return var2.equals("minecraft:air") || var2.equals("minecraft:cave_air") || var2.equals("minecraft:void_air");
   }

   public static boolean inertSupport(String var0) {
      if (var0 != null && var0.startsWith("minecraft:")) {
         String var1 = var0.substring("minecraft:".length());
         return INERT_SUPPORT.contains(var1)
            || var1.endsWith("_planks")
            || var1.endsWith("_log")
            || var1.endsWith("_wood")
            || var1.endsWith("_stem")
            || var1.endsWith("_hyphae")
            || var1.endsWith("_wool")
            || var1.endsWith("_terracotta")
            || var1.endsWith("_concrete")
            || var1.endsWith("_bricks")
            || var1.endsWith("_ore")
            || var1.endsWith("_sandstone")
            || var1.endsWith("_quartz_block")
            || var1.endsWith("_deepslate")
            || var1.endsWith("_prismarine");
      } else {
         return false;
      }
   }

   public record benumylyzzmtucdkghr(int x, int y, int z) {
   }

   public static enum bfxqezogxjgsojjjzvw {
      PLATFORM,
      WALLS,
      HOLLOW_ROOM;
   }

   public record bkctflqpmnptkckehdv(int x, int y, int z, String state) {
      public bngkmnybykltjerwmep.benumylyzzmtucdkghr position() {
         return new bngkmnybykltjerwmep.benumylyzzmtucdkghr(this.x, this.y, this.z);
      }
   }
}
