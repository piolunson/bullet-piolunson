package com.bulletclient.client.util;

public final class buildzptucejjuytrjl {
   public static final int bgmoxznjyriwsgexnkr = 4;
   public static final int bsqftixeeaeermgakfn = 2;
   public static final double buhtirrdqgfhocqdotm = 0.3;
   public static final double bzyguystnbpyvqduqpp = 0.0172275;

   private buildzptucejjuytrjl() {
   }

   public static int bkctflqpmnptkckehdv(int var0, int var1, boolean var2, boolean var3) {
      int var4 = Math.max(0, var1);
      int var5 = Math.max(1 + var4, Math.max(1, var0 + (var2 ? 0 : 1)));
      int var6 = Math.max(1 + var4, var3 ? 1 : 2);
      return var5 + var6;
   }

   public static boolean bkctflqpmnptkckehdv(bxxahpbipmllcftmlok.benumylyzzmtucdkghr var0, bxxahpbipmllcftmlok.benumylyzzmtucdkghr var1) {
      return var1 == null || var0.chargeTicks() + var0.hitTick() < var1.chargeTicks() + var1.hitTick();
   }

   public static int benumylyzzmtucdkghr(boolean var0, int var1) {
      return var0 ? 0 : 1 + Math.max(0, var1);
   }

   public static boolean benumylyzzmtucdkghr(double var0, int var2) {
      return Double.isFinite(var0) && var2 >= 0 && var0 - 1.0 >= var2;
   }

   public static int bdlydnnwswcginrljsp(int var0, int var1) {
      return Math.max(Math.max(0, var0), Math.max(0, var1));
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, double var1, double var3, double var5) {
      return var0 || Double.isFinite(var1) && var1 <= var3 && var1 < var5 - 1.0;
   }

   public static boolean benumylyzzmtucdkghr(boolean var0, boolean var1, boolean var2, boolean var3) {
      return !var0 || var1 || var3 && !var2;
   }
}
