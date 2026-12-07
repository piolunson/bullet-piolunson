package com.bulletclient.client.compat.anubis.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2338;
import net.minecraft.class_238;

@Environment(EnvType.CLIENT)
public final class bgwhwihbukxgcmfkmlw {
   private static final double bgeeqoxxjfvvcrwzxyq = 0.5;
   private static final float bvzypihpbqgulrvrqbe = 0.1F;
   private static final float bipurzrunktzutcncxy = 2.0F;

   private bgwhwihbukxgcmfkmlw() {
   }

   public static class_238 bkctflqpmnptkckehdv(class_2338 var0, float var1) {
      float var2 = Math.max(0.1F, Math.min(2.0F, var1));
      double var3 = var2 * 0.5;
      double var5 = var0.method_10263() + 0.5;
      double var7 = var0.method_10264() + 0.5;
      double var9 = var0.method_10260() + 0.5;
      return new class_238(var5 - var3, var7 - var3, var9 - var3, var5 + var3, var7 + var3, var9 + var3);
   }
}
