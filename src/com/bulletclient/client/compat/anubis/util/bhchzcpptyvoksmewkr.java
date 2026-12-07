package com.bulletclient.client.compat.anubis.util;

import com.mojang.brigadier.suggestion.Suggestion;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2596;
import net.minecraft.class_2639;
import net.minecraft.class_2805;
import net.minecraft.class_310;
import net.minecraft.class_634;

@Environment(EnvType.CLIENT)
public final class bhchzcpptyvoksmewkr {
   public static final bhchzcpptyvoksmewkr bokasixbejnklqzddai = new bhchzcpptyvoksmewkr();
   private static final int bmjghhekunulqzlslkm = 0;
   private static final long bxhjeeqjiwyydpgiedq = 15000L;
   private static final long bmbuiwatpyugcusuodv = 4000L;
   private static final Object bnpqnsujpczjpagmjbj = new Object();
   private final Object btfdkxzhsyypjxsiccz = new Object();
   private final LinkedList<bhchzcpptyvoksmewkr.benumylyzzmtucdkghr> bujarrxxprymthbvsmd = new LinkedList();
   private final Map<Integer, bhchzcpptyvoksmewkr.benumylyzzmtucdkghr> bbhopexoqipdmbibyna = new HashMap();
   private Object bssjifcbliuubueddkh;
   private int bavktyrzigztxcfblwj = 1;
   private boolean bmuaoffiowxmhcglmup;
   private boolean bsetvqrojatgkyhqile;

   private bhchzcpptyvoksmewkr() {
   }

   public static void btpkmxecjrciiqegmmu() {
      if (!bokasixbejnklqzddai.bsetvqrojatgkyhqile) {
         bokasixbejnklqzddai.bsetvqrojatgkyhqile = true;
         com.bulletclient.client.compat.anubis.event.impl.bssjifcbliuubueddkh.TYPE
            .bkctflqpmnptkckehdv(bhchzcpptyvoksmewkr.class, var0 -> bokasixbejnklqzddai.bhchzcpptyvoksmewkr(var0.bvnzeoacxveukyzsydh));
         com.bulletclient.client.compat.anubis.event.impl.bvgzgwrclrwtmyyzdmz.TYPE.bkctflqpmnptkckehdv(bhchzcpptyvoksmewkr.class, var0 -> {
            if (bokasixbejnklqzddai.btktsyzjpevueiiqpxe(var0.bvnzeoacxveukyzsydh)) {
               var0.bvvjsfohvxmiundfxqx(true);
            }
         });
      }
   }

   public int bkctflqpmnptkckehdv(Object var1, String var2, bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv var3) {
      class_634 var5 = class_310.method_1551().method_1562();
      if (var5 != null && var1 != null && var2 != null) {
         Object var6 = this.btfdkxzhsyypjxsiccz;
         bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var4;
         synchronized (var6) {
            this.benumylyzzmtucdkghr(var5);
            int var8 = this.bavktyrzigztxcfblwj++;
            if (this.bavktyrzigztxcfblwj == Integer.MAX_VALUE) {
               this.bavktyrzigztxcfblwj = 1;
            }

            var4 = new bhchzcpptyvoksmewkr.benumylyzzmtucdkghr(
               var8, var1, bepdoysokkaokjgcnpg(var2), System.currentTimeMillis(), var3 == bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.BOTH ? 2 : 1
            );
            this.bujarrxxprymthbvsmd.addLast(var4);
            this.bbhopexoqipdmbibyna.put(var8, var4);
         }

         this.bmuaoffiowxmhcglmup = true;

         byte var10;
         try {
            if (var3 != bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.BARE) {
               var5.method_52787(new class_2805(0, "/" + var2));
            }

            if (var3 != bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.SLASH) {
               var5.method_52787(new class_2805(0, var2));
            }

            return var4.bpocgqojherytvwfmxw;
         } catch (RuntimeException var17) {
            Object var20 = this.btfdkxzhsyypjxsiccz;
            synchronized (var20) {
               this.bujarrxxprymthbvsmd.remove(var4);
               this.bbhopexoqipdmbibyna.remove(var4.bpocgqojherytvwfmxw);
            }

            byte var9 = -1;
            var10 = var9;
         } finally {
            this.bmuaoffiowxmhcglmup = false;
         }

         return var10;
      } else {
         return -1;
      }
   }

