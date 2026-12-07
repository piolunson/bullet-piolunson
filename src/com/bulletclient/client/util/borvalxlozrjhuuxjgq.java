package com.bulletclient.client.util;

public final class borvalxlozrjhuuxjgq {
   private borvalxlozrjhuuxjgq() {
   }

   public static boolean bvgzgwrclrwtmyyzdmz(boolean var0, boolean var1) {
      return var0 || var1;
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, double var1, double var3, double var5, double var7) {
      return Double.isFinite(var1) && Double.isFinite(var3) && (var0 || bqyxddazzmwxujpdztu.bhchzcpptyvoksmewkr(var1, var3, var5, var7));
   }

   public static boolean bkctflqpmnptkckehdv(borvalxlozrjhuuxjgq.bkctflqpmnptkckehdv var0) {
      return var0 != null && var0.coordinatorReady() && var0.ownerAllowed() && var0.allowedMaceAvailable() && var0.selectionAvailable();
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, boolean var1, int var2, boolean var3, int var4, boolean var5, int var6) {
      return var0 || var1 && var2 > 0 || var3 && var4 > 0 || var5 && var6 > 0;
   }

   public static boolean benumylyzzmtucdkghr(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, false);
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return !var1 && !var2 && !var3 && (!var0 || var4 || var5);
   }

   public record bkctflqpmnptkckehdv(boolean coordinatorReady, boolean ownerAllowed, boolean allowedMaceAvailable, boolean selectionAvailable) {
   }
}
