package com.bulletclient.client.ui;

import com.bulletclient.client.util.bfnovcydpakgdbvmmtz;
import com.bulletclient.client.util.bgzaducvwdwuxiksyav;
import com.bulletclient.client.util.bidrlttswdcdyftowfe;
import com.bulletclient.client.util.bjsrnjlsuiuzuawrjxu;
import com.bulletclient.client.util.bjuxukgylcsbedognww;
import com.bulletclient.client.util.bqhugqakrgdlophkxjs;
import com.bulletclient.client.util.bqxnpeqcjtzsnnivdcq;
import com.bulletclient.client.util.bttayomqqdisfawluxa;
import com.bulletclient.client.util.budzcmqzxpmvwvnqgqv;
import com.bulletclient.client.util.bxrvlhdblkyivcucihw;
import com.bulletclient.client.util.bympmmfejkiupmgcybq;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Future;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_11909;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_7923;
import org.joml.Matrix3x2fStack;

public final class bsxubcxqdnuuobulofm extends class_437 {
   private final com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr bqslyzarczripvuasti;
   private final class_437 bzeikwgvmxjuravzsrf;
   private final List<bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv> byvrwxocqqcxidbclgi = new ArrayList();
   private bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bpfbxnnsjqysvfhxxrp;
   private long balanuelnrwdbgphnrh;
   private bqhugqakrgdlophkxjs.bfxqezogxjgsojjjzvw bxjcxjstljwkhrgwlqk = new bqhugqakrgdlophkxjs.bfxqezogxjgsojjjzvw(
      List.of(), false, "Looking for your schematics..."
   );
   private Future<?> bgljcjkogyzlmiamhyk;
   private long bqyatjuvvianukpszsl;
   private boolean bbyqkpbgykuxfyclqxa;
   private boolean bmpolqofhbvkkntgqry;
   private boolean blgbysyvntiihnunzvu;
   private String bmshumlxvugwswwbqpr = "";
   private int bftoewltnzuvnnxbext;
   private int bddrhirednhnmbcjafu;
   private int bdawqdnobsqnaxhuxet;
   private int brzmvdqzuwstxbohyrz;
   private int bhgvicztkhmnhcjgncv;
   private int bzfuhbxvxcpbedbzapc;
   private bidrlttswdcdyftowfe bcqozjgceryqflnyxys;
   private bympmmfejkiupmgcybq.bkctflqpmnptkckehdv bhlhymtcfkybelnzqup = bympmmfejkiupmgcybq.bkctflqpmnptkckehdv.empty();
   private long bhdzuqgannlfthrqosr;
   private bqxnpeqcjtzsnnivdcq bfeduxazubimrqdmygi;
   private final Map<String, class_1799> bmznsrmsswnjiwslwer = new HashMap();
   private float bavulbzacwxhuaqwlmj = 1.0F;

   private int befdkyxdvwlsgqbwruu(double var1) {
      return (int)Math.floor(var1 / this.bavulbzacwxhuaqwlmj);
   }

   public bsxubcxqdnuuobulofm(com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var1, class_437 var2) {
      super(class_2561.method_43470("AutoBuilder"));
      this.bqslyzarczripvuasti = var1;
      this.bzeikwgvmxjuravzsrf = var2;
      this.blgbysyvntiihnunzvu = var1.bkggsyzgtnxuniwygyt().phase() == bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.EMPTY;
   }

   protected void method_25426() {
      this.bpfbxnnsjqysvfhxxrp = null;
      this.bbyqkpbgykuxfyclqxa = true;
      this.byvrwxocqqcxidbclgi.clear();
      if (this.bxjcxjstljwkhrgwlqk.entries().isEmpty() && !this.bmpolqofhbvkkntgqry) {
         this.bxqegnymqbwnrqvpjqo();
      }
   }

   private void bxqegnymqbwnrqvpjqo() {
      if (this.bgljcjkogyzlmiamhyk != null) {
         this.bgljcjkogyzlmiamhyk.cancel(true);
      }

      long var1 = ++this.bqyatjuvvianukpszsl;
      this.bmpolqofhbvkkntgqry = true;
      this.bmshumlxvugwswwbqpr = "";
      ArrayList var3 = new ArrayList();
      var3.add(new bqhugqakrgdlophkxjs.benumylyzzmtucdkghr(FabricLoader.getInstance().getGameDir().resolve("schematics"), "Schematics"));
      var3.add(new bqhugqakrgdlophkxjs.benumylyzzmtucdkghr(FabricLoader.getInstance().getConfigDir().resolve("bclient/schematics"), "Bullet schematics"));
      String var4 = System.getProperty("user.home", "");
      if (!var4.isBlank()) {
         var3.add(new bqhugqakrgdlophkxjs.benumylyzzmtucdkghr(Path.of(var4).resolve("Downloads"), "Downloads"));
      }

      try {
         this.bgljcjkogyzlmiamhyk = bjuxukgylcsbedognww.bowcxqfcmiqxuqqpbbc(() -> {
            try {
               bqhugqakrgdlophkxjs.bfxqezogxjgsojjjzvw var4x = bqhugqakrgdlophkxjs.brjmflnnuwtobramjjj(var3);
               this.field_22787.execute(() -> {
                  if (this.bbyqkpbgykuxfyclqxa && var1 == this.bqyatjuvvianukpszsl) {
                     this.bxjcxjstljwkhrgwlqk = var4x;
                     this.bmpolqofhbvkkntgqry = false;
                     this.bhgvicztkhmnhcjgncv = 0;
                  }
               });
            } catch (RuntimeException var5) {
               this.field_22787.execute(() -> this.byfbkffefszbolnfgdo(var1));
            }
         });
      } catch (RuntimeException var6) {
         this.byfbkffefszbolnfgdo(var1);
      }
   }

