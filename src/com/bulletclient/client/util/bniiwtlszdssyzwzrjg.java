package com.bulletclient.client.util;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

public final class bniiwtlszdssyzwzrjg {
   public static final long bniallxpwypbekxmqjk = 1000000000L;
   public static final int bcdwaskkpeamhqzcycm = 8;
   private static final int bivtrdqlzsbqfewldvi = 160;
   private static final int bcqhnfcritzqmshzhep = 240;
   private final Map<String, String> bokpfkmjvsbnobcucjz = new LinkedHashMap();
   private String brbzawaotvksvowmlqo;
   private long btgvtoroposomloyplr;
   private long brzzcclslrxpiyyxwmy;
   private boolean bspmcuswmdbaivqmybh;
   private boolean briuwpohrozojrnvrga;
   private int brrwkgqcwystvpfqcgz;

   public void bkctflqpmnptkckehdv(String var1, int var2, long var3, Supplier<String> var5) {
      this.bbcajhubpjjjivgrnqs(var3);
      String var6 = (String)Objects.requireNonNullElse(var1, "Unknown state");
      if (!var6.equals(this.brbzawaotvksvowmlqo)) {
         this.brbzawaotvksvowmlqo = var6;
         String var7 = "[tick " + var2 + "] " + btewvctgzwuxdhjclwb(var6, 160) + " | " + btewvctgzwuxdhjclwb((String)var5.get(), 240);
         if (!this.bokpfkmjvsbnobcucjz.containsKey(var6) && this.bokpfkmjvsbnobcucjz.size() == 8) {
            this.bokpfkmjvsbnobcucjz.remove(this.bokpfkmjvsbnobcucjz.keySet().iterator().next());
            if (this.brrwkgqcwystvpfqcgz < Integer.MAX_VALUE) {
               this.brrwkgqcwystvpfqcgz++;
            }
         }

         this.bokpfkmjvsbnobcucjz.put(var6, var7);
      }
   }

   public String byqzdheuyjzuyzckwpi(long var1) {
      this.bbcajhubpjjjivgrnqs(var1);
      if (!this.bokpfkmjvsbnobcucjz.isEmpty() && (!this.briuwpohrozojrnvrga || var1 - this.brzzcclslrxpiyyxwmy >= 1000000000L)) {
         String var3 = (String)this.bokpfkmjvsbnobcucjz.keySet().iterator().next();
         String var4 = (String)this.bokpfkmjvsbnobcucjz.remove(var3);
         if (this.brrwkgqcwystvpfqcgz > 0) {
            var4 = var4 + " | " + this.brrwkgqcwystvpfqcgz + " earlier state changes omitted";
            this.brrwkgqcwystvpfqcgz = 0;
         }

         this.brzzcclslrxpiyyxwmy = var1;
         this.briuwpohrozojrnvrga = true;
         return var4;
      } else {
         return null;
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bokpfkmjvsbnobcucjz.clear();
      this.brbzawaotvksvowmlqo = null;
      this.bspmcuswmdbaivqmybh = false;
      this.briuwpohrozojrnvrga = false;
      this.brrwkgqcwystvpfqcgz = 0;
   }

   private void bbcajhubpjjjivgrnqs(long var1) {
      if (this.bspmcuswmdbaivqmybh && var1 < this.btgvtoroposomloyplr) {
         this.bobwzwehhhdsnmvhjhg();
      }

      this.btgvtoroposomloyplr = var1;
      this.bspmcuswmdbaivqmybh = true;
   }

   private static String btewvctgzwuxdhjclwb(String var0, int var1) {
      String var2 = (String)Objects.requireNonNullElse(var0, "");
      return var2.length() <= var1 ? var2 : var2.substring(0, var1 - 3) + "...";
   }
}
