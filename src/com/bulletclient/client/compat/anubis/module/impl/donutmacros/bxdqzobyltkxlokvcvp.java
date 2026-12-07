package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiPredicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_465;
import net.minecraft.class_634;
import net.minecraft.class_746;
import net.minecraft.class_7923;

@Environment(EnvType.CLIENT)
final class bxdqzobyltkxlokvcvp {
   private static final int bizvfmlicpqyixyhqcs = 36;
   private static final int besrbxfdnexzzfplesg = 53;
   private static final int brbphwuxvzrejvpqcht = 3;
   private static final int bzkecvsdphfiqnonpeb = 2;
   private static final int bzxayshlnzjzacvmyyg = 3;
   private static final long bvozufibupnndvepbak = 500L;
   private static final long baslxqtbkepyphpwjjd = 4000L;
   private static final long bxxhuszjztcszgrpirm = 10000L;
   private static final long bjxvduzzcyvasswkmpr = 5000L;
   private static final long bmrhtfjujbquturpcdb = 30000L;
   private static final long bzmmvxvqrryvwvunfhn = 900L;
   private static final long bmrtyibdwjtszvdadbq = 250L;
   private static final long brhyyfchgvluivwlrqa = 600000L;
   private final com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv bhiahlkuxawmfsfppjs;
   private final com.bulletclient.client.compat.anubis.module.setting.btewvctgzwuxdhjclwb bxbnogimqepjhflxfya;
   private final BiPredicate<Integer, class_1799> bqqjhdyaixjmvawutgo;
   private final Runnable bwtylknzwynomwmcrqo;
   private bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv bgkamfmsfoxhdursffl = bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.IDLE;
   private long btmyasqaxzyhiihgehx;
   private long bqhcxaslpblamfqumtx;
   private long bzdootienzanymryyoj;
   private boolean blizssiovurkcsxdehx;
   private long bhjizpbtgdzhfwbudto;
   private int bthejmyfjdfvbirxtll;
   private int bybgkqyjmjokooclfrn = -1;
   private int btkkqvyjwrkjwnnczkz;
   private final Map<class_1792, Integer> bgehwuxvimjtiepbvaf = new LinkedHashMap();
   private final Map<class_1792, Integer> bltmcbrvzixlvyobvnw = new HashMap();
   private final Map<class_1792, Long> bghjbgbiitwekhvbfua = new HashMap();

   bxdqzobyltkxlokvcvp(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var1,
      com.bulletclient.client.compat.anubis.module.setting.btewvctgzwuxdhjclwb var2,
      BiPredicate<Integer, class_1799> var3,
      Runnable var4
   ) {
      this.bhiahlkuxawmfsfppjs = var1;
      this.bxbnogimqepjhflxfya = var2;
      this.bqqjhdyaixjmvawutgo = var3;
      this.bwtylknzwynomwmcrqo = var4;
   }

   void bobwzwehhhdsnmvhjhg() {
      this.bgkamfmsfoxhdursffl = bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.IDLE;
      this.btmyasqaxzyhiihgehx = 0L;
      this.bqhcxaslpblamfqumtx = 0L;
      this.blizssiovurkcsxdehx = false;
      this.bybgkqyjmjokooclfrn = -1;
      this.bgehwuxvimjtiepbvaf.clear();
      this.bltmcbrvzixlvyobvnw.clear();
      this.bghjbgbiitwekhvbfua.clear();
   }

   boolean active() {
      return this.bgkamfmsfoxhdursffl != bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.IDLE;
   }

   void bgqurtxjxahwllrsdlj(long var1) {
      if (this.bgkamfmsfoxhdursffl == bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.OPENING) {
         this.blizssiovurkcsxdehx = true;
         this.bhjizpbtgdzhfwbudto = var1;
      }
   }

