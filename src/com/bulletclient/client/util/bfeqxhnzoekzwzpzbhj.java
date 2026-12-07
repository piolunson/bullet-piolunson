package com.bulletclient.client.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.loader.api.FabricLoader;

public final class bfeqxhnzoekzwzpzbhj {
   private static final int bggfjdthibplmysmnof = 2097152;
   private static final Gson bdajgbhewzfaoxdoqav = new GsonBuilder().setPrettyPrinting().create();

   private bfeqxhnzoekzwzpzbhj() {
   }

   private static Path bdkvztpzvprgqmrojlt(String var0) throws IOException {
      if (var0 != null && var0.matches("[A-Za-z0-9][A-Za-z0-9._-]{0,31}")) {
         Path var1 = FabricLoader.getInstance().getConfigDir().resolve("bclient").resolve("inventory-templates").toAbsolutePath().normalize();
         if (Files.isSymbolicLink(var1)) {
            throw new IOException("Template directory must not be a link");
         } else {
            Files.createDirectories(var1);
            Path var2 = var1.resolve(var0 + ".json").normalize();
            if (var2.getParent().equals(var1) && !Files.isSymbolicLink(var2)) {
               return var2;
            } else {
               throw new IOException("Invalid template path");
            }
         }
      } else {
         throw new IOException("Use a short local template name");
      }
   }

   public static void bkctflqpmnptkckehdv(String var0, bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var1) throws IOException {
      if (var1.slots().size() == 46 && var1.cursor().empty()) {
         JsonObject var2 = new JsonObject();
         var2.addProperty("format", 1);
         var2.addProperty("matching", "Full native components; stack counts are preserved when arranging the layout");
         JsonObject var3 = new JsonObject();

         for (int var4 = 9; var4 <= 45; var4++) {
            var3.addProperty(Integer.toString(var4), ((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var1.slots().get(var4)).key());
         }

         var2.add("slots", var3);
         byte[] var13 = bdajgbhewzfaoxdoqav.toJson(var2).getBytes(StandardCharsets.UTF_8);
         if (var13.length > 2097152) {
            throw new IOException("Template exceeds the local size limit");
         } else {
            Path var5 = bdkvztpzvprgqmrojlt(var0);
            Path var6 = Files.createTempFile(var5.getParent(), ".inventory-", ".tmp");

            try {
               Files.write(var6, var13, new OpenOption[0]);

               try {
                  Files.move(var6, var5, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
               } catch (AtomicMoveNotSupportedException var11) {
                  Files.move(var6, var5, StandardCopyOption.REPLACE_EXISTING);
               }
            } finally {
               Files.deleteIfExists(var6);
            }
         }
      } else {
         throw new IOException("Use your player inventory with an empty cursor");
      }
   }

   public static Map<Integer, String> bspmfqgmspmbgjdultg(String var0) throws IOException {
      Path var1 = bdkvztpzvprgqmrojlt(var0);
      if (Files.isRegularFile(var1, new LinkOption[]{LinkOption.NOFOLLOW_LINKS}) && Files.size(var1) <= 2097152L) {
         JsonObject var2;
         try {
            var2 = JsonParser.parseString(Files.readString(var1, StandardCharsets.UTF_8)).getAsJsonObject();
         } catch (RuntimeException var8) {
            throw new IOException("Invalid template JSON", var8);
         }

         if (var2.has("format") && var2.get("format").getAsInt() == 1 && var2.has("slots")) {
            LinkedHashMap var3 = new LinkedHashMap();

            try {
               for (Entry var5 : var2.getAsJsonObject("slots").entrySet()) {
                  int var6 = Integer.parseInt((String)var5.getKey());
                  String var7 = ((JsonElement)var5.getValue()).getAsString();
                  if (var6 < 9 || var6 > 45 || var7.length() > 32768 || !var7.isEmpty() && var7.indexOf(124) < 1) {
                     throw new IllegalArgumentException();
                  }

                  var3.put(var6, var7);
               }
            } catch (RuntimeException var9) {
               throw new IOException("Invalid inventory template entries", var9);
            }

            if (var3.size() != 37) {
               throw new IOException("The template must contain inventory, hotbar and offhand");
            } else {
               return Map.copyOf(var3);
            }
         } else {
            throw new IOException("Unsupported template format");
         }
      } else {
         throw new IOException("Template is missing or exceeds the local size limit");
      }
   }
}
