package com.bulletclient.client.util;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public record bekhfizzszzowbgsven(
   bngkmnybykltjerwmep geometry,
   List<bekhfizzszzowbgsven.benumylyzzmtucdkghr> containers,
   List<bekhfizzszzowbgsven.bkctflqpmnptkckehdv> carts,
   List<bekhfizzszzowbgsven.bgwhwihbukxgcmfkmlw> water,
   Map<String, Integer> materials,
   List<String> unsupported
) {
   public bekhfizzszzowbgsven(
      bngkmnybykltjerwmep geometry,
      List<bekhfizzszzowbgsven.benumylyzzmtucdkghr> containers,
      List<bekhfizzszzowbgsven.bkctflqpmnptkckehdv> carts,
      List<bekhfizzszzowbgsven.bgwhwihbukxgcmfkmlw> water,
      Map<String, Integer> materials,
      List<String> unsupported
   ) {
      containers = List.copyOf(containers);
      carts = List.copyOf(carts);
      water = List.copyOf(water);
      materials = Collections.unmodifiableMap(new TreeMap(materials));
      unsupported = List.copyOf(unsupported);
      this.geometry = geometry;
      this.containers = containers;
      this.carts = carts;
      this.water = water;
      this.materials = materials;
      this.unsupported = unsupported;
   }

   public boolean supported() {
      return this.unsupported.isEmpty();
   }

   public boolean needsSurvivalActions() {
      return !this.containers.isEmpty() || !this.carts.isEmpty() || !this.water.isEmpty();
   }

   public static bekhfizzszzowbgsven blockLayout(bngkmnybykltjerwmep var0) throws IOException {
      TreeMap var1 = new TreeMap();
      LinkedHashSet var2 = new LinkedHashSet();

      for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var4 : var0.cells()) {
         String var5 = blockId(var4.state());
         if (var5.equals("minecraft:water")
            || var5.equals("minecraft:lava")
            || var5.equals("minecraft:bubble_column")
            || property(var4.state(), "waterlogged").equals("true")) {
            var2.add("This .schem needs fluid operations; use a supported .litematic with complete survival data");
         } else if (!property(var4.state(), "half").equals("upper")) {
            int var6 = var5.equals("minecraft:sea_pickle") ? positiveProperty(var4.state(), "pickles", 1, 4) : 1;
            var1.merge(itemForBlock(var5), var6, Integer::sum);
         }
      }

      return new bekhfizzszzowbgsven(var0, List.of(), List.of(), List.of(), var1, List.copyOf(var2));
   }

   public static bekhfizzszzowbgsven read(Path var0, bngkmnybykltjerwmep var1) throws IOException {
      Map var2 = bevykvzvdwacgnyioih.batqmzqcbmuzfjtbnmu(var0);
      Map var3 = compound(var2.get("Regions"), "Litematic regions");
      if (!var3.isEmpty() && var3.size() <= 64) {
         int var4 = Integer.MAX_VALUE;
         int var5 = var4;
         int var6 = var4;
         int var7 = Integer.MIN_VALUE;
         int var8 = var7;
         int var9 = var7;

         for (Object var11 : var3.values()) {
            Map var12 = compound(var11, "Region");
            Map var13 = compound(var12.get("Position"), "Region position");
            Map var14 = compound(var12.get("Size"), "Region size");
            var4 = Math.min(var4, coordinate(var13, "x") + Math.min(0, coordinate(var14, "x") + 1));
            var5 = Math.min(var5, coordinate(var13, "y") + Math.min(0, coordinate(var14, "y") + 1));
            var6 = Math.min(var6, coordinate(var13, "z") + Math.min(0, coordinate(var14, "z") + 1));

            for (String var16 : List.of("x", "y", "z")) {
               if (coordinate(var14, var16) == 0 || Math.abs(coordinate(var14, var16)) > 128) {
                  throw new IOException("Invalid survival region size");
               }
            }

            var7 = Math.max(var7, coordinate(var13, "x") + Math.max(0, coordinate(var14, "x") - 1));
            var8 = Math.max(var8, coordinate(var13, "y") + Math.max(0, coordinate(var14, "y") - 1));
            var9 = Math.max(var9, coordinate(var13, "z") + Math.max(0, coordinate(var14, "z") - 1));
         }

         if (var7 - var4 < 128 && var8 - var5 < 128 && var9 - var6 < 128 && (long)(var7 - var4 + 1) * (var8 - var5 + 1) * (var9 - var6 + 1) <= 65536L) {
            HashMap var42 = new HashMap();
            TreeMap var43 = new TreeMap();
            ArrayList var44 = new ArrayList();

            for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var47 : var1.cells()) {
               bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var49 = new bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx(var47.x(), var47.y(), var47.z());
               var42.put(var49, var47.state());
               String var51 = blockId(var47.state());
               if (var51.equals("minecraft:water")) {
                  if (property(var47.state(), "level").equals("0")) {
                     var44.add(new bekhfizzszzowbgsven.bgwhwihbukxgcmfkmlw(var49, bekhfizzszzowbgsven.brtrqdjaojhkiehriqq.SOURCE));
                  }
               } else if (var51.equals("minecraft:bubble_column")) {
                  var44.add(new bekhfizzszzowbgsven.bgwhwihbukxgcmfkmlw(var49, bekhfizzszzowbgsven.brtrqdjaojhkiehriqq.BUBBLE_COLUMN));
               } else {
                  if (property(var47.state(), "waterlogged").equals("true")) {
                     var44.add(new bekhfizzszzowbgsven.bgwhwihbukxgcmfkmlw(var49, bekhfizzszzowbgsven.brtrqdjaojhkiehriqq.WATERLOGGED));
                  }

                  if (!property(var47.state(), "half").equals("upper")) {
                     int var17 = var51.equals("minecraft:sea_pickle") ? positiveProperty(var47.state(), "pickles", 1, 4) : 1;
                     var43.merge(itemForBlock(var51), var17, Integer::sum);
                  }
               }
            }

            ArrayList var46 = new ArrayList();
            ArrayList var48 = new ArrayList();
            LinkedHashSet var50 = new LinkedHashSet();
            LinkedHashSet var52 = new LinkedHashSet();
            LinkedHashSet var53 = new LinkedHashSet();

            for (Object var19 : var3.values()) {
               Map var20 = compound(var19, "Region");
               Map var21 = compound(var20.get("Position"), "Region position");
               int var22 = coordinate(var21, "x") - var4;
               int var23 = coordinate(var21, "y") - var5;
               int var24 = coordinate(var21, "z") - var6;

               for (Object var26 : list(var20.get("TileEntities"), "Block entities", 4096)) {
                  Map var27 = compound(var26, "Block entity");
                  bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var28 = new bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx(
                     coordinate(var27, "x") + var22, coordinate(var27, "y") + var23, coordinate(var27, "z") + var24
                  );
                  checkPosition(var28, var42);
                  String var29 = text(var27.get("id"), "Block entity id");
                  if (!var29.equals("minecraft:sign")) {
                     bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw var30 = kind(var29);
                     if (var30 != null) {
                        if (!var52.add(var28)) {
                           throw new IOException("Overlapping container configuration");
                        }

                        if (!blockId((String)var42.get(var28)).equals(var29)) {
                           throw new IOException("Container configuration does not match its block");
                        }

                        unknownKeys(
                           var27,
                           Set.of(
                              "id",
                              "x",
                              "y",
                              "z",
                              "Pos",
                              "Items",
                              "TransferCooldown",
                              "crafting_ticks_remaining",
                              "triggered",
                              "disabled_slots",
                              "LootTable",
                              "LootTableSeed",
                              "Lock"
                           ),
                           "container at " + var28,
                           var50
                        );
                        if (var27.containsKey("LootTable") || var27.containsKey("Lock")) {
                           var50.add("Locked or loot-table container at " + var28 + " cannot be created by player actions");
                        }

                        Map var31 = contents(var27.get("Items"), var30.slots, var50);
                        Set var32 = disabled(var27.get("disabled_slots"), var30);

                        for (int var34 : var32) {
                           if (var31.containsKey(var34)) {
                              throw new IOException("Disabled crafter slot contains an item");
                           }
                        }

                        var46.add(new bekhfizzszzowbgsven.benumylyzzmtucdkghr(var28, var30, var31, var32));

                        for (bekhfizzszzowbgsven.bsxubcxqdnuuobulofm var62 : var31.values()) {
                           var43.merge(var62.item(), var62.count(), Integer::sum);
                        }
                     } else {
                        var50.add("Unsupported block configuration: " + var29);
                     }
                  } else {
                     inspectSign(var27, var28, var50);
                  }
               }

               for (Object var55 : list(var20.get("Entities"), "Entities", 256)) {
                  Map var56 = compound(var55, "Entity");
                  String var57 = text(var56.get("id"), "Entity id");
                  if (var57.equals("minecraft:hopper_minecart")) {
                     List var58 = list(var56.get("Pos"), "Entity position", 3);
                     if (var58.size() != 3) {
                        throw new IOException("Entity position needs three coordinates");
                     }

                     double var59 = decimal(var58.get(0)) + var22;
                     double var60 = decimal(var58.get(1)) + var23;
                     double var63 = decimal(var58.get(2)) + var24;
                     bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var36 = new bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx(
                        (int)Math.floor(var59), (int)Math.floor(var60 + 0.001), (int)Math.floor(var63)
                     );
                     if (var36.x() < 0 || var36.y() < 0 || var36.z() < 0 || var36.x() > var7 - var4 || var36.y() > var8 - var5 || var36.z() > var9 - var6) {
                        throw new IOException("Minecart outside the schematic footprint");
                     }

                     if (Math.abs(var59 - var36.x() - 0.5) > 0.02 || Math.abs(var63 - var36.z() - 0.5) > 0.02 || Math.abs(var60 - var36.y()) > 0.1) {
                        var50.add("Minecart position requires an unsupported alignment at " + var36);
                     }

                     if (!var53.add(var36)) {
                        throw new IOException("Overlapping minecart goals");
                     }

                     unknownKeys(
                        var56,
                        Set.of(
                           "id",
                           "Pos",
                           "UUID",
                           "Motion",
                           "Rotation",
                           "OnGround",
                           "Air",
                           "Invulnerable",
                           "Enabled",
                           "FallDistance",
                           "Fire",
                           "PortalCooldown",
                           "Items",
                           "NoGravity"
                        ),
                        "minecart at " + var36,
                        var50
                     );
                     if (var56.get("Motion") instanceof List var37
                        && var37.stream().anyMatch(var0x -> !(var0x instanceof Number var1x && var1x.doubleValue() == 0.0))) {
                        var50.add("A moving minecart snapshot cannot define a stable construction goal at " + var36);
                     }

                     String var64 = blockId((String)var42.getOrDefault(var36, "minecraft:air"));
                     boolean var65 = var64.equals("minecraft:sand") || var64.equals("minecraft:red_sand");
                     if (!var65 && !var64.equals("minecraft:air") && !var64.endsWith("rail")) {
                        var50.add("Minecart inside unsupported block: " + var64);
                     }

                     if (number(var56.get("Invulnerable"), 0) != 0 || number(var56.get("NoGravity"), 0) != 0) {
                        var50.add("Privileged minecart flags cannot be copied in survival");
                     }

                     if (number(var56.get("Enabled"), 1) != 1) {
                        var50.add("Disabled hopper minecart requires an unsupported activation setup");
                     }

                     Map var39 = contents(var56.get("Items"), 5, var50);
                     var48.add(new bekhfizzszzowbgsven.bkctflqpmnptkckehdv(var36, var59, var60, var63, var39, var65));
                     var43.merge("minecraft:hopper_minecart", 1, Integer::sum);

                     for (bekhfizzszzowbgsven.bsxubcxqdnuuobulofm var41 : var39.values()) {
                        var43.merge(var41.item(), var41.count(), Integer::sum);
                     }
                  } else {
                     var50.add("Unsupported survival entity: " + var57);
                  }
               }
            }

            if (!var48.isEmpty()) {
               var43.merge("minecraft:rail", var48.size(), Integer::sum);
            }

            if (!var44.isEmpty()) {
               var43.put("minecraft:water_bucket", 2);
            }

            return new bekhfizzszzowbgsven(var1, var46, var48, var44, var43, new ArrayList(var50));
         } else {
            throw new IOException("Survival schematic footprint is too large");
         }
      } else {
         throw new IOException("Invalid survival schematic regions");
      }
   }

   public static String blockId(String var0) {
      int var1 = var0.indexOf(91);
      return var1 < 0 ? var0 : var0.substring(0, var1);
   }

   public static String property(String var0, String var1) {
      int var2 = var0.indexOf(91);
      if (var2 < 0) {
         return "";
      } else {
         for (String var6 : var0.substring(var2 + 1, var0.length() - 1).split(",")) {
            if (var6.startsWith(var1 + "=")) {
               return var6.substring(var1.length() + 1);
            }
         }

         return "";
      }
   }

   private static int positiveProperty(String var0, String var1, int var2, int var3) throws IOException {
      String var4 = property(var0, var1);
      if (var4.isEmpty()) {
         return var2;
      } else {
         try {
            int var5 = Integer.parseInt(var4);
            if (var5 >= 1 && var5 <= var3) {
               return var5;
            }
         } catch (NumberFormatException var6) {
         }

         throw new IOException("Invalid " + var1 + " block quantity");
      }
   }

   public static String itemForBlock(String var0) {
      if (var0.equals("minecraft:redstone_wire")) {
         return "minecraft:redstone";
      } else {
         return var0.equals("minecraft:redstone_wall_torch")
            ? "minecraft:redstone_torch"
            : var0.replace("_wall_sign", "_sign").replace("_wall_hanging_sign", "_hanging_sign").replace("_wall_banner", "_banner");
      }
   }

   private static bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw kind(String var0) {
      return switch (var0) {
         case "minecraft:chest" -> bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.CHEST;
         case "minecraft:hopper" -> bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.HOPPER;
         case "minecraft:dropper" -> bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.DROPPER;
         case "minecraft:dispenser" -> bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.DISPENSER;
         case "minecraft:crafter" -> bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.CRAFTER;
         default -> null;
      };
   }

   private static Map<Integer, bekhfizzszzowbgsven.bsxubcxqdnuuobulofm> contents(Object var0, int var1, Set<String> var2) throws IOException {
      LinkedHashMap var3 = new LinkedHashMap();

      for (Object var5 : list(var0, "Container contents", var1)) {
         Map var6 = compound(var5, "Item");
         int var7 = number(var6.get("Slot"), -1);
         int var8 = number(var6.containsKey("count") ? var6.get("count") : var6.get("Count"), -1);
         String var9 = text(var6.get("id"), "Item id");
         if (var7 >= 0 && var7 < var1 && var8 >= 1 && var8 <= 64 && var9.matches("[a-z0-9_.-]+:[a-z0-9_./-]+") && !var3.containsKey(var7)) {
            Object var10 = var6.get("components");
            Object var11 = var6.get("tag");
            if ((var10 == null || var10 instanceof Map) && (var11 == null || var11 instanceof Map)) {
               if (var10 instanceof Map var12 && !var12.isEmpty() || var11 instanceof Map var13 && !var13.isEmpty()) {
                  var2.add("Item components are not yet reproducible by survival actions: " + var9);
               }

               var3.put(var7, new bekhfizzszzowbgsven.bsxubcxqdnuuobulofm(var9, var8));
               unknownKeys(var6, Set.of("Slot", "id", "count", "Count", "components", "tag"), "item " + var9, var2);
               continue;
            }

            throw new IOException("Item components must be a compound");
         }

         throw new IOException("Invalid schematic inventory slot or stack");
      }

      return var3;
   }

   private static Set<Integer> disabled(Object var0, bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw var1) throws IOException {
      if (var0 == null) {
         return Set.of();
      } else if (var1 == bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.CRAFTER && var0 instanceof int[] var2) {
         LinkedHashSet var3 = new LinkedHashSet();

         for (int var7 : var2) {
            if (var7 < 0 || var7 >= 9 || !var3.add(var7)) {
               throw new IOException("Invalid disabled crafter slot");
            }
         }

         return var3;
      } else {
         throw new IOException("Invalid crafter settings");
      }
   }

   private static void inspectSign(Map<String, Object> var0, bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var1, Set<String> var2) throws IOException {
      unknownKeys(var0, Set.of("id", "x", "y", "z", "Pos", "front_text", "back_text", "is_waxed"), "sign at " + var1, var2);

      for (String var4 : List.of("front_text", "back_text")) {
         Object var5 = var0.get(var4);
         if (var5 != null) {
            Map var6 = compound(var5, "Sign text");

            for (Object var8 : list(var6.get("messages"), "Sign lines", 4)) {
               if (!(var8 instanceof String var9 && (var9.equals("\"\"") || var9.equals("{\"text\":\"\"}") || var9.isEmpty()))) {
                  var2.add("Written sign requires unsupported text editing at " + var1);
               }
            }

            if (number(var6.get("has_glowing_text"), 0) != 0 || !"black".equals(var6.getOrDefault("color", "black"))) {
               var2.add("Decorated sign at " + var1);
            }
         }
      }

      if (number(var0.get("is_waxed"), 0) != 0) {
         var2.add("Waxed sign at " + var1);
      }
   }

   private static void checkPosition(bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var0, Map<bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx, String> var1) throws IOException {
      if (!var1.containsKey(var0)) {
         throw new IOException("Block configuration outside the schematic geometry");
      }
   }

   private static int coordinate(Map<String, Object> var0, String var1) throws IOException {
      if (var0.get(var1) instanceof Integer var3 && Math.abs(var3.intValue()) <= 8192L) {
         return var3;
      } else {
         throw new IOException("Invalid schematic coordinate " + var1);
      }
   }

   private static int number(Object var0, int var1) throws IOException {
      if (var0 == null) {
         return var1;
      } else if ((var0 instanceof Byte || var0 instanceof Short || var0 instanceof Integer || var0 instanceof Long)
         && ((Number)var0).longValue() >= -2147483648L
         && ((Number)var0).longValue() <= 2147483647L) {
         return ((Number)var0).intValue();
      } else {
         throw new IOException("Schematic quantity or flag must be a bounded integer");
      }
   }

   private static void unknownKeys(Map<String, Object> var0, Set<String> var1, String var2, Set<String> var3) {
      for (String var5 : var0.keySet()) {
         if (!var1.contains(var5)) {
            var3.add("Unsupported configuration " + var5 + " in " + var2);
         }
      }
   }

   private static double decimal(Object var0) throws IOException {
      if (var0 instanceof Number var1 && Double.isFinite(var1.doubleValue()) && !(Math.abs(var1.doubleValue()) > 8192.0)) {
         return var1.doubleValue();
      } else {
         throw new IOException("Invalid entity position");
      }
   }

   private static Map<String, Object> compound(Object var0, String var1) throws IOException {
      if (var0 instanceof Map var2) {
         return var2;
      } else {
         throw new IOException(var1 + " must be a compound");
      }
   }

   private static List<?> list(Object var0, String var1, int var2) throws IOException {
      if (var0 == null) {
         return List.of();
      } else if (var0 instanceof List var3 && var3.size() <= var2) {
         return var3;
      } else {
         throw new IOException("Invalid " + var1);
      }
   }

   private static String text(Object var0, String var1) throws IOException {
      if (var0 instanceof String var2 && !var2.isBlank() && var2.length() <= 256) {
         return var2;
      } else {
         throw new IOException("Invalid " + var1);
      }
   }

   public record benumylyzzmtucdkghr(
      bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx position,
      bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw kind,
      Map<Integer, bekhfizzszzowbgsven.bsxubcxqdnuuobulofm> contents,
      Set<Integer> disabled
   ) {
      public benumylyzzmtucdkghr(
         bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx position,
         bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw kind,
         Map<Integer, bekhfizzszzowbgsven.bsxubcxqdnuuobulofm> contents,
         Set<Integer> disabled
      ) {
         contents = Collections.unmodifiableMap(new TreeMap(contents));
         disabled = Set.copyOf(disabled);
         this.position = position;
         this.kind = kind;
         this.contents = contents;
         this.disabled = disabled;
      }
   }

   public static enum bfxqezogxjgsojjjzvw {
      CHEST(27),
      HOPPER(5),
      DROPPER(9),
      DISPENSER(9),
      CRAFTER(9);

      public final int slots;

      private bfxqezogxjgsojjjzvw(int var3) {
         this.slots = var3;
      }
   }

   public record bgwhwihbukxgcmfkmlw(bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx position, bekhfizzszzowbgsven.brtrqdjaojhkiehriqq kind) {
   }

   public record bkctflqpmnptkckehdv(
      bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx position,
      double x,
      double y,
      double z,
      Map<Integer, bekhfizzszzowbgsven.bsxubcxqdnuuobulofm> contents,
      boolean sandCover
   ) {
      public bkctflqpmnptkckehdv(
         bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx position,
         double x,
         double y,
         double z,
         Map<Integer, bekhfizzszzowbgsven.bsxubcxqdnuuobulofm> contents,
         boolean sandCover
      ) {
         contents = Collections.unmodifiableMap(new TreeMap(contents));
         this.position = position;
         this.x = x;
         this.y = y;
         this.z = z;
         this.contents = contents;
         this.sandCover = sandCover;
      }
   }

   public static enum brtrqdjaojhkiehriqq {
      SOURCE,
      BUBBLE_COLUMN,
      WATERLOGGED;
   }

   public record bsxubcxqdnuuobulofm(String item, int count) {
   }

   public record bvvjsfohvxmiundfxqx(int x, int y, int z) {
      public bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx offset(int var1, int var2, int var3) {
         return new bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx(this.x + var1, this.y + var2, this.z + var3);
      }
   }
}
