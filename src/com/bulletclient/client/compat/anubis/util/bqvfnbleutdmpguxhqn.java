package com.bulletclient.client.compat.anubis.util;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2522;
import net.minecraft.class_2591;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_6880;
import net.minecraft.class_7923;

public final class bqvfnbleutdmpguxhqn {
   private static final btaomodwytqnozbssan bszarbxuwbplvuicpex = new btaomodwytqnozbssan();
   private static final LinkedHashSet<class_2338> bobqzplnccpedyxrvjk = new LinkedHashSet();
   private static Map<class_2338, bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv> brpgbqkpkaszjubugkp;
   private static int bjwirwqbezekgcvyzmn;
   private static int bzodrogkviwelnflhpo = 4096;
   private static boolean brgrfvgbqkfskwwcxpi;

   private bqvfnbleutdmpguxhqn() {
   }

   public static synchronized void bkctflqpmnptkckehdv(Object var0, String var1, String var2, int var3, int var4, int var5, String var6, String var7) {
      class_310 var8 = class_310.method_1551();
      if (var0 != null && var8.field_1687 == var0 && var6 != null && var7 != null) {
         long var9 = bszarbxuwbplvuicpex.epoch();
         long var11 = bszarbxuwbplvuicpex.bkctflqpmnptkckehdv(
            var0, new btaomodwytqnozbssan.bsxubcxqdnuuobulofm(var1 == null ? "session" : var1, var2 == null ? "unknown" : var2)
         );
         if (var9 != var11) {
            bobqzplnccpedyxrvjk.clear();
            bjwirwqbezekgcvyzmn++;
            brpgbqkpkaszjubugkp = null;
         }

         btaomodwytqnozbssan.bkctflqpmnptkckehdv var13 = bszarbxuwbplvuicpex.bkctflqpmnptkckehdv(
            var0, var11, new btaomodwytqnozbssan.bfxqezogxjgsojjjzvw(var3, var4, var5), var6, var7, System.nanoTime()
         );
         if (var13.result() != btaomodwytqnozbssan.bvvjsfohvxmiundfxqx.UNCHANGED) {
            brpgbqkpkaszjubugkp = null;
         }

         if (brgrfvgbqkfskwwcxpi && var13.result() == btaomodwytqnozbssan.bvvjsfohvxmiundfxqx.NEW) {
            class_2338 var14 = new class_2338(var3, var4, var5);
            bobqzplnccpedyxrvjk.remove(var14);
            bobqzplnccpedyxrvjk.add(var14);

            while (bobqzplnccpedyxrvjk.size() > bzodrogkviwelnflhpo) {
               bobqzplnccpedyxrvjk.remove(bobqzplnccpedyxrvjk.iterator().next());
            }
         }
      }
   }

   public static synchronized Map<class_2338, bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv> bmhjqmrllvgcwemakxc() {
      if (brpgbqkpkaszjubugkp == null) {
         LinkedHashMap var0 = new LinkedHashMap();

         for (btaomodwytqnozbssan.benumylyzzmtucdkghr var2 : bszarbxuwbplvuicpex.bgqtryiycsrotboqiyi()) {
            btaomodwytqnozbssan.bfxqezogxjgsojjjzvw var3 = var2.position();
            var0.put(
               new class_2338(var3.x(), var3.y(), var3.z()),
               new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(balpwbirdtcjsyomfzp(var2.typeId()), var2.typeId(), var2.snbt(), var2.fullTagRetained())
            );
         }

         brpgbqkpkaszjubugkp = Collections.unmodifiableMap(var0);
      }

      return brpgbqkpkaszjubugkp;
   }

   public static synchronized boolean contains(class_2338 var0) {
      return bszarbxuwbplvuicpex.bkctflqpmnptkckehdv(bgwhwihbukxgcmfkmlw(var0)) != null;
   }

   public static synchronized int bgyaegmefovrwsyzqoh() {
      return bjwirwqbezekgcvyzmn;
   }

   public static synchronized void bzkstwxwvmfnbzwwxya(boolean var0) {
      brgrfvgbqkfskwwcxpi = var0;
      if (!var0) {
         bobqzplnccpedyxrvjk.clear();
      }
   }

