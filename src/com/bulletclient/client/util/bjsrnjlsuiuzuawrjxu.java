package com.bulletclient.client.util;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;

public final class bjsrnjlsuiuzuawrjxu {
   private bjsrnjlsuiuzuawrjxu() {
   }

   public static bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv bobwzwehhhdsnmvhjhg(Path var0) throws IOException {
      if (var0 != null && var0.getFileName() != null) {
         String var1 = var0.getFileName().toString();
         String var2 = var1.toLowerCase(Locale.ROOT);
         ArrayList var4 = new ArrayList();
         bngkmnybykltjerwmep var3;
         if (var2.endsWith(".schem")) {
            var3 = bevykvzvdwacgnyioih.befdkyxdvwlsgqbwruu(var0);
         } else {
            if (!var2.endsWith(".litematic")) {
               throw new IOException("Choose a .schem or .litematic file");
            }

            var3 = bkctflqpmnptkckehdv(var0, var4);
         }

         TreeMap var5 = new TreeMap();
         int var6 = 0;

         for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var8 : var3.cells()) {
            String var9 = var8.state().split("\\[", 2)[0];
            if (!var9.equals("minecraft:water") && !var9.equals("minecraft:lava") && !var9.equals("minecraft:bubble_column")) {
               var5.merge(var9, 1, Integer::sum);
            } else {
               var6++;
            }
         }

         bekhfizzszzowbgsven var10;
         if (var2.endsWith(".litematic")) {
            var10 = bekhfizzszzowbgsven.read(var0, var3);
         } else {
            var10 = bekhfizzszzowbgsven.blockLayout(var3);
         }

         if (var10.supported()) {
            new bkgwuqebbzuwlhwckma(var10);
            var4.clear();
            var5 = new TreeMap(var10.materials());
         } else {
            var4.add("Full automatic build is unavailable: " + String.join("; ", var10.unsupported()));
         }

         if (var6 > 0 && (var10 == null || !var10.supported())) {
            var4.add("This file needs unsupported fluid operations.");
         }

         return new bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv(var3, var1, var5, var4, var10);
      } else {
         throw new IOException("Choose a schematic from the list");
      }
   }

   private static bngkmnybykltjerwmep bkctflqpmnptkckehdv(Path var0, List<String> var1) throws IOException {
      Map var2 = bevykvzvdwacgnyioih.batqmzqcbmuzfjtbnmu(var0);
      int var3 = bvvjsfohvxmiundfxqx(var2.get("Version"), "Litematic version");
      if (var3 != 6 && var3 != 7) {
         throw new IOException("This Litematic version is not supported; use version 6 or 7");
      } else {
         Map var4 = compound(var2.get("Regions"), "Regions");
         if (!var4.isEmpty() && var4.size() <= 64) {
            LinkedHashMap var5 = new LinkedHashMap();
            long var6 = 0L;
            int var8 = Integer.MAX_VALUE;
            int var9 = var8;
            int var10 = var8;
            int var11 = Integer.MIN_VALUE;
            int var12 = var11;
            int var13 = var11;
            int var14 = 0;
            int var15 = 0;

            for (Object var17 : var4.values()) {
               Map var18 = compound(var17, "Region");
               Map var19 = compound(var18.get("Size"), "Size");
               Map var20 = compound(var18.get("Position"), "Position");
               int var21 = benumylyzzmtucdkghr(var19, "x");
               int var22 = benumylyzzmtucdkghr(var19, "y");
               int var23 = benumylyzzmtucdkghr(var19, "z");
               int var24 = bkctflqpmnptkckehdv(var20, var19, "x");
               int var25 = bkctflqpmnptkckehdv(var20, var19, "y");
               int var26 = bkctflqpmnptkckehdv(var20, var19, "z");
               var8 = Math.min(var8, var24);
               var9 = Math.min(var9, var25);
               var10 = Math.min(var10, var26);
               var11 = Math.max(var11, var24 + var21 - 1);
               var12 = Math.max(var12, var25 + var22 - 1);
               var13 = Math.max(var13, var26 + var23 - 1);
               int var27 = var21 * var22 * var23;
               var6 += var27;
               if (var6 <= 65536L
                  && var11 - var8 < 128
                  && var12 - var9 < 128
                  && var13 - var10 < 128
                  && (long)(var11 - var8 + 1) * (var12 - var9 + 1) * (var13 - var10 + 1) <= 65536L) {
                  Object var28 = var18.get("BlockStatePalette");
                  Object var29 = var18.get("BlockStates");
                  if (var28 instanceof List var30 && !var30.isEmpty() && var30.size() <= 4096 && var29 instanceof long[] var31) {
                     ArrayList var32 = new ArrayList();

                     for (Object var34 : var30) {
                        var32.add(brtrqdjaojhkiehriqq(compound(var34, "Block state")));
                     }

                     int var49 = Math.max(2, 32 - Integer.numberOfLeadingZeros(var32.size() - 1));
                     if (var31.length != ((long)var27 * var49 + 63L) / 64L) {
                        throw new IOException("The Litematic block data is truncated");
                     }

                     long var50 = (1L << var49) - 1L;

                     for (int var36 = 0; var36 < var27; var36++) {
                        long var37 = (long)var36 * var49;
                        int var39 = (int)(var37 >>> 6);
                        int var40 = (int)(var37 & 63L);
                        long var41 = var31[var39] >>> var40;
                        if (var40 + var49 > 64) {
                           var41 |= var31[var39 + 1] << 64 - var40;
                        }

                        var41 &= var50;
                        if (var41 >= var32.size()) {
                           throw new IOException("The Litematic references an unknown block state");
                        }

                        String var43 = (String)var32.get((int)var41);
                        if (!bngkmnybykltjerwmep.air(var43)) {
                           bngkmnybykltjerwmep.bkctflqpmnptkckehdv var44 = new bngkmnybykltjerwmep.bkctflqpmnptkckehdv(
                              var24 + var36 % var21, var25 + var36 / (var21 * var23), var26 + var36 / var21 % var23, var43
                           );
                           bngkmnybykltjerwmep.bkctflqpmnptkckehdv var45 = (bngkmnybykltjerwmep.bkctflqpmnptkckehdv)var5.putIfAbsent(var44.position(), var44);
                           if (var45 != null && !var45.state().equals(var43)) {
                              throw new IOException("Schematic regions overlap with different blocks");
                           }
                        }
                     }

                     var14 += blklinadntqrwjehngz(var18.get("Entities"));
                     var15 += blklinadntqrwjehngz(var18.get("TileEntities"));
                     continue;
                  }

                  throw new IOException("The Litematic block palette or data is missing");
               }

               throw new IOException("Schematic is too large: maximum 128 per side and 65,536 cells");
            }

            if (var5.isEmpty()) {
               throw new IOException("The schematic contains no blocks");
            } else {
               ArrayList var46 = new ArrayList();

               for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var48 : var5.values()) {
                  var46.add(new bngkmnybykltjerwmep.bkctflqpmnptkckehdv(var48.x() - var8, var48.y() - var9, var48.z() - var10, var48.state()));
               }

               if (var14 > 0) {
                  var1.add("Minecarts and other entities must be added by hand.");
               }

               if (var15 > 0) {
                  var1.add("Container contents and special block settings are not copied.");
               }

               return new bngkmnybykltjerwmep(var46, var0.getFileName().toString() + " (block layout)");
            }
         } else {
            throw new IOException("Schematic needs 1 to 64 regions");
         }
      }
   }

   private static String brtrqdjaojhkiehriqq(Map<String, Object> var0) throws IOException {
      if (var0.get("Name") instanceof String var1 && var1.matches("[a-z0-9_.-]+:[a-z0-9_./-]+")) {
         Map var8 = var0.containsKey("Properties") ? compound(var0.get("Properties"), "Properties") : Map.of();
         if (var8.size() > 32) {
            throw new IOException("Too many block properties");
         } else {
            ArrayList var3 = new ArrayList();

            for (Entry var5 : new TreeMap(var8).entrySet()) {
               if (!((String)var5.getKey()).matches("[a-z0-9_]+") || !(var5.getValue() instanceof String var6) || !var6.matches("[a-z0-9_.-]+")) {
                  throw new IOException("Invalid schematic block property");
               }

               var3.add((String)var5.getKey() + "=" + var6);
            }

            String var9 = var1 + (var3.isEmpty() ? "" : "[" + String.join(",", var3) + "]");
            if (var9.length() > 512) {
               throw new IOException("Schematic block state is too long");
            } else {
               return var9;
            }
         }
      } else {
         throw new IOException("Invalid schematic block name");
      }
   }

   private static int benumylyzzmtucdkghr(Map<String, Object> var0, String var1) throws IOException {
      long var2 = Math.abs(bvvjsfohvxmiundfxqx(var0.get(var1), "Size " + var1));
      if (var2 >= 1L && var2 <= 128L) {
         return (int)var2;
      } else {
         throw new IOException("Schematic side must contain 1 to 128 blocks");
      }
   }

   private static int bkctflqpmnptkckehdv(Map<String, Object> var0, Map<String, Object> var1, String var2) throws IOException {
      int var3 = bvvjsfohvxmiundfxqx(var0.get(var2), "Position " + var2);
      int var4 = bvvjsfohvxmiundfxqx(var1.get(var2), "Size " + var2);
      if (Math.abs(var3) > 4096L) {
         throw new IOException("Schematic region is too far from its origin");
      } else {
         return var3 + Math.min(0, var4 + 1);
      }
   }

   private static int blklinadntqrwjehngz(Object var0) throws IOException {
      if (var0 == null) {
         return 0;
      } else if (var0 instanceof List var1) {
         return var1.size();
      } else {
         throw new IOException("Invalid schematic entity list");
      }
   }

   private static int bvvjsfohvxmiundfxqx(Object var0, String var1) throws IOException {
      if (var0 instanceof Number var2
         && !(var0 instanceof Float)
         && !(var0 instanceof Double)
         && var2.longValue() >= -2147483648L
         && var2.longValue() <= 2147483647L) {
         return var2.intValue();
      } else {
         throw new IOException("Invalid " + var1);
      }
   }

   private static Map<String, Object> compound(Object var0, String var1) throws IOException {
      if (!(var0 instanceof Map)) {
         throw new IOException("Missing " + var1 + " in the schematic");
      } else {
         return (Map<String, Object>)var0;
      }
   }

   public record bkctflqpmnptkckehdv(
      bngkmnybykltjerwmep plan, String name, Map<String, Integer> materials, List<String> manualSteps, bekhfizzszzowbgsven survival
   ) {
      public bkctflqpmnptkckehdv(bngkmnybykltjerwmep var1, String var2, Map<String, Integer> var3, List<String> var4) {
         this(var1, var2, var3, var4, null);
      }

      public bkctflqpmnptkckehdv(bngkmnybykltjerwmep plan, String name, Map<String, Integer> materials, List<String> manualSteps, bekhfizzszzowbgsven survival) {
         materials = Collections.unmodifiableMap(new LinkedHashMap(materials));
         manualSteps = List.copyOf(manualSteps);
         this.plan = plan;
         this.name = name;
         this.materials = materials;
         this.manualSteps = manualSteps;
         this.survival = survival;
      }
   }
}