   public List<String> bxncoqjatpdqxpxgouc(int var1) {
      Object var2 = this.btfdkxzhsyypjxsiccz;
      synchronized (var2) {
         bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var4 = (bhchzcpptyvoksmewkr.benumylyzzmtucdkghr)this.bbhopexoqipdmbibyna.get(var1);
         return var4 != null && !var4.bvgcwihlpcyepshfaon ? var4.bkhrarxwflnakigjrqi : null;
      }
   }

   public void bxdqzobyltkxlokvcvp(int var1) {
      Object var2 = this.btfdkxzhsyypjxsiccz;
      synchronized (var2) {
         bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var4 = (bhchzcpptyvoksmewkr.benumylyzzmtucdkghr)this.bbhopexoqipdmbibyna.remove(var1);
         if (var4 != null) {
            var4.bvgcwihlpcyepshfaon = true;
            if (!var4.bpblymqmeyxppliwbpb()) {
               this.bujarrxxprymthbvsmd.remove(var4);
            }
         }
      }
   }

   public void btewvctgzwuxdhjclwb(long var1) {
      Object var3 = this.btfdkxzhsyypjxsiccz;
      synchronized (var3) {
         this.bmmkgxmjvlxlvmqsszn(var1);
      }
   }

   public void bhxqotgssmnhsolyerz(Object var1) {
      Object var2 = this.btfdkxzhsyypjxsiccz;
      synchronized (var2) {
         Iterator var4 = this.bujarrxxprymthbvsmd.iterator();

         while (var4.hasNext()) {
            bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var5 = (bhchzcpptyvoksmewkr.benumylyzzmtucdkghr)var4.next();
            if (var5.bcexpwcxdibetzwfusg == var1) {
               var5.bvgcwihlpcyepshfaon = true;
               this.bbhopexoqipdmbibyna.remove(var5.bpocgqojherytvwfmxw);
               if (!var5.bpblymqmeyxppliwbpb()) {
                  var4.remove();
               }
            }
         }
      }
   }

   public void btewvctgzwuxdhjclwb() {
      synchronized (this.btfdkxzhsyypjxsiccz) {
         this.bssjifcbliuubueddkh = null;
         this.bujarrxxprymthbvsmd.clear();
         this.bbhopexoqipdmbibyna.clear();
         this.bmuaoffiowxmhcglmup = false;
      }
   }

   private void bhchzcpptyvoksmewkr(class_2596<?> var1) {
      if (!this.bmuaoffiowxmhcglmup && var1 instanceof class_2805 var2) {
         class_634 var3 = class_310.method_1551().method_1562();
         Object var4 = this.btfdkxzhsyypjxsiccz;
         synchronized (var4) {
            this.benumylyzzmtucdkghr(var3);
            this.bujarrxxprymthbvsmd
               .addLast(
                  new bhchzcpptyvoksmewkr.benumylyzzmtucdkghr(0, bnpqnsujpczjpagmjbj, bepdoysokkaokjgcnpg(var2.method_12148()), System.currentTimeMillis(), 1)
               );
         }
      }
   }

   private boolean btktsyzjpevueiiqpxe(class_2596<?> var1) {
      if (!(var1 instanceof class_2639 var2)) {
         return false;
      } else {
         ArrayList var3 = new ArrayList();

         for (Suggestion var5 : var2.method_11397().getList()) {
            String var6 = var5.getText();
            if (var6 != null && !var6.isBlank()) {
               var3.add(var6.trim());
            }
         }

         String var14 = var3.isEmpty() ? "" : bcychykbhkvhpabaqdh((String)var3.get(0));
         String var15 = var3.isEmpty() ? "" : bcychykbhkvhpabaqdh((String)var3.get(var3.size() - 1));
         Object var16 = this.btfdkxzhsyypjxsiccz;
         synchronized (var16) {
            this.bmmkgxmjvlxlvmqsszn(System.currentTimeMillis());
            bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var9 = null;

            for (bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var11 : this.bujarrxxprymthbvsmd) {
               if (var11.bpblymqmeyxppliwbpb()
                  && (var3.isEmpty() || var14.startsWith(var11.bbeazrmhgnehwajxfea) && var15.startsWith(var11.bbeazrmhgnehwajxfea))) {
                  var9 = var11;
                  break;
               }
            }

            if (var9 == null) {
               return false;
            } else {
               Iterator var17 = this.bujarrxxprymthbvsmd.iterator();

               bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var8;
               while (var17.hasNext() && (var8 = (bhchzcpptyvoksmewkr.benumylyzzmtucdkghr)var17.next()) != var9) {
                  if (var8.bpblymqmeyxppliwbpb()) {
                     var8.bmwxojfbqmqbaqffndq = var8.biogetctwkpubeqvxyy;
                     if (var8.bcexpwcxdibetzwfusg == bnpqnsujpczjpagmjbj || var8.bvgcwihlpcyepshfaon) {
                        var17.remove();
                     }
                  }
               }

               var9.bmwxojfbqmqbaqffndq++;
               if (var3.isEmpty() || var9.bkhrarxwflnakigjrqi != null && !var9.bkhrarxwflnakigjrqi.isEmpty()) {
                  if (var9.bkhrarxwflnakigjrqi == null && !var9.bpblymqmeyxppliwbpb()) {
                     var9.bkhrarxwflnakigjrqi = List.of();
                  }
               } else {
                  var9.bkhrarxwflnakigjrqi = List.copyOf(var3);
               }

               if (!var9.bpblymqmeyxppliwbpb() && (var9.bcexpwcxdibetzwfusg == bnpqnsujpczjpagmjbj || var9.bvgcwihlpcyepshfaon)) {
                  this.bujarrxxprymthbvsmd.remove(var9);
               }

               return var9.bcexpwcxdibetzwfusg != bnpqnsujpczjpagmjbj;
            }
         }
      }
   }

