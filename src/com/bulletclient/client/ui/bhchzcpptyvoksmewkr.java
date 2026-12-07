package com.bulletclient.client.ui;

import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import net.minecraft.class_327;

public final class bhchzcpptyvoksmewkr {
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxnrtsyqmzmgipfvodm;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvocbajttwtmerzbbva;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw byoapoojuaevebxcusp;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bolsrhlmiezkqqtdapv;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bcamocswbsdpzszanst;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx biaekmqyenzpjjasolz;

   public bhchzcpptyvoksmewkr(
      int var1, int var2, int var3, BiConsumer<com.bulletclient.client.module.setting.bssjifcbliuubueddkh, BooleanSupplier> var4, BooleanSupplier var5
   ) {
      this.bxnrtsyqmzmgipfvodm = bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Compact Width", var1, var2, 240.0, true), var4, var5
      );
      this.bvocbajttwtmerzbbva = bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Roundness", var3, 0.0, 14.0, true), var4, var5
      );
      this.byoapoojuaevebxcusp = bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Palette", "Theme", "Theme", "Custom"), var4, var5
      );
      BooleanSupplier var6 = () -> var5.getAsBoolean() && this.byoapoojuaevebxcusp.bzasaihdbjxonxhsoky("Custom");
      this.bolsrhlmiezkqqtdapv = bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Background Color", 0.1F, 0.08F, 0.13F), var4, var6
      );
      this.bcamocswbsdpzszanst = bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Accent Color", 0.64F, 0.4F, 1.0F), var4, var6
      );
      this.biaekmqyenzpjjasolz = bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Text Color", 0.96F, 0.95F, 0.99F), var4, var6
      );
   }

   private static <T extends com.bulletclient.client.module.setting.bssjifcbliuubueddkh> T bkctflqpmnptkckehdv(
      T var0, BiConsumer<com.bulletclient.client.module.setting.bssjifcbliuubueddkh, BooleanSupplier> var1, BooleanSupplier var2
   ) {
      var0.bsyfbbcmziiejvzepzp(true);
      var1.accept(var0, var2);
      return (T)var0;
   }

   public int width() {
      return (int)this.bxnrtsyqmzmgipfvodm.bhjfvyxsgudcgswdbor();
   }

   public int bayzqpghstpsjwmrtll() {
      return (int)this.bvocbajttwtmerzbbva.bhjfvyxsgudcgswdbor();
   }

   public int bknjbpboxcholnpbbcu() {
      return this.byoapoojuaevebxcusp.bzasaihdbjxonxhsoky("Custom")
         ? -318767104 | bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.bolsrhlmiezkqqtdapv) & 16777215
         : bzymntlblsnqldtneim.bzodsyvifjxssdhzold();
   }

   public int accent() {
      return this.byoapoojuaevebxcusp.bzasaihdbjxonxhsoky("Custom")
         ? bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.bcamocswbsdpzszanst)
         : bxlrbwggitbjmynjyzm.accent();
   }

   public int bvkdzhtftisdlzsuqyg() {
      return this.byoapoojuaevebxcusp.bzasaihdbjxonxhsoky("Custom") ? bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.biaekmqyenzpjjasolz) : -658948;
   }

   public static String bfxqezogxjgsojjjzvw(class_327 var0, String var1, int var2) {
      if (var2 <= 0) {
         return "";
      } else if (var0.method_1727(var1) <= var2) {
         return var1;
      } else {
         String var3 = "…";
         int var4 = var2 - var0.method_1727(var3);
         return var4 <= 0 ? var0.method_27523(var1, var2) : var0.method_27523(var1, var4) + var3;
      }
   }
}
