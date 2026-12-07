package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bcbqlqxprgilaoyqcgq;
import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bkqwgsrictoqtiazwbn;
import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bwhkeubfxxvlrrnioru;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import java.util.function.Supplier;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class batqmzqcbmuzfjtbnmu extends bvgzgwrclrwtmyyzdmz {
   private final String bfitoenvkpamfjuwrhi;
   private final boolean boekuktmuzgmcrnegty;
   private final Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> bggdpoukjvbuhsbfsig;
   private boolean bylufwutubvxnozjkdf;
   private int bzgfmzuewyqeiupsqpn;

   public batqmzqcbmuzfjtbnmu(String var1, boolean var2, boolean var3, Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> var4) {
      this.bfitoenvkpamfjuwrhi = var1;
      this.boekuktmuzgmcrnegty = var2;
      this.bylufwutubvxnozjkdf = var3;
      this.bggdpoukjvbuhsbfsig = var4;
   }

   public void benumylyzzmtucdkghr(bvgzgwrclrwtmyyzdmz var1) {
      this.bxhlusesrxwgzhvyfwg.add(var1);
   }

   public void bfxqezogxjgsojjjzvw(bvgzgwrclrwtmyyzdmz var1) {
      this.bxhlusesrxwgzhvyfwg.add(var1);
   }

   public boolean bwsrjvjsfweibunzlcu() {
      return this.bxhlusesrxwgzhvyfwg.isEmpty();
   }

   public String bryqcfyaglcagncobyf() {
      return this.bfitoenvkpamfjuwrhi;
   }

   public void bxdxajmsfkjpujdopoo(boolean var1) {
      this.bylufwutubvxnozjkdf = var1;
   }

   @Override
   public boolean byujcccqxqocacdifvs() {
      return this.bxhlusesrxwgzhvyfwg.stream().anyMatch(bvgzgwrclrwtmyyzdmz::byujcccqxqocacdifvs);
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return this.bggdpoukjvbuhsbfsig.get() == bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.STUDIO ? 34 : 28;
   }

   @Override
   protected boolean bqsfqrvzqntlwsxbczs() {
      return this.bylufwutubvxnozjkdf;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return Math.max(var1.method_1727(this.bfitoenvkpamfjuwrhi) + 62, super.brtrqdjaojhkiehriqq(var1) + 24);
   }

   @Override
   public int bcbqlqxprgilaoyqcgq(int var1, int var2) {
      this.x = var1;
      this.y = var2;
      this.bwubobsbbfussgcskut = bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu;
      this.bhfuvhyftwmtzjuykhj = this.bjwiiolnicrdwwyuetv();
      int var3 = var2 + this.bhfuvhyftwmtzjuykhj;
      int var4 = bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu;

      try {
         bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = Math.max(1, this.bwubobsbbfussgcskut - 24);
         if (this.bqsfqrvzqntlwsxbczs()) {
            for (bvgzgwrclrwtmyyzdmz var6 : this.bxhlusesrxwgzhvyfwg) {
               if (var6.byujcccqxqocacdifvs()) {
                  var3 += var6.bcbqlqxprgilaoyqcgq(var1 + 12, var3);
               }
            }
         }
      } finally {
         bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = var4;
      }

      this.bzgfmzuewyqeiupsqpn = var3 - var2 + (this.bylufwutubvxnozjkdf ? 10 : 0);
      this.bfvfuwtpvvswhxkmedd = this.bzgfmzuewyqeiupsqpn + (this.bggdpoukjvbuhsbfsig.get() == bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.COMPACT ? 2 : 14);
      return this.bfvfuwtpvvswhxkmedd;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      boolean var5 = this.boekuktmuzgmcrnegty && this.bdratrbhkavtflktchi(var3, var4);
      bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, this.x, this.y, this.bwubobsbbfussgcskut, this.bzgfmzuewyqeiupsqpn, false, var5);
      String var7 = this.bfitoenvkpamfjuwrhi;

      bcbqlqxprgilaoyqcgq var6 = switch (var7) {
         case "Rotations", "Target", "Targets", "Crosshair" -> bcbqlqxprgilaoyqcgq.TARGET;
         case "Protection" -> bcbqlqxprgilaoyqcgq.SHIELD;
         case "World", "Weather", "Fog" -> bcbqlqxprgilaoyqcgq.WORLD;
         case "Appearance", "Color", "Colors", "Particles" -> bcbqlqxprgilaoyqcgq.THEMES;
         case "Keybind", "Keybinds", "Bindings" -> bcbqlqxprgilaoyqcgq.KEYBOARD;
         case "Delay", "Timing" -> bcbqlqxprgilaoyqcgq.TIMER;
         case "Hide from Module List" -> bcbqlqxprgilaoyqcgq.LIST;
         case "Module actions" -> bcbqlqxprgilaoyqcgq.MOVEMENT;
         case "Main" -> bcbqlqxprgilaoyqcgq.GEAR;
         default -> bcbqlqxprgilaoyqcgq.SLIDERS;
      };
      byte var10 = 17;
      int var11 = this.x + 38;
      bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv(var1, this.x + 12, this.y + (this.bhfuvhyftwmtzjuykhj - var10) / 2, var10, var6);
      String var9 = bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
         var2, this.bfitoenvkpamfjuwrhi, Math.max(0, this.x + this.bwubobsbbfussgcskut - var11 - (this.boekuktmuzgmcrnegty ? 30 : 12))
      );
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1, var2, var9, var11, bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y, this.bhfuvhyftwmtzjuykhj), bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
      );
      if (this.boekuktmuzgmcrnegty) {
         bvkwmhzeisgjkjysjrl.bqvfnbleutdmpguxhqn(
            var1,
            var2,
            this.bylufwutubvxnozjkdf ? "−" : "+",
            this.x + this.bwubobsbbfussgcskut - 14,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y, this.bhfuvhyftwmtzjuykhj),
            var5 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
      }
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 == 0 && this.boekuktmuzgmcrnegty) {
         this.bjuvotlyyzjjymyspgr();
         this.bylufwutubvxnozjkdf = !this.bylufwutubvxnozjkdf;
         bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
         bmwotcneisoiblmrzis.tick();
      }

      return true;
   }
}
