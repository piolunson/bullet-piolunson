package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_2588;
import net.minecraft.class_310;
import net.minecraft.class_412;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_634;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_9812;
import net.minecraft.class_642.class_8678;

public final class bxhalziuoxdqhqptgba {
   private static final bvkwmhzeisgjkjysjrl blvoffouwjaafnwdxer = new bvkwmhzeisgjkjysjrl();
   private static boolean bdnrcvbifdrcwjccdzp;
   private static boolean bdmfelxunbqsjrvupkx;
   private static class_2535 besymswiezvvnobkxns;
   private static String bnfiksxhvqhbkefhdec = "Waiting for a successful multiplayer connection";

   private bxhalziuoxdqhqptgba() {
   }

   private static boolean active() {
      com.bulletclient.client.module.modules.donutsmp.bsxubcxqdnuuobulofm var0 = com.bulletclient.client.module.modules.donutsmp.bsxubcxqdnuuobulofm.bavktyrzigztxcfblwj();
      return var0 != null && var0.blnkycjhotsdbmeggss();
   }

   public static String status() {
      return bnfiksxhvqhbkefhdec;
   }

   public static void bobwzwehhhdsnmvhjhg() {
      blvoffouwjaafnwdxer.boeuauohhjeacolfyus();
      bdmfelxunbqsjrvupkx = false;
      bdnrcvbifdrcwjccdzp = false;
      besymswiezvvnobkxns = null;
      bnfiksxhvqhbkefhdec = "Reconnect cancelled";
   }

   public static void bucnaoslyiesmnlfxwy() {
      blvoffouwjaafnwdxer.bucnaoslyiesmnlfxwy();
      bnfiksxhvqhbkefhdec = "Waiting for a successful multiplayer connection";
      class_634 var0 = class_310.method_1551().method_1562();
      if (var0 != null) {
         bfxqezogxjgsojjjzvw(var0);
      }
   }