   public static synchronized class_2338 byeoiltwvdecfekynhv() {
      if (bobqzplnccpedyxrvjk.isEmpty()) {
         return null;
      } else {
         class_2338 var0 = (class_2338)bobqzplnccpedyxrvjk.iterator().next();
         bobqzplnccpedyxrvjk.remove(var0);
         return var0;
      }
   }

   public static synchronized void bupjcdexpmkvgzzrtxp() {
      btewvctgzwuxdhjclwb();
   }

   public static synchronized void btewvctgzwuxdhjclwb() {
      bszarbxuwbplvuicpex.bobwzwehhhdsnmvhjhg();
      bobqzplnccpedyxrvjk.clear();
      brpgbqkpkaszjubugkp = null;
      bjwirwqbezekgcvyzmn++;
   }

   public static synchronized void brtrqdjaojhkiehriqq(int var0, int var1, int var2) {
      bszarbxuwbplvuicpex.brtrqdjaojhkiehriqq(var0, var1, var2);
      bzodrogkviwelnflhpo = var0;

      while (bobqzplnccpedyxrvjk.size() > var0) {
         bobqzplnccpedyxrvjk.remove(bobqzplnccpedyxrvjk.iterator().next());
      }

      brpgbqkpkaszjubugkp = null;
      bjwirwqbezekgcvyzmn++;
   }

   public static synchronized void bkctflqpmnptkckehdv(Object var0, int var1, int var2) {
      if (class_310.method_1551().field_1687 == var0) {
         bszarbxuwbplvuicpex.bqvfnbleutdmpguxhqn(var1, var2);
         bobqzplnccpedyxrvjk.removeIf(var2x -> Math.floorDiv(var2x.method_10263(), 16) == var1 && Math.floorDiv(var2x.method_10260(), 16) == var2);
         brpgbqkpkaszjubugkp = null;
         bjwirwqbezekgcvyzmn++;
      }
   }

   public static synchronized int blszfmtbgdcevnfoakn() {
      return bszarbxuwbplvuicpex.size();
   }

   public static synchronized int bvqwdtlzzeraxzqbvov() {
      return bszarbxuwbplvuicpex.biqutwtcazklehpuavf();
   }

   private static btaomodwytqnozbssan.bfxqezogxjgsojjjzvw bgwhwihbukxgcmfkmlw(class_2338 var0) {
      return new btaomodwytqnozbssan.bfxqezogxjgsojjjzvw(var0.method_10263(), var0.method_10264(), var0.method_10260());
   }

   public static class_2248 benumylyzzmtucdkghr(class_2591<?> var0) {
      class_2960 var1 = class_7923.field_41181.method_10221(var0);
      return var1 == null ? class_2246.field_10124 : balpwbirdtcjsyomfzp(var1.toString());
   }

   private static class_2248 balpwbirdtcjsyomfzp(String var0) {
      class_2960 var1;
      try {
         var1 = class_2960.method_60654(var0);
      } catch (RuntimeException var4) {
         return class_2246.field_10124;
      }

      String var2 = var1.method_12832();

      return switch (var2) {
         case "mob_spawner" -> class_2246.field_10260;
         case "piston" -> class_2246.field_10008;
         case "sign" -> class_2246.field_10121;
         case "hanging_sign" -> class_2246.field_40262;
         case "skull" -> class_2246.field_10481;
         case "banner" -> class_2246.field_10154;
         case "bed" -> class_2246.field_10069;
         case "brushable_block" -> class_2246.field_42728;
         default -> (class_2248)class_7923.field_41175.method_10223(var1).map(class_6880::comp_349).orElse(class_2246.field_10124);
      };
   }

   public record bkctflqpmnptkckehdv(class_2248 block, String typeId, String snbt, boolean fullTagRetained) {
      public class_2487 tag() {
         if (this.fullTagRetained && !this.snbt.isBlank() && !this.snbt.equals("{}")) {
            try {
               return class_2522.method_67315(this.snbt);
            } catch (CommandSyntaxException var2) {
               return null;
            }
         } else {
            return null;
         }
      }
   }
}
