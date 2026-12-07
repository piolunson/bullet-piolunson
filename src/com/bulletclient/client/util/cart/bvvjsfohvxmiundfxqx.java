package com.bulletclient.client.util.cart;

import com.bulletclient.client.util.bdbvqfgrrnlykvtdejv;
import java.util.ArrayList;

public final class bvvjsfohvxmiundfxqx extends com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw {
   public bvvjsfohvxmiundfxqx(String var1) {
      super(var1, "None", bmysiunyrrnmqzgomup());
   }

   public boolean bbwrtuxlrckdvsnvxoq(int var1) {
      return !this.bzasaihdbjxonxhsoky("None") && bdbvqfgrrnlykvtdejv.bxhvplmueeyximfgwwl(this.bftnhtyrririhlmzfns()) == var1;
   }

   private static String[] bmysiunyrrnmqzgomup() {
      ArrayList var0 = new ArrayList();
      var0.add("None");

      for (char var1 = 'A'; var1 <= 'Z'; var1++) {
         var0.add(String.valueOf(var1));
      }

      for (char var5 = '0'; var5 <= '9'; var5++) {
         var0.add(String.valueOf(var5));
      }

      for (int var6 = 1; var6 <= 12; var6++) {
         var0.add("F" + var6);
      }

      for (String var4 : new String[]{"LALT", "RALT", "LCTRL", "RCTRL", "LSHIFT", "RSHIFT", "MOUSE3", "MOUSE4", "MOUSE5"}) {
         var0.add(var4);
      }

      return (String[])var0.toArray(String[]::new);
   }
}
