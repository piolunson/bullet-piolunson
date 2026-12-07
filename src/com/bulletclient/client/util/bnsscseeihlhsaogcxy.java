package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class bnsscseeihlhsaogcxy {
   private static final Pattern bkpxwxqrknshkuqoegq = Pattern.compile("§[0-9a-fk-orx]", 2);
   private static final Pattern biophhqjlqxgobcivnp = Pattern.compile("[A-Za-z][A-Za-z0-9]{0,47} \\(x[0-9]+(?:\\.[0-9]+)?\\)(?: [^\\r\\n]*)?");
   private static final Pattern brpjlcetvawywpfrryg = Pattern.compile(
      "Vulcan (?:>|») ([A-Za-z0-9_]{1,16}) failed (Scaffold \\((?:Limit|Acceleration)\\) x[0-9]+(?:\\.[0-9]+)?)", 2
   );
   private final int beodpkwjylgspelwwir;
   private final ArrayDeque<String> bcbvyrzorjrugcdivvj = new ArrayDeque();
   private final long bliqjkirvcfaoqxaltc = System.nanoTime();
   private long besudeemaatrifilgof;

   public bnsscseeihlhsaogcxy(int var1) {
      if (var1 < 1) {
         throw new IllegalArgumentException("capacity must be positive");
      } else {
         this.beodpkwjylgspelwwir = var1;
      }
   }

   public synchronized void bqvdvpmbaqjnapcphxm(String var1, String var2) {
      if (this.bcbvyrzorjrugcdivvj.size() == this.beodpkwjylgspelwwir) {
         this.bcbvyrzorjrugcdivvj.removeFirst();
      }

      this.bcbvyrzorjrugcdivvj
         .addLast(
            ++this.besudeemaatrifilgof
               + " +"
               + TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.bliqjkirvcfaoqxaltc)
               + "ms "
               + btewvctgzwuxdhjclwb(var1, 24)
               + " "
               + btewvctgzwuxdhjclwb(var2, 480)
         );
   }

   public synchronized List<String> bgqtryiycsrotboqiyi() {
      return List.copyOf(this.bcbvyrzorjrugcdivvj);
   }

   public static String bmxhdmsyyewusypwexs(String var0, String var1) {
      if (var0 != null && var1 != null && !var1.isEmpty() && var0.length() <= 512) {
         String var2 = bkpxwxqrknshkuqoegq.matcher(var0).replaceAll("");
         String var3 = "Grim » " + var1 + " failed ";
         if (!var2.startsWith(var3)) {
            return null;
         } else {
            String var4 = var2.substring(var3.length());
            return biophhqjlqxgobcivnp.matcher(var4).matches() ? btewvctgzwuxdhjclwb(var4, 240) : null;
         }
      } else {
         return null;
      }
   }

   public static String bprnrggxkjavxdbroxw(String var0, String var1) {
      if (var0 != null && var1 != null && !var1.isEmpty() && var0.length() <= 512) {
         Matcher var2 = brpjlcetvawywpfrryg.matcher(bkpxwxqrknshkuqoegq.matcher(var0).replaceAll(""));
         return var2.matches() && var2.group(1).equalsIgnoreCase(var1) ? btewvctgzwuxdhjclwb("Vulcan " + var2.group(2), 240) : null;
      } else {
         return null;
      }
   }

   public static String bdmvtagzavpyabgrtov(String var0, String var1) {
      String var2 = bmxhdmsyyewusypwexs(var0, var1);
      return var2 != null ? var2 : bprnrggxkjavxdbroxw(var0, var1);
   }

   public static String btewvctgzwuxdhjclwb(String var0, int var1) {
      String var2 = var0 == null ? "-" : var0.replace('\r', ' ').replace('\n', ' ').replace('\t', ' ');
      return var2.length() <= var1 ? var2 : var2.substring(0, var1 - 3) + "...";
   }
}
