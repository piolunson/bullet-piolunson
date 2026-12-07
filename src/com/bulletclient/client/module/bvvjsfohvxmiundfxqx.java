package com.bulletclient.client.module;

import com.bulletclient.client.module.modules.misc.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek;
import com.bulletclient.client.module.setting.bssjifcbliuubueddkh;
import com.bulletclient.client.release.SignedReleasePreLaunch;
import com.bulletclient.client.ui.buildzptucejjuytrjl;
import com.bulletclient.client.ui.bzujzkwqutjsgvveokp;
import com.bulletclient.client.util.bfrjxfpdxdlqrpnzfum;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import com.bulletclient.client.util.bmbgtfexqjmlowzobzx;
import com.bulletclient.client.util.bmvcicxvrzrtqyzcpvy;
import com.bulletclient.client.util.bqzgxoombcalwexoifg;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.IntPredicate;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9779;

public abstract class bvvjsfohvxmiundfxqx {
   protected final class_310 bxlmatrogqhhngijwkl = class_310.method_1551();
   private final SignedReleasePreLaunch.bvvjsfohvxmiundfxqx<bvvjsfohvxmiundfxqx> baekoevqgovzsctuajh;
   private final String bmetwswfjeuliwcirbg;
   private final String bqelqxkcvprkwmttokd;
   private final bkctflqpmnptkckehdv bjjgnowjuyttrthmdwp;
   private final brtrqdjaojhkiehriqq bbwfveiccignqpgaccn;
   private final List<bssjifcbliuubueddkh> bftbrnhjeaxegqvgypa = new ArrayList();
   private int bgfmkzcdvtsnkwrjebf;
   private List<bmvcicxvrzrtqyzcpvy> boteiweuczsniunuazc = List.of(new bmvcicxvrzrtqyzcpvy(-1, bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY));
   private List<Integer> bnfsjssiznyobzrreom;
   private final bfrjxfpdxdlqrpnzfum bqxedzflenjdthwlbun = new bfrjxfpdxdlqrpnzfum(true);
   private final bfrjxfpdxdlqrpnzfum blxacicyixygsgivybl = new bfrjxfpdxdlqrpnzfum(false);
   private boolean btbpqcgjetqqevrfjud;
   private Object bvzigecywptlidcilsh;
   private Object bbuqktkclxagzmeyilg;
   private Object biuazpecvoazcegdzjt;
   private boolean bgsofdcdvofzapskpmt;
   private boolean bbcnwnsagshdshpfueg;
   private boolean bmcxqlehqoxdjtbqqxo;
   private boolean bqqskccpiuephvreadb;
   private boolean bbucintuejatbvjnwyp;
   private final bqzgxoombcalwexoifg bixovsmsgggwrlpvlrt = new bqzgxoombcalwexoifg();
   protected boolean boaaprbgylwfknkioeb = false;
   private boolean bztqkkumfecbffzabsw;
   private boolean bcuuvfdyzduunqnmkog = true;

   public bvvjsfohvxmiundfxqx(String var1, String var2, bkctflqpmnptkckehdv var3, brtrqdjaojhkiehriqq var4) {
      this.baekoevqgovzsctuajh = SignedReleasePreLaunch.brjmflnnuwtobramjjj(this);
      this.bmetwswfjeuliwcirbg = var1;
      this.bqelqxkcvprkwmttokd = var2;
      this.bjjgnowjuyttrthmdwp = var3;
      this.bbwfveiccignqpgaccn = var4;
      this.bgfmkzcdvtsnkwrjebf = -1;
      this.bbcnwnsagshdshpfueg = false;
   }

   public String bbmhjtpwzmcvrguvfwy() {
      return this.bmetwswfjeuliwcirbg;
   }

   public String bzmveneirjkmrmmpmil() {
      for (bssjifcbliuubueddkh var2 : this.brunfjlqjtmxsooqzzx()) {
         if (var2 instanceof com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var3 && "Mode".equals(var2.bbmhjtpwzmcvrguvfwy())) {
            return var3.bftnhtyrririhlmzfns();
         }
      }

      return "";
   }

   public String bdfnjbzvbabjyfsolbg() {
      return this.bmetwswfjeuliwcirbg;
   }

   public String btxzuiqqmmlveplkuvt() {
      return this.bqelqxkcvprkwmttokd;
   }

   public bkctflqpmnptkckehdv btdhuxcmuxpnhrtwtix() {
      return this.bjjgnowjuyttrthmdwp;
   }

   public brtrqdjaojhkiehriqq bqlttxhqjtwnftkyqsx() {
      return this.bbwfveiccignqpgaccn;
   }

