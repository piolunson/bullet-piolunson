package com.bulletclient.client.util;

public final class bhjfvyxsgudcgswdbor {
   public static final String bzetrntenpoflfckvtf = "Lens";
   public static final int bzmafutvjtjnyjgacna = 4;

   private bhjfvyxsgudcgswdbor() {
   }

   public static String[] bjmgdewlwmelijbjdhk() {
      return new String[]{
         "Lens",
         "Soft Pulse",
         "Twin Ripple",
         "Bloom",
         balwrixlgbbrjfkglna.bkctflqpmnptkckehdv.PULSE_RING.label(),
         balwrixlgbbrjfkglna.bkctflqpmnptkckehdv.ORBIT.label(),
         balwrixlgbbrjfkglna.bkctflqpmnptkckehdv.SPARK_BURST.label()
      };
   }

   public static boolean bwjlffzemnhnupsisbb(int var0) {
      return var0 < 4;
   }

   public static balwrixlgbbrjfkglna.bkctflqpmnptkckehdv bxjghkznnnepmfnhrcp(int var0) {
      return balwrixlgbbrjfkglna.bkctflqpmnptkckehdv.values()[var0 - 4];
   }

   public static int bhapaoucoksdlnuxexu(String var0) {
      String[] var1 = bjmgdewlwmelijbjdhk();

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2].equals(var0)) {
            return var2;
         }
      }

      return 0;
   }
}