   public static void bfxqezogxjgsojjjzvw(class_634 var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.method_18854()) {
         if (active() && var0 != null && var1.method_1562() == var0 && var1.field_1724 != null && var1.field_1687 != null && !var1.method_1542()) {
            class_2535 var2 = var0.method_48296();
            class_642 var3 = var0.method_45734();
            if (var2 != null && var2.method_10758() && !var2.method_10756() && bkctflqpmnptkckehdv(var3)) {
               if (!blvoffouwjaafnwdxer.enabled()) {
                  blvoffouwjaafnwdxer.bucnaoslyiesmnlfxwy();
               }

               blvoffouwjaafnwdxer.benumylyzzmtucdkghr(var2, var3, var3.field_3761);
               bnfiksxhvqhbkefhdec = blvoffouwjaafnwdxer.bvsvwjffytlsvrsbrew()
                  ? "Automatic attempt used; choose a server manually to rearm"
                  : "Ready after a recognized connection loss";
            } else {
               blvoffouwjaafnwdxer.bqkygwxqiuclgvfqitn();
            }
         } else {
            blvoffouwjaafnwdxer.bqkygwxqiuclgvfqitn();
         }
      }
   }

   public static void bgwhwihbukxgcmfkmlw(class_2535 var0) {
      if (class_310.method_1551().method_18854()) {
         bdnrcvbifdrcwjccdzp = true;
         besymswiezvvnobkxns = var0;
      }
   }

   public static void bkctflqpmnptkckehdv(class_2535 var0, class_642 var1, class_9812 var2) {
      bkctflqpmnptkckehdv(var0, var1, var2, System.nanoTime());
   }

   static void bkctflqpmnptkckehdv(class_2535 var0, class_642 var1, class_9812 var2, long var3) {
      class_310 var5 = class_310.method_1551();
      if (var5.method_18854()) {
         boolean var6 = bdnrcvbifdrcwjccdzp && besymswiezvvnobkxns == var0;
         bdnrcvbifdrcwjccdzp = false;
         besymswiezvvnobkxns = null;
         if (var6
            && active()
            && var2 != null
            && var0 != null
            && !var0.method_10758()
            && !var0.method_10756()
            && !var5.method_1542()
            && var1 == blvoffouwjaafnwdxer.server()
            && benumylyzzmtucdkghr(var1)
            && var5.field_1687 == null
            && var5.field_1724 == null
            && var5.method_1562() == null
            && var5.field_1755 instanceof class_419) {
            boolean var7 = blvoffouwjaafnwdxer.bkctflqpmnptkckehdv(
               var0,
               var5.field_1755,
               bdyoawrbljahdmcyqqi(var2.comp_2853()),
               com.bulletclient.client.module.modules.donutsmp.bsxubcxqdnuuobulofm.bavktyrzigztxcfblwj().bmuaoffiowxmhcglmup(),
               var3
            );
            bnfiksxhvqhbkefhdec = var7 ? "Reconnect countdown; leaving this screen cancels it" : "No automatic retry for this disconnect";
         } else {
            blvoffouwjaafnwdxer.bqkygwxqiuclgvfqitn();
         }
      }
   }

   public static void bjbuqboszjjecjhwvtr(class_437 var0) {
      if (class_310.method_1551().method_18854() && !bdnrcvbifdrcwjccdzp && !bdmfelxunbqsjrvupkx) {
         boolean var1 = blvoffouwjaafnwdxer.bpblymqmeyxppliwbpb();
         blvoffouwjaafnwdxer.boywqhgueiwfaisthrc(var0);
         if (var1 && !blvoffouwjaafnwdxer.bpblymqmeyxppliwbpb()) {
            bnfiksxhvqhbkefhdec = "Navigation cancelled reconnect";
         }
      }
   }

   public static void bzgufiybidzwfpeknbq() {
      if (class_310.method_1551().method_18854() && !bdnrcvbifdrcwjccdzp && !bdmfelxunbqsjrvupkx) {
         blvoffouwjaafnwdxer.bqkygwxqiuclgvfqitn();
         bnfiksxhvqhbkefhdec = "Intentional disconnect; no automatic retry";
      }
   }

   public static void bsxroeysevekjqispwy() {
      if (class_310.method_1551().method_18854() && !bdmfelxunbqsjrvupkx) {
         blvoffouwjaafnwdxer.beodmluzlfnorjwliso();
         bnfiksxhvqhbkefhdec = "Waiting for successful connection";
      }
   }

   public static void tick() {
      bxanmmhnpahbrczmxmt(System.nanoTime());
   }

   static void bxanmmhnpahbrczmxmt(long var0) {
      class_310 var2 = class_310.method_1551();
      if (var2.method_18854()) {
         if (!active()) {
            bobwzwehhhdsnmvhjhg();
         } else {
            if (!blvoffouwjaafnwdxer.enabled()) {
               blvoffouwjaafnwdxer.bucnaoslyiesmnlfxwy();
            }

            if (bdnrcvbifdrcwjccdzp) {
               blvoffouwjaafnwdxer.bqkygwxqiuclgvfqitn();
               bdnrcvbifdrcwjccdzp = false;
               besymswiezvvnobkxns = null;
            } else {
               class_634 var3 = var2.method_1562();
               class_2535 var4 = var3 == null ? null : var3.method_48296();
               boolean var5 = blvoffouwjaafnwdxer.server() instanceof class_642 var6 && benumylyzzmtucdkghr(var6);
               boolean var14 = blvoffouwjaafnwdxer.bpblymqmeyxppliwbpb();
               bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv var15 = blvoffouwjaafnwdxer.bkctflqpmnptkckehdv(
                  var2.field_1755, var4, var2.field_1724 == null && var2.field_1687 == null, var5, var0
               );
               if (var15 == null) {
                  if (var14 && !blvoffouwjaafnwdxer.bpblymqmeyxppliwbpb()) {
                     bnfiksxhvqhbkefhdec = "Reconnect cancelled after context changed";
                  }
               } else {
                  bdmfelxunbqsjrvupkx = true;

                  try {
                     class_412.method_36877(var2.field_1755, var2, class_639.method_2950(var15.address()), (class_642)var15.server(), false, null);
                     bnfiksxhvqhbkefhdec = "One native reconnect attempt started";
                  } catch (RuntimeException var12) {
                     bnfiksxhvqhbkefhdec = "Native reconnect could not start; choose the server manually";
                  } finally {
                     bdmfelxunbqsjrvupkx = false;
                  }
               }
            }
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_642 var0) {
      return var0 != null
         && var0.method_55616() != class_8678.field_45610
         && var0.field_3761 != null
         && var0.field_3761.length() <= 512
         && class_639.method_36224(var0.field_3761);
   }

   private static boolean benumylyzzmtucdkghr(class_642 var0) {
      return bkctflqpmnptkckehdv(var0) && var0.field_3761.equals(blvoffouwjaafnwdxer.address());
   }

   static boolean bdyoawrbljahdmcyqqi(class_2561 var0) {
      if (var0 == null) {
         return false;
      } else {
         ArrayList var1 = new ArrayList();
         ArrayDeque var2 = new ArrayDeque();
         Set var3 = Collections.newSetFromMap(new IdentityHashMap());
         var2.add(var0);

         while (!var2.isEmpty()) {
            class_2561 var4 = (class_2561)var2.removeFirst();
            if (var3.add(var4)) {
               if (var3.size() > 32) {
                  return false;
               }

               if (var4.method_10851() instanceof class_2588 var5) {
                  var1.add(var5.method_11022());
                  Object[] var13 = var5.method_11023();
                  if (var13.length > 64) {
                     return false;
                  }

                  for (Object var10 : var13) {
                     if (var10 instanceof class_2561 var11) {
                        var2.add(var11);
                     }
                  }
               }

               List var12 = var4.method_10855();
               if (var12.size() + var2.size() > 64) {
                  return false;
               }

               var2.addAll(var12);
               if (var2.size() > 64) {
                  return false;
               }
            }
         }

         return blklinadntqrwjehngz.bvvjsfohvxmiundfxqx(var1, var0.method_10858(513));
      }
   }
}