   public int bfyoefwtzwryvbrwncu() {
      return this.bgfmkzcdvtsnkwrjebf;
   }

   public List<bmvcicxvrzrtqyzcpvy> bdufqhzjbgjxpbgukyb() {
      if (((bmvcicxvrzrtqyzcpvy)this.boteiweuczsniunuazc.getFirst()).key() == this.bgfmkzcdvtsnkwrjebf) {
         return this.boteiweuczsniunuazc;
      } else {
         ArrayList var1 = new ArrayList(this.boteiweuczsniunuazc);
         var1.set(0, new bmvcicxvrzrtqyzcpvy(this.bgfmkzcdvtsnkwrjebf, ((bmvcicxvrzrtqyzcpvy)var1.getFirst()).mode()));
         return bmvcicxvrzrtqyzcpvy.normalize(var1);
      }
   }

   public bmvcicxvrzrtqyzcpvy btqrcmqinkfxbqptkfu(int var1) {
      if (var1 == -1) {
         return null;
      } else {
         for (bmvcicxvrzrtqyzcpvy var3 : this.bdufqhzjbgjxpbgukyb()) {
            if (var3.key() == var1) {
               return var3;
            }
         }

         return null;
      }
   }

   public boolean bzasaihdbjxonxhsoky(int var1) {
      return this.btqrcmqinkfxbqptkfu(var1) != null;
   }

   public boolean bwroodqggneqnkygagq() {
      for (bmvcicxvrzrtqyzcpvy var2 : this.bdufqhzjbgjxpbgukyb()) {
         if (var2.key() != -1) {
            return true;
         }
      }

      return false;
   }

   public boolean bwggljqxrjtwdzgzmrt() {
      return this.bdufqhzjbgjxpbgukyb().size() > 1
         || ((bmvcicxvrzrtqyzcpvy)this.bdufqhzjbgjxpbgukyb().getFirst()).mode() != bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY;
   }

   public void bgqurtxjxahwllrsdlj(List<bmvcicxvrzrtqyzcpvy> var1) {
      List var2 = bmvcicxvrzrtqyzcpvy.normalize(var1);
      if (var2.equals(this.bdufqhzjbgjxpbgukyb())) {
         this.boteiweuczsniunuazc = var2;
         this.bgfmkzcdvtsnkwrjebf = ((bmvcicxvrzrtqyzcpvy)var2.getFirst()).key();
      } else {
         bfrjxfpdxdlqrpnzfum.bkctflqpmnptkckehdv var3 = this.bqxedzflenjdthwlbun.bsimfogichjilmzebpj();
         boolean var4 = this.blxacicyixygsgivybl.active();
         this.bejuzdmlwjowysmpdrs();
         this.boteiweuczsniunuazc = var2;
         this.bnfsjssiznyobzrreom = null;
         this.bgfmkzcdvtsnkwrjebf = ((bmvcicxvrzrtqyzcpvy)var2.getFirst()).key();
         this.bqxedzflenjdthwlbun
            .benumylyzzmtucdkghr(
               var2.stream().filter(var0 -> var0.mode() == bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.HOLD).map(bmvcicxvrzrtqyzcpvy::key).toList()
            );
         this.blxacicyixygsgivybl
            .benumylyzzmtucdkghr(
               var2.stream().filter(var0 -> var0.mode() == bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY).map(bmvcicxvrzrtqyzcpvy::key).toList()
            );
         this.bixovsmsgggwrlpvlrt.bsutzrurtcocubptkxt();
         if (var3.changed()) {
            this.bduerghvnfxovuowvek(var3.enabled());
         }

         if (var4 && this.bskzrjfcvtzugwlbewp()) {
            this.benumylyzzmtucdkghr(false, false, this.bxlmatrogqhhngijwkl.method_1569());
         }
      }
   }

   public boolean bavsawxmwbnoaerqmvu() {
      return this.bmcxqlehqoxdjtbqqxo
         ? this.bqqskccpiuephvreadb
         : (this.bqxedzflenjdthwlbun.active() ? this.bqxedzflenjdthwlbun.bctakwuypokyraeffrf() : this.bbcnwnsagshdshpfueg);
   }

   public void bkctflqpmnptkckehdv(int var1, boolean var2) {
      this.bqxedzflenjdthwlbun.bduerghvnfxovuowvek(var1, var2);
      this.blxacicyixygsgivybl.bduerghvnfxovuowvek(var1, var2);
   }