   private void byfbkffefszbolnfgdo(long var1) {
      if (this.bbyqkpbgykuxfyclqxa && var1 == this.bqyatjuvvianukpszsl) {
         this.bmpolqofhbvkkntgqry = false;
         this.bmshumlxvugwswwbqpr = "Could not scan files. Click Refresh to try again.";
      }
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      bxlrbwggitbjmynjyzm.bciumsovdbasitjkamh();
      if (!StreamProofOverlay.btktsyzjpevueiiqpxe(var1)) {
         this.method_57734(var1);
      }

      this.byvrwxocqqcxidbclgi.clear();
      bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw var5 = this.bqslyzarczripvuasti.bkggsyzgtnxuniwygyt();
      this.bavulbzacwxhuaqwlmj = bppcmjrmxvophcgjrur.bkctflqpmnptkckehdv(this.field_22787, var1.method_51421(), var1.method_51443(), 584, 464);
      int var6 = (int)(var1.method_51421() / this.bavulbzacwxhuaqwlmj);
      int var7 = (int)(var1.method_51443() / this.bavulbzacwxhuaqwlmj);
      var2 = this.befdkyxdvwlsgqbwruu(var2);
      var3 = this.befdkyxdvwlsgqbwruu(var3);
      float var8 = this.bavulbzacwxhuaqwlmj * this.field_22787.method_22683().method_4495();
      class_327 var9 = bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(10.5F, var8, this.field_22787.field_1772);
      class_327 var10 = bxrvlhdblkyivcucihw.batqmzqcbmuzfjtbnmu(15.0F, var8);
      if (var10 == null) {
         var10 = bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(15.0F, var8, this.field_22787.field_1772);
      }

      this.bcqozjgceryqflnyxys = bidrlttswdcdyftowfe.fit(var6, var7);
      this.bddrhirednhnmbcjafu = this.bcqozjgceryqflnyxys.width();
      this.bftoewltnzuvnnxbext = this.bcqozjgceryqflnyxys.left();
      int var11 = this.bcqozjgceryqflnyxys.top();
      int var12 = var11 + this.bcqozjgceryqflnyxys.height();
      this.bdawqdnobsqnaxhuxet = this.bcqozjgceryqflnyxys.bodyTop();
      this.brzmvdqzuwstxbohyrz = this.bcqozjgceryqflnyxys.bodyBottom();
      var1.method_25294(0, 0, var1.method_51421(), var1.method_51443(), bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bojhnlioptmdeivewmd, 0.28F));
      Matrix3x2fStack var13 = var1.method_51448();
      var13.pushMatrix();
      var13.scale(this.bavulbzacwxhuaqwlmj, this.bavulbzacwxhuaqwlmj);

