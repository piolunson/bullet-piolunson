package com.bulletclient.client.util;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1713;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_8881;

public final class bjjgvjuycdfylyejgkz {
   private static int bhzynfeswmfopdvlhuz;
   private static long bhimkdnbsjkhhloewlw;

   private bjjgvjuycdfylyejgkz() {
   }

   public static boolean bmavouzbqhuahgghffg() {
      return bhzynfeswmfopdvlhuz > 0;
   }

   public static long bjpheldrdrcfamecawf() {
      return bhimkdnbsjkhhloewlw;
   }

   public static void becvrsyrjjifqodwoha() {
      bhimkdnbsjkhhloewlw++;
      bxdxhihvtwqgjhczqsu.bvvnvkpzbxfjzdzomix();
   }

   public static void byfceqoildjgtrmqfmy() {
      bhimkdnbsjkhhloewlw++;
      bxdxhihvtwqgjhczqsu.bzhdekovhqvcoaonnqb();
   }

   public static void bkctflqpmnptkckehdv(int var0, int var1, int var2, bjjgvjuycdfylyejgkz.bkctflqpmnptkckehdv var3) {
      class_310 var4 = class_310.method_1551();

      class_1713 var5 = switch (var3) {
         case PICKUP -> class_1713.field_7790;
         case QUICK_MOVE -> class_1713.field_7794;
         case SWAP -> class_1713.field_7791;
      };
      bhzynfeswmfopdvlhuz++;

      try {
         var4.field_1761.method_2906(var0, var1, var2, var5, var4.field_1724);
      } finally {
         bhzynfeswmfopdvlhuz--;
      }
   }

   public static void bkctflqpmnptkckehdv(class_8881 var0, int var1, boolean var2) {
      class_310 var3 = class_310.method_1551();
      if (var3 != null
         && var3.field_1724 != null
         && var3.field_1724.field_7512 == var0
         && var1 >= 0
         && var1 < 9
         && var0.method_34255().method_7960()
         && var0.method_7611(var1).method_7677().method_7960()
         && !var0.method_54462()) {
         bhzynfeswmfopdvlhuz++;

         try {
            var0.method_54458(var1, var2);
            var3.field_1761.method_54634(var1, var0.field_7763, var2);
         } finally {
            bhzynfeswmfopdvlhuz--;
         }
      } else {
         throw new IllegalStateException("Crafter toggles require an empty cursor and slot in the current inactive menu");
      }
   }

   public static class_1269 bkctflqpmnptkckehdv(class_1297 var0, class_3966 var1) {
      class_310 var2 = class_310.method_1551();
      bhzynfeswmfopdvlhuz++;

      class_1269 var4;
      try {
         class_1269 var3 = var2.field_1761.method_2917(var2.field_1724, var0, var1, class_1268.field_5808);
         var4 = var3.method_23665() ? var3 : var2.field_1761.method_2905(var2.field_1724, var0, class_1268.field_5808);
      } finally {
         bhzynfeswmfopdvlhuz--;
      }

      return var4;
   }

   public static class_1269 bjbuqboszjjecjhwvtr(class_3965 var0) {
      class_310 var1 = class_310.method_1551();
      bhzynfeswmfopdvlhuz++;

      class_1269 var2;
      try {
         var2 = var1.field_1761.method_2896(var1.field_1724, class_1268.field_5808, var0);
      } finally {
         bhzynfeswmfopdvlhuz--;
      }

      return var2;
   }

   public static class_1269 bvtghxhpbjalandofex() {
      class_310 var0 = class_310.method_1551();
      bhzynfeswmfopdvlhuz++;

      class_1269 var1;
      try {
         var1 = var0.field_1761.method_2919(var0.field_1724, class_1268.field_5808);
      } finally {
         bhzynfeswmfopdvlhuz--;
      }

      return var1;
   }

   public static void bbjnwdahqhdvwexwyhz() {
      class_310 var0 = class_310.method_1551();
      bhzynfeswmfopdvlhuz++;

      try {
         if (var0.field_1724 != null && var0.field_1761 != null) {
            var0.field_1761.method_2897(var0.field_1724);
         }
      } finally {
         bhzynfeswmfopdvlhuz--;
      }
   }

   public static void boinvkweauyqhdjqlpb() {
      class_310 var0 = class_310.method_1551();
      bhzynfeswmfopdvlhuz++;

      try {
         var0.field_1724.method_7346();
      } finally {
         bhzynfeswmfopdvlhuz--;
      }
   }

   public static enum bkctflqpmnptkckehdv {
      PICKUP,
      QUICK_MOVE,
      SWAP;
   }
}
