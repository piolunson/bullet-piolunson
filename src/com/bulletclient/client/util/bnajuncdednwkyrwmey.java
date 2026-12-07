package com.bulletclient.client.util;

public final class bnajuncdednwkyrwmey {
   private bnajuncdednwkyrwmey() {
   }

   public static bnajuncdednwkyrwmey.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bnajuncdednwkyrwmey.bkctflqpmnptkckehdv var0, bnajuncdednwkyrwmey.bfxqezogxjgsojjjzvw var1
   ) {
      if (var0 == null
         || var1 == null
         || !Double.isFinite(var1.fallDistance())
         || var1.fallDistance() < 0.0
         || !Float.isFinite(var1.nativeStrength())
         || var1.nativeStrength() < 0.0F
         || var1.nativeStrength() > 1.0F) {
         return bnajuncdednwkyrwmey.benumylyzzmtucdkghr.INVALID;
      } else if (!var1.minimumChargeReady()) {
         return bnajuncdednwkyrwmey.benumylyzzmtucdkghr.WAIT;
      } else if (var0 != bnajuncdednwkyrwmey.bkctflqpmnptkckehdv.NORMAL && (var0 != bnajuncdednwkyrwmey.bkctflqpmnptkckehdv.JUMP_CRIT || !var1.onGround())) {
         boolean var2 = var1.fallDistance() > 0.0
            && !var1.onGround()
            && !var1.onClimbable()
            && !var1.inWater()
            && !var1.mobilityRestricted()
            && !var1.passenger()
            && !var1.sprinting();
         return var2 && var1.sentStateKnown() && !var1.sentOnGround() && !var1.sentSprinting() && var1.nativeStrength() > 0.9F
            ? bnajuncdednwkyrwmey.benumylyzzmtucdkghr.CRITICAL_READY
            : bnajuncdednwkyrwmey.benumylyzzmtucdkghr.WAIT;
      } else {
         return bnajuncdednwkyrwmey.benumylyzzmtucdkghr.NORMAL_READY;
      }
   }

   public static enum benumylyzzmtucdkghr {
      NORMAL_READY,
      CRITICAL_READY,
      WAIT,
      INVALID;
   }

   public record bfxqezogxjgsojjjzvw(
      boolean onGround,
      double fallDistance,
      boolean onClimbable,
      boolean inWater,
      boolean mobilityRestricted,
      boolean passenger,
      boolean sprinting,
      boolean sentStateKnown,
      boolean sentOnGround,
      boolean sentSprinting,
      float nativeStrength,
      boolean minimumChargeReady
   ) {
   }

   public static enum bkctflqpmnptkckehdv {
      NORMAL,
      JUMP_CRIT,
      CRITICAL_ONLY;

      public static bnajuncdednwkyrwmey.bkctflqpmnptkckehdv bbwrtuxlrckdvsnvxoq(String var0) {
         String var1 = var0 == null ? "" : var0;

         return switch (var1) {
            case "Normal" -> NORMAL;
            case "Critical Only" -> CRITICAL_ONLY;
            default -> JUMP_CRIT;
         };
      }
   }
}
