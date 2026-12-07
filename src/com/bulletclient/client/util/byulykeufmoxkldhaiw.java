package com.bulletclient.client.util;

public final class byulykeufmoxkldhaiw {
   private static final String bdtdfbefdxrlcppkmag = "Vanilla / unknown";
   private static final ThreadLocal<byulykeufmoxkldhaiw.bkctflqpmnptkckehdv> bglzsrlrgmhrsobmktc = new ThreadLocal();
   private static Object bhhtcydqukhfciwanrl;
   private static Object bqdrdbribcrrrxydups;
   private static int bestaqvplspzugxasbz = -1;
   private static String bxuxjxfvcemhqzrmgob;

   private byulykeufmoxkldhaiw() {
   }

   public static byulykeufmoxkldhaiw.bkctflqpmnptkckehdv bjderaggywsykvvhajg(String var0) {
      byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var1 = (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv)bglzsrlrgmhrsobmktc.get();
      String var2 = bkctflqpmnptkckehdv(var1);
      String var3 = !var2.equals("Vanilla / unknown") && !var2.equals(var0) ? var2 + " > " + var0 : var0;
      byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var4 = new byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(var1, var0, var3);
      bglzsrlrgmhrsobmktc.set(var4);
      return var4;
   }

   private static String bkctflqpmnptkckehdv(byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var0) {
      return var0 == null ? "Vanilla / unknown" : var0.buzwgagqpxfluufulod;
   }

   public static String owner() {
      return bkctflqpmnptkckehdv((byulykeufmoxkldhaiw.bkctflqpmnptkckehdv)bglzsrlrgmhrsobmktc.get());
   }

   public static String btwockaufchpbzjhfrp(String var0) {
      byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var1 = (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv)bglzsrlrgmhrsobmktc.get();
      return bkctflqpmnptkckehdv(var1 != null && var0.equals(var1.bgrzivanpdguuevwsdb) ? var1.bqafuxkacxxogiichde : var1);
   }

   public static boolean batqmzqcbmuzfjtbnmu(String var0, String var1) {
      return var0 != null && (var0.equals(var1) || var0.startsWith(var1 + " > ") || var0.endsWith(" > " + var1) || var0.contains(" > " + var1 + " > "));
   }

   public static synchronized void bkctflqpmnptkckehdv(Object var0, Object var1, int var2, String var3) {
      bhhtcydqukhfciwanrl = var0;
      bqdrdbribcrrrxydups = var1;
      bestaqvplspzugxasbz = var2;
      bxuxjxfvcemhqzrmgob = var3;
   }

   public static synchronized String bssjifcbliuubueddkh(Object var0, Object var1, int var2) {
      String var3 = bhhtcydqukhfciwanrl == var0 && bqdrdbribcrrrxydups == var1 && bestaqvplspzugxasbz == var2 ? bxuxjxfvcemhqzrmgob : null;
      betqbtmzvvdkgfeyvpn();
      return var3 == null ? "Untracked selection" : var3;
   }

   public static synchronized void betqbtmzvvdkgfeyvpn() {
      bhhtcydqukhfciwanrl = null;
      bqdrdbribcrrrxydups = null;
      bestaqvplspzugxasbz = -1;
      bxuxjxfvcemhqzrmgob = null;
   }

   public static final class bkctflqpmnptkckehdv implements AutoCloseable {
      private final byulykeufmoxkldhaiw.bkctflqpmnptkckehdv bqafuxkacxxogiichde;
      private final String bgrzivanpdguuevwsdb;
      private final String buzwgagqpxfluufulod;
      private boolean bcfrhaceimsewmwuilb;

      private bkctflqpmnptkckehdv(byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var1, String var2, String var3) {
         this.bqafuxkacxxogiichde = var1;
         this.bgrzivanpdguuevwsdb = var2;
         this.buzwgagqpxfluufulod = var3;
      }

      public void close() {
         if (!this.bcfrhaceimsewmwuilb) {
            this.bcfrhaceimsewmwuilb = true;
            if (this.bqafuxkacxxogiichde == null) {
               byulykeufmoxkldhaiw.bglzsrlrgmhrsobmktc.remove();
            } else {
               byulykeufmoxkldhaiw.bglzsrlrgmhrsobmktc.set(this.bqafuxkacxxogiichde);
            }
         }
      }
   }
}
