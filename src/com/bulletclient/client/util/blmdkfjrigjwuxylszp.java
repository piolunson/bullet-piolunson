package com.bulletclient.client.util;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_3610;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class blmdkfjrigjwuxylszp implements class_1922 {
   private final blmdkfjrigjwuxylszp.benumylyzzmtucdkghr bzdloshjzqbyuvjxoec;
   private final Map<class_2338, class_2680> bxtugqcotbaihfhgppv = new HashMap();
   private int bydvxlfbxhvzksiqkna;
   private boolean blepxfglmfsfpcjpjpt;

   public blmdkfjrigjwuxylszp(blmdkfjrigjwuxylszp.benumylyzzmtucdkghr var1, int var2) {
      if (var1 != null && var2 >= 1) {
         this.bzdloshjzqbyuvjxoec = var1;
         this.bydvxlfbxhvzksiqkna = var2;
      } else {
         throw new IllegalArgumentException("A source and positive read budget are required");
      }
   }

   public static blmdkfjrigjwuxylszp bkctflqpmnptkckehdv(final class_638 var0, int var1) {
      return new blmdkfjrigjwuxylszp(new blmdkfjrigjwuxylszp.benumylyzzmtucdkghr() {
         private class_2818 bsxpjigvdpogcwoeawd(class_2338 var1) {
            return var0.method_2935().method_2857(var1.method_10263() >> 4, var1.method_10260() >> 4, class_2806.field_12803, false);
         }

         @Override
         public class_2680 bzymntlblsnqldtneim(class_2338 var1) {
            class_2818 var2 = this.bsxpjigvdpogcwoeawd(var1);
            return var2 == null ? null : var2.method_8320(var1);
         }

         @Override
         public class_2586 bsyfbbcmziiejvzepzp(class_2338 var1) {
            class_2818 var2 = this.bsxpjigvdpogcwoeawd(var1);
            return var2 == null ? null : (class_2586)var2.method_12214().get(var1);
         }

         @Override
         public int height() {
            return var0.method_31605();
         }

         @Override
         public int minY() {
            return var0.method_31607();
         }
      }, var1);
   }

   public int byviptctimltojxntnq() {
      return this.bydvxlfbxhvzksiqkna;
   }

   private boolean bjqebmtiszaxvmkawpg() {
      if (this.bydvxlfbxhvzksiqkna == 0) {
         this.blepxfglmfsfpcjpjpt = true;
         return false;
      } else {
         this.bydvxlfbxhvzksiqkna--;
         return true;
      }
   }

   public class_2680 method_8320(class_2338 var1) {
      if (var1.method_10264() >= this.method_31607() && var1.method_10264() < (long)this.method_31607() + this.method_31605()) {
         if (!this.bxtugqcotbaihfhgppv.containsKey(var1)) {
            class_2680 var2 = this.bjqebmtiszaxvmkawpg() ? this.bzdloshjzqbyuvjxoec.bzymntlblsnqldtneim(var1) : null;
            this.bxtugqcotbaihfhgppv.put(var1.method_10062(), var2);
         }

         class_2680 var3 = (class_2680)this.bxtugqcotbaihfhgppv.get(var1);
         if (var3 == null) {
            this.blepxfglmfsfpcjpjpt = true;
            return class_2246.field_10124.method_9564();
         } else {
            return var3;
         }
      } else {
         return class_2246.field_10124.method_9564();
      }
   }

   public class_3610 method_8316(class_2338 var1) {
      return this.method_8320(var1).method_26227();
   }

   public class_2586 method_8321(class_2338 var1) {
      class_2680 var2 = this.method_8320(var1);
      if (!this.blepxfglmfsfpcjpjpt && this.bjqebmtiszaxvmkawpg()) {
         class_2586 var3 = this.bzdloshjzqbyuvjxoec.bsyfbbcmziiejvzepzp(var1);
         if (var2.method_31709() && var3 == null) {
            this.blepxfglmfsfpcjpjpt = true;
         }

         return var3;
      } else {
         return null;
      }
   }

   public int method_31605() {
      return this.bzdloshjzqbyuvjxoec.height();
   }

   public int method_31607() {
      return this.bzdloshjzqbyuvjxoec.minY();
   }

   public blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_243 var1, class_243 var2, class_3960 var3, class_1297 var4) {
      this.blepxfglmfsfpcjpjpt = false;
      if (bsnsgoscledcgljnroo(var1) && bsnsgoscledcgljnroo(var2) && !(var1.method_1025(var2) > 90000.0)) {
         class_3959 var5 = var4 == null
            ? new class_3959(var1, var2, var3, class_242.field_1348, class_3726.method_16194())
            : new class_3959(var1, var2, var3, class_242.field_1348, var4);
         if (var1.method_1025(var2) < 1.0E-10) {
            class_2338 var9 = class_2338.method_49638(var1);
            class_2680 var7 = this.method_8320(var9);
            if (this.blepxfglmfsfpcjpjpt) {
               return new blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.UNKNOWN, null);
            } else {
               class_265 var8 = var5.method_17748(var7, this, var9);
               return new blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(
                  !this.blepxfglmfsfpcjpjpt && var8.method_1110()
                     ? blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.CLEAR
                     : blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.UNKNOWN,
                  null
               );
            }
         } else {
            int[] var6 = new int[]{0};
            return (blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv)class_1922.method_17744(var1, var2, var5, (var4x, var5x) -> {
               if (++var6[0] > 1024) {
                  return new blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.UNKNOWN, null);
               } else {
                  class_2680 var6x = this.method_8320(var5x);
                  if (this.blepxfglmfsfpcjpjpt) {
                     return new blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.UNKNOWN, null);
                  } else {
                     class_265 var7x = var4x.method_17748(var6x, this, var5x);
                     if (this.blepxfglmfsfpcjpjpt) {
                        return new blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.UNKNOWN, null);
                     } else {
                        class_3965 var8x = var7x.method_1092(var1, var2, var5x);
                        return var8x == null ? null : new blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.BLOCKED, var8x);
                     }
                  }
               }
            }, var0 -> new blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.CLEAR, null));
         }
      } else {
         return new blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.UNKNOWN, null);
      }
   }

   private static boolean bsnsgoscledcgljnroo(class_243 var0) {
      return var0 != null && Double.isFinite(var0.field_1352) && Double.isFinite(var0.field_1351) && Double.isFinite(var0.field_1350);
   }

   public interface benumylyzzmtucdkghr {
      class_2680 bzymntlblsnqldtneim(class_2338 var1);

      class_2586 bsyfbbcmziiejvzepzp(class_2338 var1);

      int height();

      int minY();
   }

   public static enum bfxqezogxjgsojjjzvw {
      CLEAR,
      BLOCKED,
      UNKNOWN;
   }

   public record bkctflqpmnptkckehdv(blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw status, class_3965 hit) {
   }
}
