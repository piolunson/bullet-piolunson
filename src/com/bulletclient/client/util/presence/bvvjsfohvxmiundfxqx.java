package com.bulletclient.client.util.presence;

import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinBase.OVERLAPPED;
import com.sun.jna.platform.win32.WinNT.HANDLE;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class bvvjsfohvxmiundfxqx implements AutoCloseable {
   private HANDLE bezcoqrqwoguhxnanmv;

   private bvvjsfohvxmiundfxqx(HANDLE var1) {
      this.bezcoqrqwoguhxnanmv = var1;
   }

   public static bvvjsfohvxmiundfxqx bbhewjcqwexkjjtkywo() throws IOException {
      for (int var0 = 0; var0 < 10; var0++) {
         HANDLE var1 = Kernel32.INSTANCE.CreateFile("\\\\.\\pipe\\discord-ipc-" + var0, -1073741824, 0, null, 3, 1073741824, null);
         if (!WinBase.INVALID_HANDLE_VALUE.equals(var1)) {
            return new bvvjsfohvxmiundfxqx(var1);
         }
      }

      throw new IOException("Local Discord is not available.");
   }

   private int bkctflqpmnptkckehdv(byte[] var1, int var2, int var3, boolean var4, int var5) throws IOException {
      HANDLE var6 = this.bezcoqrqwoguhxnanmv;
      if (var6 == null) {
         throw new IOException("Pipe is closed.");
      } else {
         OVERLAPPED var7 = new OVERLAPPED();
         var7.hEvent = Kernel32.INSTANCE.CreateEvent(null, true, false, null);
         if (var7.hEvent != null && !WinBase.INVALID_HANDLE_VALUE.equals(var7.hEvent)) {
            var7.write();

            int var13;
            try {
               Memory var8 = new Memory(var3);

               try {
                  if (var4) {
                     var8.write(0L, var1, var2, var3);
                  }

                  IntByReference var9 = new IntByReference();
                  boolean var10 = var4
                     ? bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv.bmajekutbiugmdufgls.WriteFile(var6, var8, var3, null, var7.getPointer())
                     : bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv.bmajekutbiugmdufgls.ReadFile(var6, var8, var3, null, var7.getPointer());
                  int var11 = var10 ? 0 : Kernel32.INSTANCE.GetLastError();
                  if (var10 || var11 == 234) {
                     var10 = bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv.bmajekutbiugmdufgls.GetOverlappedResult(var6, var7.getPointer(), var9, true);
                     var11 = var10 ? 0 : Kernel32.INSTANCE.GetLastError();
                  }

                  if (!var10 && var11 == 997) {
                     int var12 = Kernel32.INSTANCE.WaitForSingleObject(var7.hEvent, var5);
                     if (var12 != 0) {
                        bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv.bmajekutbiugmdufgls.CancelIoEx(var6, var7.getPointer());
                     }

                     var10 = bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv.bmajekutbiugmdufgls.GetOverlappedResult(var6, var7.getPointer(), var9, true);
                     var11 = var10 ? 0 : Kernel32.INSTANCE.GetLastError();
                     if (!var10 && var11 == 995 && var12 == 258) {
                        if (var9.getValue() > 0) {
                           throw new IOException("Partial local RPC transfer was cancelled.");
                        }

                        throw new SocketTimeoutException("Local RPC read timed out.");
                     }

                     if (var12 != 0 && var12 != 258) {
                        throw new IOException("Local RPC event wait failed.");
                     }
                  }

                  if (!var10 && var11 != 234) {
                     throw new IOException("Local RPC transfer failed: " + var11);
                  }

                  int var21 = var9.getValue();
                  if (var21 < 0 || var21 > var3) {
                     throw new IOException("Invalid local RPC length.");
                  }

                  if (!var4 && var21 > 0) {
                     var8.read(0L, var1, var2, var21);
                  }

                  var13 = var21;
               } catch (Throwable var19) {
                  try {
                     var8.close();
                  } catch (Throwable var18) {
                     var19.addSuppressed(var18);
                  }

                  throw var19;
               }

               var8.close();
            } finally {
               Kernel32.INSTANCE.CloseHandle(var7.hEvent);
            }

            return var13;
         } else {
            throw new IOException("Cannot allocate local RPC event.");
         }
      }
   }

   public void bkctflqpmnptkckehdv(byte[] var1, int var2) throws IOException {
      if (var1.length > 65544 || var1.length < 8) {
         throw new IOException("Invalid outgoing local RPC frame.");
      } else if (this.bkctflqpmnptkckehdv(var1, 0, var1.length, true, var2) != var1.length) {
         throw new IOException("Partial local RPC write.");
      }
   }

   private void benumylyzzmtucdkghr(byte[] var1, int var2) throws IOException {
      int var3 = 0;

      while (var3 < var1.length) {
         int var4;
         try {
            var4 = this.bkctflqpmnptkckehdv(var1, var3, var1.length - var3, false, var2);
         } catch (SocketTimeoutException var6) {
            if (var3 > 0) {
               throw new IOException("Incomplete local RPC frame.", var6);
            }

            throw var6;
         }

         if (var4 == 0) {
            throw new IOException("Local RPC disconnected.");
         }

         var3 += var4;
      }
   }

   public com.bulletclient.client.util.presence.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv bceshbgawqaxmizvrdy(int var1) throws IOException {
      byte[] var2 = new byte[8];
      this.benumylyzzmtucdkghr(var2, var1);
      ByteBuffer var3 = ByteBuffer.wrap(var2).order(ByteOrder.LITTLE_ENDIAN);
      int var4 = var3.getInt();
      int var5 = var3.getInt();
      if (var4 >= 0 && var4 <= 4 && var5 >= 0 && var5 <= 65536) {
         byte[] var6 = new byte[var5];
         if (var5 > 0) {
            try {
               this.benumylyzzmtucdkghr(var6, 5000);
            } catch (SocketTimeoutException var8) {
               throw new IOException("Incomplete local RPC payload.", var8);
            }
         }

         return new com.bulletclient.client.util.presence.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var4, var6);
      } else {
         throw new IOException("Invalid incoming local RPC frame.");
      }
   }

   public synchronized void bqkygwxqiuclgvfqitn() {
      if (this.bezcoqrqwoguhxnanmv != null) {
         bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv.bmajekutbiugmdufgls.CancelIoEx(this.bezcoqrqwoguhxnanmv, null);
      }
   }

   public synchronized void close() {
      if (this.bezcoqrqwoguhxnanmv != null) {
         bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv.bmajekutbiugmdufgls.CancelIoEx(this.bezcoqrqwoguhxnanmv, null);
         Kernel32.INSTANCE.CloseHandle(this.bezcoqrqwoguhxnanmv);
         this.bezcoqrqwoguhxnanmv = null;
      }
   }

   private interface bkctflqpmnptkckehdv extends StdCallLibrary {
      bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bmajekutbiugmdufgls = (bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv)Native.load(
         "kernel32", bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv.class, W32APIOptions.UNICODE_OPTIONS
      );

      boolean ReadFile(HANDLE var1, Pointer var2, int var3, IntByReference var4, Pointer var5);

      boolean WriteFile(HANDLE var1, Pointer var2, int var3, IntByReference var4, Pointer var5);

      boolean GetOverlappedResult(HANDLE var1, Pointer var2, IntByReference var3, boolean var4);

      boolean CancelIoEx(HANDLE var1, Pointer var2);
   }
}
