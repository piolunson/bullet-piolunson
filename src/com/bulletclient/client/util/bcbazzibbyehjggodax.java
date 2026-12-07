package com.bulletclient.client.util;

public final class bcbazzibbyehjggodax {
   private bcbazzibbyehjggodax() {
   }

   public static boolean bkctflqpmnptkckehdv(bcbazzibbyehjggodax.benumylyzzmtucdkghr var0, boolean var1, boolean var2, boolean var3) {
      return switch (var0) {
         case NONE -> true;
         case PRIORITIZE_CRITS -> !var2 || var3;
         case ONLY_CRITS -> var1 || var3;
      };
   }

   public static boolean bcifyccxyqvmcodcekh(float var0) {
      return var0 > 0.9F;
   }

   public static boolean bkctflqpmnptkckehdv(bcbazzibbyehjggodax.bkctflqpmnptkckehdv var0) {
      return bkctflqpmnptkckehdv(var0, var0.observedSprinting());
   }

   private static boolean bkctflqpmnptkckehdv(bcbazzibbyehjggodax.bkctflqpmnptkckehdv var0, boolean var1) {
      return !var0.onClimbable() && !var0.inWater() && !var0.mobilityRestricted() && !var0.passenger() && var0.livingTarget() && !var1;
   }

   public static boolean bkctflqpmnptkckehdv(bcbazzibbyehjggodax.bvvjsfohvxmiundfxqx var0) {
      return bcifyccxyqvmcodcekh(var0.attackStrength()) && var0.fallDistance() > 0.0 && !var0.onGround() && bkctflqpmnptkckehdv(var0.environment());
   }

   public static boolean bkctflqpmnptkckehdv(bcbazzibbyehjggodax.bfxqezogxjgsojjjzvw var0) {
      return var0.downwardDistance() > 0.0 && !var0.onGround();
   }

   public static bcbazzibbyehjggodax.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bcbazzibbyehjggodax.bfxqezogxjgsojjjzvw var0, double var1, boolean var3, boolean var4
   ) {
      double var5 = var0.y();
      double var7 = var0.downwardDistance();
      if (!Double.isNaN(var1)) {
         double var9 = Double.isNaN(var5) ? 0.0 : var5 - var1;
         if (var9 < 0.0) {
            var7 = 0.0;
         } else if (!var4) {
            var7 += var9;
         }

         var5 = var1;
      }

      if (var3) {
         var7 = 0.0;
      }

      return new bcbazzibbyehjggodax.bfxqezogxjgsojjjzvw(var5, var7, var3);
   }

   public static boolean bkctflqpmnptkckehdv(bcbazzibbyehjggodax.bvvjsfohvxmiundfxqx var0, bcbazzibbyehjggodax.bfxqezogxjgsojjjzvw var1) {
      return Math.abs(var1.y() - var0.y()) < 2.0E-4 && var1.onGround() == var0.onGround();
   }

   public static boolean bkctflqpmnptkckehdv(bcbazzibbyehjggodax.bgwhwihbukxgcmfkmlw var0) {
      return var0.flying() || var0.levitation() || var0.slowFalling() || var0.inStuckBlock();
   }

   public static boolean bkctflqpmnptkckehdv(
      bcbazzibbyehjggodax.bvvjsfohvxmiundfxqx var0, bcbazzibbyehjggodax.bfxqezogxjgsojjjzvw var1, bcbazzibbyehjggodax.bgwhwihbukxgcmfkmlw var2
   ) {
      return bkctflqpmnptkckehdv(var1) && !bkctflqpmnptkckehdv(var2) && bkctflqpmnptkckehdv(var0);
   }

   public static boolean bkctflqpmnptkckehdv(
      bcbazzibbyehjggodax.bvvjsfohvxmiundfxqx var0, bcbazzibbyehjggodax.bfxqezogxjgsojjjzvw var1, bcbazzibbyehjggodax.bgwhwihbukxgcmfkmlw var2, boolean var3
   ) {
      return !bkctflqpmnptkckehdv(var1)
         && bkctflqpmnptkckehdv(var0, var1)
         && (!var0.onGround() || var3)
         && bkctflqpmnptkckehdv(var0.environment(), false)
         && !bkctflqpmnptkckehdv(var2);
   }

   public static int bqfdzjdbqrgtldncdbv(int var0, int var1) {
      return Math.max(var0, var1);
   }

   public static boolean bpywisneejwqpwojmfi(int var0, int var1, int var2) {
      return var0 != -1 && var1 <= var0 && var0 < var2;
   }

   public static boolean bkctflqpmnptkckehdv(
      bcbazzibbyehjggodax.bvvjsfohvxmiundfxqx var0,
      bcbazzibbyehjggodax.bfxqezogxjgsojjjzvw var1,
      bcbazzibbyehjggodax.bgwhwihbukxgcmfkmlw var2,
      boolean var3,
      bcbazzibbyehjggodax.bsxubcxqdnuuobulofm var4,
      int var5,
      int var6
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3)
         && bpywisneejwqpwojmfi(var4.firstCriticalTick(), var5, var6)
         && var4.distanceToTargetBox() <= var4.effectiveRange();
   }

   public static boolean bkctflqpmnptkckehdv(bcbazzibbyehjggodax.bvvjsfohvxmiundfxqx var0, bcbazzibbyehjggodax.bfxqezogxjgsojjjzvw var1, boolean var2) {
      return var2 && bcifyccxyqvmcodcekh(var0.attackStrength()) && bkctflqpmnptkckehdv(var0.environment()) && bkctflqpmnptkckehdv(var0, var1);
   }

   public static enum benumylyzzmtucdkghr {
      NONE,
      PRIORITIZE_CRITS,
      ONLY_CRITS;
   }

   public record bfxqezogxjgsojjjzvw(double y, double downwardDistance, boolean onGround) {
   }

   public record bgwhwihbukxgcmfkmlw(boolean flying, boolean levitation, boolean slowFalling, boolean inStuckBlock) {
   }

   public record bkctflqpmnptkckehdv(
      boolean onClimbable, boolean inWater, boolean mobilityRestricted, boolean passenger, boolean livingTarget, boolean observedSprinting
   ) {
   }

   public record bsxubcxqdnuuobulofm(int firstCriticalTick, double distanceToTargetBox, float effectiveRange) {
   }

   public record bvvjsfohvxmiundfxqx(double y, double fallDistance, boolean onGround, float attackStrength, bcbazzibbyehjggodax.bkctflqpmnptkckehdv environment) {
   }
}
