package com.bulletclient.client.ui;

public final class bwhkeubfxxvlrrnioru {
   public static final int baucotdpfuxmujvdxjd = 18;
   public static final int bokdqhzsgzrpcgrfiyv = 12;
   public static final int bvxvasqzpsehkeegxkb = 30;
   public static final int bqdniwblomqkwlxkmti = 20;
   public static final int biaierijqzevuuqawit = 420;

   public static bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw var0, int var1, int var2, int var3) {
      var1 = Math.max(348, var1);

      return switch (var0) {
         case CARDS -> new bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv(var1, var2, var3);
         case COMPACT -> new bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv(Math.max(420, Math.max(var1, var3)), var2, 0);
         case STUDIO -> new bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv(204, Math.max(380, var1), Math.max(var2, var3));
      };
   }

   public static int byrvqokxuminwmkfmqs(int var0) {
      return Math.max(1, var0 - 36 - 30 - 12 - 20);
   }

   public static bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv borvalxlozrjhuuxjgq(int var0, int var1) {
      return new bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv(Math.max(348, var0), Math.max(320, var1), 0);
   }

   public static bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw var0, int var1, int var2, int var3, int var4
   ) {
      bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv var5 = bkctflqpmnptkckehdv(var0, var1, var2, var3);
      if (var5.width() <= var4) {
         return var5;
      } else {
         int var6 = Math.max(var2, var3);
         if (var0 == bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.STUDIO) {
            bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv var8 = new bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv(var5.first(), Math.max(var5.second(), var6), 0);
            return var8.width() <= var4 ? var8 : new bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv(Math.max(var5.second(), var6), 0, 0);
         } else {
            if (var0 == bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.CARDS && var6 > 0) {
               bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv var7 = new bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv(var5.first(), var6, 0);
               if (var7.width() <= var4) {
                  return var7;
               }
            }

            return new bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv(Math.max(var5.first(), var6), 0, 0);
         }
      }
   }

   public static bwhkeubfxxvlrrnioru.benumylyzzmtucdkghr bfxqezogxjgsojjjzvw(int var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = Math.max(1, Math.min(440, var1 - 36));
      int var7 = var4 > 0 ? Math.min(var6, var4) : Math.min(var6, Math.max(108, Math.max(24, var3) + 82));
      int var8 = var5 >= 0 ? Math.max(18, Math.min(var5, var1 - 18 - var7)) : Math.max(18, (var1 - var7) / 2);
      int var9 = var8 + 48;
      int var10 = var8 + var7 - 30;
      return new bwhkeubfxxvlrrnioru.benumylyzzmtucdkghr((var0 - var2) / 2, var8, var2, var7, var9, Math.max(1, var10 - var9 - 4), var10);
   }

   private bwhkeubfxxvlrrnioru() {
   }

   public record benumylyzzmtucdkghr(int left, int top, int width, int height, int bodyTop, int bodyHeight, int footerTop) {
   }

   public static enum bfxqezogxjgsojjjzvw {
      CARDS("Cards"),
      COMPACT("Compact"),
      STUDIO("Studio");

      public final String label;

      private bfxqezogxjgsojjjzvw(String var3) {
         this.label = var3;
      }

      public static bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw bhlykzwhukwxffliqda(String var0) {
         for (bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw var4 : values()) {
            if (var4.label.equals(var0)) {
               return var4;
            }
         }

         return CARDS;
      }
   }

   public record bkctflqpmnptkckehdv(int first, int second, int third) {
      public int width() {
         int var1 = (this.first > 0 ? 1 : 0) + (this.second > 0 ? 1 : 0) + (this.third > 0 ? 1 : 0);
         return this.first + this.second + this.third + Math.max(0, var1 - 1) * 12;
      }

      public int offset(int var1) {
         if (var1 == 0) {
            return 0;
         } else {
            return var1 == 1 ? this.first + (this.second > 0 ? 12 : 0) : this.first + this.second + (this.second > 0 ? 12 : 0) + (this.third > 0 ? 12 : 0);
         }
      }
   }
}