   public void bgdpelifmklerlxwklf() {
      this.bqxedzflenjdthwlbun.bbfqhbjjqbvdzkrkzwb();
      this.blxacicyixygsgivybl.bbfqhbjjqbvdzkrkzwb();
      this.bixovsmsgggwrlpvlrt.bbfqhbjjqbvdzkrkzwb();
      this.bixovsmsgggwrlpvlrt.bsutzrurtcocubptkxt();
   }

   public void bkctflqpmnptkckehdv(int var1, boolean var2, boolean var3) {
      this.bmzoigbiecumonpxmfm();
      this.bqxedzflenjdthwlbun.bqvfnbleutdmpguxhqn(var1, var2 && this.bxlmatrogqhhngijwkl.method_1562() != null, var3);
   }

   private void bejuzdmlwjowysmpdrs() {
      this.bgsofdcdvofzapskpmt = false;
      this.bvzigecywptlidcilsh = this.bbuqktkclxagzmeyilg = this.biuazpecvoazcegdzjt = null;
   }

   private void bmzoigbiecumonpxmfm() {
      class_746 var1 = this.bxlmatrogqhhngijwkl.field_1724;
      class_638 var2 = this.bxlmatrogqhhngijwkl.field_1687;
      class_634 var3 = this.bxlmatrogqhhngijwkl.method_1562();
      if (this.bgsofdcdvofzapskpmt
         && (this.bvzigecywptlidcilsh != var1 || this.bbuqktkclxagzmeyilg != var2 || this.biuazpecvoazcegdzjt != var3)
         && (this.bqxedzflenjdthwlbun.active() || this.bqxedzflenjdthwlbun.bqcwxljzpogeuoksewz())) {
         bfrjxfpdxdlqrpnzfum.bkctflqpmnptkckehdv var4 = this.bqxedzflenjdthwlbun.bsimfogichjilmzebpj();
         if (var4.changed()) {
            this.bduerghvnfxovuowvek(var4.enabled());
         }
      }

      if (var1 != null && var2 != null && var3 != null) {
         this.bvzigecywptlidcilsh = var1;
         this.bbuqktkclxagzmeyilg = var2;
         this.biuazpecvoazcegdzjt = var3;
         this.bgsofdcdvofzapskpmt = true;
      } else {
         this.bejuzdmlwjowysmpdrs();
      }
   }

   public void bkctflqpmnptkckehdv(boolean var1, boolean var2, IntPredicate var3, boolean var4) {
      this.bmzoigbiecumonpxmfm();
      if (this.bskzrjfcvtzugwlbewp()) {
         boolean var9 = bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.brtrqdjaojhkiehriqq(this);
         List var6 = this.bdufqhzjbgjxpbgukyb()
            .stream()
            .filter(var1x -> var9 || var1x.mode() == bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY)
            .map(bmvcicxvrzrtqyzcpvy::key)
            .toList();
         if (!var6.equals(this.bnfsjssiznyobzrreom)) {
            this.blxacicyixygsgivybl.benumylyzzmtucdkghr(var6);
            this.bnfsjssiznyobzrreom = var6;
         }

         bfrjxfpdxdlqrpnzfum.bkctflqpmnptkckehdv var7 = this.bqxedzflenjdthwlbun.bsimfogichjilmzebpj();
         if (var7.changed()) {
            this.bduerghvnfxovuowvek(var7.enabled());
         }

         boolean var8 = this.blxacicyixygsgivybl.bkctflqpmnptkckehdv(var1, var2, var3).enabled();
         this.benumylyzzmtucdkghr(var1, var8, var2);
      } else {
         this.bnfsjssiznyobzrreom = null;
         if (this.blxacicyixygsgivybl.active()) {
            this.blxacicyixygsgivybl.bsimfogichjilmzebpj();
            this.bduerghvnfxovuowvek(false);
         }

         this.bqxedzflenjdthwlbun.bqfdzjdbqrgtldncdbv(this.bbcnwnsagshdshpfueg);
         bfrjxfpdxdlqrpnzfum.bkctflqpmnptkckehdv var5 = var4
            ? this.bqxedzflenjdthwlbun.bkctflqpmnptkckehdv(var1 && this.bxlmatrogqhhngijwkl.method_1562() != null, var2, var3)
            : this.bqxedzflenjdthwlbun.bsimfogichjilmzebpj();
         if (var5.changed()) {
            this.bduerghvnfxovuowvek(var5.enabled());
         }
      }
   }

   public boolean bskzrjfcvtzugwlbewp() {
      return false;
   }

   public void bkctflqpmnptkckehdv(boolean var1, boolean var2) {
      this.bduerghvnfxovuowvek(this.bixovsmsgggwrlpvlrt.bxncoqjatpdqxpxgouc(var1, var2));
   }

