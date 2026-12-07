package com.bulletclient.client.ui;

import net.minecraft.class_1109;
import net.minecraft.class_1144;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;

public final class bmwotcneisoiblmrzis {
   private static final barmyywqevseuzkmjfd bztfjfzokqcrdfsfnei = new barmyywqevseuzkmjfd();
   private static final class_3414 bdyaouxkczvvmeqbyga = bebdyrgerobonvvfukt("ping");
   private static final class_3414 bejrmjaemjddbecedsz = bebdyrgerobonvvfukt("ding");
   private static final class_3414 bnkdpxbpxqddecvtaqh = bebdyrgerobonvvfukt("tap_ping");
   private static final class_3414 bwevxlyfcnxmxgcvmfr = bebdyrgerobonvvfukt("disable");
   private static final long bnjwrrcwtynpqemtghk = 300000000L;
   private static class_1109 bjhrjzzljlfdfkrhnbp;
   private static class_1109 buamsvaisnbagurrtkb;
   private static class_1109 bzawqylccjnbgwxszqw;
   private static long bhzvzgbsiqnobesynvm;
   private static bmwotcneisoiblmrzis.bkctflqpmnptkckehdv bptlikphzaqlzkhvxcb = bmwotcneisoiblmrzis.bkctflqpmnptkckehdv.GENERAL;

   private bmwotcneisoiblmrzis() {
   }

   public static void bpskbznkvmhcbkdfnsl(boolean var0) {
      com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var1 = btynwvdoqrwnguipxcf();
      if (var1 != null && var1.bvgljngwjglxwlczawg.bmwcsftxhkayxvxszyk()) {
         bkctflqpmnptkckehdv(false, var0 ? bmwotcneisoiblmrzis.bkctflqpmnptkckehdv.ENABLED : bmwotcneisoiblmrzis.bkctflqpmnptkckehdv.DISABLED);
      }
   }

   public static void bpwezglgfflukthyley() {
      bkctflqpmnptkckehdv(true, bmwotcneisoiblmrzis.bkctflqpmnptkckehdv.GENERAL);
   }

   public static void bgysbmszahkplurhfpl() {
      bkctflqpmnptkckehdv(false, bmwotcneisoiblmrzis.bkctflqpmnptkckehdv.GENERAL);
   }

   static void bgwhohbsujpuiemlvcw(boolean var0) {
      bkctflqpmnptkckehdv(true, var0 ? bmwotcneisoiblmrzis.bkctflqpmnptkckehdv.ENABLED : bmwotcneisoiblmrzis.bkctflqpmnptkckehdv.DISABLED);
   }

   private static void bkctflqpmnptkckehdv(boolean var0, bmwotcneisoiblmrzis.bkctflqpmnptkckehdv var1) {
      class_310 var2 = class_310.method_1551();
      if (var2 != null) {
         Runnable var3 = () -> {
            if (!var0 || com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek.bcegkuhgrmydzajylsm()) {
               bkctflqpmnptkckehdv(var2, false, var1);
            }
         };
         if (var2.method_18854()) {
            var3.run();
         } else {
            var2.execute(var3);
         }
      }
   }

   public static void bmhcgdnlkwocshjednp() {
      class_310 var0 = class_310.method_1551();
      if (var0 != null) {
         bkctflqpmnptkckehdv(var0, true, bmwotcneisoiblmrzis.bkctflqpmnptkckehdv.GENERAL);
      }
   }

   private static void bkctflqpmnptkckehdv(class_310 var0, boolean var1, bmwotcneisoiblmrzis.bkctflqpmnptkckehdv var2) {
      com.bulletclient.client.module.bsxubcxqdnuuobulofm var3 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj;
      if (!var3.blyqfgpztbefzixauic() && !var3.bkdporegnfjkznfmbuu() && var0.method_1483() != null) {
         com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var4 = btynwvdoqrwnguipxcf();
         if (var4 != null && (var1 || !buildzptucejjuytrjl.btbpqcgjetqqevrfjud())) {
            String var6 = var4.bpkcbvkdwckguhtctsv.bftnhtyrririhlmzfns();

            class_3414 var5 = switch (var6) {
               case "Ping" -> bdyaouxkczvvmeqbyga;
               case "Ding" -> bejrmjaemjddbecedsz;
               case "Tap Ping" -> bnkdpxbpxqddecvtaqh;
               default -> null;
            };
            float var11 = (float)var4.brajuraqrpnosyncoqf.bhjfvyxsgudcgswdbor() / 100.0F;
            if (var5 != null && !(var11 <= 0.0F)) {
               if (var2 != bmwotcneisoiblmrzis.bkctflqpmnptkckehdv.GENERAL) {
                  var11 *= 0.5F;
               }

               if (var2 == bmwotcneisoiblmrzis.bkctflqpmnptkckehdv.DISABLED) {
                  var5 = bwevxlyfcnxmxgcvmfr;
               }

               long var12 = System.nanoTime();
               if (var1 || var2 != bptlikphzaqlzkhvxcb || bhzvzgbsiqnobesynvm == 0L || var12 - bhzvzgbsiqnobesynvm >= 300000000L) {
                  class_1144 var9 = var0.method_1483();
                  class_1109 var10 = class_1109.method_4757(var5, 1.0F, var11);
                  if (var1) {
                     if (bzawqylccjnbgwxszqw != null) {
                        var9.method_4870(bzawqylccjnbgwxszqw);
                     }

                     bzawqylccjnbgwxszqw = var10;
                  } else {
                     if (buamsvaisnbagurrtkb != null) {
                        var9.method_4870(buamsvaisnbagurrtkb);
                     }

                     buamsvaisnbagurrtkb = var10;
                     bhzvzgbsiqnobesynvm = var12;
                     bptlikphzaqlzkhvxcb = var2;
                  }

                  bztfjfzokqcrdfsfnei.bcychykbhkvhpabaqdh(var12);
                  bsnsgoscledcgljnroo(var0);
                  var9.method_4873(var10);
               }
            }
         }
      }
   }

