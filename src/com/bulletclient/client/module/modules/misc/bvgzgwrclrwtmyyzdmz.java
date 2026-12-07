package com.bulletclient.client.module.modules.misc;

import com.bulletclient.client.util.bcjvirxqexlbxrxpcub;
import com.bulletclient.client.util.bsamtmpwrguqsegwtkw;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_410;
import net.minecraft.class_437;

public class bvgzgwrclrwtmyyzdmz extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzeniahicmhpkhtwgey = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Clear Chat", false)
   );
   private final bcjvirxqexlbxrxpcub.bkctflqpmnptkckehdv btnhunzkvaytqoaiwyr = new bcjvirxqexlbxrxpcub.bkctflqpmnptkckehdv();

   public bvgzgwrclrwtmyyzdmz() {
      super(
         "Panic",
         "Ask before uninstalling Bullet; Minecraft stays open",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bxlrbwggitbjmynjyzm(297);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      if (!this.bxlmatrogqhhngijwkl.method_18854()) {
         this.bxlmatrogqhhngijwkl.execute(this::bhgjjcdrhfsokewdtvg);
      } else {
         this.bhgjjcdrhfsokewdtvg();
      }
   }

   private void bhgjjcdrhfsokewdtvg() {
      this.setEnabled(false);
      if (!com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkdporegnfjkznfmbuu()) {
         long var1 = this.btnhunzkvaytqoaiwyr.request();
         if (var1 != 0L) {
            class_437 var3 = this.bxlmatrogqhhngijwkl.field_1755;
            String var4 = "Minecraft will stay open. Bullet will stop permanently in this game. Its installation file will be removed if Windows permits; settings and licenses will be kept.";

            try {
               this.bxlmatrogqhhngijwkl.method_1507(new bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(var1, var3, var4));
            } catch (RuntimeException var6) {
               this.btnhunzkvaytqoaiwyr.bhuxhnxxrbwerwqeisb(var1);
               throw var6;
            }
         }
      }
   }

   private void benumylyzzmtucdkghr(long var1, boolean var3) {
      if (!(this.bxlmatrogqhhngijwkl.field_1755 instanceof bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var4 && var4.bmxshqtrjvpqaejejnp == var1)) {
         this.btnhunzkvaytqoaiwyr.bhuxhnxxrbwerwqeisb(var1);
      } else if (this.btnhunzkvaytqoaiwyr.bhzjqmuuyhkwsalolld(var1)) {
         boolean var6 = this.btnhunzkvaytqoaiwyr.bssjifcbliuubueddkh(var1, var3);
         if (!var6) {
            this.bxlmatrogqhhngijwkl.method_1507(var4.busyiqeziaqcnsajnhm);
         } else {
            this.bxlmatrogqhhngijwkl.method_1507(null);
            if (!com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
               && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkdporegnfjkznfmbuu()) {
               bsamtmpwrguqsegwtkw.begin();
               com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
                  .byudropmznhzihcmxjt()
                  .whenComplete((var0, var1x) -> bsamtmpwrguqsegwtkw.bunsbqrjerpffpbsjyq(var1x == null && var0 != null && var0.confirmed()));
               if (this.bzeniahicmhpkhtwgey.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1705 != null) {
                  this.bxlmatrogqhhngijwkl.field_1705.method_1743().method_1808(false);
               }
            }
         }
      }
   }

   public void bdjupldcmlnfbzddspb() {
      this.btnhunzkvaytqoaiwyr.bqkygwxqiuclgvfqitn();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return null;
   }

   @Override
   protected boolean bpsbszsfilaibrjmqxe() {
      return false;
   }

   private final class bkctflqpmnptkckehdv extends class_410 {
      private final long bmxshqtrjvpqaejejnp;
      private final class_437 busyiqeziaqcnsajnhm;

      private bkctflqpmnptkckehdv(long var2, class_437 var4, String var5) {
         super(
            var3 -> bvgzgwrclrwtmyyzdmz.this.benumylyzzmtucdkghr(var2, var3),
            class_2561.method_43470("Uninstall Bullet?"),
            class_2561.method_43470(var5),
            class_2561.method_43470("Uninstall Bullet").method_27692(class_124.field_1061),
            class_2561.method_43470("Cancel")
         );
         this.bmxshqtrjvpqaejejnp = var2;
         this.busyiqeziaqcnsajnhm = var4;
      }

      protected void method_56131() {
         this.method_48265(this.field_61003);
      }

      public void method_25419() {
         bvgzgwrclrwtmyyzdmz.this.benumylyzzmtucdkghr(this.bmxshqtrjvpqaejejnp, false);
      }

      public void method_25432() {
         bvgzgwrclrwtmyyzdmz.this.btnhunzkvaytqoaiwyr.bhuxhnxxrbwerwqeisb(this.bmxshqtrjvpqaejejnp);
         super.method_25432();
      }

      public boolean method_25421() {
         return false;
      }
   }
}
