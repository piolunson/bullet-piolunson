package com.bulletclient.client.util;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public record bepdoysokkaokjgcnpg(bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv source, String localFile) {
   public static final bepdoysokkaokjgcnpg DEFAULT = new bepdoysokkaokjgcnpg(bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv.DISCORD, "");
   private static final int MAX_JSON_BYTES = 20480;

   public bepdoysokkaokjgcnpg(bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv source, String localFile) {
      if (source == null) {
         throw new IllegalArgumentException("Missing avatar source");
      } else {
         localFile = localFile == null ? "" : localFile;
         if (localFile.isEmpty()
            || localFile.length() <= 4096
               && !localFile.codePoints().anyMatch(Character::isISOControl)
               && Path.of(localFile).isAbsolute()
               && Path.of(localFile).getFileName() != null) {
            this.source = source;
            this.localFile = localFile;
         } else {
            throw new IllegalArgumentException("Invalid local avatar path");
         }
      }
   }

   public static bepdoysokkaokjgcnpg read(Path var0) {
      try {
         InputStream var1 = Files.newInputStream(var0);

         bepdoysokkaokjgcnpg var10;
         label52: {
            bepdoysokkaokjgcnpg var6;
            try {
               byte[] var2 = var1.readNBytes(20481);
               if (var2.length > 20480) {
                  var10 = DEFAULT;
                  break label52;
               }

               JsonObject var3 = JsonParser.parseString(new String(var2, StandardCharsets.UTF_8)).getAsJsonObject();
               String var4 = var3.get("source").getAsString();
               String var5 = var3.has("localFile") ? var3.get("localFile").getAsString() : "";
               var6 = new bepdoysokkaokjgcnpg(bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv.valueOf(var4), var5);
            } catch (Throwable var8) {
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var7) {
                     var8.addSuppressed(var7);
                  }
               }

               throw var8;
            }

            if (var1 != null) {
               var1.close();
            }

            return var6;
         }

         if (var1 != null) {
            var1.close();
         }

         return var10;
      } catch (RuntimeException | IOException var9) {
         return DEFAULT;
      }
   }

   public static void write(Path var0, bepdoysokkaokjgcnpg var1) throws IOException {
      Path var2 = var0.toAbsolutePath().normalize().getParent();
      if (var2 == null) {
         throw new IOException("Missing avatar preference directory");
      } else {
         Files.createDirectories(var2);
         JsonObject var3 = new JsonObject();
         var3.addProperty("version", 1);
         var3.addProperty("source", var1.source.name());
         var3.addProperty("localFile", var1.localFile);
         Path var4 = Files.createTempFile(var2, "avatar-", ".tmp");

         try {
            Files.writeString(var4, var3.toString(), StandardCharsets.UTF_8);

            try {
               Files.move(var4, var0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException var9) {
               Files.move(var4, var0, StandardCopyOption.REPLACE_EXISTING);
            }
         } finally {
            Files.deleteIfExists(var4);
         }
      }
   }

   public static enum bkctflqpmnptkckehdv {
      DISCORD,
      LOCAL;
   }
}
