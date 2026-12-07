package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.URI;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record brldcjxawxwtrmxcasb(String discordId, String displayName, String avatarUrl) {
   private static final Pattern ID = Pattern.compile("[1-9][0-9]{15,19}");
   private static final Pattern AVATAR = Pattern.compile("/avatars/([1-9][0-9]{15,19})/((?:a_)?[0-9a-f]{32})\\.(png|gif)");
   private static final Pattern DEFAULT_AVATAR = Pattern.compile("/embed/avatars/([0-5])\\.png");
   private static final Pattern SIZE = Pattern.compile("size=(?:16|32|64|128|256|512|1024|2048|4096)");

   public brldcjxawxwtrmxcasb(String discordId, String displayName, String avatarUrl) {
      if (discordId != null && ID.matcher(discordId).matches()) {
         Long.parseUnsignedLong(discordId);
         if (displayName == null) {
            throw new IllegalArgumentException("Missing Discord name");
         } else {
            displayName = displayName.strip();
            if (!displayName.isEmpty()
               && displayName.length() <= 80
               && displayName.indexOf(167) < 0
               && !displayName.codePoints().anyMatch(Character::isISOControl)) {
               avatarUrl = canonicalAvatar(discordId, avatarUrl);
               this.discordId = discordId;
               this.displayName = displayName;
               this.avatarUrl = avatarUrl;
            } else {
               throw new IllegalArgumentException("Invalid Discord name");
            }
         }
      } else {
         throw new IllegalArgumentException("Invalid Discord owner");
      }
   }

   public static brldcjxawxwtrmxcasb fromSignedPayload(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            String var1 = string(var0, "discord_id");
            String var2 = string(var0, "discord_name");
            String var3 = string(var0, "discord_avatar");
            return var1 != null && var2 != null && var3 != null ? new brldcjxawxwtrmxcasb(var1, var2, var3) : null;
         } catch (RuntimeException var4) {
            return null;
         }
      }
   }

   private static String string(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isString() ? var2.getAsString() : null;
   }

   private static String canonicalAvatar(String var0, String var1) {
      if (var1 != null && var1.length() <= 512) {
         URI var2 = URI.create(var1);
         if ("https".equalsIgnoreCase(var2.getScheme())
            && "cdn.discordapp.com".equalsIgnoreCase(var2.getHost())
            && var2.getRawUserInfo() == null
            && var2.getRawFragment() == null
            && (var2.getPort() == -1 || var2.getPort() == 443)
            && (var2.getRawQuery() == null || SIZE.matcher(var2.getRawQuery()).matches())) {
            String var3 = var2.getRawPath();
            if (var3 == null) {
               throw new IllegalArgumentException("Missing Discord avatar path");
            } else {
               Matcher var4 = AVATAR.matcher(var3);
               if (var4.matches()) {
                  if (!var0.equals(var4.group(1))) {
                     throw new IllegalArgumentException("Discord avatar owner mismatch");
                  } else {
                     boolean var5 = var4.group(2).startsWith("a_");
                     if (var4.group(3).equals("gif") && !var5) {
                        throw new IllegalArgumentException("Static Discord avatar cannot use GIF");
                     } else {
                        return "https://cdn.discordapp.com/avatars/" + var0 + "/" + var4.group(2) + (var5 ? ".gif" : ".png") + "?size=128";
                     }
                  }
               } else if (DEFAULT_AVATAR.matcher(var3).matches()) {
                  return "https://cdn.discordapp.com" + var3 + "?size=128";
               } else {
                  throw new IllegalArgumentException("Unsupported Discord avatar path");
               }
            }
         } else {
            throw new IllegalArgumentException("Untrusted Discord avatar location");
         }
      } else {
         throw new IllegalArgumentException("Missing Discord avatar");
      }
   }
}
