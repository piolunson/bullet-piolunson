package com.bulletclient.client.compat.anubis.gui;

import com.bulletclient.client.compat.anubis.util.bobwzwehhhdsnmvhjhg;
import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bcyeaqzclempixplgps;
import com.bulletclient.client.util.bndngovepvzafusnezu;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_437;

public final class btewvctgzwuxdhjclwb extends brtrqdjaojhkiehriqq {
   private static final int bfnwcihedjnezayknum = 74;
   private static final int btbcbyfsotqsqmllqba = 34;
   private static final int bxchgglfuquhpchhwhf = 30;
   private static final int bhtrpfetwbyhcyfogrv = 56;
   private final com.bulletclient.client.compat.anubis.module.impl.render.brtrqdjaojhkiehriqq bowbyjwdlahookjtrcy;
   private final List<btewvctgzwuxdhjclwb.bfxqezogxjgsojjjzvw> bttxujkepyvlfukbpxd = new ArrayList();
   private String bvndcteukjafoabmecx = "";
   private String brxpnmzptdkxjeztnus = "";
   private String buwpotudoctfmwsyugj = "";
   private String bivazkwfytyexhhjgyc = "";
   private String bvxgpcudsjjbvrwneum = "";
   private String bqrxejadqphhzhnpirb = "";
   private bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv bitjjyqwkvwrmqanhyo;
   private bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv bwijabzmdztepdtymmn;
   private List<bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv> bgrgdzfqbrrqtknjzgi = List.of();
   private List<bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv> bwfofvpjxbqqmpugjvy = List.of();
   private class_4185 bqkqvgrdkneczhplnqo;
   private class_4185 bqkvuckocjzmvbdmkxp;
   private boolean bvyqvzzkmkcvmcmkapj;
   private int bngkmnybykltjerwmep;
   private class_327 bfsrghqadruropqofdr;
   private class_327 bpibbbilqwospechzkq;

   public btewvctgzwuxdhjclwb(class_437 var1, com.bulletclient.client.compat.anubis.module.impl.render.brtrqdjaojhkiehriqq var2) {
      super(var1, "Waypoints");
      this.bowbyjwdlahookjtrcy = var2;
      this.bkctflqpmnptkckehdv(var2.birkdwfmnwcvxwshjft(), !var2.birkdwfmnwcvxwshjft().isBlank());
   }

   @Override
   protected int bdluwaykotlusfilabl() {
      return Math.min(360, super.bdluwaykotlusfilabl());
   }

   @Override
   protected int borvalxlozrjhuuxjgq() {
      int var1 = this.bvyqvzzkmkcvmcmkapj ? 250 : 132 + 34 * Math.max(2, Math.min(6, this.bgrgdzfqbrrqtknjzgi.size()));
      return Math.min(var1, Math.max(196, this.field_22790 - 24));
   }

   @Override
   protected class_327 bhcptxmfkkfatanvrjg() {
      if (this.bfsrghqadruropqofdr == null) {
         this.bfsrghqadruropqofdr = bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(
            10.5F, Math.max(2.0F, this.field_22787.method_22683().method_4495()), this.field_22793
         );
      }

      return this.bfsrghqadruropqofdr;
   }

   @Override
   protected class_327 bebkbgiicfwcoxzhjvh() {
      if (this.bpibbbilqwospechzkq == null) {
         this.bpibbbilqwospechzkq = bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(
            13.0F, Math.max(2.0F, this.field_22787.method_22683().method_4495()), this.field_22793
         );
      }

      return this.bpibbbilqwospechzkq;
   }

