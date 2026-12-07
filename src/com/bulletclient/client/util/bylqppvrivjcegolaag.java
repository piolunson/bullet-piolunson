package com.bulletclient.client.util;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

final class bylqppvrivjcegolaag implements AutoCloseable {
   private final Pointer bjozqxszlatciageocu;
   private Pointer bkxgqswgmbmsgqeayvp;
   private boolean bjyiysotsfiwlhgqjtc;
   private boolean bdtonelbljsitxgdipl;
   private boolean bcfrhaceimsewmwuilb;
   private final Thread bfinsrsukavpxluttme = Thread.currentThread();

   bylqppvrivjcegolaag(Pointer var1) throws IOException {
      this.bjozqxszlatciageocu = bfxqezogxjgsojjjzvw(var1);

      try {
         Memory var2 = new Memory(Native.POINTER_SIZE);

         try {
            var2.clear();
            int var3 = this.bfnwcihedjnezayknum(6).invokeInt(new Object[]{var1, var2, 65542});
            if (var3 == -2) {
               var3 = this.bfnwcihedjnezayknum(7).invokeInt(new Object[]{var1, var2, null});
               this.bjyiysotsfiwlhgqjtc = var3 == 0;
            }

            if (var3 != 0) {
               throw new IOException("Android VM attachment unavailable");
            }

            this.bkxgqswgmbmsgqeayvp = bfxqezogxjgsojjjzvw(var2.getPointer(0L));
            if (this.btbcbyfsotqsqmllqba(19).invokeInt(new Object[]{this.bkxgqswgmbmsgqeayvp, 128}) != 0) {
               this.bxrkehpoffnnhtwvapd();
               throw new IOException("Android JNI frame unavailable");
            }

            this.bdtonelbljsitxgdipl = true;
         } catch (Throwable var6) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }

            throw var6;
         }

