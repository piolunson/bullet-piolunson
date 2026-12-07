package com.bulletclient.client.module.modules.misc;

import com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_1297;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_742;

public class bqvfnbleutdmpguxhqn extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final long btcqxrpymtycazzhdob = 5000L;
   private static final int baagkrrytivilvjmzmd = 200;
   private static final long bqzrenfwnkcdwncswwz = 15000L;
   private static bqvfnbleutdmpguxhqn bgcfvbjvdhsihgalxbm;
   private UUID bnwllafbawwtbypcaty;
   private long beqadqlycqsbxabpbpi;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmbagqehxpribjxkgdi;
   private final bhchzcpptyvoksmewkr bojgamdgmxkpwjzpeai;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbhdxmfthtxgfsgcsia;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blynijjnnshwidwzuxq;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfdueguolwwgyihucaa;
   private final Map<UUID, bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv> byslvueovvswfwllgwz = new HashMap();
   private class_638 bsgjhcgcrotdlheiueq;
   private long byaqckfnflncvejbobz;
   private String bghlclogtvwdqrlfhsq;
   private long bzlhslhvoyjacjpxqdr;
   private final Random befatwacpaubafqmrpl = new Random();

   public bqvfnbleutdmpguxhqn() {
      super(
         "KillMessage",
         "Sends a custom line when a player you fought goes down",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT
      );
      bgcfvbjvdhsihgalxbm = this;
      this.bxlrbwggitbjmynjyzm(-1);
      this.bmbagqehxpribjxkgdi = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Msg", "Chat", "Msg"));
      this.bojgamdgmxkpwjzpeai = this.add(new bhchzcpptyvoksmewkr("Message", "discord.gg/bulletclient", 200));
      this.bbhdxmfthtxgfsgcsia = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Cooldown", 3.0, 0.0, 30.0, false, 0.5));
      this.blynijjnnshwidwzuxq = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("My Kills Only", true));
      this.bfdueguolwwgyihucaa = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Human Delay", true));
   }

   public static void bllkcguuenhxypmoyyg(class_1297 var0) {
      bqvfnbleutdmpguxhqn var1 = bgcfvbjvdhsihgalxbm;
      if (var1 != null && var1.blnkycjhotsdbmeggss() && var0 instanceof class_742 var2 && var1.bkctflqpmnptkckehdv(var2)) {
         var1.bnwllafbawwtbypcaty = var2.method_5667();
         var1.beqadqlycqsbxabpbpi = System.currentTimeMillis();
      }
   }

   public static void babahzfpygqcotfqyis(class_1297 var0) {
      bqvfnbleutdmpguxhqn var1 = bgcfvbjvdhsihgalxbm;
      if (var1 != null && var1.blnkycjhotsdbmeggss() && var0 instanceof class_742 var2 && var1.bkctflqpmnptkckehdv(var2)) {
         var1.bkctflqpmnptkckehdv(var2, System.currentTimeMillis());
      }
   }

   private boolean bkctflqpmnptkckehdv(class_742 var1) {
      this.bhafxwqukdkhewcqopz();
      return this.bsgjhcgcrotdlheiueq != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && var1 != this.bxlmatrogqhhngijwkl.field_1724
         && var1.method_73183() == this.bsgjhcgcrotdlheiueq;
   }

   private void bhafxwqukdkhewcqopz() {
      if (this.bsgjhcgcrotdlheiueq != this.bxlmatrogqhhngijwkl.field_1687) {
         this.brkcjvgsumonalbcrva();
         this.bsgjhcgcrotdlheiueq = this.bxlmatrogqhhngijwkl.field_1687;
      }
   }

   private void brkcjvgsumonalbcrva() {
      this.bsgjhcgcrotdlheiueq = null;
      this.byslvueovvswfwllgwz.clear();
      this.bnwllafbawwtbypcaty = null;
      this.beqadqlycqsbxabpbpi = 0L;
      this.bghlclogtvwdqrlfhsq = null;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.brkcjvgsumonalbcrva();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.brkcjvgsumonalbcrva();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bhafxwqukdkhewcqopz();
      if (this.bsgjhcgcrotdlheiueq != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         long var1 = System.currentTimeMillis();
         this.bxjhsnyjtpyjapqaewa(var1);
         HashSet var3 = new HashSet();

         for (class_742 var5 : this.bsgjhcgcrotdlheiueq.method_18456()) {
            if (var5 != this.bxlmatrogqhhngijwkl.field_1724) {
               UUID var6 = var5.method_5667();
               var3.add(var6);
               bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var7 = (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv)this.byslvueovvswfwllgwz.get(var6);
               boolean var8 = var5.method_6032() > 0.0F;
               if (var7 == null || var7.player() != var5) {
                  this.byslvueovvswfwllgwz.put(var6, new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var5, var8));
               } else if (!var8 && var7.alive()) {
                  this.bkctflqpmnptkckehdv(var5, var1);
               }
            }
         }

         Iterator var9 = this.byslvueovvswfwllgwz.entrySet().iterator();

         while (var9.hasNext()) {
            Entry var10 = (Entry)var9.next();
            if (!var3.contains(var10.getKey())) {
               if (((bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv)var10.getValue()).alive() && this.bkctflqpmnptkckehdv((UUID)var10.getKey(), var1)) {
                  this.benumylyzzmtucdkghr(((bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv)var10.getValue()).player(), var1);
               }

               var9.remove();
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_742 var1, long var2) {
      UUID var4 = var1.method_5667();
      bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var5 = (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv)this.byslvueovvswfwllgwz.get(var4);
      if (var5 == null || var5.player() != var1 || var5.alive()) {
         this.byslvueovvswfwllgwz.put(var4, new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var1, false));
         this.benumylyzzmtucdkghr(var1, var2);
      }
   }

   private void benumylyzzmtucdkghr(class_742 var1, long var2) {
      if (!this.blynijjnnshwidwzuxq.bmwcsftxhkayxvxszyk() || this.bkctflqpmnptkckehdv(var1.method_5667(), var2)) {
         if (var2 - this.byaqckfnflncvejbobz >= (long)(this.bbhdxmfthtxgfsgcsia.bhjfvyxsgudcgswdbor() * 1000.0)) {
            String var4 = var1.method_7334().name();
            if (var4 != null && !var4.isEmpty()) {
               this.byaqckfnflncvejbobz = var2;
               this.bqvfnbleutdmpguxhqn(var4, var2);
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(UUID var1, long var2) {
      return var1.equals(this.bnwllafbawwtbypcaty) && var2 - this.beqadqlycqsbxabpbpi < 5000L;
   }

   private void bqvfnbleutdmpguxhqn(String var1, long var2) {
      this.bghlclogtvwdqrlfhsq = var1;
      if (!this.bfdueguolwwgyihucaa.bmwcsftxhkayxvxszyk()) {
         this.bzlhslhvoyjacjpxqdr = var2;
      } else {
         int var4 = this.bojgamdgmxkpwjzpeai.bftnhtyrririhlmzfns().replace("{player}", var1).length();
         if (this.bmbagqehxpribjxkgdi.bzasaihdbjxonxhsoky("Msg")) {
            var4 += var1.length() + 6;
         }

         double var5 = 420.0 + this.befatwacpaubafqmrpl.nextDouble() * 680.0;
         double var7 = var4 * (48.0 + this.befatwacpaubafqmrpl.nextDouble() * 42.0);
         double var9 = var5 + var7 + this.befatwacpaubafqmrpl.nextGaussian() * 140.0;
         if (var9 < 500.0) {
            var9 = 500.0;
         }

         if (var9 > 9000.0) {
            var9 = 9000.0;
         }

         this.bzlhslhvoyjacjpxqdr = var2 + (long)var9;
      }
   }

   private void bxjhsnyjtpyjapqaewa(long var1) {
      if (this.bghlclogtvwdqrlfhsq != null) {
         if (var1 - this.bzlhslhvoyjacjpxqdr > 15000L) {
            this.bghlclogtvwdqrlfhsq = null;
         } else if (var1 >= this.bzlhslhvoyjacjpxqdr) {
            String var3 = this.bghlclogtvwdqrlfhsq;
            this.bghlclogtvwdqrlfhsq = null;
            this.bmwlpdkoghfgobfipdi(var3);
         }
      }
   }

   private void bmwlpdkoghfgobfipdi(String var1) {
      class_634 var2 = this.bxlmatrogqhhngijwkl.method_1562();
      if (var2 != null) {
         String var3 = bmltgtyahuzmwdhcvsh(this.bojgamdgmxkpwjzpeai.bftnhtyrririhlmzfns().replace("{player}", var1));
         if (!var3.isEmpty()) {
            if (this.bmbagqehxpribjxkgdi.bzasaihdbjxonxhsoky("Msg")) {
               var2.method_45730("msg " + var1 + " " + var3);
            } else if (var3.charAt(0) == '/') {
               var2.method_45730(var3.substring(1));
            } else {
               var2.method_45729(var3);
            }
         }
      }
   }

   private static String bmltgtyahuzmwdhcvsh(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length());

      for (int var2 = 0; var2 < var0.length() && var1.length() < 200; var2++) {
         char var3 = var0.charAt(var2);
         if (var3 != 167 && var3 >= ' ' && var3 != 127) {
            var1.append(var3);
         }
      }

      return var1.toString().trim();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.blnkycjhotsdbmeggss() ? this.bmbagqehxpribjxkgdi.bftnhtyrririhlmzfns() : null;
   }

   private record bkctflqpmnptkckehdv(class_742 player, boolean alive) {
   }
}
