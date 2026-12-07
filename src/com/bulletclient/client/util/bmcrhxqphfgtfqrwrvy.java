package com.bulletclient.client.util;

import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.NativeLong;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import com.sun.jna.Structure.FieldOrder;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;

final class bmcrhxqphfgtfqrwrvy {
   private static volatile bmcrhxqphfgtfqrwrvy.bfxqezogxjgsojjjzvw bnceshhahlkuxwhzhan;

   private bmcrhxqphfgtfqrwrvy() {
   }

   static bmcrhxqphfgtfqrwrvy.bfxqezogxjgsojjjzvw bmsmrigduwqrtkllplr() throws IOException {
      bmcrhxqphfgtfqrwrvy.bfxqezogxjgsojjjzvw var0 = bnceshhahlkuxwhzhan;
      if (var0 != null) {
         return var0;
      } else {
         synchronized (bmcrhxqphfgtfqrwrvy.class) {
            if (bnceshhahlkuxwhzhan != null) {
               return bnceshhahlkuxwhzhan;
            } else {
               bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv var2 = bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu();
               if (var2 != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.LINUX && var2 != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.MAC) {
                  throw new IOException("Desktop Unix account required");
               } else if (var2 == bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.MAC && Native.POINTER_SIZE != 8) {
                  throw new IOException("Unsupported Mac ABI");
               } else {
                  NativeLibrary var3 = NativeLibrary.getInstance("c");
                  int var4 = var3.getFunction("geteuid").invokeInt(new Object[0]);
                  short var5 = 16384;

                  while (var5 <= 1048576) {
                     Object var6 = var2 == bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.MAC
                        ? new bmcrhxqphfgtfqrwrvy.benumylyzzmtucdkghr()
                        : new bmcrhxqphfgtfqrwrvy.bkctflqpmnptkckehdv();
                     var6.clear();
                     Memory var7 = new Memory(var5);

                     bmcrhxqphfgtfqrwrvy.bfxqezogxjgsojjjzvw var17;
                     label266: {
                        try {
                           Memory var8;
                           label267: {
                              var8 = new Memory(Native.POINTER_SIZE);

                              try {
                                 var8.clear();

                                 try {
                                    label268: {
                                       int var9 = var3.getFunction("getpwuid_r")
                                          .invokeInt(new Object[]{var4, var6.getPointer(), var7, new NativeLong(var5), var8});
                                       if (var9 == 34) {
                                          break label267;
                                       }

                                       if (var9 == 0 && var8.getPointer(0L) != null) {
                                          var6.read();
                                          int var10 = var6 instanceof bmcrhxqphfgtfqrwrvy.benumylyzzmtucdkghr var11
                                             ? var11.uid
                                             : ((bmcrhxqphfgtfqrwrvy.bkctflqpmnptkckehdv)var6).uid;
                                          Pointer var32 = var6 instanceof bmcrhxqphfgtfqrwrvy.benumylyzzmtucdkghr var12
                                             ? var12.directory
                                             : ((bmcrhxqphfgtfqrwrvy.bkctflqpmnptkckehdv)var6).directory;
                                          if (var10 == var4 && var32 != null) {
                                             long var33 = Pointer.nativeValue(var32) - Pointer.nativeValue(var7);
                                             if (var33 >= 0L && var33 < var5) {
                                                int var14 = 0;
                                                int var15 = (int)Math.min(var5 - var33, 8192L);

                                                while (var14 < var15 && var32.getByte(var14) != 0) {
                                                   var14++;
                                                }

                                                if (var14 != 0 && var14 != var15) {
                                                   Path var16 = Path.of(new String(var32.getByteArray(0L, var14), StandardCharsets.UTF_8));
                                                   if (var16.isAbsolute() && Files.isDirectory(var16, new LinkOption[0])) {
                                                      var16 = var16.toRealPath();
                                                      if (((Number)Files.getAttribute(var16, "unix:uid")).intValue() == var4
                                                         && (((Number)Files.getAttribute(var16, "unix:mode")).intValue() & 18) == 0) {
                                                         bnceshhahlkuxwhzhan = new bmcrhxqphfgtfqrwrvy.bfxqezogxjgsojjjzvw(var16, var4);
                                                         var17 = bnceshhahlkuxwhzhan;
                                                         break label268;
                                                      }

                                                      throw new IOException("OS home owner mismatch");
                                                   }

                                                   throw new IOException("OS home unavailable");
                                                }

                                                throw new IOException("Invalid OS home path");
                                             }

                                             throw new IOException("Invalid OS home buffer");
                                          }

                                          throw new IOException("OS account mismatch");
                                       }

                                       throw new IOException("OS user home unavailable");
                                    }
                                 } finally {
                                    var7.clear();
                                 }
                              } catch (Throwable var29) {
                                 try {
                                    var8.close();
                                 } catch (Throwable var27) {
                                    var29.addSuppressed(var27);
                                 }

                                 throw var29;
                              }

                              var8.close();
                              break label266;
                           }

                           var8.close();
                        } catch (Throwable var30) {
                           try {
                              var7.close();
                           } catch (Throwable var26) {
                              var30.addSuppressed(var26);
                           }

                           throw var30;
                        }

                        var7.close();
                        var5 *= 2;
                        continue;
                     }

                     var7.close();
                     return var17;
                  }

                  throw new IOException("OS account record is too large");
               }
            }
         }
      }
   }

   @FieldOrder({"name", "password", "uid", "gid", "change", "accessClass", "gecos", "directory", "shell", "expire"})
   public static class benumylyzzmtucdkghr extends Structure {
      public Pointer name;
      public Pointer password;
      public int uid;
      public int gid;
      public long change;
      public Pointer accessClass;
      public Pointer gecos;
      public Pointer directory;
      public Pointer shell;
      public long expire;
   }

   record bfxqezogxjgsojjjzvw(Path home, int uid) {
   }

   @FieldOrder({"name", "password", "uid", "gid", "gecos", "directory", "shell"})
   public static class bkctflqpmnptkckehdv extends Structure {
      public Pointer name;
      public Pointer password;
      public int uid;
      public int gid;
      public Pointer gecos;
      public Pointer directory;
      public Pointer shell;
   }
}
