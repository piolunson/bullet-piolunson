package com.bulletclient.client.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;

public final class bjwwbevxigxfpogrjnv {
   private final List<bjwwbevxigxfpogrjnv.benumylyzzmtucdkghr> bfknfyixpfrcmxtrsfg = new ArrayList();
   private long burydxibtswdhidzfjl;

   public boolean bkctflqpmnptkckehdv(bjwwbevxigxfpogrjnv.bkctflqpmnptkckehdv var1, bplvcsrhljnbrdcrqen.bfxqezogxjgsojjjzvw var2, int var3, long var4) {
      int var6 = var2.minX() + (var2.maxX() - var2.minX()) / 2;
      int var7 = var2.minY() + (var2.maxY() - var2.minY()) / 2;
      int var8 = var2.minZ() + (var2.maxZ() - var2.minZ()) / 2;

      for (int var9 = 0; var9 < this.bfknfyixpfrcmxtrsfg.size(); var9++) {
         bjwwbevxigxfpogrjnv.benumylyzzmtucdkghr var10 = (bjwwbevxigxfpogrjnv.benumylyzzmtucdkghr)this.bfknfyixpfrcmxtrsfg.get(var9);
         if (var10.scope.equals(var1)
            && Math.abs((long)var10.x - var6) <= var3
            && Math.abs((long)var10.y - var7) <= var3
            && Math.abs((long)var10.z - var8) <= var3) {
            if (var2.members().size() > var10.containers) {
               this.bfknfyixpfrcmxtrsfg
                  .set(
                     var9,
                     new bjwwbevxigxfpogrjnv.benumylyzzmtucdkghr(var1, var6, var7, var8, var2.members().size(), var10.firstSeen, Math.max(var10.lastSeen, var4))
                  );
               this.burydxibtswdhidzfjl++;
            }

            return false;
         }
      }

      if (this.bfknfyixpfrcmxtrsfg.size() == 512) {
         this.bfknfyixpfrcmxtrsfg.removeFirst();
      }

      this.bfknfyixpfrcmxtrsfg.add(new bjwwbevxigxfpogrjnv.benumylyzzmtucdkghr(var1, var6, var7, var8, var2.members().size(), var4, var4));
      this.burydxibtswdhidzfjl++;
      return true;
   }

   public List<bjwwbevxigxfpogrjnv.benumylyzzmtucdkghr> bgqtryiycsrotboqiyi() {
      return List.copyOf(this.bfknfyixpfrcmxtrsfg);
   }

   public long bkdofoiebojynzflwtr() {
      return this.burydxibtswdhidzfjl;
   }

   public void bzujzkwqutjsgvveokp(Path var1) throws IOException {
      if (Files.exists(var1, new LinkOption[0])) {
         if (Files.size(var1) > 262144L) {
            throw new IOException("Stash history exceeds 256 KiB");
         } else {
            ArrayList var2 = new ArrayList();
            BufferedReader var3 = Files.newBufferedReader(var1, StandardCharsets.UTF_8);

            try {
               if (!"# StashFinder v1".equals(var3.readLine())) {
                  throw new IOException("Unknown stash history version");
               }

               String var4;
               while ((var4 = var3.readLine()) != null) {
                  if (var4.length() <= 512 && var2.size() < 512) {
                     String[] var5 = var4.split("\\t", -1);
                     if (var5.length != 9) {
                        throw new IOException("Malformed stash history");
                     }

                     try {
                        bjwwbevxigxfpogrjnv.benumylyzzmtucdkghr var6 = new bjwwbevxigxfpogrjnv.benumylyzzmtucdkghr(
                           new bjwwbevxigxfpogrjnv.bkctflqpmnptkckehdv(var5[0], var5[1], var5[2]),
                           Integer.parseInt(var5[3]),
                           Integer.parseInt(var5[4]),
                           Integer.parseInt(var5[5]),
                           Integer.parseInt(var5[6]),
                           Long.parseLong(var5[7]),
                           Long.parseLong(var5[8])
                        );
                        if (Math.abs(var6.x) <= 30000000L
                           && Math.abs(var6.z) <= 30000000L
                           && Math.abs(var6.y) <= 4096L
                           && var6.containers >= 2
                           && var6.containers <= 1024
                           && var6.firstSeen >= 0L
                           && var6.lastSeen >= var6.firstSeen) {
                           var2.add(var6);
                           continue;
                        }

                        throw new IllegalArgumentException("Out-of-range stash history");
                     } catch (IllegalArgumentException var8) {
                        throw new IOException("Malformed stash history", var8);
                     }
                  }

                  throw new IOException("Stash history limit exceeded");
               }
            } catch (Throwable var9) {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var7) {
                     var9.addSuppressed(var7);
                  }
               }

               throw var9;
            }

            if (var3 != null) {
               var3.close();
            }

            this.bfknfyixpfrcmxtrsfg.clear();
            this.bfknfyixpfrcmxtrsfg.addAll(var2);
         }
      }
   }

   public void bimobfjadcpavqmkrgb(Path var1) throws IOException {
      Files.createDirectories(var1.getParent());
      StringBuilder var2 = new StringBuilder("# StashFinder v1\n");

      for (bjwwbevxigxfpogrjnv.benumylyzzmtucdkghr var4 : this.bfknfyixpfrcmxtrsfg) {
         var2.append(var4.scope.serverHash)
            .append('\t')
            .append(var4.scope.worldHash)
            .append('\t')
            .append(var4.scope.dimension)
            .append('\t')
            .append(var4.x)
            .append('\t')
            .append(var4.y)
            .append('\t')
            .append(var4.z)
            .append('\t')
            .append(var4.containers)
            .append('\t')
            .append(var4.firstSeen)
            .append('\t')
            .append(var4.lastSeen)
            .append('\n');
      }

      Path var10 = Files.createTempFile(var1.getParent(), "stash-finder-", ".tmp");

      try {
         Files.writeString(var10, var2, StandardCharsets.UTF_8);

         try {
            Files.move(var10, var1, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var8) {
            Files.move(var10, var1, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var10);
      }
   }

   public static String bjabjsvpifxsuivbkzq(String var0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0.getBytes(StandardCharsets.UTF_8)));
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException(var2);
      }
   }

   public record benumylyzzmtucdkghr(bjwwbevxigxfpogrjnv.bkctflqpmnptkckehdv scope, int x, int y, int z, int containers, long firstSeen, long lastSeen) {
   }

   public record bkctflqpmnptkckehdv(String serverHash, String worldHash, String dimension) {
      public bkctflqpmnptkckehdv(String serverHash, String worldHash, String dimension) {
         if (serverHash != null
            && serverHash.matches("[0-9a-f]{64}")
            && worldHash != null
            && worldHash.matches("[0-9a-f]{64}")
            && dimension != null
            && dimension.matches("[a-z0-9_.-]+:[a-z0-9_./-]{1,120}")) {
            this.serverHash = serverHash;
            this.worldHash = worldHash;
            this.dimension = dimension;
         } else {
            throw new IllegalArgumentException("Invalid stash scope");
         }
      }
   }
}