   public void benumylyzzmtucdkghr(boolean var1, boolean var2, boolean var3) {
      this.bduerghvnfxovuowvek(this.bixovsmsgggwrlpvlrt.bgwhwihbukxgcmfkmlw(var1, var2, var3));
   }

   public void bsmtgtulcwfvyfyzmlv() {
      this.bixovsmsgggwrlpvlrt.bsutzrurtcocubptkxt();
   }

   public void bvstnjxpbfdssgkdfnp() {
      this.bixovsmsgggwrlpvlrt.bbfqhbjjqbvdzkrkzwb();
   }

   public void bcfzomvgwsgotwxspjc() {
      this.bixovsmsgggwrlpvlrt.bxbbegmzldthrvgdavm();
   }

   public boolean blnkycjhotsdbmeggss() {
      bvvjsfohvxmiundfxqx var1 = this.baekoevqgovzsctuajh.bqofeivgmbrtmetlvrz();
      return var1.bbcnwnsagshdshpfueg
         && !var1.bbucintuejatbvjnwyp
         && bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
         && !bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic();
   }

   protected final void buwpkpwkomhfqyhgzns() {
      this.bmcxqlehqoxdjtbqqxo = true;
   }

   public final boolean bwtxdlnjqpwawhegmmd() {
      return this.bmcxqlehqoxdjtbqqxo;
   }

   public final boolean bevhdrdxcaanqqemhim() {
      return this.bmcxqlehqoxdjtbqqxo ? this.bqqskccpiuephvreadb : this.blnkycjhotsdbmeggss();
   }

   private boolean bbomygsuqgolhqlgrhz() {
      return !this.bmcxqlehqoxdjtbqqxo || this.bqqskccpiuephvreadb;
   }

   public final void bupjcdexpmkvgzzrtxp(boolean var1) {
      if (this.bmcxqlehqoxdjtbqqxo) {
         this.bqqskccpiuephvreadb = var1;
         this.setEnabled(false);
      }
   }

   final void bjfeadwndaahcirjqwv() {
      if (this.bmcxqlehqoxdjtbqqxo && this.bqqskccpiuephvreadb && !this.bxinoqzkznlxrsfwpll() && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()) {
         this.setEnabled(true);
      }
   }

   protected final void bniiwtlszdssyzwzrjg() {
      if (this.bmcxqlehqoxdjtbqqxo) {
         this.bduerghvnfxovuowvek(false);
      } else {
         this.setEnabled(false);
      }
   }

   public boolean bxinoqzkznlxrsfwpll() {
      return this.bbcnwnsagshdshpfueg;
   }

   public boolean bvdixwcecgjwapagaoh() {
      return this.boaaprbgylwfknkioeb;
   }

   public boolean bpzyyauqciiiyumfkiv() {
      return this.bztqkkumfecbffzabsw;
   }

   public void bxncoqjatpdqxpxgouc(boolean var1) {
      this.bztqkkumfecbffzabsw = var1;
   }

   public boolean bbwluwvbnlkfmhisxfy() {
      return this.bcuuvfdyzduunqnmkog;
   }

   public void bxdqzobyltkxlokvcvp(boolean var1) {
      this.bcuuvfdyzduunqnmkog = var1;
   }

   public List<bssjifcbliuubueddkh> brunfjlqjtmxsooqzzx() {
      return this.bftbrnhjeaxegqvgypa;
   }

   public String bmvzrzkeketbzabjbig() {
      return null;
   }

   protected <T extends bssjifcbliuubueddkh> T add(T var1) {
      for (bssjifcbliuubueddkh var3 : this.bftbrnhjeaxegqvgypa) {
         if (var3.id().equals(var1.id())) {
            throw new IllegalStateException("Duplicate setting id '" + var1.id() + "' in module " + this.bmetwswfjeuliwcirbg);
         }
      }

      this.bftbrnhjeaxegqvgypa.add(var1);
      return (T)var1;
   }

   protected <T extends bssjifcbliuubueddkh> T bkctflqpmnptkckehdv(T var1, BooleanSupplier var2) {
      this.add(var1);
      var1.benumylyzzmtucdkghr(var2);
      return (T)var1;
   }

   public void bxlrbwggitbjmynjyzm(int var1) {
      ArrayList var2 = new ArrayList(this.bdufqhzjbgjxpbgukyb());
      var2.set(0, new bmvcicxvrzrtqyzcpvy(var1, ((bmvcicxvrzrtqyzcpvy)var2.getFirst()).mode()));
      this.bgqurtxjxahwllrsdlj(var2);
   }

