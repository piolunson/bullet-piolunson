package com.bulletclient.client.compat.anubis.gui;

import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import java.util.function.Consumer;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_437;

public abstract class brtrqdjaojhkiehriqq extends class_437 {
   protected final class_437 bkbpqntxdpwqeeamyio;
   protected String bnfiksxhvqhbkefhdec = "";
   protected boolean bjfehufeduurmcsjjrz;

   protected brtrqdjaojhkiehriqq(class_437 var1, String var2) {
      super(class_2561.method_43470(var2));
      this.bkbpqntxdpwqeeamyio = var1;
   }

   protected int bdluwaykotlusfilabl() {
      return Math.min(660, Math.max(240, this.field_22789 - 24));
   }

   protected int borvalxlozrjhuuxjgq() {
      return Math.min(420, Math.max(200, this.field_22790 - 24));
   }

   protected int left() {
      return (this.field_22789 - this.bdluwaykotlusfilabl()) / 2;
   }

   protected int top() {
      return (this.field_22790 - this.borvalxlozrjhuuxjgq()) / 2;
   }

   protected class_4185 bkctflqpmnptkckehdv(String var1, int var2, int var3, int var4, Runnable var5) {
      return (class_4185)this.method_37063(
         class_4185.method_46430(class_2561.method_43470(var1), var1x -> var5.run()).method_46434(var2, var3, var4, 20).method_46431()
      );
   }

   protected class_342 bkctflqpmnptkckehdv(String var1, String var2, int var3, int var4, int var5, int var6, Consumer<String> var7) {
      class_342 var8 = new class_342(this.field_22793, var3, var4, var5, 20, class_2561.method_43470(var1));
      var8.method_1880(var6);
      var8.method_1852(var2 == null ? "" : var2);
      var8.method_47404(class_2561.method_43470(var1));
      if (var7 != null) {
         var8.method_1863(var7);
      }

      return (class_342)this.method_37063(var8);
   }

   protected void bcfpuxispeuznnnukaq() {
      this.method_37067();
      this.method_25426();
   }

   protected void bkctflqpmnptkckehdv(String var1, boolean var2) {
      this.bnfiksxhvqhbkefhdec = var1 == null ? "" : var1;
      this.bjfehufeduurmcsjjrz = var2;
   }

   protected class_327 bhcptxmfkkfatanvrjg() {
      return this.field_22793;
   }

   protected class_327 bebkbgiicfwcoxzhjvh() {
      return this.bhcptxmfkkfatanvrjg();
   }

   protected void bkctflqpmnptkckehdv(class_332 var1) {
      bvkwmhzeisgjkjysjrl.bssjifcbliuubueddkh(
         var1,
         this.left(),
         this.top(),
         this.bdluwaykotlusfilabl(),
         this.borvalxlozrjhuuxjgq(),
         bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts,
         bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts
      );
   }

   protected abstract void bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var1);

   public void method_25394(final class_332 var1, int var2, int var3, float var4) {
      var1.method_25294(0, 0, this.field_22789, this.field_22790, bxlrbwggitbjmynjyzm.bojhnlioptmdeivewmd);
      this.bkctflqpmnptkckehdv(var1);
      final class_327 var5 = this.bhcptxmfkkfatanvrjg();
      brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var6 = new brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv() {
         @Override
         public void bkctflqpmnptkckehdv(String var1x, int var2x, int var3x, int var4x) {
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var5, var1x, var2x, var3x, var4x);
         }

         @Override
         public void bkctflqpmnptkckehdv(int var1x, int var2x, int var3x, int var4x, int var5x) {
            var1.method_25294(var1x, var2x, var3x, var4x, var5x);
         }

         @Override
         public int width(String var1x) {
            return var5.method_1727(var1x);
         }
      };
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1, this.bebkbgiicfwcoxzhjvh(), this.field_22785.getString(), this.left() + 14, this.top() + 12, bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
      );
      this.bkctflqpmnptkckehdv(var6);
      if (!this.bnfiksxhvqhbkefhdec.isBlank()) {
         var6.bkctflqpmnptkckehdv(
            var5.method_27523(this.bnfiksxhvqhbkefhdec, this.bdluwaykotlusfilabl() - 28),
            this.left() + 14,
            this.top() + this.borvalxlozrjhuuxjgq() - 42,
            this.bjfehufeduurmcsjjrz ? -34953 : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
      }

      super.method_25394(var1, var2, var3, var4);
   }

   public void method_25419() {
      class_310.method_1551().method_1507(this.bkbpqntxdpwqeeamyio);
   }

   public boolean method_25421() {
      return false;
   }

   public interface bkctflqpmnptkckehdv {
      void bkctflqpmnptkckehdv(String var1, int var2, int var3, int var4);

      void bkctflqpmnptkckehdv(int var1, int var2, int var3, int var4, int var5);

      int width(String var1);
   }
}
