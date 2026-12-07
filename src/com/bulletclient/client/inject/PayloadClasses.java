package com.bulletclient.client.inject;

import java.lang.instrument.ClassFileTransformer;
import java.nio.file.Path;
import java.security.ProtectionDomain;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

final class PayloadClasses implements ClassFileTransformer {
   private static final byte[] INVALID = new byte[]{0};
   private final ClassLoader loader;
   private final Path release;
   private final Map<String, byte[]> classes;
   private final Map<String, byte[]> adapters;
   private final Path adapterArchive;
   private final AtomicReference<String> failure = new AtomicReference();

   PayloadClasses(ClassLoader var1, Path var2, Map<String, byte[]> var3, Map<String, byte[]> var4, Path var5) {
      this.loader = var1;
      this.release = var2;
      this.classes = Map.copyOf(var3);
      this.adapters = Map.copyOf(var4);
      this.adapterArchive = var5;
   }

   public byte[] transform(ClassLoader var1, String var2, Class<?> var3, ProtectionDomain var4, byte[] var5) {
      if (var1 != this.loader || var2 == null || !var2.startsWith("com/bulletclient/")) {
         return null;
      } else if (var3 != null) {
         return this.reject("PAYLOAD_REDEFINITION");
      } else {
         try {
            if (var4 == null || var4.getCodeSource() == null || var4.getCodeSource().getLocation() == null) {
               return this.reject("PAYLOAD_ORIGIN");
            }

            Path var6 = Path.of(var4.getCodeSource().getLocation().toURI()).toRealPath();
            if (var2.startsWith("com/bulletclient/client/inject/generated/")) {
               byte[] var7 = (byte[])this.adapters.get(var2);
               if (var7 != null && this.adapterArchive != null && var6.equals(this.adapterArchive) && Arrays.equals(var7, var5)) {
                  return (byte[])var7.clone();
               }

               return this.reject("ADAPTER_IDENTITY");
            }

            if (!var6.equals(this.release)) {
               return this.reject("PAYLOAD_ORIGIN");
            }
         } catch (Exception var8) {
            return this.reject("PAYLOAD_ORIGIN");
         }

         byte[] var9 = (byte[])this.classes.get(var2);
         if (var9 != null) {
            return (byte[])var9.clone();
         } else {
            return !var2.startsWith("com/bulletclient/client/mixin/") && !var2.startsWith("com/bulletclient/client/inject/")
               ? this.reject("PAYLOAD_NOT_COMPILED")
               : null;
         }
      }
   }

   private byte[] reject(String var1) {
      if (this.failure.compareAndSet(null, var1)) {
         try {
            PayloadDiagnostics.emit(var1);
         } catch (Throwable var3) {
         }
      }

      return (byte[])INVALID.clone();
   }

   void requireHealthy() {
      if (this.failure.get() != null) {
         throw new IllegalStateException("COLD_STAGE_PAYLOAD");
      }
   }
}