         var2.close();
      } catch (RuntimeException | LinkageError | IOException var7) {
         this.close();
         throw var7;
      }
   }

   Pointer bmqmfqogakvudmvtccj(String var1) throws IOException {
      Pointer var2 = this.btbcbyfsotqsqmllqba(6).invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp, var1});
      this.bxrkehpoffnnhtwvapd();
      return bfxqezogxjgsojjjzvw(var2);
   }

   Pointer bceidagvmxdbokscogo(String var1) throws IOException {
      if (!StandardCharsets.US_ASCII.newEncoder().canEncode(var1)) {
         throw new IOException("Unsupported Android bridge text");
      } else {
         Pointer var2 = this.btbcbyfsotqsqmllqba(167).invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp, var1});
         this.bxrkehpoffnnhtwvapd();
         return bfxqezogxjgsojjjzvw(var2);
      }
   }

   String bkctflqpmnptkckehdv(Pointer var1) throws IOException {
      bfxqezogxjgsojjjzvw(var1);
      int var2 = this.btbcbyfsotqsqmllqba(168).invokeInt(new Object[]{this.bkxgqswgmbmsgqeayvp, var1});
      this.bxrkehpoffnnhtwvapd();
      if (var2 >= 0 && var2 <= 8192) {
         Pointer var3 = this.btbcbyfsotqsqmllqba(169).invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp, var1, null});
         this.bxrkehpoffnnhtwvapd();
         bfxqezogxjgsojjjzvw(var3);

         String var4;
         try {
            var4 = new String(var3.getByteArray(0L, var2), StandardCharsets.UTF_8);
         } finally {
            this.btbcbyfsotqsqmllqba(170).invokeVoid(new Object[]{this.bkxgqswgmbmsgqeayvp, var1, var3});
         }

         return var4;
      } else {
         throw new IOException("Invalid Android text length");
      }
   }

   Pointer bkctflqpmnptkckehdv(String var1, String var2, Object... var3) throws IOException {
      Pointer var4 = this.bmqmfqogakvudmvtccj(var1);
      Pointer var5 = this.bkctflqpmnptkckehdv(var4, "<init>", var2, false);
      Memory var6 = benumylyzzmtucdkghr(var3);

      Pointer var8;
      try {
         Pointer var7 = this.btbcbyfsotqsqmllqba(30).invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp, var4, var5, var6});
         this.bxrkehpoffnnhtwvapd();
         var8 = bfxqezogxjgsojjjzvw(var7);
      } catch (Throwable var10) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (var6 != null) {
         var6.close();
      }

      return var8;
   }

   Pointer bkctflqpmnptkckehdv(Pointer var1, String var2, String var3, Object... var4) throws IOException {
      Pointer var5 = this.btbcbyfsotqsqmllqba(31).invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp, bfxqezogxjgsojjjzvw(var1)});
      this.bxrkehpoffnnhtwvapd();
      Pointer var6 = this.bkctflqpmnptkckehdv(bfxqezogxjgsojjjzvw(var5), var2, var3, false);
      Memory var7 = benumylyzzmtucdkghr(var4);

      Pointer var9;
      try {
         Pointer var8 = this.btbcbyfsotqsqmllqba(36).invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp, var1, var6, var7});
         this.bxrkehpoffnnhtwvapd();
         var9 = var8;
      } catch (Throwable var11) {
         if (var7 != null) {
            try {
               var7.close();
            } catch (Throwable var10) {
               var11.addSuppressed(var10);
            }
         }

         throw var11;
      }

      if (var7 != null) {
         var7.close();
      }

      return var9;
   }

   Pointer bkctflqpmnptkckehdv(String var1, String var2, String var3, Object... var4) throws IOException {
      Pointer var5 = this.bmqmfqogakvudmvtccj(var1);
      Pointer var6 = this.bkctflqpmnptkckehdv(var5, var2, var3, true);
      Memory var7 = benumylyzzmtucdkghr(var4);

      Pointer var9;
      try {
         Pointer var8 = this.btbcbyfsotqsqmllqba(116).invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp, var5, var6, var7});
         this.bxrkehpoffnnhtwvapd();
         var9 = var8;
      } catch (Throwable var11) {
         if (var7 != null) {
            try {
               var7.close();
            } catch (Throwable var10) {
               var11.addSuppressed(var10);
            }
         }

         throw var11;
      }

      if (var7 != null) {
         var7.close();
      }

      return var9;
   }

   void benumylyzzmtucdkghr(Pointer var1, String var2, String var3, Object... var4) throws IOException {
      Pointer var5 = this.btbcbyfsotqsqmllqba(31).invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp, bfxqezogxjgsojjjzvw(var1)});
      this.bxrkehpoffnnhtwvapd();
      Pointer var6 = this.bkctflqpmnptkckehdv(bfxqezogxjgsojjjzvw(var5), var2, var3, false);
      Memory var7 = benumylyzzmtucdkghr(var4);

      try {
         this.btbcbyfsotqsqmllqba(63).invokeVoid(new Object[]{this.bkxgqswgmbmsgqeayvp, var1, var6, var7});
         this.bxrkehpoffnnhtwvapd();
      } catch (Throwable var11) {
         if (var7 != null) {
            try {
               var7.close();
            } catch (Throwable var10) {
               var11.addSuppressed(var10);
            }
         }

         throw var11;
      }

      if (var7 != null) {
         var7.close();
      }
   }

   Pointer bdqicpzorlqgkkhgbee(String var1) throws IOException {
      Pointer var2 = this.btbcbyfsotqsqmllqba(172)
         .invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp, 1, this.bmqmfqogakvudmvtccj("java/lang/String"), this.bceidagvmxdbokscogo(var1)});
      this.bxrkehpoffnnhtwvapd();
      return bfxqezogxjgsojjjzvw(var2);
   }

   Pointer bqvfnbleutdmpguxhqn(byte[] var1) throws IOException {
      if (var1.length > 32768) {
         throw new IOException("Android credential is too large");
      } else {
         Pointer var2 = this.btbcbyfsotqsqmllqba(176).invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp, var1.length});
         this.bxrkehpoffnnhtwvapd();
         bfxqezogxjgsojjjzvw(var2);
         Memory var3 = new Memory(Math.max(1, var1.length));

         try {
            try {
               var3.write(0L, var1, 0, var1.length);
               this.btbcbyfsotqsqmllqba(208).invokeVoid(new Object[]{this.bkxgqswgmbmsgqeayvp, var2, 0, var1.length, var3});
               this.bxrkehpoffnnhtwvapd();
            } finally {
               var3.clear();
            }
         } catch (Throwable var11) {
            try {
               var3.close();
            } catch (Throwable var9) {
               var11.addSuppressed(var9);
            }

            throw var11;
         }

         var3.close();
         return var2;
      }
   }

   byte[] benumylyzzmtucdkghr(Pointer var1) throws IOException {
      bfxqezogxjgsojjjzvw(var1);
      int var2 = this.btbcbyfsotqsqmllqba(171).invokeInt(new Object[]{this.bkxgqswgmbmsgqeayvp, var1});
      this.bxrkehpoffnnhtwvapd();
      if (var2 >= 0 && var2 <= 32768) {
         Memory var3 = new Memory(Math.max(1, var2));

         byte[] var4;
         try {
            try {
               this.btbcbyfsotqsqmllqba(200).invokeVoid(new Object[]{this.bkxgqswgmbmsgqeayvp, var1, 0, var2, var3});
               this.bxrkehpoffnnhtwvapd();
               var4 = var3.getByteArray(0L, var2);
            } finally {
               var3.clear();
            }
         } catch (Throwable var11) {
            try {
               var3.close();
            } catch (Throwable var9) {
               var11.addSuppressed(var9);
            }

            throw var11;
         }

         var3.close();
         return var4;
      } else {
         throw new IOException("Invalid Android credential length");
      }
   }

   private Pointer bkctflqpmnptkckehdv(Pointer var1, String var2, String var3, boolean var4) throws IOException {
      Pointer var5 = this.btbcbyfsotqsqmllqba(var4 ? 113 : 33).invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp, var1, var2, var3});
      this.bxrkehpoffnnhtwvapd();
      return bfxqezogxjgsojjjzvw(var5);
   }

   private static Memory benumylyzzmtucdkghr(Object[] var0) throws IOException {
      Memory var1 = new Memory(Math.max(8L, var0.length * 8L));
      var1.clear();

      try {
         for (int var2 = 0; var2 < var0.length; var2++) {
            Object var3 = var0[var2];
            long var4 = var2 * 8L;
            if (var3 == null || var3 instanceof Pointer) {
               var1.setPointer(var4, (Pointer)var3);
            } else if (var3 instanceof Integer var7) {
               var1.setInt(var4, var7);
            } else {
               if (!(var3 instanceof Boolean var6)) {
                  throw new IOException("Unsupported JNI argument");
               }

               var1.setByte(var4, (byte)(var6 ? 1 : 0));
            }
         }

         return var1;
      } catch (RuntimeException | IOException var8) {
         var1.close();
         throw var8;
      }
   }

   private Function bfnwcihedjnezayknum(int var1) {
      return Function.getFunction(this.bjozqxszlatciageocu.getPointer(0L).getPointer((long)var1 * Native.POINTER_SIZE));
   }

   private Function btbcbyfsotqsqmllqba(int var1) {
      if (Thread.currentThread() != this.bfinsrsukavpxluttme) {
         throw new IllegalStateException("JNI frame used by another thread");
      } else if (this.bcfrhaceimsewmwuilb) {
         throw new IllegalStateException("JNI frame is closed");
      } else {
         return Function.getFunction(this.bkxgqswgmbmsgqeayvp.getPointer(0L).getPointer((long)var1 * Native.POINTER_SIZE));
      }
   }

   private void bxrkehpoffnnhtwvapd() throws IOException {
      Pointer var1 = this.btbcbyfsotqsqmllqba(15).invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp});
      if (var1 != null) {
         this.btbcbyfsotqsqmllqba(17).invokeVoid(new Object[]{this.bkxgqswgmbmsgqeayvp});
         this.btbcbyfsotqsqmllqba(23).invokeVoid(new Object[]{this.bkxgqswgmbmsgqeayvp, var1});
         throw new IOException("Android credential API rejected the operation");
      }
   }

   static Pointer bfxqezogxjgsojjjzvw(Pointer var0) throws IOException {
      if (var0 != null && Pointer.nativeValue(var0) != 0L) {
         return var0;
      } else {
         throw new IOException("Android API unavailable");
      }
   }

   public void close() {
      if (Thread.currentThread() != this.bfinsrsukavpxluttme) {
         throw new IllegalStateException("JNI frame closed by another thread");
      } else if (!this.bcfrhaceimsewmwuilb) {
         try {
            if (this.bdtonelbljsitxgdipl) {
               this.bdtonelbljsitxgdipl = false;
               this.btbcbyfsotqsqmllqba(20).invokePointer(new Object[]{this.bkxgqswgmbmsgqeayvp, null});
            }
         } finally {
            try {
               if (this.bjyiysotsfiwlhgqjtc) {
                  this.bjyiysotsfiwlhgqjtc = false;
                  this.bfnwcihedjnezayknum(5).invokeInt(new Object[]{this.bjozqxszlatciageocu});
               }
            } finally {
               this.bcfrhaceimsewmwuilb = true;
            }
         }
      }
   }
}
