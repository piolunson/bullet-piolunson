package com.bulletclient.client.util;

import com.bulletclient.client.mixin.MultiPlayerGameModeAccessor;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1722;
import net.minecraft.class_1733;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2480;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2595;
import net.minecraft.class_2614;
import net.minecraft.class_2627;
import net.minecraft.class_2680;
import net.minecraft.class_2745;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2885;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3719;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bhzjqmuuyhkwsalolld {
   private final com.bulletclient.client.module.modules.player.bsxubcxqdnuuobulofm bbbrxlyufzcpnaaxyxb;
   private final class_310 bbzwkjdeawatskwiycn;
   private final bhuxhnxxrbwerwqeisb bimtyaajdjycoejavrb = new bhuxhnxxrbwerwqeisb();
   private bhuxhnxxrbwerwqeisb.bfxqezogxjgsojjjzvw bmeaheuhpatjoiwibao;
   private bhzjqmuuyhkwsalolld.benumylyzzmtucdkghr benzwmpwncujqdevksl;
   private List<Long> bfshyzowhbwiyadkjfl = List.of();
   private Iterator<Entry<class_2338, class_2586>> bdfdprjhihctyxugynz;
   private class_2818 bgtcnrckmrttxzehhsu;
   private long bxztbbtusqlnlipvzdd;
   private int blyscikuqqtzcoxyswl;
   private int bcnmkfutgqwmhtjnayj;
   private long bgdpelifmklerlxwklf;
   private long byezazcneqnxhovrzux;
   private volatile bjqlglmjxmipccyptea bxpdckzgqlrifgfyxmu;
   private volatile bhzjqmuuyhkwsalolld.bkctflqpmnptkckehdv bbnuoxjeryrxketvkgq;
   private final AtomicBoolean bivqgovsjdyivizshdv = new AtomicBoolean();
   private boolean bxacdkywsuxnyscjqzn;
   private class_1799 bdxymfzeuvasxegqxby = class_1799.field_8037;
   private String bubxsitratdojyuppqh;

   public bhzjqmuuyhkwsalolld(com.bulletclient.client.module.modules.player.bsxubcxqdnuuobulofm var1, class_310 var2) {
      this.bbbrxlyufzcpnaaxyxb = var1;
      this.bbzwkjdeawatskwiycn = var2;
   }

   public long bayljxleibyexqfnpaq() {
      return this.byezazcneqnxhovrzux;
   }

   public void bobwzwehhhdsnmvhjhg() {
      bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this.bbbrxlyufzcpnaaxyxb);
      this.bimtyaajdjycoejavrb.bobwzwehhhdsnmvhjhg();
      this.bmeaheuhpatjoiwibao = null;
      this.benzwmpwncujqdevksl = null;
      this.bdfdprjhihctyxugynz = null;
      this.bgtcnrckmrttxzehhsu = null;
      this.bfshyzowhbwiyadkjfl = List.of();
      this.bdxymfzeuvasxegqxby = class_1799.field_8037;
      this.bxpdckzgqlrifgfyxmu = null;
      this.bbnuoxjeryrxketvkgq = null;
      this.bivqgovsjdyivizshdv.set(false);
      this.bxacdkywsuxnyscjqzn = false;
      this.blyscikuqqtzcoxyswl = this.bcnmkfutgqwmhtjnayj = 0;
      this.bubxsitratdojyuppqh = null;
   }

   private bhuxhnxxrbwerwqeisb.bfxqezogxjgsojjjzvw bhommysxcvojdfgjjrk() {
      return new bhuxhnxxrbwerwqeisb.bfxqezogxjgsojjjzvw(
         this.bbzwkjdeawatskwiycn.field_1724,
         this.bbzwkjdeawatskwiycn.field_1687,
         this.bbzwkjdeawatskwiycn.method_1562() == null ? null : this.bbzwkjdeawatskwiycn.method_1562().method_48296()
      );
   }

   private boolean bnuotqljzltiipuvdyk() {
      bhuxhnxxrbwerwqeisb.bfxqezogxjgsojjjzvw var1 = this.bhommysxcvojdfgjjrk();
      return this.bmeaheuhpatjoiwibao != null
         && this.bmeaheuhpatjoiwibao.player() == var1.player()
         && this.bmeaheuhpatjoiwibao.world() == var1.world()
         && this.bmeaheuhpatjoiwibao.connection() == var1.connection()
         && var1.player() != null
         && var1.world() != null
         && var1.connection() != null;
   }

   public void tick() {
      if (this.bbzwkjdeawatskwiycn.method_18854()) {
         if (this.bbbrxlyufzcpnaaxyxb.blnkycjhotsdbmeggss()
            && this.bbbrxlyufzcpnaaxyxb.bgjbkgohrenfmzsvhbv()
            && this.bbzwkjdeawatskwiycn.field_1724 != null
            && this.bbzwkjdeawatskwiycn.field_1687 != null
            && this.bbzwkjdeawatskwiycn.method_1562() != null) {
            if (!this.bnuotqljzltiipuvdyk()) {
               this.bobwzwehhhdsnmvhjhg();
               this.bmeaheuhpatjoiwibao = this.bhommysxcvojdfgjjrk();
            }

            this.blkabfqqmetcfuhyrhg();
            if (this.bimtyaajdjycoejavrb.bfqqfazykhfftlhucbf() == bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.OPEN
               && this.bbzwkjdeawatskwiycn.field_1724.field_7512 == this.bbzwkjdeawatskwiycn.field_1724.field_7498) {
               this.bimtyaajdjycoejavrb.bgqijxvthchrwbhdqms();
            }

            if (this.bimtyaajdjycoejavrb.budzcmqzxpmvwvnqgqv(System.nanoTime())) {
               bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this.bbbrxlyufzcpnaaxyxb);
               this.bguzchkgaerlcaaekld("Waiting for a received container menu; aura is paused");
            }

            if (this.bimtyaajdjycoejavrb.bnucqfuplspugrmxczx()
               && this.ready()
               && this.bbzwkjdeawatskwiycn.field_1724.field_7512 == this.bbzwkjdeawatskwiycn.field_1724.field_7498) {
               if (this.benzwmpwncujqdevksl != null
                  && this.bhrunfppuieauvrtdxr()
                  && class_1799.method_7973(this.bdxymfzeuvasxegqxby, this.bbzwkjdeawatskwiycn.field_1724.method_6047())) {
                  class_243 var1 = class_243.method_24953(this.benzwmpwncujqdevksl.position).method_1020(this.bbzwkjdeawatskwiycn.field_1724.method_33571());
                  if (var1.method_1027() <= (this.bkligjpjfgtkmmgqslp() + 0.8) * (this.bkligjpjfgtkmmgqslp() + 0.8)) {
                     float var2 = (float)Math.toDegrees(Math.atan2(var1.field_1350, var1.field_1352)) - 90.0F;
                     float var3 = (float)(
                        -Math.toDegrees(Math.atan2(var1.field_1351, Math.sqrt(var1.field_1352 * var1.field_1352 + var1.field_1350 * var1.field_1350)))
                     );
                     this.benzwmpwncujqdevksl = new bhzjqmuuyhkwsalolld.benumylyzzmtucdkghr(
                        this.benzwmpwncujqdevksl.position,
                        this.benzwmpwncujqdevksl.chunk,
                        this.benzwmpwncujqdevksl.kind,
                        this.benzwmpwncujqdevksl.partner,
                        var2,
                        var3
                     );
                     return;
                  }
               }

               this.bnpqnsujpczjpagmjbj();
               this.bjnmdgmjcriaufhkofr();
            } else {
               if (this.bimtyaajdjycoejavrb.bnucqfuplspugrmxczx()) {
                  this.bnpqnsujpczjpagmjbj();
               }
            }
         } else {
            this.bobwzwehhhdsnmvhjhg();
         }
      }
   }

   private void bnpqnsujpczjpagmjbj() {
      this.benzwmpwncujqdevksl = null;
      this.bdxymfzeuvasxegqxby = class_1799.field_8037;
      this.bimtyaajdjycoejavrb.bnpqnsujpczjpagmjbj();
      bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this.bbbrxlyufzcpnaaxyxb);
   }

   private boolean ready() {
      return this.bnuotqljzltiipuvdyk()
         && this.bbzwkjdeawatskwiycn.field_1761 != null
         && this.bbzwkjdeawatskwiycn.field_1755 == null
         && this.bbzwkjdeawatskwiycn.method_1569()
         && !this.bbzwkjdeawatskwiycn.method_1493()
         && this.bbzwkjdeawatskwiycn.field_1724.method_5805()
         && !this.bbzwkjdeawatskwiycn.field_1724.method_7325()
         && !this.bbzwkjdeawatskwiycn.field_1724.method_68878()
         && !this.bbzwkjdeawatskwiycn.field_1724.method_5765()
         && !this.bbzwkjdeawatskwiycn.field_1724.method_6115()
         && !this.bbzwkjdeawatskwiycn.field_1724.method_5715()
         && !this.bbzwkjdeawatskwiycn.field_1690.field_1904.method_1434()
         && !this.bbzwkjdeawatskwiycn.field_1690.field_1886.method_1434()
         && this.bbzwkjdeawatskwiycn.field_1724.field_7512 == this.bbzwkjdeawatskwiycn.field_1724.field_7498
         && this.bbzwkjdeawatskwiycn.field_1724.field_7512.method_34255().method_7960()
         && !brxpnmzptdkxjeztnus.buildzptucejjuytrjl(this.bbbrxlyufzcpnaaxyxb)
         && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()
         && (!bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs() || this.bxacdkywsuxnyscjqzn)
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bbzwkjdeawatskwiycn.field_1724, this.bbzwkjdeawatskwiycn.field_1687, this.bbzwkjdeawatskwiycn.field_1724.field_6012
         )
         && bbcajhubpjjjivgrnqs.bgrghgjujnnndswdext()
         && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
            this.bbzwkjdeawatskwiycn.field_1724, this.bbzwkjdeawatskwiycn.field_1687, this.bmeaheuhpatjoiwibao.connection()
         )
         && ((MultiPlayerGameModeAccessor)this.bbzwkjdeawatskwiycn.field_1761).bullet$getCarriedIndex()
            == this.bbzwkjdeawatskwiycn.field_1724.method_31548().method_67532()
         && this.bbxtdgjrbydtgrfqljs();
   }

   private boolean bbxtdgjrbydtgrfqljs() {
      class_1799 var1 = this.bbzwkjdeawatskwiycn.field_1724.method_6047();
      return var1.method_7960()
         || !(var1.method_7909() instanceof class_1747)
            && (
               var1.method_31573(class_3489.field_42611)
                  || var1.method_31573(class_3489.field_42614)
                  || var1.method_31573(class_3489.field_42612)
                  || var1.method_31573(class_3489.field_42615)
                  || var1.method_31573(class_3489.field_42613)
            );
   }

   private double bkligjpjfgtkmmgqslp() {
      double var1 = this.bbzwkjdeawatskwiycn.field_1724.method_55754();
      double var3 = this.bbbrxlyufzcpnaaxyxb.buznzgsmgwgvvrocdfj();
      return Double.isFinite(var1) && Double.isFinite(var3) ? Math.max(0.0, Math.min(4.5, Math.min(var3, var1 - 0.1))) : 0.0;
   }

   private bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_2586 var1, class_2338 var2, class_2818 var3) {
      if (var1 != null && var1.method_11010().method_26204() == var3.method_8320(var2).method_26204()) {
         if ((!(var1 instanceof class_2595) || !var3.method_8320(var2).method_27852(class_2246.field_10034))
            && (!(var1 instanceof class_3719) || !var3.method_8320(var2).method_27852(class_2246.field_16328))) {
            if (this.bbbrxlyufzcpnaaxyxb.bdvxforsesnduyokfjz() && var1 instanceof class_2627 && var3.method_8320(var2).method_26204() instanceof class_2480) {
               return bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv.SHULKER;
            } else {
               return this.bbbrxlyufzcpnaaxyxb.bhziikmzebyzkfnwehg()
                     && var1 instanceof class_2614
                     && var3.method_8320(var2).method_27852(class_2246.field_10312)
                  ? bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv.HOPPER
                  : null;
            }
         } else {
            return bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv.CHEST;
         }
      } else {
         return null;
      }
   }

   private void bjnmdgmjcriaufhkofr() {
      Set var1 = bxwlybysczeylusiyzo.botfyukitwjxupepajb(this.bbzwkjdeawatskwiycn.field_1687);
      List var2 = bqwldmlztkweodsmmvg.bkctflqpmnptkckehdv(
         var1, this.bbzwkjdeawatskwiycn.field_1724.method_31477() >> 4, this.bbzwkjdeawatskwiycn.field_1724.method_31479() >> 4, 2
      );
      if (!var2.equals(this.bfshyzowhbwiyadkjfl)) {
         this.bfshyzowhbwiyadkjfl = var2;
         this.bdfdprjhihctyxugynz = null;
         this.bgtcnrckmrttxzehhsu = null;
         this.blyscikuqqtzcoxyswl = 0;
      }

      if (!this.bfshyzowhbwiyadkjfl.isEmpty()) {
         int var3 = 0;
         int var4 = 0;

         while (var3 < 128 && var4 < 4) {
            if (this.bdfdprjhihctyxugynz == null) {
               this.bxztbbtusqlnlipvzdd = (Long)this.bfshyzowhbwiyadkjfl.get(Math.floorMod(this.blyscikuqqtzcoxyswl++, this.bfshyzowhbwiyadkjfl.size()));
               this.bgtcnrckmrttxzehhsu = this.bvndcteukjafoabmecx(this.bxztbbtusqlnlipvzdd);
               var4++;
               this.bcnmkfutgqwmhtjnayj = 0;
               if (this.bgtcnrckmrttxzehhsu == null) {
                  continue;
               }

               this.bdfdprjhihctyxugynz = this.bgtcnrckmrttxzehhsu.method_12214().entrySet().iterator();
            } else if (this.bvndcteukjafoabmecx(this.bxztbbtusqlnlipvzdd) != this.bgtcnrckmrttxzehhsu) {
               this.bdfdprjhihctyxugynz = null;
               this.bgtcnrckmrttxzehhsu = null;
               continue;
            }

            try {
               while (var3 < 128 && this.bcnmkfutgqwmhtjnayj < 4096 && this.bdfdprjhihctyxugynz.hasNext()) {
                  Entry var5 = (Entry)this.bdfdprjhihctyxugynz.next();
                  var3++;
                  this.bcnmkfutgqwmhtjnayj++;
                  class_2338 var6 = (class_2338)var5.getKey();
                  bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv var7 = this.bkctflqpmnptkckehdv((class_2586)var5.getValue(), var6, this.bgtcnrckmrttxzehhsu);
                  if (var7 != null && !this.bimtyaajdjycoejavrb.bzkstwxwvmfnbzwwxya(var6.method_10063(), System.nanoTime())) {
                     class_243 var8 = this.bbzwkjdeawatskwiycn.field_1724.method_33571();
                     class_243 var9 = class_243.method_24953(var6);
                     if (!(var8.method_1025(var9) > (this.bkligjpjfgtkmmgqslp() + 0.8) * (this.bkligjpjfgtkmmgqslp() + 0.8))
                        && this.bhchzcpptyvoksmewkr(var8, var9)) {
                        class_3965 var10 = this.bbzwkjdeawatskwiycn
                           .field_1687
                           .method_17742(new class_3959(var8, var9, class_3960.field_17559, class_242.field_1348, this.bbzwkjdeawatskwiycn.field_1724));
                        if (this.bkctflqpmnptkckehdv(var10, var6, var8)) {
                           long var11 = var6.method_10063();
                           class_2680 var13 = this.bgtcnrckmrttxzehhsu.method_8320(var6);
                           if (var5.getValue() instanceof class_2595 && var13.method_11654(class_2281.field_10770) != class_2745.field_12569) {
                              class_2338 var14 = var6.method_10093(class_2281.method_9758(var13));
                              if (this.bvndcteukjafoabmecx(bqwldmlztkweodsmmvg.bhchzcpptyvoksmewkr(var14.method_10263() >> 4, var14.method_10260() >> 4))
                                 == null) {
                                 continue;
                              }

                              var11 = var14.method_10063();
                           }

                           class_243 var18 = var9.method_1020(var8);
                           float var15 = (float)Math.toDegrees(Math.atan2(var18.field_1350, var18.field_1352)) - 90.0F;
                           float var16 = (float)(
                              -Math.toDegrees(
                                 Math.atan2(var18.field_1351, Math.sqrt(var18.field_1352 * var18.field_1352 + var18.field_1350 * var18.field_1350))
                              )
                           );
                           if (Float.isFinite(var15)
                              && Float.isFinite(var16)
                              && this.bimtyaajdjycoejavrb
                                 .bkctflqpmnptkckehdv(this.bmeaheuhpatjoiwibao, var6.method_10063(), var11, var7, this.bgdpelifmklerlxwklf, System.nanoTime())) {
                              this.benzwmpwncujqdevksl = new bhzjqmuuyhkwsalolld.benumylyzzmtucdkghr(
                                 var6.method_10062(), this.bgtcnrckmrttxzehhsu, var7, var11, var15, var16
                              );
                              this.bdxymfzeuvasxegqxby = this.bbzwkjdeawatskwiycn.field_1724.method_6047().method_7972();
                              return;
                           }
                        }
                     }
                  }
               }

               if (this.bcnmkfutgqwmhtjnayj < 4096 && this.bdfdprjhihctyxugynz.hasNext()) {
                  return;
               }

               this.bdfdprjhihctyxugynz = null;
               this.bgtcnrckmrttxzehhsu = null;
            } catch (ConcurrentModificationException var17) {
               this.bdfdprjhihctyxugynz = null;
               this.bgtcnrckmrttxzehhsu = null;
            }
         }
      }
   }

   private class_2818 bvndcteukjafoabmecx(long var1) {
      return this.bnuotqljzltiipuvdyk() && bxwlybysczeylusiyzo.botfyukitwjxupepajb(this.bbzwkjdeawatskwiycn.field_1687).contains(var1)
         ? this.bbzwkjdeawatskwiycn
            .field_1687
            .method_2935()
            .method_2857(bqwldmlztkweodsmmvg.buugagngkenshvqmngx(var1), bqwldmlztkweodsmmvg.bngkmnybykltjerwmep(var1), class_2806.field_12803, false)
         : null;
   }

   private boolean bhchzcpptyvoksmewkr(class_243 var1, class_243 var2) {
      Set var3 = bxwlybysczeylusiyzo.botfyukitwjxupepajb(this.bbzwkjdeawatskwiycn.field_1687);
      int var4 = (int)Math.floor(Math.min(var1.field_1352, var2.field_1352)) >> 4;
      int var5 = (int)Math.floor(Math.max(var1.field_1352, var2.field_1352)) >> 4;
      int var6 = (int)Math.floor(Math.min(var1.field_1350, var2.field_1350)) >> 4;
      int var7 = (int)Math.floor(Math.max(var1.field_1350, var2.field_1350)) >> 4;
      if (var5 - var4 <= 1 && var7 - var6 <= 1) {
         for (int var8 = var4; var8 <= var5; var8++) {
            for (int var9 = var6; var9 <= var7; var9++) {
               if (!var3.contains(bqwldmlztkweodsmmvg.bhchzcpptyvoksmewkr(var8, var9))) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean bhrunfppuieauvrtdxr() {
      if (this.benzwmpwncujqdevksl != null && this.bnuotqljzltiipuvdyk()) {
         class_2818 var1 = this.bvndcteukjafoabmecx(
            bqwldmlztkweodsmmvg.bhchzcpptyvoksmewkr(
               this.benzwmpwncujqdevksl.position.method_10263() >> 4, this.benzwmpwncujqdevksl.position.method_10260() >> 4
            )
         );
         if (var1 == this.benzwmpwncujqdevksl.chunk
            && this.bkctflqpmnptkckehdv((class_2586)var1.method_12214().get(this.benzwmpwncujqdevksl.position), this.benzwmpwncujqdevksl.position, var1)
               == this.benzwmpwncujqdevksl.kind) {
            if (this.benzwmpwncujqdevksl.partner != this.benzwmpwncujqdevksl.position.method_10063()) {
               class_2338 var2 = class_2338.method_10092(this.benzwmpwncujqdevksl.partner);
               class_2818 var3 = this.bvndcteukjafoabmecx(bqwldmlztkweodsmmvg.bhchzcpptyvoksmewkr(var2.method_10263() >> 4, var2.method_10260() >> 4));
               if (var3 == null || !var3.method_8320(var2).method_27852(class_2246.field_10034)) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_3965 var1, class_2338 var2, class_243 var3) {
      return var1 != null
         && var1.method_17783() == class_240.field_1332
         && !var1.method_17781()
         && var1.method_17777().equals(var2)
         && var3.method_1025(var1.method_17784()) <= this.bkligjpjfgtkmmgqslp() * this.bkligjpjfgtkmmgqslp();
   }

   private class_3965 bgwhwihbukxgcmfkmlw(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1) {
      if (this.bhrunfppuieauvrtdxr()
         && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
            var1,
            this.bmeaheuhpatjoiwibao.connection(),
            this.bbzwkjdeawatskwiycn.field_1724,
            this.bbzwkjdeawatskwiycn.field_1687,
            this.bbzwkjdeawatskwiycn.field_1724.method_23317(),
            this.bbzwkjdeawatskwiycn.field_1724.method_23318(),
            this.bbzwkjdeawatskwiycn.field_1724.method_23321(),
            this.bbzwkjdeawatskwiycn.field_1724.method_5751()
         )
         && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this.bbbrxlyufzcpnaaxyxb) {
         class_243 var2 = new class_243(var1.x(), var1.y() + var1.eyeHeight(), var1.z());
         class_243 var3 = var2.method_1019(class_243.method_1030(var1.pitch(), var1.yaw()).method_1021(this.bkligjpjfgtkmmgqslp()));
         if (!this.bhchzcpptyvoksmewkr(var2, var3)) {
            return null;
         } else {
            class_3965 var4 = this.bbzwkjdeawatskwiycn
               .field_1687
               .method_17742(new class_3959(var2, var3, class_3960.field_17559, class_242.field_1348, this.bbzwkjdeawatskwiycn.field_1724));
            return this.bkctflqpmnptkckehdv(var4, this.benzwmpwncujqdevksl.position, var2) ? var4 : null;
         }
      } else {
         return null;
      }
   }

   public void brldcjxawxwtrmxcasb(int var1) {
      if (this.bbzwkjdeawatskwiycn.method_18854()
         && this.bbbrxlyufzcpnaaxyxb.blnkycjhotsdbmeggss()
         && this.bbbrxlyufzcpnaaxyxb.bgjbkgohrenfmzsvhbv()
         && var1 <= 0
         && this.bimtyaajdjycoejavrb.bnucqfuplspugrmxczx()
         && this.benzwmpwncujqdevksl != null
         && this.ready()
         && class_1799.method_7973(this.bdxymfzeuvasxegqxby, this.bbzwkjdeawatskwiycn.field_1724.method_6047())) {
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         class_3965 var3 = this.bgwhwihbukxgcmfkmlw(var2);
         if (var3 != null && bmqmfqogakvudmvtccj.bqyxddazzmwxujpdztu(this.bbbrxlyufzcpnaaxyxb)) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var4 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("ChestSteal")) {
               this.bxacdkywsuxnyscjqzn = true;

               try (bkaofnzgxkgroplfqym var5 = bkaofnzgxkgroplfqym.benumylyzzmtucdkghr(this.bbbrxlyufzcpnaaxyxb, class_1268.field_5808)) {
                  if (var5.ready() && var2 == bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs() && this.ready() && this.bgwhwihbukxgcmfkmlw(var2) != null) {
                     bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv var6 = bbcajhubpjjjivgrnqs.bizoxthmgsbrftvbqjg();
                     if (var6 != null
                        && var6.active()
                        && var6.actor() == this.bbzwkjdeawatskwiycn.field_1724
                        && var6.world() == this.bbzwkjdeawatskwiycn.field_1687
                        && var6.connection() == this.bmeaheuhpatjoiwibao.connection()) {
                        if (!this.bimtyaajdjycoejavrb.bkctflqpmnptkckehdv(this.bmeaheuhpatjoiwibao, this.bgdpelifmklerlxwklf, var1, System.nanoTime())) {
                           return;
                        }

                        bjqlglmjxmipccyptea var7 = new bjqlglmjxmipccyptea(var6, var3.method_17777().method_10063(), class_1268.field_5808.ordinal());
                        this.bxpdckzgqlrifgfyxmu = var7;

                        try {
                           try {
                              this.byezazcneqnxhovrzux++;
                              class_1269 var8 = this.bbzwkjdeawatskwiycn
                                 .field_1761
                                 .method_2896(this.bbzwkjdeawatskwiycn.field_1724, class_1268.field_5808, var3);
                              bpvzbdghigryjwcqbms.bkctflqpmnptkckehdv(this.bbzwkjdeawatskwiycn.field_1724, var8);
                              this.bimtyaajdjycoejavrb.bibtpzeosqcslbgzcnv(var7.bomwdkdmudkwvrzpafy());
                              if (!var7.bomwdkdmudkwvrzpafy()) {
                                 this.bguzchkgaerlcaaekld("Native container use was not synchronously forwarded; aura is paused");
                                 return;
                              }
                           } catch (RuntimeException var38) {
                              this.bimtyaajdjycoejavrb.bibtpzeosqcslbgzcnv(var7.bomwdkdmudkwvrzpafy());
                              this.bguzchkgaerlcaaekld("Native container use ended unexpectedly; aura is paused pending a menu receipt");
                           }

                           return;
                        } finally {
                           this.bbnuoxjeryrxketvkgq = new bhzjqmuuyhkwsalolld.bkctflqpmnptkckehdv(
                              this.bmeaheuhpatjoiwibao.player(),
                              this.bmeaheuhpatjoiwibao.world(),
                              this.bmeaheuhpatjoiwibao.connection(),
                              var7.bwbeotzlybxysooevie()
                           );
                           this.bxpdckzgqlrifgfyxmu = null;
                           var7.close();
                        }
                     }

                     return;
                  }
               } finally {
                  this.bxacdkywsuxnyscjqzn = false;
               }
            } finally {
               if (!this.bimtyaajdjycoejavrb.bpblymqmeyxppliwbpb()) {
                  bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this.bbbrxlyufzcpnaaxyxb);
               }
            }
         }
      }
   }

   public void bfxqezogxjgsojjjzvw(Object var1, Object var2, Object var3, long var4, long var6, long var8, long var10, Object var12) {
      bjqlglmjxmipccyptea var13 = this.bxpdckzgqlrifgfyxmu;
      if (var12 instanceof class_2885 var14) {
         if (var13 == null) {
            bhzjqmuuyhkwsalolld.bkctflqpmnptkckehdv var16 = this.bbnuoxjeryrxketvkgq;
            if (var16 != null && var16.player == var1 && var16.world == var2 && var16.connection == var3 && var6 != var16.origin) {
               this.bivqgovsjdyivizshdv.set(true);
            }
         } else {
            class_3965 var15 = var14.method_12543();
            if (var15 != null && var14.method_12546() != null) {
               var13.bkctflqpmnptkckehdv(
                  var1, var2, var3, var4, var6, var8, var10, var15.method_17777().method_10063(), var14.method_12546().ordinal(), var14.method_42080()
               );
            }
         }
      }
   }

   public void bssjifcbliuubueddkh(Object var1, int var2) {
      if (this.bbzwkjdeawatskwiycn.method_18854()
         && this.bnuotqljzltiipuvdyk()
         && var1 == this.bbzwkjdeawatskwiycn.method_1562()
         && this.bbzwkjdeawatskwiycn.field_1724.field_7512 != this.bbzwkjdeawatskwiycn.field_1724.field_7498
         && this.bbzwkjdeawatskwiycn.field_1724.field_7512.field_7763 == var2) {
         this.blkabfqqmetcfuhyrhg();
         class_1703 var3 = this.bbzwkjdeawatskwiycn.field_1724.field_7512;
         bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv var4 = var3 instanceof class_1733
            ? bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv.SHULKER
            : (
               var3 instanceof class_1722
                  ? bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv.HOPPER
                  : (var3 instanceof class_1707 ? bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv.CHEST : null)
            );
         if (this.bimtyaajdjycoejavrb.bkctflqpmnptkckehdv(this.bmeaheuhpatjoiwibao, this.bgdpelifmklerlxwklf, var2, var4, System.nanoTime())) {
            this.benzwmpwncujqdevksl = null;
            this.bdxymfzeuvasxegqxby = class_1799.field_8037;
            this.bbnuoxjeryrxketvkgq = null;
            bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this.bbbrxlyufzcpnaaxyxb);
            this.bguzchkgaerlcaaekld("Container menu received");
         }
      }
   }

   public void bvdcctpxqlpotymoziv() {
      if (!this.bxacdkywsuxnyscjqzn) {
         this.bgdpelifmklerlxwklf++;
         this.bimtyaajdjycoejavrb.bcrhrsqsidjtwqbllnr();
         if (this.bimtyaajdjycoejavrb.bpblymqmeyxppliwbpb()) {
            bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this.bbbrxlyufzcpnaaxyxb);
         }
      }
   }

   private void blkabfqqmetcfuhyrhg() {
      if (this.bivqgovsjdyivizshdv.getAndSet(false)) {
         this.bvdcctpxqlpotymoziv();
      }
   }

   public boolean bbbodwupmbycuqanaig() {
      return !this.bimtyaajdjycoejavrb.bpblymqmeyxppliwbpb();
   }

   public boolean bgopgvxulrseefmxbgz() {
      return this.bbzwkjdeawatskwiycn.method_18854()
         && this.bbbrxlyufzcpnaaxyxb.blnkycjhotsdbmeggss()
         && this.bbbrxlyufzcpnaaxyxb.bgjbkgohrenfmzsvhbv()
         && (
            this.bimtyaajdjycoejavrb.bfqqfazykhfftlhucbf() == bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.AIMING
               || this.bxacdkywsuxnyscjqzn && this.bimtyaajdjycoejavrb.bpblymqmeyxppliwbpb()
         )
         && this.benzwmpwncujqdevksl != null
         && this.ready()
         && this.bhrunfppuieauvrtdxr();
   }

   public float yaw() {
      return this.benzwmpwncujqdevksl == null ? 0.0F : this.benzwmpwncujqdevksl.yaw;
   }

   public float pitch() {
      return this.benzwmpwncujqdevksl == null ? 0.0F : this.benzwmpwncujqdevksl.pitch;
   }

   private void bguzchkgaerlcaaekld(String var1) {
      if (!var1.equals(this.bubxsitratdojyuppqh) && this.bbzwkjdeawatskwiycn.field_1724 != null) {
         this.bubxsitratdojyuppqh = var1;
         this.bbzwkjdeawatskwiycn.field_1724.method_7353(class_2561.method_43470("[ChestSteal] " + var1), false);
      }
   }

   private record benumylyzzmtucdkghr(class_2338 position, class_2818 chunk, bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv kind, long partner, float yaw, float pitch) {
   }

   private record bkctflqpmnptkckehdv(Object player, Object world, Object connection, long origin) {
   }
}