   private void benumylyzzmtucdkghr(class_634 var1) {
      if (var1 != this.bssjifcbliuubueddkh) {
         this.bssjifcbliuubueddkh = var1;
         this.bujarrxxprymthbvsmd.clear();
         this.bbhopexoqipdmbibyna.clear();
      }
   }

   private void bmmkgxmjvlxlvmqsszn(long var1) {
      Iterator var3 = this.bujarrxxprymthbvsmd.iterator();

      while (var3.hasNext()) {
         bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var4 = (bhchzcpptyvoksmewkr.benumylyzzmtucdkghr)var3.next();
         long var5 = var1 - var4.bihhsiwkhnukvxpghgj;
         if (var5 > 15000L || var4.bcexpwcxdibetzwfusg == bnpqnsujpczjpagmjbj && var5 > 4000L) {
            var3.remove();
            if (var4.bcexpwcxdibetzwfusg != bnpqnsujpczjpagmjbj) {
               this.bbhopexoqipdmbibyna.remove(var4.bpocgqojherytvwfmxw, var4);
            }
         }
      }
   }

   static String bepdoysokkaokjgcnpg(String var0) {
      String var2 = var0 == null ? "" : var0.trim();
      if (var2.startsWith("/")) {
         var2 = var2.substring(1);
      }

      int var1;
      var2 = (var1 = var2.lastIndexOf(32)) >= 0 ? var2.substring(var1 + 1) : "";
      return bylqppvrivjcegolaag(var2).toLowerCase(Locale.ROOT);
   }

   public static String bcychykbhkvhpabaqdh(String var0) {
      String var1 = var0.replaceAll("§.", "").trim();
      int var2 = var1.lastIndexOf(32);
      if (var2 >= 0) {
         var1 = var1.substring(var2 + 1);
      }

      var1 = var1.replaceAll("^[\"']|[\"']$", "");
      return bylqppvrivjcegolaag(var1).toLowerCase(Locale.ROOT);
   }

   private static String bylqppvrivjcegolaag(String var0) {
      int var1 = 0;

      while (var1 < var0.length() && var0.charAt(var1) == '.') {
         var1++;
      }

      return var0.substring(var1);
   }

   @Environment(EnvType.CLIENT)
   private static final class benumylyzzmtucdkghr {
      final int bpocgqojherytvwfmxw;
      final Object bcexpwcxdibetzwfusg;
      final String bbeazrmhgnehwajxfea;
      final long bihhsiwkhnukvxpghgj;
      final int biogetctwkpubeqvxyy;
      int bmwxojfbqmqbaqffndq;
      List<String> bkhrarxwflnakigjrqi;
      boolean bvgcwihlpcyepshfaon;

      benumylyzzmtucdkghr(int var1, Object var2, String var3, long var4, int var6) {
         this.bpocgqojherytvwfmxw = var1;
         this.bcexpwcxdibetzwfusg = var2;
         this.bbeazrmhgnehwajxfea = var3;
         this.bihhsiwkhnukvxpghgj = var4;
         this.biogetctwkpubeqvxyy = var6;
      }

      boolean bpblymqmeyxppliwbpb() {
         return this.bmwxojfbqmqbaqffndq < this.biogetctwkpubeqvxyy;
      }
   }

   @Environment(EnvType.CLIENT)
   public static enum bkctflqpmnptkckehdv {
      BOTH,
      SLASH,
      BARE;
   }
}
