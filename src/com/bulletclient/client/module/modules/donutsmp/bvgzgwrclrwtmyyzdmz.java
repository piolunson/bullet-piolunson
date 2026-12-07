package com.bulletclient.client.module.modules.donutsmp;

import net.minecraft.class_437;

public final class bvgzgwrclrwtmyyzdmz extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final com.bulletclient.client.util.exploration.brtrqdjaojhkiehriqq bubhagwujhedoiqcabz = new com.bulletclient.client.util.exploration.brtrqdjaojhkiehriqq();

   public bvgzgwrclrwtmyyzdmz() {
      super(
         "ExploredMap",
         "Record received terrain and local findings. Unverified coordinates are session-only",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
   }

   private boolean bokimfcussvjxalrpgh() {
      return this.bubhagwujhedoiqcabz.bprnrggxkjavxdbroxw(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562());
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.baujssbvnzajnkdgfwt(this.bokimfcussvjxalrpgh());
   }

   public void bnpbngavmlsnsdhlewc() {
      boolean var1 = this.bokimfcussvjxalrpgh();
      if (this.blnkycjhotsdbmeggss()) {
         com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.bjxdqckuiesknxsfats(var1);
      } else if (com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.bzczwtgioeqvyxrgpkr()) {
         com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.bhuxhnxxrbwerwqeisb();
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.bhuxhnxxrbwerwqeisb();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.buhxkzawoxbsnmuqejs().status();
   }

   @Override
   public String bzmveneirjkmrmmpmil() {
      return this.bokimfcussvjxalrpgh() ? "Verified" : "Session";
   }

   public void bhlwkrzpjewtpletlwv() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.method_1562() != null) {
         this.bubhagwujhedoiqcabz.bmxhdmsyyewusypwexs(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562());
         this.bnpbngavmlsnsdhlewc();
      }
   }

   public void bgslahrjvocvtyctelt() {
      this.bubhagwujhedoiqcabz.bobwzwehhhdsnmvhjhg();
      this.bnpbngavmlsnsdhlewc();
   }

   public void bvvjsfohvxmiundfxqx(class_437 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         if (!this.blnkycjhotsdbmeggss()) {
            this.setEnabled(true);
         }

         com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.baujssbvnzajnkdgfwt(this.bokimfcussvjxalrpgh());
         this.bxlmatrogqhhngijwkl.method_1507(new com.bulletclient.client.ui.btewvctgzwuxdhjclwb(var1));
      }
   }

   public void bsryopygqrugauhguwi() {
      com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.bzapuqxvybvksvnahhy();
   }
}
