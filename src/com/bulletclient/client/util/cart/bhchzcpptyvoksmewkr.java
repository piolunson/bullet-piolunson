package com.bulletclient.client.util.cart;

import java.util.ArrayList;
import java.util.List;

public final class bhchzcpptyvoksmewkr {
   private bhchzcpptyvoksmewkr() {
   }

   public static bhchzcpptyvoksmewkr.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(
      bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var0,
      bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var1,
      bhchzcpptyvoksmewkr.bgwhwihbukxgcmfkmlw var2,
      bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var3
   ) {
      if (var0 != null
         && var1 != null
         && var2 != null
         && var3 != null
         && benumylyzzmtucdkghr(var0)
         && benumylyzzmtucdkghr(var1)
         && var2.ticks >= 1
         && var2.ticks <= 1048576
         && var2.age >= 0) {
         ArrayList var4 = new ArrayList();
         var4.add(var0);
         bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var5 = var0;
         bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var6 = var1;
         boolean var7 = var2.inWater;

         for (int var8 = 0; var8 < var2.ticks; var8++) {
            if (var2.kind == bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx.THROWABLE) {
               var6 = bkctflqpmnptkckehdv(var6, var2, var7);
            }

            bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var9 = new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var5.x + var6.x, var5.y + var6.y, var5.z + var6.z);
            if (!benumylyzzmtucdkghr(var9)) {
               return new bhchzcpptyvoksmewkr.bsxubcxqdnuuobulofm(var4, var5, bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq.INVALID);
            }

            bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv var10 = bkctflqpmnptkckehdv(var9, var2);
            float var11 = Math.max(0.0F, Math.min((var2.age - 1 + var8) / 20.0F, 0.3F));
            bhchzcpptyvoksmewkr.bqvfnbleutdmpguxhqn var12 = var3.query(var5, var9, var10, var11, var9.y > var2.minY);
            if (var12 == null) {
               return new bhchzcpptyvoksmewkr.bsxubcxqdnuuobulofm(var4, var5, bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq.INVALID);
            }

            var5 = var2.snapHit && var12.contact != null ? var12.contact : var9;
            var4.add(var5);
            if (var12.contact != null) {
               return new bhchzcpptyvoksmewkr.bsxubcxqdnuuobulofm(
                  var4, var5, var12.entity ? bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq.ENTITY : bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq.BLOCK
               );
            }

            if (var2.minY >= var5.y) {
               return new bhchzcpptyvoksmewkr.bsxubcxqdnuuobulofm(var4, var5, bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq.VOID);
            }

            if (var2.kind == bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx.ARROW) {
               var6 = benumylyzzmtucdkghr(var6, var2, var7);
            }

            bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var13 = var12.fluid == null ? bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw.EMPTY : var12.fluid;
            var7 = var13.depth > 0.0;
            var6 = bkctflqpmnptkckehdv(var6, var13);
         }

         return new bhchzcpptyvoksmewkr.bsxubcxqdnuuobulofm(var4, var5, bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq.LIMIT);
      } else {
         return new bhchzcpptyvoksmewkr.bsxubcxqdnuuobulofm(var0 == null ? List.of() : List.of(var0), var0, bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq.INVALID);
      }
   }

   private static bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var0, bhchzcpptyvoksmewkr.bgwhwihbukxgcmfkmlw var1
   ) {
      double var2 = var1.width * 0.5F;
      double var4 = var1.baseOffset + var0.y;
      return new bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv(var0.x - var2, var4, var0.z - var2, var0.x + var2, var1.height + var4, var0.z + var2);
   }

   static bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var0, bhchzcpptyvoksmewkr.bgwhwihbukxgcmfkmlw var1, boolean var2
   ) {
      double var3 = var0.x;
      double var5 = var0.y;
      double var7 = var0.z;
      if (!var1.noGravity) {
         var3 += 0.0;
         var5 += -var1.gravity;
         var7 += 0.0;
      }

      double var9 = var2 ? var1.waterDrag : var1.airDrag;
      return new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var3 * var9, var5 * var9, var7 * var9);
   }

   static bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz benumylyzzmtucdkghr(
      bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var0, bhchzcpptyvoksmewkr.bgwhwihbukxgcmfkmlw var1, boolean var2
   ) {
      double var3 = var2 ? var1.waterDrag : var1.airDrag;
      double var5 = var0.x * var3;
      double var7 = var0.y * var3;
      double var9 = var0.z * var3;
      if (!var1.noGravity) {
         var5 += 0.0;
         var7 += -var1.gravity;
         var9 += 0.0;
      }

      return new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var5, var7, var9);
   }

   static bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var0, bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var1
   ) {
      double var2 = var1.y * var1.y + var1.x * var1.x + var1.z * var1.z;
      if (var1.depth > 0.0 && var1.count != 0 && !(var2 < 1.0E-5F)) {
         bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var4 = bkctflqpmnptkckehdv(new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var1.x, var1.y, var1.z));
         double var5 = var4.x * 0.014;
         double var7 = var4.y * 0.014;
         double var9 = var4.z * 0.014;
         if (Math.abs(var0.x) < 0.003 && Math.abs(var0.z) < 0.003 && Math.sqrt(var7 * var7 + var5 * var5 + var9 * var9) < 0.0045000000000000005) {
            bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var11 = bkctflqpmnptkckehdv(new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var5, var7, var9));
            var5 = var11.x * 0.0045000000000000005;
            var7 = var11.y * 0.0045000000000000005;
            var9 = var11.z * 0.0045000000000000005;
         }

         return new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var0.x + var5, var0.y + var7, var0.z + var9);
      } else {
         return var0;
      }
   }

   static bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var0) {
      double var1 = Math.sqrt(var0.y * var0.y + var0.x * var0.x + var0.z * var0.z);
      return var1 < 1.0E-5F
         ? new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(0.0, 0.0, 0.0)
         : new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var0.x / var1, var0.y / var1, var0.z / var1);
   }

   public static bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      float var0, float var1, double var2, bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var4, boolean var5
   ) {
      float var6 = (float) (Math.PI / 180.0);
      double var7;
      double var9;
      double var11;
      if (var5) {
         float var13 = -var0 * var6;
         float var14 = var1 * var6;
         float var15 = bcegkuhgrmydzajylsm(var14);
         var7 = var15 * brxpnmzptdkxjeztnus(var13);
         var9 = -brxpnmzptdkxjeztnus(var14);
         var11 = var15 * bcegkuhgrmydzajylsm(var13);
      } else {
         float var16 = var0 * var6;
         float var18 = var1 * var6;
         var7 = -brxpnmzptdkxjeztnus(var16) * bcegkuhgrmydzajylsm(var18);
         var9 = -brxpnmzptdkxjeztnus(var18);
         var11 = bcegkuhgrmydzajylsm(var18) * bcegkuhgrmydzajylsm(var16);
      }

      bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var17 = bkctflqpmnptkckehdv(new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var7, var9, var11));
      return var5
         ? new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var2 * var17.x, var2 * var17.y, var2 * var17.z)
         : new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var2 * var17.x + var4.x, var2 * var17.y + var4.y, var2 * var17.z + var4.z);
   }

   public static bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz bekojfbgwtaepmklxhk(float var0, float var1) {
      float var2 = -var0 * (float) (Math.PI / 180.0);
      float var3 = var1 * (float) (Math.PI / 180.0);
      float var4 = bcegkuhgrmydzajylsm(var3);
      return new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(brxpnmzptdkxjeztnus(var2) * var4, -brxpnmzptdkxjeztnus(var3), bcegkuhgrmydzajylsm(var2) * var4);
   }

   private static float brxpnmzptdkxjeztnus(double var0) {
      int var2 = (int)((long)(var0 * 10430.378350470453)) & 65535;
      return (float)Math.sin(var2 / 10430.378350470453);
   }

   private static float bcegkuhgrmydzajylsm(double var0) {
      int var2 = (int)((long)(var0 * 10430.378350470453 + 16384.0)) & 65535;
      return (float)Math.sin(var2 / 10430.378350470453);
   }

   private static boolean benumylyzzmtucdkghr(bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var0) {
      return Double.isFinite(var0.x) && Double.isFinite(var0.y) && Double.isFinite(var0.z);
   }

   @FunctionalInterface
   public interface benumylyzzmtucdkghr {
      bhchzcpptyvoksmewkr.bqvfnbleutdmpguxhqn query(
         bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var1,
         bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var2,
         bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv var3,
         float var4,
         boolean var5
      );
   }

   public record bfxqezogxjgsojjjzvw(double depth, double x, double y, double z, int count) {
      public static final bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw EMPTY = new bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(0.0, 0.0, 0.0, 0.0, 0);
   }

   public record bgwhwihbukxgcmfkmlw(
      bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx kind,
      int ticks,
      double minY,
      double gravity,
      double airDrag,
      double waterDrag,
      boolean noGravity,
      int age,
      boolean inWater,
      float width,
      float height,
      float baseOffset,
      boolean snapHit
   ) {
   }

   public record bkctflqpmnptkckehdv(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
   }

   public record bqvfnbleutdmpguxhqn(bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz contact, boolean entity, bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw fluid) {
      public static bhchzcpptyvoksmewkr.bqvfnbleutdmpguxhqn miss(bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var0) {
         return new bhchzcpptyvoksmewkr.bqvfnbleutdmpguxhqn(null, false, var0);
      }
   }

   public static enum brtrqdjaojhkiehriqq {
      BLOCK,
      ENTITY,
      VOID,
      LIMIT,
      INVALID;
   }

   public record bsxubcxqdnuuobulofm(
      List<bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz> path, bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz landing, bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq status
   ) {
      public bsxubcxqdnuuobulofm(
         List<bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz> path, bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz landing, bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq status
      ) {
         path = List.copyOf(path);
         this.path = path;
         this.landing = landing;
         this.status = status;
      }
   }

   public record bvgzgwrclrwtmyyzdmz(double x, double y, double z) {
   }

   public static enum bvvjsfohvxmiundfxqx {
      THROWABLE,
      ARROW;
   }
}
