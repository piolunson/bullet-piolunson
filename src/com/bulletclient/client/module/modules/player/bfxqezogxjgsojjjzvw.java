package com.bulletclient.client.module.modules.player;

import com.bulletclient.client.mixin.MultiPlayerGameModeAccessor;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bcegkuhgrmydzajylsm;
import com.bulletclient.client.util.bdfnjbzvbabjyfsolbg;
import com.bulletclient.client.util.bdlydnnwswcginrljsp;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.beheuaxlkpyhciqcmqx;
import com.bulletclient.client.util.bmqmfqogakvudmvtccj;
import com.bulletclient.client.util.bpoprtrqzpqessmnhjs;
import com.bulletclient.client.util.brxpnmzptdkxjeztnus;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import com.bulletclient.client.util.bztadlqujknlfqntywz;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1304;
import net.minecraft.class_1320;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_1893;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3486;
import net.minecraft.class_3489;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_7924;

public final class bfxqezogxjgsojjjzvw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bfxqezogxjgsojjjzvw brmitvanyalpahqdgwv;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmmmiholembtprjffzy = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Harvest", "Preserve", "Preserve", "Fastest", "Silk Touch", "Fortune")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmqvjgnyatyhudgbzxe = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Durability Reserve", 32.0, 0.0, 256.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw buftxklslzykmdsblrb = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Switch Tools", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdrpjazhwwedfeikzau = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Switch Back", true)
   );
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bvehvnacgomgycpmrxy = this.add(
      new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Switch Delay", 45.0, 55.0, 0.0, 250.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bulojmpodnhjejjlrsr = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Switch Weapons", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blvttnrgcmhynsyntpw = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Axes Are Weapons", false), this.bulojmpodnhjejjlrsr::bmwcsftxhkayxvxszyk
   );
   private final beheuaxlkpyhciqcmqx brerqajjpfxoiikwlju = new beheuaxlkpyhciqcmqx();
   private class_1799 bhoiadmjnnoebquefsx = class_1799.field_8037;
   private class_1799 bkdzmoyjilauwvfkiie = class_1799.field_8037;
   private boolean bnigxdmcdlrtbolvyuy;
   private final bdlydnnwswcginrljsp btbnbzazdqjmoozhhka = new bdlydnnwswcginrljsp();
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private Object blyodojtsiozuinspse;
   private int bryxbsdgxzkkubdvosl = -1;
   private int bqrakgkkriwbicxczxl = Integer.MIN_VALUE;
   private class_2338 btoixejqvafqbkciirr;
   private class_2338 bptukkmeetgmaomlzln;
   private Object bipcsmpuyeggxyfwrfc;
   private class_2680 bflklfobnkmnheenjwq;
   private class_1799 bazjtrqcrlupyfjiknc = class_1799.field_8037;
   private String bznpbbydrererruogbj;
   private int bgsqklnbowfskghjmzy = -1;
   private int bhzclzxuywmeautyxab = -1;
   private boolean bhfahvuvfzepxsibpik;

   public bfxqezogxjgsojjjzvw() {
      super(
         "AutoTool",
         "Selects a suitable hotbar tool for the actual mining target and harvest intent",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.UNAUDITED
      );
      brmitvanyalpahqdgwv = this;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bobwzwehhhdsnmvhjhg();
   }

   public static void btewvctgzwuxdhjclwb() {
      if (brmitvanyalpahqdgwv != null) {
         brmitvanyalpahqdgwv.bobwzwehhhdsnmvhjhg();
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      if (this.bvyycjwfadyhkcqdenk()) {
         this.bwyvngixkahbuimqnos();
         this.baqufmqibzhmeoptdlf();
      }

      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (!this.bvyycjwfadyhkcqdenk()) {
         this.bobwzwehhhdsnmvhjhg();
      } else {
         this.bwyvngixkahbuimqnos();
         if (this.btoixejqvafqbkciirr != null
            && (
               this.blyodojtsiozuinspse == null
                  ? !this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()
                  : !bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this.blyodojtsiozuinspse)
            )) {
            this.btoixejqvafqbkciirr = this.bptukkmeetgmaomlzln = null;
            this.blyodojtsiozuinspse = null;
            this.bhfahvuvfzepxsibpik = false;
         }

         this.baqufmqibzhmeoptdlf();
      }
   }

   public static boolean bszckwcugsbsuzhekpq(class_2338 var0) {
      bfxqezogxjgsojjjzvw var1 = brmitvanyalpahqdgwv;
      return var1 != null
            && var1.blnkycjhotsdbmeggss()
            && var1.bvyycjwfadyhkcqdenk()
            && var1.buftxklslzykmdsblrb.bmwcsftxhkayxvxszyk()
            && !var1.bxlmatrogqhhngijwkl.field_1724.method_68878()
            && !var1.bxlmatrogqhhngijwkl.field_1724.method_7325()
            && var1.byjelzpbojcrbjcccwc(var0)
            && bmqmfqogakvudmvtccj.bcifyccxyqvmcodcekh(null)
         ? var1.bfxqezogxjgsojjjzvw(var0, null).ready()
         : true;
   }

   public static boolean bkctflqpmnptkckehdv(class_2338 var0, Object var1) {
      return benumylyzzmtucdkghr(var0, var1).ready();
   }

   public static bpoprtrqzpqessmnhjs benumylyzzmtucdkghr(class_2338 var0, Object var1) {
      bfxqezogxjgsojjjzvw var2 = brmitvanyalpahqdgwv;
      if (var2 != null && var2.blnkycjhotsdbmeggss()) {
         if (var2.bvyycjwfadyhkcqdenk() && bmqmfqogakvudmvtccj.bcifyccxyqvmcodcekh(var1) && (var1 == null || bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(var1))) {
            return var1 == null && !var2.byjelzpbojcrbjcccwc(var0) ? bpoprtrqzpqessmnhjs.BUSY : var2.bfxqezogxjgsojjjzvw(var0, var1);
         } else {
            return bpoprtrqzpqessmnhjs.BUSY;
         }
      } else {
         return bpoprtrqzpqessmnhjs.READY;
      }
   }

   private boolean bvyycjwfadyhkcqdenk() {
      return this.bxlmatrogqhhngijwkl.method_18854()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null;
   }

   private boolean byjelzpbojcrbjcccwc(class_2338 var1) {
      return var1 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()
         && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3965 var2
         && var2.method_17777().equals(var1);
   }

   private void bwyvngixkahbuimqnos() {
      int var1 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
      if (this.brtrqdjaojhkiehriqq != this.bxlmatrogqhhngijwkl.field_1724
         || this.bqvfnbleutdmpguxhqn != this.bxlmatrogqhhngijwkl.field_1687
         || this.bssjifcbliuubueddkh != this.bxlmatrogqhhngijwkl.method_1562()) {
         this.bobwzwehhhdsnmvhjhg();
         this.brtrqdjaojhkiehriqq = this.bxlmatrogqhhngijwkl.field_1724;
         this.bqvfnbleutdmpguxhqn = this.bxlmatrogqhhngijwkl.field_1687;
         this.bssjifcbliuubueddkh = this.bxlmatrogqhhngijwkl.method_1562();
      } else if (this.btoixejqvafqbkciirr != null && this.bryxbsdgxzkkubdvosl >= 0 && var1 != this.bryxbsdgxzkkubdvosl) {
         this.bhfahvuvfzepxsibpik = true;
      }

      this.bryxbsdgxzkkubdvosl = var1;
      if (this.brerqajjpfxoiikwlju.active() && (var1 != this.brerqajjpfxoiikwlju.selected() || !this.bgzqgwinkzcgjukdahy())) {
         this.bjdelnezbvmzbrgikaj();
      }

      if (this.bqrakgkkriwbicxczxl != this.bxlmatrogqhhngijwkl.field_1724.field_6012) {
         this.bqrakgkkriwbicxczxl = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         this.btbnbzazdqjmoozhhka.benumylyzzmtucdkghr(this.brtrqdjaojhkiehriqq, this.bqvfnbleutdmpguxhqn, this.bssjifcbliuubueddkh);
         this.byqqpbvyrdtmpaqyoyo();
      }
   }

   private bpoprtrqzpqessmnhjs bfxqezogxjgsojjjzvw(class_2338 var1, Object var2) {
      this.bwyvngixkahbuimqnos();
      this.bhlnjkjecynkkuuajfo(var2);
      if (var1 != null
         && this.bxlmatrogqhhngijwkl.field_1687.method_22340(var1)
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_68878()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()) {
         if (this.btoixejqvafqbkciirr != null && this.blyodojtsiozuinspse != var2) {
            this.btoixejqvafqbkciirr = null;
            this.bhfahvuvfzepxsibpik = false;
         }

         this.blyodojtsiozuinspse = var2;
         this.btoixejqvafqbkciirr = var1.method_10062();
         if (this.bryxbsdgxzkkubdvosl < 0 || this.bryxbsdgxzkkubdvosl > 8) {
            return bpoprtrqzpqessmnhjs.BUSY;
         } else if (this.bhfahvuvfzepxsibpik) {
            return var2 == null ? bpoprtrqzpqessmnhjs.READY : bpoprtrqzpqessmnhjs.BUSY;
         } else if (bmqmfqogakvudmvtccj.bcifyccxyqvmcodcekh(var2)
            && !brxpnmzptdkxjeztnus.buildzptucejjuytrjl(var2)
            && !com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bluacvgjigfvupdhwhz()
            && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
               this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
            )
            && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null
            && !bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq()) {
            boolean var3 = ((MultiPlayerGameModeAccessor)this.bxlmatrogqhhngijwkl.field_1761).bullet$getCarriedIndex() == this.bryxbsdgxzkkubdvosl;
            bdlydnnwswcginrljsp.bkctflqpmnptkckehdv var4 = new bdlydnnwswcginrljsp.bkctflqpmnptkckehdv(
               true,
               this.blnkycjhotsdbmeggss(),
               true,
               this.bxlmatrogqhhngijwkl.field_1724.method_6115(),
               this.bxlmatrogqhhngijwkl.field_1755 != null,
               this.bxlmatrogqhhngijwkl.field_1724.method_21701(this.bxlmatrogqhhngijwkl.field_1687, var1, this.bxlmatrogqhhngijwkl.field_1761.method_2920()),
               false,
               bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562().method_48296()
               ),
               var3
            );
            if (!this.btbnbzazdqjmoozhhka.bkctflqpmnptkckehdv(this.brtrqdjaojhkiehriqq, this.bqvfnbleutdmpguxhqn, this.bssjifcbliuubueddkh, var4)) {
               boolean var26 = var4.allowed()
                  && var1.equals(this.bptukkmeetgmaomlzln)
                  && this.bipcsmpuyeggxyfwrfc == var2
                  && this.bnigxdmcdlrtbolvyuy == this.buftxklslzykmdsblrb.bmwcsftxhkayxvxszyk()
                  && this.bgsqklnbowfskghjmzy == this.bryxbsdgxzkkubdvosl
                  && this.bhzclzxuywmeautyxab == this.bmqvjgnyatyhudgbzxe.bgchnprwtirmjdwzuhn()
                  && this.bznpbbydrererruogbj != null
                  && this.bznpbbydrererruogbj.equals(this.bmmmiholembtprjffzy.bftnhtyrririhlmzfns())
                  && this.bflklfobnkmnheenjwq != null
                  && this.bflklfobnkmnheenjwq.equals(this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1))
                  && class_1799.method_7973(this.bazjtrqcrlupyfjiknc, this.bxlmatrogqhhngijwkl.field_1724.method_6047());
               return var26 ? bpoprtrqzpqessmnhjs.READY : (var3 ? bpoprtrqzpqessmnhjs.BUSY : bpoprtrqzpqessmnhjs.WAITING_SLOT);
            } else {
               class_2680 var5 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1);
               double var6 = var5.method_26214(this.bxlmatrogqhhngijwkl.field_1687, var1);
               if (var5.method_26215() || !Double.isFinite(var6) || var6 < 0.0) {
                  return bpoprtrqzpqessmnhjs.BUSY;
               } else if (var6 == 0.0) {
                  return bpoprtrqzpqessmnhjs.READY;
               } else {
                  class_1799 var8 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(this.bryxbsdgxzkkubdvosl);
                  double var9 = this.bkctflqpmnptkckehdv(var8, var8, var5);
                  double var11 = bdfnjbzvbabjyfsolbg.bylqppvrivjcegolaag(this.bxlmatrogqhhngijwkl.field_1724.method_7351(var5), var9);
                  if (!Double.isFinite(var11)) {
                     return bpoprtrqzpqessmnhjs.BUSY;
                  } else {
                     bdfnjbzvbabjyfsolbg.bkctflqpmnptkckehdv[] var13 = new bdfnjbzvbabjyfsolbg.bkctflqpmnptkckehdv[9];
                     boolean[] var14 = new boolean[9];
                     int var15 = this.bkctflqpmnptkckehdv(var8, class_1893.field_9099);
                     int var16 = this.bkctflqpmnptkckehdv(var8, class_1893.field_9130);
                     if (var15 >= 0 && var16 >= 0) {
                        boolean var17 = false;
                        bcegkuhgrmydzajylsm.bkctflqpmnptkckehdv var18 = this.bzgkgghrfiescbhdhbv();

                        for (int var19 = 0; var19 < var13.length; var19++) {
                           if (!this.buftxklslzykmdsblrb.bmwcsftxhkayxvxszyk() && var19 != this.bryxbsdgxzkkubdvosl) {
                              var13[var19] = new bdfnjbzvbabjyfsolbg.bkctflqpmnptkckehdv(0.0, false, false);
                           } else {
                              class_1799 var20 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var19);
                              int var21 = this.bkctflqpmnptkckehdv(var20, class_1893.field_9099);
                              int var22 = this.bkctflqpmnptkckehdv(var20, class_1893.field_9130);
                              var17 |= var21 < 0 || var22 < 0;
                              var14[var19] = bcegkuhgrmydzajylsm.bkctflqpmnptkckehdv(var18, var15, var16, var21, var22, false, 0, 0, 0);
                              boolean var23 = bcegkuhgrmydzajylsm.bkctflqpmnptkckehdv(
                                 var18,
                                 var15,
                                 var16,
                                 var21,
                                 var22,
                                 var20.method_7963(),
                                 var20.method_7936(),
                                 var20.method_7919(),
                                 this.bmqvjgnyatyhudgbzxe.bgchnprwtirmjdwzuhn()
                              );
                              double var24 = this.bkctflqpmnptkckehdv(var20, var8, var5) * var11;
                              var13[var19] = new bdfnjbzvbabjyfsolbg.bkctflqpmnptkckehdv(var24, var20.method_7951(var5), var23);
                           }
                        }

                        int var27 = bdfnjbzvbabjyfsolbg.benumylyzzmtucdkghr(this.bryxbsdgxzkkubdvosl, var5.method_29291(), var6, var13);
                        if (var27 < 0) {
                           return var17 ? bpoprtrqzpqessmnhjs.BUSY : bpoprtrqzpqessmnhjs.bkctflqpmnptkckehdv(var13, var14, var5.method_29291());
                        } else if (var27 != this.bryxbsdgxzkkubdvosl && !this.brerqajjpfxoiikwlju.becwcijvkntprarvpxs(System.nanoTime())) {
                           return bpoprtrqzpqessmnhjs.WAITING_SLOT;
                        } else if (!this.btbnbzazdqjmoozhhka
                           .benumylyzzmtucdkghr(this.brtrqdjaojhkiehriqq, this.bqvfnbleutdmpguxhqn, this.bssjifcbliuubueddkh, var4)) {
                           return var3 ? bpoprtrqzpqessmnhjs.BUSY : bpoprtrqzpqessmnhjs.WAITING_SLOT;
                        } else {
                           if (var27 != this.bryxbsdgxzkkubdvosl) {
                              class_1799 var28 = this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
                              int var29 = this.bryxbsdgxzkkubdvosl;
                              this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var27);
                              this.bkctflqpmnptkckehdv(var29, var27, var2, var28);
                              if (var2 != null && var2 == benumylyzzmtucdkghr.bujwarymikkdnbxvqdb()) {
                                 benumylyzzmtucdkghr.bgvhmxwsciufdwwectb(var27);
                              }
                           }

                           this.bryxbsdgxzkkubdvosl = var27;
                           this.bptukkmeetgmaomlzln = var1.method_10062();
                           this.bipcsmpuyeggxyfwrfc = var2;
                           this.bflklfobnkmnheenjwq = var5;
                           this.bgsqklnbowfskghjmzy = var27;
                           this.bazjtrqcrlupyfjiknc = this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
                           this.bznpbbydrererruogbj = this.bmmmiholembtprjffzy.bftnhtyrririhlmzfns();
                           this.bhzclzxuywmeautyxab = this.bmqvjgnyatyhudgbzxe.bgchnprwtirmjdwzuhn();
                           this.bnigxdmcdlrtbolvyuy = this.buftxklslzykmdsblrb.bmwcsftxhkayxvxszyk();
                           return bpoprtrqzpqessmnhjs.READY;
                        }
                     } else {
                        return bpoprtrqzpqessmnhjs.BUSY;
                     }
                  }
               }
            }
         } else {
            return bpoprtrqzpqessmnhjs.BUSY;
         }
      } else {
         return bpoprtrqzpqessmnhjs.BUSY;
      }
   }

   public static void bhylbnkjcnijistflnl() {
      bfxqezogxjgsojjjzvw var0 = brmitvanyalpahqdgwv;
      if (var0 != null && var0.blnkycjhotsdbmeggss()) {
         var0.bkswxaxpnhjjhcfdqzk();
      }
   }

   private void bkswxaxpnhjjhcfdqzk() {
      if (this.bulojmpodnhjejjlrsr.bmwcsftxhkayxvxszyk()
         && this.bvyycjwfadyhkcqdenk()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_68878()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_49814)
         && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var1
         && var1.method_17782() instanceof class_1657 var2
         && var2 != this.bxlmatrogqhhngijwkl.field_1724
         && var2.method_5805()
         && !var2.method_7325()
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var2)
         && var2.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var2.method_5628()) == var2
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         && !brxpnmzptdkxjeztnus.buildzptucejjuytrjl(this)
         && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()
         && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null
         && !bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq()) {
         this.bwyvngixkahbuimqnos();
         this.bhlnjkjecynkkuuajfo(null);
         if (!this.bhfahvuvfzepxsibpik
            && this.bryxbsdgxzkkubdvosl >= 0
            && this.bryxbsdgxzkkubdvosl <= 8
            && this.brerqajjpfxoiikwlju.becwcijvkntprarvpxs(System.nanoTime())
            && ((MultiPlayerGameModeAccessor)this.bxlmatrogqhhngijwkl.field_1761).bullet$getCarriedIndex() == this.bryxbsdgxzkkubdvosl
            && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
               this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562().method_48296()
            )) {
            class_1799 var9 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
            bztadlqujknlfqntywz.bkctflqpmnptkckehdv[] var4 = new bztadlqujknlfqntywz.bkctflqpmnptkckehdv[9];

            for (int var5 = 0; var5 < 9; var5++) {
               class_1799 var6 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var5);
               boolean var7 = !var6.method_7963() || var6.method_7936() - var6.method_7919() > this.bmqvjgnyatyhudgbzxe.bgchnprwtirmjdwzuhn();
               var4[var5] = new bztadlqujknlfqntywz.bkctflqpmnptkckehdv(
                  var6.method_31573(class_3489.field_42611),
                  var6.method_31573(class_3489.field_42612),
                  this.bkctflqpmnptkckehdv(class_5134.field_23721, var6, var9),
                  this.bkctflqpmnptkckehdv(class_5134.field_23723, var6, var9),
                  this.bkctflqpmnptkckehdv(var6, class_1893.field_9118),
                  var7
               );
            }

            int var10 = bztadlqujknlfqntywz.bkctflqpmnptkckehdv(this.bryxbsdgxzkkubdvosl, var4, this.blvttnrgcmhynsyntpw.bmwcsftxhkayxvxszyk());
            if (var10 >= 0 && var10 != this.bryxbsdgxzkkubdvosl) {
               class_1799 var11 = var9.method_7972();
               int var12 = this.bryxbsdgxzkkubdvosl;
               byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var10, "AutoTool");
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var10);
               this.bkctflqpmnptkckehdv(var12, var10, null, var11);
               this.bryxbsdgxzkkubdvosl = var10;
            }
         }
      }
   }

   private void bhlnjkjecynkkuuajfo(Object var1) {
      if (this.brerqajjpfxoiikwlju.active() && this.brerqajjpfxoiikwlju.owner() != var1) {
         this.bjdelnezbvmzbrgikaj();
      }

      this.brerqajjpfxoiikwlju.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724.field_6012, var1);
   }

   private void bkctflqpmnptkckehdv(int var1, int var2, Object var3, class_1799 var4) {
      if (!this.brerqajjpfxoiikwlju.active()) {
         this.bhoiadmjnnoebquefsx = var4;
      }

      this.bkdzmoyjilauwvfkiie = this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
      double var5 = this.bvehvnacgomgycpmrxy.bssqwvmfvyzmqkwuelc();
      double var7 = Math.max(var5, this.bvehvnacgomgycpmrxy.bvxiifkhmtbttqinsio());
      long var9 = Math.round((var5 + ThreadLocalRandom.current().nextDouble() * (var7 - var5)) * 1000000.0);
      this.brerqajjpfxoiikwlju.bkctflqpmnptkckehdv(var1, var2, this.bxlmatrogqhhngijwkl.field_1724.field_6012, var3, System.nanoTime(), var9);
   }

   private boolean bgzqgwinkzcgjukdahy() {
      class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
      if (class_1799.method_7973(var1, this.bkdzmoyjilauwvfkiie)) {
         return true;
      } else if (var1.method_7963() && this.bkdzmoyjilauwvfkiie.method_7963()) {
         class_1799 var2 = var1.method_7972();
         var2.method_7974(this.bkdzmoyjilauwvfkiie.method_7919());
         return class_1799.method_7973(var2, this.bkdzmoyjilauwvfkiie);
      } else {
         return false;
      }
   }

   private void baqufmqibzhmeoptdlf() {
      if (this.brerqajjpfxoiikwlju.active()) {
         if (!this.bdrpjazhwwedfeikzau.bmwcsftxhkayxvxszyk()) {
            this.bjdelnezbvmzbrgikaj();
         } else {
            boolean var1 = this.bxlmatrogqhhngijwkl.field_1755 != null
               || !this.bxlmatrogqhhngijwkl.method_1569()
               || this.bxlmatrogqhhngijwkl.field_1724.method_6115()
               || !this.bxlmatrogqhhngijwkl.field_1724.method_5805()
               || brxpnmzptdkxjeztnus.buildzptucejjuytrjl(this)
               || bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != null
               || bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()
               || bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq()
               || bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
               )
               || ((MultiPlayerGameModeAccessor)this.bxlmatrogqhhngijwkl.field_1761).bullet$getCarriedIndex() != this.bryxbsdgxzkkubdvosl
               || !bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562().method_48296()
               );
            boolean var2 = this.brerqajjpfxoiikwlju.owner() != null && bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this.brerqajjpfxoiikwlju.owner());
            boolean var3 = class_1799.method_7973(
               this.bhoiadmjnnoebquefsx, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(this.brerqajjpfxoiikwlju.original())
            );
            if (this.brerqajjpfxoiikwlju
               .bkctflqpmnptkckehdv(
                  this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                  System.nanoTime(),
                  this.bryxbsdgxzkkubdvosl,
                  this.bgzqgwinkzcgjukdahy(),
                  var3,
                  this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434() || this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434(),
                  var2,
                  var1
               )) {
               int var4 = this.brerqajjpfxoiikwlju.original();
               byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var4, "AutoTool");
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var4);
               this.bryxbsdgxzkkubdvosl = var4;
               this.bjdelnezbvmzbrgikaj();
               this.byqqpbvyrdtmpaqyoyo();
            }
         }
      }
   }

   private void bjdelnezbvmzbrgikaj() {
      this.brerqajjpfxoiikwlju.bzenjegggrsvkorpunm();
      this.bhoiadmjnnoebquefsx = this.bkdzmoyjilauwvfkiie = class_1799.field_8037;
   }

   private bcegkuhgrmydzajylsm.bkctflqpmnptkckehdv bzgkgghrfiescbhdhbv() {
      return this.bmmmiholembtprjffzy.bzasaihdbjxonxhsoky("Silk Touch")
         ? bcegkuhgrmydzajylsm.bkctflqpmnptkckehdv.SILK_TOUCH
         : (
            this.bmmmiholembtprjffzy.bzasaihdbjxonxhsoky("Fortune")
               ? bcegkuhgrmydzajylsm.bkctflqpmnptkckehdv.FORTUNE
               : (
                  this.bmmmiholembtprjffzy.bzasaihdbjxonxhsoky("Fastest")
                     ? bcegkuhgrmydzajylsm.bkctflqpmnptkckehdv.FASTEST
                     : bcegkuhgrmydzajylsm.bkctflqpmnptkckehdv.PRESERVE
               )
         );
   }

   private int bkctflqpmnptkckehdv(class_1799 var1, class_5321<class_1887> var2) {
      try {
         return var1.method_58657().method_57536(this.bxlmatrogqhhngijwkl.field_1687.method_30349().method_30530(class_7924.field_41265).method_46747(var2));
      } catch (RuntimeException var4) {
         return -1;
      }
   }

   private double bkctflqpmnptkckehdv(class_1799 var1, class_1799 var2, class_2680 var3) {
      double var4 = this.bkctflqpmnptkckehdv(class_5134.field_51581, var1, var2);
      double var6 = this.bkctflqpmnptkckehdv(class_5134.field_49076, var1, var2);
      double var8 = this.bxlmatrogqhhngijwkl.field_1724.method_5777(class_3486.field_15517)
         ? this.bkctflqpmnptkckehdv(class_5134.field_51576, var1, var2)
         : 1.0;
      return bdfnjbzvbabjyfsolbg.bzkstwxwvmfnbzwwxya(var1.method_7924(var3), var4, var6, var8);
   }

   private double bkctflqpmnptkckehdv(class_6880<class_1320> var1, class_1799 var2, class_1799 var3) {
      class_1324 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_5996(var1);
      if (var4 == null) {
         return Double.NaN;
      } else if (var2 == var3) {
         return var4.method_6194();
      } else {
         class_1324 var5 = new class_1324(var1, var0 -> {});
         var5.method_26831(var4);
         boolean[] var6 = new boolean[]{true};
         var3.method_57354(class_1304.field_6173, (var3x, var4x) -> {
            if (var3x.equals(var1)) {
               class_1322 var5x = var5.method_6199(var4x.comp_2447());
               if (var5x != null && var5x.equals(var4x)) {
                  var5.method_6200(var4x.comp_2447());
               } else {
                  var6[0] = false;
               }
            }
         });
         var2.method_57354(class_1304.field_6173, (var3x, var4x) -> {
            if (var3x.equals(var1)) {
               if (var5.method_6199(var4x.comp_2447()) != null) {
                  var6[0] = false;
               } else {
                  var5.method_26835(var4x);
               }
            }
         });
         return var6[0] ? var5.method_6194() : Double.NaN;
      }
   }

   private void byqqpbvyrdtmpaqyoyo() {
      this.bptukkmeetgmaomlzln = null;
      this.bipcsmpuyeggxyfwrfc = null;
      this.bflklfobnkmnheenjwq = null;
      this.bazjtrqcrlupyfjiknc = class_1799.field_8037;
      this.bznpbbydrererruogbj = null;
      this.bgsqklnbowfskghjmzy = this.bhzclzxuywmeautyxab = -1;
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.bjdelnezbvmzbrgikaj();
      this.brerqajjpfxoiikwlju.bupjcdexpmkvgzzrtxp();
      this.btbnbzazdqjmoozhhka.bupjcdexpmkvgzzrtxp();
      this.brtrqdjaojhkiehriqq = this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = this.blyodojtsiozuinspse = null;
      this.bryxbsdgxzkkubdvosl = -1;
      this.bqrakgkkriwbicxczxl = Integer.MIN_VALUE;
      this.btoixejqvafqbkciirr = null;
      this.byqqpbvyrdtmpaqyoyo();
      this.bhfahvuvfzepxsibpik = false;
   }
}
