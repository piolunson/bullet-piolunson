package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bwhkeubfxxvlrrnioru;
import com.bulletclient.client.ui.bxanmmhnpahbrczmxmt;
import java.util.function.Supplier;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bmxhdmsyyewusypwexs extends bvgzgwrclrwtmyyzdmz {
   private final String bvamaepyuddinumlunl;
   private final String beqofnlscnruvbyddtf;
   private final Runnable bjsmepnluoqcnkvjite;
   private final Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> bluofxtkhidinmzyrdy;
   private long bsvdywxnnaydjjvvvsa;

   public bmxhdmsyyewusypwexs(String var1, String var2, Runnable var3, Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> var4) {
      this.bvamaepyuddinumlunl = var1;
      this.beqofnlscnruvbyddtf = var2;
      this.bjsmepnluoqcnkvjite = var3;
      this.bluofxtkhidinmzyrdy = var4;
   }

   public void bvwgbqjqjjnhvuuszyc() {
      this.bsvdywxnnaydjjvvvsa = 0L;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv((bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw)this.bluofxtkhidinmzyrdy.get()) + 4;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return Math.max(var1.method_1727(this.bvamaepyuddinumlunl), this.beqofnlscnruvbyddtf == null ? 0 : var1.method_1727(this.beqofnlscnruvbyddtf)) + 34;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      boolean var5 = this.bsvdywxnnaydjjvvvsa > System.currentTimeMillis();
      int var6 = bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr((bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw)this.bluofxtkhidinmzyrdy.get()) + 2;
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.x + 2, this.y + 3, this.bwubobsbbfussgcskut - 4, var6, var5, this.bdratrbhkavtflktchi(var3, var4));
      String var7 = var5 ? this.beqofnlscnruvbyddtf : this.bvamaepyuddinumlunl;
      int var8 = Math.max(0, this.bwubobsbbfussgcskut - 34);
      boolean var9 = var2.method_1727(var7) > var8;
      String var10 = var9 ? var2.method_27523(var7, Math.max(0, var8 - var2.method_1727("..."))) + "..." : var7;
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1,
         var2,
         var10,
         this.x + 10,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y + 3, var6),
         var5 ? -999761 : bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
      );
      if (var9 && this.bdratrbhkavtflktchi(var3, var4) && bdluwaykotlusfilabl.bcifyccxyqvmcodcekh(var3, var4)) {
         bxanmmhnpahbrczmxmt.benumylyzzmtucdkghr(var7, var3, var4);
      }

      bvkwmhzeisgjkjysjrl.bqvfnbleutdmpguxhqn(
         var1,
         var2,
         var5 ? "!" : ">",
         this.x + this.bwubobsbbfussgcskut - 10,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y + 3, var6),
         bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
      );
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 == 0) {
         if (this.beqofnlscnruvbyddtf != null && this.bsvdywxnnaydjjvvvsa <= System.currentTimeMillis()) {
            this.bsvdywxnnaydjjvvvsa = System.currentTimeMillis() + 3000L;
         } else {
            this.bsvdywxnnaydjjvvvsa = 0L;
            this.bjsmepnluoqcnkvjite.run();
         }

         bmwotcneisoiblmrzis.tick();
      }

      return true;
   }
}
