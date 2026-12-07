package com.bulletclient.client.compat.anubis.module;

import com.bulletclient.client.compat.anubis.event.bjbuqboszjjecjhwvtr;
import com.bulletclient.client.compat.anubis.event.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.compat.anubis.event.btewvctgzwuxdhjclwb;
import com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.compat.anubis.module.setting.bssjifcbliuubueddkh;
import com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek;
import com.bulletclient.client.module.brtrqdjaojhkiehriqq;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import com.bulletclient.client.util.bmbgtfexqjmlowzobzx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.class_310;

public class bkctflqpmnptkckehdv extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   public static final String bebdyrgerobonvvfukt = "Show in HUD";
   private final String btcdoltxnrjpmsytoay;
   private final bfxqezogxjgsojjjzvw bxrckdzvfxmnzjlcypm;
   private final List<bssjifcbliuubueddkh> bvqtxjyniwszgmmjxgl = new ArrayList();
   private final List<btewvctgzwuxdhjclwb<?>> bncdxfglsjbmefsblxu = new ArrayList();
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bcxjadupbkajitijkqc;
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bosdmaisuxpyedaqqvy;
   private com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx brnavjyuyalholsdzul;
   private boolean bflrernqyijxuvminmv;
   volatile boolean bwhuwxwhsasuqeukpdj;
   private boolean bmqmfqogakvudmvtccj;

   protected bkctflqpmnptkckehdv(String var1, String var2, bfxqezogxjgsojjjzvw var3) {
      this(bgwhwihbukxgcmfkmlw.bowcxqfcmiqxuqqpbbc(var1), var1, var2, var3);
   }

   protected bkctflqpmnptkckehdv(String var1, String var2, String var3, bfxqezogxjgsojjjzvw var4) {
      super(var2, var3, com.bulletclient.client.module.benumylyzzmtucdkghr.bupjcdexpmkvgzzrtxp(var1, var4.name()), brtrqdjaojhkiehriqq.UNAUDITED);
      this.btcdoltxnrjpmsytoay = bgwhwihbukxgcmfkmlw.btaomodwytqnozbssan(var1);
      this.bxrckdzvfxmnzjlcypm = (bfxqezogxjgsojjjzvw)Objects.requireNonNull(var4);
      this.bcxjadupbkajitijkqc = var4 != bfxqezogxjgsojjjzvw.bbwrtuxlrckdvsnvxoq
         ? this.bkctflqpmnptkckehdv("show-in-hud", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Show in HUD", true))
         : null;
      this.bosdmaisuxpyedaqqvy = var4 != bfxqezogxjgsojjjzvw.bbwrtuxlrckdvsnvxoq
         ? this.bkctflqpmnptkckehdv("toggle-message", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Toggle Message", true))
         : null;
      if (this.bosdmaisuxpyedaqqvy != null) {
         this.bosdmaisuxpyedaqqvy.bkctflqpmnptkckehdv(() -> !this.bqfdzjdbqrgtldncdbv());
      }
   }

   protected final <S extends bssjifcbliuubueddkh> S benumylyzzmtucdkghr(S var1) {
      return this.bkctflqpmnptkckehdv(var1.bbqzlhkrjgxbleusvui(), (S)var1);
   }

   protected final <S extends bssjifcbliuubueddkh> S bkctflqpmnptkckehdv(String var1, S var2) {
      for (bssjifcbliuubueddkh var4 : this.bvqtxjyniwszgmmjxgl) {
         if (var4.bbqzlhkrjgxbleusvui().equals(var1)) {
            throw new IllegalArgumentException("Duplicate setting: " + this.btcdoltxnrjpmsytoay + "/" + var1);
         }
      }

      var2.bcegkuhgrmydzajylsm(var1);
      var2.bqvfnbleutdmpguxhqn(bsxubcxqdnuuobulofm.bgkpnddqulluguzvmfg);
      this.bvqtxjyniwszgmmjxgl.add(var2);

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var6 : com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx(
         var2
      )) {
         this.add(var6);
      }

      bsxubcxqdnuuobulofm.bucoluonrhhcgfjnzzy();
      return (S)var2;
   }

   protected final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx brxpnmzptdkxjeztnus() {
      if (this.brnavjyuyalholsdzul == null) {
         this.brnavjyuyalholsdzul = this.bkctflqpmnptkckehdv(
            "notifications", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Notifications", true)
         );
      }

      return this.brnavjyuyalholsdzul;
   }

   public final boolean bcegkuhgrmydzajylsm() {
      return this.brnavjyuyalholsdzul == null || this.brnavjyuyalholsdzul.bmwcsftxhkayxvxszyk();
   }

   public final boolean bdlydnnwswcginrljsp() {
      return this.bosdmaisuxpyedaqqvy != null && this.bosdmaisuxpyedaqqvy.bmwcsftxhkayxvxszyk() && !this.bqfdzjdbqrgtldncdbv();
   }

   public final String bpoprtrqzpqessmnhjs() {
      return this.btcdoltxnrjpmsytoay;
   }

   @Override
   public final String bdfnjbzvbabjyfsolbg() {
      return this.btcdoltxnrjpmsytoay;
   }

   public final String beheuaxlkpyhciqcmqx() {
      return this.bbmhjtpwzmcvrguvfwy();
   }

   public final String description() {
      return this.btxzuiqqmmlveplkuvt();
   }

   public final bfxqezogxjgsojjjzvw bztadlqujknlfqntywz() {
      return this.bxrckdzvfxmnzjlcypm;
   }

   public final List<bssjifcbliuubueddkh> byfbkffefszbolnfgdo() {
      return Collections.unmodifiableList(this.bvqtxjyniwszgmmjxgl);
   }

   public final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bgpglwpfuqryfwhmwcz() {
      return this.bcxjadupbkajitijkqc;
   }

   public final void balpwbirdtcjsyomfzp() {
      this.bvqtxjyniwszgmmjxgl.forEach(bssjifcbliuubueddkh::btlkvmwzbwvofsdamlm);
   }

   public final boolean bepdoysokkaokjgcnpg() {
      return this.bvqtxjyniwszgmmjxgl.stream().anyMatch(var0 -> !var0.bohqxmhvlhlnfocyfpo());
   }

   public final void bcychykbhkvhpabaqdh() {
      this.bvqtxjyniwszgmmjxgl.forEach(bssjifcbliuubueddkh::banxurrmxrbopijymph);
   }

   public boolean bhobugchdsaaunxcako() {
      return true;
   }

   public boolean bxwubizsxerxvvgyccx() {
      return false;
   }

   public boolean bcelhfldkdfsqcoxrsm() {
      return true;
   }

   public int bxgooclidzwohpzvqfu() {
      return 0;
   }

   public void bhchzcpptyvoksmewkr(int var1) {
   }

   public boolean bqfdzjdbqrgtldncdbv() {
      return false;
   }

   public void bcowusaehrwlnnsyvyr() {
   }

   public void bcebykedvxwksxbvczp() {
   }

   public final int bzabxccfmtvhlygaguo() {
      return this.bfyoefwtzwryvbrwncu();
   }

   public final boolean bunsbqrjerpffpbsjyq() {
      return this.bmqmfqogakvudmvtccj;
   }

   public final void bvgzgwrclrwtmyyzdmz(boolean var1) {
      this.bmqmfqogakvudmvtccj = var1;
   }

   @Override
   public boolean bskzrjfcvtzugwlbewp() {
      return this.bmqmfqogakvudmvtccj;
   }

   @Override
   protected boolean bpsbszsfilaibrjmqxe() {
      return this.bdlydnnwswcginrljsp();
   }

   @Override
   public void bcrjzecsrhrdfmjliwi() {
      if (this.bqfdzjdbqrgtldncdbv()) {
         if (bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf() && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()) {
            this.bcowusaehrwlnnsyvyr();
         }
      } else {
         super.bcrjzecsrhrdfmjliwi();
      }
   }

   @Override
   public void setEnabled(boolean var1) {
      if (!this.bqfdzjdbqrgtldncdbv()) {
         if (!var1) {
            this.bgfnbmapexybopiwsny();
         }

         try {
            super.setEnabled(var1);
         } finally {
            this.bbjgobfpasslrdnzxnz();
         }
      }
   }

   public final void bbjgobfpasslrdnzxnz() {
      if (this.blnkycjhotsdbmeggss()) {
         if (!this.bflrernqyijxuvminmv) {
            com.bulletclient.client.compat.anubis.event.bvvjsfohvxmiundfxqx.bqxsflxqfxassmhtdkz.bhchzcpptyvoksmewkr(this);
            this.bflrernqyijxuvminmv = true;
         }
      } else if (this.bflrernqyijxuvminmv || !this.bncdxfglsjbmefsblxu.isEmpty()) {
         this.bgfnbmapexybopiwsny();
      }
   }

   public final void bgfnbmapexybopiwsny() {
      if (class_310.method_1551().method_18854()) {
         bduerghvnfxovuowvek.bdyoawrbljahdmcyqqi(this);
      }

      if (this.bflrernqyijxuvminmv) {
         com.bulletclient.client.compat.anubis.event.bvvjsfohvxmiundfxqx.bqxsflxqfxassmhtdkz.btktsyzjpevueiiqpxe(this);
      }

      this.bflrernqyijxuvminmv = false;

      for (btewvctgzwuxdhjclwb var2 : this.bncdxfglsjbmefsblxu) {
         var2.unregister();
      }

      this.bncdxfglsjbmefsblxu.clear();
   }

   protected final void blyosljivckuietwish() {
      this.setEnabled(false);
   }

   protected <E extends com.bulletclient.client.compat.anubis.event.bfxqezogxjgsojjjzvw> void bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz<E> var1, Consumer<E> var2) {
      this.bkctflqpmnptkckehdv(var1, bjbuqboszjjecjhwvtr.PRE, bqvfnbleutdmpguxhqn.NORMAL, var2);
   }

   protected <E extends com.bulletclient.client.compat.anubis.event.bfxqezogxjgsojjjzvw> void bkctflqpmnptkckehdv(
      bvgzgwrclrwtmyyzdmz<E> var1, bjbuqboszjjecjhwvtr var2, Consumer<E> var3
   ) {
      this.bkctflqpmnptkckehdv(var1, var2, bqvfnbleutdmpguxhqn.NORMAL, var3);
   }

   protected <E extends com.bulletclient.client.compat.anubis.event.bfxqezogxjgsojjjzvw> void bkctflqpmnptkckehdv(
      bvgzgwrclrwtmyyzdmz<E> var1, bjbuqboszjjecjhwvtr var2, bqvfnbleutdmpguxhqn var3, Consumer<E> var4
   ) {
      this.bncdxfglsjbmefsblxu.add(var1.bkctflqpmnptkckehdv(this, var2, var3, var4));
   }
}
