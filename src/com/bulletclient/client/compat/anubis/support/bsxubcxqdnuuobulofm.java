package com.bulletclient.client.compat.anubis.support;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;

public final class bsxubcxqdnuuobulofm {
   private byte[] bytiqqkkzskhbxwjkai;

   public bsxubcxqdnuuobulofm() {
      this(256);
   }

   public bsxubcxqdnuuobulofm(int var1) {
      this.bytiqqkkzskhbxwjkai = new byte[Math.max(1, var1 + 1)];
   }

   public bsxubcxqdnuuobulofm(String var1) {
      this(var1, 256);
   }

   public bsxubcxqdnuuobulofm(String var1, int var2) {
      this(var2);
      this.bxlrbwggitbjmynjyzm(var1);
   }

   public String bftnhtyrririhlmzfns() {
      int var1 = 0;

      while (var1 < this.bytiqqkkzskhbxwjkai.length && this.bytiqqkkzskhbxwjkai[var1] != 0) {
         var1++;
      }

      return new String(this.bytiqqkkzskhbxwjkai, 0, var1, StandardCharsets.UTF_8);
   }

   public void bxlrbwggitbjmynjyzm(String var1) {
      byte[] var2 = ((String)Objects.requireNonNullElse(var1, "")).getBytes(StandardCharsets.UTF_8);
      if (var2.length + 1 > this.bytiqqkkzskhbxwjkai.length) {
         this.bytiqqkkzskhbxwjkai = new byte[var2.length + 1];
      } else {
         Arrays.fill(this.bytiqqkkzskhbxwjkai, (byte)0);
      }

      System.arraycopy(var2, 0, this.bytiqqkkzskhbxwjkai, 0, var2.length);
      this.bytiqqkkzskhbxwjkai[var2.length] = 0;
   }

   public void bkctflqpmnptkckehdv(bsxubcxqdnuuobulofm var1) {
      this.bxlrbwggitbjmynjyzm(var1 == null ? "" : var1.bftnhtyrririhlmzfns());
   }

   public byte[] bgpmlwqntghglkrgros() {
      return this.bytiqqkkzskhbxwjkai;
   }

   public int brvxeocqafgvnnsoels() {
      return this.bytiqqkkzskhbxwjkai.length;
   }

   public boolean bwsrjvjsfweibunzlcu() {
      return this.bytiqqkkzskhbxwjkai.length == 0 || this.bytiqqkkzskhbxwjkai[0] == 0;
   }

   public void bpywisneejwqpwojmfi(int var1) {
      int var2 = this.bftnhtyrririhlmzfns().getBytes(StandardCharsets.UTF_8).length + 1;
      this.bytiqqkkzskhbxwjkai = Arrays.copyOf(this.bytiqqkkzskhbxwjkai, Math.max(var2, Math.max(1, var1 + 1)));
   }

   public String toString() {
      return this.bftnhtyrririhlmzfns();
   }
}
