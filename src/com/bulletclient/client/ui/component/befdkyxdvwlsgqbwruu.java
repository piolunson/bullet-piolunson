package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bwhkeubfxxvlrrnioru;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import java.util.function.Consumer;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class befdkyxdvwlsgqbwruu extends bvgzgwrclrwtmyyzdmz {
   private final Consumer<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> bvixtpmpnqfzeeigdxe;

   public befdkyxdvwlsgqbwruu(Consumer<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> var1) {
      this.bvixtpmpnqfzeeigdxe = var1;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 48;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return 240;
   }

   private int blsxxxpmzkauenraggm() {
      return Math.max(1, (this.bwubobsbbfussgcskut - 8) / 3);
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var1, var2, "Preview layouts", this.x + 2, this.y + 3, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc);

      for (bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw var8 : bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.values()) {
         int var9 = this.x + var8.ordinal() * (this.blsxxxpmzkauenraggm() + 4);
         boolean var10 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, var9, this.y + 18, this.blsxxxpmzkauenraggm(), 22);
         bqvdvpmbaqjnapcphxm.bkctflqpmnptkckehdv(
            var1,
            var2,
            var9,
            this.y + 18,
            this.blsxxxpmzkauenraggm(),
            22,
            var8.ordinal() + 1 + " " + var8.label,
            var10 ? 419430399 : -14539220,
            var10 ? bxlrbwggitbjmynjyzm.accent() : -12235948,
            var10 ? bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
         );
      }

      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, this.x, this.y + 46, this.bwubobsbbfussgcskut, 1, 637534207);
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 == 0) {
         for (bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw var7 : bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.values()) {
            int var8 = this.x + var7.ordinal() * (this.blsxxxpmzkauenraggm() + 4);
            if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, var8, this.y + 18, this.blsxxxpmzkauenraggm(), 22)) {
               this.bvixtpmpnqfzeeigdxe.accept(var7);
               return true;
            }
         }
      }

      return true;
   }
}
