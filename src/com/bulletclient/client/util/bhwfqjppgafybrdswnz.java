package com.bulletclient.client.util;

import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1839;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_7833;

public final class bhwfqjppgafybrdswnz {
   private bhwfqjppgafybrdswnz() {
   }

   public static bhwfqjppgafybrdswnz.benumylyzzmtucdkghr bkctflqpmnptkckehdv(class_742 var0, class_1268 var1, class_1799 var2) {
      com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp var3 = com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp.borqdtoevdruvscsqcc();
      return var3 != null
            && var3.blnkycjhotsdbmeggss()
            && var0 == class_310.method_1551().field_1724
            && var1 == class_1268.field_5808
            && bwhkeubfxxvlrrnioru(var2)
            && (!var0.method_6115() || var0.method_6058() != var1)
         ? var3.grip()
         : bhwfqjppgafybrdswnz.benumylyzzmtucdkghr.DEFAULT;
   }

   public static boolean bwhkeubfxxvlrrnioru(class_1799 var0) {
      if (!var0.method_7960()
         && !var0.method_31574(class_1802.field_8204)
         && !var0.method_31574(class_1802.field_8102)
         && !var0.method_31574(class_1802.field_8399)
         && !var0.method_31574(class_1802.field_8547)) {
         class_1839 var1 = var0.method_7976();
         return var1 != class_1839.field_8950 && var1 != class_1839.field_8946;
      } else {
         return false;
      }
   }

   private static void bkctflqpmnptkckehdv(class_4587 var0, bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv var1, float var2) {
      var0.method_22907(class_7833.field_40714.rotationDegrees(var1.pitch()));
      var0.method_22907(class_7833.field_40716.rotationDegrees(var1.yaw() * var2));
      var0.method_22907(class_7833.field_40718.rotationDegrees(var1.roll() * var2));
      var0.method_22905(var1.scale(), var1.scale(), var1.scale());
   }

   private static float bsyfbbcmziiejvzepzp(float var0) {
      if (var0 > 0.0F && var0 < 1.0F) {
         double var1 = 0.0;
         double var3 = 1.0;

         for (int var5 = 0; var5 < 20; var5++) {
            double var6 = (var1 + var3) * 0.5;
            double var8 = var6 * (1.5 + var6 * (var6 - 1.5));
            if (var8 < var0) {
               var1 = var6;
            } else {
               var3 = var6;
            }
         }

         double var10 = (var1 + var3) * 0.5;
         double var7 = var10 * var10 * (3.0 - 2.0 * var10);
         return (float)Math.sin(Math.sqrt(var7) * Math.PI);
      } else {
         return 0.0F;
      }
   }

   public record benumylyzzmtucdkghr(bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw preset, bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv adjustment) {
      public static final bhwfqjppgafybrdswnz.benumylyzzmtucdkghr DEFAULT = new bhwfqjppgafybrdswnz.benumylyzzmtucdkghr(
         bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw.DEFAULT, bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv.NONE
      );
      public static final bhwfqjppgafybrdswnz.benumylyzzmtucdkghr SIDEWAYS = new bhwfqjppgafybrdswnz.benumylyzzmtucdkghr(
         bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw.SIDEWAYS, bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv.NONE
      );

      public static bhwfqjppgafybrdswnz.benumylyzzmtucdkghr unmodified(bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw var0) {
         return var0 == bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw.SIDEWAYS ? SIDEWAYS : DEFAULT;
      }

      public void applyDefaultAdjustment(class_4587 var1, boolean var2) {
         if (!this.adjustment.equals(bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv.NONE)) {
            float var3 = var2 ? 1.0F : -1.0F;
            var1.method_46416((0.56F + this.adjustment.horizontal()) * var3, -0.52F + this.adjustment.vertical(), -0.72F + this.adjustment.depth());
            bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv(var1, this.adjustment, var3);
            var1.method_46416(-0.56F * var3, 0.52F, 0.72F);
         }
      }

      public void applySideways(class_4587 var1, boolean var2, float var3) {
         float var4 = var2 ? 1.0F : -1.0F;
         float var5 = -135.0F - 45.0F * bhwfqjppgafybrdswnz.bsyfbbcmziiejvzepzp(var3);
         if (!this.adjustment.equals(bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv.NONE)) {
            var1.method_46416(this.adjustment.horizontal() * var4, this.adjustment.vertical(), this.adjustment.depth());
         }

         var1.method_46416(1.0500001F * var4, -0.75F, -1.8F);
         var1.method_22907(class_7833.field_40714.rotationDegrees(-120.0F));
         var1.method_22907(class_7833.field_40716.rotationDegrees(var5 * var4));
         var1.method_22907(class_7833.field_40718.rotationDegrees(-60.0F * var4));
         var1.method_46416(0.0F, 0.05F, 0.7F);
         var1.method_46416(0.56F * var4, -0.52F, -0.72F);
         if (!this.adjustment.equals(bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv.NONE)) {
            bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv(var1, this.adjustment, var4);
         }
      }
   }

   public static enum bfxqezogxjgsojjjzvw {
      DEFAULT("Default"),
      SIDEWAYS("Sideways");

      private final String label;

      private bfxqezogxjgsojjjzvw(String var3) {
         this.label = var3;
      }

      public String label() {
         return this.label;
      }

      public static String[] beirrrybmafmxxtcruw() {
         return new String[]{DEFAULT.label, SIDEWAYS.label};
      }

      public static bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw bwsrjvjsfweibunzlcu(String var0) {
         return DEFAULT.label.equals(var0) ? DEFAULT : SIDEWAYS;
      }
   }

   public record bkctflqpmnptkckehdv(float horizontal, float vertical, float depth, float pitch, float yaw, float roll, float scale) {
      public static final bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv NONE = new bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F);

      public bkctflqpmnptkckehdv(float horizontal, float vertical, float depth, float pitch, float yaw, float roll, float scale) {
         if (!Float.isFinite(horizontal)
            || !Float.isFinite(vertical)
            || !Float.isFinite(depth)
            || !Float.isFinite(pitch)
            || !Float.isFinite(yaw)
            || !Float.isFinite(roll)
            || !Float.isFinite(scale)
            || scale <= 0.0F) {
            roll = 0.0F;
            yaw = 0.0F;
            pitch = 0.0F;
            depth = 0.0F;
            vertical = 0.0F;
            horizontal = 0.0F;
            scale = 1.0F;
         }

         this.horizontal = horizontal;
         this.vertical = vertical;
         this.depth = depth;
         this.pitch = pitch;
         this.yaw = yaw;
         this.roll = roll;
         this.scale = scale;
      }
   }
}
