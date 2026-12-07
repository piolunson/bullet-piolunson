package com.bulletclient.client.compat.anubis.util.netherite;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2596;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2672;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5321;
import net.minecraft.class_638;
import net.minecraft.class_7134;
import net.minecraft.class_7924;

@Environment(EnvType.CLIENT)
public final class benumylyzzmtucdkghr {
   static final int bznwknsgfganuuzjibi = 512;
   private static final int bdylezwuwgyixaczpdu = class_2248.method_9507(class_2246.field_22109.method_9564());
   private static final class_5321<class_1937> bbvnkmpckxszgwaslmw = class_5321.method_29179(
      class_7924.field_41223, class_2960.method_60655("worlds", "smp_nether")
   );
   private static final Set<com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv> bfkbzgtegxhnsnyeacw = new LinkedHashSet();
   private static WeakReference<class_638> bmrcytobqaglownnluo = new WeakReference(null);
   private static class_5321<class_1937> byfopirkegejizxbdzm;
   private static com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.benumylyzzmtucdkghr bzoooktrkhvsjfvtdsr;
   private static com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw bvrbnszwxpshwskqfgn;

   private benumylyzzmtucdkghr() {
   }

   public static void bdyoawrbljahdmcyqqi(class_2596<?> var0) {
      class_638 var1 = class_310.method_1551().field_1687;
      if (var1 != null && bvgzgwrclrwtmyyzdmz(var1)) {
         if (var0 instanceof class_2672 var2) {
            bqvfnbleutdmpguxhqn(var1);

            for (int var4 : com.bulletclient.client.compat.anubis.util.netherite.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               var2.method_38598(), var1.method_32890(), var1.method_32891(), bdylezwuwgyixaczpdu
            )) {
               bfxqezogxjgsojjjzvw(
                  new com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(
                     var2.method_11523(), var2.method_11524(), var4
                  )
               );
            }
         } else if (var0 instanceof class_2626 var5) {
            bfxqezogxjgsojjjzvw(var5.method_11309(), var5.method_11308());
         } else if (var0 instanceof class_2637 var6) {
            var6.method_30621(com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr::bfxqezogxjgsojjjzvw);
         }
      }
   }

   private static void bfxqezogxjgsojjjzvw(class_2338 var0, class_2680 var1) {
      if (class_2248.method_9507(var1) == bdylezwuwgyixaczpdu) {
         if (bvrbnszwxpshwskqfgn != null) {
            bvrbnszwxpshwskqfgn.onRevealed(var0.method_10062());
         }

         bfkbzgtegxhnsnyeacw.remove(
            new com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(
               var0.method_10263() >> 4, var0.method_10260() >> 4, var0.method_10264() >> 4
            )
         );
      }
   }

   private static void bfxqezogxjgsojjjzvw(com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var0) {
      if (!bfkbzgtegxhnsnyeacw.contains(var0)) {
         if (bfkbzgtegxhnsnyeacw.size() >= 512) {
            Iterator var1 = bfkbzgtegxhnsnyeacw.iterator();
            var1.next();
            var1.remove();
         }

         bfkbzgtegxhnsnyeacw.add(var0);
         if (bzoooktrkhvsjfvtdsr != null) {
            bzoooktrkhvsjfvtdsr.onCandidate(var0);
         }
      }
   }

   private static void bqvfnbleutdmpguxhqn(class_638 var0) {
      class_5321 var1 = var0.method_27983();
      if (var0 != bmrcytobqaglownnluo.get() || !var1.equals(byfopirkegejizxbdzm)) {
         bfkbzgtegxhnsnyeacw.clear();
         bmrcytobqaglownnluo = new WeakReference(var0);
         byfopirkegejizxbdzm = var1;
      }
   }

   public static boolean bvgzgwrclrwtmyyzdmz(class_638 var0) {
      class_5321 var1 = var0.method_27983();
      return var1 == class_1937.field_25180 || bbvnkmpckxszgwaslmw.equals(var1) || var0.method_40134().method_40225(class_7134.field_37667);
   }

   public static List<com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv> bgqtryiycsrotboqiyi() {
      return class_310.method_1551().field_1687 != bmrcytobqaglownnluo.get() ? List.of() : List.copyOf(bfkbzgtegxhnsnyeacw);
   }

   public static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.benumylyzzmtucdkghr var0) {
      bzoooktrkhvsjfvtdsr = var0;
   }

   public static void btewvctgzwuxdhjclwb() {
      bfkbzgtegxhnsnyeacw.clear();
      bmrcytobqaglownnluo = new WeakReference(null);
      byfopirkegejizxbdzm = null;
   }

   public static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw var0) {
      bvrbnszwxpshwskqfgn = var0;
   }

   @FunctionalInterface
   @Environment(EnvType.CLIENT)
   public interface benumylyzzmtucdkghr {
      void onCandidate(com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var1);
   }

   @FunctionalInterface
   @Environment(EnvType.CLIENT)
   public interface bfxqezogxjgsojjjzvw {
      void onRevealed(class_2338 var1);
   }

   @Environment(EnvType.CLIENT)
   public record bkctflqpmnptkckehdv(int chunkX, int chunkZ, int sectionY) {
   }
}
