package com.bulletclient.client.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public final class bndngovepvzafusnezu {
   public static final int bzctxjldkrqgidqyxqd = 524288;
   public static final int bxtkmerqreulxkxgbtr = 32;
   public static final int bbdwvosbqipejksfbxb = 128;
   private static final int btmgbbfzexegcztcbwj = 30000000;
   private final Path bkownqcvbidzmjzqlad;
   private LinkedHashMap<bndngovepvzafusnezu.benumylyzzmtucdkghr, List<bndngovepvzafusnezu.bkctflqpmnptkckehdv>> bfbswsncfqxnmtnwdjj = new LinkedHashMap();
   private boolean bkdgzsjnwqvkoboeusl;
   private boolean bdvwykqeznyaganmxey;
   private String blixfxrsmmxtnmlyqdc = "";
   private String bawaqrwshkpuqhxypka;

   public bndngovepvzafusnezu(Path var1) {
      this.bkownqcvbidzmjzqlad = var1.toAbsolutePath().normalize();
   }

   public static String bcrjzecsrhrdfmjliwi(String var0) {
      if (var0 != null && !var0.isBlank() && var0.length() <= 8192) {
         try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0.getBytes(StandardCharsets.UTF_8)));
         } catch (NoSuchAlgorithmException var2) {
            throw new IllegalStateException(var2);
         }
      } else {
         throw new IllegalArgumentException("Invalid server identity");
      }
   }

   public boolean bhrwbpjcqocvfnxaczv() {
      if (this.bkdgzsjnwqvkoboeusl) {
         return this.bdvwykqeznyaganmxey;
      } else {
         this.bkdgzsjnwqvkoboeusl = true;

         try {
            bndngovepvzafusnezu.bfxqezogxjgsojjjzvw var1 = this.bnljkuttoqweauhtnxb();
            this.bfbswsncfqxnmtnwdjj = var1.worlds;
            this.bawaqrwshkpuqhxypka = var1.revision;
            this.bdvwykqeznyaganmxey = true;
         } catch (RuntimeException | IOException var2) {
            this.blixfxrsmmxtnmlyqdc = "Private pins could not be loaded";
         }

         return this.bdvwykqeznyaganmxey;
      }
   }

   public String bjszblmzmulbxoczrns() {
      return this.blixfxrsmmxtnmlyqdc;
   }

   public boolean bnefrfcpjhlhtcszefs() {
      this.bkdgzsjnwqvkoboeusl = false;
      this.bdvwykqeznyaganmxey = false;
      return this.bhrwbpjcqocvfnxaczv();
   }

   public List<bndngovepvzafusnezu.bkctflqpmnptkckehdv> benumylyzzmtucdkghr(bndngovepvzafusnezu.benumylyzzmtucdkghr var1) {
      return var1 != null && this.bhrwbpjcqocvfnxaczv() ? List.copyOf((Collection)this.bfbswsncfqxnmtnwdjj.getOrDefault(var1, List.of())) : List.of();
   }

   public List<bndngovepvzafusnezu.benumylyzzmtucdkghr> blsagclgmzaezhezdfp(String var1) {
      return var1 != null && this.bhrwbpjcqocvfnxaczv()
         ? this.bfbswsncfqxnmtnwdjj.keySet().stream().filter(var1x -> var1x.server.equals(var1)).toList()
         : List.of();
   }

   public List<bndngovepvzafusnezu.benumylyzzmtucdkghr> bfmwopwbmlfbwoxmdjm() {
      return this.bhrwbpjcqocvfnxaczv() ? List.copyOf(this.bfbswsncfqxnmtnwdjj.keySet()) : List.of();
   }

   public boolean bkctflqpmnptkckehdv(bndngovepvzafusnezu.benumylyzzmtucdkghr var1, bndngovepvzafusnezu.bkctflqpmnptkckehdv var2) {
      return var1 != null && var2 != null && this.bhrwbpjcqocvfnxaczv() ? this.bfxqezogxjgsojjjzvw(var1, var2, false) : false;
   }

   public boolean bkctflqpmnptkckehdv(bndngovepvzafusnezu.benumylyzzmtucdkghr var1, bndngovepvzafusnezu.bkctflqpmnptkckehdv var2, String var3) {
      if (var1 != null && var2 != null && this.bhrwbpjcqocvfnxaczv()) {
         if (!Objects.equals(
            benumylyzzmtucdkghr((List<bndngovepvzafusnezu.bkctflqpmnptkckehdv>)this.bfbswsncfqxnmtnwdjj.getOrDefault(var1, List.of()), var2), var2
         )) {
            this.blixfxrsmmxtnmlyqdc = "Private pin changed; reopen the book before editing";
            return false;
         } else {
            try {
               return this.bkctflqpmnptkckehdv(var1, new bndngovepvzafusnezu.bkctflqpmnptkckehdv(var2.x, var2.y, var2.z, var3, var2.created));
            } catch (IllegalArgumentException var5) {
               this.blixfxrsmmxtnmlyqdc = "Use a name of 1 to 48 characters without formatting or control characters";
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public boolean benumylyzzmtucdkghr(bndngovepvzafusnezu.benumylyzzmtucdkghr var1, bndngovepvzafusnezu.bkctflqpmnptkckehdv var2) {
      return this.benumylyzzmtucdkghr(var1, var2, false);
   }

   public boolean bfxqezogxjgsojjjzvw(bndngovepvzafusnezu.benumylyzzmtucdkghr var1, bndngovepvzafusnezu.bkctflqpmnptkckehdv var2) {
      return this.benumylyzzmtucdkghr(var1, var2, true);
   }

   private boolean benumylyzzmtucdkghr(bndngovepvzafusnezu.benumylyzzmtucdkghr var1, bndngovepvzafusnezu.bkctflqpmnptkckehdv var2, boolean var3) {
      if (var1 != null && var2 != null && this.bhrwbpjcqocvfnxaczv()) {
         bndngovepvzafusnezu.bkctflqpmnptkckehdv var4 = benumylyzzmtucdkghr(
            (List<bndngovepvzafusnezu.bkctflqpmnptkckehdv>)this.bfbswsncfqxnmtnwdjj.getOrDefault(var1, List.of()), var2
         );
         if (var4 == null) {
            this.blixfxrsmmxtnmlyqdc = var3 ? "This saved waypoint is no longer available" : "";
            return !var3;
         } else if (!var4.equals(var2)) {
            this.blixfxrsmmxtnmlyqdc = "Private pin changed; reopen the book before deleting";
            return false;
         } else {
            return this.bkctflqpmnptkckehdv(var1, var2, false, true);
         }
      } else {
         return false;
      }
   }

   public boolean bfxqezogxjgsojjjzvw(bndngovepvzafusnezu.benumylyzzmtucdkghr var1) {
      return var1 != null && this.bhrwbpjcqocvfnxaczv() ? this.bfxqezogxjgsojjjzvw(var1, null, true) : false;
   }

   private bndngovepvzafusnezu.bfxqezogxjgsojjjzvw bnljkuttoqweauhtnxb() throws IOException {
      if (!Files.exists(this.bkownqcvbidzmjzqlad, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
         return new bndngovepvzafusnezu.bfxqezogxjgsojjjzvw(new LinkedHashMap(), null);
      } else if (Files.isRegularFile(this.bkownqcvbidzmjzqlad, new LinkOption[]{LinkOption.NOFOLLOW_LINKS}) && Files.size(this.bkownqcvbidzmjzqlad) <= 524288L) {
         InputStream var2 = Files.newInputStream(this.bkownqcvbidzmjzqlad);

         byte[] var1;
         try {
            var1 = var2.readNBytes(524289);
         } catch (Throwable var6) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }
            }

            throw var6;
         }

         if (var2 != null) {
            var2.close();
         }

         if (var1.length > 524288) {
            throw new IOException("Private map file is too large");
         } else {
            String var7 = StandardCharsets.UTF_8
               .newDecoder()
               .onMalformedInput(CodingErrorAction.REPORT)
               .onUnmappableCharacter(CodingErrorAction.REPORT)
               .decode(ByteBuffer.wrap(var1))
               .toString();
            return new bndngovepvzafusnezu.bfxqezogxjgsojjjzvw(bxipsbvuiciyrsepwcy(var7), btktsyzjpevueiiqpxe(var1));
         }
      } else {
         throw new IOException("Invalid private map file");
      }
   }

   private static String btktsyzjpevueiiqpxe(byte[] var0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0));
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException(var2);
      }
   }

   private static bndngovepvzafusnezu.bkctflqpmnptkckehdv benumylyzzmtucdkghr(
      List<bndngovepvzafusnezu.bkctflqpmnptkckehdv> var0, bndngovepvzafusnezu.bkctflqpmnptkckehdv var1
   ) {
      for (bndngovepvzafusnezu.bkctflqpmnptkckehdv var3 : var0) {
         if (var3.x == var1.x && var3.y == var1.y && var3.z == var1.z) {
            return var3;
         }
      }

      return null;
   }

   private boolean bfxqezogxjgsojjjzvw(bndngovepvzafusnezu.benumylyzzmtucdkghr var1, bndngovepvzafusnezu.bkctflqpmnptkckehdv var2, boolean var3) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, false);
   }

   private boolean bkctflqpmnptkckehdv(bndngovepvzafusnezu.benumylyzzmtucdkghr var1, bndngovepvzafusnezu.bkctflqpmnptkckehdv var2, boolean var3, boolean var4) {
      Path var5 = null;
      boolean var6 = false;

      boolean var51;
      try {
         FileChannel var44;
         label549: {
            boolean var15;
            label550: {
               boolean var45;
               label551: {
                  boolean var46;
                  label552: {
                     boolean var13;
                     label553: {
                        label554: {
                           label555: {
                              Files.createDirectories(this.bkownqcvbidzmjzqlad.getParent());
                              Path var7 = this.bkownqcvbidzmjzqlad.resolveSibling(this.bkownqcvbidzmjzqlad.getFileName() + ".lock");
                              var44 = FileChannel.open(var7, StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);

                              try {
                                 label519: {
                                    FileLock var9 = var44.tryLock();

                                    label481: {
                                       label480: {
                                          label479: {
                                             label478: {
                                                label477: {
                                                   label476: {
                                                      label475: {
                                                         try {
                                                            if (var9 == null) {
                                                               this.blixfxrsmmxtnmlyqdc = "Private pins are busy; retry saving";
                                                               var45 = false;
                                                               break label481;
                                                            }

                                                            bndngovepvzafusnezu.bfxqezogxjgsojjjzvw var10 = this.bnljkuttoqweauhtnxb();
                                                            boolean var11 = !Objects.equals(this.bawaqrwshkpuqhxypka, var10.revision);
                                                            if (var11
                                                               && (
                                                                  var3
                                                                     || !Objects.equals(
                                                                        benumylyzzmtucdkghr(
                                                                           (List<bndngovepvzafusnezu.bkctflqpmnptkckehdv>)this.bfbswsncfqxnmtnwdjj
                                                                              .getOrDefault(var1, List.of()),
                                                                           var2
                                                                        ),
                                                                        benumylyzzmtucdkghr(
                                                                           (List<bndngovepvzafusnezu.bkctflqpmnptkckehdv>)var10.worlds
                                                                              .getOrDefault(var1, List.of()),
                                                                           var2
                                                                        )
                                                                     )
                                                               )) {
                                                               this.blixfxrsmmxtnmlyqdc = "Private pins changed elsewhere; reopen the client before replacing or clearing";
                                                               var46 = false;
                                                               break label480;
                                                            }

                                                            LinkedHashMap var12 = new LinkedHashMap(var10.worlds);
                                                            if (var3) {
                                                               if (!var12.containsKey(var1)) {
                                                                  this.blixfxrsmmxtnmlyqdc = "";
                                                                  var13 = true;
                                                                  break label479;
                                                               }

                                                               var12.remove(var1);
                                                            } else {
                                                               if (var4 && !var12.containsKey(var1)) {
                                                                  this.blixfxrsmmxtnmlyqdc = "";
                                                                  var13 = true;
                                                                  break label478;
                                                               }

                                                               if (!var12.containsKey(var1) && var12.size() >= 32) {
                                                                  this.blixfxrsmmxtnmlyqdc = "Private map world limit reached";
                                                                  var13 = false;
                                                                  break label477;
                                                               }

                                                               ArrayList var47 = new ArrayList((Collection)var12.getOrDefault(var1, List.of()));
                                                               var47.removeIf(var1x -> var1x.x == var2.x && var1x.y == var2.y && var1x.z == var2.z);
                                                               if (!var4) {
                                                                  if (var47.size() >= 128) {
                                                                     this.blixfxrsmmxtnmlyqdc = "Private map pin limit reached";
                                                                     var51 = false;
                                                                     break label476;
                                                                  }

                                                                  var47.add(var2);
                                                               }

                                                               if (var47.isEmpty()) {
                                                                  var12.remove(var1);
                                                               } else {
                                                                  var12.put(var1, List.copyOf(var47));
                                                               }
                                                            }

                                                            byte[] var48 = bfxqezogxjgsojjjzvw(var12).getBytes(StandardCharsets.UTF_8);
                                                            if (var48.length > 524288) {
                                                               this.blixfxrsmmxtnmlyqdc = "Private map file limit reached";
                                                               var51 = false;
                                                               break label475;
                                                            }

                                                            String var14 = btktsyzjpevueiiqpxe(var48);
                                                            var5 = Files.createTempFile(this.bkownqcvbidzmjzqlad.getParent(), "Donutmaps-", ".tmp");
                                                            Files.write(var5, var48, new OpenOption[0]);
                                                            Files.move(
                                                               var5,
                                                               this.bkownqcvbidzmjzqlad,
                                                               StandardCopyOption.ATOMIC_MOVE,
                                                               StandardCopyOption.REPLACE_EXISTING
                                                            );
                                                            this.bfbswsncfqxnmtnwdjj = var12;
                                                            this.bawaqrwshkpuqhxypka = var14;
                                                            this.blixfxrsmmxtnmlyqdc = "";
                                                            var6 = true;
                                                            var15 = true;
                                                         } catch (Throwable var39) {
                                                            if (var9 != null) {
                                                               try {
                                                                  var9.close();
                                                               } catch (Throwable var38) {
                                                                  var39.addSuppressed(var38);
                                                               }
                                                            }

                                                            throw var39;
                                                         }

                                                         if (var9 != null) {
                                                            var9.close();
                                                         }
                                                         break label550;
                                                      }

                                                      if (var9 != null) {
                                                         var9.close();
                                                      }
                                                      break label549;
                                                   }

                                                   if (var9 != null) {
                                                      var9.close();
                                                   }
                                                   break label519;
                                                }

                                                if (var9 != null) {
                                                   var9.close();
                                                }
                                                break label555;
                                             }

                                             if (var9 != null) {
                                                var9.close();
                                             }
                                             break label554;
                                          }

                                          if (var9 != null) {
                                             var9.close();
                                          }
                                          break label553;
                                       }

                                       if (var9 != null) {
                                          var9.close();
                                       }
                                       break label552;
                                    }

                                    if (var9 != null) {
                                       var9.close();
                                    }
                                    break label551;
                                 }
                              } catch (Throwable var40) {
                                 if (var44 != null) {
                                    try {
                                       var44.close();
                                    } catch (Throwable var37) {
                                       var40.addSuppressed(var37);
                                    }
                                 }

                                 throw var40;
                              }

                              if (var44 != null) {
                                 var44.close();
                              }

                              return var51;
                           }

                           if (var44 != null) {
                              var44.close();
                           }

                           return var13;
                        }

                        if (var44 != null) {
                           var44.close();
                        }

                        return var13;
                     }

                     if (var44 != null) {
                        var44.close();
                     }

                     return var13;
                  }

                  if (var44 != null) {
                     var44.close();
                  }

                  return var46;
               }

               if (var44 != null) {
                  var44.close();
               }

               return var45;
            }

            if (var44 != null) {
               var44.close();
            }

            return var15;
         }

         if (var44 != null) {
            var44.close();
         }
      } catch (RuntimeException | IOException var41) {
         if (!var6) {
            this.blixfxrsmmxtnmlyqdc = "Private pins could not be saved";
            return false;
         }

         return true;
      } finally {
         if (var5 != null) {
            try {
               Files.deleteIfExists(var5);
            } catch (IOException var36) {
            }
         }
      }

      return var51;
   }

   static String bfxqezogxjgsojjjzvw(LinkedHashMap<bndngovepvzafusnezu.benumylyzzmtucdkghr, List<bndngovepvzafusnezu.bkctflqpmnptkckehdv>> var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("version", 1);
      JsonArray var2 = new JsonArray();
      var0.forEach((var1x, var2x) -> {
         JsonObject var3 = new JsonObject();
         var3.addProperty("server", var1x.server);
         var3.addProperty("dimension", var1x.dimension);
         JsonArray var4 = new JsonArray();

         for (bndngovepvzafusnezu.bkctflqpmnptkckehdv var6 : var2x) {
            JsonObject var7 = new JsonObject();
            var7.addProperty("x", var6.x);
            var7.addProperty("y", var6.y);
            var7.addProperty("z", var6.z);
            var7.addProperty("label", var6.label);
            var7.addProperty("created", var6.created);
            var4.add(var7);
         }

         var3.add("pins", var4);
         var2.add(var3);
      });
      var1.add("worlds", var2);
      return var1.toString();
   }

   static LinkedHashMap<bndngovepvzafusnezu.benumylyzzmtucdkghr, List<bndngovepvzafusnezu.bkctflqpmnptkckehdv>> bxipsbvuiciyrsepwcy(String var0) {
      if (var0.length() <= 524288 && blhnfaxcigroisqupvr(var0)) {
         JsonObject var1 = bkctflqpmnptkckehdv(JsonParser.parseString(var0), Set.of("version", "worlds"));
         if (bxdqzobyltkxlokvcvp(var1.get("version")) != 1L) {
            throw new IllegalArgumentException("Unsupported private map version");
         } else {
            JsonArray var2 = bkctflqpmnptkckehdv(var1.get("worlds"), 32);
            LinkedHashMap var3 = new LinkedHashMap();

            for (JsonElement var5 : var2) {
               JsonObject var6 = bkctflqpmnptkckehdv(var5, Set.of("server", "dimension", "pins"));
               bndngovepvzafusnezu.benumylyzzmtucdkghr var7 = new bndngovepvzafusnezu.benumylyzzmtucdkghr(
                  bvgzgwrclrwtmyyzdmz(var6.get("server")), bvgzgwrclrwtmyyzdmz(var6.get("dimension"))
               );
               if (var3.containsKey(var7)) {
                  throw new IllegalArgumentException("Duplicate private map scope");
               }

               ArrayList var8 = new ArrayList();
               HashSet var9 = new HashSet();

               for (JsonElement var11 : bkctflqpmnptkckehdv(var6.get("pins"), 128)) {
                  JsonObject var12 = bkctflqpmnptkckehdv(var11, Set.of("x", "y", "z", "label", "created"));
                  bndngovepvzafusnezu.bkctflqpmnptkckehdv var13 = new bndngovepvzafusnezu.bkctflqpmnptkckehdv(
                     Math.toIntExact(bxdqzobyltkxlokvcvp(var12.get("x"))),
                     Math.toIntExact(bxdqzobyltkxlokvcvp(var12.get("y"))),
                     Math.toIntExact(bxdqzobyltkxlokvcvp(var12.get("z"))),
                     bvgzgwrclrwtmyyzdmz(var12.get("label")),
                     bxdqzobyltkxlokvcvp(var12.get("created"))
                  );
                  if (!var9.add(var13.x + ":" + var13.y + ":" + var13.z)) {
                     throw new IllegalArgumentException("Duplicate private map coordinate");
                  }

                  var8.add(var13);
               }

               var3.put(var7, List.copyOf(var8));
            }

            return var3;
         }
      } else {
         throw new IllegalArgumentException("Invalid private map JSON");
      }
   }

   private static JsonObject bkctflqpmnptkckehdv(JsonElement var0, Set<String> var1) {
      if (var0 != null && var0.isJsonObject() && var0.getAsJsonObject().keySet().equals(var1)) {
         return var0.getAsJsonObject();
      } else {
         throw new IllegalArgumentException("Invalid private map fields");
      }
   }

   private static JsonArray bkctflqpmnptkckehdv(JsonElement var0, int var1) {
      if (var0 != null && var0.isJsonArray() && var0.getAsJsonArray().size() <= var1) {
         return var0.getAsJsonArray();
      } else {
         throw new IllegalArgumentException("Invalid private map list");
      }
   }

   private static String bvgzgwrclrwtmyyzdmz(JsonElement var0) {
      if (var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isString()) {
         return var0.getAsString();
      } else {
         throw new IllegalArgumentException("Invalid private map string");
      }
   }

   private static long bxdqzobyltkxlokvcvp(JsonElement var0) {
      if (var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber() && var0.getAsString().matches("-?(0|[1-9][0-9]{0,18})")) {
         return Long.parseLong(var0.getAsString());
      } else {
         throw new IllegalArgumentException("Invalid private map integer");
      }
   }

   private static boolean blhnfaxcigroisqupvr(String var0) {
      int var1 = 0;
      boolean var2 = false;
      boolean var3 = false;

      for (int var4 = 0; var4 < var0.length(); var4++) {
         char var5 = var0.charAt(var4);
         if (var2) {
            if (var3) {
               var3 = false;
            } else if (var5 == '\\') {
               var3 = true;
            } else if (var5 == '"') {
               var2 = false;
            }
         } else if (var5 == '"') {
            var2 = true;
         } else if (var5 == '{' || var5 == '[') {
            if (++var1 > 8) {
               return false;
            }
         } else if (var5 == '}' || var5 == ']') {
            if (--var1 < 0) {
               return false;
            }
         }
      }

      return var1 == 0 && !var2;
   }

   public record benumylyzzmtucdkghr(String server, String dimension) {
      public benumylyzzmtucdkghr(String server, String dimension) {
         if (server != null
            && server.matches("[0-9a-f]{64}")
            && dimension != null
            && dimension.length() <= 256
            && dimension.matches("[a-z0-9_.-]+:[a-z0-9_./-]+")) {
            this.server = server;
            this.dimension = dimension;
         } else {
            throw new IllegalArgumentException("Invalid private map scope");
         }
      }
   }

   private record bfxqezogxjgsojjjzvw(
      LinkedHashMap<bndngovepvzafusnezu.benumylyzzmtucdkghr, List<bndngovepvzafusnezu.bkctflqpmnptkckehdv>> worlds, String revision
   ) {
   }

   public record bkctflqpmnptkckehdv(int x, int y, int z, String label, long created) {
      public bkctflqpmnptkckehdv(int x, int y, int z, String label, long created) {
         if (Math.abs(x) <= 30000000L
            && Math.abs(z) <= 30000000L
            && y >= -2048
            && y <= 2048
            && label != null
            && !label.isBlank()
            && label.length() <= 48
            && !label.codePoints().anyMatch(var0 -> Character.isISOControl(var0) || var0 == 167)
            && created >= 0L) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.label = label;
            this.created = created;
         } else {
            throw new IllegalArgumentException("Invalid private map pin");
         }
      }
   }
}
