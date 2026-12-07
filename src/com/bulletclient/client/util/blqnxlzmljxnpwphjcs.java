package com.bulletclient.client.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.class_10192;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import net.minecraft.class_9285;
import net.minecraft.class_9304;
import net.minecraft.class_9334;
import net.minecraft.class_9285.class_9287;

public final class blqnxlzmljxnpwphjcs {
   private static final LinkedHashMap<Integer, List<blqnxlzmljxnpwphjcs.bkctflqpmnptkckehdv>> byajzvaqfvhmvyasefx = new LinkedHashMap();

   private blqnxlzmljxnpwphjcs() {
   }

   public static void bobwzwehhhdsnmvhjhg() {
      byajzvaqfvhmvyasefx.clear();
   }

   public static bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm bdratrbhkavtflktchi(class_1799 var0) {
      return var0.method_7960()
         ? bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm.EMPTY
         : new bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm(bmwotcneisoiblmrzis(var0), var0.method_7947(), var0.method_7914());
   }

   public static String bmwotcneisoiblmrzis(class_1799 var0) {
      if (var0.method_7960()) {
         return "";
      } else {
         int var1 = 31 * System.identityHashCode(var0.method_7909()) + var0.method_57353().hashCode();
         List var2 = (List)byajzvaqfvhmvyasefx.get(var1);
         if (var2 != null) {
            for (blqnxlzmljxnpwphjcs.bkctflqpmnptkckehdv var4 : var2) {
               if (class_1799.method_31577(var4.stack(), var0)) {
                  return var4.key();
               }
            }
         }

         class_310 var8 = class_310.method_1551();
         if (var8.field_1687 == null) {
            throw new IllegalStateException("A live registry context is required");
         } else {
            class_1799 var9 = var0.method_46651(1);
            JsonElement var5 = (JsonElement)class_1799.field_24671
               .encodeStart(var8.field_1687.method_30349().method_57093(JsonOps.INSTANCE), var9)
               .getOrThrow(var0x -> new IllegalArgumentException("Cannot encode item components: " + var0x));
            String var6 = class_7923.field_41178.method_10221(var0.method_7909()) + "|" + bduerghvnfxovuowvek(var5).toString();
            if (var6.length() > 32768) {
               throw new IllegalArgumentException("Item components exceed the local template limit");
            } else {
               if (byajzvaqfvhmvyasefx.size() >= 128) {
                  byajzvaqfvhmvyasefx.remove(byajzvaqfvhmvyasefx.keySet().iterator().next());
               }

               ArrayList var7 = new ArrayList(var2 == null ? List.of() : var2);
               if (var7.size() == 4) {
                  var7.removeFirst();
               }

               var7.add(new blqnxlzmljxnpwphjcs.bkctflqpmnptkckehdv(var9, var6));
               byajzvaqfvhmvyasefx.put(var1, List.copyOf(var7));
               return var6;
            }
         }
      }
   }

   private static JsonElement bduerghvnfxovuowvek(JsonElement var0) {
      if (var0.isJsonObject()) {
         JsonObject var2 = new JsonObject();
         var0.getAsJsonObject()
            .entrySet()
            .stream()
            .sorted(Entry.comparingByKey())
            .forEach(var1x -> var2.add((String)var1x.getKey(), bduerghvnfxovuowvek((JsonElement)var1x.getValue())));
         return var2;
      } else if (var0.isJsonArray()) {
         JsonArray var1 = new JsonArray();
         var0.getAsJsonArray().forEach(var1x -> var1.add(bduerghvnfxovuowvek(var1x)));
         return var1;
      } else {
         return var0.deepCopy();
      }
   }

   public static bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx btktsyzjpevueiiqpxe(class_1703 var0) {
      if (var0 != null && var0.field_7761.size() <= 128) {
         ArrayList var1 = new ArrayList(var0.field_7761.size());

         for (class_1735 var3 : var0.field_7761) {
            var1.add(bdratrbhkavtflktchi(var3.method_7677()));
         }

         return new bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx(
            var1, bdratrbhkavtflktchi(var0.method_34255()), bdratrbhkavtflktchi(class_310.method_1551().field_1724.method_6079()), btewvctgzwuxdhjclwb(var0)
         );
      } else {
         throw new IllegalArgumentException("Unsupported inventory");
      }
   }

   public static int btewvctgzwuxdhjclwb(class_1703 var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      if (var1 == null) {
         return -1;
      } else {
         for (int var2 = 0; var2 < var0.field_7761.size(); var2++) {
            class_1735 var3 = var0.method_7611(var2);
            if (var3.field_7871 == var1.method_31548() && var3.method_34266() == 40) {
               return var2;
            }
         }

         return -1;
      }
   }

