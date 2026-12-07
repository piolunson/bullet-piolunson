package com.bulletclient.client.util;

import java.io.IOException;
import java.nio.file.DirectoryIteratorException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

public final class bqhugqakrgdlophkxjs {
   public static final int bbqiyyfgepikrfmkohj = 200;
   public static final int bhsrvqtebpkqhrrxdmq = 4096;

   private bqhugqakrgdlophkxjs() {
   }

   public static bqhugqakrgdlophkxjs.bfxqezogxjgsojjjzvw brjmflnnuwtobramjjj(List<bqhugqakrgdlophkxjs.benumylyzzmtucdkghr> var0) {
      ArrayDeque var1 = new ArrayDeque();
      HashSet var2 = new HashSet();
      HashSet var3 = new HashSet();
      ArrayList var4 = new ArrayList();
      int var5 = 0;
      boolean var6 = false;

      for (bqhugqakrgdlophkxjs.benumylyzzmtucdkghr var8 : var0) {
         if (var8 != null && var8.path() != null && var1.size() < 8) {
            Path var9 = var8.path().toAbsolutePath().normalize();
            if (!var9.toString().startsWith("\\\\")) {
               var1.addLast(new bqhugqakrgdlophkxjs.bvvjsfohvxmiundfxqx(var9, var8.label(), 0));
            }
         }
      }

      while (!var1.isEmpty() && var5 < 4096) {
         bqhugqakrgdlophkxjs.bvvjsfohvxmiundfxqx var22 = (bqhugqakrgdlophkxjs.bvvjsfohvxmiundfxqx)var1.removeFirst();

         Path var24;
         try {
            var24 = var22.path().toRealPath();
         } catch (SecurityException | IOException var18) {
            continue;
         }

         if (var2.add(var24) && Files.isDirectory(var24, new LinkOption[0])) {
            int var25 = 0;
            int var10 = Math.max(128, 4096 / Math.max(1, Math.min(8, var0.size())));

            try {
               DirectoryStream var11 = Files.newDirectoryStream(var24);

               try {
                  for (Path var13 : var11) {
                     if (++var25 > var10) {
                        var6 = true;
                        break;
                     }

                     if (++var5 > 4096) {
                        var6 = true;
                        break;
                     }

                     try {
                        if (!Files.isSymbolicLink(var13)) {
                           if (Files.isDirectory(var13, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
                              if (var22.depth() < 2) {
                                 if (var1.size() < 128) {
                                    var1.addLast(new bqhugqakrgdlophkxjs.bvvjsfohvxmiundfxqx(var13, var22.label(), var22.depth() + 1));
                                 } else {
                                    var6 = true;
                                 }
                              }
                           } else {
                              String var14 = var13.getFileName().toString();
                              String var15 = var14.toLowerCase(Locale.ROOT);
                              if ((var15.endsWith(".schem") || var15.endsWith(".litematic"))
                                 && Files.isRegularFile(var13, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
                                 Path var16 = var13.toAbsolutePath().normalize();
                                 if (var3.add(var16)) {
                                    var4.add(
                                       new bqhugqakrgdlophkxjs.bkctflqpmnptkckehdv(
                                          var16, var14, var22.label(), Files.size(var13), Files.getLastModifiedTime(var13).toMillis()
                                       )
                                    );
                                 }
                              }
                           }
                        }
                     } catch (SecurityException | IOException var19) {
                     }
                  }
               } catch (Throwable var20) {
                  if (var11 != null) {
                     try {
                        var11.close();
                     } catch (Throwable var17) {
                        var20.addSuppressed(var17);
                     }
                  }

                  throw var20;
               }

               if (var11 != null) {
                  var11.close();
               }
            } catch (SecurityException | DirectoryIteratorException | IOException var21) {
            }
         }
      }

      if (!var1.isEmpty()) {
         var6 = true;
      }

      var4.sort(
         Comparator.comparingLong(bqhugqakrgdlophkxjs.bkctflqpmnptkckehdv::modified)
            .reversed()
            .thenComparing(bqhugqakrgdlophkxjs.bkctflqpmnptkckehdv::name, String.CASE_INSENSITIVE_ORDER)
      );
      if (var4.size() > 200) {
         var4 = new ArrayList(var4.subList(0, 200));
         var6 = true;
      }

      String var23 = var4.isEmpty()
         ? "No files found. Put a .schem or .litematic in Downloads or your schematics folder, then Refresh."
         : (var6 ? "Showing the newest files. Keep schematics in the schematics folder for easier access." : "Click a file to load it.");
      return new bqhugqakrgdlophkxjs.bfxqezogxjgsojjjzvw(var4, var6, var23);
   }

   public record benumylyzzmtucdkghr(Path path, String label) {
   }

   public record bfxqezogxjgsojjjzvw(List<bqhugqakrgdlophkxjs.bkctflqpmnptkckehdv> entries, boolean limited, String message) {
      public bfxqezogxjgsojjjzvw(List<bqhugqakrgdlophkxjs.bkctflqpmnptkckehdv> entries, boolean limited, String message) {
         entries = List.copyOf(entries);
         this.entries = entries;
         this.limited = limited;
         this.message = message;
      }
   }

   public record bkctflqpmnptkckehdv(Path path, String name, String folder, long bytes, long modified) {
   }

   private record bvvjsfohvxmiundfxqx(Path path, String label, int depth) {
   }
}
