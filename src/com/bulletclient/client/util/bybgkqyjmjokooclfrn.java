package com.bulletclient.client.util;

import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;

final class bybgkqyjmjokooclfrn {
   private static final String bbgomzokngguhtnegfu = "com.bulletclient.license.v1";
   private static final int blzwqikvdubjqxnxlzz = -25300;
   private static final int bhgtoqxzhlxuzyzcxca = -25299;

   private bybgkqyjmjokooclfrn() {
   }

   static byte[] btewvctgzwuxdhjclwb(String var0, boolean var1) throws IOException {
      if (bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu() != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.MAC) {
         throw new IOException("Mac Keychain required");
      } else {
         NativeLibrary var2 = NativeLibrary.getInstance("Security");
         byte[] var3 = bkctflqpmnptkckehdv(var2, var0);
         if (var3 != null) {
            return var3;
         } else if (!var1) {
            throw new IOException("Mac credential key unavailable");
         } else {
            byte[] var4 = new byte[32];
            new SecureRandom().nextBytes(var4);

            byte[] var8;
            try {
               Memory var5 = new Memory(32L);

               label164: {
                  byte[] var7;
                  try {
                     try {
                        var5.write(0L, var4, 0, var4.length);
                        int var6 = var2.getFunction("SecKeychainAddGenericPassword")
                           .invokeInt(
                              new Object[]{
                                 null,
                                 "com.bulletclient.license.v1".getBytes(StandardCharsets.US_ASCII).length,
                                 "com.bulletclient.license.v1",
                                 var0.length(),
                                 var0,
                                 var4.length,
                                 var5,
                                 null
                              }
                           );
                        if (var6 == -25299) {
                           var7 = bkctflqpmnptkckehdv(var2, var0);
                           if (var7 == null) {
                              throw new IOException("Mac credential key creation failed");
                           }

                           var8 = var7;
                           break label164;
                        }

                        if (var6 != 0) {
                           throw new IOException("Mac Keychain unavailable or locked");
                        }

                        var7 = (byte[])var4.clone();
                     } finally {
                        var5.clear();
                     }
                  } catch (Throwable var21) {
                     try {
                        var5.close();
                     } catch (Throwable var19) {
                        var21.addSuppressed(var19);
                     }

                     throw var21;
                  }

                  var5.close();
                  return var7;
               }

               var5.close();
            } finally {
               Arrays.fill(var4, (byte)0);
            }

            return var8;
         }
      }
   }

   private static byte[] bkctflqpmnptkckehdv(NativeLibrary var0, String var1) throws IOException {
      Memory var2 = new Memory(4L);

      B var49;
      label353: {
         try {
            label351: {
               Memory var3;
               label357: {
                  var3 = new Memory(Native.POINTER_SIZE);

                  try {
                     var2.clear();
                     var3.clear();
                     int var4 = var0.getFunction("SecKeychainFindGenericPassword")
                        .invokeInt(
                           new Object[]{
                              null,
                              "com.bulletclient.license.v1".getBytes(StandardCharsets.US_ASCII).length,
                              "com.bulletclient.license.v1",
                              var1.length(),
                              var1,
                              var2,
                              var3,
                              null
                           }
                        );
                     Pointer var5 = var3.getPointer(0L);

                     try {
                        if (var4 == -25300) {
                           var49 = null;
                           break label357;
                        }

                        if (var4 != 0) {
                           throw new IOException("Mac Keychain unavailable or locked");
                        }

                        if (var2.getInt(0L) != 32 || var5 == null) {
                           throw new IOException("Invalid Mac credential key");
                        }

                        var49 = var5.getByteArray(0L, 32);
                     } finally {
                        if (var5 != null) {
                           try {
                              if (var2.getInt(0L) == 32) {
                                 var5.clear(32L);
                              }
                           } finally {
                              var0.getFunction("SecKeychainItemFreeContent").invokeInt(new Object[]{null, var5});
                           }
                        }
                     }
                  } catch (Throwable var47) {
                     try {
                        var3.close();
                     } catch (Throwable var44) {
                        var47.addSuppressed(var44);
                     }

                     throw var47;
                  }

                  var3.close();
                  break label351;
               }

               var3.close();
               break label353;
            }
         } catch (Throwable var48) {
            try {
               var2.close();
            } catch (Throwable var43) {
               var48.addSuppressed(var43);
            }

            throw var48;
         }

         var2.close();
         return (byte[])var49;
      }

      var2.close();
      return (byte[])var49;
   }
}
