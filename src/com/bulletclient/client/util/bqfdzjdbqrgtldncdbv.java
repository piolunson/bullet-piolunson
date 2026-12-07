package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2480;
import net.minecraft.class_2680;

public final class bqfdzjdbqrgtldncdbv {
   private final Map<bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv, Integer> baegifqjznnwmyfxgve = new HashMap();
   private final Map<String, Integer> bmxaqifnpzznliqqmrp = new HashMap();
   private final Map<Long, bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw> bhzzofhkidxefssxsoz = new HashMap();
   private bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv bounds;
   private boolean bobjrwvbqmdjdkrrhhx;
   private boolean belrspmaosuzkgqslti = true;

   public static bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw bzujzkwqutjsgvveokp(class_2680 var0) {
      if (var0 == null) {
         return null;
      } else if (var0.method_27852(class_2246.field_10312)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.HOPPER, "Hoppers");
      } else if (var0.method_26204() instanceof class_2480) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.SHULKER, "Shulker boxes");
      } else if (var0.method_27852(class_2246.field_10034) || var0.method_27852(class_2246.field_10380)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.CHEST, "Chests");
      } else if (var0.method_27852(class_2246.field_16328)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.BARREL, "Barrels");
      } else if (var0.method_27852(class_2246.field_10029)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.FARM, "Cactus farm blocks");
      } else if (var0.method_27852(class_2246.field_10424)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.FARM, "Sugar cane farm blocks");
      } else if (var0.method_27852(class_2246.field_10211)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.FARM, "Bamboo farm blocks");
      } else if (var0.method_27852(class_2246.field_10293)
         || var0.method_27852(class_2246.field_10609)
         || var0.method_27852(class_2246.field_10247)
         || var0.method_27852(class_2246.field_10341)
         || var0.method_27852(class_2246.field_9974)
         || var0.method_27852(class_2246.field_10302)
         || var0.method_27852(class_2246.field_46287)
         || var0.method_27852(class_2246.field_46285)
         || var0.method_27852(class_2246.field_46286)
         || var0.method_27852(class_2246.field_46284)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.CROP, "Crop farm blocks");
      } else if (var0.method_27852(class_2246.field_10282) || var0.method_27852(class_2246.field_46797)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.AUTOMATION, "Automation blocks");
      } else if (var0.method_27852(class_2246.field_10560)
         || var0.method_27852(class_2246.field_10615)
         || var0.method_27852(class_2246.field_10091)
         || var0.method_27852(class_2246.field_10450)
         || var0.method_27852(class_2246.field_10377)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.AUTOMATION, "Redstone parts");
      } else if (var0.method_27852(class_2246.field_10443)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.UTILITY, "Ender chests");
      } else if (var0.method_27852(class_2246.field_10327)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.UTILITY, "Beacons");
      } else if (var0.method_27852(class_2246.field_10485)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.UTILITY, "Enchanting tables");
      } else if (var0.method_27852(class_2246.field_23152)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.UTILITY, "Respawn anchors");
      } else if (var0.method_27852(class_2246.field_10535) || var0.method_27852(class_2246.field_10105) || var0.method_27852(class_2246.field_10414)) {
         return new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.UTILITY, "Anvils");
      } else {
         return !var0.method_27852(class_2246.field_10260) && !var0.method_27852(class_2246.field_47336) && !var0.method_27852(class_2246.field_48851)
            ? null
            : new bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.NATURAL_LOOT, "Natural loot structure");
      }
   }

   public void bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw var1, int var2, int var3, int var4) {
      if (var1 != null) {
         if (var1.kind == bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.NATURAL_LOOT) {
            this.bobjrwvbqmdjdkrrhhx = true;
         } else {
            long var5 = class_2338.method_10064(var2, var3, var4);
            if (this.bhzzofhkidxefssxsoz.putIfAbsent(var5, var1) == null) {
               this.baegifqjznnwmyfxgve.merge(var1.kind, 1, Integer::sum);
               this.bmxaqifnpzznliqqmrp.merge(var1.label, 1, Integer::sum);
               this.bounds = this.bounds == null
                  ? new bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv(var2, var3, var4, var2 + 1, var3 + 1, var4 + 1)
                  : new bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv(
                     Math.min(this.bounds.minX(), var2),
                     Math.min(this.bounds.minY(), var3),
                     Math.min(this.bounds.minZ(), var4),
                     Math.max(this.bounds.maxX(), var2 + 1),
                     Math.max(this.bounds.maxY(), var3 + 1),
                     Math.max(this.bounds.maxZ(), var4 + 1)
                  );
            }
         }
      }
   }

   public void bhchzcpptyvoksmewkr(boolean var1, boolean var2) {
      this.belrspmaosuzkgqslti &= var1;
      this.bobjrwvbqmdjdkrrhhx |= var2;
   }

   public bqfdzjdbqrgtldncdbv bjfcyobjrxsgxxdwxfu() {
      bqfdzjdbqrgtldncdbv var1 = new bqfdzjdbqrgtldncdbv();
      var1.bkctflqpmnptkckehdv(this);
      return var1;
   }

   public void bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv var1) {
      if (var1 != null) {
         this.bhchzcpptyvoksmewkr(var1.belrspmaosuzkgqslti, var1.bobjrwvbqmdjdkrrhhx);
         var1.bhzzofhkidxefssxsoz.forEach((var1x, var2) -> {
            class_2338 var3 = class_2338.method_10092(var1x);
            this.bkctflqpmnptkckehdv(var2, var3.method_10263(), var3.method_10264(), var3.method_10260());
         });
      }
   }

   private int bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv var1) {
      return (Integer)this.baegifqjznnwmyfxgve.getOrDefault(var1, 0);
   }

   public bqfdzjdbqrgtldncdbv.benumylyzzmtucdkghr bkctflqpmnptkckehdv(int var1, bcrjzecsrhrdfmjliwi.benumylyzzmtucdkghr var2, boolean var3) {
      ArrayList var4 = new ArrayList();
      this.bhzzofhkidxefssxsoz.forEach((var1x, var2x) -> {
         bcrjzecsrhrdfmjliwi.bfxqezogxjgsojjjzvw var3x = benumylyzzmtucdkghr(var2x.kind);
         if (var3x != null) {
            class_2338 var4x = class_2338.method_10092(var1x);
            var4.add(new bcrjzecsrhrdfmjliwi.bkctflqpmnptkckehdv(var1x, var4x.method_10263(), var4x.method_10264(), var4x.method_10260(), var3x));
         }
      });
      Set var5 = bcrjzecsrhrdfmjliwi.bkctflqpmnptkckehdv(var4, var2, var1);
      bqfdzjdbqrgtldncdbv var6 = new bqfdzjdbqrgtldncdbv();
      var6.bhchzcpptyvoksmewkr(!var3 || this.belrspmaosuzkgqslti, var3 && this.bobjrwvbqmdjdkrrhhx);
      this.bhzzofhkidxefssxsoz.forEach((var2x, var3x) -> {
         if (benumylyzzmtucdkghr(var3x.kind) == null || var5.contains(var2x)) {
            class_2338 var4x = class_2338.method_10092(var2x);
            var6.bkctflqpmnptkckehdv(var3x, var4x.method_10263(), var4x.method_10264(), var4x.method_10260());
         }
      });
      bqfdzjdbqrgtldncdbv.benumylyzzmtucdkghr var7 = var6.bwfofvpjxbqqmpugjvy(var1);
      boolean var8 = !var3 || this.belrspmaosuzkgqslti && !this.bobjrwvbqmdjdkrrhhx;
      return var2.minimum() > 0 && var5.size() >= var2.minimum() && var8
         ? new bqfdzjdbqrgtldncdbv.benumylyzzmtucdkghr(
            var6.bounds, Math.max(var7.points(), 24 + Math.min(24, var5.size() * 3)), Map.copyOf(var6.bmxaqifnpzznliqqmrp)
         )
         : var7;
   }

   private static bcrjzecsrhrdfmjliwi.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv var0) {
      return switch (var0) {
         case SHULKER -> bcrjzecsrhrdfmjliwi.bfxqezogxjgsojjjzvw.SHULKER;
         case CHEST -> bcrjzecsrhrdfmjliwi.bfxqezogxjgsojjjzvw.CHEST;
         case BARREL -> bcrjzecsrhrdfmjliwi.bfxqezogxjgsojjjzvw.BARREL;
         default -> null;
      };
   }

   public bqfdzjdbqrgtldncdbv.benumylyzzmtucdkghr bwfofvpjxbqqmpugjvy(int var1) {
      int var2 = this.bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.HOPPER);
      int var3 = this.bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.SHULKER);
      int var4 = this.bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.UTILITY);
      int var5 = this.bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.CHEST)
         + this.bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.BARREL);
      int var6 = this.bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.FARM)
         + this.bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.CROP);
      int var7 = this.bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.AUTOMATION);
      boolean var8 = var2 > 0 || var3 > 0 || var4 > 0;
      int var9 = var1 <= 2 ? 6 : (var1 == 3 ? 3 : 2);
      boolean var10 = var6 >= var9
         && (var8 || !this.bobjrwvbqmdjdkrrhhx && (this.bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.FARM) >= var9 || var7 >= 2));
      boolean var11 = var5 >= (var1 <= 2 ? 5 : 3) && !this.bobjrwvbqmdjdkrrhhx && this.belrspmaosuzkgqslti;
      boolean var12 = var5 > 0 && (var6 >= 2 || var7 >= 2) && !this.bobjrwvbqmdjdkrrhhx && this.belrspmaosuzkgqslti;
      if (!var8 && !var10 && !var11 && !var12) {
         return bqfdzjdbqrgtldncdbv.benumylyzzmtucdkghr.EMPTY;
      } else {
         int var13 = Math.min(
            100,
            Math.min(48, var2 * 24)
               + Math.min(60, var3 * 40)
               + Math.min(36, var4 * 20)
               + (this.bobjrwvbqmdjdkrrhhx && !var8 ? 0 : Math.min(24, var5 * 8))
               + (var10 ? Math.min(36, 18 + var6 * 2) : 0)
               + Math.min(18, var7 * 3)
         );
         return new bqfdzjdbqrgtldncdbv.benumylyzzmtucdkghr(this.bounds, var13, Map.copyOf(this.bmxaqifnpzznliqqmrp));
      }
   }

   public record benumylyzzmtucdkghr(bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv bounds, int points, Map<String, Integer> reasons) {
      public static final bqfdzjdbqrgtldncdbv.benumylyzzmtucdkghr EMPTY = new bqfdzjdbqrgtldncdbv.benumylyzzmtucdkghr(null, 0, Map.of());
   }

   public record bfxqezogxjgsojjjzvw(bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv kind, String label) {
   }

   public static enum bkctflqpmnptkckehdv {
      HOPPER,
      SHULKER,
      CHEST,
      BARREL,
      UTILITY,
      FARM,
      CROP,
      AUTOMATION,
      NATURAL_LOOT;
   }
}
