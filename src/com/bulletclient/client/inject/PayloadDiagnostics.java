package com.bulletclient.client.inject;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

final class PayloadDiagnostics {
   private static final Set<String> CODES = Set.of(
      "PAYLOAD_RELEASE_CHECK",
      "PAYLOAD_LOADED_CLASSES_CHECK",
      "PAYLOAD_PLAN_CHECK",
      "PAYLOAD_ADAPTER_ARCHIVE",
      "PAYLOAD_ADAPTER_LOAD",
      "PAYLOAD_HEALTH_CHECK",
      "PAYLOAD_REDEFINITION",
      "PAYLOAD_ORIGIN",
      "ADAPTER_IDENTITY",
      "PAYLOAD_NOT_COMPILED"
   );
   private static final long STARTED = System.currentTimeMillis();
   private static final AtomicInteger SEQUENCE = new AtomicInteger();
   private static final int MAX_RECORDS = 32;

   private PayloadDiagnostics() {
   }

   static void emit(String var0) {
      try {
         if (var0 == null || !CODES.contains(var0)) {
            return;
         }

         int var1 = SEQUENCE.incrementAndGet();
         if (var1 > 32) {
            return;
         }

         Path var2 = Path.of(System.getProperty("user.home"), ".rankmc-loader", "diagnostics");
         Files.createDirectories(var2);
         Path var3 = var2.resolve("payload-" + ProcessHandle.current().pid() + "-" + STARTED + "-" + var1 + ".txt");
         Files.writeString(var3, var0 + "\n", StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
      } catch (Throwable var4) {
      }
   }
}
