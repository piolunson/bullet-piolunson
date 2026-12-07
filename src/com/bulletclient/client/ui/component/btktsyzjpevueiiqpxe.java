package com.bulletclient.client.ui.component;

import com.bulletclient.client.module.modules.render.bszckwcugsbsuzhekpq;
import com.bulletclient.client.ui.bcudvbdttacvnqiwvuu;
import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.btaykxshdwqketntxcm;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bvophianfmxfommakaa;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bmjkoqbxfhimbhwmopz;
import com.bulletclient.client.util.bpbmvyjjasllmwxqosu;
import com.bulletclient.client.util.buwpkpwkomhfqyhgzns;
import com.bulletclient.client.util.bvirssefzjundvfevqr;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

public final class btktsyzjpevueiiqpxe extends bvgzgwrclrwtmyyzdmz {
   private static final String[] bbcglqelqwpwufglbtm = new String[]{
      "Chest", "Trapped Chest", "Ender Chest", "Shulker Box", "Barrel", "Hopper", "Chest Minecart", "Spawner", "Dropper", "Dispenser", "Furnace"
   };
   private static final String[] bbhnybeopqxtbrlmiuk = new String[]{
      "Chest", "Trapped", "Ender", "Shulker", "Barrel", "Hopper", "Cart", "Spawner", "Dropper", "Dispenser", "Furnace"
   };
   private static final int[] bnhnegqriunoheykunk = new int[]{12, 32, 64};
   private final com.bulletclient.client.module.bvvjsfohvxmiundfxqx bsqmeihymzvrydiknjg;
   private final btaomodwytqnozbssan bbbwxziryckeiiawxno;
   private final boolean bcmimcdiqlysfzqbivk;
   private final Map<String, com.bulletclient.client.module.setting.bssjifcbliuubueddkh> benmguhjzawzhbuvdav = new HashMap();
   private int bvvpfaiifkxautocsjk;
   private int bmkeziajqvpdhsaybkf;

   public btktsyzjpevueiiqpxe(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1) {
      this(var1, false);
   }

