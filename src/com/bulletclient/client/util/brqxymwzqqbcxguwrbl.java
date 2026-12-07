package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public record brqxymwzqqbcxguwrbl(String setting, int key, brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv action, String value, double amount) {
   public static final int MAX_BINDINGS = 64;
   public static final int MAX_PER_SETTING = 10;

   public brqxymwzqqbcxguwrbl(String setting, int key, brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv action, String value, double amount) {
      if (setting != null && !setting.isBlank() && setting.length() <= 160 && action != null && key >= 0) {
         if (action == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.SELECT) {
            if (value == null || value.isEmpty() || value.length() > 256 || amount != 0.0) {
               throw new IllegalArgumentException("Invalid selected mode");
            }
         } else if (value != null) {
            throw new IllegalArgumentException("Unexpected mode payload");
         }

         if (action.bommwdpovazjvazlbxa() ? Double.isFinite(amount) && !(amount <= 0.0) : amount == 0.0) {
            this.setting = setting;
            this.key = key;
            this.action = action;
            this.value = value;
            this.amount = amount;
         } else {
            throw new IllegalArgumentException("Invalid setting binding step");
         }
      } else {
         throw new IllegalArgumentException("Invalid setting binding identity");
      }
   }

   public static List<brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv> actions(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var0) {
      if (var0 instanceof com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw) {
         return List.of(brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.TOGGLE, brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.ON, brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.OFF);
      } else if (var0 instanceof com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw) {
         return List.of(
            brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.NEXT, brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.PREVIOUS, brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.SELECT
         );
      } else if (var0 instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq) {
         return List.of(brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.INCREASE, brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.DECREASE);
      } else {
         return var0 instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz
            ? List.of(
               brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.LOWER_UP,
               brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.LOWER_DOWN,
               brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.UPPER_UP,
               brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.UPPER_DOWN
            )
            : List.of();
      }
   }

   public boolean supports(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1) {
      return var1 != null && var1.id().equals(this.setting) && actions(var1).contains(this.action)
         ? this.action != brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.SELECT
            || Arrays.asList(((com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw)var1).bvgkcivcsphmfabycgo()).contains(this.value)
         : false;
   }

   public static com.bulletclient.client.module.setting.bssjifcbliuubueddkh resolve(
      List<com.bulletclient.client.module.setting.bssjifcbliuubueddkh> var0, String var1
   ) {
      com.bulletclient.client.module.setting.bssjifcbliuubueddkh var2 = null;

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var4 : var0) {
         if (var4.id().equals(var1)) {
            if (var2 != null) {
               return null;
            }

            var2 = var4;
         }
      }

      return var2;
   }

   public boolean apply(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1) {
      if (!this.supports(var1)) {
         return false;
      } else {
         JsonElement var2 = var1.brlqdiqbzxptcpxnwgb().deepCopy();
         if (var1 instanceof com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var3) {
            boolean var7 = this.action == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.TOGGLE
               ? !var3.bmwcsftxhkayxvxszyk()
               : this.action == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.ON;
            if (var3.bmwcsftxhkayxvxszyk() != var7) {
               var3.bdyoawrbljahdmcyqqi(var7);
            }
         } else if (var1 instanceof com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var4) {
            String var10 = this.value;
            if (this.action != brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.SELECT) {
               String[] var8 = var4.bvgkcivcsphmfabycgo();
               if (var8.length == 0) {
                  return false;
               }

               int var9 = Arrays.asList(var8).indexOf(var4.bftnhtyrririhlmzfns());
               var10 = var8[Math.floorMod(var9 + (this.action == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.NEXT ? 1 : -1), var8.length)];
            }

            if (!var4.bftnhtyrririhlmzfns().equals(var10)) {
               var4.bxlrbwggitbjmynjyzm(var10);
            }
         } else if (var1 instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var5) {
            double var11 = bounded(
               var5.bhjfvyxsgudcgswdbor(),
               this.action == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.INCREASE ? this.amount : -this.amount,
               var5.bltbyttwngqgzxowjpf(),
               var5.bytteyvhngibwugnnoe(),
               var5.bkrdhceilmpkebderhj(),
               var5.bvfdkggjqddsjbfwtoe(),
               var5.bltbyttwngqgzxowjpf()
            );
            if (Double.compare(var11, var5.bhjfvyxsgudcgswdbor()) != 0) {
               var5.bvgzgwrclrwtmyyzdmz(var11);
            }
         } else if (var1 instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz var6) {
            if (this.action != brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.LOWER_UP && this.action != brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.LOWER_DOWN) {
               double var13 = bounded(
                  var6.bvxiifkhmtbttqinsio(),
                  this.action == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.UPPER_UP ? this.amount : -this.amount,
                  Math.max(var6.bltbyttwngqgzxowjpf(), var6.bssqwvmfvyzmqkwuelc()),
                  var6.bytteyvhngibwugnnoe(),
                  var6.bkrdhceilmpkebderhj(),
                  var6.bvfdkggjqddsjbfwtoe(),
                  var6.bltbyttwngqgzxowjpf()
               );
               if (Double.compare(var13, var6.bvxiifkhmtbttqinsio()) != 0) {
                  var6.btaomodwytqnozbssan(var13);
               }
            } else {
               double var12 = bounded(
                  var6.bssqwvmfvyzmqkwuelc(),
                  this.action == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.LOWER_UP ? this.amount : -this.amount,
                  var6.bltbyttwngqgzxowjpf(),
                  Math.min(var6.bytteyvhngibwugnnoe(), var6.bvxiifkhmtbttqinsio()),
                  var6.bkrdhceilmpkebderhj(),
                  var6.bvfdkggjqddsjbfwtoe(),
                  var6.bltbyttwngqgzxowjpf()
               );
               if (Double.compare(var12, var6.bssqwvmfvyzmqkwuelc()) != 0) {
                  var6.bobwzwehhhdsnmvhjhg(var12);
               }
            }
         }

         return !var2.equals(var1.brlqdiqbzxptcpxnwgb());
      }
   }

   private static double bounded(double var0, double var2, double var4, double var6, boolean var8, double var9, double var11) {
      if (var8) {
         var4 = Math.ceil(var4);
         var6 = Math.floor(var6);
      } else if (var9 > 0.0) {
         var4 = var11 + Math.ceil((var4 - var11) / var9 - 1.0E-9) * var9;
         var6 = var11 + Math.floor((var6 - var11) / var9 + 1.0E-9) * var9;
      }

      return Double.isFinite(var0) && Double.isFinite(var4) && Double.isFinite(var6) && !(var4 > var6) ? Math.max(var4, Math.min(var6, var0 + var2)) : var0;
   }

   public String label() {
      if (this.action == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.SELECT) {
         return "Select: " + this.value;
      } else {
         return this.action.bommwdpovazjvazlbxa() ? this.action.label() + " (" + this.amount + ")" : this.action.label();
      }
   }

   public static List<brqxymwzqqbcxguwrbl> normalize(List<brqxymwzqqbcxguwrbl> var0) {
      if (var0 != null && var0.size() <= 64) {
         HashMap var1 = new HashMap();
         HashSet var2 = new HashSet();

         for (brqxymwzqqbcxguwrbl var4 : var0) {
            Objects.requireNonNull(var4);
            if (!var2.add(var4) || (Integer)var1.merge(var4.setting, 1, Integer::sum) > 10) {
               throw new IllegalArgumentException("Duplicate or excessive setting bindings");
            }
         }

         return List.copyOf(var0);
      } else {
         throw new IllegalArgumentException("Too many setting bindings");
      }
   }

   public static enum bkctflqpmnptkckehdv {
      TOGGLE("toggle", "Toggle option"),
      ON("on", "Enable option"),
      OFF("off", "Disable option"),
      NEXT("next", "Next mode"),
      PREVIOUS("previous", "Previous mode"),
      SELECT("select", "Select mode"),
      INCREASE("increase", "Increase value"),
      DECREASE("decrease", "Decrease value"),
      LOWER_UP("lower_up", "Increase lower limit"),
      LOWER_DOWN("lower_down", "Decrease lower limit"),
      UPPER_UP("upper_up", "Increase upper limit"),
      UPPER_DOWN("upper_down", "Decrease upper limit");

      private final String id;
      private final String label;

      private bkctflqpmnptkckehdv(String var3, String var4) {
         this.id = var3;
         this.label = var4;
      }

      public String label() {
         return this.label;
      }

      public String id() {
         return this.id;
      }

      public static brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv bkrdhceilmpkebderhj(String var0) {
         return (brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv)Arrays.stream(values())
            .filter(var1 -> var1.id().equals(var0))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Unknown setting binding action"));
      }

      public boolean bommwdpovazjvazlbxa() {
         return this.ordinal() >= INCREASE.ordinal();
      }
   }
}
