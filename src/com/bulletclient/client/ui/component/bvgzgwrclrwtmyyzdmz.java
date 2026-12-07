package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_327;
import net.minecraft.class_332;

public abstract class bvgzgwrclrwtmyyzdmz {
   protected int x;
   protected int y;
   protected int bwubobsbbfussgcskut;
   protected int bhfuvhyftwmtzjuykhj;
   protected int bfvfuwtpvvswhxkmedd;
   protected final List<bvgzgwrclrwtmyyzdmz> bxhlusesrxwgzhvyfwg = new ArrayList();
   protected float bqcqdewhalrfmvnxjby;
   private static bvgzgwrclrwtmyyzdmz btumqrmpitnwqajtwye;

   protected float bwhkeubfxxvlrrnioru(boolean var1) {
      this.bqcqdewhalrfmvnxjby = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(this.bqcqdewhalrfmvnxjby, var1 ? 1.0F : 0.0F, 300.0F);
      return this.bqcqdewhalrfmvnxjby;
   }

   public static bvgzgwrclrwtmyyzdmz bxvijvaqvhefruntrzu() {
      return btumqrmpitnwqajtwye;
   }

   public static void bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz var0) {
      btumqrmpitnwqajtwye = var0;
   }

   public static void bzsivlwhapknimpxakl() {
      btumqrmpitnwqajtwye = null;
   }

   public boolean byyxuzphsgvbsexojtu() {
      return btumqrmpitnwqajtwye == this;
   }

   public int brtrqdjaojhkiehriqq(class_327 var1) {
      int var2 = 0;

      for (bvgzgwrclrwtmyyzdmz var4 : this.bxhlusesrxwgzhvyfwg) {
         var2 = Math.max(var2, var4.brtrqdjaojhkiehriqq(var1));
      }

      return var2;
   }

   protected abstract int bjwiiolnicrdwwyuetv();

   public abstract void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4);

   public boolean byujcccqxqocacdifvs() {
      com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1 = this.baglgqsvrgymlpkjrmm();
      return var1 == null || var1.byujcccqxqocacdifvs();
   }

   protected boolean bqsfqrvzqntlwsxbczs() {
      return true;
   }

   protected boolean bbmuotknuyliutayajf() {
      return false;
   }

   public int bcbqlqxprgilaoyqcgq(int var1, int var2) {
      this.x = var1;
      this.y = var2;
      this.bwubobsbbfussgcskut = bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu;
      this.bhfuvhyftwmtzjuykhj = this.bjwiiolnicrdwwyuetv();
      int var3 = var2 + this.bhfuvhyftwmtzjuykhj;
      if (this.bqsfqrvzqntlwsxbczs()) {
         for (bvgzgwrclrwtmyyzdmz var5 : this.bxhlusesrxwgzhvyfwg) {
            if (var5.byujcccqxqocacdifvs()) {
               var3 += var5.bcbqlqxprgilaoyqcgq(var1, var3);
            }
         }
      }

      this.bfvfuwtpvvswhxkmedd = var3 - var2;
      return this.bfvfuwtpvvswhxkmedd;
   }

   public final void bqvfnbleutdmpguxhqn(class_332 var1, class_327 var2, int var3, int var4) {
      if (this.byujcccqxqocacdifvs()) {
         this.bfxqezogxjgsojjjzvw(var1, var2, var3, var4);
         if (this.bqsfqrvzqntlwsxbczs()) {
            boolean var5 = this.bbmuotknuyliutayajf();
            if (var5) {
               bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(
                  var1, this.x, this.y + this.bhfuvhyftwmtzjuykhj, this.bwubobsbbfussgcskut, this.bunynvlmtnfbynacpcf() - this.bhfuvhyftwmtzjuykhj
               );
            }

            for (bvgzgwrclrwtmyyzdmz var7 : this.bxhlusesrxwgzhvyfwg) {
               var7.bqvfnbleutdmpguxhqn(var1, var2, var3, var4);
            }

            if (var5) {
               bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
            }
         }
      }
   }

   public boolean bdmvtagzavpyabgrtov(int var1, int var2, int var3) {
      if (!this.byujcccqxqocacdifvs()) {
         return false;
      } else if (this.bbmuotknuyliutayajf()
         && !bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
            var1, var2, this.x, this.y + this.bhfuvhyftwmtzjuykhj, this.bwubobsbbfussgcskut, this.bunynvlmtnfbynacpcf() - this.bhfuvhyftwmtzjuykhj
         )) {
         return false;
      } else {
         if (this.bqsfqrvzqntlwsxbczs()) {
            for (bvgzgwrclrwtmyyzdmz var5 : this.bxhlusesrxwgzhvyfwg) {
               if (var5.bdmvtagzavpyabgrtov(var1, var2, var3)) {
                  return true;
               }
            }
         }

         if (!this.bdratrbhkavtflktchi(var1, var2)) {
            return false;
         } else {
            if (var3 == 1) {
               com.bulletclient.client.module.setting.bssjifcbliuubueddkh var6 = this.baglgqsvrgymlpkjrmm();
               if (var6 != null) {
                  var6.bobwzwehhhdsnmvhjhg();
                  bmwotcneisoiblmrzis.tick();
                  return true;
               }
            }

            return this.bylqppvrivjcegolaag(var1, var2, var3);
         }
      }
   }

   protected com.bulletclient.client.module.setting.bssjifcbliuubueddkh baglgqsvrgymlpkjrmm() {
      return null;
   }

   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      return true;
   }

   public void bjuvotlyyzjjymyspgr() {
      for (bvgzgwrclrwtmyyzdmz var2 : this.bxhlusesrxwgzhvyfwg) {
         var2.bjuvotlyyzjjymyspgr();
      }
   }

   public void bgwhohbsujpuiemlvcw(int var1, int var2) {
      for (bvgzgwrclrwtmyyzdmz var4 : this.bxhlusesrxwgzhvyfwg) {
         var4.bgwhohbsujpuiemlvcw(var1, var2);
      }
   }

   public boolean bkctflqpmnptkckehdv(int var1, int var2, double var3) {
      if (this.byujcccqxqocacdifvs() && this.bqsfqrvzqntlwsxbczs()) {
         for (bvgzgwrclrwtmyyzdmz var6 : this.bxhlusesrxwgzhvyfwg) {
            if (var6.bkctflqpmnptkckehdv(var1, var2, var3)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean bcyeaqzclempixplgps(int var1) {
      return false;
   }

   public boolean bemadpbezbjpanvlflj(String var1) {
      return false;
   }

   public final bvgzgwrclrwtmyyzdmz bwhkeubfxxvlrrnioru(int var1, int var2) {
      if (!this.byujcccqxqocacdifvs()) {
         return null;
      } else {
         if (this.bqsfqrvzqntlwsxbczs()
            && (
               !this.bbmuotknuyliutayajf()
                  || bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
                     var1, var2, this.x, this.y + this.bhfuvhyftwmtzjuykhj, this.bwubobsbbfussgcskut, this.bunynvlmtnfbynacpcf() - this.bhfuvhyftwmtzjuykhj
                  )
            )) {
            for (bvgzgwrclrwtmyyzdmz var4 : this.bxhlusesrxwgzhvyfwg) {
               bvgzgwrclrwtmyyzdmz var5 = var4.bwhkeubfxxvlrrnioru(var1, var2);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return this.bdratrbhkavtflktchi(var1, var2) && !(this instanceof bupjcdexpmkvgzzrtxp) ? this : null;
      }
   }

   public boolean bdratrbhkavtflktchi(int var1, int var2) {
      return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj);
   }

   public int bhwugwsoizbmvdpnluv() {
      return this.bfvfuwtpvvswhxkmedd;
   }

   public int bunynvlmtnfbynacpcf() {
      return this.bfvfuwtpvvswhxkmedd;
   }

   public int bpsjhrnpskioxoihela() {
      return this.x;
   }

   public int bydprjhlgupahcdbgqu() {
      return this.y;
   }
}
