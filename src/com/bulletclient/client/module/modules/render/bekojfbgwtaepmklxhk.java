package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.buildzptucejjuytrjl;
import com.bulletclient.client.util.bkjwewaphxamcjcnghe;
import java.util.LinkedHashMap;
import net.minecraft.class_1657;
import net.minecraft.class_2561;

public final class bekojfbgwtaepmklxhk extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bswcfixslefinzxflog = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Output", "Chat", "Chat", "HUD", "Both")
   );
   private final bkjwewaphxamcjcnghe beuhbwfkyaakdwcrtja = new bkjwewaphxamcjcnghe();

   private bekojfbgwtaepmklxhk() {
      super(
         "VisualRange",
         "Notifies when players enter or leave loaded render range",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      throw new UnsupportedOperationException("Retired module");
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
   }

   public void bahraerkqpwqtvjctou() {
      if (!this.blnkycjhotsdbmeggss()
         || !this.beuhbwfkyaakdwcrtja
            .bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562(), this.bxlmatrogqhhngijwkl.field_1724)) {
         this.bobwzwehhhdsnmvhjhg();
      } else if (this.bswcfixslefinzxflog.bzasaihdbjxonxhsoky("Chat")) {
         buildzptucejjuytrjl.bsnsgoscledcgljnroo(this);
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.method_1562() != null) {
         LinkedHashMap var1 = new LinkedHashMap();

         for (class_1657 var3 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (var3 != this.bxlmatrogqhhngijwkl.field_1724 && !var3.method_31481()) {
               var1.put(var3.method_5667(), var3.method_7334().name());
            }
         }

         for (bkjwewaphxamcjcnghe.bkctflqpmnptkckehdv var7 : this.beuhbwfkyaakdwcrtja
            .bkctflqpmnptkckehdv(
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bxlmatrogqhhngijwkl.method_1562(),
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1724.method_5667(),
               var1
            )) {
            String var4 = String.join(", ", var7.names());
            if (var7.total() > var7.names().size()) {
               var4 = var4 + " (+" + (var7.total() - var7.names().size()) + " more)";
            }

            String var5 = var4 + (var7.entered() ? " entered render range" : " left render range");
            if (!this.bswcfixslefinzxflog.bzasaihdbjxonxhsoky("HUD")) {
               this.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470("[VisualRange] " + var5), false);
            }

            if (!this.bswcfixslefinzxflog.bzasaihdbjxonxhsoky("Chat")) {
               buildzptucejjuytrjl.bkctflqpmnptkckehdv(this, "VisualRange", var5, var7.entered() ? 7526043 : 15309682);
            }
         }
      } else {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.beuhbwfkyaakdwcrtja.bobwzwehhhdsnmvhjhg();
      buildzptucejjuytrjl.bsnsgoscledcgljnroo(this);
   }
}