   public static int bxdxajmsfkjpujdopoo(class_1799 var0) {
      class_10192 var1 = (class_10192)var0.method_58694(class_9334.field_54196);
      if (var1 == null) {
         return -1;
      } else {
         return switch (var1.comp_3174()) {
            case field_6169 -> 5;
            case field_6174 -> 6;
            case field_6172 -> 7;
            case field_6166 -> 8;
            default -> -1;
         };
      }
   }

   public static boolean bclvscjiupdqljjgubw(class_1799 var0) {
      return bkctflqpmnptkckehdv(var0, class_1893.field_9113) > 0;
   }

   public static boolean bziigdqomabhegwdmdh(class_1799 var0) {
      return var0.method_57826(class_9334.field_49631)
         || var0.method_57826(class_9334.field_49628)
         || var0.method_57826(class_9334.field_49632)
         || var0.method_57826(class_9334.field_49651)
         || var0.method_57826(class_9334.field_49622)
         || var0.method_57826(class_9334.field_49650);
   }

   public static boolean botfyukitwjxupepajb(class_1799 var0) {
      return !var0.method_7960()
         && var0.method_7914() == 1
         && var0.method_7963()
         && !bziigdqomabhegwdmdh(var0)
         && (bxdxajmsfkjpujdopoo(var0) >= 0 || var0.method_57826(class_9334.field_50077) || var0.method_31573(class_3489.field_42611));
   }

   public static String bxjhsnyjtpyjapqaewa(class_1799 var0) {
      if (!botfyukitwjxupepajb(var0)) {
         return "";
      } else {
         class_1799 var1 = var0.method_46651(1);
         var1.method_57379(class_9334.field_49629, 0);
         return bmwotcneisoiblmrzis(var1);
      }
   }

   public static boolean btqrcmqinkfxbqptkfu(class_1799 var0) {
      return !var0.method_7960()
         && !bziigdqomabhegwdmdh(var0)
         && ((class_9304)var0.method_58695(class_9334.field_49633, class_9304.field_49385)).method_57543()
         && var0.method_57380().method_57848();
   }

   public static double bfxqezogxjgsojjjzvw(class_1799 var0, boolean var1) {
      if (var0.method_7960()) {
         return 0.0;
      } else if (!var0.method_31574(class_1802.field_8833)) {
         if (bxdxajmsfkjpujdopoo(var0) < 0) {
            return -1.0;
         } else {
            double var2 = 0.0;
            class_9285 var4 = (class_9285)var0.method_58695(class_9334.field_49636, class_9285.field_49326);
            class_10192 var5 = (class_10192)var0.method_58694(class_9334.field_54196);

            for (class_9287 var7 : var4.comp_2393()) {
               if (var5 != null && var7.comp_2397().method_57286(var5.comp_3174())) {
                  if (var7.comp_2395().equals(class_5134.field_23724)) {
                     var2 += var7.comp_2396().comp_2449() * 10.0;
                  } else if (var7.comp_2395().equals(class_5134.field_23725)) {
                     var2 += var7.comp_2396().comp_2449() * 5.0;
                  }
               }
            }

            var2 += bkctflqpmnptkckehdv(var0, class_1893.field_9111) * 4;
            var2 += bkctflqpmnptkckehdv(var0, class_1893.field_9095)
               + bkctflqpmnptkckehdv(var0, class_1893.field_9107)
               + bkctflqpmnptkckehdv(var0, class_1893.field_9096);
            var2 += bkctflqpmnptkckehdv(var0, class_1893.field_9119) * 0.25 + bkctflqpmnptkckehdv(var0, class_1893.field_9101) * 0.5;
            if (var0.method_7963()) {
               var2 += (double)(var0.method_7936() - var0.method_7919()) / Math.max(1, var0.method_7936());
            }

            return var2;
         }
      } else {
         return !var1 || var0.method_7963() && var0.method_7936() - var0.method_7919() <= 1 ? -1.0 : 10000.0;
      }
   }

   private static int bkctflqpmnptkckehdv(class_1799 var0, class_5321<class_1887> var1) {
      if (var0.method_7960()) {
         return 0;
      } else {
         class_310 var2 = class_310.method_1551();
         if (var2.field_1687 == null) {
            throw new IllegalStateException("No enchantment registry");
         } else {
            return class_1890.method_8225(var2.field_1687.method_30349().method_30530(class_7924.field_41265).method_46747(var1), var0);
         }
      }
   }

   private record bkctflqpmnptkckehdv(class_1799 stack, String key) {
   }
}
