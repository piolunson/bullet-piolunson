package com.bulletclient.client.util;

public final class bxclhtqrlyuakkvklur {
   private bxclhtqrlyuakkvklur() {
   }

   public static bxclhtqrlyuakkvklur.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bxclhtqrlyuakkvklur.bkctflqpmnptkckehdv var0, bfnwcihedjnezayknum.benumylyzzmtucdkghr var1
   ) {
      boolean var2 = var0.forward();
      boolean var3 = var0.backward();
      if (var1 == bfnwcihedjnezayknum.benumylyzzmtucdkghr.W_RELEASE) {
         var2 = false;
      }

      if (var1 == bfnwcihedjnezayknum.benumylyzzmtucdkghr.W_S && var2) {
         var3 = true;
      }

      if (var1 == bfnwcihedjnezayknum.benumylyzzmtucdkghr.S_TAP && var2 && !var3) {
         var2 = false;
         var3 = true;
      }

      return new bxclhtqrlyuakkvklur.bkctflqpmnptkckehdv(var2, var3, var0.left(), var0.right(), var0.jump(), var0.shift(), false);
   }

   public static bxclhtqrlyuakkvklur.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bxclhtqrlyuakkvklur.bkctflqpmnptkckehdv var0) {
      float var1 = befdkyxdvwlsgqbwruu(var0.left(), var0.right());
      float var2 = befdkyxdvwlsgqbwruu(var0.forward(), var0.backward());
      float var3 = (float)Math.sqrt(var1 * var1 + var2 * var2);
      return var3 == 0.0F ? new bxclhtqrlyuakkvklur.benumylyzzmtucdkghr(0.0F, 0.0F) : new bxclhtqrlyuakkvklur.benumylyzzmtucdkghr(var1 / var3, var2 / var3);
   }

   private static float befdkyxdvwlsgqbwruu(boolean var0, boolean var1) {
      return var0 == var1 ? 0.0F : (var0 ? 1.0F : -1.0F);
   }

   public record benumylyzzmtucdkghr(float sideways, float forward) {
   }

   public record bkctflqpmnptkckehdv(boolean forward, boolean backward, boolean left, boolean right, boolean jump, boolean shift, boolean sprint) {
   }
}
