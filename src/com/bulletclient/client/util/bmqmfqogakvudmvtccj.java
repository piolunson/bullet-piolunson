package com.bulletclient.client.util;

import net.minecraft.class_310;

public final class bmqmfqogakvudmvtccj {
   private static final bmqmfqogakvudmvtccj.bkctflqpmnptkckehdv bbvaqbbwddzzvmnfbsy = new bmqmfqogakvudmvtccj.bkctflqpmnptkckehdv();

   private bmqmfqogakvudmvtccj() {
   }

   private static boolean brovkffujguuqoxdwor() {
      class_310 var0 = class_310.method_1551();
      if (var0 != null && var0.field_1724 != null && var0.field_1687 != null && var0.method_1562() != null) {
         bbvaqbbwddzzvmnfbsy.bgwhwihbukxgcmfkmlw(var0.field_1724, var0.field_1687, var0.method_1562().method_48296());
         return true;
      } else {
         bbvaqbbwddzzvmnfbsy.bupjcdexpmkvgzzrtxp();
         return false;
      }
   }

   public static boolean bqyxddazzmwxujpdztu(Object var0) {
      return brovkffujguuqoxdwor() && bbvaqbbwddzzvmnfbsy.bqyxddazzmwxujpdztu(var0);
   }

   public static void bwleqbtbfuixmpsoacx() {
      brovkffujguuqoxdwor();
   }

   public static boolean bcifyccxyqvmcodcekh(Object var0) {
      return brovkffujguuqoxdwor() && bbvaqbbwddzzvmnfbsy.bcifyccxyqvmcodcekh(var0);
   }

   public static boolean bdluwaykotlusfilabl(Object var0) {
      class_310 var1 = class_310.method_1551();
      return var1 != null
         && var1.field_1724 != null
         && var1.field_1687 != null
         && var1.method_1562() != null
         && bbvaqbbwddzzvmnfbsy.bkctflqpmnptkckehdv(var0, var1.field_1724, var1.field_1687, var1.method_1562().method_48296());
   }

   public static boolean borvalxlozrjhuuxjgq(Object var0) {
      return brovkffujguuqoxdwor() && bbvaqbbwddzzvmnfbsy.borvalxlozrjhuuxjgq(var0);
   }

   public static void bxqegnymqbwnrqvpjqo(Object var0) {
      bbvaqbbwddzzvmnfbsy.bxqegnymqbwnrqvpjqo(var0);
   }

   public static void bupjcdexpmkvgzzrtxp() {
      bbvaqbbwddzzvmnfbsy.bupjcdexpmkvgzzrtxp();
   }

   public static final class bkctflqpmnptkckehdv {
      private Object brtrqdjaojhkiehriqq;
      private Object bqvfnbleutdmpguxhqn;
      private Object bssjifcbliuubueddkh;
      private Object owner;

      public void bgwhwihbukxgcmfkmlw(Object var1, Object var2, Object var3) {
         if (this.brtrqdjaojhkiehriqq != var1 || this.bqvfnbleutdmpguxhqn != var2 || this.bssjifcbliuubueddkh != var3) {
            this.owner = null;
            this.brtrqdjaojhkiehriqq = var1;
            this.bqvfnbleutdmpguxhqn = var2;
            this.bssjifcbliuubueddkh = var3;
         }
      }

      public boolean bqyxddazzmwxujpdztu(Object var1) {
         if (var1 == null || this.brtrqdjaojhkiehriqq == null || this.bqvfnbleutdmpguxhqn == null || this.bssjifcbliuubueddkh == null) {
            return false;
         } else if (this.owner != null && this.owner != var1) {
            return false;
         } else {
            this.owner = var1;
            return true;
         }
      }

      public boolean bcifyccxyqvmcodcekh(Object var1) {
         return this.owner == null || this.owner == var1;
      }

      public boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, Object var4) {
         return var2 != null && var3 != null && var4 != null
            ? this.brtrqdjaojhkiehriqq != var2 || this.bqvfnbleutdmpguxhqn != var3 || this.bssjifcbliuubueddkh != var4 || this.bcifyccxyqvmcodcekh(var1)
            : false;
      }

      public boolean borvalxlozrjhuuxjgq(Object var1) {
         return var1 != null && this.owner == var1;
      }

      public void bxqegnymqbwnrqvpjqo(Object var1) {
         if (this.borvalxlozrjhuuxjgq(var1)) {
            this.owner = null;
         }
      }

      public void bupjcdexpmkvgzzrtxp() {
         this.brtrqdjaojhkiehriqq = this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = this.owner = null;
      }
   }
}
