package com.bulletclient.client.util;

import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class blklinadntqrwjehngz {
   private static final Set<String> bspsffkxogsvnklwtoz = Set.of("disconnect.timeout", "disconnect.endOfStream", "multiplayer.disconnect.server_shutdown");
   private static final List<String> bllsklobdrtatwqaqqb = List.of(
      "banned",
      "ban:",
      "ban ",
      "whitelist",
      "white-list",
      "blacklist",
      "authentication",
      "authenticate",
      "invalid session",
      "login",
      "incompatible",
      "outdated",
      "protocol",
      "version",
      "kicked",
      "kick:",
      "denied",
      "not allowed",
      "permission",
      "suspended",
      "account",
      "captcha",
      "verify",
      "verification",
      "proxy",
      "vpn",
      "transfer"
   );

   private blklinadntqrwjehngz() {
   }

   public static boolean bvvjsfohvxmiundfxqx(List<String> var0, String var1) {
      if (var0 != null && var0.size() <= 32 && var1 != null && var1.length() <= 512) {
         String var2 = var1.toLowerCase(Locale.ROOT);
         if (!var2.matches("(?s).*\\bban\\b.*") && !bllsklobdrtatwqaqqb.stream().anyMatch(var2::contains)) {
            for (String var4 : var0) {
               if (var4 != null && var4.length() <= 160) {
                  String var5 = var4.toLowerCase(Locale.ROOT);
                  if (!var5.contains("ban")
                     && !var5.contains("whitelist")
                     && !var5.contains("login")
                     && !var5.contains("auth")
                     && !var5.contains("incompatible")
                     && !var5.contains("outdated")
                     && !var5.contains("invalid")
                     && !var5.contains("kick")
                     && !var5.contains("denied")
                     && !var5.contains("transfer")) {
                     continue;
                  }

                  return false;
               }

               return false;
            }

            return var0.stream().anyMatch(bspsffkxogsvnklwtoz::contains)
               ? true
               : var2.equals("timed out")
                  || var2.equals("connection timed out")
                  || var2.equals("end of stream")
                  || var2.equals("connection reset")
                  || var2.equals("connection reset by peer")
                  || var2.equals("server closed")
                  || var2.equals("server is restarting")
                  || var0.contains("disconnect.genericReason")
                     && (var2.contains("connection reset") || var2.contains("connection timed out") || var2.contains("end of stream"));
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
