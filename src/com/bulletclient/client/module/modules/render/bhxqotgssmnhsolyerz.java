package com.bulletclient.client.module.modules.render;

public class bhxqotgssmnhsolyerz extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bhxqotgssmnhsolyerz bimhpehqegxiwsxunyh;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bkpcqlqnehwtcjxnwsk = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Gamma", "Gamma", "Night Vision")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxiyqqrxyfhkjjrwxoa = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Strength", 15.0, 1.0, 30.0, false, 0.5),
      () -> this.bkpcqlqnehwtcjxnwsk.bzasaihdbjxonxhsoky("Gamma")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhebvbucvwcnkckcmgy = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Anti Darkness", true)
   );
   private int byuopdphbpnyadchnsi;

   public bhxqotgssmnhsolyerz() {
      super(
         "FullBright",
         "Full brightness without touching the world",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bimhpehqegxiwsxunyh = this;
   }

   public static boolean bxxahpbipmllcftmlok(boolean var0) {
      bhxqotgssmnhsolyerz var1 = bimhpehqegxiwsxunyh;
      if (var1 == null) {
         return var0;
      } else if (!var1.blnkycjhotsdbmeggss()) {
         if (var1.byuopdphbpnyadchnsi > 0) {
            var1.byuopdphbpnyadchnsi--;
            return true;
         } else {
            return var0;
         }
      } else {
         var1.byuopdphbpnyadchnsi = 2;
         return true;
      }
   }

   public static float bmxhdmsyyewusypwexs(float var0) {
      bhxqotgssmnhsolyerz var1 = bimhpehqegxiwsxunyh;
      return var1 != null && var1.blnkycjhotsdbmeggss() && var1.bkpcqlqnehwtcjxnwsk.bzasaihdbjxonxhsoky("Gamma")
         ? (float)var1.bxiyqqrxyfhkjjrwxoa.bhjfvyxsgudcgswdbor()
         : var0;
   }

   public static float bprnrggxkjavxdbroxw(float var0) {
      bhxqotgssmnhsolyerz var1 = bimhpehqegxiwsxunyh;
      return var1 != null && var1.blnkycjhotsdbmeggss() && var1.bkpcqlqnehwtcjxnwsk.bzasaihdbjxonxhsoky("Night Vision") ? 1.0F : var0;
   }

   public static float bdmvtagzavpyabgrtov(float var0) {
      bhxqotgssmnhsolyerz var1 = bimhpehqegxiwsxunyh;
      return var1 != null && var1.blnkycjhotsdbmeggss() && var1.bhebvbucvwcnkckcmgy.bmwcsftxhkayxvxszyk() ? 0.0F : var0;
   }
}
