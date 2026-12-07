package com.bulletclient.client.compat.anubis.module.impl.misc;

import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_412;
import net.minecraft.class_4185;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_500;
import net.minecraft.class_639;
import net.minecraft.class_642;

@Environment(EnvType.CLIENT)
public final class bgwhwihbukxgcmfkmlw extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final long basehwttcmxukztdkmk = 15000L;
   private static volatile long blpuvgkdqimucwhvzad;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bupcrpzhajjdsrkbiyv = this.bkctflqpmnptkckehdv(
      "delay", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Delay", 5.0F, 3.0F, 60.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private class_642 bnmypvphzaofmqsedww;
   private class_437 bmwywisrjgaatiwhcka;
   private class_4185 bujycfiliikfbeelnde;
   private int bflqochndygnkrpulco;
   private boolean bltjjrnevtkrjwakqho;
   private class_642 bfnkwwwhfdcyoszhmlh;

   public static void bxmfywrhvajwuvhcljx() {
      blpuvgkdqimucwhvzad = System.nanoTime() / 1000000L + 15000L;
   }

   public bgwhwihbukxgcmfkmlw() {
      super(
         "auto-reconnect",
         "Auto Reconnect",
         "Reconnects to the last server after an unexpected disconnect.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bndngovepvzafusnezu
      );
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   private void trackServer(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null && var2.field_1687 != null) {
         class_642 var3 = var2.method_1542() ? null : var2.method_1558();
         this.bnmypvphzaofmqsedww = var3 != null && !var3.method_2994() && !var3.method_52811() ? var3 : null;
      }
   }

   private void benumylyzzmtucdkghr(class_310 var1, class_437 var2, int var3, int var4) {
      if (var2 instanceof class_442 || var2 instanceof class_500) {
         this.bnmypvphzaofmqsedww = null;
         this.bgcwxjkavapwgrndxbe();
      } else if (var2 instanceof class_419 && this.bnmypvphzaofmqsedww != null) {
         class_642 var6 = this.bnmypvphzaofmqsedww;
         this.bfnkwwwhfdcyoszhmlh = var6;
         if (var2 == this.bmwywisrjgaatiwhcka) {
            com.bulletclient.client.compat.anubis.util.bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr(var2, this.bujycfiliikfbeelnde);
         } else {
            this.bmwywisrjgaatiwhcka = var2;
            this.bflqochndygnkrpulco = Math.round(this.bupcrpzhajjdsrkbiyv.bxnuxyapljbjsoudumb() * 20.0F);
            this.bltjjrnevtkrjwakqho = System.nanoTime() / 1000000L < blpuvgkdqimucwhvzad || bfxqezogxjgsojjjzvw(var2);
            blpuvgkdqimucwhvzad = 0L;
         }

         boolean var7 = this.blnkycjhotsdbmeggss() && !this.bltjjrnevtkrjwakqho;
         class_4185 var5;
         this.bujycfiliikfbeelnde = var5 = class_4185.method_46430(bkctflqpmnptkckehdv(var7, this.bflqochndygnkrpulco), var3x -> {
            var3x.field_22763 = false;
            this.bkctflqpmnptkckehdv(var1, var6);
         }).method_46434(var3 - 150 - 10, var4 - 20 - 10, 150, 20).method_46431();
         com.bulletclient.client.compat.anubis.util.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var2, var5);
      } else {
         this.bgcwxjkavapwgrndxbe();
      }
   }

   public static void bfxqezogxjgsojjjzvw(class_310 var0, class_437 var1, int var2, int var3) {
      bgwhwihbukxgcmfkmlw var4 = com.bulletclient.client.compat.anubis.module.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(bgwhwihbukxgcmfkmlw.class);
      if (var4 != null && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
         var4.benumylyzzmtucdkghr(var0, var1, var2, var3);
      }
   }

   public static void bkctflqpmnptkckehdv(class_437 var0) {
      bgwhwihbukxgcmfkmlw var1 = com.bulletclient.client.compat.anubis.module.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(bgwhwihbukxgcmfkmlw.class);
      if (var1 != null) {
         var1.benumylyzzmtucdkghr(var0);
      }
   }

   private void benumylyzzmtucdkghr(class_437 var1) {
      class_310 var2 = class_310.method_1551();
      if (var1 == this.bmwywisrjgaatiwhcka && var2.field_1755 == var1) {
         if (this.blnkycjhotsdbmeggss()
            && !this.bltjjrnevtkrjwakqho
            && this.bfnkwwwhfdcyoszhmlh != null
            && this.bujycfiliikfbeelnde != null
            && this.bujycfiliikfbeelnde.field_22763) {
            this.bflqochndygnkrpulco--;
            if (this.bflqochndygnkrpulco <= 0) {
               this.bujycfiliikfbeelnde.field_22763 = false;
               this.bkctflqpmnptkckehdv(var2, this.bfnkwwwhfdcyoszhmlh);
            } else {
               this.bujycfiliikfbeelnde.method_25355(bkctflqpmnptkckehdv(true, this.bflqochndygnkrpulco));
            }
         }
      } else {
         if (this.bmwywisrjgaatiwhcka != var2.field_1755) {
            this.bgcwxjkavapwgrndxbe();
         }
      }
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      class_310 var1 = class_310.method_1551();
      if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         || com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkdporegnfjkznfmbuu()) {
         this.bnmypvphzaofmqsedww = null;
         this.bgcwxjkavapwgrndxbe();
      } else if (this.bmwywisrjgaatiwhcka != var1.field_1755) {
         this.bgcwxjkavapwgrndxbe();
      }
   }

   private void bgcwxjkavapwgrndxbe() {
      if (this.bujycfiliikfbeelnde != null) {
         this.bujycfiliikfbeelnde.field_22763 = false;
      }

      this.bmwywisrjgaatiwhcka = null;
      this.bujycfiliikfbeelnde = null;
      this.bfnkwwwhfdcyoszhmlh = null;
      this.bflqochndygnkrpulco = 0;
      this.bltjjrnevtkrjwakqho = false;
   }

   private static boolean bfxqezogxjgsojjjzvw(class_437 var0) {
      String var1 = var0.method_25435().getString().toLowerCase(Locale.ROOT);
      return var1.contains("banned") || var1.contains("blacklisted");
   }

   private void bkctflqpmnptkckehdv(class_310 var1, class_642 var2) {
      if (var1.method_18854()
         && var1.field_1755 == this.bmwywisrjgaatiwhcka
         && var2 == this.bfnkwwwhfdcyoszhmlh
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkdporegnfjkznfmbuu()) {
         class_639 var3 = class_639.method_2950(var2.field_3761);
         class_412.method_36877(new class_500(new class_442()), var1, var3, var2, false, null);
      }
   }

   private static class_2561 bkctflqpmnptkckehdv(boolean var0, int var1) {
      return var0 ? class_2561.method_43470(String.format(Locale.ROOT, "Reconnect (%.1f)", var1 / 20.0)) : class_2561.method_43470("Reconnect");
   }
}
