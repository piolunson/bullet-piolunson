package com.bulletclient.client.util;

import java.nio.file.Path;

public final class bfnovcydpakgdbvmmtz {
   private long bhchzcpptyvoksmewkr;
   private bfnovcydpakgdbvmmtz.benumylyzzmtucdkghr bzfrzstlusidqdzjipa;
   private bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw bwojstqgmcuozgiexwf = new bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw(
      bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.EMPTY, "", "Choose a schematic to begin.", null
   );

   public synchronized bfnovcydpakgdbvmmtz.benumylyzzmtucdkghr btaomodwytqnozbssan(Path var1) {
      if (var1 != null && var1.getFileName() != null) {
         this.bzfrzstlusidqdzjipa = new bfnovcydpakgdbvmmtz.benumylyzzmtucdkghr(++this.bhchzcpptyvoksmewkr, var1.toAbsolutePath().normalize());
         this.bwojstqgmcuozgiexwf = new bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw(
            bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.LOADING, var1.getFileName().toString(), "Loading schematic...", null
         );
         return this.bzfrzstlusidqdzjipa;
      } else {
         throw new IllegalArgumentException("Choose a schematic file");
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(bfnovcydpakgdbvmmtz.benumylyzzmtucdkghr var1) {
      return var1 != null && var1.equals(this.bzfrzstlusidqdzjipa);
   }

   public synchronized boolean bkctflqpmnptkckehdv(bfnovcydpakgdbvmmtz.benumylyzzmtucdkghr var1, bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv var2) {
      if (!this.bkctflqpmnptkckehdv(var1)) {
         return false;
      } else if (var2 == null) {
         throw new IllegalArgumentException("Missing imported plan");
      } else {
         this.bwojstqgmcuozgiexwf = new bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw(
            bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.READY, var2.name(), "Ready: " + var2.plan().cells().size() + " blocks", var2
         );
         return true;
      }
   }

   public synchronized boolean benumylyzzmtucdkghr(bfnovcydpakgdbvmmtz.benumylyzzmtucdkghr var1, String var2) {
      if (!this.bkctflqpmnptkckehdv(var1)) {
         return false;
      } else {
         this.bwojstqgmcuozgiexwf = new bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw(
            bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.ERROR, this.bwojstqgmcuozgiexwf.name(), bqrxejadqphhzhnpirb(var2), null
         );
         return true;
      }
   }

   public synchronized void bltbyttwngqgzxowjpf(String var1) {
      this.bzfrzstlusidqdzjipa = null;
      this.bhchzcpptyvoksmewkr++;
      this.bwojstqgmcuozgiexwf = new bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw(bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.ERROR, "", bqrxejadqphhzhnpirb(var1), null);
   }

   public synchronized void bupjcdexpmkvgzzrtxp() {
      this.bzfrzstlusidqdzjipa = null;
      this.bhchzcpptyvoksmewkr++;
      this.bwojstqgmcuozgiexwf = new bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw(
         bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.EMPTY, "", "Choose a schematic to begin.", null
      );
   }

   public synchronized bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw bkbppwnxumcqusamrqn() {
      return this.bwojstqgmcuozgiexwf;
   }

   private static String bqrxejadqphhzhnpirb(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.replace('\n', ' ').replace('\r', ' ');
         return var1.length() > 400 ? var1.substring(0, 400) : var1;
      } else {
         return "Could not load this schematic. Try another file.";
      }
   }

   public record benumylyzzmtucdkghr(long id, Path path) {
   }

   public record bfxqezogxjgsojjjzvw(bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv phase, String name, String message, bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv loaded) {
   }

   public static enum bkctflqpmnptkckehdv {
      EMPTY,
      LOADING,
      READY,
      ERROR;
   }
}