      try {
         bkqwgsrictoqtiazwbn.bvgzgwrclrwtmyyzdmz(var1, this.bftoewltnzuvnnxbext, var11, this.bddrhirednhnmbcjafu, var12 - var11, 20);
         var1.method_25294(this.bftoewltnzuvnnxbext + 18, var11 + 52, this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu - 18, var11 + 53, 385875967);
         bfxqezogxjgsojjjzvw(
            var1,
            var10,
            bkctflqpmnptkckehdv(
               var10, !this.blgbysyvntiihnunzvu && !var5.name().isBlank() ? bwijabzmdztepdtymmn(var5.name()) : "AutoBuilder", this.bddrhirednhnmbcjafu - 194
            ),
            this.bftoewltnzuvnnxbext + 18,
            var11 + 10,
            bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
         this.bkctflqpmnptkckehdv(
            var1,
            var9,
            this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu - 166,
            var11 + 10,
            72,
            22,
            "Settings",
            true,
            false,
            var2,
            var3,
            () -> this.field_22787.method_1507(new bdratrbhkavtflktchi(this.bqslyzarczripvuasti, this))
         );
         this.bkctflqpmnptkckehdv(
            var1, var9, this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu - 88, var11 + 10, 76, 22, "Close", true, false, var2, var3, this::method_25419
         );
         bfxqezogxjgsojjjzvw(
            var1,
            var9,
            this.blgbysyvntiihnunzvu ? "Choose a schematic" : bkctflqpmnptkckehdv(var9, var5.name(), this.bddrhirednhnmbcjafu - 194),
            this.bftoewltnzuvnnxbext + 18,
            var11 + 35,
            -6314311
         );
         this.bkctflqpmnptkckehdv(
            var1,
            var9,
            this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu - 82,
            var11 + 38,
            70,
            22,
            this.blgbysyvntiihnunzvu ? "Refresh" : "Schematics",
            !this.bmpolqofhbvkkntgqry || !this.blgbysyvntiihnunzvu,
            false,
            var2,
            var3,
            () -> {
               if (this.blgbysyvntiihnunzvu) {
                  this.bxqegnymqbwnrqvpjqo();
               } else {
                  this.blgbysyvntiihnunzvu = true;
                  this.bhgvicztkhmnhcjgncv = 0;
               }
            }
         );
         var1.method_44379(
            this.bftoewltnzuvnnxbext + 8,
            this.bdawqdnobsqnaxhuxet,
            this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu - 8,
            Math.max(this.bdawqdnobsqnaxhuxet, this.brzmvdqzuwstxbohyrz)
         );

         try {
            int var14 = this.blgbysyvntiihnunzvu ? this.bkctflqpmnptkckehdv(var1, var9, var2, var3) : this.bkctflqpmnptkckehdv(var1, var9, var5, var2, var3);
            this.bzfuhbxvxcpbedbzapc = Math.max(0, var14 + this.bhgvicztkhmnhcjgncv - this.brzmvdqzuwstxbohyrz + 8);
            this.bhgvicztkhmnhcjgncv = Math.max(0, Math.min(this.bzfuhbxvxcpbedbzapc, this.bhgvicztkhmnhcjgncv));
         } finally {
            var1.method_44380();
         }

         if (this.bzfuhbxvxcpbedbzapc > 0) {
            int var26 = Math.max(1, this.brzmvdqzuwstxbohyrz - this.bdawqdnobsqnaxhuxet);
            int var15 = Math.max(12, var26 * var26 / (var26 + this.bzfuhbxvxcpbedbzapc));
            int var16 = this.bdawqdnobsqnaxhuxet + (var26 - var15) * this.bhgvicztkhmnhcjgncv / this.bzfuhbxvxcpbedbzapc;
            var1.method_25294(
               this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu - 5,
               var16,
               this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu - 3,
               var16 + var15,
               bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
            );
         }

         this.bkctflqpmnptkckehdv(var1, var9, var5, this.bcqozjgceryqflnyxys.statusTop());
         this.bkctflqpmnptkckehdv(var1, var9, var5, this.bcqozjgceryqflnyxys.footerTop(), var2, var3);
      } finally {
         var13.popMatrix();
      }
   }