   public btktsyzjpevueiiqpxe(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1, boolean var2) {
      this.bsqmeihymzvrydiknjg = var1;
      this.bcmimcdiqlysfzqbivk = var2;
      this.bbbwxziryckeiiawxno = var1 instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var3 ? new btaomodwytqnozbssan(var3) : null;

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var4 : var1.brunfjlqjtmxsooqzzx()) {
         this.benmguhjzawzhbuvdav.put(var4.bbmhjtpwzmcvrguvfwy(), var4);
      }
   }

   private boolean byrxkkkhzwzvcyldkhc() {
      return this.bbbwxziryckeiiawxno != null;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return this.byrxkkkhzwzvcyldkhc()
         ? 360
         : (this.bsqmeihymzvrydiknjg instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw ? 340 : 320);
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return this.byrxkkkhzwzvcyldkhc() ? 296 : 320;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      if (this.byrxkkkhzwzvcyldkhc()) {
         int var11 = Math.min(this.bwubobsbbfussgcskut, 296);
         this.bbbwxziryckeiiawxno.bssjifcbliuubueddkh(this.x + (this.bwubobsbbfussgcskut - var11) / 2, this.y, var11, this.bhfuvhyftwmtzjuykhj);
         if (this.bcmimcdiqlysfzqbivk) {
            this.bbbwxziryckeiiawxno.bvgzgwrclrwtmyyzdmz(var1, var2, var3, var4);
         } else {
            this.bbbwxziryckeiiawxno.bfxqezogxjgsojjjzvw(var1, var2, var3, var4);
         }
      } else {
         if (this.bbbwxziryckeiiawxno != null) {
            this.bbbwxziryckeiiawxno.bqkygwxqiuclgvfqitn();
         }

         bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
            var1, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj, 9, -300937454, -300937454, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc()
         );
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1,
            var2,
            this.bsqmeihymzvrydiknjg instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw ? "Player preview" : "Storage preview",
            this.x + 12,
            this.y + 12,
            bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc,
            false
         );
         if (this.bsqmeihymzvrydiknjg instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw) {
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
               var1,
               var2,
               bnhnegqriunoheykunk[this.bvvpfaiifkxautocsjk] + "m >",
               this.x + this.bwubobsbbfussgcskut - 8,
               this.y + 10,
               bxlrbwggitbjmynjyzm.accent()
            );
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(
               var1, var2, "Your skin and equipment", this.x + 12, this.y + 29, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml, false
            );
         } else {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var2, "<", this.x + 12, this.y + 30, bxlrbwggitbjmynjyzm.accent(), false);
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(
               var1,
               var2,
               bbcglqelqwpwufglbtm[this.bmkeziajqvpdhsaybkf],
               this.x + 34,
               this.bwubobsbbfussgcskut - 68,
               this.y + 30,
               bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc
            );
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var2, ">", this.x + this.bwubobsbbfussgcskut - 12, this.y + 30, bxlrbwggitbjmynjyzm.accent());
         }

         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, this.x + 5, this.y + 43, this.bwubobsbbfussgcskut - 10, this.bhfuvhyftwmtzjuykhj - 64);

         try {
            if (this.bsqmeihymzvrydiknjg instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var5) {
               this.bkctflqpmnptkckehdv(var1, var2, var5);
            } else {
               this.bkctflqpmnptkckehdv(var1, var2, (com.bulletclient.client.module.modules.render.bqvfnbleutdmpguxhqn)this.bsqmeihymzvrydiknjg);
            }
         } finally {
            bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
         }

         String var10 = this.bsqmeihymzvrydiknjg instanceof com.bulletclient.client.module.modules.render.bqvfnbleutdmpguxhqn
               && !this.bosdmaisuxpyedaqqvy(bbcglqelqwpwufglbtm[this.bmkeziajqvpdhsaybkf])
            ? "This storage filter is disabled"
            : "Live appearance from your settings";
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1, var2, var10, this.x, this.bwubobsbbfussgcskut, this.y + this.bhfuvhyftwmtzjuykhj - 17, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
         );
      }
   }

   public void bgwhwihbukxgcmfkmlw(class_332 var1, class_327 var2, int var3, int var4, int var5, int var6) {
      if (this.bcmimcdiqlysfzqbivk && this.byrxkkkhzwzvcyldkhc()) {
         this.bbbwxziryckeiiawxno.bkctflqpmnptkckehdv(var1, var2, var3, var4, 6, 6, var5 - 6, var6 - 6);
      }
   }

   public boolean bmmkgxmjvlxlvmqsszn(int var1, int var2, int var3) {
      return this.bcmimcdiqlysfzqbivk && this.byrxkkkhzwzvcyldkhc() && this.bbbwxziryckeiiawxno.bmmkgxmjvlxlvmqsszn(var1, var2, var3);
   }

   public boolean bclvscjiupdqljjgubw(int var1, int var2) {
      return this.bcmimcdiqlysfzqbivk && this.byrxkkkhzwzvcyldkhc() && this.bbbwxziryckeiiawxno.bclvscjiupdqljjgubw(var1, var2);
   }

   public boolean bbbxhzsczlvmsgyalqs() {
      return this.bcmimcdiqlysfzqbivk && this.byrxkkkhzwzvcyldkhc() && this.bbbwxziryckeiiawxno.bbbxhzsczlvmsgyalqs();
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (this.byrxkkkhzwzvcyldkhc()) {
         return this.bbbwxziryckeiiawxno.bekojfbgwtaepmklxhk(var1, var2, var3);
      } else if (this.bsqmeihymzvrydiknjg instanceof com.bulletclient.client.module.modules.render.bqvfnbleutdmpguxhqn
         && var3 == 0
         && var2 >= this.y + 24
         && var2 <= this.y + 43) {
         if (var1 >= this.x + 6 && var1 <= this.x + 32) {
            this.bmkeziajqvpdhsaybkf = (this.bmkeziajqvpdhsaybkf + bbcglqelqwpwufglbtm.length - 1) % bbcglqelqwpwufglbtm.length;
         } else {
            if (var1 < this.x + this.bwubobsbbfussgcskut - 32 || var1 > this.x + this.bwubobsbbfussgcskut - 6) {
               return false;
            }

            this.bmkeziajqvpdhsaybkf = (this.bmkeziajqvpdhsaybkf + 1) % bbcglqelqwpwufglbtm.length;
         }

         return true;
      } else if (this.bsqmeihymzvrydiknjg instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw
         && var3 == 0
         && var2 < this.y + 24
         && var1 > this.x + this.bwubobsbbfussgcskut - 65) {
         this.bvvpfaiifkxautocsjk = (this.bvvpfaiifkxautocsjk + 1) % bnhnegqriunoheykunk.length;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void bgwhohbsujpuiemlvcw(int var1, int var2) {
      if (this.byrxkkkhzwzvcyldkhc()) {
         this.bbbwxziryckeiiawxno.bgwhohbsujpuiemlvcw(var1, var2);
      }
   }

   @Override
   public void bjuvotlyyzjjymyspgr() {
      if (this.bbbwxziryckeiiawxno != null) {
         this.bbbwxziryckeiiawxno.bjuvotlyyzjjymyspgr();
      }
   }

   @Override
   public boolean bkctflqpmnptkckehdv(int var1, int var2, double var3) {
      return this.byujcccqxqocacdifvs() && this.byrxkkkhzwzvcyldkhc() && this.bbbwxziryckeiiawxno.bkctflqpmnptkckehdv(var1, var2, var3);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var3) {
      double var4 = this.x + this.bwubobsbbfussgcskut * 0.5;
      double var6 = this.y + this.bhfuvhyftwmtzjuykhj - 54;
      float var8 = (float)Math.min((this.bhfuvhyftwmtzjuykhj - 112) / 1.95, (this.bwubobsbbfussgcskut - 112) / 1.2);
      double var9 = 0.6;
      double var11 = 1.8;
      btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[] var13 = btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var4, var6, var8, var9, var11);
      float var14 = (float)this.benumylyzzmtucdkghr("Alpha", 0.85);
      int var15 = var3.bkctflqpmnptkckehdv(bnhnegqriunoheykunk[this.bvvpfaiifkxautocsjk], var14, "Box");
      double var16 = System.nanoTime() * 1.0E-9;
      double var18 = 0.45 + 0.55 * (1.0 - Math.cos(var16 * this.benumylyzzmtucdkghr("Scan Speed", 0.5) * Math.PI * 2.0)) * 0.5;
      double var20 = this.benumylyzzmtucdkghr("Fill Opacity", 0.15);
      var20 = this.bosdmaisuxpyedaqqvy("Filled") || this.bosdmaisuxpyedaqqvy("Box") && var3.btejupasbixlvxxuvxs().equals("2D Filled")
         ? var20 * (this.bosdmaisuxpyedaqqvy("Highlight") ? 0.65 + 0.35 * var18 : 1.0)
         : (this.bosdmaisuxpyedaqqvy("Highlight") ? var20 * var18 : 0.0);
      if (!bvophianfmxfommakaa.bkctflqpmnptkckehdv(var1, this.x + 5, this.x + this.bwubobsbbfussgcskut - 5, (float)var6, var8, 0.45F, 0.1F)) {
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1, var2, "Join a world to preview your player", this.x, this.bwubobsbbfussgcskut, this.y + 96, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
         );
      } else {
         var1.method_71048();
         int var22 = var3.bkctflqpmnptkckehdv(bnhnegqriunoheykunk[this.bvvpfaiifkxautocsjk], (float)var20, "Box");
         if (var3.bsltpkbesimljnqssit()) {
            btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var23 = btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var4, var6, var8, 0.0, var11 * 0.25, 0.0, 0.45F, 0.1F);
            bkctflqpmnptkckehdv(var1, var13, var23, (var9 + var11) * var8 * 1.4F, var3.bylqppvrivjcegolaag((var15 >>> 24) / 255.0F));
         } else if (!var3.bwyhhlsrdzkmlsrmhws()) {
            if (var20 > 0.0) {
               bkctflqpmnptkckehdv(var1, var13, var22);
            }

            if (this.bosdmaisuxpyedaqqvy("Box")) {
               this.bkctflqpmnptkckehdv(
                  var1,
                  var13,
                  var15,
                  this.benumylyzzmtucdkghr("Line Width", 1.5),
                  this.bowcxqfcmiqxuqqpbbc("Box Style", "Full"),
                  this.bosdmaisuxpyedaqqvy("Neon"),
                  this.bosdmaisuxpyedaqqvy("Outline")
               );
            }
         }

         class_310 var42 = class_310.method_1551();
         if (var42.field_1724 != null) {
            double var24 = Double.POSITIVE_INFINITY;
            double var26 = Double.POSITIVE_INFINITY;
            double var28 = Double.NEGATIVE_INFINITY;
            double var30 = Double.NEGATIVE_INFINITY;

            for (btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var35 : var13) {
               var24 = Math.min(var24, var35.x());
               var26 = Math.min(var26, var35.y());
               var28 = Math.max(var28, var35.x());
               var30 = Math.max(var30, var35.y());
            }

            String var55 = var42.field_1724.method_6047().method_7960() ? "" : var42.field_1724.method_6047().method_7964().getString();
            bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv(
               var1,
               var2,
               var3,
               new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var24, var26, var28, var30),
               var42.field_1724.method_5477().getString(),
               var55,
               bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv(var42.field_1724, true),
               var42.field_1724.method_6063(),
               var14,
               var15,
               var22,
               false
            );
         }

         if (this.bosdmaisuxpyedaqqvy("Tracer")) {
            bkctflqpmnptkckehdv(
               var1,
               new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(this.x + this.bwubobsbbfussgcskut * 0.5, this.y + this.bhfuvhyftwmtzjuykhj - 25),
               new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var4, var6 - 0.9 * var8),
               var3.bkctflqpmnptkckehdv(bnhnegqriunoheykunk[this.bvvpfaiifkxautocsjk], var14, "Tracer"),
               this.benumylyzzmtucdkghr("Tracer Width", 1.5),
               this.bosdmaisuxpyedaqqvy("Tracer Gradient")
            );
         }

         if (this.bosdmaisuxpyedaqqvy("Scan Ring")) {
            int var43 = (int)this.benumylyzzmtucdkghr("Scan Trail", 3.0);

            for (int var25 = var43 - 1; var25 >= 0; var25--) {
               double var46 = var16 * this.benumylyzzmtucdkghr("Scan Speed", 0.5) - var25 * 0.035;
               double var49 = 1.8 * (1.0 - Math.cos(var46 * Math.PI * 2.0)) * 0.5;
               int var52 = var3.bkctflqpmnptkckehdv(bnhnegqriunoheykunk[this.bvvpfaiifkxautocsjk], var14 * (1.0F - (float)var25 / var43), "Box");
               bkctflqpmnptkckehdv(
                  var1, var4, var6, var8, var49, 0.3 * this.benumylyzzmtucdkghr("Scan Radius", 1.3), var52, this.benumylyzzmtucdkghr("Line Width", 1.5)
               );
            }
         }

         String var44 = this.bowcxqfcmiqxuqqpbbc("Tracker", "Off");
         if (!var44.equals("Off")) {
            int var45 = var3.bkctflqpmnptkckehdv(bnhnegqriunoheykunk[this.bvvpfaiifkxautocsjk], var14, "Tracker");
            if (var44.equals("Arrow HUD") || var44.equals("Both")) {
               double var47 = this.benumylyzzmtucdkghr("HUD Size", 8.0);
               double var50 = this.benumylyzzmtucdkghr("HUD Margin", 18.0);
               double var53 = this.benumylyzzmtucdkghr("HUD Thickness", 2.0);
               buwpkpwkomhfqyhgzns.bkctflqpmnptkckehdv var56 = buwpkpwkomhfqyhgzns.bkctflqpmnptkckehdv(
                  buwpkpwkomhfqyhgzns.bszckwcugsbsuzhekpq(1.0, 1.0, 1.0),
                  this.bwubobsbbfussgcskut - 10,
                  this.bhfuvhyftwmtzjuykhj - 64,
                  var50,
                  var47,
                  var53 + 2.0
               );
               if (var56 != null) {
                  double var57 = this.x + this.bwubobsbbfussgcskut * 0.5;
                  double var58 = this.y + 43 + (this.bhfuvhyftwmtzjuykhj - 64) * 0.5;
                  btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var37 = new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var57 + var56.tip().x(), var58 - var56.tip().y());
                  btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var38 = new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(
                     var57 + var56.left().x(), var58 - var56.left().y()
                  );
                  btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var39 = new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(
                     var57 + var56.right().x(), var58 - var56.right().y()
                  );
                  int var40 = var45 >>> 24 << 24 | 461067;
                  bkctflqpmnptkckehdv(var1, var37, var38, var40, var53 + 2.0);
                  bkctflqpmnptkckehdv(var1, var37, var39, var40, var53 + 2.0);
                  bkctflqpmnptkckehdv(var1, var37, var38, var45, var53);
                  bkctflqpmnptkckehdv(var1, var37, var39, var45, var53);
               }
            }

            if (var44.equals("Arrow 3D") || var44.equals("Both")) {
               double var48 = this.benumylyzzmtucdkghr("3D Size", 0.18) * var8;
               double var51 = Math.max(2.0, this.benumylyzzmtucdkghr("Line Width", 1.5));
               double var54 = Math.max(this.y + 44 + var48 + var51, var6 - 1.8 * var8 - this.benumylyzzmtucdkghr("3D Distance", 0.45) * var8);
               bkctflqpmnptkckehdv(var1, var4, var54, var48, var45, var51);
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, com.bulletclient.client.module.modules.render.bqvfnbleutdmpguxhqn var3) {
      String var4 = bbcglqelqwpwufglbtm[this.bmkeziajqvpdhsaybkf];
      btaykxshdwqketntxcm.bkctflqpmnptkckehdv var5 = btaykxshdwqketntxcm.btugstcvpxyabfnqala(var4);
      if (var5 == null) {
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1, var2, "Join a world to preview native storage", this.x, this.bwubobsbbfussgcskut, this.y + 112, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
         );
      } else {
         double var6 = this.x + this.bwubobsbbfussgcskut * 0.5;
         double var8 = this.y + this.bhfuvhyftwmtzjuykhj - 66;
         double var10 = var4.equals("Chest Minecart") ? 0.98 : 1.0;
         double var12 = var4.equals("Chest Minecart") ? 0.7 : 1.0;
         float var14 = (float)Math.min(
            (this.bwubobsbbfussgcskut - 78) / Math.max(2.0F, var5.width() + var5.depth()),
            (this.bhfuvhyftwmtzjuykhj - 128) / Math.max(1.5, var5.height() + 0.5)
         );
         if (btaykxshdwqketntxcm.bkctflqpmnptkckehdv(var1, var5, this.x + 5, this.x + this.bwubobsbbfussgcskut - 5, (float)var8, var14, -0.62F, 0.3F)) {
            var1.method_71048();
            btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[] var15 = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var6, var8, var14, var10, var12, var10, -0.62F, 0.3F);
            if (this.bosdmaisuxpyedaqqvy(var4)) {
               if (this.bosdmaisuxpyedaqqvy("Filled")) {
                  bkctflqpmnptkckehdv(var1, var15, var3.benumylyzzmtucdkghr(var4, (float)this.benumylyzzmtucdkghr("Fill Opacity", 0.15)));
               }

               if (this.bosdmaisuxpyedaqqvy("Box")) {
                  this.bkctflqpmnptkckehdv(
                     var1,
                     var15,
                     var3.benumylyzzmtucdkghr(var4, (float)this.benumylyzzmtucdkghr("Alpha", 0.85)),
                     this.benumylyzzmtucdkghr("Line Width", 1.5),
                     "Full",
                     false,
                     false
                  );
               }

               if (this.bosdmaisuxpyedaqqvy("Tracer")) {
                  bkctflqpmnptkckehdv(
                     var1,
                     new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var6, this.y + this.bhfuvhyftwmtzjuykhj - 31),
                     new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var6, var8 - var12 * var14 * 0.5),
                     var3.benumylyzzmtucdkghr(var4, (float)this.benumylyzzmtucdkghr("Alpha", 0.85)),
                     this.benumylyzzmtucdkghr("Line Width", 1.5),
                     false
                  );
               }
            }

            bdluwaykotlusfilabl.benumylyzzmtucdkghr(
               var1,
               var2,
               bbhnybeopqxtbrlmiuk[this.bmkeziajqvpdhsaybkf] + "  /  " + (this.bmkeziajqvpdhsaybkf + 1) + " of " + bbcglqelqwpwufglbtm.length,
               this.x,
               this.bwubobsbbfussgcskut,
               this.y + this.bhfuvhyftwmtzjuykhj - 40,
               bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
            );
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, double var1, double var3, double var5, double var7, double var9, int var11, double var12) {
      for (int var14 = 0; var14 < 48; var14++) {
         double var15 = var14 * Math.PI / 24.0;
         double var17 = (var14 + 1) * Math.PI / 24.0;
         bkctflqpmnptkckehdv(
            var0,
            btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var1, var3, var5, Math.cos(var15) * var9, var7, Math.sin(var15) * var9, 0.45F, 0.1F),
            btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var1, var3, var5, Math.cos(var17) * var9, var7, Math.sin(var17) * var9, 0.45F, 0.1F),
            var11,
            var12
         );
      }
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[] var2, int var3, double var4, String var6, boolean var7, boolean var8
   ) {
      if (var6.equals("2D")) {
         double var21 = var2[0].x();
         double var22 = var21;
         double var23 = var2[0].y();
         double var15 = var23;

         for (btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var20 : var2) {
            var21 = Math.min(var21, var20.x());
            var22 = Math.max(var22, var20.x());
            var23 = Math.min(var23, var20.y());
            var15 = Math.max(var15, var20.y());
         }

         btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[] var24 = new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[]{
            new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var21, var23),
            new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var22, var23),
            new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var22, var15),
            new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var21, var15)
         };

         for (int var25 = 0; var25 < 4; var25++) {
            bkctflqpmnptkckehdv(var1, var24[var25], var24[(var25 + 1) % 4], var3, var4);
         }
      } else {
         for (int var9 = 0; var9 < 8; var9++) {
            for (int var13 : new int[]{1, 2, 4}) {
               int var14 = var9 ^ var13;
               if (var9 < var14) {
                  if (var6.equals("Corners")) {
                     bkctflqpmnptkckehdv(
                        var1,
                        var2[var9],
                        btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var2[var9], var2[var14], this.benumylyzzmtucdkghr("Corner Length", 0.25)),
                        var3,
                        var4,
                        var7,
                        var8
                     );
                     bkctflqpmnptkckehdv(
                        var1,
                        var2[var14],
                        btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var2[var14], var2[var9], this.benumylyzzmtucdkghr("Corner Length", 0.25)),
                        var3,
                        var4,
                        var7,
                        var8
                     );
                  } else {
                     bkctflqpmnptkckehdv(var1, var2[var9], var2[var14], var3, var4, var7, var8);
                  }
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0,
      btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var1,
      btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var2,
      int var3,
      double var4,
      boolean var6,
      boolean var7
   ) {
      if (var6) {
         bkctflqpmnptkckehdv(var0, var1, var2, bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3, (var3 >>> 24) / 255.0F * 0.15F), var4 + 5.0);
         bkctflqpmnptkckehdv(var0, var1, var2, bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3, (var3 >>> 24) / 255.0F * 0.35F), var4 + 2.0);
      } else if (var7) {
         bkctflqpmnptkckehdv(var0, var1, var2, bgcwxjkavapwgrndxbe.btktsyzjpevueiiqpxe(var3, 0.25F), var4 + 1.5);
      }

      bkctflqpmnptkckehdv(var0, var1, var2, var6 ? bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var3, 0.7F) : var3, var4);
   }

   static void bkctflqpmnptkckehdv(
      class_332 var0, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var1, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var2, int var3, double var4, boolean var6
   ) {
      for (int var7 = 0; var7 < 8; var7++) {
         double var8 = var7 / 8.0;
         double var10 = (var7 + 1) / 8.0;
         int var12 = var6 ? bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3, (var3 >>> 24) / 255.0F * (float)(0.08 + 0.92 * var10)) : var3;
         bkctflqpmnptkckehdv(
            var0,
            new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var1.x() + (var2.x() - var1.x()) * var8, var1.y() + (var2.y() - var1.y()) * var8),
            new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var1.x() + (var2.x() - var1.x()) * var10, var1.y() + (var2.y() - var1.y()) * var10),
            var12,
            var4
         );
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, double var1, double var3, double var5, int var7, double var8) {
      btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var10 = new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var1, var3 - var5);
      btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var11 = new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var1 - var5 * 0.7, var3 + var5 * 0.5);
      btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var12 = new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var1 + var5 * 0.7, var3 + var5 * 0.5);
      benumylyzzmtucdkghr(var0, new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[]{var10, var11, var12}, var7);
      bkctflqpmnptkckehdv(var0, var10, var11, var7, var8);
      bkctflqpmnptkckehdv(var0, var11, var12, var7, var8);
      bkctflqpmnptkckehdv(var0, var12, var10, var7, var8);
   }

   private static void benumylyzzmtucdkghr(class_332 var0, double var1, double var3, double var5, int var7, double var8) {
      for (int var10 = 0; var10 < 32; var10++) {
         double var11 = var10 * Math.PI / 16.0;
         double var13 = (var10 + 1) * Math.PI / 16.0;
         bkctflqpmnptkckehdv(
            var0,
            new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var1 + Math.cos(var11) * var5, var3 + Math.sin(var11) * var5 * 0.36),
            new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var1 + Math.cos(var13) * var5, var3 + Math.sin(var13) * var5 * 0.36),
            var7,
            var8
         );
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var1, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var2, int var3, double var4
   ) {
      Matrix3x2fStack var6 = var0.method_51448();
      var6.pushMatrix();

      try {
         var6.translate((float)var1.x(), (float)var1.y());
         var6.rotate((float)Math.atan2(var2.y() - var1.y(), var2.x() - var1.x()));
         int var7 = Math.max(1, (int)Math.round(var4));
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
            var0, 0, -var7 / 2, Math.max(1, (int)Math.ceil(Math.hypot(var2.x() - var1.x(), var2.y() - var1.y()))), var7, var3
         );
      } finally {
         var6.popMatrix();
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[] var1, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var2, double var3, int var5
   ) {
      if (var5 >>> 24 != 0) {
         int var6 = Math.max(1, (int)Math.round(var3));
         int var7 = (int)Math.round(var2.x() - var6 * 0.5);
         int var8 = (int)Math.round(var2.y() - var6 * 0.5);
         byte var9 = 64;
         var0.method_25293(
            btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv.BLOOM_PIPELINE,
            btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv.BLOOM,
            var7,
            var8,
            0.0F,
            0.0F,
            var6,
            var6,
            var9,
            var9,
            var9,
            var9,
            bmjkoqbxfhimbhwmopz.bdgfbgsckizzhdrrhrw(var5)
         );
         Matrix3x2f var10 = new Matrix3x2f(var0.method_51448());
         double var11 = class_310.method_1551().method_22683().method_4495() * Math.hypot(var10.m00(), var10.m01());
         if (Double.isFinite(var11) && !(var11 <= 0.0)) {
            var0.field_59826.method_70919(new btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var10, var1, var5, 0.5 / var11, var0.field_44659.method_70863()));
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[] var1, int var2) {
      benumylyzzmtucdkghr(var0, new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[]{var1[1], var1[3], var1[7], var1[5]}, var2);
      benumylyzzmtucdkghr(var0, new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[]{var1[4], var1[5], var1[7], var1[6]}, var2);
      benumylyzzmtucdkghr(var0, new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[]{var1[2], var1[3], var1[7], var1[6]}, var2);
   }

   private static void benumylyzzmtucdkghr(class_332 var0, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[] var1, int var2) {
      double var3 = var1[0].y();
      double var5 = var3;

      for (btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var10 : var1) {
         var3 = Math.min(var3, var10.y());
         var5 = Math.max(var5, var10.y());
      }

      for (int var19 = (int)Math.floor(var3); var19 < (int)Math.ceil(var5); var19++) {
         double var20 = var19 + 0.5;
         double var21 = Double.POSITIVE_INFINITY;
         double var12 = Double.NEGATIVE_INFINITY;

         for (int var14 = 0; var14 < var1.length; var14++) {
            btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var15 = var1[var14];
            btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var16 = var1[(var14 + 1) % var1.length];
            if (var15.y() <= var20 && var16.y() > var20 || var16.y() <= var20 && var15.y() > var20) {
               double var17 = var15.x() + (var20 - var15.y()) * (var16.x() - var15.x()) / (var16.y() - var15.y());
               var21 = Math.min(var21, var17);
               var12 = Math.max(var12, var17);
            }
         }

         if (var21 < var12) {
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, (int)Math.floor(var21), var19, Math.max(1, (int)Math.ceil(var12) - (int)Math.floor(var21)), 1, var2);
         }
      }
   }

   private boolean bosdmaisuxpyedaqqvy(String var1) {
      return this.benmguhjzawzhbuvdav.get(var1) instanceof com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var2 && var2.bmwcsftxhkayxvxszyk();
   }

   private String bowcxqfcmiqxuqqpbbc(String var1, String var2) {
      return this.benmguhjzawzhbuvdav.get(var1) instanceof com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var3 ? var3.bftnhtyrririhlmzfns() : var2;
   }

   private double benumylyzzmtucdkghr(String var1, double var2) {
      double var4 = this.benmguhjzawzhbuvdav.get(var1) instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var6
         ? var6.bhjfvyxsgudcgswdbor()
         : var2;
      return Double.isFinite(var4) ? var4 : var2;
   }

   private record bkctflqpmnptkckehdv(Matrix3x2f pose, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[] corners, int color, double halfStroke, class_8030 scissorArea)
      implements class_11244 {
      private static final class_2960 BLOOM = class_2960.method_60655("bulletclient", "textures/reference/bloom.png");
      private static final RenderPipeline BLOOM_PIPELINE = additive(class_10799.field_56883, "player_gradient_preview_bloom");
      private static final RenderPipeline GEOMETRY_PIPELINE = additive(class_10799.field_56879, "player_gradient_preview");

      private static RenderPipeline additive(RenderPipeline var0, String var1) {
         return RenderPipeline.builder(new Snippet[]{bpbmvyjjasllmwxqosu.benumylyzzmtucdkghr(var0)})
            .withLocation("bulletclient/" + var1)
            .withBlend(BlendFunction.LIGHTNING)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
      }

      public RenderPipeline comp_4055() {
         return GEOMETRY_PIPELINE;
      }

      public class_11231 comp_4056() {
         return class_11231.method_70899();
      }

      public class_8030 comp_4274() {
         return this.scissorArea;
      }

      public void method_70917(class_4588 var1) {
         int var2 = bmjkoqbxfhimbhwmopz.bhlyshbexvcyigjdcjy(this.color);

         for (int var3 = 0; var3 < bmjkoqbxfhimbhwmopz.bgujwyeqjzjtjfzbgyp(); var3++) {
            int var4 = bmjkoqbxfhimbhwmopz.bwhwfvluddzfkwwokop(var3);
            this.addVertex(var1, this.corners[var4], 0.0, 0.0, bmjkoqbxfhimbhwmopz.bbjgobfpasslrdnzxnz(var4, var2));
         }

         for (byte var20 = 0; var20 < bmjkoqbxfhimbhwmopz.bnsaugkhivhhxbijpzr(); var20 += 2) {
            int var21 = bmjkoqbxfhimbhwmopz.bztrzobnygajsvwdxbf(var20);
            int var5 = bmjkoqbxfhimbhwmopz.bztrzobnygajsvwdxbf(var20 + 1);
            btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var6 = this.corners[var21];
            btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var7 = this.corners[var5];
            double var8 = var7.x() - var6.x();
            double var10 = var7.y() - var6.y();
            double var12 = Math.hypot(var8, var10);
            if (!(var12 <= 1.0E-6)) {
               double var14 = -var10 * this.halfStroke / var12;
               double var16 = var8 * this.halfStroke / var12;
               int var18 = bmjkoqbxfhimbhwmopz.bbjgobfpasslrdnzxnz(var21, this.color);
               int var19 = bmjkoqbxfhimbhwmopz.bbjgobfpasslrdnzxnz(var5, this.color);
               this.addVertex(var1, var6, var14, var16, var18);
               this.addVertex(var1, var7, var14, var16, var19);
               this.addVertex(var1, var7, -var14, -var16, var19);
               this.addVertex(var1, var6, -var14, -var16, var18);
            }
         }
      }

      private void addVertex(class_4588 var1, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var2, double var3, double var5, int var7) {
         var1.method_70815(this.pose, (float)(var2.x() + var3), (float)(var2.y() + var5)).method_39415(var7);
      }

      public class_8030 comp_4069() {
         return this.scissorArea;
      }
   }
}
