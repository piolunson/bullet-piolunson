package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import com.bulletclient.client.mixin.AnubisOrderDialogScreenAccessor;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_11414;
import net.minecraft.class_11419;
import net.minecraft.class_11424;
import net.minecraft.class_11426;
import net.minecraft.class_11430;
import net.minecraft.class_11432;
import net.minecraft.class_11434;
import net.minecraft.class_11435;
import net.minecraft.class_11437;
import net.minecraft.class_11444;
import net.minecraft.class_11473;
import net.minecraft.class_11519;
import net.minecraft.class_11722;
import net.minecraft.class_1799;
import net.minecraft.class_2481;
import net.minecraft.class_2520;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_5251;
import net.minecraft.class_11521.class_11522;

@Environment(EnvType.CLIENT)
final class bqvfnbleutdmpguxhqn {
   private static Object bskwywutpnxuphvwmiz;
   private static Object bmuyqnbkrmiyvevygup;
   private static Object bjikswzugyxptuioqxe;
   private static Object bynbjgzgcihkvggelze;
   private static com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv bqphhqtohbryyowmcak;
   private static long bukivcxuiijvocurgwn;

   private bqvfnbleutdmpguxhqn() {
   }

   static bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr bssjifcbliuubueddkh(class_310 var0) {
      if (!(var0.field_1755 instanceof class_11473 var2)) {
         return null;
      } else {
         class_11419 var3 = ((AnubisOrderDialogScreenAccessor)var2).anubis$dialog();
         if (var3 == null) {
            return null;
         } else {
            ArrayList var4 = new ArrayList();
            if (var3 instanceof class_11426 var5) {
               var4.addAll(var5.comp_4317());
            }

            if (var3 instanceof class_11430 var11) {
               var4.addAll(var11.method_71698());
            }

            if (var3 instanceof class_11414 var12) {
               var12.comp_4395().ifPresent(var4::add);
            }

            ArrayList var13 = new ArrayList(var4.size());

            for (class_11519 var7 : var4) {
               class_2561 var8 = var7.comp_4390().comp_4298();
               String var9 = benumylyzzmtucdkghr(var8);
               var13.add(
                  new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var7, bduerghvnfxovuowvek.normalize(var9), bduerghvnfxovuowvek.bszckwcugsbsuzhekpq(var9), var8)
               );
            }

            ArrayList var14 = new ArrayList();
            ArrayList var15 = new ArrayList();

            for (class_11432 var18 : var3.comp_4305().comp_4304()) {
               if (var18 instanceof class_11435 var10) {
                  var14.add(bduerghvnfxovuowvek.normalize(benumylyzzmtucdkghr(var10.comp_4330())));
               }

               if (var18 instanceof class_11434 var20) {
                  var15.add(var20.comp_4324());
                  var20.comp_4325().ifPresent(var1 -> var14.add(bduerghvnfxovuowvek.normalize(benumylyzzmtucdkghr(var1.comp_4330()))));
               }
            }

            ArrayList var17 = new ArrayList();

            for (class_11424 var21 : var3.comp_4305().comp_4394()) {
               if (var21.comp_4313() instanceof class_11444) {
                  var17.add(var21.comp_4312());
               }
            }

            return new bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr(
               var3, bduerghvnfxovuowvek.normalize(benumylyzzmtucdkghr(var3.comp_4305().comp_4301())), var13, var14, var17, var15
            );
         }
      }
   }

   static String benumylyzzmtucdkghr(class_2561 var0) {
      StringBuilder var1 = new StringBuilder();
      bkctflqpmnptkckehdv(var0, var1);
      return var1.toString();
   }

   private static void bkctflqpmnptkckehdv(class_2561 var0, StringBuilder var1) {
      if (!(var0.method_10851() instanceof class_11722)) {
         var0.method_10851().method_27659(var1x -> {
            var1.append(var1x);
            return Optional.empty();
         });
      }

      for (class_2561 var3 : var0.method_10855()) {
         bkctflqpmnptkckehdv(var3, var1);
      }
   }

   static boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0,
      class_310 var1,
      bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var2,
      bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var3,
      Map<String, String> var4
   ) {
      class_437 var5 = var1.field_1755;
      if (!(var5 instanceof class_11473 var6)) {
         return false;
      } else if (((AnubisOrderDialogScreenAccessor)var6).anubis$dialog() != var2.dialog()) {
         return false;
      } else {
         HashMap var7 = new HashMap();

         for (class_11424 var9 : var2.dialog().comp_4305().comp_4394()) {
            if (var9.comp_4313() instanceof class_11444 var11) {
               var7.put(var9.comp_4312(), class_11522.method_72070((String)var4.getOrDefault(var9.comp_4312(), var11.comp_4354())));
            } else if (var9.comp_4313() instanceof class_11437 var14) {
               var7.put(var9.comp_4312(), bkctflqpmnptkckehdv(var14));
            }
         }

         Optional var12 = var3.raw().comp_4391().flatMap(var1x -> var1x.method_72068(var7));
         com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(
            var0, bssjifcbliuubueddkh.bkctflqpmnptkckehdv.COMMAND, () -> var6.method_72141(var12)
         );
         bqphhqtohbryyowmcak = var0;
         bskwywutpnxuphvwmiz = var5;
         bmuyqnbkrmiyvevygup = var1.field_1724;
         bjikswzugyxptuioqxe = var1.field_1687;
         bynbjgzgcihkvggelze = var1.method_1562();
         bukivcxuiijvocurgwn = brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz();
         return true;
      }
   }

   static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, class_310 var1) {
      class_437 var2 = var1.field_1755;
      if (var2 instanceof class_11473 var3) {
         if (var0.blnkycjhotsdbmeggss()) {
            com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(
               var0, bssjifcbliuubueddkh.bkctflqpmnptkckehdv.CLOSE, var3::method_25419
            );
         } else if (bqphhqtohbryyowmcak == var0
            && bskwywutpnxuphvwmiz == var2
            && bmuyqnbkrmiyvevygup == var1.field_1724
            && bjikswzugyxptuioqxe == var1.field_1687
            && bynbjgzgcihkvggelze == var1.method_1562()
            && bukivcxuiijvocurgwn == brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz()) {
            bssjifcbliuubueddkh.benumylyzzmtucdkghr(var0, var3::method_25419);
         }
      }
   }

   static void btewvctgzwuxdhjclwb() {
      bqphhqtohbryyowmcak = null;
      bynbjgzgcihkvggelze = null;
      bjikswzugyxptuioqxe = null;
      bmuyqnbkrmiyvevygup = null;
      bskwywutpnxuphvwmiz = null;
      bukivcxuiijvocurgwn = 0L;
   }

   private static class_11522 bkctflqpmnptkckehdv(final class_11437 var0) {
      final boolean var1 = var0.comp_4333();
      return new class_11522() {
         public String method_72069() {
            return var1 ? var0.comp_4334() : var0.comp_4335();
         }

         public class_2520 method_72073() {
            return class_2481.method_23234(var1);
         }
      };
   }

   private static boolean bduerghvnfxovuowvek(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      return var2 >= 192 && var1 < 144 && var3 < 144;
   }

   @Environment(EnvType.CLIENT)
   record benumylyzzmtucdkghr(
      class_11419 dialog,
      String title,
      List<bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv> buttons,
      List<String> body,
      List<String> textInputs,
      List<class_1799> items
   ) {
      bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv find(Predicate<bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv> var1) {
         for (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var3 : this.buttons) {
            if (var1.test(var3)) {
               return var3;
            }
         }

         return null;
      }

      bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv labelled(String... var1) {
         for (String var5 : var1) {
            String var6 = bduerghvnfxovuowvek.bszckwcugsbsuzhekpq(var5);
            bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var7 = this.find(var1x -> var1x.key().equals(var6));
            if (var7 != null) {
               return var7;
            }
         }

         for (String var11 : var1) {
            String var12 = bduerghvnfxovuowvek.bszckwcugsbsuzhekpq(var11);
            bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var13 = this.find(var1x -> var1x.key().contains(var12));
            if (var13 != null) {
               return var13;
            }
         }

         return null;
      }

      boolean titled(String var1) {
         return this.title.contains(var1);
      }

      String describe() {
         ArrayList var1 = new ArrayList();

         for (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var3 : this.buttons) {
            if (!var3.label().isBlank()) {
               var1.add(var3.label());
            }

            if (var1.size() >= 12) {
               break;
            }
         }

         return "'" + this.title + "' buttons: " + (var1.isEmpty() ? "(none)" : String.join(", ", var1));
      }
   }

   @Environment(EnvType.CLIENT)
   record bkctflqpmnptkckehdv(class_11519 raw, String label, String key, class_2561 component) {
      boolean green() {
         boolean[] var1 = new boolean[]{false};
         this.component.method_27658((var1x, var2) -> {
            class_5251 var3 = var1x.method_10973();
            if (!var2.isBlank() && var3 != null && bqvfnbleutdmpguxhqn.bduerghvnfxovuowvek(var3.method_27716())) {
               var1[0] = true;
            }

            return Optional.empty();
         }, class_2583.field_24360);
         return var1[0];
      }
   }
}