   void btewvctgzwuxdhjclwb(class_310 var1) {
      if (this.bgkamfmsfoxhdursffl != bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.IDLE) {
         class_746 var2 = var1.field_1724;
         if (var2 != null && var2.field_7512 != var2.field_7498 && var2.field_7512.field_7763 == this.bybgkqyjmjokooclfrn) {
            com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.btewvctgzwuxdhjclwb(this.bhiahlkuxawmfsfppjs);
         }

         this.bgkamfmsfoxhdursffl = bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.IDLE;
         this.bybgkqyjmjokooclfrn = -1;
         this.bgehwuxvimjtiepbvaf.clear();
         this.btmyasqaxzyhiihgehx = System.currentTimeMillis() + 500L;
      }
   }

   boolean bkctflqpmnptkckehdv(class_310 var1, class_746 var2, class_634 var3, long var4, boolean var6) {
      return switch (this.bgkamfmsfoxhdursffl) {
         case IDLE -> this.benumylyzzmtucdkghr(var1, var2, var3, var4, var6);
         case OPENING -> this.bkctflqpmnptkckehdv(var1, var2, var3, var4);
         case MOVING -> this.bvvjsfohvxmiundfxqx(var1, var2, var4);
         case CONFIRMING -> this.bsxubcxqdnuuobulofm(var1, var2, var4);
      };
   }

   private boolean benumylyzzmtucdkghr(class_310 var1, class_746 var2, class_634 var3, long var4, boolean var6) {
      if (var4 - this.bqhcxaslpblamfqumtx < 5000L && bvvjsfohvxmiundfxqx(var1, var2)) {
         com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.btewvctgzwuxdhjclwb(this.bhiahlkuxawmfsfppjs);
         return true;
      } else if (var4 < this.btmyasqaxzyhiihgehx) {
         return false;
      } else {
         this.btmyasqaxzyhiihgehx = var4 + 500L;
         if (var1.field_1755 != null || !var6 || var4 - this.bqhcxaslpblamfqumtx < 4000L) {
            return false;
         } else if (!this.bkctflqpmnptkckehdv(var2.method_31548(), var4)) {
            return false;
         } else {
            this.bthejmyfjdfvbirxtll = 0;
            this.brtrqdjaojhkiehriqq(var3, var4);
            return true;
         }
      }
   }

   private void brtrqdjaojhkiehriqq(class_634 var1, long var2) {
      com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bkctflqpmnptkckehdv(this.bhiahlkuxawmfsfppjs, var1, "sell");
      this.bqhcxaslpblamfqumtx = var2;
      this.bwtylknzwynomwmcrqo.run();
      this.bzdootienzanymryyoj = var2 + 10000L;
      this.blizssiovurkcsxdehx = false;
      this.bgkamfmsfoxhdursffl = bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.OPENING;
   }

