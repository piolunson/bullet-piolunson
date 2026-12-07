package com.bulletclient.client.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public final class bybdmbyuaazegriicty {
   private static final long bherkhnmsvfosreuesm = 1048576L;
   private final LinkedHashMap<Path, bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw> bllhircqqowlnopptnj = new LinkedHashMap();
   private final Consumer<bybdmbyuaazegriicty.benumylyzzmtucdkghr> bmnpathakthnwpdzrei;
   private boolean bbxnpwucgxysaartnvr = true;

   public bybdmbyuaazegriicty() {
      this(var0 -> {});
   }

   public bybdmbyuaazegriicty(Consumer<bybdmbyuaazegriicty.benumylyzzmtucdkghr> var1) {
      this.bmnpathakthnwpdzrei = (Consumer<bybdmbyuaazegriicty.benumylyzzmtucdkghr>)Objects.requireNonNull(var1);
   }

   public synchronized Path bytteyvhngibwugnnoe(String var1) throws IOException {
      this.bprszlvecxczsczcycx();
      Path var2 = Files.createTempDirectory(var1).toAbsolutePath().normalize();
      bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw var3 = new bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw(var2, null);
      this.bllhircqqowlnopptnj.put(var2, var3);
      var3.byyivkyvewmqyadjukj = bowcxqfcmiqxuqqpbbc(var2);
      if (!var2.equals(var2.toRealPath())) {
         throw new IOException("Session directory is not canonical.");
      } else {
         return var2;
      }
   }

   public synchronized Path bkctflqpmnptkckehdv(Path var1, String var2, InputStream var3) throws IOException {
      this.bprszlvecxczsczcycx();
      Objects.requireNonNull(var3);
      bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw var4 = (bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw)this.bllhircqqowlnopptnj.get(var1);
      Path var5 = Path.of(var2);
      if (var4 != null
         && var4.bvdmzsjomnbolvicmyt == null
         && !var5.isAbsolute()
         && var5.getNameCount() == 1
         && !var2.isBlank()
         && !var2.equals(".")
         && !var2.equals("..")
         && var2.indexOf(58) < 0) {
         bkctflqpmnptkckehdv(var4);
         Path var6 = var1.resolve(var5).normalize();
         if (!var1.equals(var6.getParent())) {
            throw new IllegalArgumentException("Resource escaped its session directory.");
         } else {
            MessageDigest var7 = byymdvjxlullgekcxkp();
            bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw var8 = new bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw(var6, var4);

            try {
               OutputStream var9 = Files.newOutputStream(var6, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);

               try {
                  this.bllhircqqowlnopptnj.put(var6, var8);
                  var8.byyivkyvewmqyadjukj = bowcxqfcmiqxuqqpbbc(var6);
                  byte[] var10 = new byte[8192];

                  int var11;
                  while ((var11 = var3.read(var10)) != -1) {
                     if (var11 != 0) {
                        if (var8.bytes + var11 > 1048576L) {
                           throw new IOException("Session resource exceeds its size limit.");
                        }

                        var9.write(var10, 0, var11);
                        var7.update(var10, 0, var11);
                        var8.bytes += var11;
                     }
                  }
               } catch (Throwable var17) {
                  if (var9 != null) {
                     try {
                        var9.close();
                     } catch (Throwable var16) {
                        var17.addSuppressed(var16);
                     }
                  }

                  throw var17;
               }

               if (var9 != null) {
                  var9.close();
               }
            } finally {
               var8.digest = var7.digest();
            }

            return var6;
         }
      } else {
         throw new IllegalArgumentException("A resource requires an owned directory and one file name.");
      }
   }

   public synchronized int bscjxglzhldnogbwkci() {
      return this.bllhircqqowlnopptnj.size();
   }

   public synchronized bybdmbyuaazegriicty.bvvjsfohvxmiundfxqx bzelbzfyyfqpeyocbcu() {
      this.bbxnpwucgxysaartnvr = false;
      ArrayList var1 = new ArrayList(this.bllhircqqowlnopptnj.values());
      ArrayList var2 = new ArrayList();
      int var3 = 0;

      for (int var4 = var1.size() - 1; var4 >= 0; var4--) {
         bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw var5 = (bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw)var1.get(var4);

         try {
            if (Files.exists(var5.bcfsjgcldaemeygvdzd, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
               if (var5.bvdmzsjomnbolvicmyt != null) {
                  bkctflqpmnptkckehdv(var5.bvdmzsjomnbolvicmyt);
               }

               bkctflqpmnptkckehdv(var5);
               if (var5.bvdmzsjomnbolvicmyt != null && !benumylyzzmtucdkghr(var5)) {
                  throw new bybdmbyuaazegriicty.bkctflqpmnptkckehdv("Session file content changed.");
               }

               Files.delete(var5.bcfsjgcldaemeygvdzd);
            } else {
               try {
                  bowcxqfcmiqxuqqpbbc(var5.bcfsjgcldaemeygvdzd);
                  throw new IOException("Session path state changed.");
               } catch (NoSuchFileException var11) {
               }
            }

            this.bllhircqqowlnopptnj.remove(var5.bcfsjgcldaemeygvdzd, var5);
            var3++;
         } catch (RuntimeException | IOException var12) {
            String var7 = var12 instanceof bybdmbyuaazegriicty.bkctflqpmnptkckehdv
               ? "IDENTITY_CHANGED"
               : (var12 instanceof DirectoryNotEmptyException ? "DIRECTORY_NOT_EMPTY" : "DELETE_UNCONFIRMED");
            bybdmbyuaazegriicty.benumylyzzmtucdkghr var8 = new bybdmbyuaazegriicty.benumylyzzmtucdkghr(var5.bcfsjgcldaemeygvdzd, var7);
            var2.add(var8);
            if (!var7.equals(var5.bjkncjbkwhurbaiqnko)) {
               var5.bjkncjbkwhurbaiqnko = var7;

               try {
                  this.bmnpathakthnwpdzrei.accept(var8);
               } catch (RuntimeException var10) {
               }
            }
         }
      }

      return new bybdmbyuaazegriicty.bvvjsfohvxmiundfxqx(var3, this.bllhircqqowlnopptnj.size(), var2);
   }

   private void bprszlvecxczsczcycx() {
      if (!this.bbxnpwucgxysaartnvr) {
         throw new IllegalStateException("Session artifacts are already stopping.");
      }
   }

   private static BasicFileAttributes bowcxqfcmiqxuqqpbbc(Path var0) throws IOException {
      return Files.readAttributes(var0, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
   }

   private static void bkctflqpmnptkckehdv(bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw var0) throws IOException {
      BasicFileAttributes var1 = bowcxqfcmiqxuqqpbbc(var0.bcfsjgcldaemeygvdzd);
      BasicFileAttributes var2 = var0.byyivkyvewmqyadjukj;
      boolean var3 = var0.bvdmzsjomnbolvicmyt == null;
      if (var2 == null
         || var1.isSymbolicLink()
         || var1.isDirectory() != var3
         || !var3 && !var1.isRegularFile()
         || !var0.bcfsjgcldaemeygvdzd.equals(var0.bcfsjgcldaemeygvdzd.toRealPath())
         || !var2.creationTime().equals(var1.creationTime())
         || var2.fileKey() != null && !var2.fileKey().equals(var1.fileKey())) {
         throw new bybdmbyuaazegriicty.bkctflqpmnptkckehdv("Session path identity changed.");
      }
   }

   private static boolean benumylyzzmtucdkghr(bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw var0) throws IOException {
      if (var0.digest != null && Files.size(var0.bcfsjgcldaemeygvdzd) == var0.bytes) {
         MessageDigest var1 = byymdvjxlullgekcxkp();
         InputStream var2 = Files.newInputStream(var0.bcfsjgcldaemeygvdzd, LinkOption.NOFOLLOW_LINKS);

         boolean var7;
         label65: {
            try {
               byte[] var3 = new byte[8192];
               long var4 = 0L;

               int var6;
               while ((var6 = var2.read(var3)) != -1) {
                  var4 += var6;
                  if (var4 > var0.bytes) {
                     var7 = false;
                     break label65;
                  }

                  var1.update(var3, 0, var6);
               }

               var7 = var4 == var0.bytes && MessageDigest.isEqual(var0.digest, var1.digest());
            } catch (Throwable var9) {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            if (var2 != null) {
               var2.close();
            }

            return var7;
         }

         if (var2 != null) {
            var2.close();
         }

         return var7;
      } else {
         return false;
      }
   }

   private static MessageDigest byymdvjxlullgekcxkp() {
      try {
         return MessageDigest.getInstance("SHA-256");
      } catch (NoSuchAlgorithmException var1) {
         throw new IllegalStateException(var1);
      }
   }

   public record benumylyzzmtucdkghr(Path path, String code) {
   }

   private static final class bfxqezogxjgsojjjzvw {
      final Path bcfsjgcldaemeygvdzd;
      final bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw bvdmzsjomnbolvicmyt;
      BasicFileAttributes byyivkyvewmqyadjukj;
      byte[] digest;
      long bytes;
      String bjkncjbkwhurbaiqnko;

      bfxqezogxjgsojjjzvw(Path var1, bybdmbyuaazegriicty.bfxqezogxjgsojjjzvw var2) {
         this.bcfsjgcldaemeygvdzd = var1;
         this.bvdmzsjomnbolvicmyt = var2;
      }
   }

   private static final class bkctflqpmnptkckehdv extends IOException {
      bkctflqpmnptkckehdv(String var1) {
         super(var1);
      }
   }

   public record bvvjsfohvxmiundfxqx(int removed, int pending, List<bybdmbyuaazegriicty.benumylyzzmtucdkghr> issues) {
      public bvvjsfohvxmiundfxqx(int removed, int pending, List<bybdmbyuaazegriicty.benumylyzzmtucdkghr> issues) {
         issues = List.copyOf(issues);
         this.removed = removed;
         this.pending = pending;
         this.issues = issues;
      }
   }
}
