package com.bulletclient.client.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public final class bpzotoruksazpirqayu {
   public static final String bqhhibhvbmmzpsbpzeb = "combat-last-flag.txt";

   private bpzotoruksazpirqayu() {
   }

   public static void bkctflqpmnptkckehdv(Path var0, String var1, String var2) throws IOException {
      if (!var1.matches("[a-zA-Z0-9_-]{1,80}")) {
         throw new IllegalArgumentException("capture ID");
      } else {
         byte[] var3 = var2.getBytes(StandardCharsets.UTF_8);
         if (var3.length > 65536) {
            throw new IllegalArgumentException("report size");
         } else {
            Path var4 = var0.toAbsolutePath().normalize();
            Files.createDirectories(var4);
            bkctflqpmnptkckehdv(var4.resolve("combat-flag-" + var1 + ".txt"), var3);
            bkctflqpmnptkckehdv(var4.resolve("combat-last-flag.txt"), var3);
            Stream var5 = Files.list(var4);

            try {
               List var6 = var5.filter(var0x -> var0x.getFileName().toString().matches("combat-flag-[a-zA-Z0-9_-]{1,80}\\.txt"))
                  .sorted(Comparator.comparing(var0x -> var0x.getFileName().toString()))
                  .toList();

               for (int var7 = 0; var7 < var6.size() - 20; var7++) {
                  Files.deleteIfExists((Path)var6.get(var7));
               }
            } catch (Throwable var9) {
               if (var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            if (var5 != null) {
               var5.close();
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(Path var0, byte[] var1) throws IOException {
      Path var2 = var0.resolveSibling(var0.getFileName() + ".pending");
      IOException var3 = null;

      try {
         Files.write(var2, var1, new OpenOption[0]);

         try {
            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var12) {
            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
         }
      } catch (IOException var13) {
         var3 = var13;
         throw var13;
      } finally {
         try {
            Files.deleteIfExists(var2);
         } catch (IOException var14) {
            if (var3 == null) {
               throw var14;
            }

            var3.addSuppressed(var14);
         }
      }
   }
}
