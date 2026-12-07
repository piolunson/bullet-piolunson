package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bvophianfmxfommakaa;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.busbuyzahblgicbusjp;
import net.minecraft.class_268;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class brtrqdjaojhkiehriqq extends bvgzgwrclrwtmyyzdmz {
   private final com.bulletclient.client.module.modules.render.brtrqdjaojhkiehriqq byfpfrzsitmmepczkpi;
   private final long bgjhfqemmyxtllqfjdf = System.nanoTime();
   private float bbxsfgbyayymdtlbzqk = 0.45F;
   private boolean bdcefbyywjumrnldagc;
   private int bezahaytfdtqwkwbeox;

   public brtrqdjaojhkiehriqq(com.bulletclient.client.module.modules.render.brtrqdjaojhkiehriqq var1) {
      this.byfpfrzsitmmepczkpi = var1;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 330;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return 260;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj, 9, -300937454, -300937454, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc()
      );
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var2, "Preview", this.x + 8, this.y + 10, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, false);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var2, "Your player / Chams", this.x + 8, this.y + 26, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml, false);
      bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, this.x + 5, this.y + 43, this.bwubobsbbfussgcskut - 10, this.bhfuvhyftwmtzjuykhj - 64);

      try {
         busbuyzahblgicbusjp.benumylyzzmtucdkghr var5 = this.byfpfrzsitmmepczkpi.bigjymcbvfatzkisakq();
         class_310 var6 = class_310.method_1551();
         double var7 = (System.nanoTime() - this.bgjhfqemmyxtllqfjdf) * 1.0E-9;
         busbuyzahblgicbusjp.bkctflqpmnptkckehdv var9 = busbuyzahblgicbusjp.bkctflqpmnptkckehdv(var5, var7, brtrqdjaojhkiehriqq(var6, var5.teamColors()));
         if (!bvophianfmxfommakaa.bkctflqpmnptkckehdv(
            var1, this.x + 5, this.x + this.bwubobsbbfussgcskut - 5, this.y + 270, 100.0F, var9, this.bbxsfgbyayymdtlbzqk
         )) {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(
               var1, var2, "Join a world to preview your player", this.x, this.bwubobsbbfussgcskut, this.y + 144, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
            );
         }
      } finally {
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }

      bdluwaykotlusfilabl.benumylyzzmtucdkghr(
         var1,
         var2,
         "Drag left/right to rotate.",
         this.x,
         this.bwubobsbbfussgcskut,
         this.y + this.bhfuvhyftwmtzjuykhj - 14,
         bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
      );
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 == 0
         && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + 5, this.y + 43, this.bwubobsbbfussgcskut - 10, this.bhfuvhyftwmtzjuykhj - 64)) {
         this.bdcefbyywjumrnldagc = true;
         this.bezahaytfdtqwkwbeox = var1;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void bgwhohbsujpuiemlvcw(int var1, int var2) {
      if (this.bdcefbyywjumrnldagc) {
         double var3 = (double)var1 - this.bezahaytfdtqwkwbeox;
         this.bbxsfgbyayymdtlbzqk = (float)Math.IEEEremainder(this.bbxsfgbyayymdtlbzqk + var3 * 0.012, Math.PI * 2);
         this.bezahaytfdtqwkwbeox = var1;
      }
   }

   @Override
   public void bjuvotlyyzjjymyspgr() {
      this.bdcefbyywjumrnldagc = false;
   }

   public boolean bevffpasdvocwfswozj() {
      return this.bdcefbyywjumrnldagc;
   }

   private static Integer brtrqdjaojhkiehriqq(class_310 var0, boolean var1) {
      if (var1 && var0 != null && var0.field_1724 != null) {
         class_268 var2 = var0.field_1724.method_5781();
         if (var2 != null && var2.method_1202() != null && var2.method_1202().method_532() != null) {
            int var3 = var0.field_1724.method_22861();
            return var3 >= 0 && var3 <= 16777215 ? var3 : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }
}
