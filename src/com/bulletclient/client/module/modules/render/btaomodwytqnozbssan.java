package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.balwrixlgbbrjfkglna;
import com.bulletclient.client.util.bgchnprwtirmjdwzuhn;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bhjfvyxsgudcgswdbor;
import com.bulletclient.client.util.brlqdiqbzxptcpxnwgb;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;

public final class btaomodwytqnozbssan extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static btaomodwytqnozbssan bgebnkqnjmgdtaedlao;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmoqlzifszydhkiaoqe = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Players", "Self", "Self", "Everyone")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw boxbojmkivgydvqqfod = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Preset", "Lens", bhjfvyxsgudcgswdbor.bjmgdewlwmelijbjdhk())
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byeutjvvipddfkiyxfw = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Radius", "radius", 1.5, 0.5, 2.5, false, 0.1)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnjxqgoglqcyqctzwsc = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Width", "width", 1.0, 0.05, 1.5, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bprsqzpnrwxxdyfjarn = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Distortion", "strength", 2.0, 0.1, 2.0, false, 0.1),
      () -> bhjfvyxsgudcgswdbor.bwjlffzemnhnupsisbb(bhjfvyxsgudcgswdbor.bhapaoucoksdlnuxexu(this.boxbojmkivgydvqqfod.bftnhtyrririhlmzfns()))
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfzwnyppszzxjvsgrwx = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Expand (ms)", "expand_ms", 800.0, 100.0, 800.0, true, 25.0)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzhsafljvduosjjijet = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fade (ms)", "fade_ms", 1500.0, 200.0, 1500.0, true, 25.0)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfqsrwrpywlovhgmqyg = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Theme Sync", "theme_sync", true)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bmdfhcjyzqxkalfrpbm = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Color", "color", 0.565F, 0.42F, 1.0F)
   );
   private final Map<UUID, btaomodwytqnozbssan.benumylyzzmtucdkghr> bttthdajoizugbullaw = new HashMap();
   private final ArrayDeque<btaomodwytqnozbssan.bfxqezogxjgsojjjzvw> bnjgabrcbuqgragljrt = new ArrayDeque();
   private Object bqvfnbleutdmpguxhqn;

   public btaomodwytqnozbssan() {
      super(
         "Jump Circle",
         "Refractive shockwaves at real player takeoffs",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bgebnkqnjmgdtaedlao = this;
   }

   public static btaomodwytqnozbssan bthmcikbbyjmkgxyjgw() {
      return bgebnkqnjmgdtaedlao;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bupjcdexpmkvgzzrtxp();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bupjcdexpmkvgzzrtxp();
      bgchnprwtirmjdwzuhn.close();
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bttthdajoizugbullaw.clear();
      this.bnjgabrcbuqgragljrt.clear();
      this.bqvfnbleutdmpguxhqn = this.bxlmatrogqhhngijwkl.field_1687;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != this.bqvfnbleutdmpguxhqn) {
         this.bupjcdexpmkvgzzrtxp();
      }

      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         HashSet var1 = new HashSet();

         for (class_1657 var3 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (var3.method_5805()
               && !var3.method_31481()
               && (!this.bmoqlzifszydhkiaoqe.bzasaihdbjxonxhsoky("Self") || var3 == this.bxlmatrogqhhngijwkl.field_1724)) {
               var1.add(var3.method_5667());
               class_243 var4 = var3.method_73189();
               btaomodwytqnozbssan.benumylyzzmtucdkghr var5 = (btaomodwytqnozbssan.benumylyzzmtucdkghr)this.bttthdajoizugbullaw.get(var3.method_5667());
               this.bttthdajoizugbullaw
                  .put(
                     var3.method_5667(),
                     new btaomodwytqnozbssan.benumylyzzmtucdkghr(!var3.method_24828() && var5 != null ? var5.feet : var4, var3.method_24828())
                  );
               if (var5 != null
                  && var5.grounded
                  && !var3.method_24828()
                  && var4.method_1025(var5.feet) < 16.0
                  && (var4.field_1351 - var5.feet.field_1351 > 0.02 || var3.method_18798().field_1351 > 0.0)) {
                  int var6 = this.bfqsrwrpywlovhgmqyg.bmwcsftxhkayxvxszyk()
                     ? bxlrbwggitbjmynjyzm.accent()
                     : 0xFF000000
                        | Math.round(this.bmdfhcjyzqxkalfrpbm.bpvqghyyqcbnbqxnzhb() * 255.0F) << 16
                        | Math.round(this.bmdfhcjyzqxkalfrpbm.bdbvqfgrrnlykvtdejv() * 255.0F) << 8
                        | Math.round(this.bmdfhcjyzqxkalfrpbm.bceshbgawqaxmizvrdy() * 255.0F);
                  class_243 var7 = this.brjmflnnuwtobramjjj(var5.feet);
                  this.bnjgabrcbuqgragljrt
                     .addLast(
                        new btaomodwytqnozbssan.bfxqezogxjgsojjjzvw(
                           var7,
                           System.nanoTime(),
                           this.byeutjvvipddfkiyxfw.bhjfvyxsgudcgswdbor(),
                           this.bnjxqgoglqcyqctzwsc.bhjfvyxsgudcgswdbor(),
                           this.bprsqzpnrwxxdyfjarn.bhjfvyxsgudcgswdbor(),
                           this.bfzwnyppszzxjvsgrwx.bhjfvyxsgudcgswdbor(),
                           this.bzhsafljvduosjjijet.bhjfvyxsgudcgswdbor(),
                           var6,
                           bhjfvyxsgudcgswdbor.bhapaoucoksdlnuxexu(this.boxbojmkivgydvqqfod.bftnhtyrririhlmzfns())
                        )
                     );

                  while (this.bnjgabrcbuqgragljrt.size() > 256) {
                     this.bnjgabrcbuqgragljrt.removeFirst();
                  }
               }
            }
         }

         this.bttthdajoizugbullaw.keySet().retainAll(var1);
         this.btewvctgzwuxdhjclwb(System.nanoTime());
      } else {
         this.bupjcdexpmkvgzzrtxp();
      }
   }

   private void btewvctgzwuxdhjclwb(long var1) {
      this.bnjgabrcbuqgragljrt.removeIf(var2 -> (var1 - var2.born) / 1000000.0 > var2.expand + var2.fade);
   }

   private class_243 brjmflnnuwtobramjjj(class_243 var1) {
      class_2338 var2 = class_2338.method_49638(var1);
      double var3 = var1.field_1352 - var2.method_10263();
      double var5 = var1.field_1350 - var2.method_10260();
      double var7 = Double.NEGATIVE_INFINITY;

      for (int var9 = var2.method_10264() + 1; var9 >= var2.method_10264() - 2; var9--) {
         class_2338 var10 = new class_2338(var2.method_10263(), var9, var2.method_10260());
         class_2680 var11 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(var10);

         for (class_238 var13 : var11.method_26220(this.bxlmatrogqhhngijwkl.field_1687, var10).method_1090()) {
            if (!(var3 < var13.field_1323) && !(var3 > var13.field_1320) && !(var5 < var13.field_1321) && !(var5 > var13.field_1324)) {
               double var14 = var9 + var13.field_1325;
               boolean var16 = Math.abs(var14 - var1.field_1351) <= 0.01;
               boolean var17 = var11.method_27852(class_2246.field_10477) && var14 >= var1.field_1351 - 0.01 && var14 <= var1.field_1351 + 0.13;
               if ((var16 || var17) && var14 > var7) {
                  var7 = var14;
               }
            }
         }
      }

      return new class_243(var1.field_1352, (var7 == Double.NEGATIVE_INFINITY ? var1.field_1351 : var7) + 0.01, var1.field_1350);
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      List var2 = this.bcudvbdttacvnqiwvuu(false);
      if (!var2.isEmpty()) {
         boolean var3 = bgcwxjkavapwgrndxbe.bbhfrprvqiqlkbkfkru();
         bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(false);

         try {
            for (btaomodwytqnozbssan.bkctflqpmnptkckehdv var5 : var2) {
               balwrixlgbbrjfkglna.bkctflqpmnptkckehdv(
                  var1.matrices(),
                  var1.consumers(),
                  var5.center,
                  bhjfvyxsgudcgswdbor.bxjghkznnnepmfnhrcp(var5.preset),
                  var5.motion.radius(),
                  var5.motion.thickness(),
                  var5.motion.alpha(),
                  var5.progress,
                  var5.color
               );
            }
         } finally {
            bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var3);
         }
      }
   }

   public List<btaomodwytqnozbssan.bkctflqpmnptkckehdv> frames() {
      return this.bcudvbdttacvnqiwvuu(true);
   }

   private List<btaomodwytqnozbssan.bkctflqpmnptkckehdv> bcudvbdttacvnqiwvuu(boolean var1) {
      if (this.bxlmatrogqhhngijwkl.field_1687 != this.bqvfnbleutdmpguxhqn) {
         this.bupjcdexpmkvgzzrtxp();
      }

      long var2 = System.nanoTime();
      this.btewvctgzwuxdhjclwb(var2);
      ArrayList var4 = new ArrayList(this.bnjgabrcbuqgragljrt.size());
      Iterator var5 = this.bnjgabrcbuqgragljrt.descendingIterator();

      while (var5.hasNext()) {
         btaomodwytqnozbssan.bfxqezogxjgsojjjzvw var6 = (btaomodwytqnozbssan.bfxqezogxjgsojjjzvw)var5.next();
         if (bhjfvyxsgudcgswdbor.bwjlffzemnhnupsisbb(var6.preset) == var1) {
            brlqdiqbzxptcpxnwgb.bkctflqpmnptkckehdv var7 = brlqdiqbzxptcpxnwgb.bqvfnbleutdmpguxhqn(
               (var2 - var6.born) / 1000000.0, var6.radius, var6.width, var6.strength, var6.expand, var6.fade
            );
            if (var7.radius() > 0.001 && var7.alpha() > 0.001) {
               var4.add(
                  new btaomodwytqnozbssan.bkctflqpmnptkckehdv(
                     var6.center, var7, var6.color, var6.preset, (float)Math.clamp((var2 - var6.born) / 1000000.0 / (var6.expand + var6.fade), 0.0, 1.0)
                  )
               );
            }

            if (var4.size() == 12) {
               break;
            }
         }
      }

      Collections.reverse(var4);
      return var4;
   }

   private record benumylyzzmtucdkghr(class_243 feet, boolean grounded) {
   }

   private record bfxqezogxjgsojjjzvw(
      class_243 center, long born, double radius, double width, double strength, double expand, double fade, int color, int preset
   ) {
   }

   public record bkctflqpmnptkckehdv(class_243 center, brlqdiqbzxptcpxnwgb.bkctflqpmnptkckehdv motion, int color, int preset, float progress) {
      public bkctflqpmnptkckehdv(class_243 var1, brlqdiqbzxptcpxnwgb.bkctflqpmnptkckehdv var2, int var3) {
         this(var1, var2, var3, 0, 0.0F);
      }
   }
}
