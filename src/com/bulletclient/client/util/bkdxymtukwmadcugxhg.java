package com.bulletclient.client.util;

import net.minecraft.class_12075;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector4f;

public final class bkdxymtukwmadcugxhg {
   private static bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv borcscgoxozepamtycr;
   private static Matrix4f beklelvswycjxcwujvb;

   private bkdxymtukwmadcugxhg() {
   }

   public static void bupjcdexpmkvgzzrtxp() {
      borcscgoxozepamtycr = null;
      beklelvswycjxcwujvb = null;
   }

   public static void benumylyzzmtucdkghr(Matrix4f var0) {
      com.bulletclient.client.module.modules.render.bobwzwehhhdsnmvhjhg var1 = com.bulletclient.client.module.modules.render.bobwzwehhhdsnmvhjhg.bpyikqyccwtxvjswhbn();
      com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var2 = com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw.bvazrrsbjmxoignupan();
      com.bulletclient.client.module.modules.combat.bzmjafghqhyoewxwcdt var3 = com.bulletclient.client.module.modules.combat.bzmjafghqhyoewxwcdt.byjpjojnwwxvkuqvqhp();
      if ((var1 == null || !var1.blnkycjhotsdbmeggss())
         && (var2 == null || !var2.blnkycjhotsdbmeggss())
         && (var3 == null || !var3.bwkuqlxrhasilazeeka())
         && (
            com.bulletclient.client.module.modules.render.bmxhdmsyyewusypwexs.bqysktywrxpwncyqgsp == null
               || !com.bulletclient.client.module.modules.render.bmxhdmsyyewusypwexs.bqysktywrxpwncyqgsp.bgxgmbjmhwcoyiatwbq()
         )
         && !bbkmdplailwqmjxjerb()) {
         bupjcdexpmkvgzzrtxp();
      } else {
         class_310 var4 = class_310.method_1551();
         if (var4.field_1687 != null && var4.field_1724 != null && var4.method_1562() != null) {
            beklelvswycjxcwujvb = new Matrix4f(var0);
            borcscgoxozepamtycr = new bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv(
               var4.field_1687, var4.method_1562(), var4.field_1724, beklelvswycjxcwujvb, class_243.field_1353, System.nanoTime()
            );
         } else {
            bupjcdexpmkvgzzrtxp();
         }
      }
   }

   public static bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_12075 var0) {
      bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv var1 = bjbqqgycqyetyhngvrt();
      return var1 != null && var0 != null && beklelvswycjxcwujvb != null
         ? new bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv(
            var1.level,
            var1.connection,
            var1.player,
            new Matrix4f(beklelvswycjxcwujvb).mul(new Matrix4f().rotation(new Quaternionf(var0.field_63081).conjugate())),
            var0.field_63078,
            var1.capturedAt
         )
         : null;
   }

   private static boolean bbkmdplailwqmjxjerb() {
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bxdxhihvtwqgjhczqsu("MotionBlur");
      return var0 != null && var0.blnkycjhotsdbmeggss();
   }

   public static Matrix4f bdbiszdubeynnwxpfec() {
      return bjbqqgycqyetyhngvrt() != null && beklelvswycjxcwujvb != null ? new Matrix4f(beklelvswycjxcwujvb) : null;
   }

   public static bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv bjbqqgycqyetyhngvrt() {
      class_310 var0 = class_310.method_1551();
      bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv var1 = borcscgoxozepamtycr;
      long var2 = System.nanoTime();
      return var1 != null
            && var1.level == var0.field_1687
            && var1.connection == var0.method_1562()
            && var1.player == var0.field_1724
            && var2 - var1.capturedAt >= 0L
            && var2 - var1.capturedAt <= 500000000L
         ? var1
         : null;
   }

   public record bkctflqpmnptkckehdv(Object level, Object connection, Object player, Matrix4f matrix, class_243 camera, long capturedAt) {
      public byujcccqxqocacdifvs.bkctflqpmnptkckehdv project(class_243 var1, int var2, int var3) {
         Vector4f var4 = new Vector4f(
            (float)(var1.field_1352 - this.camera.field_1352),
            (float)(var1.field_1351 - this.camera.field_1351),
            (float)(var1.field_1350 - this.camera.field_1350),
            1.0F
         );
         this.matrix.transform(var4);
         return byujcccqxqocacdifvs.bkctflqpmnptkckehdv((double)var4.x(), (double)var4.y(), (double)var4.z(), (double)var4.w(), var2, var3);
      }
   }
}
