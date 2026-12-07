package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1661;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_465;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class bupjcdexpmkvgzzrtxp extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final Logger bxcgzrevjstfvciyiwi = LoggerFactory.getLogger("Anubis");
   private static final Pattern bkmwzhowzdbkckxcpdh = Pattern.compile("\\.?[A-Za-z0-9_]{1,16}");
   private static final Pattern bgggswqguchznhbwhan = Pattern.compile("^you need to wait another ([\\d.]+) seconds?");
   private static final double bustxirmcisoguujtiy = 30.0;
   private static final int bldcydjmjkvlkqxhmvl = 36;
   private static final int bvoaxlyklarcevjsybq = 53;
   private static final int brwrzqwbwwtknezdnzv = 2;
   private static final int bvxzuoiqpouizmicdwh = 6;
   private static final int[] brpoawinnkytsoouugd = new int[]{5, 6, 7, 8};
   private static final int bkyvbvsrcgqutuatnyq = 45;
   private static final long bsxbmuiesuzzynliroy = 350L;
   private static final long bjriiuymtuhhvicugdj = 8000L;
   private static final long bddgyvvhbsumknsavhh = 6000L;
   private static final long bfwnowqfvyryzkyaosh = 50L;
   private static final long bjsfxglyackdpbaeiux = 700L;
   private static final long bewbmnbtsaohduqnjet = 900L;
   private static final long byxfavzbtydhvewjyqh = 600L;
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi brekuijckhbotgwznao = this.bkctflqpmnptkckehdv(
      "pay-to", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Pay To", "").byfbkffefszbolnfgdo("Player name")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx blqgidzkiaxjwoteesc = this.bkctflqpmnptkckehdv(
      "sell-armor", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Sell Armor", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bmiuaovobzpuzcjosmv = this.bkctflqpmnptkckehdv(
      "sell-offhand", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Sell Offhand", true)
   );
   private final btktsyzjpevueiiqpxe bteerslcptfariczpmx = new btktsyzjpevueiiqpxe(this, "RANKMC Panic Pay");
   private volatile boolean beloaqdwitadtrfxjvw;
   private volatile long bebqlxlcterumpfldwa;
   private volatile String bnxkgocqeswhecsjegw = "";
   private volatile long blnxxfrpwpgagssyqqs;
   private volatile long bslpuyiphvidqjaiefw;
   private volatile String beqqvbnohwsdwqgghbb = "";
   private volatile long blpuvgkdqimucwhvzad;
   private volatile long bbjuzuaskcynufsbxnk;
   private volatile long bpetsprfnvuufifxaaz;
   private volatile double biwhmcseesyyrdnvlyi;
   private volatile String bjturvogwkmeioyxlrj = "";
   private long bqhcxaslpblamfqumtx;

   public bupjcdexpmkvgzzrtxp() {
      super(
         "panic-pay",
         "Panic Pay",
         "Sells your whole inventory and armor with /sell, then pays all your money to one player.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bcuesxoifukoikdxaqm
      );
      this.brxpnmzptdkxjeztnus();
      this.brekuijckhbotgwznao.bnzpilorxuyhpycqmrk();
   }

   @Override
   public boolean bhobugchdsaaunxcako() {
      return false;
   }

   @Override
   public boolean bcelhfldkdfsqcoxrsm() {
      return false;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      class_310 var1 = class_310.method_1551();
      String var2 = this.brekuijckhbotgwznao.bftnhtyrririhlmzfns().trim();
      if (var1.field_1724 == null || var1.method_1562() == null) {
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Join a server first.")
         );
         this.blyosljivckuietwish();
      } else if (!bkmwzhowzdbkckxcpdh.matcher(var2).matches()) {
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Set Pay To to a player name first.")
         );
         this.blyosljivckuietwish();
      } else if (var2.equalsIgnoreCase(var1.method_1548().method_1676())) {
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Pay To is your own name.")
         );
         this.blyosljivckuietwish();
      } else {
         boolean var3 = this.blqgidzkiaxjwoteesc.bmwcsftxhkayxvxszyk();
         boolean var4 = this.bmiuaovobzpuzcjosmv.bmwcsftxhkayxvxszyk();
         this.beloaqdwitadtrfxjvw = true;
         this.bqhcxaslpblamfqumtx = 0L;
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bqvfnbleutdmpguxhqn("Panic Pay started")
               .bgwhwihbukxgcmfkmlw(": selling everything, then paying ")
               .brtrqdjaojhkiehriqq(var2)
               .bgwhwihbukxgcmfkmlw(". Press the key again to cancel.")
         );
         this.bteerslcptfariczpmx
            .bkctflqpmnptkckehdv(
               () -> {
                  try {
                     this.bkctflqpmnptkckehdv(new bvgzgwrclrwtmyyzdmz(this.bteerslcptfariczpmx), var2, var3, var4);
                  } catch (bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw var9) {
                     this.benumylyzzmtucdkghr(
                        com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                           .bssjifcbliuubueddkh(var9.getMessage())
                           .bgwhwihbukxgcmfkmlw(", stopped.")
                     );
                  } finally {
                     this.btktsyzjpevueiiqpxe(var1);
                  }
               },
               var2x -> {
                  bxcgzrevjstfvciyiwi.error("[Anubis] Panic Pay stopped", var2x);
                  this.benumylyzzmtucdkghr(
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bqvfnbleutdmpguxhqn("Stopped")
                        .bgwhwihbukxgcmfkmlw(": " + var2x)
                  );
                  this.btktsyzjpevueiiqpxe(var1);
               }
            );
      }
   }

   private void btktsyzjpevueiiqpxe(class_310 var1) {
      var1.execute(() -> {
         if (this.beloaqdwitadtrfxjvw && this.blnkycjhotsdbmeggss()) {
            this.setEnabled(false);
         }
      });
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.beloaqdwitadtrfxjvw = false;
      this.bteerslcptfariczpmx.bhuxhnxxrbwerwqeisb();
      bhchzcpptyvoksmewkr.bhchzcpptyvoksmewkr(this);
      if (this.blnkycjhotsdbmeggss()) {
         this.setEnabled(false);
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      boolean var1 = this.beloaqdwitadtrfxjvw;
      this.beloaqdwitadtrfxjvw = false;
      this.bteerslcptfariczpmx.bhuxhnxxrbwerwqeisb();
      class_746 var2 = class_310.method_1551().field_1724;
      if (var1 && var2 != null && var2.field_7512 != var2.field_7498) {
         bssjifcbliuubueddkh.bsxubcxqdnuuobulofm(this);
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onPacket(com.bulletclient.client.compat.anubis.event.impl.bvgzgwrclrwtmyyzdmz var1) {
      if (this.beloaqdwitadtrfxjvw) {
         class_2596 var3 = var1.bvnzeoacxveukyzsydh;
         class_7439 var2;
         if (var1.bvnzeoacxveukyzsydh instanceof class_7439 && (var2 = (class_7439)var3).comp_763() != null) {
            String var4 = var2.comp_763().getString();
            String var5 = bduerghvnfxovuowvek.normalize(var4);
            long var6 = System.currentTimeMillis();
            Matcher var8 = bgggswqguchznhbwhan.matcher(var5);
            if (var8.find()) {
               try {
                  this.blpuvgkdqimucwhvzad = var6 + (long)Math.ceil(Math.min(30.0, Double.parseDouble(var8.group(1))) * 1000.0) + 100L;
                  this.bbjuzuaskcynufsbxnk = var6;
               } catch (NumberFormatException var12) {
               }

               return;
            }

            if (var5.startsWith("you paid ")) {
               this.bnxkgocqeswhecsjegw = var5;
               this.bebqlxlcterumpfldwa = var6;
            } else if (var5.contains("enough money")) {
               this.blnxxfrpwpgagssyqqs = var6;
            } else if (!var5.startsWith("you have $") && (!var5.startsWith("balance") || !var5.contains("$"))) {
               if (var5.contains("not online")
                  || var5.contains("not found")
                  || var5.contains("cannot pay")
                  || var5.contains("can't pay")
                  || var5.contains("not a valid")
                  || var5.contains("invalid")
                  || var5.contains("doesn't exist")
                  || var5.contains("does not exist")) {
                  this.beqqvbnohwsdwqgghbb = var4;
                  this.bslpuyiphvidqjaiefw = var6;
               }
            } else {
               String var9 = var5.substring(var5.indexOf(36));
               List var10 = bduerghvnfxovuowvek.bcudvbdttacvnqiwvuu(var9);
               String var11 = bduerghvnfxovuowvek.bxqegnymqbwnrqvpjqo(var9);
               if (!var10.isEmpty() && var11 != null) {
                  this.biwhmcseesyyrdnvlyi = (Double)var10.get(0);
                  this.bjturvogwkmeioyxlrj = var11;
                  this.bpetsprfnvuufifxaaz = var6;
               }
            }

            return;
         }
      }
   }

   private void bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz var1, String var2, boolean var3, boolean var4) {
      var1.bjsgadaoxdgypzjgjtj();
      HashMap var5 = new HashMap();
      int var6 = 0;

      try {
         if (var3 || var4) {
            this.bkctflqpmnptkckehdv(var1, var3, var4, true);
         }

         var6 = this.bkctflqpmnptkckehdv(var1, var5);
         if ((var3 || var4) && this.bkctflqpmnptkckehdv(var1, var3, var4, false)) {
            var6 += this.bkctflqpmnptkckehdv(var1, var5);
         }
      } catch (bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw var8) {
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bssjifcbliuubueddkh(var8.getMessage())
               .bgwhwihbukxgcmfkmlw(", paying what you have.")
         );
         var1.bjsgadaoxdgypzjgjtj();
      }

      this.benumylyzzmtucdkghr(
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
            .bgwhwihbukxgcmfkmlw("Sold ")
            .bgwhwihbukxgcmfkmlw(var6)
            .bgwhwihbukxgcmfkmlw(var6 == 1 ? " item" : " items")
            .bgwhwihbukxgcmfkmlw(", paying ")
            .brtrqdjaojhkiehriqq(var2)
            .bgwhwihbukxgcmfkmlw(".")
      );
      this.buildzptucejjuytrjl(var2);
   }

   private int bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz var1, Map<class_1792, Integer> var2) {
      int var4 = 0;

      Map var3;
      for (int var5 = 0; var5 < 6 && !(var3 = this.bteerslcptfariczpmx.bkctflqpmnptkckehdv(() -> benumylyzzmtucdkghr(var2))).isEmpty(); var5++) {
         this.bkctflqpmnptkckehdv(var1);
         List var6 = this.bteerslcptfariczpmx
            .bkctflqpmnptkckehdv(
               () -> {
                  class_746 var1x = bvgzgwrclrwtmyyzdmz.player();
                  ArrayList var2x = new ArrayList();

                  for (class_1735 var4x : var1x.field_7512.field_7761) {
                     if (var4x.field_7871 instanceof class_1661
                        && var4x.method_7681()
                        && var4x.method_34266() < 36
                        && (Integer)var2.getOrDefault(var4x.method_7677().method_7909(), 0) < 2) {
                        var2x.add(var4x.field_7874);
                     }
                  }

                  return List.copyOf(var2x);
               }
            );

         for (int var8 : var6) {
            var1.bkctflqpmnptkckehdv(var8, 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.QUICK_MOVE);
         }

         int var15 = var6.size();
         this.bteerslcptfariczpmx.btaomodwytqnozbssan(2);
         Map var16 = var15 > 0 ? this.bteerslcptfariczpmx.bkctflqpmnptkckehdv(bupjcdexpmkvgzzrtxp::bitjjyqwkvwrmqanhyo) : Map.of();
         Map var9 = var16.isEmpty() ? var16 : this.benumylyzzmtucdkghr(var1, var16);
         var1.bjsgadaoxdgypzjgjtj();
         if (var9 == null) {
            this.bteerslcptfariczpmx.bupjcdexpmkvgzzrtxp(600L);
         } else if (!var9.isEmpty()) {
            int var10 = bkctflqpmnptkckehdv(var3) - bkctflqpmnptkckehdv(var16) + bkctflqpmnptkckehdv(var9);
            this.bteerslcptfariczpmx.bkctflqpmnptkckehdv(() -> bkctflqpmnptkckehdv(benumylyzzmtucdkghr(var2)) >= var10, 600L);
         }

         Map var17 = this.bteerslcptfariczpmx.bkctflqpmnptkckehdv(() -> benumylyzzmtucdkghr(var2));
         int var11 = 0;

         for (Entry var13 : var3.entrySet()) {
            var11 += Math.max(0, (Integer)var13.getValue() - (Integer)var17.getOrDefault(var13.getKey(), 0));
         }

         var4 += var11;

         for (Entry var19 : var3.entrySet()) {
            if ((Integer)var17.getOrDefault(var19.getKey(), 0) >= (Integer)var19.getValue()) {
               int var14 = var11 > 0 ? 2 : (Integer)var2.getOrDefault(var19.getKey(), 0) + 1;
               var2.put((class_1792)var19.getKey(), var14);
               if (var14 == 2) {
                  this.benumylyzzmtucdkghr(
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bssjifcbliuubueddkh("Could not sell ")
                        .brtrqdjaojhkiehriqq(new class_1799((class_1935)var19.getKey()).method_7964().getString())
                        .bgwhwihbukxgcmfkmlw(", skipping it.")
                  );
               }
            }
         }
      }

      return var4;
   }

   private Map<class_1792, Integer> benumylyzzmtucdkghr(bvgzgwrclrwtmyyzdmz var1, Map<class_1792, Integer> var2) {
      Map var3 = var2;

      for (int var4 = 0; var4 < 2 && var3.equals(var2); var4++) {
         if (!this.bteerslcptfariczpmx.<Boolean>bkctflqpmnptkckehdv(bupjcdexpmkvgzzrtxp::bwijabzmdztepdtymmn)) {
            return null;
         }

         var1.bkctflqpmnptkckehdv(53, 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP);
         Map var5 = var3;
         this.bteerslcptfariczpmx.bkctflqpmnptkckehdv(() -> !bwijabzmdztepdtymmn() || !bitjjyqwkvwrmqanhyo().equals(var5), var4 == 0 ? 700L : 900L);
         var3 = this.bteerslcptfariczpmx.bkctflqpmnptkckehdv(() -> bwijabzmdztepdtymmn() ? bitjjyqwkvwrmqanhyo() : null);
         if (var3 == null) {
            return null;
         }
      }

      return var3;
   }

   private static Map<class_1792, Integer> bitjjyqwkvwrmqanhyo() {
      HashMap var0 = new HashMap();

      for (class_1735 var2 : bvgzgwrclrwtmyyzdmz.player().field_7512.field_7761) {
         if (!(var2.field_7871 instanceof class_1661) && var2.field_7874 != 53 && var2.method_7681()) {
            var0.merge(var2.method_7677().method_7909(), var2.method_7677().method_7947(), Integer::sum);
         }
      }

      return var0;
   }

   private static int bkctflqpmnptkckehdv(Map<class_1792, Integer> var0) {
      int var1 = 0;

      for (int var3 : var0.values()) {
         var1 += var3;
      }

      return var1;
   }

   private static Map<class_1792, Integer> benumylyzzmtucdkghr(Map<class_1792, Integer> var0) {
      HashMap var1 = new HashMap();
      class_1661 var2 = bvgzgwrclrwtmyyzdmz.player().method_31548();

      for (int var3 = 0; var3 < 36; var3++) {
         class_1799 var4 = var2.method_5438(var3);
         if (!var4.method_7960() && (Integer)var0.getOrDefault(var4.method_7909(), 0) < 2) {
            var1.merge(var4.method_7909(), var4.method_7947(), Integer::sum);
         }
      }

      return var1;
   }

   private void bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz var1) {
      for (int var2 = 0; var2 < 3; var2++) {
         long var3 = this.bpywisneejwqpwojmfi("sell");
         this.bteerslcptfariczpmx.bkctflqpmnptkckehdv(() -> bwijabzmdztepdtymmn() || this.bbjuzuaskcynufsbxnk >= var3, 8000L);
         if (this.bteerslcptfariczpmx.<Boolean>bkctflqpmnptkckehdv(bupjcdexpmkvgzzrtxp::bwijabzmdztepdtymmn)) {
            this.bteerslcptfariczpmx.bupjcdexpmkvgzzrtxp(50L);
            return;
         }

         var1.bjsgadaoxdgypzjgjtj();
      }

      throw new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw("The sell menu did not open");
   }

   private static boolean bwijabzmdztepdtymmn() {
      class_746 var0 = bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1724;
      if (var0 != null && var0.field_7512 != var0.field_7498 && bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1755 instanceof class_465) {
         int var1 = 0;

         for (class_1735 var3 : var0.field_7512.field_7761) {
            if (!(var3.field_7871 instanceof class_1661)) {
               var1++;
            }
         }

         return var1 > 53;
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz var1, boolean var2, boolean var3, boolean var4) {
      var1.bjsgadaoxdgypzjgjtj();
      List var5 = this.bteerslcptfariczpmx.bkctflqpmnptkckehdv(() -> {
         class_746 var3x = bvgzgwrclrwtmyyzdmz.player();
         ArrayList var4x = new ArrayList();
         if (var2) {
            for (int var8x : brpoawinnkytsoouugd) {
               if (var3x.field_7498.method_7611(var8x).method_7681()) {
                  var4x.add(var8x);
               }
            }
         }

         if (var3 && var3x.field_7498.method_7611(45).method_7681()) {
            var4x.add(45);
         }

         int var9 = 0;

         for (int var10 = 0; var10 < 36; var10++) {
            if (var3x.method_31548().method_5438(var10).method_7960()) {
               var9++;
            }
         }

         int var11 = var4 ? Math.min(var9, var4x.size()) : var4x.size();
         return List.copyOf(var4x.subList(0, var11));
      });

      for (int var7 : var5) {
         var1.benumylyzzmtucdkghr(var7, 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.QUICK_MOVE);
      }

      boolean var8 = !var5.isEmpty();
      if (!var8) {
         return false;
      } else {
         var1.busbuyzahblgicbusjp();
         this.bteerslcptfariczpmx.btaomodwytqnozbssan(2);
         return true;
      }
   }

   private void buildzptucejjuytrjl(String var1) {
      String var2 = this.bgrgdzfqbrrqtknjzgi();
      if (this.biwhmcseesyyrdnvlyi < 1.0) {
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("You have no money to pay.")
         );
      } else {
         double var3 = bduerghvnfxovuowvek.bsxpjigvdpogcwoeawd(this.bjturvogwkmeioyxlrj);
         int var5 = 0;

         for (int var6 = 0; var6 < 4; var6++) {
            bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var7 = this.bvvjsfohvxmiundfxqx(var1, var2);
            if (var7 == bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv.PAID) {
               this.benumylyzzmtucdkghr(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .bvgzgwrclrwtmyyzdmz("Paid $" + var2)
                     .bgwhwihbukxgcmfkmlw(" to ")
                     .brtrqdjaojhkiehriqq(var1)
                     .bgwhwihbukxgcmfkmlw(".")
               );
               if (!bsxubcxqdnuuobulofm(this.bnxkgocqeswhecsjegw, var1)) {
                  this.benumylyzzmtucdkghr(
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bqvfnbleutdmpguxhqn("Check the payment")
                        .bgwhwihbukxgcmfkmlw(": the server said \"" + this.bnxkgocqeswhecsjegw + "\".")
                  );
               }

               return;
            }

            if (var7 == bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv.POOR) {
               var5++;
               long var8 = (long)Math.floor(this.biwhmcseesyyrdnvlyi - var3 * var5);
               if (var5 > 2 || var8 < 1L) {
                  throw new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw("/pay " + var1 + " " + var2 + " was refused: not enough money");
               }

               var2 = Long.toString(var8);
            } else if (var7 == bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv.FAILED) {
               throw new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw("/pay failed: " + this.beqqvbnohwsdwqgghbb);
            }
         }

         throw new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw("No answer to /pay " + var1 + " " + var2);
      }
   }

   private String bgrgdzfqbrrqtknjzgi() {
      for (int var1 = 0; var1 < 3; var1++) {
         long var2 = this.bpywisneejwqpwojmfi("bal");
         this.bteerslcptfariczpmx.bkctflqpmnptkckehdv(() -> this.bpetsprfnvuufifxaaz >= var2 || this.bbjuzuaskcynufsbxnk >= var2, 6000L);
         if (this.bpetsprfnvuufifxaaz >= var2) {
            return this.bjturvogwkmeioyxlrj;
         }
      }

      throw new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw("Could not read your balance from /bal");
   }

   private bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv bvvjsfohvxmiundfxqx(String var1, String var2) {
      long var3 = this.bpywisneejwqpwojmfi("pay " + var1 + " " + var2);
      Object[] var5 = new Object[]{null};
      long var6 = var3 + 6000L;

      while (System.currentTimeMillis() < var6) {
         if (this.bebqlxlcterumpfldwa >= var3) {
            return bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv.PAID;
         }

         if (this.blnxxfrpwpgagssyqqs >= var3) {
            return bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv.POOR;
         }

         if (this.bslpuyiphvidqjaiefw >= var3) {
            return bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv.FAILED;
         }

         if (this.bbjuzuaskcynufsbxnk >= var3) {
            return bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv.RETRY;
         }

         boolean var8 = this.bteerslcptfariczpmx.<Boolean>bkctflqpmnptkckehdv(() -> {
            bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var3x = bqvfnbleutdmpguxhqn.bssjifcbliuubueddkh(bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs());
            if (var3x != null && var3x.dialog() != var5[0]) {
               bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var4 = var3x.labelled("confirm", "yes", "pay");
               if (var4 == null) {
                  return false;
               } else if (benumylyzzmtucdkghr(var3x, var1)) {
                  bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(this, bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs());
                  var5[0] = var3x.dialog();
                  return true;
               } else {
                  if (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(this, bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs(), var3x, var4, Map.of())) {
                     var5[0] = var3x.dialog();
                  }

                  return false;
               }
            } else {
               return false;
            }
         });
         if (var8) {
            this.beqqvbnohwsdwqgghbb = "the confirmation named a different player than " + var1;
            return bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv.FAILED;
         }

         this.bteerslcptfariczpmx.bupjcdexpmkvgzzrtxp(50L);
      }

      return bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv.RETRY;
   }

   private static boolean bsxubcxqdnuuobulofm(String var0, String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      if (var2.startsWith(".")) {
         var2 = var2.substring(1);
      }

      for (String var6 : var0.split("[^a-z0-9_]+")) {
         if (var6.equals(var2)) {
            return true;
         }
      }

      return false;
   }

   private static boolean benumylyzzmtucdkghr(bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var0, String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      if (var2.startsWith(".")) {
         var2 = var2.substring(1);
      }

      ArrayList var3 = new ArrayList(var0.body());
      var3.add(var0.title());

      for (String var5 : var3) {
         for (String var9 : var5.split("[^a-z0-9_]+")) {
            if (var9.length() > var2.length() && var9.startsWith(var2)) {
               return true;
            }
         }
      }

      return false;
   }

   private long bpywisneejwqpwojmfi(String var1) {
      long var2 = Math.max(this.blpuvgkdqimucwhvzad, this.bqhcxaslpblamfqumtx + 350L) - System.currentTimeMillis();
      if (var2 > 0L) {
         this.bteerslcptfariczpmx.bupjcdexpmkvgzzrtxp(var2);
      }

      long var4 = System.currentTimeMillis();
      this.bteerslcptfariczpmx
         .bvvjsfohvxmiundfxqx(
            () -> com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bkctflqpmnptkckehdv(this, bvgzgwrclrwtmyyzdmz.player().field_3944, var1)
         );
      this.bqhcxaslpblamfqumtx = var4;
      return var4;
   }

   private void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1) {
      com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, var1);
   }

   @Environment(EnvType.CLIENT)
   private static enum bkctflqpmnptkckehdv {
      PAID,
      POOR,
      RETRY,
      FAILED;
   }
}
