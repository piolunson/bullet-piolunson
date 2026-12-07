package com.bulletclient.client.util;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_634;

public final class brnavjyuyalholsdzul {
   private static final int btuysmxvihkyuyygkpq = 256;
   private static final double bpfocxdqzbdewtsdgly = 9216.0;
   private static final LinkedHashMap<UUID, brnavjyuyalholsdzul.bkctflqpmnptkckehdv> bzqxjcaymlhafewieyc = new LinkedHashMap();
   private static Object bbwluwvbnlkfmhisxfy;
   private static Object bsukkzwocsppolxutib;
   private static Object bprszlvecxczsczcycx;
   private static long revision;

   private brnavjyuyalholsdzul() {
   }

   private static boolean bxqegnymqbwnrqvpjqo(class_310 var0) {
      class_634 var1 = var0.method_1562();
      if (bbwluwvbnlkfmhisxfy != var0.field_1724 || bsukkzwocsppolxutib != var0.field_1687 || bprszlvecxczsczcycx != var1) {
         bzqxjcaymlhafewieyc.clear();
         revision = 0L;
         bbwluwvbnlkfmhisxfy = var0.field_1724;
         bsukkzwocsppolxutib = var0.field_1687;
         bprszlvecxczsczcycx = var1;
      }

      return var0.field_1724 != null && var0.field_1687 != null && var1 != null;
   }

   public static void bsxubcxqdnuuobulofm(class_1297 var0, boolean var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.method_18854()
         && bxqegnymqbwnrqvpjqo(var2)
         && var0 instanceof class_1657 var3
         && var3 != var2.field_1724
         && var2.field_1687.method_8469(var3.method_5628()) == var3) {
         if (var3.method_5858(var2.field_1724) > 9216.0) {
            bzqxjcaymlhafewieyc.remove(var3.method_5667());
         } else {
            if (revision == Long.MAX_VALUE) {
               bzqxjcaymlhafewieyc.clear();
               revision = 0L;
            }

            UUID var4 = var3.method_5667();
            brnavjyuyalholsdzul.bkctflqpmnptkckehdv var5 = (brnavjyuyalholsdzul.bkctflqpmnptkckehdv)bzqxjcaymlhafewieyc.get(var4);
            if (var5 == null || !var5.bmmkgxmjvlxlvmqsszn(var3)) {
               var5 = new brnavjyuyalholsdzul.bkctflqpmnptkckehdv(var3);
            }

            class_243 var6 = bkhrarxwflnakigjrqi.boaaprbgylwfknkioeb(var3);
            var5.bjklbdjyrostnlcoani
               .bkctflqpmnptkckehdv(
                  ++revision,
                  var2.field_1724.field_6012,
                  System.nanoTime(),
                  new bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr(var6.field_1352, var6.field_1351, var6.field_1350),
                  var1
               );
            bzqxjcaymlhafewieyc.remove(var4);
            bzqxjcaymlhafewieyc.put(var4, var5);

            while (bzqxjcaymlhafewieyc.size() > 256) {
               Iterator var7 = bzqxjcaymlhafewieyc.entrySet().iterator();
               var7.next();
               var7.remove();
            }
         }
      }
   }

   public static bosdmaisuxpyedaqqvy.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(class_1657 var0, long var1) {
      class_310 var3 = class_310.method_1551();
      if (var3.method_18854()
         && bxqegnymqbwnrqvpjqo(var3)
         && var0 != null
         && var0 != var3.field_1724
         && var3.field_1687.method_8469(var0.method_5628()) == var0) {
         brnavjyuyalholsdzul.bkctflqpmnptkckehdv var4 = (brnavjyuyalholsdzul.bkctflqpmnptkckehdv)bzqxjcaymlhafewieyc.get(var0.method_5667());
         return var4 != null && var4.bmmkgxmjvlxlvmqsszn(var0) ? var4.bjklbdjyrostnlcoani.bqxnpeqcjtzsnnivdcq(var1) : null;
      } else {
         return null;
      }
   }

   private static final class bkctflqpmnptkckehdv {
      private final class_1657 byvemyhmvgutraqvcyt;
      private final int bfzeidtcmpknxthopfm;
      private final bosdmaisuxpyedaqqvy bjklbdjyrostnlcoani = new bosdmaisuxpyedaqqvy();

      private bkctflqpmnptkckehdv(class_1657 var1) {
         this.byvemyhmvgutraqvcyt = var1;
         this.bfzeidtcmpknxthopfm = var1.method_5628();
      }

      private boolean bmmkgxmjvlxlvmqsszn(class_1657 var1) {
         return this.byvemyhmvgutraqvcyt == var1 && this.bfzeidtcmpknxthopfm == var1.method_5628();
      }
   }
}
