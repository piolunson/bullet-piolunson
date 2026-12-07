package com.bulletclient.client.compat.anubis.module.impl.misc;

import com.bulletclient.client.compat.anubis.event.bjbuqboszjjecjhwvtr;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_266;
import net.minecraft.class_268;
import net.minecraft.class_269;
import net.minecraft.class_274;
import net.minecraft.class_310;
import net.minecraft.class_5223;
import net.minecraft.class_5250;
import net.minecraft.class_5348;
import net.minecraft.class_746;
import net.minecraft.class_8646;
import net.minecraft.class_9011;
import net.minecraft.class_9013;
import net.minecraft.class_9014;
import net.minecraft.class_9015;
import net.minecraft.class_9021;
import net.minecraft.class_9022;
import net.minecraft.class_9025;
import net.minecraft.class_274.class_275;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class bvgzgwrclrwtmyyzdmz extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final Logger bqnodvmopzwjpduilws = LoggerFactory.getLogger("Anubis");
   private static final String bgjvbdxkcmdunxqzpad = "anubis_fs";
   private static final String bavixyuycgfebdnktfx = ".gg/anubis";
   private static final int bozqxavaqfvvvercblx = 15;
   private static final Comparator<class_9011> bznqjtvlqmogephbijj = Comparator.comparingInt(class_9011::comp_2128)
      .reversed()
      .thenComparing(class_9011::comp_2127, String.CASE_INSENSITIVE_ORDER);
   private static final Pattern bssqfskmfsllaifvpzp = Pattern.compile("\\$\\s?(\\d[\\d.,]*[KkMmBbTtQq]?)");
   private static final String bdcpycwkyrtzujohmog = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ";
   private static volatile bvgzgwrclrwtmyyzdmz bipcadmneubkfaugebx;
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi biqhvdvhpxozvkromwd = this.bkctflqpmnptkckehdv(
      "name", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Name", ".gg/anubis")
   );
   private final bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr byrbaowwyxgnydrqiqn = this.bkctflqpmnptkckehdv("Money", "money", "balance", "$");
   private final List<bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr> bldlzaphywjcdkfnwdd = List.of(
      this.byrbaowwyxgnydrqiqn,
      this.bkctflqpmnptkckehdv("Shards", "shards", "★"),
      this.bkctflqpmnptkckehdv("Kills", "kills", "\ud83d\udde1", "⚔"),
      this.bkctflqpmnptkckehdv("Deaths", "deaths", "☠"),
      this.bkctflqpmnptkckehdv("Playtime", "playtime", "⌚"),
      this.bkctflqpmnptkckehdv("Team", "team")
   );
   private long biljdfeirulqaqeznfl;
   private boolean btymdqxjkevqtrjoquf;
   private class_269 bajxpencdtmlmbbkhge;
   private class_266 bpqukrznsehyzebyjft;
   private class_266 bdtsnufgzuzaqvxivlt;
   private String bimwnqffbqxfyzpzxts;
   private boolean bbhxyeryfuvmfuffsml;

   public bvgzgwrclrwtmyyzdmz() {
      super(
         "fake-stats",
         "Fake Stats",
         "Shows your own name and stats on the sidebar and tab list. Blank stats get scrambled.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bmptaypabtwkqrzonfw
      );
   }

   private bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr bkctflqpmnptkckehdv(String var1, String... var2) {
      return new bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr(
         this.bkctflqpmnptkckehdv(
            var1.toLowerCase(Locale.ROOT), new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi(var1, ".gg/anubis")
         ),
         var2
      );
   }

   @Override
   public boolean bxwubizsxerxvvgyccx() {
      return true;
   }

   public static boolean bkctflqpmnptkckehdv(class_269 var0, class_8646 var1, class_266 var2) {
      bvgzgwrclrwtmyyzdmz var3 = bipcadmneubkfaugebx;
      if (var3 == null || var3.btymdqxjkevqtrjoquf || var1 != class_8646.field_45157) {
         return false;
      } else if (var2 != null && "anubis_fs".equals(var2.method_1113())) {
         return false;
      } else {
         var3.bdtsnufgzuzaqvxivlt = var2;
         if (var2 == null) {
            return false;
         } else {
            class_266 var4 = var3.bkctflqpmnptkckehdv(var0);
            if (var4 == null) {
               return false;
            } else {
               var3.btymdqxjkevqtrjoquf = true;

               try {
                  var0.method_1158(class_8646.field_45157, var4);
               } finally {
                  var3.btymdqxjkevqtrjoquf = false;
               }

               return true;
            }
         }
      }
   }

   public static class_2561 bkctflqpmnptkckehdv(UUID var0, class_2561 var1) {
      bvgzgwrclrwtmyyzdmz var2 = bipcadmneubkfaugebx;
      return var2 != null && var1 != null && bgwhwihbukxgcmfkmlw(var0) ? var2.brtrqdjaojhkiehriqq(var1) : var1;
   }

   public static class_5348 bkctflqpmnptkckehdv(class_5348 var0) {
      bvgzgwrclrwtmyyzdmz var2 = bipcadmneubkfaugebx;
      Object var1;
      if (var2 != null && var0 instanceof class_2561 var3) {
         var1 = var2.brtrqdjaojhkiehriqq(var3);
      } else {
         var1 = var0;
      }

      return (class_5348)var1;
   }

   public static class_9013 bkctflqpmnptkckehdv(class_9015 var0, final class_9013 var1) {
      final bvgzgwrclrwtmyyzdmz var2 = bipcadmneubkfaugebx;
      class_746 var3 = class_310.method_1551().field_1724;
      return var2 != null && var1 != null && var3 != null && var3.method_5820().equals(var0.method_5820()) ? new class_9013() {
         public int method_55397() {
            return var1.method_55397();
         }

         public boolean method_1131() {
            return var1.method_1131();
         }

         public class_9022 method_55400() {
            return var1.method_55400();
         }

         public class_5250 method_55399(class_9022 var1x) {
            return class_2561.method_43473().method_10852(var2.brtrqdjaojhkiehriqq(var1.method_55399(var1x)));
         }
      } : var1;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.biljdfeirulqaqeznfl = ThreadLocalRandom.current().nextLong();
      bipcadmneubkfaugebx = this;
      this.bkctflqpmnptkckehdv(
         com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya.TYPE, bjbuqboszjjecjhwvtr.POST, var1 -> this.bxqegnymqbwnrqvpjqo()
      );
      this.bxqegnymqbwnrqvpjqo();
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bajxpencdtmlmbbkhge = null;
      this.bpqukrznsehyzebyjft = null;
      this.bdtsnufgzuzaqvxivlt = null;
      this.bimwnqffbqxfyzpzxts = null;
      this.btymdqxjkevqtrjoquf = false;
      this.bbhxyeryfuvmfuffsml = false;
      bipcadmneubkfaugebx = this.blnkycjhotsdbmeggss() ? this : null;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      bipcadmneubkfaugebx = null;
      this.restore();
   }

   private void bxqegnymqbwnrqvpjqo() {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 == null) {
         this.bajxpencdtmlmbbkhge = null;
         this.bpqukrznsehyzebyjft = null;
         this.bdtsnufgzuzaqvxivlt = null;
         this.bimwnqffbqxfyzpzxts = null;
      } else {
         class_269 var2 = var1.field_1687.method_8428();
         if (var2 != this.bajxpencdtmlmbbkhge) {
            this.bajxpencdtmlmbbkhge = var2;
            this.bpqukrznsehyzebyjft = null;
            this.bdtsnufgzuzaqvxivlt = null;
         }

         class_266 var3 = var2.method_1189(class_8646.field_45157);
         if (this.bdtsnufgzuzaqvxivlt == null || this.bdtsnufgzuzaqvxivlt.method_1117() != var2) {
            class_266 var4 = this.bdtsnufgzuzaqvxivlt = var3 != null && !"anubis_fs".equals(var3.method_1113()) ? var3 : null;
         }

         if (this.bdtsnufgzuzaqvxivlt == null) {
            this.bimwnqffbqxfyzpzxts = null;
            if (this.bpqukrznsehyzebyjft != null && var3 == this.bpqukrznsehyzebyjft) {
               this.btymdqxjkevqtrjoquf = true;

               try {
                  var2.method_1158(class_8646.field_45157, null);
               } finally {
                  this.btymdqxjkevqtrjoquf = false;
               }
            }
         } else {
            class_266 var13 = this.bkctflqpmnptkckehdv(var2);
            if (var13 != null) {
               if (var2.method_1189(class_8646.field_45157) != var13) {
                  this.btymdqxjkevqtrjoquf = true;

                  try {
                     var2.method_1158(class_8646.field_45157, var13);
                  } finally {
                     this.btymdqxjkevqtrjoquf = false;
                  }
               }
            }
         }
      }
   }

   private class_266 bkctflqpmnptkckehdv(class_269 var1) {
      class_266 var2 = this.bdtsnufgzuzaqvxivlt;
      if (var2 != null && var2.method_1117() == var1) {
         class_266 var3 = var1.method_1170("anubis_fs");
         if (var3 == null) {
            var3 = var1.method_1168("anubis_fs", class_274.field_1468, class_2561.method_43473(), class_275.field_1472, false, var2.method_55384());
         }

         this.bpqukrznsehyzebyjft = var3;
         this.bajxpencdtmlmbbkhge = var1;
         var3.method_55382(var2.method_55384());
         this.bkctflqpmnptkckehdv(var1, var3, var2);
         return var3;
      } else {
         return this.bpqukrznsehyzebyjft;
      }
   }

   private void bkctflqpmnptkckehdv(class_269 var1, class_266 var2, class_266 var3) {
      ArrayList var7 = new ArrayList();

      for (class_9011 var9 : var1.method_1184(var3)) {
         if (!var9.method_55385()) {
            var7.add(var9);
         }
      }

      var7.sort(bznqjtvlqmogephbijj);
      if (var7.size() > 15) {
         var7.subList(15, var7.size()).clear();
      }

      class_2561 var5;
      class_2561 var6;
      var2.method_1121((var6 = this.bgwhwihbukxgcmfkmlw(var5 = bqvfnbleutdmpguxhqn(var3.method_1114()))) != null ? var6 : this.bkctflqpmnptkckehdv(var5, 0));
      boolean var21 = var6 != null;
      class_9022 var22 = var3.method_55380(class_9025.field_47567);
      this.bimwnqffbqxfyzpzxts = null;

      for (int var4 = 0; var4 < var7.size(); var4++) {
         class_9011 var10 = (class_9011)var7.get(var4);
         class_2561 var11 = bqvfnbleutdmpguxhqn(class_268.method_1142(var1.method_1164(var10.comp_2127()), var10.method_55387()));
         Object var12 = bqvfnbleutdmpguxhqn(var10.method_55386(var22));
         class_2561 var13 = this.bgwhwihbukxgcmfkmlw(var11);
         bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var14 = var13 == null ? this.brtrqdjaojhkiehriqq(var11.getString(), var12.getString()) : null;
         String var15 = var14 != null ? var14.stat().value().bftnhtyrririhlmzfns().strip() : "";
         String var16 = null;
         if (var13 != null) {
            var11 = var13;
            var21 = true;
         } else if (var15.isEmpty()) {
            var11 = this.bkctflqpmnptkckehdv(var11, var4 + 1);
            var12 = this.bkctflqpmnptkckehdv((class_2561)var12, var4 + 1);
            if (var14 != null) {
               var16 = (var14.inNumber() ? var12 : var11).getString().substring(var14.start(), var14.end());
            }
         } else {
            Object var17 = var14.inNumber() ? var12 : var11;
            var16 = bvgzgwrclrwtmyyzdmz(var17.getString().substring(var14.start(), var14.end()), var15);
            class_5250 var18 = bkctflqpmnptkckehdv((class_2561)var17, List.of(new int[]{var14.start(), var14.end()}), var16);
            var11 = (class_2561)(var14.inNumber() ? this.bkctflqpmnptkckehdv(var11, var4 + 1) : var18);
            var12 = var14.inNumber() ? var18 : this.bkctflqpmnptkckehdv((class_2561)var12, var4 + 1);
         }

         if (var14 != null && var14.stat() == this.byrbaowwyxgnydrqiqn) {
            this.bimwnqffbqxfyzpzxts = var16;
         }

         class_9015 var25 = class_9015.method_55422(bdmvtagzavpyabgrtov(var4));
         var1.method_1195(var25.method_5820());
         class_9014 var26 = var1.method_1180(var25, var2);
         var26.method_55410(var10.comp_2128());
         var26.method_55411(var11);
         var26.method_55412(new class_9021((class_2561)var12));
      }

      for (int var20 = var7.size(); var20 < 15; var20++) {
         class_9015 var23 = class_9015.method_55422(bdmvtagzavpyabgrtov(var20));
         if (var1.method_55430(var23, var2) != null) {
            var1.method_1155(var23, var2);
         }
      }

      if (!var21 && !this.biqhvdvhpxozvkromwd.bftnhtyrririhlmzfns().isBlank() && !this.bbhxyeryfuvmfuffsml) {
         this.bbhxyeryfuvmfuffsml = true;
         this.bkctflqpmnptkckehdv(var1, var7, var22, var5);
      }
   }

   private void bkctflqpmnptkckehdv(class_269 var1, List<class_9011> var2, class_9022 var3, class_2561 var4) {
      StringBuilder var5 = new StringBuilder("title: ").append(bmwotcneisoiblmrzis(var4.getString()));

      for (class_9011 var7 : var2) {
         class_2561 var8 = bqvfnbleutdmpguxhqn(class_268.method_1142(var1.method_1164(var7.comp_2127()), var7.method_55387()));
         var5.append("\n  ")
            .append(bmwotcneisoiblmrzis(var8.getString()))
            .append(" | ")
            .append(bmwotcneisoiblmrzis(bqvfnbleutdmpguxhqn(var7.method_55386(var3)).getString()));
      }

      bqnodvmopzwjpduilws.info("Fake Stats: no sidebar line shows the name {}\n{}", brdfxyarnwqpfjhpsor(), var5);
   }

   private static String bmwotcneisoiblmrzis(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length());

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 >= ' ' && var3 < 127) {
            var1.append(var3);
         } else {
            var1.append(String.format("\\u%04X", var3));
         }
      }

      return var1.toString();
   }

   private void restore() {
      class_269 var2 = this.bajxpencdtmlmbbkhge;
      class_266 var3 = this.bdtsnufgzuzaqvxivlt;
      class_266 var4 = this.bpqukrznsehyzebyjft;
      this.bajxpencdtmlmbbkhge = null;
      this.bpqukrznsehyzebyjft = null;
      this.bdtsnufgzuzaqvxivlt = null;
      this.bimwnqffbqxfyzpzxts = null;
      if (var2 != null) {
         if (var2.method_1189(class_8646.field_45157) == var4) {
            class_266 var5 = var3 != null && var3.method_1117() == var2 ? var3 : null;
            var2.method_1158(class_8646.field_45157, var5);
         }

         class_266 var1;
         if ((var1 = var2.method_1170("anubis_fs")) != null) {
            var2.method_1194(var1);
         }
      }
   }

   private bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv brtrqdjaojhkiehriqq(String var1, String var2) {
      for (bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr var4 : this.bldlzaphywjcdkfnwdd) {
         int[] var5 = bkctflqpmnptkckehdv(var1, var4);
         if (var5 != null && var5[0] < var5[1]) {
            return new bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(var4, false, var5[0], var5[1]);
         }

         if (var5 != null) {
            return new bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(var4, true, 0, var2.length());
         }

         var5 = bkctflqpmnptkckehdv(var2, var4);
         if (var5 != null) {
            return new bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(var4, true, var5[0], var5[1]);
         }
      }

      return null;
   }

   private static int[] bkctflqpmnptkckehdv(String var0, bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr var1) {
      for (String var5 : var1.markers()) {
         int var7 = bqvfnbleutdmpguxhqn(var0, var5);
         if (var7 >= 0) {
            int var8 = var0.length();
            int var6 = var7 + var5.length();

            while (var6 < var8 && (Character.isWhitespace(var0.charAt(var6)) || var0.charAt(var6) == ':')) {
               var6++;
            }

            while (var8 > var6 && Character.isWhitespace(var0.charAt(var8 - 1))) {
               var8--;
            }

            return new int[]{var6, var8};
         }
      }

      return null;
   }

   private static int bqvfnbleutdmpguxhqn(String var0, String var1) {
      String var2 = bxdxajmsfkjpujdopoo(var0);
      boolean var3 = benumylyzzmtucdkghr(var1.charAt(0));
      boolean var4 = benumylyzzmtucdkghr(var1.charAt(var1.length() - 1));

      for (int var5 = 0; var5 + var1.length() <= var2.length(); var5++) {
         int var6 = var5 + var1.length();
         if (var2.regionMatches(true, var5, var1, 0, var1.length())
            && (!var3 || var5 <= 0 || !benumylyzzmtucdkghr(var2.charAt(var5 - 1)))
            && (!var4 || var6 >= var2.length() || !benumylyzzmtucdkghr(var2.charAt(var6)))) {
            return var5;
         }
      }

      return -1;
   }

   private static String bxdxajmsfkjpujdopoo(String var0) {
      char[] var1 = var0.toCharArray();

      for (int var2 = 0; var2 < var1.length; var2++) {
         int var3 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ".indexOf(var1[var2]);
         if (var3 >= 0) {
            var1[var2] = (char)(97 + var3);
         }
      }

      return new String(var1);
   }

   private static boolean benumylyzzmtucdkghr(char var0) {
      return Character.isLetterOrDigit(var0) || var0 == '_';
   }

   private static String brdfxyarnwqpfjhpsor() {
      class_746 var0 = class_310.method_1551().field_1724;
      return var0 != null ? var0.method_7334().name() : null;
   }

   private class_2561 bgwhwihbukxgcmfkmlw(class_2561 var1) {
      String var3 = brdfxyarnwqpfjhpsor();
      int var2 = var3 != null ? bqvfnbleutdmpguxhqn(var1.getString(), var3) : -1;
      if (var2 < 0) {
         return null;
      } else {
         String var5 = this.biqhvdvhpxozvkromwd.bftnhtyrririhlmzfns().strip();
         return (class_2561)(var5.isEmpty() ? var1 : bkctflqpmnptkckehdv(var1, List.of(new int[]{var2, var2 + var3.length()}), var5));
      }
   }

   private static String bvgzgwrclrwtmyyzdmz(String var0, String var1) {
      String var2 = var1.startsWith("$") ? var1.substring(1).strip() : var1;
      return var0.startsWith("$") ? "$" + var2 : var2;
   }

   private String bgkpnddqulluguzvmfg() {
      String var2 = this.byrbaowwyxgnydrqiqn.value().bftnhtyrririhlmzfns().strip();
      String var1 = var2.isEmpty() ? this.bimwnqffbqxfyzpzxts : var2;
      if (var1 == null) {
         return null;
      } else {
         var1 = var1.startsWith("$") ? var1.substring(1).strip() : var1.strip();
         return var1.isEmpty() ? null : var1;
      }
   }

   private class_2561 brtrqdjaojhkiehriqq(class_2561 var1) {
      String var2 = this.bgkpnddqulluguzvmfg();
      if (var2 != null && var1.getString().indexOf(36) >= 0) {
         class_2561 var3 = bqvfnbleutdmpguxhqn(var1);
         Matcher var4 = bssqfskmfsllaifvpzp.matcher(var3.getString());
         ArrayList var5 = new ArrayList();

         while (var4.find()) {
            var5.add(new int[]{var4.start(1), var4.end(1)});
         }

         return (class_2561)(var5.isEmpty() ? var1 : bkctflqpmnptkckehdv(var3, var5, var2));
      } else {
         return var1;
      }
   }

   private static boolean bgwhwihbukxgcmfkmlw(UUID var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      return var1 != null && var1.method_5667().equals(var0);
   }

   private static class_2561 bqvfnbleutdmpguxhqn(class_2561 var0) {
      if (var0.getString().indexOf(167) < 0) {
         return var0;
      } else {
         class_5250 var1 = class_2561.method_43473();
         StringBuilder var2 = new StringBuilder();
         class_2583[] var3 = new class_2583[]{null};
         class_5223.method_27476(var0, class_2583.field_24360, (var3x, var4, var5) -> {
            if (var3[0] != null && !var4.equals(var3[0])) {
               var1.method_10852(class_2561.method_43470(var2.toString()).method_10862(var3[0]));
               var2.setLength(0);
            }

            var3[0] = var4;
            var2.appendCodePoint(var5);
            return true;
         });
         if (!var2.isEmpty()) {
            var1.method_10852(class_2561.method_43470(var2.toString()).method_10862(var3[0]));
         }

         return var1;
      }
   }

   private static class_5250 bkctflqpmnptkckehdv(class_2561 var0, List<int[]> var1, String var2) {
      if (var0.getString().isEmpty()) {
         return class_2561.method_43470(var2);
      } else {
         class_5250 var3 = class_2561.method_43473();
         int[] var4 = new int[]{0};
         int[] var5 = new int[]{0};
         var0.method_27658((var5x, var6) -> {
            int var7 = var4[0];
            int var8 = var7 + var6.length();
            int var9 = var7;

            while (var9 < var8) {
               int[] var10 = var5[0] < var1.size() ? (int[])var1.get(var5[0]) : null;
               if (var10 == null || var10[0] >= var8) {
                  var3.method_10852(class_2561.method_43470(var6.substring(var9 - var7)).method_10862(var5x));
                  var9 = var8;
               } else if (var9 < var10[0]) {
                  var3.method_10852(class_2561.method_43470(var6.substring(var9 - var7, var10[0] - var7)).method_10862(var5x));
                  var9 = var10[0];
               } else {
                  if (var9 == var10[0]) {
                     var3.method_10852(class_2561.method_43470(var2).method_10862(var5x));
                  }

                  if ((var9 = Math.min(var8, var10[1])) == var10[1]) {
                     var5[0]++;
                  }
               }
            }

            var4[0] = var8;
            return Optional.empty();
         }, class_2583.field_24360);
         return var3;
      }
   }

   private static String bdmvtagzavpyabgrtov(int var0) {
      return new String(new char[]{'\ue000', (char)(57360 + var0)});
   }

   private class_2561 bkctflqpmnptkckehdv(class_2561 var1, int var2) {
      if (var1 == null) {
         return class_2561.method_43473();
      } else {
         class_5250 var3 = class_2561.method_43473();
         boolean[] var4 = new boolean[]{false};
         int[] var5 = new int[]{0};
         var1.method_27658((var5x, var6) -> {
            String var7 = this.bkctflqpmnptkckehdv(var6, var2, var5);
            if (!var7.equals(var6)) {
               var4[0] = true;
            }

            var3.method_10852(class_2561.method_43470(var7).method_10862(var5x));
            return Optional.empty();
         }, class_2583.field_24360);
         return (class_2561)(var4[0] ? var3 : var1);
      }
   }

   private String bkctflqpmnptkckehdv(String var1, int var2, int[] var3) {
      StringBuilder var4 = null;
      int var5 = 0;

      while (var5 < var1.length()) {
         int var6 = var1.codePointAt(var5);
         if (!Character.isDigit(var6)) {
            if (var4 != null) {
               var4.appendCodePoint(var6);
            }

            var5 += Character.charCount(var6);
         } else {
            int var8 = var5;

            while (true) {
               if (var8 < var1.length()) {
                  int var9 = var1.codePointAt(var8);
                  int var10 = Character.charCount(var9);
                  if (Character.isDigit(var9)) {
                     var8 += var10;
                     continue;
                  }

                  if ((var9 == 44 || var9 == 46) && var8 + var10 < var1.length() && Character.isDigit(var1.codePointAt(var8 + var10))) {
                     var8 += var10;
                     continue;
                  }
               }

               String var12 = var1.substring(var5, var8);
               int var13 = var3[0]++;
               String var11 = this.bkctflqpmnptkckehdv(var2, var13, var12);
               if (var4 == null) {
                  if (!var11.equals(var12)) {
                     var4 = new StringBuilder(var1.length()).append(var1, 0, var5).append(var11);
                  }
               } else {
                  var4.append(var11);
               }

               var5 = var8;
               break;
            }
         }
      }

      return var4 == null ? var1 : var4.toString();
   }

   private String bkctflqpmnptkckehdv(int var1, int var2, String var3) {
      int var8 = 0;

      for (int var9 = 0; var9 < var3.length(); var9++) {
         char var10 = var3.charAt(var9);
         if (var10 >= '0' && var10 <= '9') {
            var8++;
         }
      }

      if (var8 == 0) {
         return var3;
      } else if (var8 > 15) {
         return this.benumylyzzmtucdkghr(var1, var2, var3);
      } else {
         long var19 = 0L;

         for (int var11 = 0; var11 < var3.length(); var11++) {
            char var12 = var3.charAt(var11);
            if (var12 >= '0' && var12 <= '9') {
               var19 = var19 * 10L + (var12 - '0');
            }
         }

         long var20 = bvdpwmeksstpuskuqac(var8);
         long var13 = Long.remainderUnsigned(batqmzqcbmuzfjtbnmu(this.biljdfeirulqaqeznfl ^ var1 * 1315423911L ^ var2 * 2654435761L ^ var8), var20);
         if (var13 == 0L) {
            var13 = 1L;
         }

         boolean var5;
         long var6;
         if ((var6 = bkctflqpmnptkckehdv(var19, var13, var20, var8, var5 = var3.charAt(0) == '0' && var8 > 1)) == var19) {
            var6 = bkctflqpmnptkckehdv(var19, var13 == var20 - 1L ? 1L : var13 + 1L, var20, var8, var5);
         }

         String var4;
         if ((var4 = Long.toString(var6)).length() < var8) {
            var4 = "0".repeat(var8 - var4.length()) + var4;
         }

         StringBuilder var15 = new StringBuilder(var3.length());
         int var16 = 0;

         for (int var17 = 0; var17 < var3.length(); var17++) {
            char var18 = var3.charAt(var17);
            if (var18 >= '0' && var18 <= '9') {
               var15.append(var4.charAt(var16++));
            } else {
               var15.append(var18);
            }
         }

         return var15.toString();
      }
   }

   private static long bkctflqpmnptkckehdv(long var0, long var2, long var4, int var6, boolean var7) {
      long var8 = Math.floorMod(var0 + var2, var4);
      if (!var7 && var6 > 1 && var8 < var4 / 10L) {
         var8 += var4 / 10L;
      }

      return var8;
   }

   private String benumylyzzmtucdkghr(int var1, int var2, String var3) {
      long var4 = batqmzqcbmuzfjtbnmu(this.biljdfeirulqaqeznfl ^ var1 * 1315423911L ^ var2);
      StringBuilder var6 = new StringBuilder(var3.length());
      int var7 = 0;
      boolean var8 = true;

      for (int var9 = 0; var9 < var3.length(); var9++) {
         char var10 = var3.charAt(var9);
         if (var10 >= '0' && var10 <= '9') {
            int var11 = (int)Long.remainderUnsigned(batqmzqcbmuzfjtbnmu(var4 + var7), 9L) + 1;
            int var12 = (var10 - '0' + var11) % 10;
            if (var8 && var12 == 0) {
               var12 = var11;
            }

            var8 = false;
            var6.append((char)(48 + var12));
            var7++;
         } else {
            var6.append(var10);
         }
      }

      return var6.toString();
   }

   private static long bvdpwmeksstpuskuqac(int var0) {
      long var1 = 1L;

      for (int var3 = 0; var3 < var0; var3++) {
         var1 *= 10L;
      }

      return var1;
   }

   private static long batqmzqcbmuzfjtbnmu(long var0) {
      var0 = (var0 ^ var0 >>> 30) * -4658895280553007687L;
      var0 = (var0 ^ var0 >>> 27) * -7723592293110705685L;
      return var0 ^ var0 >>> 31;
   }

   @Environment(EnvType.CLIENT)
   private record benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi value, String[] markers) {
   }

   @Environment(EnvType.CLIENT)
   private record bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr stat, boolean inNumber, int start, int end) {
   }
}
