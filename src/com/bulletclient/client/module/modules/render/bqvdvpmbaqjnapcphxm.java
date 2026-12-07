package com.bulletclient.client.module.modules.render;

public final class bqvdvpmbaqjnapcphxm extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bqvdvpmbaqjnapcphxm bosmqvumjjhymvmrhwa;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btvscvqikwshjbgekcd = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Reduction", 100.0, 0.0, 100.0, true, 1.0)
   );

   public bqvdvpmbaqjnapcphxm() {
      super(
         "NoHurtCam",
         "Damage tilt reduction: 0% vanilla, 100% removed; preserves death tilt and view bobbing",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bosmqvumjjhymvmrhwa = this;
   }

   public static float bhvdvppnlbjgaonttre(float var0) {
      bqvdvpmbaqjnapcphxm var1 = bosmqvumjjhymvmrhwa;
      if (var1 != null && var1.blnkycjhotsdbmeggss()) {
         double var2 = var1.btvscvqikwshjbgekcd.bhjfvyxsgudcgswdbor();
         return !Double.isFinite(var2) ? var0 : var0 * (float)(1.0 - Math.max(0.0, Math.min(100.0, var2)) / 100.0);
      } else {
         return var0;
      }
   }
}