   private int bkctflqpmnptkckehdv(class_332 var1, class_327 var2, int var3, int var4) {
      int var5 = this.bdawqdnobsqnaxhuxet + 6 - this.bhgvicztkhmnhcjgncv;
      var5 = this.benumylyzzmtucdkghr(
         var1,
         var2,
         "Your Downloads and schematics folders appear here automatically. Click a file to load it.",
         var5,
         bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
      );
      if (this.bxjcxjstljwkhrgwlqk.entries().isEmpty()) {
         var5 += 8;
         return this.benumylyzzmtucdkghr(
            var1,
            var2,
            this.bmpolqofhbvkkntgqry ? "Looking for .schem and .litematic files..." : this.bxjcxjstljwkhrgwlqk.message(),
            var5,
            bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
      } else {
         var5 += 8;

         for (bqhugqakrgdlophkxjs.bkctflqpmnptkckehdv var7 : this.bxjcxjstljwkhrgwlqk.entries()) {
            boolean var9 = var5 + 38 > this.bdawqdnobsqnaxhuxet && var5 < this.brzmvdqzuwstxbohyrz;
            if (var9) {
               boolean var10 = var3 >= this.bftoewltnzuvnnxbext + 12
                  && var3 < this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu - 12
                  && var4 >= Math.max(var5, this.bdawqdnobsqnaxhuxet)
                  && var4 < Math.min(var5 + 38, this.brzmvdqzuwstxbohyrz);
               bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.bftoewltnzuvnnxbext + 12, var5, this.bddrhirednhnmbcjafu - 24, 38, false, var10);
               bfxqezogxjgsojjjzvw(
                  var1,
                  var2,
                  bkctflqpmnptkckehdv(var2, var7.name(), this.bddrhirednhnmbcjafu - 44),
                  this.bftoewltnzuvnnxbext + 20,
                  var5 + 5,
                  bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
               );
               String var11 = var7.name().toLowerCase(Locale.ROOT).endsWith(".litematic") ? "Litematic" : "Schematic";
               bfxqezogxjgsojjjzvw(
                  var1,
                  var2,
                  bkctflqpmnptkckehdv(var2, var7.folder() + "  /  " + var11 + "  /  " + bgpglwpfuqryfwhmwcz(var7.bytes()), this.bddrhirednhnmbcjafu - 44),
                  this.bftoewltnzuvnnxbext + 20,
                  var5 + 22,
                  bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
               );
               int var12 = Math.max(var5, this.bdawqdnobsqnaxhuxet);
               int var13 = Math.min(var5 + 38, this.brzmvdqzuwstxbohyrz);
               this.byvrwxocqqcxidbclgi
                  .add(
                     new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
                        this.bftoewltnzuvnnxbext + 12, var12, this.bddrhirednhnmbcjafu - 24, var13 - var12, true, () -> {
                           this.bqslyzarczripvuasti.bqvfnbleutdmpguxhqn(var7.path());
                           this.blgbysyvntiihnunzvu = false;
                           this.bhgvicztkhmnhcjgncv = 0;
                        }
                     )
                  );
            }

            var5 += 44;
         }

         return var5;
      }
   }

   private int bkctflqpmnptkckehdv(class_332 var1, class_327 var2, bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw var3, int var4, int var5) {
      bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv var6 = var3.loaded();
      if (var6 == null) {
         return this.benumylyzzmtucdkghr(var1, var2, var3.message(), this.bdawqdnobsqnaxhuxet + 10, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo());
      } else {
         if (System.nanoTime() - this.bhdzuqgannlfthrqosr > 100000000L || this.bfeduxazubimrqdmygi != this.bqslyzarczripvuasti.bgeeqoxxjfvvcrwzxyq()) {
            this.bfeduxazubimrqdmygi = this.bqslyzarczripvuasti.bgeeqoxxjfvvcrwzxyq();
            this.bhlhymtcfkybelnzqup = bympmmfejkiupmgcybq.bkctflqpmnptkckehdv(this.field_22787.field_1724, this.bfeduxazubimrqdmygi.bxbghiqqdgmulgswwjg());
            this.bhdzuqgannlfthrqosr = System.nanoTime();
         }

         HashMap var7 = new HashMap(this.bhlhymtcfkybelnzqup.inventory());
         this.bqslyzarczripvuasti.bxpehjloldaahicoipb().forEach((var1x, var2x) -> bttayomqqdisfawluxa.bkctflqpmnptkckehdv(var7, var1x, var2x));
         bttayomqqdisfawluxa.benumylyzzmtucdkghr var8 = bttayomqqdisfawluxa.bkctflqpmnptkckehdv(var6.materials(), var7, this.bhlhymtcfkybelnzqup.packed(), true);
         int var9 = -7940177;
         short var10 = -16512;
         bfxqezogxjgsojjjzvw(
            var1,
            var2,
            this.bqslyzarczripvuasti.bmyoqgfpuzdogcubizh() ? "Get your materials ready" : "Place the world hologram",
            this.bftoewltnzuvnnxbext + 18,
            this.bdawqdnobsqnaxhuxet + 3,
            bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
         boolean var11 = !this.bqslyzarczripvuasti.bpqqekgcizmwugbjhgx()
            && !this.bqslyzarczripvuasti.bmeloikkjylijnazkbh()
            && !this.bqslyzarczripvuasti.brpsijsrypgbhmxlzxa();
         int var12 = this.bddrhirednhnmbcjafu >= 420 ? 4 : 2;
         int var13 = this.bftoewltnzuvnnxbext + 108;
         int var14 = Math.max(1, (this.bddrhirednhnmbcjafu - 126 - (var12 - 1) * 5) / var12);
         bfxqezogxjgsojjjzvw(var1, var2, "Materials from", this.bftoewltnzuvnnxbext + 18, this.bdawqdnobsqnaxhuxet + 28, -5196606);
         bqxnpeqcjtzsnnivdcq[] var15 = new bqxnpeqcjtzsnnivdcq[]{
            bqxnpeqcjtzsnnivdcq.INVENTORY, bqxnpeqcjtzsnnivdcq.SHULKERS, bqxnpeqcjtzsnnivdcq.CHESTS, bqxnpeqcjtzsnnivdcq.ALL
         };

         for (int var16 = 0; var16 < var15.length; var16++) {
            bqxnpeqcjtzsnnivdcq var17 = var15[var16];
            int var18 = var13 + var16 % var12 * (var14 + 5);
            int var19 = this.bdawqdnobsqnaxhuxet + 23 + var16 / var12 * 25;
            this.bkctflqpmnptkckehdv(
               var1, var2, var18, var19, var14, 21, var17.label(), var11, var17 == this.bqslyzarczripvuasti.bgeeqoxxjfvvcrwzxyq(), var4, var5, () -> {
                  this.bqslyzarczripvuasti.bjiyifoxqitfnmmvpoz(var17.label());
                  this.bhdzuqgannlfthrqosr = 0L;
                  this.bhgvicztkhmnhcjgncv = 0;
               }
            );
         }

         int var30 = this.bdawqdnobsqnaxhuxet + (var12 == 4 ? 50 : 75);
         bfxqezogxjgsojjjzvw(var1, var2, "Eat at hunger", this.bftoewltnzuvnnxbext + 18, var30 + 4, -5196606);
         this.bkctflqpmnptkckehdv(
            var1,
            var2,
            this.bftoewltnzuvnnxbext + 108,
            var30,
            23,
            21,
            "−",
            true,
            false,
            var4,
            var5,
            () -> this.bqslyzarczripvuasti.bjxdqckuiesknxsfats(this.bqslyzarczripvuasti.bvzypihpbqgulrvrqbe() - 1)
         );
         bfxqezogxjgsojjjzvw(
            var1,
            var2,
            this.bqslyzarczripvuasti.bvzypihpbqgulrvrqbe() == 0 ? "Off" : this.bqslyzarczripvuasti.bvzypihpbqgulrvrqbe() + " / 20",
            this.bftoewltnzuvnnxbext + 141,
            var30 + 4,
            bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
         this.bkctflqpmnptkckehdv(
            var1,
            var2,
            this.bftoewltnzuvnnxbext + 195,
            var30,
            23,
            21,
            "+",
            true,
            false,
            var4,
            var5,
            () -> this.bqslyzarczripvuasti.bjxdqckuiesknxsfats(this.bqslyzarczripvuasti.bvzypihpbqgulrvrqbe() + 1)
         );
         if (this.bddrhirednhnmbcjafu >= 450) {
            bfxqezogxjgsojjjzvw(
               var1,
               var2,
               bkctflqpmnptkckehdv(var2, this.bqslyzarczripvuasti.bipurzrunktzutcncxy(), this.bddrhirednhnmbcjafu - 253),
               this.bftoewltnzuvnnxbext + 235,
               var30 + 4,
               -7103826
            );
         }

         int var31 = var30 + 32;
         bfxqezogxjgsojjjzvw(
            var1, var2, var8.complete() + " / " + var8.rows().size() + " types ready", this.bftoewltnzuvnnxbext + 18, var31, var8.ready() ? var9 : var10
         );
         this.bkctflqpmnptkckehdv(
            var1,
            var2,
            this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu - 126,
            var31 - 3,
            51,
            18,
            "Outline",
            true,
            this.bqslyzarczripvuasti.bqxedammwhjmhbpqkrm().equals("Outline"),
            var4,
            var5,
            () -> this.bqslyzarczripvuasti.bmthgmwfgwnulgfkqus("Outline")
         );
         this.bkctflqpmnptkckehdv(
            var1,
            var2,
            this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu - 69,
            var31 - 3,
            51,
            18,
            "Solid",
            true,
            this.bqslyzarczripvuasti.bqxedammwhjmhbpqkrm().equals("Solid"),
            var4,
            var5,
            () -> this.bqslyzarczripvuasti.bmthgmwfgwnulgfkqus("Solid")
         );
         bgzaducvwdwuxiksyav var32 = bgzaducvwdwuxiksyav.fit(this.bddrhirednhnmbcjafu - 36, var8.rows().size());
         int var33 = var31 + 24;
         int var20 = Math.min(this.brzmvdqzuwstxbohyrz, var33 + 17);

         for (int var21 = 0; var21 < var32.columns(); var21++) {
            int var22 = this.bftoewltnzuvnnxbext + 18 + var21 * (var32.columnWidth() + var32.gap());
            bfxqezogxjgsojjjzvw(var1, var2, "Material", var22 + 7, var33, -7103826);
            benumylyzzmtucdkghr(var1, var2, "Have / Need", var22 + var32.columnWidth() - 7, var33, -7103826);
         }

         var1.method_44379(
            this.bftoewltnzuvnnxbext + 12, var20, this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu - 12, Math.max(var20, this.brzmvdqzuwstxbohyrz)
         );

         int var40;
         try {
            for (int var34 = 0; var34 < var8.rows().size(); var34++) {
               bttayomqqdisfawluxa.bkctflqpmnptkckehdv var38 = (bttayomqqdisfawluxa.bkctflqpmnptkckehdv)var8.rows().get(var34);
               int var23 = this.bftoewltnzuvnnxbext + 18 + var32.columnX(var34);
               int var24 = var20 + var32.row(var34) * var32.rowHeight() - this.bhgvicztkhmnhcjgncv;
               if (var24 + var32.rowHeight() > var20 && var24 < this.brzmvdqzuwstxbohyrz) {
                  if (var32.row(var34) % 2 == 0) {
                     bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var23, var24, var32.columnWidth(), 23, 4, 673985349, 472132410, 117440511);
                  }

                  class_1799 var25 = this.bitjjyqwkvwrmqanhyo(var38.item());
                  if (!var25.method_7960()) {
                     var1.method_51427(var25, var23 + 6, var24 + 3);
                  }

                  int var26 = Math.min(var32.columnWidth() / 2, var2.method_1727(var38.available() + " / " + var38.needed()) + 12);
                  bfxqezogxjgsojjjzvw(
                     var1,
                     var2,
                     bkctflqpmnptkckehdv(var2, bgrgdzfqbrrqtknjzgi(var38.item()), var32.columnWidth() - var26 - 33),
                     var23 + 29,
                     var24 + 6,
                     -1447184
                  );
                  benumylyzzmtucdkghr(
                     var1, var2, var38.available() + " / " + var38.needed(), var23 + var32.columnWidth() - 7, var24 + 6, var38.ready() ? var9 : var10
                  );
               }
            }

            int var35 = var20 + var32.contentHeight() - this.bhgvicztkhmnhcjgncv + 8;
            var35 = this.benumylyzzmtucdkghr(var1, var2, this.bqslyzarczripvuasti.bszarbxuwbplvuicpex(), var35, -7103826);
            var35 = this.benumylyzzmtucdkghr(var1, var2, this.bqslyzarczripvuasti.bbetrdckynclfdnnmzd(), var35 + 4, -7103826);

            for (String var41 : var6.manualSteps()) {
               var35 = this.benumylyzzmtucdkghr(var1, var2, var41, var35 + 6, var10);
            }

            var40 = var35;
         } finally {
            var1.method_44380();
         }

         return var40;
      }
   }

   private static void benumylyzzmtucdkghr(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5) {
      String var6 = bkctflqpmnptkckehdv(var1, var2, 56);
      bfxqezogxjgsojjjzvw(var0, var1, var6, var3 - var1.method_1727(var6), var4, var5);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw var3, int var4) {
      boolean var6 = var3.phase() == bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.ERROR;
      String var5;
      if (this.blgbysyvntiihnunzvu) {
         var5 = this.bmpolqofhbvkkntgqry
            ? "Looking for your files..."
            : (!this.bmshumlxvugwswwbqpr.isEmpty() ? this.bmshumlxvugwswwbqpr : this.bxjcxjstljwkhrgwlqk.message());
      } else {
         var5 = var3.phase() != bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.LOADING && !var6 ? this.bqslyzarczripvuasti.bmvzrzkeketbzabjbig() : var3.message();
      }

      if (var5.equalsIgnoreCase("Ready to build")) {
         var5 = "";
      }

      var1.method_25294(this.bftoewltnzuvnnxbext + 18, var4 - 4, this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu - 18, var4 - 3, 385875967);
      int var7 = !var6 && (this.bmshumlxvugwswwbqpr.isEmpty() || !this.blgbysyvntiihnunzvu) ? -5261883 : -28014;
      List var8 = benumylyzzmtucdkghr(var2, var5, this.bddrhirednhnmbcjafu - 44);
      int var9 = Math.min(12, Math.max(10, bvkwmhzeisgjkjysjrl.btktsyzjpevueiiqpxe(var2)));

      for (int var10 = 0; var10 < Math.min(2, var8.size()); var10++) {
         String var11 = var10 == 1 && var8.size() > 2
            ? bkctflqpmnptkckehdv(var2, (String)var8.get(var10) + "...", this.bddrhirednhnmbcjafu - 44)
            : (String)var8.get(var10);
         bfxqezogxjgsojjjzvw(var1, var2, var11, this.bftoewltnzuvnnxbext + 18, var4 + 2 + var10 * var9, var7);
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw var3, int var4, int var5, int var6) {
      int var7 = this.bftoewltnzuvnnxbext + 12;
      int var8 = this.bddrhirednhnmbcjafu - 24;
      if (this.blgbysyvntiihnunzvu) {
         this.bkctflqpmnptkckehdv(var1, var2, var7, var4, 42, 24, "Back", true, false, var5, var6, this::method_25419);
         if (var3.phase() != bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.EMPTY) {
            this.bkctflqpmnptkckehdv(var1, var2, var7 + 48, var4, var8 - 48, 24, "Current schematic", true, false, var5, var6, () -> {
               this.blgbysyvntiihnunzvu = false;
               this.bhgvicztkhmnhcjgncv = 0;
            });
         }
      } else {
         boolean var9 = var3.phase() == bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.READY
            && (var3.loaded().survival() == null || var3.loaded().survival().supported());
         boolean var10 = this.bqslyzarczripvuasti.bmeloikkjylijnazkbh() || this.bqslyzarczripvuasti.bpqqekgcizmwugbjhgx();
         boolean var11 = this.bcqozjgceryqflnyxys.stackedFooter();
         int var12 = var11 ? var8 : Math.min(100, Math.max(56, var8 - 112));
         if (!var11) {
            var7 += var8 - var12 - (var10 ? 112 : 0);
         }

         this.bkctflqpmnptkckehdv(
            var1,
            var2,
            var7,
            var4,
            var12,
            24,
            this.bqslyzarczripvuasti.brpsijsrypgbhmxlzxa()
               ? "Checking..."
               : (
                  this.bqslyzarczripvuasti.bpqqekgcizmwugbjhgx()
                     ? "Building..."
                     : (this.bqslyzarczripvuasti.bmyoqgfpuzdogcubizh() ? "Start" : "Place hologram")
               ),
            var9 && !this.bqslyzarczripvuasti.bpqqekgcizmwugbjhgx() && !this.bqslyzarczripvuasti.brpsijsrypgbhmxlzxa(),
            true,
            var5,
            var6,
            () -> {
               if (!this.bqslyzarczripvuasti.bmyoqgfpuzdogcubizh()) {
                  this.bqslyzarczripvuasti.bobqzplnccpedyxrvjk();
               } else if (this.bqslyzarczripvuasti.broqeaxsdxcpqkhryiv()) {
                  this.field_22787.method_1507(null);
               }
            },
            true
         );
         if (!var10 && !var11 && this.bqslyzarczripvuasti.bmyoqgfpuzdogcubizh()) {
            this.bkctflqpmnptkckehdv(
               var1,
               var2,
               this.bftoewltnzuvnnxbext + 12,
               var4,
               52,
               24,
               "Move",
               !this.bqslyzarczripvuasti.brpsijsrypgbhmxlzxa(),
               false,
               var5,
               var6,
               this.bqslyzarczripvuasti::bobqzplnccpedyxrvjk
            );
            this.bkctflqpmnptkckehdv(
               var1,
               var2,
               this.bftoewltnzuvnnxbext + 70,
               var4,
               52,
               24,
               "Scan",
               !this.bqslyzarczripvuasti.brpsijsrypgbhmxlzxa(),
               false,
               var5,
               var6,
               this.bqslyzarczripvuasti::bdspoxsdjpbossfqufv
            );
         }

         if (var10) {
            int var13 = var11 ? var4 + 26 : var4;
            int var14 = var11 ? (var8 - 6) / 2 : 50;
            int var15 = var11 ? var7 : var7 + var12 + 6;
            this.bkctflqpmnptkckehdv(
               var1,
               var2,
               var15,
               var13,
               var14,
               24,
               "Stop",
               this.bqslyzarczripvuasti.bpqqekgcizmwugbjhgx(),
               false,
               var5,
               var6,
               this.bqslyzarczripvuasti::bbcjzsqvhmuwyulqhpe
            );
            this.bkctflqpmnptkckehdv(var1, var2, var15 + var14 + 6, var13, var14, 24, "Reset", true, false, var5, var6, () -> {
               this.bqslyzarczripvuasti.behrvpkqizzhuviibro();
               this.bhgvicztkhmnhcjgncv = 0;
               if (this.bqslyzarczripvuasti.bpqqekgcizmwugbjhgx()) {
                  this.field_22787.method_1507(null);
               }
            });
         }
      }
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1, class_327 var2, int var3, int var4, int var5, int var6, String var7, boolean var8, boolean var9, int var10, int var11, Runnable var12
   ) {
      this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, false);
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1,
      class_327 var2,
      int var3,
      int var4,
      int var5,
      int var6,
      String var7,
      boolean var8,
      boolean var9,
      int var10,
      int var11,
      Runnable var12,
      boolean var13
   ) {
      boolean var14 = var8 && var10 >= var3 && var10 < var3 + var5 && var11 >= var4 && var11 < var4 + var6;
      bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var3, var4, var5, var6, var9 && var8, var14);
      bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
         var1,
         var2,
         bkctflqpmnptkckehdv(var2, var7, Math.max(1, var5 - 8)),
         var3,
         var5,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var4, var6),
         var8 ? -855562 : -8945775
      );
      this.byvrwxocqqcxidbclgi.add(new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var3, var4, var5, var6, var8, var12, var13));
   }

   private int benumylyzzmtucdkghr(class_332 var1, class_327 var2, String var3, int var4, int var5) {
      for (String var7 : benumylyzzmtucdkghr(var2, var3, this.bddrhirednhnmbcjafu - 40)) {
         bfxqezogxjgsojjjzvw(var1, var2, var7, this.bftoewltnzuvnnxbext + 20, var4, var5);
         var4 += Math.max(13, bvkwmhzeisgjkjysjrl.btktsyzjpevueiiqpxe(var2));
      }

      return var4;
   }

   private static List<String> benumylyzzmtucdkghr(class_327 var0, String var1, int var2) {
      String var3 = bqrxejadqphhzhnpirb(var1);
      ArrayList var4 = new ArrayList();

      while (!var3.isEmpty() && var4.size() < 80) {
         String var5 = var0.method_27523(var3, Math.max(1, var2));
         if (var5.isEmpty()) {
            var5 = var3.substring(0, 1);
         }

         if (var5.length() < var3.length()) {
            int var6 = var5.lastIndexOf(32);
            if (var6 > 0) {
               var5 = var5.substring(0, var6);
            }
         }

         var4.add(var5);
         var3 = var3.substring(var5.length()).stripLeading();
      }

      return (List<String>)(var4.isEmpty() ? List.of("") : var4);
   }

   private static String bkctflqpmnptkckehdv(class_327 var0, String var1, int var2) {
      String var3 = bqrxejadqphhzhnpirb(var1);
      return var0.method_1727(var3) <= var2 ? var3 : var0.method_27523(var3, Math.max(0, var2 - var0.method_1727("..."))) + "...";
   }

   private static String bqrxejadqphhzhnpirb(String var0) {
      return var0 == null ? "" : var0.replace('\n', ' ').replace('\r', ' ');
   }

   private static String bgpglwpfuqryfwhmwcz(long var0) {
      return var0 < 1024L ? var0 + " B" : (var0 + 1023L) / 1024L + " KB";
   }

   private class_1799 bitjjyqwkvwrmqanhyo(String var1) {
      return (class_1799)this.bmznsrmsswnjiwslwer.computeIfAbsent(var1, var0 -> {
         try {
            class_1792 var1x = (class_1792)class_7923.field_41178.method_63535(class_2960.method_60654(var0));
            return var1x == null ? class_1799.field_8037 : new class_1799(var1x);
         } catch (RuntimeException var2) {
            return class_1799.field_8037;
         }
      });
   }

   private static String bwijabzmdztepdtymmn(String var0) {
      return var0.replaceFirst("(?i)\\.(litematic|schematic|schem)$", "").replaceFirst("(?i)^bullet[-_ ]*", "").replace('_', ' ').replace('-', ' ');
   }

   private static String bgrgdzfqbrrqtknjzgi(String var0) {
      return var0.replace("minecraft:", "").replace('_', ' ');
   }

   private static void bfxqezogxjgsojjjzvw(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5) {
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var4, var5);
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      if (var1.method_74245() == 0) {
         this.bpfbxnnsjqysvfhxxrp = null;
      }

      if (var1.method_74245() == 0) {
         for (bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var4 : List.copyOf(this.byvrwxocqqcxidbclgi)) {
            if (var4.hit(this.befdkyxdvwlsgqbwruu(var1.comp_4798()), this.befdkyxdvwlsgqbwruu(var1.comp_4799()))) {
               if (var4.enabled()) {
                  if (var4.onRelease()) {
                     this.bpfbxnnsjqysvfhxxrp = var4;
                     this.balanuelnrwdbgphnrh = budzcmqzxpmvwvnqgqv.baumerloqnyeukzqsva();
                  } else {
                     var4.action().run();
                  }
               }

               return true;
            }
         }
      }

      return super.method_25402(var1, var2);
   }

   public boolean method_25406(class_11909 var1) {
      if (var1.method_74245() == 0 && this.bpfbxnnsjqysvfhxxrp != null) {
         bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var2 = this.bpfbxnnsjqysvfhxxrp;
         this.bpfbxnnsjqysvfhxxrp = null;
         if (this.field_22787.field_1755 == this
            && this.field_22787.method_1569()
            && this.balanuelnrwdbgphnrh == budzcmqzxpmvwvnqgqv.baumerloqnyeukzqsva()
            && var2.hit(this.befdkyxdvwlsgqbwruu(var1.comp_4798()), this.befdkyxdvwlsgqbwruu(var1.comp_4799()))) {
            var2.action().run();
         }

         return true;
      } else {
         return super.method_25406(var1);
      }
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      if (bppcmjrmxvophcgjrur.bmmkgxmjvlxlvmqsszn(var7)) {
         return true;
      } else {
         int var9 = this.befdkyxdvwlsgqbwruu(var1);
         int var10 = this.befdkyxdvwlsgqbwruu(var3);
         if (var9 >= this.bftoewltnzuvnnxbext
            && var9 < this.bftoewltnzuvnnxbext + this.bddrhirednhnmbcjafu
            && var10 >= this.bdawqdnobsqnaxhuxet
            && var10 < this.brzmvdqzuwstxbohyrz) {
            this.bhgvicztkhmnhcjgncv = Math.max(0, Math.min(this.bzfuhbxvxcpbedbzapc, this.bhgvicztkhmnhcjgncv - (int)(var7 * 30.0)));
            return true;
         } else {
            return super.method_25401(var1, var3, var5, var7);
         }
      }
   }

   public void method_25432() {
      this.bpfbxnnsjqysvfhxxrp = null;
      this.bbyqkpbgykuxfyclqxa = false;
      this.bqyatjuvvianukpszsl++;
      this.bmpolqofhbvkkntgqry = false;
      if (this.bgljcjkogyzlmiamhyk != null) {
         this.bgljcjkogyzlmiamhyk.cancel(true);
      }
   }

   public void method_25419() {
      this.field_22787.method_1507(this.bzeikwgvmxjuravzsrf);
   }

   public boolean method_25421() {
      return false;
   }

   private record bkctflqpmnptkckehdv(int x, int y, int w, int h, boolean enabled, Runnable action, boolean onRelease) {
      bkctflqpmnptkckehdv(int var1, int var2, int var3, int var4, boolean var5, Runnable var6) {
         this(var1, var2, var3, var4, var5, var6, false);
      }

      boolean hit(double var1, double var3) {
         return var1 >= this.x && var1 < this.x + this.w && var3 >= this.y && var3 < this.y + this.h;
      }
   }
}
