package com.bulletclient.client.module.modules.combat.mace;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_3489;
import net.minecraft.class_7923;

public abstract class bhchzcpptyvoksmewkr extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final String blaxcklfbvbhwhvdtoy;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bstsfvwfytynjfytqqw = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Visible", true)
   );
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bimxswmbhthiviidnco = this.add(
      new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Delay", 1.0, 2.0, 0.0, 10.0, true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bfzoqyqkwjwowpgvopy = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Return Timing", "Responsive", "Responsive", "Delayed")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bisputrkfzoutxcwmmy = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Return To", "Original", "Original", "Sword", "None")
   );
   private final com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm bnfgxatdjujqywrlqyn;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw[] borbsaoycrcnrfpurks = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw[9];

   protected bhchzcpptyvoksmewkr(String var1, String var2, String var3) {
      this(var1, var2, var3, true);
   }

   protected bhchzcpptyvoksmewkr(String var1, String var2, String var3, boolean var4) {
      super(
         var1,
         var3 + (var4 ? ". Hotbar whitelist applies to source and weapon slots" : ""),
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MACE,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.blaxcklfbvbhwhvdtoy = var2;
      this.bisputrkfzoutxcwmmy.bfxqezogxjgsojjjzvw(() -> !this.bzglranoehlkxfhcudg());
      this.bfzoqyqkwjwowpgvopy.bfxqezogxjgsojjjzvw(() -> !this.buppfnhwehxvcvpwlnx());
      this.bimxswmbhthiviidnco.bfxqezogxjgsojjjzvw(() -> !this.buppfnhwehxvcvpwlnx() && !this.bhcylizljqhyrlgszft());
      this.bnfgxatdjujqywrlqyn = var4 ? this.add(new com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm("Item Whitelist")) : null;
      if (var4) {
         for (int var5 = 0; var5 < this.borbsaoycrcnrfpurks.length; var5++) {
            this.borbsaoycrcnrfpurks[var5] = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hotbar Slot " + (var5 + 1), true));
         }
      }
   }

   @Override
   public String bdfnjbzvbabjyfsolbg() {
      return this.blaxcklfbvbhwhvdtoy;
   }

   @Override
   public boolean bvdixwcecgjwapagaoh() {
      return !this.bstsfvwfytynjfytqqw.bmwcsftxhkayxvxszyk();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.brgxaqvuhsmygaheubw();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.brgxaqvuhsmygaheubw();
   }

   public final boolean bdweqfedteebsuatzjt(class_1799 var1) {
      if (var1 == null) {
         return false;
      } else if (this.bnfgxatdjujqywrlqyn == null) {
         return true;
      } else {
         class_2960 var2 = class_7923.field_41178.method_10221(var1.method_7909());
         return this.bnfgxatdjujqywrlqyn.bfiabldqeypceaupexb().isEmpty() || var2 != null && this.bnfgxatdjujqywrlqyn.bxchgglfuquhpchhwhf(var2.method_12832());
      }
   }

   public boolean bogltrkimytylbnqqve(int var1) {
      return var1 >= 0
         && var1 < this.borbsaoycrcnrfpurks.length
         && (this.borbsaoycrcnrfpurks[var1] == null || this.borbsaoycrcnrfpurks[var1].bmwcsftxhkayxvxszyk());
   }

   public int bbxilequnpgufkjwlvr() {
      return !this.buppfnhwehxvcvpwlnx() && !this.bhcylizljqhyrlgszft()
         ? ThreadLocalRandom.current().nextInt((int)this.bimxswmbhthiviidnco.bssqwvmfvyzmqkwuelc(), (int)this.bimxswmbhthiviidnco.bvxiifkhmtbttqinsio() + 1)
         : 0;
   }

   private boolean bhcylizljqhyrlgszft() {
      return this.bfzoqyqkwjwowpgvopy.bzasaihdbjxonxhsoky("Responsive");
   }

   protected boolean bzglranoehlkxfhcudg() {
      return false;
   }

   protected boolean buppfnhwehxvcvpwlnx() {
      return false;
   }

   public boolean bmiryougixkeffkptzj() {
      return this.bzglranoehlkxfhcudg() || !this.bisputrkfzoutxcwmmy.bzasaihdbjxonxhsoky("None");
   }

   public int bwtmjyoodldjlwlvais(int var1) {
      if (this.bzglranoehlkxfhcudg()) {
         return var1;
      } else {
         if (this.bisputrkfzoutxcwmmy.bzasaihdbjxonxhsoky("Sword") && this.bxlmatrogqhhngijwkl.field_1724 != null) {
            for (int var2 = 0; var2 < 9; var2++) {
               if (this.bogltrkimytylbnqqve(var2) && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2).method_31573(class_3489.field_42611)) {
                  return var2;
               }
            }
         }

         return var1;
      }
   }

   public final String bbixakrnafnymyfwsat() {
      StringBuilder var1 = new StringBuilder();

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var3 : this.brunfjlqjtmxsooqzzx()) {
         if (this.bfxqezogxjgsojjjzvw(var3)) {
            var1.append(var3.id()).append('=').append(var3.brlqdiqbzxptcpxnwgb()).append(';');
         }
      }

      return var1.toString();
   }

   protected boolean bfxqezogxjgsojjjzvw(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1) {
      return true;
   }
}
