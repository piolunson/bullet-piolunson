package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.util.bfztmnecqncltoyqths;
import java.util.ArrayList;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5481;

public final class bhxqotgssmnhsolyerz extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bhxqotgssmnhsolyerz blgccwfmlmzucuwawwr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bivzhstbgttjlanvxur = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hide Coordinates", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blvgntzaaftlsotywbt = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hide Server Addresses", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blsctnxgtgrxbwaxnhw = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hide Account Identifiers", true)
   );
   private volatile bfztmnecqncltoyqths.bkctflqpmnptkckehdv bkrxnxeykonqjkdhynr;

   public bhxqotgssmnhsolyerz() {
      super(
         "Opsec",
         "Redacts coordinates, server addresses and account identifiers in native text rendering",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      blgccwfmlmzucuwawwr = this;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bninkzytfmsfyzysjpa();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bninkzytfmsfyzysjpa();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bkrxnxeykonqjkdhynr = null;
   }

   public static void btewvctgzwuxdhjclwb() {
      if (blgccwfmlmzucuwawwr != null) {
         blgccwfmlmzucuwawwr.bkrxnxeykonqjkdhynr = null;
      }
   }

   private void bninkzytfmsfyzysjpa() {
      ArrayList var1 = new ArrayList();
      if (this.bxlmatrogqhhngijwkl.method_1548() != null) {
         var1.add(this.bxlmatrogqhhngijwkl.method_1548().method_1676());
         if (this.bxlmatrogqhhngijwkl.method_1548().method_44717() != null) {
            var1.add(this.bxlmatrogqhhngijwkl.method_1548().method_44717().toString());
            var1.add(this.bxlmatrogqhhngijwkl.method_1548().method_44717().toString().replace("-", ""));
         }
      }

      if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
         var1.add(this.bxlmatrogqhhngijwkl.field_1724.method_7334().name());
      }

      ArrayList var2 = new ArrayList();
      if (this.bxlmatrogqhhngijwkl.method_1558() != null) {
         var2.add(this.bxlmatrogqhhngijwkl.method_1558().field_3761);
      }

      this.bkrxnxeykonqjkdhynr = new bfztmnecqncltoyqths.bkctflqpmnptkckehdv(
         this.bivzhstbgttjlanvxur.bmwcsftxhkayxvxszyk(),
         this.blvgntzaaftlsotywbt.bmwcsftxhkayxvxszyk(),
         this.blsctnxgtgrxbwaxnhw.bmwcsftxhkayxvxszyk(),
         var1,
         var2
      );
   }

   public static String bwneuuknicpsalbtyhj(String var0) {
      bhxqotgssmnhsolyerz var1 = blgccwfmlmzucuwawwr;
      return var1 != null && var1.blnkycjhotsdbmeggss() ? bfztmnecqncltoyqths.bkctflqpmnptkckehdv(var0, var1.bkrxnxeykonqjkdhynr) : var0;
   }

   public static class_2561 bhchzcpptyvoksmewkr(class_2561 var0) {
      if (var0 == null) {
         return null;
      } else {
         String var1 = var0.getString();
         String var2 = bwneuuknicpsalbtyhj(var1);
         return (class_2561)(var1.equals(var2) ? var0 : class_2561.method_43470(var2));
      }
   }

   public static class_5481 bkctflqpmnptkckehdv(class_5481 var0) {
      bhxqotgssmnhsolyerz var1 = blgccwfmlmzucuwawwr;
      if (var0 == null || var1 == null || !var1.blnkycjhotsdbmeggss() || var1.bkrxnxeykonqjkdhynr == null) {
         return var0;
      } else if (!var1.bkrxnxeykonqjkdhynr.coordinates() && !var1.bkrxnxeykonqjkdhynr.addresses() && !var1.bkrxnxeykonqjkdhynr.accounts()) {
         return var0;
      } else {
         StringBuilder var2 = new StringBuilder();
         var0.accept((var1x, var2x, var3x) -> {
            if (var2.length() >= 8192) {
               return false;
            } else {
               var2.appendCodePoint(var3x);
               return true;
            }
         });
         String var3 = var2.toString();
         String var4 = bwneuuknicpsalbtyhj(var3);
         if (var2.length() >= 8192) {
            var4 = "[hidden long text]";
         }

         return var3.equals(var4) ? var0 : class_5481.method_30747(var4, class_2583.field_24360);
      }
   }
}
