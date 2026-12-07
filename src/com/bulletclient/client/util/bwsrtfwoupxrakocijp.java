package com.bulletclient.client.util;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3489;
import net.minecraft.class_7923;
import net.minecraft.class_9304;
import net.minecraft.class_9334;

public final class bwsrtfwoupxrakocijp {
   private bwsrtfwoupxrakocijp() {
   }

   public static int bzasaihdbjxonxhsoky(class_1799 var0) {
      return var0.method_58657().method_57541() + ((class_9304)var0.method_58695(class_9334.field_49643, class_9304.field_49385)).method_57541();
   }

   public static boolean bxlrbwggitbjmynjyzm(class_1799 var0) {
      return var0.method_31573(class_3489.field_48303)
         || var0.method_31573(class_3489.field_48305)
         || var0.method_31573(class_3489.field_48306)
         || var0.method_31573(class_3489.field_48311)
         || var0.method_31573(class_3489.field_48313)
         || var0.method_31573(class_3489.field_50109)
         || var0.method_31574(class_1802.field_8833)
         || var0.method_31574(class_1802.field_8255)
         || var0.method_31574(class_1802.field_8547);
   }

   public static boolean bqxsflxqfxassmhtdkz(class_1799 var0) {
      if (var0.method_7932().ordinal() <= 0 && bzasaihdbjxonxhsoky(var0) <= 0) {
         String var1 = class_7923.field_41178.method_10221(var0.method_7909()).method_12832();
         return var1.startsWith("diamond_")
            || var1.startsWith("netherite_")
            || var0.method_31574(class_1802.field_8477)
            || var0.method_31574(class_1802.field_8687)
            || var0.method_31574(class_1802.field_22021)
            || var0.method_31574(class_1802.field_22019)
            || var0.method_31574(class_1802.field_8815)
            || var0.method_31574(class_1802.field_8695)
            || var0.method_31574(class_1802.field_8620)
            || var0.method_31574(class_1802.field_8494)
            || var0.method_31574(class_1802.field_8773)
            || var0.method_31574(class_1802.field_8833)
            || var0.method_31574(class_1802.field_49814)
            || var0.method_31574(class_1802.field_8547);
      } else {
         return true;
      }
   }

   public static int bxanmmhnpahbrczmxmt(class_1799 var0) {
      return var0.method_7932().ordinal() * 20
         + (bqxsflxqfxassmhtdkz(var0) ? 12 : 0)
         + (bzasaihdbjxonxhsoky(var0) > 0 ? 8 : 0)
         + (bxlrbwggitbjmynjyzm(var0) ? 3 : 0);
   }

   public static double bppcmjrmxvophcgjrur(class_1799 var0) {
      return var0.method_7963() && var0.method_7936() > 0 ? Math.max(0.0, Math.min(1.0, 1.0 - (double)var0.method_7919() / var0.method_7936())) : -1.0;
   }

   public static final class bkctflqpmnptkckehdv {
      private final class_1799 byhnzubvlokwpvenhbd;
      private final int bkhudkepezkhcxpcqxo;

      public bkctflqpmnptkckehdv(class_1799 var1) {
         if (var1 != null && !var1.method_7960()) {
            this.byhnzubvlokwpvenhbd = var1.method_7972();
            this.byhnzubvlokwpvenhbd.method_7939(1);
            this.bkhudkepezkhcxpcqxo = 31 * System.identityHashCode(var1.method_7909()) + this.byhnzubvlokwpvenhbd.method_57353().hashCode();
         } else {
            throw new IllegalArgumentException("A nonempty item stack is required");
         }
      }

      public boolean matches(class_1799 var1) {
         return class_1799.method_31577(this.byhnzubvlokwpvenhbd, var1);
      }

      public int hashCode() {
         return this.bkhudkepezkhcxpcqxo;
      }

      public boolean equals(Object var1) {
         return var1 instanceof bwsrtfwoupxrakocijp.bkctflqpmnptkckehdv var2 && this.matches(var2.byhnzubvlokwpvenhbd);
      }
   }
}
