package com.bulletclient.client.util;

public final class bgwhwihbukxgcmfkmlw {
   private bgwhwihbukxgcmfkmlw() {
   }

   public static bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var0) {
      String var1 = bbcajhubpjjjivgrnqs(var0.speedLevel());
      boolean var2 = var0.motionKnown()
         && Double.isFinite(var0.separation())
         && Double.isFinite(var0.contactGap())
         && Double.isFinite(var0.closingSpeed())
         && var0.separation() >= 0.0
         && var0.contactGap() >= 0.0
         && var0.closingSpeed() > 0.0;
      if (var2) {
         double var3 = (var0.separation() - var0.contactGap()) / var0.closingSpeed();
         if (var3 <= 1.0) {
            return new bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr(true, 2, var1);
         }

         if (var3 <= 2.0) {
            return new bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr(true, 1, var1);
         }
      }

      return new bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr(!var0.sprintConsumed() || !var0.sprintKeyTap(), 1, var1);
   }

   private static String bbcajhubpjjjivgrnqs(int var0) {
      if (var0 <= 0) {
         return "None";
      } else if (var0 == 1) {
         return "I";
      } else {
         return var0 == 2 ? "II" : "III+";
      }
   }

   public record benumylyzzmtucdkghr(boolean releaseForward, int holdInputs, String speedProfile) {
   }

   public record bkctflqpmnptkckehdv(
      boolean sprintConsumed, boolean sprintKeyTap, boolean motionKnown, double separation, double contactGap, double closingSpeed, int speedLevel
   ) {
   }
}
