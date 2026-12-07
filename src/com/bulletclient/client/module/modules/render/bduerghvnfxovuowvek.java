package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.bfbtcioyyxfaftizqqf;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bxrvlhdblkyivcucihw;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_9779;

public class bduerghvnfxovuowvek extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bduerghvnfxovuowvek bansbhaepnyhhywzkhq;
   private static final float bzxocrcyhfyvtflqqia = 0.85F;
   private static final float bvqzwrwspvowguntext = 6.0F;
   private static final int bntppsprqdlpvaxycbh = 9;
   private static final int byitkwinfxrcuupiqxi = 3;
   private static final Comparator<com.bulletclient.client.module.bvvjsfohvxmiundfxqx> byxxdhxmbxfwejnfukw = Comparator.comparing(
      bduerghvnfxovuowvek::bduerghvnfxovuowvek, String.CASE_INSENSITIVE_ORDER
   );
   private static final Comparator<bduerghvnfxovuowvek.benumylyzzmtucdkghr> bmyqilzkixmtizhfpms = Comparator.comparing(
      bduerghvnfxovuowvek.benumylyzzmtucdkghr::name, String.CASE_INSENSITIVE_ORDER
   );
   private static final Comparator<bduerghvnfxovuowvek.benumylyzzmtucdkghr> bynhnngjgdzjqqarrln = Comparator.comparingInt(
         bduerghvnfxovuowvek.benumylyzzmtucdkghr::width
      )
      .reversed();
   private static final int bbeurmqvzjwtvspnfwc = 4;
   private static final double bukskjvovcmsbfeapub = 10.0;
   private static final int bdespvxysepdiedpzkl = 4;
   private final Map<com.bulletclient.client.module.bvvjsfohvxmiundfxqx, bduerghvnfxovuowvek.bkctflqpmnptkckehdv> bmfhgvihwfyotpalxat = new HashMap();
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw beihdpnibjermuexaaf = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Corner", "Top Right", "Top Right", "Top Left", "Bottom Right", "Bottom Left")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bblvixacplnfffppnnp = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Sort", "Length", "Length", "Alphabetical")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bfucaqqvjrlooixwcve = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Animation", "Slide", "Slide", "Fade", "None")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bygtpjtxxmcheeenmxo = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Backdrop", "Background", "None", "Background", "Outline", "Both")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhitoinwwpomoxsnloz = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 1.0, 0.5, 2.0, false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmiailxafbrrnaxoiwi = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Color Mode", "Gradient", "Gradient", "Static", "Category", "Chroma")
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bwsiqindurycnvasifo = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Color", 0.0F, 1.0F, 0.0F),
      () -> this.bmiailxafbrrnaxoiwi.bzasaihdbjxonxhsoky("Static") || this.bmiailxafbrrnaxoiwi.bzasaihdbjxonxhsoky("Chroma")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw betfanofqiljduteunm = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notifications", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjcvamfixslezpsfzcw = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Show HUD Modules", "show_hud_modules", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcgcluvrwvxxgajvysc = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("HUD X Offset", "hud_offset_x", 0.0, -4096.0, 4096.0, false, 0.25), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqvtotsypdzyfxeiuqq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("HUD Y Offset", "hud_offset_y", 0.0, -2160.0, 2160.0, false, 0.25), () -> false
   );
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp btygsjvwumgpcunhxto = new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
      this.bcgcluvrwvxxgajvysc, this.bqvtotsypdzyfxeiuqq, this.bhitoinwwpomoxsnloz
   );

   private static String bxdqzobyltkxlokvcvp(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      String var1 = var0.bzmveneirjkmrmmpmil();
      return var1 == null ? "" : var1.strip();
   }

   private static int bkctflqpmnptkckehdv(class_327 var0, int var1, String var2) {
      return var1 + (var2.isEmpty() ? 0 : 3 + (int)Math.ceil(var0.method_1727(var2) * 0.85F));
   }

   private static Comparator<com.bulletclient.client.module.bvvjsfohvxmiundfxqx> bkctflqpmnptkckehdv(class_327 var0) {
      return Comparator.comparingInt(var1 -> bkctflqpmnptkckehdv(var0, var0.method_1727(bduerghvnfxovuowvek(var1)), bxdqzobyltkxlokvcvp(var1))).reversed();
   }

   private static String bduerghvnfxovuowvek(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      return com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var0.bbmhjtpwzmcvrguvfwy());
   }

   private static bduerghvnfxovuowvek.benumylyzzmtucdkghr bkctflqpmnptkckehdv(class_327 var0, com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1) {
      String var2 = bduerghvnfxovuowvek(var1);
      String var3 = bxdqzobyltkxlokvcvp(var1);
      int var4 = var0.method_1727(var2);
      return new bduerghvnfxovuowvek.benumylyzzmtucdkghr(var1, var2, var3, var4, bkctflqpmnptkckehdv(var0, var4, var3));
   }

   private static boolean barmyywqevseuzkmjfd(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      return !(
         var0 instanceof com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var1
            && var1.bgpglwpfuqryfwhmwcz() != null
            && !var1.bgpglwpfuqryfwhmwcz().bmwcsftxhkayxvxszyk()
      );
   }

   @Override
   public com.bulletclient.client.ui.bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      return this.btygsjvwumgpcunhxto;
   }

   public bduerghvnfxovuowvek() {
      super(
         "ModuleList",
         "Shows the enabled modules in a screen corner",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bansbhaepnyhhywzkhq = this;
      this.bjcvamfixslezpsfzcw.bsyfbbcmziiejvzepzp(true);
      this.setEnabled(true);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bmfhgvihwfyotpalxat.clear();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bmfhgvihwfyotpalxat.clear();
   }

   public static long bitknbpkbmwvnlbxmcb() {
      return 160L;
   }

   public static float bxajiwxjcwuknutexoc() {
      return 6.0F;
   }

   public static boolean bcegkuhgrmydzajylsm() {
      return bansbhaepnyhhywzkhq == null || bansbhaepnyhhywzkhq.betfanofqiljduteunm.bmwcsftxhkayxvxszyk();
   }

   public static boolean byausphvnjwclqgiiyh() {
      return bcegkuhgrmydzajylsm();
   }

   public static long blwntgtyuuprdfvuvpw() {
      return 5000L;
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      class_327 var3 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(6.0F, (float)this.bhitoinwwpomoxsnloz.bhjfvyxsgudcgswdbor());
      if (var3 != null) {
         HashSet var4 = new HashSet();

         for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var6 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
            .bzcgqmklwfcuxwwhrfq()) {
            if (this.bgqurtxjxahwllrsdlj(var6) && var6.bevhdrdxcaanqqemhim()) {
               var4.add(var6);
            }
         }

         this.bmfhgvihwfyotpalxat.keySet().removeIf(var1x -> !this.bgqurtxjxahwllrsdlj(var1x));
         long var36 = com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bqbzgavkvbetmivgtsf();
         boolean var7 = !this.bfucaqqvjrlooixwcve.bzasaihdbjxonxhsoky("None");
         if (!var7) {
            this.bmfhgvihwfyotpalxat.clear();
         }

         if (var7) {
            for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var9 : var4) {
               this.bmfhgvihwfyotpalxat.computeIfAbsent(var9, var0 -> new bduerghvnfxovuowvek.bkctflqpmnptkckehdv());
            }

            this.bmfhgvihwfyotpalxat.entrySet().removeIf(var3x -> {
               boolean var4x = var4.contains(var3x.getKey());
               bduerghvnfxovuowvek.bkctflqpmnptkckehdv var5 = (bduerghvnfxovuowvek.bkctflqpmnptkckehdv)var3x.getValue();
               var5.btvzvrmistnwckomkrk = var5.bommznvucmaywnmexkr.bkctflqpmnptkckehdv(var4x, var36, bitknbpkbmwvnlbxmcb());
               return !var4x && var5.btvzvrmistnwckomkrk <= 0.0F;
            });
         }

         Object var37 = new ArrayList();

         for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var10 : var7 ? this.bmfhgvihwfyotpalxat.keySet() : var4) {
            var37.add(bkctflqpmnptkckehdv(var3, var10));
         }

         if (var37.isEmpty() && this.btygsjvwumgpcunhxto.bemlzyvwkqlkwzispbo) {
            var37.add(bkctflqpmnptkckehdv(var3, this));
         }

         if (var37.isEmpty()) {
            this.btygsjvwumgpcunhxto.brtrqdjaojhkiehriqq(0, 0, 0, 0);
         } else {
            var37.sort(this.bblvixacplnfffppnnp.bzasaihdbjxonxhsoky("Alphabetical") ? bmyqilzkixmtizhfpms : bynhnngjgdzjqqarrln);
            float var39 = (float)this.bhitoinwwpomoxsnloz.bhjfvyxsgudcgswdbor();
            int var40 = (int)(var1.method_51421() / var39);
            int var11 = (int)(var1.method_51443() / var39);
            boolean var12 = this.beihdpnibjermuexaaf.bftnhtyrririhlmzfns().endsWith("Right");
            boolean var13 = this.beihdpnibjermuexaaf.bftnhtyrririhlmzfns().startsWith("Top");
            boolean var15 = this.bfucaqqvjrlooixwcve.bzasaihdbjxonxhsoky("Slide");
            int var16 = this.benumylyzzmtucdkghr(var3);
            int var17 = Math.max(1, (var11 - 8) / var16);
            int var18 = Math.max(0, var37.size() - var17);
            if (var18 > 0) {
               int var19 = Math.max(0, var17 - 1);
               var18 = var37.size() - var19;
               var37 = var37.subList(0, var19);
            }

            String var41 = var18 > 0 ? "+" + var18 + " more" : "";
            float var20 = var13 ? 4.0F : var11 - 4 - var16;
            int var21 = var13 ? var16 : -var16;
            int var22 = 0xFF000000
               | (int)(this.bwsiqindurycnvasifo.bpvqghyyqcbnbqxnzhb() * 255.0F) << 16
               | (int)(this.bwsiqindurycnvasifo.bdbvqfgrrnlykvtdejv() * 255.0F) << 8
               | (int)(this.bwsiqindurycnvasifo.bceshbgawqaxmizvrdy() * 255.0F);
            var1.method_51448().pushMatrix();
            var1.method_51448().scale(var39, var39);
            int var23 = 1;

            for (bduerghvnfxovuowvek.benumylyzzmtucdkghr var25 : var37) {
               var23 = Math.max(var23, var25.width() + 4);
            }

            if (var18 > 0) {
               var23 = Math.max(var23, var3.method_1727(var41) + 4);
            }

            float var42 = (var37.size() + (var18 > 0 ? 1 : 0)) * var16;
            float var43 = var12 ? var40 - 4 - var23 + 2 : 2.0F;
            float var26 = var13 ? 3.0F : var11 - 4 - var42 - 1.0F;
            this.btygsjvwumgpcunhxto.bduerghvnfxovuowvek(var12 ? 1.0F : 0.0F, var13 ? 0.0F : 1.0F);
            com.bulletclient.client.ui.bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv(var1, this.btygsjvwumgpcunhxto, var39, var43, var26, var23, var42);
            int var27 = 0;
            int var28 = var37.size() - 1;

            for (bduerghvnfxovuowvek.benumylyzzmtucdkghr var30 : var37) {
               com.bulletclient.client.module.bvvjsfohvxmiundfxqx var31 = var30.module();
               bduerghvnfxovuowvek.bkctflqpmnptkckehdv var32 = var7 ? (bduerghvnfxovuowvek.bkctflqpmnptkckehdv)this.bmfhgvihwfyotpalxat.get(var31) : null;
               float var33 = var32 == null ? 1.0F : var32.btvzvrmistnwckomkrk;
               int var34 = Math.round(var20);
               if (var33 > 0.01F) {
                  int var35 = com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv(var40, 4, var12, var33, var15 ? bxajiwxjcwuknutexoc() : 0.0F);
                  this.bkctflqpmnptkckehdv(var1, var3, var30, var35, var34, var12, var16, var22, var27, var28, var33);
               }

               var20 = com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv(var20, var21, var33);
               var27++;
            }

            if (var18 > 0) {
               int var44 = var3.method_1727(var41) + 4;
               int var45 = var12 ? var40 - 4 - var44 + 2 : 2;
               int var46 = Math.round(var20) - 1;
               if (this.bygtpjtxxmcheeenmxo.bzasaihdbjxonxhsoky("Background") || this.bygtpjtxxmcheeenmxo.bzasaihdbjxonxhsoky("Both")) {
                  com.bulletclient.client.ui.bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(var1, var45, var46, var44, var16, 4, 0.65F, false);
               }

               bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var3, var41, 6.0F, var45 + 2, var46 + 1, -4740668);
            }

            var1.method_51448().popMatrix();
         }
      }
   }

   private int benumylyzzmtucdkghr(class_327 var1) {
      return var1 == this.bxlmatrogqhhngijwkl.field_1772 ? 9 + 2 : 9;
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1,
      class_327 var2,
      bduerghvnfxovuowvek.benumylyzzmtucdkghr var3,
      int var4,
      int var5,
      boolean var6,
      int var7,
      int var8,
      int var9,
      int var10,
      float var11
   ) {
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var12 = var3.module();
      String var13 = var3.name();
      String var14 = var3.suffix();
      int var15 = var3.nameWidth();
      int var16 = var3.width();
      int var17 = var6 ? var4 - var16 - 2 : var4 - 2;
      int var18 = this.bkctflqpmnptkckehdv(var12, var8, var9, var10, var11);
      int var19 = var18 & 16777215;
      if (this.bygtpjtxxmcheeenmxo.bzasaihdbjxonxhsoky("Background") || this.bygtpjtxxmcheeenmxo.bzasaihdbjxonxhsoky("Both")) {
         com.bulletclient.client.ui.bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(var1, var17, var5 - 1, var16 + 4, var7, 4, 0.8016878F * var11, false);
      }

      if (this.bygtpjtxxmcheeenmxo.bzasaihdbjxonxhsoky("Outline") || this.bygtpjtxxmcheeenmxo.bzasaihdbjxonxhsoky("Both")) {
         bzymntlblsnqldtneim.bfxqezogxjgsojjjzvw(var1, var17, var5 - 1, var16 + 4, var7, 4, (int)(144.0F * var11) << 24 | var19);
      }

      int var20 = var6 ? var4 - var16 : var4;
      bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var2, var13, 6.0F, var20, var5, var18);
      if (!var14.isEmpty()) {
         var1.method_51448().pushMatrix();

         try {
            float var21 = 7.0F + (var2 == this.bxlmatrogqhhngijwkl.field_1772 ? 0 : bxrvlhdblkyivcucihw.brdmrfeixepxqautxdi(6.0F, 0.0F));
            var1.method_51448().translate(var20 + var15 + 3, var5 + 0.14999998F * var21);
            var1.method_51448().scale(0.85F, 0.85F);
            bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var2, var14, 6.0F, 0, 0, (int)(255.0F * var11) << 24 | 14539489);
         } finally {
            var1.method_51448().popMatrix();
         }
      }
   }

   private List<com.bulletclient.client.module.bvvjsfohvxmiundfxqx> bsgyjixzcbjnxjywdwg() {
      ArrayList var1 = new ArrayList();

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var3 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bzcgqmklwfcuxwwhrfq()) {
         if (this.bgqurtxjxahwllrsdlj(var3) && var3.bevhdrdxcaanqqemhim()) {
            var1.add(var3);
         }
      }

      if (var1.size() < 3) {
         var1.clear();
         Set var5 = Set.of("AutoTotem", "TriggerBot", "SpearLunge", "SafeAnchor", "CrystalAura", "Sprint");

         for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var4 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
            .bzcgqmklwfcuxwwhrfq()) {
            if (this.bgqurtxjxahwllrsdlj(var4) && var5.contains(var4.bbmhjtpwzmcvrguvfwy())) {
               var1.add(var4);
            }
         }

         if (var1.isEmpty()) {
            for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var8 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
               .bzcgqmklwfcuxwwhrfq()) {
               if (this.bgqurtxjxahwllrsdlj(var8)) {
                  var1.add(var8);
               }
            }
         }
      }

      var1.sort(
         this.bblvixacplnfffppnnp.bzasaihdbjxonxhsoky("Alphabetical")
            ? byxxdhxmbxfwejnfukw
            : bkctflqpmnptkckehdv(bzymntlblsnqldtneim.biwzzcptwarlwsbpttu((float)this.bhitoinwwpomoxsnloz.bhjfvyxsgudcgswdbor()))
      );
      return List.copyOf(var1.subList(0, Math.min(6, var1.size())));
   }

   public String bezifswryfxacvljtaa() {
      int var1 = 0;

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var3 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bzcgqmklwfcuxwwhrfq()) {
         if (this.bgqurtxjxahwllrsdlj(var3) && var3.bevhdrdxcaanqqemhim()) {
            var1++;
         }
      }

      return var1 < 3 ? "Example modules" : "Enabled modules";
   }

   private boolean bgqurtxjxahwllrsdlj(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1) {
      return var1 != this
         && !var1.bvdixwcecgjwapagaoh()
         && var1.bbwluwvbnlkfmhisxfy()
         && (this.bjcvamfixslezpsfzcw.bmwcsftxhkayxvxszyk() || !bobwzwehhhdsnmvhjhg(var1))
         && barmyywqevseuzkmjfd(var1);
   }

   private static boolean bobwzwehhhdsnmvhjhg(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      String var1 = var0.bdfnjbzvbabjyfsolbg();

      return switch (var1) {
         case "Info HUD", "ModuleList", "Spotify", "Keybinds", "Keystrokes", "Radar", "Inventory", "Effects", "TimerCooldown", "TargetHUD", "RegionMap", "FPS", "Watermark" -> true;
         default -> false;
      };
   }

   public void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, int var3, int var4, int var5, int var6, long var7) {
      class_327 var9 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(6.0F, (float)this.bhitoinwwpomoxsnloz.bhjfvyxsgudcgswdbor());
      if (var9 != null && var5 > 0 && var6 > 0) {
         List var10 = this.bsgyjixzcbjnxjywdwg();
         float var11 = (float)this.bhitoinwwpomoxsnloz.bhjfvyxsgudcgswdbor();
         int var12 = (int)(var5 / var11);
         int var13 = (int)(var6 / var11);
         boolean var14 = this.beihdpnibjermuexaaf.bftnhtyrririhlmzfns().endsWith("Right");
         boolean var15 = this.beihdpnibjermuexaaf.bftnhtyrririhlmzfns().startsWith("Top");
         int var16 = this.benumylyzzmtucdkghr(var9);
         float var17 = var15 ? 4.0F : var13 - 4 - var16;
         int var18 = 0xFF000000
            | (int)(this.bwsiqindurycnvasifo.bpvqghyyqcbnbqxnzhb() * 255.0F) << 16
            | (int)(this.bwsiqindurycnvasifo.bdbvqfgrrnlykvtdejv() * 255.0F) << 8
            | (int)(this.bwsiqindurycnvasifo.bceshbgawqaxmizvrdy() * 255.0F);
         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().translate(var3, var4);
            var1.method_51448().scale(var11, var11);

            for (int var19 = 0; var19 < var10.size(); var19++) {
               float var20 = this.bfucaqqvjrlooixwcve.bzasaihdbjxonxhsoky("None")
                  ? 1.0F
                  : com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bygcbzhhqfasvdhrspw(((float)var7 - var19 * 45.0F) / (float)bitknbpkbmwvnlbxmcb());
               int var21 = com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv(
                  var12, 4, var14, var20, this.bfucaqqvjrlooixwcve.bzasaihdbjxonxhsoky("Slide") ? bxajiwxjcwuknutexoc() : 0.0F
               );
               if (var20 > 0.01F) {
                  this.bkctflqpmnptkckehdv(
                     var1,
                     var9,
                     bkctflqpmnptkckehdv(var9, (com.bulletclient.client.module.bvvjsfohvxmiundfxqx)var10.get(var19)),
                     var21,
                     Math.round(var17),
                     var14,
                     var16,
                     var18,
                     var19,
                     var10.size() - 1,
                     var20
                  );
               }

               var17 = com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv(var17, var15 ? var16 : -var16, var20);
            }
         } finally {
            var1.method_51448().popMatrix();
         }
      }
   }

   private int bkctflqpmnptkckehdv(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1, int var2, int var3, int var4, float var5) {
      int var6 = (int)(255.0F * var5) << 24;
      if (this.bmiailxafbrrnaxoiwi.bzasaihdbjxonxhsoky("Chroma")) {
         return bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2, var3 * 10.0, 1.0, var5);
      } else if (this.bmiailxafbrrnaxoiwi.bzasaihdbjxonxhsoky("Category")) {
         return var6 | var1.btdhuxcmuxpnhrtwtix().rgb;
      } else if (this.bmiailxafbrrnaxoiwi.bzasaihdbjxonxhsoky("Gradient")) {
         float var7 = var4 <= 0 ? 0.0F : (float)var3 / var4;
         return var6 | benumylyzzmtucdkghr(bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk(), bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), var7) & 16777215;
      } else {
         return var6 | var2 & 16777215;
      }
   }

   private static int benumylyzzmtucdkghr(int var0, int var1, float var2) {
      int var3 = Math.round(bfbtcioyyxfaftizqqf.bvvjsfohvxmiundfxqx(var0 >> 16 & 0xFF, var1 >> 16 & 0xFF, var2));
      int var4 = Math.round(bfbtcioyyxfaftizqqf.bvvjsfohvxmiundfxqx(var0 >> 8 & 0xFF, var1 >> 8 & 0xFF, var2));
      int var5 = Math.round(bfbtcioyyxfaftizqqf.bvvjsfohvxmiundfxqx(var0 & 0xFF, var1 & 0xFF, var2));
      return var3 << 16 | var4 << 8 | var5;
   }

   private static int brtrqdjaojhkiehriqq(int var0, float var1) {
      int var2 = (int)((var0 >> 16 & 0xFF) * var1);
      int var3 = (int)((var0 >> 8 & 0xFF) * var1);
      int var4 = (int)((var0 & 0xFF) * var1);
      return var2 << 16 | var3 << 8 | var4;
   }

   private record benumylyzzmtucdkghr(com.bulletclient.client.module.bvvjsfohvxmiundfxqx module, String name, String suffix, int nameWidth, int width) {
   }

   private static final class bkctflqpmnptkckehdv {
      final com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv bommznvucmaywnmexkr = new com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv();
      float btvzvrmistnwckomkrk;
   }
}