   private boolean bkctflqpmnptkckehdv(class_310 var1, class_746 var2, class_634 var3, long var4) {
      if (bvvjsfohvxmiundfxqx(var1, var2)) {
         this.bybgkqyjmjokooclfrn = var2.field_7512.field_7763;
         this.bgkamfmsfoxhdursffl = bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.MOVING;
         return true;
      } else if (this.blizssiovurkcsxdehx && var4 >= this.bhjizpbtgdzhfwbudto && this.bthejmyfjdfvbirxtll < 3) {
         this.bthejmyfjdfvbirxtll++;
         this.brtrqdjaojhkiehriqq(var3, var4);
         return true;
      } else if (var4 < this.bzdootienzanymryyoj) {
         return true;
      } else {
         this.bgkamfmsfoxhdursffl = bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.IDLE;
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
            this.bhiahlkuxawmfsfppjs,
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bssjifcbliuubueddkh("The sell menu did not open")
               .bgwhwihbukxgcmfkmlw(", trying again in 30s.")
         );
         this.btmyasqaxzyhiihgehx = var4 + 30000L;
         return false;
      }
   }

   private boolean bvvjsfohvxmiundfxqx(class_310 var1, class_746 var2, long var3) {
      class_1703 var5 = var2.field_7512;
      if (!this.bkctflqpmnptkckehdv(var2)) {
         return this.bkctflqpmnptkckehdv(null, var3);
      } else {
         int var6 = 0;

         for (class_1735 var8 : var5.field_7761) {
            int var9;
            if (var8.field_7871 instanceof class_1661
               && var8.method_7681()
               && (var9 = var8.method_34266()) < 36
               && this.bkctflqpmnptkckehdv(var9, var8.method_7677(), var3)) {
               com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(
                  this.bhiahlkuxawmfsfppjs,
                  var5.field_7763,
                  var8.field_7874,
                  0,
                  com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.QUICK_MOVE,
                  var2
               );
               var6++;
            }
         }

         if (var6 == 0) {
            return this.bkctflqpmnptkckehdv(var2, null, var3);
         } else {
            this.bgehwuxvimjtiepbvaf.clear();
            this.bgehwuxvimjtiepbvaf.putAll(bgwhwihbukxgcmfkmlw(var5));
            this.btkkqvyjwrkjwnnczkz = 0;
            this.bzdootienzanymryyoj = var3;
            this.bgkamfmsfoxhdursffl = bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.CONFIRMING;
            return true;
         }
      }
   }

   private boolean bsxubcxqdnuuobulofm(class_310 var1, class_746 var2, long var3) {
      if (!this.bkctflqpmnptkckehdv(var2)) {
         return this.bkctflqpmnptkckehdv(null, var3);
      } else if (var3 < this.bzdootienzanymryyoj) {
         return true;
      } else {
         class_1703 var5 = var2.field_7512;
         if (this.btkkqvyjwrkjwnnczkz < 3 && bsxubcxqdnuuobulofm(var5)) {
            com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(this.bhiahlkuxawmfsfppjs, var5.field_7763, 53, 0, var2);
            this.btkkqvyjwrkjwnnczkz++;
            this.bzdootienzanymryyoj = var3 + (this.btkkqvyjwrkjwnnczkz == 1 ? 250L : 900L);
            return true;
         } else {
            return this.bkctflqpmnptkckehdv(var2, bgwhwihbukxgcmfkmlw(var5), var3);
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_746 var1, Map<class_1792, Integer> var2, long var3) {
      if (this.bkctflqpmnptkckehdv(var1)) {
         com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.btewvctgzwuxdhjclwb(this.bhiahlkuxawmfsfppjs);
      }

      return this.bkctflqpmnptkckehdv(var2, var3);
   }

   private boolean bkctflqpmnptkckehdv(Map<class_1792, Integer> var1, long var2) {
      if (var1 != null) {
         this.benumylyzzmtucdkghr(var1, var2);
      }

      this.bgehwuxvimjtiepbvaf.clear();
      this.bybgkqyjmjokooclfrn = -1;
      this.bgkamfmsfoxhdursffl = bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.IDLE;
      this.btmyasqaxzyhiihgehx = var2 + 500L;
      return false;
   }

   private void benumylyzzmtucdkghr(Map<class_1792, Integer> var1, long var2) {
      int var4 = 0;

      for (Entry var6 : this.bgehwuxvimjtiepbvaf.entrySet()) {
         class_1792 var7 = (class_1792)var6.getKey();
         int var8 = (Integer)var1.getOrDefault(var7, 0);
         var4 += Math.max(0, (Integer)var6.getValue() - var8);
         if (var8 <= 0) {
            this.bltmcbrvzixlvyobvnw.remove(var7);
         } else if ((Integer)this.bltmcbrvzixlvyobvnw.merge(var7, 1, Integer::sum) >= 2) {
            this.bltmcbrvzixlvyobvnw.remove(var7);
            this.bghjbgbiitwekhvbfua.put(var7, var2 + 600000L);
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               this.bhiahlkuxawmfsfppjs,
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bssjifcbliuubueddkh("Could not sell ")
                  .brtrqdjaojhkiehriqq(new class_1799(var7).method_7964().getString())
                  .bgwhwihbukxgcmfkmlw(", skipping it for 10 minutes.")
            );
         }
      }

      if (var4 > 0) {
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
            this.bhiahlkuxawmfsfppjs,
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bgwhwihbukxgcmfkmlw("Sold ")
               .bgwhwihbukxgcmfkmlw(var4)
               .bgwhwihbukxgcmfkmlw(var4 == 1 ? " item." : " items.")
         );
      }
   }

   private boolean bkctflqpmnptkckehdv(class_746 var1) {
      return var1.field_7512 != var1.field_7498 && var1.field_7512.field_7763 == this.bybgkqyjmjokooclfrn;
   }

   private boolean bkctflqpmnptkckehdv(class_1661 var1, long var2) {
      for (int var4 = 0; var4 < 36; var4++) {
         class_1799 var5 = var1.method_5438(var4);
         if (!var5.method_7960() && this.bkctflqpmnptkckehdv(var4, var5, var2)) {
            return true;
         }
      }

      return false;
   }

   private boolean bkctflqpmnptkckehdv(int var1, class_1799 var2, long var3) {
      return !this.bkctflqpmnptkckehdv(var2.method_7909(), var3) && !this.bqqjhdyaixjmvawutgo.test(var1, var2) && !this.brtrqdjaojhkiehriqq(var2);
   }

   private boolean bkctflqpmnptkckehdv(class_1792 var1, long var2) {
      Long var4 = (Long)this.bghjbgbiitwekhvbfua.get(var1);
      if (var4 == null) {
         return false;
      } else if (var2 < var4) {
         return true;
      } else {
         this.bghjbgbiitwekhvbfua.remove(var1);
         return false;
      }
   }

   private boolean brtrqdjaojhkiehriqq(class_1799 var1) {
      return bkctflqpmnptkckehdv(var1, this.bxbnogimqepjhflxfya.bkaofnzgxkgroplfqym());
   }

   static boolean bkctflqpmnptkckehdv(class_1799 var0, List<String> var1) {
      String var2 = class_7923.field_41178.method_10221(var0.method_7909()).toString().toLowerCase(Locale.ROOT);
      String var3 = var2.substring(var2.indexOf(58) + 1);

      for (String var5 : var1) {
         String var6 = var5.trim().toLowerCase(Locale.ROOT);
         if (!var6.isEmpty()) {
            if (var2.equals(var6) || var3.equals(var6)) {
               return true;
            }

            if (var6.indexOf(58) < 0 && var2.contains(var6)) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean bsxubcxqdnuuobulofm(class_1703 var0) {
      for (class_1735 var2 : var0.field_7761) {
         if (!(var2.field_7871 instanceof class_1661) && var2.field_7874 != 53 && var2.method_7681()) {
            return true;
         }
      }

      return false;
   }

   private static Map<class_1792, Integer> bgwhwihbukxgcmfkmlw(class_1703 var0) {
      LinkedHashMap var1 = new LinkedHashMap();

      for (class_1735 var3 : var0.field_7761) {
         if (!(var3.field_7871 instanceof class_1661) && var3.field_7874 != 53 && var3.method_7681()) {
            var1.merge(var3.method_7677().method_7909(), var3.method_7677().method_7947(), Integer::sum);
         }
      }

      return var1;
   }

   private static boolean bvvjsfohvxmiundfxqx(class_310 var0, class_746 var1) {
      class_1703 var2 = var1.field_7512;
      return var2 != var1.field_7498 && var0.field_1755 instanceof class_465 && bfxqezogxjgsojjjzvw(var2) > 53;
   }

   private static int bfxqezogxjgsojjjzvw(class_1703 var0) {
      int var1 = 0;

      for (class_1735 var3 : var0.field_7761) {
         if (!(var3.field_7871 instanceof class_1661)) {
            var1++;
         }
      }

      return var1;
   }

   @Environment(EnvType.CLIENT)
   private static enum bkctflqpmnptkckehdv {
      IDLE,
      OPENING,
      MOVING,
      CONFIRMING;
   }
}
