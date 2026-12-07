package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;

public final class bytimnvlaavncqdpmdv {
   private static final List<String> bgqfikjwsnkqnaghxql = List.of(
      "wooden_sword",
      "wooden_pickaxe",
      "wooden_axe",
      "wooden_shovel",
      "wooden_hoe",
      "wooden_spear",
      "stone_sword",
      "stone_pickaxe",
      "stone_axe",
      "stone_shovel",
      "stone_hoe",
      "stone_spear",
      "wheat_seeds",
      "beetroot_seeds",
      "melon_seeds",
      "pumpkin_seeds",
      "rotten_flesh",
      "spider_eye",
      "poisonous_potato"
   );

   private bytimnvlaavncqdpmdv() {
   }

   public static List<String> bhscxcnhuckuqvrxczf() {
      return bgqfikjwsnkqnaghxql;
   }

   public static String[] btruvfewodgiwgnkxeh() {
      ArrayList var0 = new ArrayList(bgqfikjwsnkqnaghxql);
      var0.add("stone");
      return (String[])var0.toArray(String[]::new);
   }

   public static bytimnvlaavncqdpmdv.benumylyzzmtucdkghr bkctflqpmnptkckehdv(boolean var0, boolean var1, boolean var2, boolean var3, int var4, boolean var5) {
      if (var0) {
         return bytimnvlaavncqdpmdv.benumylyzzmtucdkghr.EMPTY;
      } else if (!var1) {
         return bytimnvlaavncqdpmdv.benumylyzzmtucdkghr.NOT_LISTED;
      } else {
         return !var5 || !var2 && !var3 && var4 <= 0 ? bytimnvlaavncqdpmdv.benumylyzzmtucdkghr.DROP : bytimnvlaavncqdpmdv.benumylyzzmtucdkghr.PROTECTED;
      }
   }

   public static enum benumylyzzmtucdkghr {
      EMPTY,
      NOT_LISTED,
      PROTECTED,
      DROP;
   }

   public static final class bfxqezogxjgsojjjzvw {
      private int brpjnrofwqfuggpygek;
      private int bujmzikqmdjvkliiztq;
      private int bvjpiblaxaxokdtsglm;
      private int bcekuwfhhomdjqzvikb;
      private int selected;
      private int bdmkclmtcoqtvubhjzg;
      private int bzabuwncmravdsrrkjp;
      private int bcmaoqwcneetvuyfcnu;

      public void bkctflqpmnptkckehdv(bytimnvlaavncqdpmdv.benumylyzzmtucdkghr var1, bytimnvlaavncqdpmdv.bkctflqpmnptkckehdv var2) {
         if (var1 != bytimnvlaavncqdpmdv.benumylyzzmtucdkghr.EMPTY) {
            if (var1 == bytimnvlaavncqdpmdv.benumylyzzmtucdkghr.NOT_LISTED) {
               this.brpjnrofwqfuggpygek++;
            } else {
               this.bujmzikqmdjvkliiztq++;
               if (var1 == bytimnvlaavncqdpmdv.benumylyzzmtucdkghr.PROTECTED) {
                  this.bvjpiblaxaxokdtsglm++;
               }

               switch (var2) {
                  case HOTBAR:
                     this.bcekuwfhhomdjqzvikb++;
                     break;
                  case SELECTED:
                     this.selected++;
                     break;
                  case EQUIPPED:
                     this.bdmkclmtcoqtvubhjzg++;
                     break;
                  case UNAVAILABLE:
                     this.bzabuwncmravdsrrkjp++;
               }

               if (var1 == bytimnvlaavncqdpmdv.benumylyzzmtucdkghr.DROP && var2 == bytimnvlaavncqdpmdv.bkctflqpmnptkckehdv.NONE) {
                  this.bcmaoqwcneetvuyfcnu++;
               }
            }
         }
      }

      public int bzxchjszyjvfeujnfpk() {
         return this.bujmzikqmdjvkliiztq;
      }

      public int bsqhuzyfopczerqmpuy() {
         return this.bcmaoqwcneetvuyfcnu;
      }

      public String bjkmskpllaomkbxbxin(int var1) {
         if (this.bujmzikqmdjvkliiztq == 0) {
            return this.brpjnrofwqfuggpygek == 0
               ? "No drops: the player inventory is empty"
               : "No drops: inventory item types are not on Items to Drop (" + var1 + " selected types); add the item types you want to discard";
         } else {
            ArrayList var2 = new ArrayList();
            if (this.bcekuwfhhomdjqzvikb > 0) {
               var2.add("hotbar " + this.bcekuwfhhomdjqzvikb + " (Include Hotbar is off)");
            }

            if (this.selected > 0) {
               var2.add("held slot " + this.selected + " (Preserve Selected is on)");
            }

            if (this.bvjpiblaxaxokdtsglm > 0) {
               var2.add("special stacks " + this.bvjpiblaxaxokdtsglm + " (Protect Special Items is on)");
            }

            if (this.bdmkclmtcoqtvubhjzg > 0) {
               var2.add("equipped armor/offhand " + this.bdmkclmtcoqtvubhjzg + " (always kept)");
            }

            if (this.bzabuwncmravdsrrkjp > 0) {
               var2.add("unavailable slots " + this.bzabuwncmravdsrrkjp);
            }

            return "No drops: " + this.bujmzikqmdjvkliiztq + " selected stack(s) blocked; " + String.join("; ", var2);
         }
      }
   }

   public static enum bkctflqpmnptkckehdv {
      NONE,
      HOTBAR,
      SELECTED,
      EQUIPPED,
      UNAVAILABLE;
   }
}
