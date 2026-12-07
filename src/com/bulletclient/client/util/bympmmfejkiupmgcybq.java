package com.bulletclient.client.util;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1893;
import net.minecraft.class_2371;
import net.minecraft.class_2480;
import net.minecraft.class_3489;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9288;
import net.minecraft.class_9304;
import net.minecraft.class_9334;

public final class bympmmfejkiupmgcybq {
   private bympmmfejkiupmgcybq() {
   }

   public static bympmmfejkiupmgcybq.bkctflqpmnptkckehdv bsnsgoscledcgljnroo(class_746 var0) {
      return bkctflqpmnptkckehdv(var0, true);
   }

   public static bympmmfejkiupmgcybq.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_746 var0, boolean var1) {
      if (var0 == null) {
         return bympmmfejkiupmgcybq.bkctflqpmnptkckehdv.empty();
      } else {
         HashMap var2 = new HashMap();
         HashMap var3 = new HashMap();
         int var4 = 0;
         int var5 = 0;
         boolean var6 = false;

         for (int var7 = 0; var7 < 36; var7++) {
            class_1799 var8 = var0.method_31548().method_5438(var7);
            if (var8.method_7960()) {
               if (var7 < 9) {
                  var4++;
               } else {
                  var5++;
               }
            } else {
               if (bqyxddazzmwxujpdztu(var8)) {
                  bttayomqqdisfawluxa.bkctflqpmnptkckehdv(var2, bmsiagvvqmtpsklemjm.bkqwgsrictoqtiazwbn(var8), var8.method_7947());
               }

               if (var8.method_31573(class_3489.field_42614)) {
                  class_9304 var9 = (class_9304)var8.method_58695(class_9334.field_49633, class_9304.field_49385);

                  for (class_6880 var11 : var9.method_57534()) {
                     if (var11.method_40225(class_1893.field_9099) && var9.method_57536(var11) > 0) {
                        var6 = true;
                     }
                  }
               }

               if (var1 && var8.method_7909() instanceof class_1747 var13 && var13.method_7711() instanceof class_2480) {
                  class_2371 var15 = class_2371.method_10213(27, class_1799.field_8037);
                  ((class_9288)var8.method_58695(class_9334.field_49622, class_9288.field_49334)).method_57492(var15);

                  for (class_1799 var12 : var15) {
                     if (bqyxddazzmwxujpdztu(var12)) {
                        bttayomqqdisfawluxa.bkctflqpmnptkckehdv(var3, bmsiagvvqmtpsklemjm.bkqwgsrictoqtiazwbn(var12), var12.method_7947());
                     }
                  }
               }
            }
         }

         return new bympmmfejkiupmgcybq.bkctflqpmnptkckehdv(var2, var3, var4, var5, var6);
      }
   }

   private static boolean bqyxddazzmwxujpdztu(class_1799 var0) {
      return !var0.method_7960() && class_1799.method_31577(var0, new class_1799(var0.method_7909()));
   }

   public record bkctflqpmnptkckehdv(Map<String, Integer> inventory, Map<String, Integer> packed, int freeHotbar, int freeInventory, boolean silkTouch) {
      public bkctflqpmnptkckehdv(Map<String, Integer> inventory, Map<String, Integer> packed, int freeHotbar, int freeInventory, boolean silkTouch) {
         inventory = Map.copyOf(inventory);
         packed = Map.copyOf(packed);
         this.inventory = inventory;
         this.packed = packed;
         this.freeHotbar = freeHotbar;
         this.freeInventory = freeInventory;
         this.silkTouch = silkTouch;
      }

      public static bympmmfejkiupmgcybq.bkctflqpmnptkckehdv empty() {
         return new bympmmfejkiupmgcybq.bkctflqpmnptkckehdv(Map.of(), Map.of(), 0, 0, false);
      }

      public int supports() {
         return (Integer)this.inventory.getOrDefault("minecraft:cobblestone", 0)
            + (Integer)this.inventory.getOrDefault("minecraft:stone", 0)
            + (Integer)this.inventory.getOrDefault("minecraft:dirt", 0);
      }

      public boolean toolsReady() {
         return this.silkTouch && this.freeHotbar >= 1 && this.freeInventory >= 2 && this.supports() > 0;
      }
   }
}
