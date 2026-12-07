package com.bulletclient.client.ui;

import com.bulletclient.client.util.bbwrtuxlrckdvsnvxoq;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class btewvctgzwuxdhjclwb extends class_437 {
   private final class_437 bamrxslbdunviwnikcy;
   private final com.bulletclient.client.util.exploration.bgwhwihbukxgcmfkmlw bsyqhalpsltimivkoco = new com.bulletclient.client.util.exploration.bgwhwihbukxgcmfkmlw();
   private final List<btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv> bicwtzdckeszudsnfwg = new ArrayList();
   private com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm byovhzctytgjeutqban;
   private String bblkobqyldmotsdsxjm;
   private com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr bkesvclsvjltykpkfnw;
   private boolean bixibchhtumwyfjpjqn = true;
   private boolean bhrwbbvtemmeqmoomdz = false;
   private boolean blllmdzaiewbudzizrk = true;
   private boolean bvybskkuvmufjughrdw = true;
   private boolean bzhkndmmbkjlwxupdht;
   private boolean bpvuxvajqyediivfhol;
   private int bftoewltnzuvnnxbext;
   private int top;
   private int botnngdxnburojoftsc;
   private int bprusgcaelkpmxtrknt;
   private int bbbjhfapbqpegabkozg;
   private int bmxszmwutwugnoeobqg;
   private long bsydfxhpllredhtokrr;
   private int bvuqxbtpmtcbfrwdelh;
   private int bxnhnwbqpxcdwxtgetb;
   private int bnphxqdbbiygasimwhf;
   private int bvpgfkaqyzjwfcszdeg;
   private int blansacvtfakctrvllx;
   private int binwbnjsaygjmuucspg;
   private String bgtrjqkebowquxuxnwo = "";

   public btewvctgzwuxdhjclwb(class_437 var1) {
      super(class_2561.method_43470("Explored Map"));
      this.bamrxslbdunviwnikcy = var1;
   }

   protected void method_25426() {
      this.bwyghdwjmnphpzaumyn();
   }

   private void bwyghdwjmnphpzaumyn() {
      if (this.field_22787 != null && this.field_22787.field_1724 != null) {
         this.bsyqhalpsltimivkoco.bxqaqxbggecehklvviz(this.field_22787.field_1724.method_23317(), this.field_22787.field_1724.method_23321());
      }
   }

   private void bovcjcavrlsemwqiduh() {
      this.bmxszmwutwugnoeobqg = this.field_22789 >= 580 ? 210 : (this.field_22789 >= 420 ? 164 : 0);
      this.bftoewltnzuvnnxbext = 10;
      this.top = 82;
      this.botnngdxnburojoftsc = Math.max(32, this.field_22789 - 20 - (this.bmxszmwutwugnoeobqg > 0 ? this.bmxszmwutwugnoeobqg + 10 : 0));
      this.bprusgcaelkpmxtrknt = Math.max(32, this.field_22790 - this.top - (this.bmxszmwutwugnoeobqg > 0 ? 32 : 106));
      this.bbbjhfapbqpegabkozg = this.bftoewltnzuvnnxbext + this.botnngdxnburojoftsc + 10;
   }

   private double centerX() {
      return this.bftoewltnzuvnnxbext + this.botnngdxnburojoftsc / 2.0;
   }

   private double centerY() {
      return this.top + this.bprusgcaelkpmxtrknt / 2.0;
   }

   private boolean btktsyzjpevueiiqpxe(double var1, double var3) {
      return var1 >= this.bftoewltnzuvnnxbext
         && var1 < this.bftoewltnzuvnnxbext + this.botnngdxnburojoftsc
         && var3 >= this.top
         && var3 < this.top + this.bprusgcaelkpmxtrknt;
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      bxlrbwggitbjmynjyzm.bciumsovdbasitjkamh();
      this.bovcjcavrlsemwqiduh();
      class_327 var5 = bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(13.0F, this.field_22787.field_1772);
      class_327 var6 = bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(19.0F, this.field_22787.field_1772);
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bqvfnbleutdmpguxhqn var7 = com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.buhxkzawoxbsnmuqejs();
      if (!Objects.equals(this.byovhzctytgjeutqban, var7.scope())) {
         this.byovhzctytgjeutqban = var7.scope();
         this.bblkobqyldmotsdsxjm = null;
         this.bwyghdwjmnphpzaumyn();
      }

      var1.method_25294(0, 0, this.field_22789, this.field_22790, bxlrbwggitbjmynjyzm.bojhnlioptmdeivewmd);
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var6, "Explored Map", this.bftoewltnzuvnnxbext, 12, bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao());
      String var8 = this.byovhzctytgjeutqban == null
         ? "Recording unavailable"
         : (
            this.byovhzctytgjeutqban.trust() == com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq.VERIFIED
               ? "Verified coordinates | Private local storage"
               : "Unverified session coordinates | Not retained across connections"
         );
      bkctflqpmnptkckehdv(var1, var5, var8, this.bftoewltnzuvnnxbext, 37, this.field_22789 - 20, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo());
      this.bicwtzdckeszudsnfwg.clear();
      if (this.bmxszmwutwugnoeobqg == 0) {
         this.bkctflqpmnptkckehdv(
            Math.max(this.bftoewltnzuvnnxbext, this.field_22789 - 118),
            9,
            108,
            this.bpvuxvajqyediivfhol ? "Back to Map" : "Details [Tab]",
            this.bpvuxvajqyediivfhol,
            () -> this.bpvuxvajqyediivfhol = !this.bpvuxvajqyediivfhol
         );
      }

      int var9 = this.bftoewltnzuvnnxbext;
      var9 = this.bkctflqpmnptkckehdv(var9, 55, 65, "Terrain", this.bixibchhtumwyfjpjqn, () -> this.bixibchhtumwyfjpjqn = !this.bixibchhtumwyfjpjqn);
      var9 = this.bkctflqpmnptkckehdv(var9, 55, 65, "Regions", this.bhrwbbvtemmeqmoomdz, () -> this.bhrwbbvtemmeqmoomdz = !this.bhrwbbvtemmeqmoomdz);
      var9 = this.bkctflqpmnptkckehdv(var9, 55, 57, "Finds", this.blllmdzaiewbudzizrk, () -> this.blllmdzaiewbudzizrk = !this.blllmdzaiewbudzizrk);
      var9 = this.bkctflqpmnptkckehdv(var9, 55, 50, "Pins", this.bvybskkuvmufjughrdw, () -> this.bvybskkuvmufjughrdw = !this.bvybskkuvmufjughrdw);
      this.bkctflqpmnptkckehdv(var9, 55, 53, "Center", false, this::bwyghdwjmnphpzaumyn);
      bvkwmhzeisgjkjysjrl.bssjifcbliuubueddkh(
         var1,
         this.bftoewltnzuvnnxbext,
         this.top,
         this.botnngdxnburojoftsc,
         this.bprusgcaelkpmxtrknt,
         bxlrbwggitbjmynjyzm.bwktssblxjidiusrrdb,
         bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo
      );
      var1.method_44379(
         this.bftoewltnzuvnnxbext + 1, this.top + 1, this.bftoewltnzuvnnxbext + this.botnngdxnburojoftsc - 1, this.top + this.bprusgcaelkpmxtrknt - 1
      );

      try {
         if (this.bixibchhtumwyfjpjqn) {
            this.bkctflqpmnptkckehdv(var1, var7);
         }

         if (this.bhrwbbvtemmeqmoomdz) {
            this.bfxqezogxjgsojjjzvw(var1, var5);
         }

         this.benumylyzzmtucdkghr(var1, var7);
         if (this.field_22787.field_1724 != null) {
            int var10 = this.bimobfjadcpavqmkrgb(this.field_22787.field_1724.method_23317());
            int var11 = this.brdmrfeixepxqautxdi(this.field_22787.field_1724.method_23321());
            var1.method_25294(var10 - 3, var11 - 3, var10 + 4, var11 + 4, bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk());
            var1.method_25294(var10 - 1, var11 - 5, var10 + 2, var11 + 6, bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao());
         }
      } finally {
         var1.method_44380();
      }

      if (this.bmxszmwutwugnoeobqg > 0) {
         this.bkctflqpmnptkckehdv(var1, var5, var7, this.bbbjhfapbqpegabkozg, this.top, this.bmxszmwutwugnoeobqg);
      } else {
         this.bkctflqpmnptkckehdv(
            var1, var5, var7, this.bftoewltnzuvnnxbext, this.bpvuxvajqyediivfhol ? this.top : this.top + this.bprusgcaelkpmxtrknt + 5, this.botnngdxnburojoftsc
         );
      }

      for (btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var21 : this.bicwtzdckeszudsnfwg) {
         bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(
            var1, var5, var21.x, var21.y, var21.width, 22, var5.method_27523(var21.label, Math.max(0, var21.width - 10)), var21.active, var21.hit(var2, var3)
         );
      }

      bkctflqpmnptkckehdv(
         var1,
         var5,
         "Drag to pan | Wheel to zoom | C center | N pin here | Esc back",
         this.bftoewltnzuvnnxbext,
         this.field_22790 - 21,
         this.field_22789 - 20,
         bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
      );
      if (this.btktsyzjpevueiiqpxe(var2, var3)) {
         String var20 = String.format(
            Locale.ROOT,
            "X %.0f  Z %.0f  | %.2f px/block",
            this.bsyqhalpsltimivkoco.bdlydnnwswcginrljsp(var2 - this.centerX()),
            this.bsyqhalpsltimivkoco.bpoprtrqzpqessmnhjs(var3 - this.centerY()),
            this.bsyqhalpsltimivkoco.scale()
         );
         bkctflqpmnptkckehdv(
            var1,
            var5,
            var20,
            this.bftoewltnzuvnnxbext + 8,
            this.top + this.bprusgcaelkpmxtrknt - 18,
            this.botnngdxnburojoftsc - 16,
            bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bqvfnbleutdmpguxhqn var2) {
      int var3 = 0;
      double var4 = this.bsyqhalpsltimivkoco.scale();

      for (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var7 : var2.tiles()) {
         double var8 = var7.chunkX() * 16.0;
         double var10 = var7.chunkZ() * 16.0;
         if (this.bsxubcxqdnuuobulofm(var8, var10, 16.0)) {
            if (var4 < 0.7) {
               long var21 = 0L;
               long var22 = 0L;
               long var16 = 0L;
               int var18 = 0;

               for (int var20 : var7.colors()) {
                  if (var20 != 0) {
                     var21 += var20 >> 16 & 0xFF;
                     var22 += var20 >> 8 & 0xFF;
                     var16 += var20 & 0xFF;
                     var18++;
                  }
               }

               if (var18 > 0) {
                  this.bkctflqpmnptkckehdv(
                     var1, var8, var10, 16, 16, 0xFF000000 | (int)(var21 / var18) << 16 | (int)(var22 / var18) << 8 | (int)(var16 / var18)
                  );
               }

               if (++var3 >= 8192) {
                  break;
               }
            } else {
               for (int var12 = 0; var12 < 16; var12++) {
                  int var13 = 0;

                  while (var13 < 16) {
                     int var14 = (Integer)var7.colors().get(var12 * 16 + var13);
                     int var15 = var13 + 1;

                     while (var15 < 16 && var7.colors().get(var12 * 16 + var15) == var14) {
                        var15++;
                     }

                     if (var14 != 0) {
                        this.bkctflqpmnptkckehdv(var1, var8 + var13, var10 + var12, var15 - var13, 1, var14);
                        var3++;
                     }

                     var13 = var15;
                     if (var3 >= 8192) {
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private boolean bsxubcxqdnuuobulofm(double var1, double var3, double var5) {
      return this.bsyqhalpsltimivkoco.bdfnjbzvbabjyfsolbg(var1 + var5) >= -this.botnngdxnburojoftsc / 2.0
         && this.bsyqhalpsltimivkoco.bdfnjbzvbabjyfsolbg(var1) <= this.botnngdxnburojoftsc / 2.0
         && this.bsyqhalpsltimivkoco.beheuaxlkpyhciqcmqx(var3 + var5) >= -this.bprusgcaelkpmxtrknt / 2.0
         && this.bsyqhalpsltimivkoco.beheuaxlkpyhciqcmqx(var3) <= this.bprusgcaelkpmxtrknt / 2.0;
   }

   private void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2) {
      if (this.byovhzctytgjeutqban != null
         && this.byovhzctytgjeutqban.trust() == com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq.VERIFIED
         && this.byovhzctytgjeutqban.dimension().equals("minecraft:overworld")
         && this.field_22787.method_1558() != null
         && bbwrtuxlrckdvsnvxoq.bomsyzuxunriwsnfchy(this.field_22787.method_1558().field_3761)) {
         for (bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw var4 : bbwrtuxlrckdvsnvxoq.bgaxihfwwjzeobzfasm()) {
            if (this.bsxubcxqdnuuobulofm(var4.minX(), var4.minZ(), var4.maxX() - var4.minX())) {
               int var5 = this.bimobfjadcpavqmkrgb(var4.minX());
               int var6 = this.brdmrfeixepxqautxdi(var4.minZ());
               int var7 = this.bimobfjadcpavqmkrgb(var4.maxX());
               int var8 = this.brdmrfeixepxqautxdi(var4.maxZ());
               int var9 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk(), 0.55F);
               if (var5 >= this.bftoewltnzuvnnxbext && var5 < this.bftoewltnzuvnnxbext + this.botnngdxnburojoftsc) {
                  var1.method_25294(var5, Math.max(var6, this.top), var5 + 1, Math.min(var8, this.top + this.bprusgcaelkpmxtrknt), var9);
               }

               if (var6 >= this.top && var6 < this.top + this.bprusgcaelkpmxtrknt) {
                  var1.method_25294(
                     Math.max(var5, this.bftoewltnzuvnnxbext), var6, Math.min(var7, this.bftoewltnzuvnnxbext + this.botnngdxnburojoftsc), var6 + 1, var9
                  );
               }

               if (var7 - var5 >= 45 && var8 - var6 >= 22) {
                  bkctflqpmnptkckehdv(
                     var1,
                     var2,
                     "Region " + var4.id(),
                     Math.max(this.bftoewltnzuvnnxbext + 5, var5 + 5),
                     Math.max(this.top + 5, var6 + 5),
                     Math.min(this.botnngdxnburojoftsc - 10, var7 - var5 - 10),
                     bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
                  );
               }
            }
         }
      } else {
         bkctflqpmnptkckehdv(
            var1,
            var2,
            "Region overlay requires verified DonutSMP Overworld coordinates",
            this.bftoewltnzuvnnxbext + 8,
            this.top + 8,
            this.botnngdxnburojoftsc - 16,
            bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
      }
   }

   private boolean bkctflqpmnptkckehdv(com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var1) {
      return var1.kind() == com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.WAYPOINT
         ? this.bvybskkuvmufjughrdw
         : this.blllmdzaiewbudzizrk && (this.bkesvclsvjltykpkfnw == null || this.bkesvclsvjltykpkfnw == var1.kind());
   }

   private void benumylyzzmtucdkghr(class_332 var1, com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bqvfnbleutdmpguxhqn var2) {
      for (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var4 : var2.findings()) {
         if (this.bkctflqpmnptkckehdv(var4) && this.bsxubcxqdnuuobulofm(var4.x() - 8, var4.z() - 8, 16.0)) {
            int var5 = this.bimobfjadcpavqmkrgb(var4.x());
            int var6 = this.brdmrfeixepxqautxdi(var4.z());
            int var7 = var4.id().equals(this.bblkobqyldmotsdsxjm) ? 5 : 3;
            var1.method_25294(var5 - var7 - 1, var6 - var7 - 1, var5 + var7 + 2, var6 + var7 + 2, bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo);
            var1.method_25294(var5 - var7, var6 - var7, var5 + var7 + 1, var6 + var7 + 1, this.benumylyzzmtucdkghr(var4.kind()));
         }
      }
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1, class_327 var2, com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bqvfnbleutdmpguxhqn var3, int var4, int var5, int var6
   ) {
      int var7 = this.bmxszmwutwugnoeobqg > 0
         ? this.bprusgcaelkpmxtrknt
         : (this.bpvuxvajqyediivfhol ? this.field_22790 - 32 - var5 : Math.max(76, this.field_22790 - 27 - var5));
      bvkwmhzeisgjkjysjrl.bssjifcbliuubueddkh(var1, var4, var5, var6, var7, bxlrbwggitbjmynjyzm.bwktssblxjidiusrrdb, bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo);
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var8 = (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv)var3.findings()
         .stream()
         .filter(var1x -> var1x.id().equals(this.bblkobqyldmotsdsxjm))
         .findFirst()
         .orElse(null);
      bkctflqpmnptkckehdv(
         var1,
         var2,
         this.bgtrjqkebowquxuxnwo.isEmpty() ? var3.tiles().size() + " chunks | " + var3.findings().size() + " findings" : this.bgtrjqkebowquxuxnwo,
         var4 + 8,
         var5 + 8,
         var6 - 16,
         bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
      );
      int var9 = (var6 - 21) / 2;
      this.bkctflqpmnptkckehdv(
         var4 + 8,
         var5 + 25,
         var9,
         this.bkesvclsvjltykpkfnw == null ? "All [F]" : bkctflqpmnptkckehdv(this.bkesvclsvjltykpkfnw),
         false,
         this::bptqtnkrsyznyrtdmln
      );
      this.bkctflqpmnptkckehdv(var4 + 13 + var9, var5 + 25, var9, "Pin [N]", false, this::byxfxkjvwearrcbwceh);
      this.bkctflqpmnptkckehdv(
         var4 + 8, var5 + var7 - 28, var9, System.currentTimeMillis() < this.bsydfxhpllredhtokrr ? "Confirm" : "Clear", false, this::bsryopygqrugauhguwi
      );
      if (var8 != null && var8.kind() != com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.WAYPOINT) {
         this.bkctflqpmnptkckehdv(var4 + 13 + var9, var5 + var7 - 28, var9, "Save [P]", false, this::bnokaiwvysibkwumopd);
      }

      this.bnphxqdbbiygasimwhf = var4 + 5;
      this.bvpgfkaqyzjwfcszdeg = var5 + 52;
      this.blansacvtfakctrvllx = var6 - 10;
      this.binwbnjsaygjmuucspg = Math.max(0, var7 - 85);
      ArrayList var10 = new ArrayList();
      if (var8 == null) {
         var10.add("Select a map marker");
         var10.addAll(bkctflqpmnptkckehdv(var2, var3.status(), var6 - 16, 6));
      } else {
         var10.add(bkctflqpmnptkckehdv(var8.kind()) + " | Count " + var8.count());
         var10.add("X " + var8.x() + " Z " + var8.z());
         var10.add("Y " + var8.y());
         long var11 = Math.max(0L, (System.currentTimeMillis() - var8.lastSeen()) / 1000L);
         var10.add("Last seen " + var11 + "s ago");
         var10.addAll(bkctflqpmnptkckehdv(var2, var8.evidence(), var6 - 16, 16));
         if (this.byovhzctytgjeutqban != null
            && this.byovhzctytgjeutqban.trust() != com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq.VERIFIED) {
            var10.add("Session-only / unverified");
         }
      }

      this.bxnhnwbqpxcdwxtgetb = Math.max(0, var10.size() * 16 - this.binwbnjsaygjmuucspg);
      this.bvuqxbtpmtcbfrwdelh = Math.max(0, Math.min(this.bvuqxbtpmtcbfrwdelh, this.bxnhnwbqpxcdwxtgetb));
      if (this.binwbnjsaygjmuucspg > 0) {
         var1.method_44379(
            this.bnphxqdbbiygasimwhf,
            this.bvpgfkaqyzjwfcszdeg,
            this.bnphxqdbbiygasimwhf + this.blansacvtfakctrvllx,
            this.bvpgfkaqyzjwfcszdeg + this.binwbnjsaygjmuucspg
         );

         try {
            for (int var16 = 0; var16 < var10.size(); var16++) {
               bkctflqpmnptkckehdv(
                  var1,
                  var2,
                  (String)var10.get(var16),
                  var4 + 8,
                  this.bvpgfkaqyzjwfcszdeg + var16 * 16 - this.bvuqxbtpmtcbfrwdelh,
                  var6 - 16,
                  var16 == 0 ? bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
               );
            }
         } finally {
            var1.method_44380();
         }
      }
   }

   private void bnokaiwvysibkwumopd() {
      for (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var2 : com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.buhxkzawoxbsnmuqejs()
         .findings()) {
         if (var2.id().equals(this.bblkobqyldmotsdsxjm)
            && var2.kind() != com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.WAYPOINT) {
            this.bgtrjqkebowquxuxnwo = com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr(
                  var2.x(), var2.y(), var2.z(), bkctflqpmnptkckehdv(var2.kind())
               )
               ? "Waypoint saved"
               : "Waypoint could not be saved";
            return;
         }
      }
   }

   private void bsryopygqrugauhguwi() {
      if (System.currentTimeMillis() < this.bsydfxhpllredhtokrr) {
         this.bgtrjqkebowquxuxnwo = com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.bzapuqxvybvksvnahhy()
            ? "Map cleared"
            : "Map could not be cleared";
         this.bblkobqyldmotsdsxjm = null;
         this.bsydfxhpllredhtokrr = 0L;
         this.bvuqxbtpmtcbfrwdelh = 0;
      } else {
         this.bsydfxhpllredhtokrr = System.currentTimeMillis() + 4000L;
         this.bgtrjqkebowquxuxnwo = "Clear terrain and findings? Click Confirm";
      }
   }

   private void byxfxkjvwearrcbwceh() {
      if (this.field_22787.field_1724 != null) {
         class_2338 var1 = this.field_22787.field_1724.method_24515();
         this.bgtrjqkebowquxuxnwo = com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr(
               var1.method_10263(), var1.method_10264(), var1.method_10260(), "Waypoint"
            )
            ? "Waypoint saved"
            : "Waypoint could not be saved";
      }
   }

   private void bptqtnkrsyznyrtdmln() {
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr[] var1 = com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.values();
      this.bkesvclsvjltykpkfnw = this.bkesvclsvjltykpkfnw == null
         ? var1[0]
         : (this.bkesvclsvjltykpkfnw.ordinal() + 1 < var1.length ? var1[this.bkesvclsvjltykpkfnw.ordinal() + 1] : null);
      if (this.bkesvclsvjltykpkfnw == com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.WAYPOINT) {
         this.bkesvclsvjltykpkfnw = null;
      }
   }

   private int bkctflqpmnptkckehdv(int var1, int var2, int var3, String var4, boolean var5, Runnable var6) {
      this.bicwtzdckeszudsnfwg.add(new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6));
      return var1 + var3 + 5;
   }

   private static String bkctflqpmnptkckehdv(com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var0) {
      return var0.name().charAt(0) + var0.name().substring(1).toLowerCase(Locale.ROOT).replace('_', ' ');
   }

   private int benumylyzzmtucdkghr(com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var1) {
      return switch (var1) {
         case BASE -> -1140395;
         case STASH -> -12958;
         case STORAGE -> -9383971;
         case CLUSTER, AMETHYST -> -3761153;
         case LIGHT -> -1120628;
         case LIGHT_ANOMALY -> -2053255;
         case PLAYER -> -1082749;
         case SOUND -> -5587764;
         case WAYPOINT -> bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk();
      };
   }

   private int bimobfjadcpavqmkrgb(double var1) {
      return (int)Math.max(-1000000.0, Math.min(1000000.0, this.centerX() + this.bsyqhalpsltimivkoco.bdfnjbzvbabjyfsolbg(var1)));
   }

   private int brdmrfeixepxqautxdi(double var1) {
      return (int)Math.max(-1000000.0, Math.min(1000000.0, this.centerY() + this.bsyqhalpsltimivkoco.beheuaxlkpyhciqcmqx(var1)));
   }

   private void bkctflqpmnptkckehdv(class_332 var1, double var2, double var4, int var6, int var7, int var8) {
      int var9 = this.bimobfjadcpavqmkrgb(var2);
      int var10 = this.brdmrfeixepxqautxdi(var4);
      int var11 = Math.max(var9 + 1, this.bimobfjadcpavqmkrgb(var2 + var6));
      int var12 = Math.max(var10 + 1, this.brdmrfeixepxqautxdi(var4 + var7));
      var1.method_25294(var9, var10, var11, var12, var8);
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5, int var6) {
      if (var5 > 0) {
         String var7 = var2 == null ? "" : var2;
         if (var1.method_1727(var7) > var5) {
            var7 = var1.method_27523(var7, Math.max(0, var5 - var1.method_1727("..."))) + "...";
         }

         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var0, var1, var7, var3, var4, var6);
      }
   }

   private static List<String> bkctflqpmnptkckehdv(class_327 var0, String var1, int var2, int var3) {
      ArrayList var4 = new ArrayList();
      String var5 = var1 == null ? "" : var1;

      while (!var5.isEmpty() && var4.size() < var3) {
         String var6 = var0.method_27523(var5, var2);
         if (var6.isEmpty()) {
            break;
         }

         var4.add(var6);
         var5 = var5.substring(var6.length()).stripLeading();
      }

      return var4;
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      for (btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var4 : List.copyOf(this.bicwtzdckeszudsnfwg)) {
         if (var1.method_74245() == 0 && var4.hit(var1.comp_4798(), var1.comp_4799())) {
            var4.action.run();
            return true;
         }
      }

      if (this.bmxszmwutwugnoeobqg == 0 && this.bpvuxvajqyediivfhol && this.btktsyzjpevueiiqpxe(var1.comp_4798(), var1.comp_4799())) {
         return true;
      } else if (this.btktsyzjpevueiiqpxe(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
         com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var14 = null;
         double var15 = 100.0;

         for (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var7 : com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.buhxkzawoxbsnmuqejs()
            .findings()) {
            if (this.bkctflqpmnptkckehdv(var7)) {
               double var8 = this.bimobfjadcpavqmkrgb(var7.x()) - var1.comp_4798();
               double var10 = this.brdmrfeixepxqautxdi(var7.z()) - var1.comp_4799();
               double var12 = var8 * var8 + var10 * var10;
               if (var12 < var15) {
                  var15 = var12;
                  var14 = var7;
               }
            }
         }

         this.bblkobqyldmotsdsxjm = var14 == null ? null : var14.id();
         this.bzhkndmmbkjlwxupdht = var14 == null;
         this.bvuqxbtpmtcbfrwdelh = 0;
         if (var14 != null && this.bmxszmwutwugnoeobqg == 0) {
            this.bpvuxvajqyediivfhol = true;
         }

         return true;
      } else {
         return super.method_25402(var1, var2);
      }
   }

   public boolean method_25406(class_11909 var1) {
      this.bzhkndmmbkjlwxupdht = false;
      return super.method_25406(var1);
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      if (this.bzhkndmmbkjlwxupdht && var1.method_74245() == 0) {
         this.bsyqhalpsltimivkoco.bzymntlblsnqldtneim(var2, var4);
         return true;
      } else {
         return super.method_25403(var1, var2, var4);
      }
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      if (var1 >= this.bnphxqdbbiygasimwhf
         && var1 < this.bnphxqdbbiygasimwhf + this.blansacvtfakctrvllx
         && var3 >= this.bvpgfkaqyzjwfcszdeg
         && var3 < this.bvpgfkaqyzjwfcszdeg + this.binwbnjsaygjmuucspg) {
         this.bvuqxbtpmtcbfrwdelh = Math.max(0, Math.min(this.bxnhnwbqpxcdwxtgetb, this.bvuqxbtpmtcbfrwdelh - (int)(var7 * 24.0)));
         return true;
      } else if (this.bmxszmwutwugnoeobqg == 0 && this.bpvuxvajqyediivfhol) {
         return true;
      } else if (this.btktsyzjpevueiiqpxe(var1, var3)) {
         this.bsyqhalpsltimivkoco.bygcbzhhqfasvdhrspw(var7, var1 - this.centerX(), var3 - this.centerY());
         return true;
      } else {
         return super.method_25401(var1, var3, var5, var7);
      }
   }

   public boolean method_25404(class_11908 var1) {
      if (var1.comp_4795() == 258 && this.bmxszmwutwugnoeobqg == 0) {
         this.bpvuxvajqyediivfhol = !this.bpvuxvajqyediivfhol;
         return true;
      } else if (var1.comp_4795() == 67) {
         this.bwyghdwjmnphpzaumyn();
         return true;
      } else if (var1.comp_4795() == 78) {
         this.byxfxkjvwearrcbwceh();
         return true;
      } else if (var1.comp_4795() == 70) {
         this.bptqtnkrsyznyrtdmln();
         return true;
      } else if (var1.comp_4795() == 80) {
         this.bnokaiwvysibkwumopd();
         return true;
      } else {
         return super.method_25404(var1);
      }
   }

   public void method_25419() {
      this.field_22787.method_1507(this.bamrxslbdunviwnikcy);
   }

   public boolean method_25421() {
      return false;
   }

   private record bkctflqpmnptkckehdv(int x, int y, int width, String label, boolean active, Runnable action) {
      boolean hit(double var1, double var3) {
         return var1 >= this.x && var1 < this.x + this.width && var3 >= this.y && var3 < this.y + 22;
      }
   }
}
