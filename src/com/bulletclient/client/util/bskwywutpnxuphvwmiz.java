package com.bulletclient.client.util;

public final class bskwywutpnxuphvwmiz {
   private bskwywutpnxuphvwmiz() {
   }

   public static bskwywutpnxuphvwmiz.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      Object var0, Object var1, Object var2, boolean var3, float var4, float var5, bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var6
   ) {
      if (var0 == null || var1 == null || var2 == null) {
         return null;
      } else if (var3) {
         return bszckwcugsbsuzhekpq(var4, var5) ? new bskwywutpnxuphvwmiz.bkctflqpmnptkckehdv(var4, var5) : null;
      } else {
         return var6 != null
               && var6.player() == var0
               && var6.level() == var1
               && var6.connection() == var2
               && Double.isFinite(var6.x())
               && Double.isFinite(var6.y())
               && Double.isFinite(var6.z())
               && Double.isFinite(var6.eyeHeight())
               && bszckwcugsbsuzhekpq(var6.yaw(), var6.pitch())
            ? new bskwywutpnxuphvwmiz.bkctflqpmnptkckehdv(var6.yaw(), var6.pitch())
            : null;
      }
   }

   private static boolean bszckwcugsbsuzhekpq(float var0, float var1) {
      return Float.isFinite(var0) && Float.isFinite(var1) && var1 >= -90.0F && var1 <= 90.0F;
   }

   public record bkctflqpmnptkckehdv(float yaw, float pitch) {
   }
}
