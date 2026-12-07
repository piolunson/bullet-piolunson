package com.bulletclient.client.compat.anubis.gui;

import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.buildzptucejjuytrjl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_5250;

public final class bkctflqpmnptkckehdv {
   private static final long bzjtgsqmhfsoakmwffy = 5000000000L;
   private static final Map<String, com.bulletclient.client.compat.anubis.gui.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> bxdxhihvtwqgjhczqsu = new LinkedHashMap();
   private static volatile long bhchzcpptyvoksmewkr;

   private bkctflqpmnptkckehdv() {
   }

   public static void bkctflqpmnptkckehdv(class_1799 var0, String var1, class_2561 var2, boolean var3) {
      class_310 var4 = class_310.method_1551();
      if (!var4.method_18854()) {
         long var11 = bhchzcpptyvoksmewkr;
         class_1799 var12 = var0.method_7972();
         class_5250 var14 = var2.method_27661();
         var4.execute(() -> {
            if (bhchzcpptyvoksmewkr == var11) {
               bkctflqpmnptkckehdv(var12, var1, var14, var3);
            }
         });
      } else if (!com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkdporegnfjkznfmbuu()) {
         long var5 = System.nanoTime();
         Iterator var7 = bxdxhihvtwqgjhczqsu.values().iterator();

         while (var7.hasNext()) {
            com.bulletclient.client.compat.anubis.gui.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var8 = (com.bulletclient.client.compat.anubis.gui.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv)var7.next();
            if (var5 - var8.bcejmfqorgdenoemocy >= 5000000000L) {
               buildzptucejjuytrjl.bsnsgoscledcgljnroo(var8);
               var7.remove();
            }
         }

         com.bulletclient.client.compat.anubis.gui.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var13 = (com.bulletclient.client.compat.anubis.gui.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv)bxdxhihvtwqgjhczqsu.get(
            var1
         );
         boolean var9 = var13 == null;
         if (var9) {
            var13 = new com.bulletclient.client.compat.anubis.gui.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv();
            bxdxhihvtwqgjhczqsu.put(var1, var13);
         } else {
            var13.bjjgvjuycdfylyejgkz++;
         }

         var13.bcejmfqorgdenoemocy = var5;
         buildzptucejjuytrjl.bsnsgoscledcgljnroo(var13);
         buildzptucejjuytrjl.benumylyzzmtucdkghr(
            var13,
            var1 + (var13.bjjgvjuycdfylyejgkz > 1 ? " x" + var13.bjjgvjuycdfylyejgkz : ""),
            var2.getString(),
            bxlrbwggitbjmynjyzm.accent(),
            var0.method_7972()
         );
         if (var9 && var3) {
            bmwotcneisoiblmrzis.bgysbmszahkplurhfpl();
         }

         while (bxdxhihvtwqgjhczqsu.size() > 64) {
            String var10 = (String)bxdxhihvtwqgjhczqsu.keySet().iterator().next();
            buildzptucejjuytrjl.bsnsgoscledcgljnroo(bxdxhihvtwqgjhczqsu.remove(var10));
         }
      }
   }

   public static void btewvctgzwuxdhjclwb() {
      bhchzcpptyvoksmewkr++;
      bxdxhihvtwqgjhczqsu.values().forEach(buildzptucejjuytrjl::bsnsgoscledcgljnroo);
      bxdxhihvtwqgjhczqsu.clear();
   }

   private static final class bkctflqpmnptkckehdv {
      private int bjjgvjuycdfylyejgkz = 1;
      private long bcejmfqorgdenoemocy;
   }
}
