package com.bulletclient.client.inject;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import com.sun.jna.win32.StdCallLibrary;

public final class InjectorWindowSignal {
   private static final String PREFIX = "Local\\Bullet.Injector.Panic.";
   private static String eventName;

   private InjectorWindowSignal() {
   }

   public static synchronized void register(String var0) {
      if (var0 == null
         || !var0.startsWith("Local\\Bullet.Injector.Panic.")
         || !var0.substring("Local\\Bullet.Injector.Panic.".length()).matches("[0-9a-f]{32}")) {
         throw new IllegalArgumentException("Invalid injector Panic event.");
      } else if (eventName != null && !eventName.equals(var0)) {
         throw new IllegalStateException("The injector event is already registered.");
      } else {
         eventName = var0;
      }
   }

   public static synchronized boolean send() {
      if (eventName == null) {
         return true;
      } else {
         try {
            InjectorWindowSignal.Kernel32 var0 = (InjectorWindowSignal.Kernel32)Native.load("kernel32", InjectorWindowSignal.Kernel32.class);
            Pointer var1 = var0.OpenEventW(2, false, new WString(eventName));
            if (var1 == null) {
               return Native.getLastError() == 2;
            } else {
               boolean var2;
               try {
                  var2 = var0.SetEvent(var1);
               } finally {
                  var0.CloseHandle(var1);
               }

               return var2;
            }
         } catch (LinkageError | RuntimeException var7) {
            return false;
         }
      }
   }

   public static synchronized void clearAfterPanic() {
      if (!RuntimeGate.isPanicSuspended()) {
         throw new IllegalStateException("Injector session is still active.");
      } else {
         eventName = null;
      }
   }

   public interface Kernel32 extends StdCallLibrary {
      Pointer OpenEventW(int var1, boolean var2, WString var3);

      boolean SetEvent(Pointer var1);

      boolean CloseHandle(Pointer var1);
   }
}
