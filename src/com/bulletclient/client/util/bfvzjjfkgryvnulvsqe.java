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
import java.security.SecureRandom;
import java.util.Arrays;

final class bfvzjjfkgryvnulvsqe {
   private bfvzjjfkgryvnulvsqe() {
   }

   static byte[] btewvctgzwuxdhjclwb(String var0, boolean var1) throws IOException {
      if (bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu() != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.LINUX) {
         throw new IOException("Linux Secret Service required");
      } else {
         NativeLibrary var2 = NativeLibrary.getInstance("libsecret-1.so.0");
         NativeLibrary var3 = NativeLibrary.getInstance("libglib-2.0.so.0");
         Memory var4 = biszmqypuacoyxkfxkb("com.bulletclient.LicenseVault.v1");

         byte[] var38;
         label268: {
            byte[] var11;
            try {
               Memory var5;
               label270: {
                  var5 = biszmqypuacoyxkfxkb("device");

                  try {
                     Memory var6 = biszmqypuacoyxkfxkb(var0);

                     label251: {
                        try {
                           bfvzjjfkgryvnulvsqe.benumylyzzmtucdkghr var7 = new bfvzjjfkgryvnulvsqe.benumylyzzmtucdkghr();
                           var7.name = var4;
                           var7.attributes[0].name = var5;
                           var7.write();
                           Pointer var8 = var3.getFunction("g_hash_table_new")
                              .invokePointer(new Object[]{var3.getFunction("g_str_hash"), var3.getFunction("g_str_equal")});
                           if (var8 == null) {
                              throw new IOException("Linux keyring attributes unavailable");
                           }

                           try {
                              var3.getFunction("g_hash_table_insert").invokeInt(new Object[]{var8, var5, var6});
                              byte[] var9 = bkctflqpmnptkckehdv(var2, var3, var7.getPointer(), var8);
                              if (var9 != null) {
                                 var38 = var9;
                                 break label251;
                              }

                              if (!var1) {
                                 throw new IOException("Linux credential key unavailable");
                              }

                              var38 = new byte[32];
                              new SecureRandom().nextBytes(var38);

                              try {
                                 bkctflqpmnptkckehdv(var2, var3, var7.getPointer(), var8, var38);
                                 var11 = (byte[])var38.clone();
                              } finally {
                                 Arrays.fill(var38, (byte)0);
                              }
                           } finally {
                              var3.getFunction("g_hash_table_destroy").invokeVoid(new Object[]{var8});
                           }
                        } catch (Throwable var35) {
                           if (var6 != null) {
                              try {
                                 var6.close();
                              } catch (Throwable var32) {
                                 var35.addSuppressed(var32);
                              }
                           }

                           throw var35;
                        }

                        if (var6 != null) {
                           var6.close();
                        }
                        break label270;
                     }

                     if (var6 != null) {
                        var6.close();
                     }
                  } catch (Throwable var36) {
                     if (var5 != null) {
                        try {
                           var5.close();
                        } catch (Throwable var31) {
                           var36.addSuppressed(var31);
                        }
                     }

                     throw var36;
                  }

                  if (var5 != null) {
                     var5.close();
                  }
                  break label268;
               }

               if (var5 != null) {
                  var5.close();
               }
            } catch (Throwable var37) {
               if (var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var30) {
                     var37.addSuppressed(var30);
                  }
               }

               throw var37;
            }

            if (var4 != null) {
               var4.close();
            }

            return var11;
         }

         if (var4 != null) {
            var4.close();
         }

         return var38;
      }
   }

   private static byte[] bkctflqpmnptkckehdv(NativeLibrary var0, NativeLibrary var1, Pointer var2, Pointer var3) throws IOException {
      Memory var4 = new Memory(Native.POINTER_SIZE);

      Object var22;
      label131: {
         byte[] var10;
         try {
            label129: {
               Memory var5;
               label135: {
                  var5 = new Memory(Native.POINTER_SIZE);

                  try {
                     var4.clear();
                     var5.clear();
                     Pointer var6 = var0.getFunction("secret_password_lookupv_binary_sync").invokePointer(new Object[]{var2, var3, null, var4});

                     try {
                        bkctflqpmnptkckehdv(var1, var4);
                        if (var6 == null) {
                           var22 = null;
                           break label135;
                        }

                        Pointer var7 = var0.getFunction("secret_value_get").invokePointer(new Object[]{var6, var5});
                        long var8 = Native.POINTER_SIZE == 8 ? var5.getLong(0L) : Integer.toUnsignedLong(var5.getInt(0L));
                        if (var8 != 32L || var7 == null) {
                           throw new IOException("Invalid Linux credential key");
                        }

                        var10 = var7.getByteArray(0L, 32);
                     } finally {
                        if (var6 != null) {
                           var0.getFunction("secret_value_unref").invokeVoid(new Object[]{var6});
                        }
                     }
                  } catch (Throwable var20) {
                     try {
                        var5.close();
                     } catch (Throwable var18) {
                        var20.addSuppressed(var18);
                     }

                     throw var20;
                  }

                  var5.close();
                  break label129;
               }

               var5.close();
               break label131;
            }
         } catch (Throwable var21) {
            try {
               var4.close();
            } catch (Throwable var17) {
               var21.addSuppressed(var17);
            }

            throw var21;
         }

         var4.close();
         return var10;
      }

      var4.close();
      return (byte[])var22;
   }

   private static void bkctflqpmnptkckehdv(NativeLibrary var0, NativeLibrary var1, Pointer var2, Pointer var3, byte[] var4) throws IOException {
      Memory var5 = new Memory(32L);

      try {
         Memory var6 = new Memory(Native.POINTER_SIZE);

         try {
            var5.write(0L, var4, 0, var4.length);
            var6.clear();
            Pointer var7 = null;

            try {
               var7 = var0.getFunction("secret_value_new").invokePointer(new Object[]{var5, new NativeLong(var4.length), "application/octet-stream"});
               if (var7 == null) {
                  throw new IOException("Linux credential allocation unavailable");
               }

               int var8 = var0.getFunction("secret_password_storev_binary_sync")
                  .invokeInt(new Object[]{var2, var3, null, "Bullet Client license protection", var7, null, var6});
               bkctflqpmnptkckehdv(var1, var6);
               if (var8 == 0) {
                  throw new IOException("Linux keyring unavailable or locked");
               }
            } finally {
               var5.clear();
               if (var7 != null) {
                  var0.getFunction("secret_value_unref").invokeVoid(new Object[]{var7});
               }
            }
         } catch (Throwable var18) {
            try {
               var6.close();
            } catch (Throwable var16) {
               var18.addSuppressed(var16);
            }

            throw var18;
         }

         var6.close();
      } catch (Throwable var19) {
         try {
            var5.close();
         } catch (Throwable var15) {
            var19.addSuppressed(var15);
         }

         throw var19;
      }

      var5.close();
   }

   private static void bkctflqpmnptkckehdv(NativeLibrary var0, Memory var1) throws IOException {
      Pointer var2 = var1.getPointer(0L);
      if (var2 != null) {
         var0.getFunction("g_error_free").invokeVoid(new Object[]{var2});
         var1.setPointer(0L, null);
         throw new IOException("Linux Secret Service unavailable or locked");
      }
   }

   private static Memory biszmqypuacoyxkfxkb(String var0) {
      byte[] var1 = var0.getBytes(StandardCharsets.UTF_8);
      Memory var2 = new Memory(var1.length + 1L);
      var2.clear();
      var2.write(0L, var1, 0, var1.length);
      return var2;
   }

   @FieldOrder({"name", "flags", "attributes", "reserved", "reservedPointers"})
   public static class benumylyzzmtucdkghr extends Structure {
      public Pointer name;
      public int flags;
      public bfvzjjfkgryvnulvsqe.bkctflqpmnptkckehdv[] attributes = (bfvzjjfkgryvnulvsqe.bkctflqpmnptkckehdv[])new bfvzjjfkgryvnulvsqe.bkctflqpmnptkckehdv()
         .toArray(32);
      public int reserved;
      public Pointer[] reservedPointers = new Pointer[7];
   }

   @FieldOrder({"name", "type"})
   public static class bkctflqpmnptkckehdv extends Structure {
      public Pointer name;
      public int type;
   }
}
