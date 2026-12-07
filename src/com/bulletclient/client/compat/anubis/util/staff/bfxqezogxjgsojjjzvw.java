package com.bulletclient.client.compat.anubis.util.staff;

import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bfxqezogxjgsojjjzvw {
   public static final String bifgduwnxntdxfbljnn = "owner, co-owner, manager, admin, administrator, developer, dev, sr-admin, sr-mod, senior-mod, moderator, mod, trial-mod, sr-helper, senior-helper, helper, trial-helper, support, staff";
   public static final String bwocuodagclmgbkatct = "U+2605 U+2606 U+2726 U+2727 U+272A U+272F U+2730 U+2B50";
   public static final String bunbpqcqfzriywouqwk = "Ranks + Markers + Team";
   public static final String brcicgxswueygzgbgbp = "Ranks";
   public static final String bkvzlyxkmsljovkjbgn = "Markers";
   public static final String brshsouadhbgdxxhwua = "Team Rank";
   public static final int bmlvdpteevlifvzcxqr = 5;
   private static final String bqrxhpsaozpwxzounvn = "Staff";
   private static final Pattern bwxwlgwjcumvfgnvtsp = Pattern.compile("(?i)(?:u\\+|\\\\u)([0-9a-f]{4,6})");
   private static final Pattern brudwqiwmsvlxibifrn = Pattern.compile("^(\\d{2})-");
   private static final int bztgttrrsahnuhswuhb = 3;
   private static final int bnznesrisvczeyohhol = 100;
   private static final Map<String, String> byrxfguzagtwndbbgvd = Map.ofEntries(
      Map.entry("owner", "Owner"),
      Map.entry("coowner", "Co-Owner"),
      Map.entry("manager", "Manager"),
      Map.entry("admin", "Admin"),
      Map.entry("administrator", "Admin"),
      Map.entry("sradmin", "Sr. Admin"),
      Map.entry("developer", "Dev"),
      Map.entry("dev", "Dev"),
      Map.entry("srmod", "Sr. Mod"),
      Map.entry("seniormod", "Sr. Mod"),
      Map.entry("moderator", "Mod"),
      Map.entry("mod", "Mod"),
      Map.entry("trialmod", "Trial Mod"),
      Map.entry("srhelper", "Sr. Helper"),
      Map.entry("seniorhelper", "Sr. Helper"),
      Map.entry("helper", "Helper"),
      Map.entry("trialhelper", "Trial Helper"),
      Map.entry("support", "Support"),
      Map.entry("staff", "Staff"),
      Map.entry("builder", "Builder")
   );
   private static final Map<Integer, Character> bpccskucqgzrdgcrvup = bqkikojboqlzerjlvfe();
   private static final char bbiwmykazfvjobvykke = 'ǫ';
   private final boolean bitehrxwbxsvsvbfyaq;
   private final boolean blcdnazqijgptysmyjc;
   private final boolean bqlhexzqipjmuhrqnno;
   private final int beudaxpyczsocfpnjxf;
   private final Map<String, Integer> bsjqcqrmdmavayhoczn = new HashMap();
   private final List<bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr> bbjzseetjklyxvgadtu = new ArrayList();
   private final Set<Integer> bevezzlhuekzhmrigpm;
   private final boolean bsqbgeizkuvoqfzjyux;
   private final Set<String> bmmtzkufvdnzvngjkau;
   private final Set<String> bmdswfdromwxdmjjigo;

   public bfxqezogxjgsojjjzvw(String var1, String var2, String var3, boolean var4, int var5, String var6, String var7) {
      this.bitehrxwbxsvsvbfyaq = "Ranks + Markers + Team".equals(var1) || "Ranks".equals(var1);
      this.blcdnazqijgptysmyjc = "Ranks + Markers + Team".equals(var1) || "Markers".equals(var1);
      this.bqlhexzqipjmuhrqnno = "Ranks + Markers + Team".equals(var1) || "Team Rank".equals(var1);
      this.beudaxpyczsocfpnjxf = var5;
      this.bsqbgeizkuvoqfzjyux = var4;

      for (String var11 : var2.split(",")) {
         String var12 = var11.trim();
         String var13 = bazocfconrpuzngevyy(var12).replace(" ", "");
         if (!var13.isEmpty() && !this.bsjqcqrmdmavayhoczn.containsKey(var13)) {
            this.bsjqcqrmdmavayhoczn.put(var13, this.bbjzseetjklyxvgadtu.size());
            this.bbjzseetjklyxvgadtu
               .add(new bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr(var13, (String)byrxfguzagtwndbbgvd.getOrDefault(var13, bsyfbbcmziiejvzepzp(var12))));
         }
      }

      this.bevezzlhuekzhmrigpm = buuuwxrkhcvqfgqfdsm(var3);
      this.bmmtzkufvdnzvngjkau = bogltrkimytylbnqqve(var6);
      this.bmdswfdromwxdmjjigo = bogltrkimytylbnqqve(var7);
   }

   public bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(String var1, String var2, String... var3) {
      if (var1 != null && !var1.isEmpty()) {
         String var6 = var1.toLowerCase(Locale.ROOT);
         if (this.bmdswfdromwxdmjjigo.contains(var6)) {
            return null;
         } else {
            StringBuilder var7 = new StringBuilder();

            for (String var11 : var3) {
               if (var11 != null && !var11.isEmpty()) {
                  var7.append(var11).append(' ');
               }
            }

            if (var2 != null && !var2.isEmpty()) {
               var7.append(var2).append(' ');
            }

            String var12 = bjbuqboszjjecjhwvtr(bpsbszsfilaibrjmqxe(var7.toString()), var1);
            bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var5 = this.bitehrxwbxsvsvbfyaq ? this.bckkgzckssokflycpoy(var12) : null;
            if (var5 != null) {
               return new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var5.label(), (Integer)this.bsjqcqrmdmavayhoczn.get(var5.folded()));
            } else {
               int var4 = this.bqlhexzqipjmuhrqnno ? bbcnwnsagshdshpfueg(var2) : -1;
               if (var4 >= 0 && var4 <= this.beudaxpyczsocfpnjxf) {
                  return new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(bziigdqomabhegwdmdh(var4), this.bbjzseetjklyxvgadtu.size() + var4);
               } else {
                  return (!this.blcdnazqijgptysmyjc || !this.bvnzeoacxveukyzsydh(var12)) && !this.bmmtzkufvdnzvngjkau.contains(var6)
                     ? null
                     : new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv("Staff", this.bbjzseetjklyxvgadtu.size() + 100);
               }
            }
         }
      } else {
         return null;
      }
   }

   public static int bbcnwnsagshdshpfueg(String var0) {
      if (var0 != null && var0.length() >= 3) {
         Matcher var1 = brudwqiwmsvlxibifrn.matcher(var0);
         return var1.lookingAt() ? Integer.parseInt(var1.group(1)) : -1;
      } else {
         return -1;
      }
   }

   public static String bziigdqomabhegwdmdh(int var0) {
      return var0 < 10 ? "0" + var0 : Integer.toString(var0);
   }

   private bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr bckkgzckssokflycpoy(String var1) {
      if (this.bbjzseetjklyxvgadtu.isEmpty()) {
         return null;
      } else {
         List var3 = bnajuncdednwkyrwmey(var1);
         int var4 = Integer.MAX_VALUE;
         int var5 = 0;

         while (var5 < var3.size()) {
            int var2 = 0;

            for (int var6 = Math.min(3, var3.size() - var5); var6 >= 1; var6--) {
               Integer var7 = (Integer)this.bsjqcqrmdmavayhoczn.get(String.join("", var3.subList(var5, var5 + var6)));
               if (var7 != null) {
                  var4 = Math.min(var4, var7);
                  var2 = var6;
                  break;
               }
            }

            var5 += Math.max(1, var2);
         }

         return var4 == Integer.MAX_VALUE ? null : (bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr)this.bbjzseetjklyxvgadtu.get(var4);
      }
   }

   static List<String> bnajuncdednwkyrwmey(String var0) {
      String var1 = bazocfconrpuzngevyy(var0);
      ArrayList var2 = new ArrayList();
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < var1.length(); var4++) {
         char var5 = var1.charAt(var4);
         if (var5 >= 'a' && var5 <= 'z') {
            var3.append(var5);
         } else if (!var3.isEmpty()) {
            var2.add(var3.toString());
            var3.setLength(0);
         }
      }

      if (!var3.isEmpty()) {
         var2.add(var3.toString());
      }

      return var2;
   }

   static String bpsbszsfilaibrjmqxe(String var0) {
      if (var0.indexOf(167) < 0) {
         return var0;
      } else {
         StringBuilder var1 = new StringBuilder(var0.length());

         for (int var2 = 0; var2 < var0.length(); var2++) {
            char var3 = var0.charAt(var2);
            if (var3 == 167) {
               var2++;
            } else {
               var1.append(var3);
            }
         }

         return var1.toString();
      }
   }

   static String bazocfconrpuzngevyy(String var0) {
      String var2 = Normalizer.normalize(var0.replace('ǫ', 'q'), Form.NFKD);
      StringBuilder var3 = new StringBuilder(var2.length());
      int var4 = 0;

      while (var4 < var2.length()) {
         int var1 = var2.codePointAt(var4);
         if (Character.getType(var1) != 6) {
            Character var5 = (Character)bpccskucqgzrdgcrvup.get(var1);
            if (var5 != null) {
               var3.append(var5);
            } else {
               int var6 = Character.toLowerCase(var1);
               var3.append(var6 >= 97 && var6 <= 122 ? (char)var6 : ' ');
            }
         }

         var4 += Character.charCount(var1);
      }

      return var3.toString();
   }

   private boolean bvnzeoacxveukyzsydh(String var1) {
      int var3 = 0;

      while (var3 < var1.length()) {
         int var2 = var1.codePointAt(var3);
         if (this.bevezzlhuekzhmrigpm.contains(var2) || this.bsqbgeizkuvoqfzjyux && botfyukitwjxupepajb(var2)) {
            return true;
         }

         var3 += Character.charCount(var2);
      }

      return false;
   }

   public static boolean botfyukitwjxupepajb(int var0) {
      return var0 >= 57344 && var0 <= 63743 || var0 >= 983040 && var0 <= 1048573 || var0 >= 1048576 && var0 <= 1114109;
   }

   static Set<Integer> buuuwxrkhcvqfgqfdsm(String var0) {
      HashSet var1 = new HashSet();

      for (String var5 : var0.split("[,\\s]+")) {
         if (!var5.isEmpty()) {
            Matcher var6 = bwxwlgwjcumvfgnvtsp.matcher(var5);
            if (var6.matches()) {
               int var7 = Integer.parseInt(var6.group(1), 16);
               if (Character.isValidCodePoint(var7)) {
                  var1.add(var7);
               }
            } else {
               var5.codePoints().forEach(var1::add);
            }
         }
      }

      return var1;
   }

   private static Set<String> bogltrkimytylbnqqve(String var0) {
      HashSet var1 = new HashSet();

      for (String var5 : var0.split("[,\\s]+")) {
         if (!var5.isEmpty()) {
            var1.add(var5.toLowerCase(Locale.ROOT));
         }
      }

      return var1;
   }

   private static String bjbuqboszjjecjhwvtr(String var0, String var1) {
      String var3 = var0.toLowerCase(Locale.ROOT);
      String var2;
      if (!var3.contains(var2 = var1.toLowerCase(Locale.ROOT))) {
         return var0;
      } else {
         StringBuilder var4 = new StringBuilder(var0.length());
         int var5 = 0;

         for (int var6 = var3.indexOf(var2); var6 >= 0; var6 = var3.indexOf(var2, var5)) {
            var4.append(var0, var5, var6).append(' ');
            var5 = var6 + var2.length();
         }

         return var4.append(var0, var5, var0.length()).toString();
      }
   }

   private static String bsyfbbcmziiejvzepzp(String var0) {
      String var1 = var0.trim();
      return var1.isEmpty() ? "Staff" : var1.substring(0, 1).toUpperCase(Locale.ROOT) + var1.substring(1);
   }

   private static Map<Integer, Character> bqkikojboqlzerjlvfe() {
      int[] var0 = new int[]{
         7424, 665, 7428, 7429, 7431, 42800, 610, 668, 618, 7434, 7435, 671, 7437, 628, 7439, 7448, 42927, 640, 42801, 7451, 7452, 7456, 7457, 655, 7458
      };
      String var1 = "abcdefghijklmnopqrstuvwyz";
      HashMap var2 = new HashMap();

      for (int var3 = 0; var3 < var0.length; var3++) {
         var2.put(var0[var3], var1.charAt(var3));
      }

      return Map.copyOf(var2);
   }

   @Environment(EnvType.CLIENT)
   private record benumylyzzmtucdkghr(String folded, String label) {
   }

   @Environment(EnvType.CLIENT)
   public record bkctflqpmnptkckehdv(String rank, int seniority) {
   }
}
