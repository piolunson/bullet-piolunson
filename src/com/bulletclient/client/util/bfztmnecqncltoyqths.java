package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;

public final class bfztmnecqncltoyqths {
   private static final String bruhfyvqgyukzvrfrfe = "[+-]?\\d{1,8}(?:\\.\\d{1,6})?";
   private static final Pattern bzeysftwqqaldbtdwuf = Pattern.compile("(?i)\\b([xyz])\\s*[:=]\\s*[+-]?\\d{1,8}(?:\\.\\d{1,6})?");
   private static final Pattern bfbueqiqsiegbniogkp = Pattern.compile(
      "(?i)\\b(XYZ|Block|Chunk|Position|Coordinates?|Coords?)\\s*[:=]\\s*[+-]?\\d{1,8}(?:\\.\\d{1,6})?(?:\\s*[,/; ]\\s*[+-]?\\d{1,8}(?:\\.\\d{1,6})?){1,3}"
   );
   private static final Pattern bglsxnfbgxpxzywdray = Pattern.compile(
      "(?<![\\w.])[+-]?\\d{1,8}(?:\\.\\d{1,6})?\\s*[,/]\\s*[+-]?\\d{1,8}(?:\\.\\d{1,6})?\\s*[,/]\\s*[+-]?\\d{1,8}(?:\\.\\d{1,6})?(?![\\w.])"
   );
   private static final Pattern bubarccsioqvcqaacra = Pattern.compile(
      "(?<![\\w.])[+-]?\\d{1,8}(?:\\.\\d{1,6})?[ \\t]{1,4}[+-]?\\d{1,8}(?:\\.\\d{1,6})?[ \\t]{1,4}[+-]?\\d{1,8}(?:\\.\\d{1,6})?(?![\\w.])"
   );
   private static final Pattern bdjmhrdzabrvqogtmdr = Pattern.compile("(?<![\\w.])(?:\\d{1,3}\\.){3}\\d{1,3}(?::\\d{1,5})?(?![\\w.])");
   private static final Pattern badhkrdvxkxfztmaxbg = Pattern.compile(
      "(?i)(?<![\\w.-])(?:[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?\\.)+[a-z]{2,24}(?::\\d{1,5})?(?![\\w.-])"
   );
   private static final Pattern byzlftupybwpwvbdpnf = Pattern.compile(
      "(?i)(?<![a-f0-9])[a-f0-9]{8}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{12}(?![a-f0-9])"
   );
   private static final Pattern btbpmxrbggbxkgpvhhp = Pattern.compile("(?i)(?<![\\w:])(?:[a-f0-9]{0,4}:){2,7}[a-f0-9]{0,4}(?:%[a-z0-9]+)?(?![\\w:])");

   private bfztmnecqncltoyqths() {
   }

   public static String bkctflqpmnptkckehdv(String var0, bfztmnecqncltoyqths.bkctflqpmnptkckehdv var1) {
      if (var0 == null || var0.isEmpty() || var1 == null) {
         return var0;
      } else if (!var1.coordinates && !var1.addresses && !var1.accounts) {
         return var0;
      } else if (var0.length() > 8192) {
         return "[hidden long text]";
      } else {
         String var2 = var0;
         if (var1.accounts) {
            for (String var4 : var1.identifiers) {
               var2 = Pattern.compile("(?i)(?<![A-Za-z0-9_])" + Pattern.quote(var4) + "(?![A-Za-z0-9_])").matcher(var2).replaceAll("[hidden]");
            }

            var2 = byzlftupybwpwvbdpnf.matcher(var2).replaceAll("[account hidden]");
         }

         if (var1.addresses) {
            for (String var11 : var1.servers) {
               var2 = var2.replace(var11, "[server hidden]");
            }

            var2 = bdjmhrdzabrvqogtmdr.matcher(var2).replaceAll("[server hidden]");
            var2 = btbpmxrbggbxkgpvhhp.matcher(var2).replaceAll("[server hidden]");
            var2 = badhkrdvxkxfztmaxbg.matcher(var2).replaceAll("[server hidden]");
         }

         if (var1.coordinates) {
            var2 = bfbueqiqsiegbniogkp.matcher(var2).replaceAll("$1: [coords hidden]");
            var2 = bzeysftwqqaldbtdwuf.matcher(var2).replaceAll("$1: [hidden]");
            var2 = bglsxnfbgxpxzywdray.matcher(var2).replaceAll("[coords hidden]");
            var2 = bubarccsioqvcqaacra.matcher(var2).replaceAll("[coords hidden]");
         }

         return var2;
      }
   }

   private static List<String> bmmkgxmjvlxlvmqsszn(List<String> var0) {
      ArrayList var1 = new ArrayList();
      if (var0 != null) {
         for (String var3 : var0) {
            if (var1.size() >= 8) {
               break;
            }

            if (var3 != null && !var3.isBlank() && var3.length() <= 256) {
               var1.add(var3);
            }
         }
      }

      var1.sort(Comparator.comparingInt(String::length).reversed());
      return List.copyOf(var1);
   }

   public record bkctflqpmnptkckehdv(boolean coordinates, boolean addresses, boolean accounts, List<String> identifiers, List<String> servers) {
      public bkctflqpmnptkckehdv(boolean coordinates, boolean addresses, boolean accounts, List<String> identifiers, List<String> servers) {
         identifiers = bfztmnecqncltoyqths.bmmkgxmjvlxlvmqsszn(identifiers);
         servers = bfztmnecqncltoyqths.bmmkgxmjvlxlvmqsszn(servers);
         this.coordinates = coordinates;
         this.addresses = addresses;
         this.accounts = accounts;
         this.identifiers = identifiers;
         this.servers = servers;
      }
   }
}