   private static class_3414 bebdyrgerobonvvfukt(String var0) {
      return class_3414.method_47908(class_2960.method_60655("bulletclient", "notification_" + var0));
   }

   public static void bbjjsjnzyqnsdeiobti() {
      bztfjfzokqcrdfsfnei.brshsouadhbgdxxhwua();
      bkctflqpmnptkckehdv((class_3414)class_3417.field_15015.comp_349(), 1.25F, 0.29F);
   }

   public static void bnfsjssiznyobzrreom() {
      bztfjfzokqcrdfsfnei.brshsouadhbgdxxhwua();
      bkctflqpmnptkckehdv((class_3414)class_3417.field_15015.comp_349(), 0.85F, 0.27F);
   }

   public static void tick() {
      bkctflqpmnptkckehdv((class_3414)class_3417.field_15015.comp_349(), 1.4F, 0.22F);
   }

   public static void bkctflqpmnptkckehdv(Object var0, double var1) {
      if (bztfjfzokqcrdfsfnei.bkctflqpmnptkckehdv(var0, var1, System.nanoTime())) {
         tick();
      }
   }

   public static void bpzotoruksazpirqayu(Object var0) {
      com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var1 = btynwvdoqrwnguipxcf();
      float var2 = bkctflqpmnptkckehdv(var1);
      boolean var3 = var2 > 0.0F && (var1 == null || var1.bxldpbpstimqzidrotp.bmwcsftxhkayxvxszyk());
      if (bztfjfzokqcrdfsfnei.bkctflqpmnptkckehdv(var0, System.nanoTime(), var3)) {
         class_310 var4 = class_310.method_1551();
         if (var4.method_1483() != null) {
            bsnsgoscledcgljnroo(var4);
            bjhrjzzljlfdfkrhnbp = class_1109.method_4757((class_3414)class_3417.field_15015.comp_349(), 1.8F, 0.045F * var2);
            var4.method_1483().method_4873(bjhrjzzljlfdfkrhnbp);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_3414 var0, float var1, float var2) {
      bztfjfzokqcrdfsfnei.bcychykbhkvhpabaqdh(System.nanoTime());
      class_310 var3 = class_310.method_1551();
      if (var3.method_1483() != null) {
         bsnsgoscledcgljnroo(var3);
         float var4 = bkctflqpmnptkckehdv(btynwvdoqrwnguipxcf());
         if (var4 > 0.0F) {
            bjhrjzzljlfdfkrhnbp = class_1109.method_4757(var0, var1, var2 * var4);
            var3.method_1483().method_4873(bjhrjzzljlfdfkrhnbp);
         }
      }
   }

   private static void bsnsgoscledcgljnroo(class_310 var0) {
      if (bjhrjzzljlfdfkrhnbp != null) {
         var0.method_1483().method_4870(bjhrjzzljlfdfkrhnbp);
         bjhrjzzljlfdfkrhnbp = null;
      }
   }

   private static float bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var0) {
      boolean var1 = !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkdporegnfjkznfmbuu()
         && (var0 == null || var0.bvgljngwjglxwlczawg.bmwcsftxhkayxvxszyk());
      return barmyywqevseuzkmjfd.bkctflqpmnptkckehdv(var1, var0 == null ? 55.0 : var0.bziwvgrgkqlojnqvnoo.bhjfvyxsgudcgswdbor());
   }

   private static com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx btynwvdoqrwnguipxcf() {
      return com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("ClickGUI") instanceof com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var1
         ? var1
         : null;
   }

   private static enum bkctflqpmnptkckehdv {
      GENERAL,
      ENABLED,
      DISABLED;
   }
}