   public void bcrjzecsrhrdfmjliwi() {
      if (this.bmcxqlehqoxdjtbqqxo) {
         this.bupjcdexpmkvgzzrtxp(!this.bqqskccpiuephvreadb);
      } else {
         this.setEnabled(!this.bbcnwnsagshdshpfueg);
      }
   }

   public void setEnabled(boolean var1) {
      if (!var1 || !bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic() || this instanceof bvgzgwrclrwtmyyzdmz) {
         this.bqxedzflenjdthwlbun.bcowusaehrwlnnsyvyr(var1);
         if (!var1) {
            this.bejuzdmlwjowysmpdrs();
            this.blxacicyixygsgivybl.bsimfogichjilmzebpj();
            this.bixovsmsgggwrlpvlrt.bsutzrurtcocubptkxt();
         }

         this.barmyywqevseuzkmjfd(var1);
      }
   }

   private void bduerghvnfxovuowvek(boolean var1) {
      boolean var2 = this.btbpqcgjetqqevrfjud;
      this.btbpqcgjetqqevrfjud = true;

      try {
         this.barmyywqevseuzkmjfd(var1);
      } finally {
         this.btbpqcgjetqqevrfjud = var2;
      }
   }

   private void barmyywqevseuzkmjfd(boolean var1) {
      if (var1 && this.baekoevqgovzsctuajh.bqofeivgmbrtmetlvrz() != this) {
         throw new SecurityException("Authenticated module ownership is required.");
      } else if (!var1 || this.bbomygsuqgolhqlgrhz()) {
         if (!var1 || !bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic() || this instanceof bvgzgwrclrwtmyyzdmz) {
            if (!var1 || this instanceof bvgzgwrclrwtmyyzdmz || bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf() && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()) {
               boolean var2 = var1 && this.bbucintuejatbvjnwyp;
               this.bbucintuejatbvjnwyp = false;
               if (this.bbcnwnsagshdshpfueg != var1 || var2) {
                  this.bbcnwnsagshdshpfueg = var1;
                  if (var1) {
                     this.bjxdqckuiesknxsfats();
                  } else {
                     this.bucesqkqtpivjgfahau();
                  }

                  this.bwaomrzvmchinwelbft();
               }
            } else {
               if (!this.btbpqcgjetqqevrfjud && !this.bmcxqlehqoxdjtbqqxo && !this.bbcnwnsagshdshpfueg) {
                  this.bbcnwnsagshdshpfueg = true;
                  this.bbucintuejatbvjnwyp = true;
               }
            }
         }
      }
   }

   public void bdtapkohozqndhtcbog() {
      if (bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         this.setEnabled(true);
      } else {
         this.bqxedzflenjdthwlbun.bcowusaehrwlnnsyvyr(true);
         this.bbcnwnsagshdshpfueg = true;
         this.bbucintuejatbvjnwyp = true;
      }
   }

   public boolean bcfuqhvojngbaaesxre() {
      return this.bbucintuejatbvjnwyp;
   }

   public void resumeAfterPanic() {
      if (this.bbucintuejatbvjnwyp
         && !bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         this.bbucintuejatbvjnwyp = false;
         if (this.bbcnwnsagshdshpfueg) {
            this.bjxdqckuiesknxsfats();
         }
      }
   }

   private void bwaomrzvmchinwelbft() {
      if (!bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic() && !bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkdporegnfjkznfmbuu()) {
         if (!this.btbpqcgjetqqevrfjud && !this.bmcxqlehqoxdjtbqqxo && !this.bskzrjfcvtzugwlbewp() && this.bpsbszsfilaibrjmqxe()) {
            if (bduerghvnfxovuowvek.byausphvnjwclqgiiyh()) {
               if (bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bzcgqmklwfcuxwwhrfq().contains(this)) {
                  buildzptucejjuytrjl.bsxubcxqdnuuobulofm(this.bmetwswfjeuliwcirbg, this.bbcnwnsagshdshpfueg);
               }
            }
         }
      }
   }

   protected boolean bpsbszsfilaibrjmqxe() {
      return true;
   }

   public void bjxdqckuiesknxsfats() {
   }

   public void bucesqkqtpivjgfahau() {
   }

   public void btxykcrfqkgyotvisbe() {
   }

   public void bwuobihozjoggitclih() {
   }

   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
   }

   public void bsxubcxqdnuuobulofm(WorldRenderContext var1) {
   }

   public bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      return null;
   }

   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
   }
}
