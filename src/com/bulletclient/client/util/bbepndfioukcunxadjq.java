package com.bulletclient.client.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;

public final class bbepndfioukcunxadjq {
   private static final DateTimeFormatter bpbqwkyrkqmstshlgbn = DateTimeFormatter.ofPattern("uuuuMMdd-HHmmss-SSS").withZone(ZoneOffset.UTC);

   private bbepndfioukcunxadjq() {
   }

   public static Path bkctflqpmnptkckehdv(Path var0, bnodjjmkijhlnichxfc.bfxqezogxjgsojjjzvw var1, String var2, int var3) throws IOException {
      if (var1 != null && !var1.entries().isEmpty()) {
         Files.createDirectories(var0);
         if (Files.isSymbolicLink(var0)) {
            throw new IOException("Packet log directory must not be a symbolic link");
         } else {
            Path var4 = var0.toRealPath();
            StringBuilder var5 = new StringBuilder("# PacketLog metadata only; outgoing means send invocation, not confirmed delivery.\n")
               .append("# reason=")
               .append("disconnect".equals(var2) ? "disconnect" : "manual")
               .append("; overwritten=")
               .append(var1.dropped())
               .append("\n")
               .append("# sequence | ms since start | client tick | direction | packet class\n");

            for (bnodjjmkijhlnichxfc.benumylyzzmtucdkghr var7 : var1.entries()) {
               var5.append(var7.sequence())
                  .append(" | ")
                  .append(var7.milliseconds())
                  .append(" | ")
                  .append(var7.clientTick())
                  .append(" | ")
                  .append(var7.direction())
                  .append(" | ")
                  .append(var7.packetClass())
                  .append('\n');
            }

            String var11 = "packet-log-" + bpbqwkyrkqmstshlgbn.format(Instant.now()) + "-";

            for (int var12 = 0; var12 < 64; var12++) {
               Path var8 = var4.resolve(var11 + var12 + ".txt").normalize();
               if (!var4.equals(var8.getParent())) {
                  throw new IOException("Packet log path escaped its directory");
               }

               try {
                  Files.writeString(var8, var5, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);
                  bkctflqpmnptkckehdv(var4, var8, Math.max(2, Math.min(64, var3)));
                  return var8;
               } catch (FileAlreadyExistsException var10) {
               }
            }

            throw new IOException("No free packet-log filename");
         }
      } else {
         return null;
      }
   }

   private static void bkctflqpmnptkckehdv(Path var0, Path var1, int var2) throws IOException {
      ArrayList var3 = new ArrayList();
      int var4 = 0;
      DirectoryStream var5 = Files.newDirectoryStream(var0);

      try {
         for (Path var7 : var5) {
            if (++var4 > 10000) {
               throw new IOException("Packet log directory entry limit exceeded");
            }

            Path var8 = var7.toAbsolutePath().normalize();
            if (var0.equals(var8.getParent())
               && var8.getFileName().toString().matches("packet-log-\\d{8}-\\d{6}-\\d{3}-\\d{1,2}\\.txt")
               && Files.isRegularFile(var8, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
               var3.add(var8);
            }
         }
      } catch (Throwable var10) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (var5 != null) {
         var5.close();
      }

      var3.sort(Comparator.comparing(var0x -> var0x.getFileName().toString()));
      int var11 = Math.max(0, var3.size() - var2);

      for (Path var13 : var3) {
         if (var11 == 0) {
            break;
         }

         if (!var13.equals(var1) && var0.equals(var13.getParent()) && !Files.isSymbolicLink(var13)) {
            Files.delete(var13);
            var11--;
         }
      }
   }
}