   @Override
   protected void bkctflqpmnptkckehdv(class_332 var1) {
      int var2 = 0xFF000000 | bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(1053464, bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts, 0.22F) & 16777215;
      int var3 = 0xFF000000 | bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(592656, bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo, 0.16F) & 16777215;
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1,
         this.left(),
         this.top(),
         this.bdluwaykotlusfilabl(),
         this.borvalxlozrjhuuxjgq(),
         8,
         var2,
         var3,
         bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), 0.28F)
      );
      var1.method_25294(
         this.left() + 16,
         this.top() + 31,
         this.left() + this.bdluwaykotlusfilabl() - 16,
         this.top() + 32,
         bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), 0.55F)
      );
   }

   private int bcbqlqxprgilaoyqcgq() {
      return this.left() + 16;
   }

   private int bwhkeubfxxvlrrnioru() {
      return this.bdluwaykotlusfilabl() - 32;
   }

   private int footer() {
      return this.top() + this.borvalxlozrjhuuxjgq() - 28;
   }

   private int bdratrbhkavtflktchi() {
      return Math.max(1, (this.borvalxlozrjhuuxjgq() - 74 - 48) / 34);
   }

   private int bmwotcneisoiblmrzis() {
      return Math.max(1, (this.bwfofvpjxbqqmpugjvy.size() + this.bdratrbhkavtflktchi() - 1) / this.bdratrbhkavtflktchi());
   }

   private void bxdxajmsfkjpujdopoo() {
      this.bitjjyqwkvwrmqanhyo = null;
      this.brxpnmzptdkxjeztnus = this.bowbyjwdlahookjtrcy.bufurxtobovjmmsizvo();
      this.bclvscjiupdqljjgubw();
      this.bvyqvzzkmkcvmcmkapj = true;
      this.bkctflqpmnptkckehdv("", false);
      this.bcfpuxispeuznnnukaq();
   }

   private void bclvscjiupdqljjgubw() {
      class_310 var1 = class_310.method_1551();
      bndngovepvzafusnezu.benumylyzzmtucdkghr var2 = this.bowbyjwdlahookjtrcy.scope();
      if (var1.field_1724 != null && var2 != null) {
         this.buwpotudoctfmwsyugj = Integer.toString(var1.field_1724.method_31477());
         this.bivazkwfytyexhhjgyc = Integer.toString(var1.field_1724.method_31478());
         this.bvxgpcudsjjbvrwneum = Integer.toString(var1.field_1724.method_31479());
         this.bqrxejadqphhzhnpirb = var2.dimension();
      }
   }

   private void bkctflqpmnptkckehdv(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var1) {
      this.bitjjyqwkvwrmqanhyo = var1;
      this.bvyqvzzkmkcvmcmkapj = true;
      this.brxpnmzptdkxjeztnus = var1.pin().label();
      this.bkctflqpmnptkckehdv("", false);
      this.bcfpuxispeuznnnukaq();
   }

   protected void method_25426() {
      this.bfsrghqadruropqofdr = null;
      this.bpibbbilqwospechzkq = null;
      this.bgrgdzfqbrrqtknjzgi = this.bowbyjwdlahookjtrcy
         .biszmqypuacoyxkfxkb()
         .stream()
         .sorted(Comparator.comparingLong(var0 -> var0.pin().created()).reversed().thenComparing(var0 -> var0.pin().label(), String.CASE_INSENSITIVE_ORDER))
         .toList();
      if (this.bitjjyqwkvwrmqanhyo != null && !this.bgrgdzfqbrrqtknjzgi.contains(this.bitjjyqwkvwrmqanhyo)) {
         this.bitjjyqwkvwrmqanhyo = null;
         this.bvyqvzzkmkcvmcmkapj = false;
      }

      this.bttxujkepyvlfukbpxd.clear();
      if (this.bvyqvzzkmkcvmcmkapj) {
         this.botfyukitwjxupepajb();
      } else {
         this.bziigdqomabhegwdmdh();
      }
   }

   private void bziigdqomabhegwdmdh() {
      int var1 = this.bcbqlqxprgilaoyqcgq();
      int var2 = this.bwhkeubfxxvlrrnioru();
      this.bkctflqpmnptkckehdv("Reload", var1 + var2 - 64, this.top() + 6, 64, () -> {
         boolean var1x = this.bowbyjwdlahookjtrcy.btzynjtrztptxqdxcdo();
         this.bkctflqpmnptkckehdv(var1x ? "Waypoints reloaded" : this.bowbyjwdlahookjtrcy.birkdwfmnwcvxwshjft(), !var1x);
         this.bcfpuxispeuznnnukaq();
      });
      this.bkctflqpmnptkckehdv("Search waypoints", this.bvndcteukjafoabmecx, var1, this.top() + 37, var2 - 108, 128, var1x -> {
         this.bvndcteukjafoabmecx = var1x;
         this.bngkmnybykltjerwmep = 0;
         this.bxlrbwggitbjmynjyzm();
      });
      boolean var3 = this.bowbyjwdlahookjtrcy.scope() != null;
      btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var4 = this.bkctflqpmnptkckehdv(
         var3 ? "New waypoint" : "Join a world", var1 + var2 - 100, this.top() + 37, 100, 20, true, this::bxdxajmsfkjpujdopoo
      );
      var4.field_22763 = var3;

      for (int var5 = 0; var5 < this.bdratrbhkavtflktchi(); var5++) {
         int var6 = var5;
         int var7 = this.top() + 74 + var5 * 34;
         btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var8 = this.bkctflqpmnptkckehdv("Edit waypoint", var1, var7, var2 - 56 - 6, 30, false, () -> {
            bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var2x = this.bgwhwihbukxgcmfkmlw(var6);
            if (var2x != null) {
               this.bkctflqpmnptkckehdv(var2x);
            }
         });
         btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var9 = this.bkctflqpmnptkckehdv("Delete", var1 + var2 - 56, var7, 56, 30, false, () -> {
            bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var2x = this.bgwhwihbukxgcmfkmlw(var6);
            if (var2x != null) {
               this.benumylyzzmtucdkghr(var2x);
            }
         });
         this.bttxujkepyvlfukbpxd.add(new btewvctgzwuxdhjclwb.bfxqezogxjgsojjjzvw(var8, var9));
      }

      int var10 = this.footer();
      this.bqkqvgrdkneczhplnqo = this.bkctflqpmnptkckehdv("Prev", var1, var10, 40, () -> this.brtrqdjaojhkiehriqq(-1));
      this.bqkvuckocjzmvbdmkxp = this.bkctflqpmnptkckehdv("Next", var1 + 44, var10, 40, () -> this.brtrqdjaojhkiehriqq(1));
      if (this.bwijabzmdztepdtymmn != null) {
         this.bkctflqpmnptkckehdv("Undo", var1 + var2 - 112, var10, 50, this::btqrcmqinkfxbqptkfu);
      }

      this.bkctflqpmnptkckehdv("Done", var1 + var2 - 56, var10, 56, this::method_25419);
      this.bxlrbwggitbjmynjyzm();
   }

   private void botfyukitwjxupepajb() {
      int var1 = this.bcbqlqxprgilaoyqcgq();
      int var2 = this.bwhkeubfxxvlrrnioru();
      int var3 = this.footer();
      this.bkctflqpmnptkckehdv("Name", this.brxpnmzptdkxjeztnus, var1, this.top() + 42, var2, 48, var1x -> this.brxpnmzptdkxjeztnus = var1x);
      this.bkctflqpmnptkckehdv("Back", var1, var3, 48, this::bzasaihdbjxonxhsoky);
      if (this.bitjjyqwkvwrmqanhyo == null) {
         int var4 = (var2 - 12) / 3;
         this.bkctflqpmnptkckehdv("X", this.buwpotudoctfmwsyugj, var1, this.top() + 74, var4, 12, var1x -> this.buwpotudoctfmwsyugj = var1x);
         this.bkctflqpmnptkckehdv("Y", this.bivazkwfytyexhhjgyc, var1 + var4 + 6, this.top() + 74, var4, 12, var1x -> this.bivazkwfytyexhhjgyc = var1x);
         this.bkctflqpmnptkckehdv(
            "Z", this.bvxgpcudsjjbvrwneum, var1 + 2 * (var4 + 6), this.top() + 74, var2 - 2 * (var4 + 6), 12, var1x -> this.bvxgpcudsjjbvrwneum = var1x
         );
         this.bkctflqpmnptkckehdv("Dimension ID", this.bqrxejadqphhzhnpirb, var1, this.top() + 106, var2, 256, var1x -> this.bqrxejadqphhzhnpirb = var1x);
         int var5 = (var2 - 6) / 2;
         this.bkctflqpmnptkckehdv("Paste XYZ", var1, this.top() + 132, var5, this::bxjhsnyjtpyjapqaewa);
         this.bkctflqpmnptkckehdv("Use my location", var1 + var5 + 6, this.top() + 132, var2 - var5 - 6, () -> {
            this.bclvscjiupdqljjgubw();
            this.bcfpuxispeuznnnukaq();
         });
         this.bkctflqpmnptkckehdv("Save waypoint", var1 + var2 - 100, var3, 100, 20, true, this::bqxsflxqfxassmhtdkz);
      } else {
         this.bkctflqpmnptkckehdv("Delete", var1 + 54, var3, 54, () -> this.benumylyzzmtucdkghr(this.bitjjyqwkvwrmqanhyo));
         this.bkctflqpmnptkckehdv(
            "Save name",
            var1 + var2 - 90,
            var3,
            90,
            20,
            true,
            () -> this.brtrqdjaojhkiehriqq(this.bowbyjwdlahookjtrcy.bkctflqpmnptkckehdv(this.bitjjyqwkvwrmqanhyo, this.brxpnmzptdkxjeztnus))
         );
         this.bkctflqpmnptkckehdv("Copy XYZ", var1, this.top() + 106, 76, () -> {
            this.field_22787.field_1774.method_1455(bfxqezogxjgsojjjzvw(this.bitjjyqwkvwrmqanhyo));
            this.bkctflqpmnptkckehdv("Coordinates copied", false);
         });
         this.benumylyzzmtucdkghr(var1 + 82, var2 - 82);
      }
   }

   private void bxjhsnyjtpyjapqaewa() {
      bdyoawrbljahdmcyqqi var1 = bdyoawrbljahdmcyqqi.parse(this.field_22787.field_1774.method_1460());
      if (var1 == null) {
         this.bkctflqpmnptkckehdv("Copy X, Y and Z as whole numbers", true);
      } else {
         this.buwpotudoctfmwsyugj = Integer.toString(var1.x());
         this.bivazkwfytyexhhjgyc = Integer.toString(var1.y());
         this.bvxgpcudsjjbvrwneum = Integer.toString(var1.z());
         this.bkctflqpmnptkckehdv("Coordinates pasted", false);
         this.bcfpuxispeuznnnukaq();
      }
   }

   private void benumylyzzmtucdkghr(int var1, int var2) {
      if (this.bowbyjwdlahookjtrcy.bwxijxppfvdbiqososj()) {
         if (!this.bitjjyqwkvwrmqanhyo.persistent()) {
            this.bkctflqpmnptkckehdv(
               "Keep privately",
               var1,
               this.top() + 106,
               var2,
               () -> this.brtrqdjaojhkiehriqq(this.bowbyjwdlahookjtrcy.bssjifcbliuubueddkh(this.bitjjyqwkvwrmqanhyo))
            );
         } else if (bcyeaqzclempixplgps.bjbuqboszjjecjhwvtr(this.bitjjyqwkvwrmqanhyo)) {
            boolean var3 = bcyeaqzclempixplgps.bupjcdexpmkvgzzrtxp(this.bitjjyqwkvwrmqanhyo);
            this.bkctflqpmnptkckehdv(
               var3 ? "Stop sharing" : "Share with friends",
               var1,
               this.top() + 106,
               var2,
               () -> {
                  boolean var2x = bcyeaqzclempixplgps.bxncoqjatpdqxpxgouc(this.bitjjyqwkvwrmqanhyo);
                  this.bkctflqpmnptkckehdv(
                     var2x ? (var3 ? "Waypoint made private" : "Marked for sharing with Bullet friends") : "Could not update waypoint sharing", !var2x
                  );
                  this.bcfpuxispeuznnnukaq();
               }
            );
         }
      }
   }

   private void benumylyzzmtucdkghr(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var1) {
      boolean var2 = this.bowbyjwdlahookjtrcy.bqvfnbleutdmpguxhqn(var1);
      if (var2) {
         this.bwijabzmdztepdtymmn = var1;
      }

      this.brtrqdjaojhkiehriqq(var2);
   }

   private void btqrcmqinkfxbqptkfu() {
      boolean var1 = this.bowbyjwdlahookjtrcy.bvgzgwrclrwtmyyzdmz(this.bwijabzmdztepdtymmn);
      if (var1) {
         this.bwijabzmdztepdtymmn = null;
      }

      this.brtrqdjaojhkiehriqq(var1);
   }

   private void brtrqdjaojhkiehriqq(boolean var1) {
      this.bkctflqpmnptkckehdv(this.bowbyjwdlahookjtrcy.birkdwfmnwcvxwshjft(), !var1);
      if (var1) {
         if (this.bvyqvzzkmkcvmcmkapj && this.bitjjyqwkvwrmqanhyo == null) {
            this.bvndcteukjafoabmecx = "";
            this.bngkmnybykltjerwmep = 0;
         }

         this.bitjjyqwkvwrmqanhyo = null;
         this.bvyqvzzkmkcvmcmkapj = false;
         this.bcfpuxispeuznnnukaq();
      }
   }

   private void bzasaihdbjxonxhsoky() {
      this.bitjjyqwkvwrmqanhyo = null;
      this.bvyqvzzkmkcvmcmkapj = false;
      this.bkctflqpmnptkckehdv("", false);
      this.bcfpuxispeuznnnukaq();
   }

   @Override
   public void method_25419() {
      if (this.bvyqvzzkmkcvmcmkapj) {
         this.bzasaihdbjxonxhsoky();
      } else {
         super.method_25419();
      }
   }

   private void bxlrbwggitbjmynjyzm() {
      String var1 = this.bvndcteukjafoabmecx.strip().toLowerCase(Locale.ROOT);
      this.bwfofvpjxbqqmpugjvy = var1.isEmpty()
         ? this.bgrgdzfqbrrqtknjzgi
         : this.bgrgdzfqbrrqtknjzgi
            .stream()
            .filter(
               var1x -> (var1x.pin().label() + " " + var1x.scope().server() + " " + var1x.scope().dimension() + " " + bfxqezogxjgsojjjzvw(var1x))
                  .toLowerCase(Locale.ROOT)
                  .contains(var1)
            )
            .toList();
      this.brtrqdjaojhkiehriqq(0);
   }

   private bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv bgwhwihbukxgcmfkmlw(int var1) {
      int var2 = this.bngkmnybykltjerwmep * this.bdratrbhkavtflktchi() + var1;
      return var2 < this.bwfofvpjxbqqmpugjvy.size() ? (bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv)this.bwfofvpjxbqqmpugjvy.get(var2) : null;
   }

   private void brtrqdjaojhkiehriqq(int var1) {
      this.bngkmnybykltjerwmep = Math.max(0, Math.min(this.bngkmnybykltjerwmep + var1, this.bmwotcneisoiblmrzis() - 1));

      for (int var2 = 0; var2 < this.bttxujkepyvlfukbpxd.size(); var2++) {
         bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var3 = this.bgwhwihbukxgcmfkmlw(var2);
         btewvctgzwuxdhjclwb.bfxqezogxjgsojjjzvw var4 = (btewvctgzwuxdhjclwb.bfxqezogxjgsojjjzvw)this.bttxujkepyvlfukbpxd.get(var2);
         var4.open.bcqpcjqaynpybhuwhwc = var3;
         var4.open.field_22764 = var4.open.field_22763 = var3 != null;
         var4.remove.field_22764 = var4.remove.field_22763 = var3 != null;
         if (var3 != null) {
            var4.open.method_25355(class_2561.method_43470("Edit " + var3.pin().label()));
            var4.remove.method_25355(class_2561.method_43470("Delete " + var3.pin().label()));
         }
      }

      this.bqkqvgrdkneczhplnqo.field_22763 = this.bngkmnybykltjerwmep > 0;
      this.bqkvuckocjzmvbdmkxp.field_22763 = this.bngkmnybykltjerwmep + 1 < this.bmwotcneisoiblmrzis();
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      int var9 = this.bcbqlqxprgilaoyqcgq();
      if (!this.bvyqvzzkmkcvmcmkapj
         && var7 != 0.0
         && var1 >= var9
         && var1 < var9 + this.bwhkeubfxxvlrrnioru()
         && var3 >= this.top() + 74
         && var3 < this.footer() - 18) {
         this.brtrqdjaojhkiehriqq(var7 > 0.0 ? -1 : 1);
         return true;
      } else {
         return super.method_25401(var1, var3, var5, var7);
      }
   }

   private void bqxsflxqfxassmhtdkz() {
      try {
         boolean var1 = this.bowbyjwdlahookjtrcy
            .bkctflqpmnptkckehdv(
               this.brxpnmzptdkxjeztnus,
               Integer.parseInt(this.buwpotudoctfmwsyugj.strip()),
               Integer.parseInt(this.bivazkwfytyexhhjgyc.strip()),
               Integer.parseInt(this.bvxgpcudsjjbvrwneum.strip()),
               this.bqrxejadqphhzhnpirb.strip()
            );
         this.brtrqdjaojhkiehriqq(var1);
      } catch (NumberFormatException var2) {
         this.bkctflqpmnptkckehdv("Enter whole numbers for X, Y and Z", true);
      }
   }

   @Override
   protected void bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var1) {
      int var2 = this.bcbqlqxprgilaoyqcgq();
      int var3 = this.bwhkeubfxxvlrrnioru();
      int var4 = bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo();
      if (!this.bvyqvzzkmkcvmcmkapj) {
         String var8 = this.bowbyjwdlahookjtrcy.scope() == null ? "Saved across worlds" : "Current world";
         String var9 = this.bwfofvpjxbqqmpugjvy.size()
            + (this.bwfofvpjxbqqmpugjvy.size() == 1 ? " waypoint" : " waypoints")
            + "   "
            + (this.bngkmnybykltjerwmep + 1)
            + "/"
            + this.bmwotcneisoiblmrzis();
         var1.bkctflqpmnptkckehdv(var8, var2, this.top() + 60, var4);
         var1.bkctflqpmnptkckehdv(var9, var2 + var3 - this.bhcptxmfkkfatanvrjg().method_1727(var9), this.top() + 60, var4);
         if (this.bwfofvpjxbqqmpugjvy.isEmpty()) {
            var1.bkctflqpmnptkckehdv(this.bgrgdzfqbrrqtknjzgi.isEmpty() ? "No waypoints yet" : "No matching waypoints", var2, this.top() + 74 + 8, var4);
         }
      } else {
         var1.bkctflqpmnptkckehdv("Name", var2, this.top() + 30, var4);
         if (this.bitjjyqwkvwrmqanhyo == null) {
            String var5 = this.bowbyjwdlahookjtrcy.bwxijxppfvdbiqososj() ? "Saved privately" : "Session only";
            var1.bkctflqpmnptkckehdv(var5, var2 + var3 - this.bhcptxmfkkfatanvrjg().method_1727(var5), this.top() + 30, var4);
            int var6 = (var3 - 12) / 3;
            var1.bkctflqpmnptkckehdv("X", var2, this.top() + 64, var4);
            var1.bkctflqpmnptkckehdv("Y", var2 + var6 + 6, this.top() + 64, var4);
            var1.bkctflqpmnptkckehdv("Z", var2 + 2 * (var6 + 6), this.top() + 64, var4);
            var1.bkctflqpmnptkckehdv("Dimension", var2, this.top() + 96, var4);
         } else {
            var1.bkctflqpmnptkckehdv(
               this.bhcptxmfkkfatanvrjg()
                  .method_27523(bfxqezogxjgsojjjzvw(this.bitjjyqwkvwrmqanhyo) + "   " + bvvjsfohvxmiundfxqx(this.bitjjyqwkvwrmqanhyo), var3),
               var2,
               this.top() + 73,
               var4
            );
            String var7 = this.bitjjyqwkvwrmqanhyo.persistent() ? "Saved" : "Session";
            if (this.bowbyjwdlahookjtrcy.scope() == null) {
               var7 = var7 + "  ·  " + bsxubcxqdnuuobulofm(this.bitjjyqwkvwrmqanhyo);
            }

            var1.bkctflqpmnptkckehdv(var7, var2, this.top() + 87, var4);
         }
      }
   }

   private static String bfxqezogxjgsojjjzvw(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var0) {
      bndngovepvzafusnezu.bkctflqpmnptkckehdv var1 = var0.pin();
      return var1.x() + " " + var1.y() + " " + var1.z();
   }

   private static String bvvjsfohvxmiundfxqx(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var0) {
      String var1 = var0.scope().dimension();

      return switch (var1) {
         case "minecraft:overworld" -> "Overworld";
         case "minecraft:the_nether" -> "Nether";
         case "minecraft:the_end" -> "End";
         default -> var1;
      };
   }

   private static String bsxubcxqdnuuobulofm(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var0) {
      String var1 = var0.scope().server();
      return "World " + var1.substring(0, Math.min(6, var1.length()));
   }

   @Override
   protected class_4185 bkctflqpmnptkckehdv(String var1, int var2, int var3, int var4, Runnable var5) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var4, 20, false, var5);
   }

   private btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(String var1, int var2, int var3, int var4, int var5, boolean var6, Runnable var7) {
      return (btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv)this.method_37063(new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6, var7));
   }

   @Override
   protected class_342 bkctflqpmnptkckehdv(String var1, String var2, int var3, int var4, int var5, int var6, Consumer<String> var7) {
      btewvctgzwuxdhjclwb.benumylyzzmtucdkghr var8 = new btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(this.bhcptxmfkkfatanvrjg(), var3, var4, var5, var1);
      var8.method_1880(var6);
      var8.method_1852(var2 == null ? "" : var2);
      var8.method_47404(class_2561.method_43470(var1));
      if (var7 != null) {
         var8.method_1863(var7);
      }

      return (class_342)this.method_37063(var8);
   }

   private static final class benumylyzzmtucdkghr extends class_342 {
      benumylyzzmtucdkghr(class_327 var1, int var2, int var3, int var4, String var5) {
         super(var1, var2 + 6, var3 + 3, var4 - 12, 14, class_2561.method_43470(var5));
         this.method_1858(false);
      }

      public boolean method_25405(double var1, double var3) {
         return this.method_37303()
            && var1 >= this.method_46426() - 6
            && var1 < this.method_46426() + this.method_25368() + 6
            && var3 >= this.method_46427() - 3
            && var3 < this.method_46427() + this.method_25364() + 3;
      }

      public boolean method_25402(class_11909 var1, boolean var2) {
         if (!this.method_25405(var1.comp_4798(), var1.comp_4799())) {
            return false;
         } else if (super.method_25405(var1.comp_4798(), var1.comp_4799())) {
            return super.method_25402(var1, var2);
         } else {
            double var3 = Math.clamp(var1.comp_4798(), this.method_46426(), this.method_46426() + this.method_25368() - 0.01);
            double var5 = Math.clamp(var1.comp_4799(), this.method_46427(), this.method_46427() + this.method_25364() - 0.01);
            return super.method_25402(new class_11909(var3, var5, var1.comp_4800()), var2);
         }
      }

      public void method_48579(class_332 var1, int var2, int var3, float var4) {
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1, this.method_46426() - 6, this.method_46427() - 3, this.method_25368() + 12, 20, this.method_25370(), this.method_25405(var2, var3)
         );
         this.method_1868(bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao());
         super.method_48579(var1, var2, var3, var4);
      }
   }

   private record bfxqezogxjgsojjjzvw(btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv open, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv remove) {
   }

   private final class bkctflqpmnptkckehdv extends class_4185 {
      private final String byrhbkmhkngaviokuyx;
      private final boolean bstanxjapjwmvqeufmk;
      private bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv bcqpcjqaynpybhuwhwc;

      bkctflqpmnptkckehdv(String var2, int var3, int var4, int var5, int var6, boolean var7, Runnable var8) {
         super(var3, var4, var5, var6, class_2561.method_43470(var2), var1x -> var8.run(), field_40754);
         this.byrhbkmhkngaviokuyx = var2;
         this.bstanxjapjwmvqeufmk = var7;
      }

      protected void method_75752(class_332 var1, int var2, int var3, float var4) {
         int var5 = this.method_46426();
         int var6 = this.method_46427();
         int var7 = this.method_25368();
         int var8 = this.method_25364();
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1, var5, var6, var7, var8, this.field_22763 && this.bstanxjapjwmvqeufmk, this.field_22763 && this.method_25367()
         );
         int var9 = this.field_22763 ? bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo();
         class_327 var10 = btewvctgzwuxdhjclwb.this.bhcptxmfkkfatanvrjg();
         if (this.bcqpcjqaynpybhuwhwc == null) {
            String var12 = var10.method_27523(this.byrhbkmhkngaviokuyx, var7 - 8);
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
               var1, var10, var12, var5 + (var7 - var10.method_1727(var12)) / 2, bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var10, var6, var8), var9
            );
         } else {
            String var11 = btewvctgzwuxdhjclwb.bvvjsfohvxmiundfxqx(this.bcqpcjqaynpybhuwhwc)
               + "   "
               + btewvctgzwuxdhjclwb.bfxqezogxjgsojjjzvw(this.bcqpcjqaynpybhuwhwc)
               + "   "
               + (this.bcqpcjqaynpybhuwhwc.persistent() ? "Saved" : "Session");
            if (btewvctgzwuxdhjclwb.this.bowbyjwdlahookjtrcy.scope() == null) {
               var11 = btewvctgzwuxdhjclwb.bsxubcxqdnuuobulofm(this.bcqpcjqaynpybhuwhwc) + "   " + var11;
            }

            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
               var1, var10, var10.method_27523(this.bcqpcjqaynpybhuwhwc.pin().label(), var7 - 20), var5 + 10, var6 + 4, var9
            );
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
               var1, var10, var10.method_27523(var11, var7 - 20), var5 + 10, var6 + 16, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
            );
         }
      }
   }
}
