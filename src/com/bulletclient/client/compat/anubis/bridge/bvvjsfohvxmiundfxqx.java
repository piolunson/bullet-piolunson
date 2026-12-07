package com.bulletclient.client.compat.anubis.bridge;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_310;
import net.minecraft.class_4604;

public final class bvvjsfohvxmiundfxqx {
   private static Object bupjcdexpmkvgzzrtxp;
   private static class_4604 bxncoqjatpdqxpxgouc;

   private bvvjsfohvxmiundfxqx() {
   }

   public static float bdyoawrbljahdmcyqqi() {
      return class_310.method_1551().method_61966().method_60637(false);
   }

   public static void bkctflqpmnptkckehdv(Object var0, class_4604 var1) {
      bupjcdexpmkvgzzrtxp = var0;
      bxncoqjatpdqxpxgouc = var1;
   }

   public static class_4604 bsxubcxqdnuuobulofm(Object var0) {
      WorldRenderContext var1 = (WorldRenderContext)var0;
      return var1.worldRenderer() == bupjcdexpmkvgzzrtxp ? bxncoqjatpdqxpxgouc : null;
   }

   public static void btewvctgzwuxdhjclwb() {
      bupjcdexpmkvgzzrtxp = null;
      bxncoqjatpdqxpxgouc = null;
   }
}
