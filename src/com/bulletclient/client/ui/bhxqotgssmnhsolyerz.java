package com.bulletclient.client.ui;

import com.bulletclient.client.util.bhwfqjppgafybrdswnz;
import com.bulletclient.client.util.biqfthtworrceqtofua;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_10444;
import net.minecraft.class_11659;
import net.minecraft.class_1299;
import net.minecraft.class_4587;

public final class bhxqotgssmnhsolyerz extends class_10017 {
   private final List<bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx> bnmjtfvahsrplxzfymb;
   private final bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw bajkcmgnmeboipvllwu;
   private final biqfthtworrceqtofua.bkctflqpmnptkckehdv bwrqohszjbrhilhkdbn;

   public bhxqotgssmnhsolyerz(bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw var1, biqfthtworrceqtofua.bkctflqpmnptkckehdv var2) {
      this(List.of(), var1, var2);
   }

   public bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw bbrabeaymctlghfcuob() {
      return this.bajkcmgnmeboipvllwu;
   }

   public biqfthtworrceqtofua.bkctflqpmnptkckehdv bifgduwnxntdxfbljnn() {
      return this.bwrqohszjbrhilhkdbn;
   }

   public bhxqotgssmnhsolyerz(List<bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx> var1) {
      this(var1, null, null);
   }

   private bhxqotgssmnhsolyerz(
      List<bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx> var1, bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw var2, biqfthtworrceqtofua.bkctflqpmnptkckehdv var3
   ) {
      this.bnmjtfvahsrplxzfymb = List.copyOf(var1);
      this.bajkcmgnmeboipvllwu = var2;
      this.bwrqohszjbrhilhkdbn = var3;
      this.field_58171 = class_1299.field_6052;
      this.field_53329 = this.field_53330 = 1.0F;
      this.field_61820 = 15728880;
   }

   public List<bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx> bwocuodagclmgbkatct() {
      return this.bnmjtfvahsrplxzfymb;
   }

   public record benumylyzzmtucdkghr(class_10444 item, bhwfqjppgafybrdswnz.benumylyzzmtucdkghr grip, boolean right, float swing, boolean sidewaysTotem) {
   }

   public record bfxqezogxjgsojjjzvw(
      List<bhxqotgssmnhsolyerz.benumylyzzmtucdkghr> items,
      float pitch,
      float yaw,
      float sway,
      float bob,
      float zoom,
      bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv arm,
      float armSide,
      float armSwing
   ) {
      public bfxqezogxjgsojjjzvw(
         List<bhxqotgssmnhsolyerz.benumylyzzmtucdkghr> items,
         float pitch,
         float yaw,
         float sway,
         float bob,
         float zoom,
         bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv arm,
         float armSide,
         float armSwing
      ) {
         items = List.copyOf(items);
         this.items = items;
         this.pitch = pitch;
         this.yaw = yaw;
         this.sway = sway;
         this.bob = bob;
         this.zoom = zoom;
         this.arm = arm;
         this.armSide = armSide;
         this.armSwing = armSwing;
      }

      public bfxqezogxjgsojjjzvw(List<bhxqotgssmnhsolyerz.benumylyzzmtucdkghr> var1, float var2, float var3, float var4, float var5, float var6) {
         this(var1, var2, var3, var4, var5, var6, null, 1.0F, 0.0F);
      }
   }

   @FunctionalInterface
   public interface bkctflqpmnptkckehdv {
      void submit(class_4587 var1, class_11659 var2);
   }

   public record bvvjsfohvxmiundfxqx(
      class_10444 item,
      bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv arm,
      com.bulletclient.client.util.byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv motion,
      float side,
      float swing,
      boolean blocking,
      boolean referenceItemPose
   ) {
      public bvvjsfohvxmiundfxqx(
         class_10444 var1,
         bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var2,
         com.bulletclient.client.util.byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv var3,
         float var4,
         float var5,
         boolean var6
      ) {
         this(var1, var2, var3, var4, var5, var6, false);
      }
   }
}
