package com.bulletclient.client.util;

import java.lang.ref.WeakReference;

public final class bwggljqxrjtwdzgzmrt {
   private static int bccaxcjiisxpwvakpdx;
   private WeakReference<Object> bjtgrphmdmpaqhqsatn = new WeakReference(null);
   private WeakReference<Object> beefrocldcposijvmzv = new WeakReference(null);
   private int bwifmgrvlwuvclayism;
   private boolean bjganrpjcsxlmwhqvue;

   public static void buxyfycxppiodhswssr() {
      bccaxcjiisxpwvakpdx++;
   }

   public static int bcwlexkztmromajmlkc() {
      return bccaxcjiisxpwvakpdx;
   }

   public boolean btaomodwytqnozbssan(Object var1, Object var2) {
      return this.bzkstwxwvmfnbzwwxya(var1, var2, bccaxcjiisxpwvakpdx);
   }

   public void bowcxqfcmiqxuqqpbbc(Object var1, Object var2) {
      this.bhxqotgssmnhsolyerz(var1, var2, bccaxcjiisxpwvakpdx);
   }

   public boolean bzkstwxwvmfnbzwwxya(Object var1, Object var2, int var3) {
      return this.bjganrpjcsxlmwhqvue
         && var1 != null
         && var2 != null
         && this.bjtgrphmdmpaqhqsatn.get() == var1
         && this.beefrocldcposijvmzv.get() == var2
         && this.bwifmgrvlwuvclayism == var3;
   }

   public void bhxqotgssmnhsolyerz(Object var1, Object var2, int var3) {
      if (var1 != null && var2 != null) {
         this.bjtgrphmdmpaqhqsatn = new WeakReference(var1);
         this.beefrocldcposijvmzv = new WeakReference(var2);
         this.bwifmgrvlwuvclayism = var3;
         this.bjganrpjcsxlmwhqvue = true;
      }
   }
}
