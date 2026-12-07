package com.bulletclient.client.util;

import java.util.HashMap;
import java.util.Map;

public final class bqrxejadqphhzhnpirb {
   private static final int bvklmnbxsquqxghhkkg = 10;
   private final Map<Integer, Long> byxqfmjgvovrenxtdce = new HashMap();
   private boolean bwvuvqhpijcomhccswm;

   public boolean brxpnmzptdkxjeztnus(boolean var1) {
      boolean var2 = this.bwvuvqhpijcomhccswm && !var1;
      this.bwvuvqhpijcomhccswm |= var1;
      return var2;
   }

   public void bgwhwihbukxgcmfkmlw(long var1, boolean var3) {
      this.bkctflqpmnptkckehdv(var1, var3, 10);
   }

   public void bkctflqpmnptkckehdv(long var1, boolean var3, int var4) {
      if (var3) {
         this.byxqfmjgvovrenxtdce.replaceAll((var3x, var4x) -> Math.max(var4x, var1 + Math.max(1, var4)));
      } else {
         this.byxqfmjgvovrenxtdce.entrySet().removeIf(var2 -> var1 >= (Long)var2.getValue());
      }
   }

   public boolean bebdyrgerobonvvfukt(int var1) {
      return !this.byxqfmjgvovrenxtdce.containsKey(var1);
   }

   public void brtrqdjaojhkiehriqq(int var1, long var2) {
      this.bkctflqpmnptkckehdv(var1, var2, 10);
   }

   public void bkctflqpmnptkckehdv(int var1, long var2, int var4) {
      this.bwvuvqhpijcomhccswm = true;
      this.byxqfmjgvovrenxtdce.put(var1, var2 + Math.max(1, var4));
   }

   public void bkrwmxkezndscuxkzui() {
      this.bwvuvqhpijcomhccswm = false;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bkrwmxkezndscuxkzui();
      this.byxqfmjgvovrenxtdce.clear();
   }
}
