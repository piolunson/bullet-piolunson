package com.bulletclient.client.util;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.zip.GZIPInputStream;

public final class bevykvzvdwacgnyioih {
   private static final int binxfoisurhqxbljfmp = 8388608;
   private static final int bugqkhwvqywwwfvpxgl = 16777216;
   private static final int bxpzjizpypanoimwipa = 327680;
   private static final int byhvmdpcfmwglebdabz = 131072;

   private bevykvzvdwacgnyioih() {
   }

   public static bngkmnybykltjerwmep befdkyxdvwlsgqbwruu(Path var0) throws IOException {
      if (var0 == null || !var0.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".schem")) {
         throw new IOException("Choose a Sponge .schem file (v2/v3 geometry and block states)");
      } else if (Files.isRegularFile(var0, new LinkOption[0]) && Files.size(var0) <= 8388608L) {
         BufferedInputStream var1 = new BufferedInputStream(Files.newInputStream(var0));

         bngkmnybykltjerwmep var2;
         try {
            var2 = bkctflqpmnptkckehdv(var1, var0.getFileName().toString());
         } catch (Throwable var5) {
            try {
               var1.close();
            } catch (Throwable var4) {
               var5.addSuppressed(var4);
            }

            throw var5;
         }

         var1.close();
         return var2;
      } else {
         throw new IOException("Schematic must be a regular file of at most 8 MiB");
      }
   }

   public static bngkmnybykltjerwmep bkctflqpmnptkckehdv(InputStream var0, String var1) throws IOException {
      BufferedInputStream var2 = var0 instanceof BufferedInputStream var3 ? var3 : new BufferedInputStream(var0);
      var2.mark(2);
      int var10 = var2.read();
      int var4 = var2.read();
      var2.reset();
      if (var10 == 31 && var4 == 139) {
         GZIPInputStream var5 = new GZIPInputStream(new FilterInputStream(var2) {
            public void close() {
            }
         });

         bngkmnybykltjerwmep var6;
         try {
            var6 = benumylyzzmtucdkghr(var5, var1);
         } catch (Throwable var9) {
            try {
               var5.close();
            } catch (Throwable var8) {
               var9.addSuppressed(var8);
            }

            throw var9;
         }

         var5.close();
         return var6;
      } else {
         return benumylyzzmtucdkghr(var2, var1);
      }
   }

   static Map<String, Object> batqmzqcbmuzfjtbnmu(Path var0) throws IOException {
      if (Files.isRegularFile(var0, new LinkOption[0]) && Files.size(var0) <= 8388608L) {
         BufferedInputStream var1 = new BufferedInputStream(Files.newInputStream(var0));

         Map var5;
         label49: {
            Map var4;
            try {
               var1.mark(2);
               int var2 = var1.read();
               int var3 = var1.read();
               var1.reset();
               if (var2 == 31 && var3 == 139) {
                  GZIPInputStream var11 = new GZIPInputStream(var1);

                  try {
                     var5 = bvvjsfohvxmiundfxqx(var11);
                  } catch (Throwable var9) {
                     try {
                        var11.close();
                     } catch (Throwable var8) {
                        var9.addSuppressed(var8);
                     }

                     throw var9;
                  }

                  var11.close();
                  break label49;
               }

               var4 = bvvjsfohvxmiundfxqx(var1);
            } catch (Throwable var10) {
               try {
                  var1.close();
               } catch (Throwable var7) {
                  var10.addSuppressed(var7);
               }

               throw var10;
            }

            var1.close();
            return var4;
         }

         var1.close();
         return var5;
      } else {
         throw new IOException("Choose a schematic file smaller than 8 MiB");
      }
   }

   private static Map<String, Object> bvvjsfohvxmiundfxqx(InputStream var0) throws IOException {
      DataInputStream var1 = new DataInputStream(new bevykvzvdwacgnyioih.bkctflqpmnptkckehdv(var0, 16777216L));
      if (var1.readUnsignedByte() != 10) {
         throw new IOException("Schematic root must be an NBT compound");
      } else {
         var1.readUTF();
         bevykvzvdwacgnyioih.benumylyzzmtucdkghr var2 = new bevykvzvdwacgnyioih.benumylyzzmtucdkghr(var1);
         Map var3 = compound(var2.bbcnwnsagshdshpfueg(10, 0), "root");
         if (var1.read() != -1) {
            throw new IOException("Trailing NBT data after the schematic root");
         } else {
            return var3;
         }
      }
   }

   private static bngkmnybykltjerwmep benumylyzzmtucdkghr(InputStream var0, String var1) throws IOException {
      Map var2 = bvvjsfohvxmiundfxqx(var0);
      if (var2.get("Schematic") instanceof Map) {
         var2 = compound(var2.get("Schematic"), "Schematic");
      }

      int var3 = bgwhwihbukxgcmfkmlw(var2.get("Version"), "Version");
      if (var3 != 2 && var3 != 3) {
         throw new IOException("Only Sponge .schem versions 2 and 3 are supported");
      } else {
         int var4 = bgwhwihbukxgcmfkmlw(var2.get("Width"), "Width");
         int var5 = bgwhwihbukxgcmfkmlw(var2.get("Height"), "Height");
         int var6 = bgwhwihbukxgcmfkmlw(var2.get("Length"), "Length");
         long var7 = (long)var4 * var5 * var6;
         if (var4 >= 1 && var4 <= 128 && var5 >= 1 && var5 <= 128 && var6 >= 1 && var6 <= 128 && var7 <= 65536L) {
            bsxubcxqdnuuobulofm(var2.get("Entities"), "entities");
            bsxubcxqdnuuobulofm(var2.get("BlockEntities"), "block entities");
            Map var9 = var3 == 3 ? compound(var2.get("Blocks"), "Blocks") : var2;
            bsxubcxqdnuuobulofm(var9.get("BlockEntities"), "block entities");
            Map var10 = compound(var9.get("Palette"), "Palette");
            if (!var10.isEmpty() && var10.size() <= 4096) {
               HashMap var11 = new HashMap();

               for (Entry var13 : var10.entrySet()) {
                  int var14 = bgwhwihbukxgcmfkmlw(var13.getValue(), "Palette index");
                  if (var14 >= 0 && var14 <= 4095 && var11.put(var14, (String)var13.getKey()) == null) {
                     if (((String)var13.getKey()).length() <= 512
                        && ((String)var13.getKey()).matches("[a-z0-9_.-]+:[a-z0-9_./-]+(?:\\[[a-z0-9_]+=[a-z0-9_.-]+(?:,[a-z0-9_]+=[a-z0-9_.-]+)*\\])?")) {
                        int var15 = ((String)var13.getKey()).indexOf(91);
                        if (var15 < 0) {
                           continue;
                        }

                        HashSet var16 = new HashSet();

                        for (String var20 : ((String)var13.getKey()).substring(var15 + 1, ((String)var13.getKey()).length() - 1).split(",")) {
                           if (!var16.add(var20.substring(0, var20.indexOf(61)))) {
                              throw new IOException("Duplicate palette block-state property");
                           }
                        }
                        continue;
                     }

                     throw new IOException("Invalid palette block-state syntax");
                  }

                  throw new IOException("Palette indices must be unique and between 0 and 4095");
               }

               if (!(var9.get(var3 == 3 ? "Data" : "BlockData") instanceof byte[] var23)) {
                  throw new IOException("Block data must be a VarInt byte array");
               } else {
                  int[] var24 = new int[]{0, 0, 0};
                  if (var2.containsKey("Offset")) {
                     if (!(var2.get("Offset") instanceof int[] var25) || var25.length != 3) {
                        throw new IOException("Offset must contain exactly three integers");
                     }

                     var24 = var25;
                  }

                  for (int var33 : var24) {
                     if (Math.abs(var33) > 2048L) {
                        throw new IOException("Schematic offset exceeds 2048 blocks");
                     }
                  }

                  ArrayList var27 = new ArrayList();
                  int var30 = 0;

                  for (int var32 = 0; var32 < var7; var32++) {
                     int var34 = 0;
                     int var35 = 0;

                     int var36;
                     do {
                        if (var30 >= var23.length || var35 == 5) {
                           throw new IOException("Truncated or oversized block VarInt");
                        }

                        var36 = var23[var30++] & 255;
                        if (var35 == 4 && (var36 & 248) != 0) {
                           throw new IOException("Block VarInt overflows a positive integer");
                        }

                        var34 |= (var36 & 127) << 7 * var35++;
                     } while ((var36 & 128) != 0);

                     String var21 = (String)var11.get(var34);
                     if (var21 == null) {
                        throw new IOException("Block data references a missing palette state");
                     }

                     if (!bngkmnybykltjerwmep.air(var21)) {
                        var27.add(
                           new bngkmnybykltjerwmep.bkctflqpmnptkckehdv(
                              var32 % var4 + var24[0], var32 / (var4 * var6) + var24[1], var32 / var4 % var6 + var24[2], var21
                           )
                        );
                     }
                  }

                  if (var30 != var23.length) {
                     throw new IOException("Block data has trailing cells");
                  } else if (var27.isEmpty()) {
                     throw new IOException("Schematic contains no non-air blocks");
                  } else {
                     return new bngkmnybykltjerwmep(var27, var1 + " (Sponge v" + var3 + ", " + var4 + "x" + var6 + "x" + var5 + ")");
                  }
               }
            } else {
               throw new IOException("Palette needs 1-4096 states");
            }
         } else {
            throw new IOException("Schematic exceeds 128 per axis or 65,536 cells");
         }
      }
   }

   private static void bsxubcxqdnuuobulofm(Object var0, String var1) throws IOException {
      if (var0 != null && !(var0 instanceof List var2 && var2.isEmpty())) {
         throw new IOException("This geometry importer does not support " + var1 + " or their NBT");
      }
   }

   private static int bgwhwihbukxgcmfkmlw(Object var0, String var1) throws IOException {
      if (var0 instanceof Number var2 && !(var0 instanceof Float) && !(var0 instanceof Double)) {
         long var3 = var2.longValue();
         if (var3 >= -2147483648L && var3 <= 2147483647L) {
            return (int)var3;
         } else {
            throw new IOException(var1 + " overflows an integer");
         }
      } else {
         throw new IOException(var1 + " must be an integer");
      }
   }

   private static Map<String, Object> compound(Object var0, String var1) throws IOException {
      if (!(var0 instanceof Map)) {
         throw new IOException(var1 + " must be a compound");
      } else {
         return (Map<String, Object>)var0;
      }
   }

   private static final class benumylyzzmtucdkghr {
      private final DataInputStream bmsvcarmnomyxjerhxm;
      private int biarsgoqfstqxyoiqhv;

      benumylyzzmtucdkghr(DataInputStream var1) {
         this.bmsvcarmnomyxjerhxm = var1;
      }

      Object bbcnwnsagshdshpfueg(int var1, int var2) throws IOException {
         if (var2 <= 32 && ++this.biarsgoqfstqxyoiqhv <= 131072) {
            return switch (var1) {
               case 1 -> this.bmsvcarmnomyxjerhxm.readByte();
               case 2 -> this.bmsvcarmnomyxjerhxm.readShort();
               case 3 -> this.bmsvcarmnomyxjerhxm.readInt();
               case 4 -> this.bmsvcarmnomyxjerhxm.readLong();
               case 5 -> this.bmsvcarmnomyxjerhxm.readFloat();
               case 6 -> this.bmsvcarmnomyxjerhxm.readDouble();
               case 7 -> {
                  byte[] var10 = new byte[this.bwxijxppfvdbiqososj(1)];
                  this.bmsvcarmnomyxjerhxm.readFully(var10);
                  yield var10;
               }
               case 8 -> this.bmsvcarmnomyxjerhxm.readUTF();
               case 9 -> {
                  int var9 = this.bmsvcarmnomyxjerhxm.readUnsignedByte();
                  int var13 = this.bwxijxppfvdbiqososj(8);
                  if (var9 > 12 || var9 == 0 && var13 != 0) {
                     throw new IOException("Invalid list element type");
                  }

                  ArrayList var14 = new ArrayList(Math.min(var13, 1024));

                  for (int var6 = 0; var6 < var13; var6++) {
                     var14.add(this.bbcnwnsagshdshpfueg(var9, var2 + 1));
                  }

                  yield var14;
               }
               case 10 -> {
                  LinkedHashMap var8 = new LinkedHashMap();

                  int var12;
                  while ((var12 = this.bmsvcarmnomyxjerhxm.readUnsignedByte()) != 0) {
                     if (var12 > 12) {
                        throw new IOException("Unknown NBT tag");
                     }

                     String var5 = this.bmsvcarmnomyxjerhxm.readUTF();
                     if (var8.containsKey(var5)) {
                        throw new IOException("Duplicate NBT name");
                     }

                     var8.put(var5, this.bbcnwnsagshdshpfueg(var12, var2 + 1));
                  }

                  yield var8;
               }
               case 11 -> {
                  int[] var7 = new int[this.bwxijxppfvdbiqososj(4)];

                  for (int var11 = 0; var11 < var7.length; var11++) {
                     var7[var11] = this.bmsvcarmnomyxjerhxm.readInt();
                  }

                  yield var7;
               }
               case 12 -> {
                  long[] var3 = new long[this.bwxijxppfvdbiqososj(8)];

                  for (int var4 = 0; var4 < var3.length; var4++) {
                     var3[var4] = this.bmsvcarmnomyxjerhxm.readLong();
                  }

                  yield var3;
               }
               default -> throw new IOException("Unsupported NBT tag " + var1);
            };
         } else {
            throw new IOException("NBT nesting or entry budget exceeded");
         }
      }

      private int bwxijxppfvdbiqososj(int var1) throws IOException {
         int var2 = this.bmsvcarmnomyxjerhxm.readInt();
         if (var2 >= 0 && var2 <= 327680 && (long)var2 * var1 <= 16777216L) {
            return var2;
         } else {
            throw new IOException("NBT array/list exceeds its allocation budget");
         }
      }
   }

   private static final class bkctflqpmnptkckehdv extends FilterInputStream {
      private long bxabipeukqnecmgidyq;

      bkctflqpmnptkckehdv(InputStream var1, long var2) {
         super(var1);
         this.bxabipeukqnecmgidyq = var2;
      }

      public int read() throws IOException {
         if (this.bxabipeukqnecmgidyq <= 0L) {
            throw new IOException("Inflated schematic exceeds 16 MiB");
         } else {
            int var1 = super.read();
            if (var1 >= 0) {
               this.bxabipeukqnecmgidyq--;
            }

            return var1;
         }
      }

      public int read(byte[] var1, int var2, int var3) throws IOException {
         if (var3 == 0) {
            return 0;
         } else if (this.bxabipeukqnecmgidyq <= 0L) {
            throw new IOException("Inflated schematic exceeds 16 MiB");
         } else {
            int var4 = super.read(var1, var2, (int)Math.min(var3, this.bxabipeukqnecmgidyq));
            if (var4 > 0) {
               this.bxabipeukqnecmgidyq -= var4;
            }

            return var4;
         }
      }
   }
}
