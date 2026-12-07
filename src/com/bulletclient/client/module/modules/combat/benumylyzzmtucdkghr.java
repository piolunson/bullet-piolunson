package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.util.bcelrbgusqneyedjyxk;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.beysvrqjyqeyqylkdbq;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bixdjmcqmjqfaeqceiz;
import com.bulletclient.client.util.bkhrarxwflnakigjrqi;
import com.bulletclient.client.util.bmwraxgyuiwnbsjnghv;
import com.bulletclient.client.util.bohghbawvtoqsfyvaxk;
import com.bulletclient.client.util.bscesnbzsvqjaftmpal;
import com.bulletclient.client.util.bsnlfwozbpxcxqkwyuu;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_12392;
import net.minecraft.class_1297;
import net.minecraft.class_1588;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_634;
import net.minecraft.class_9779;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public class benumylyzzmtucdkghr extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan, bwyxqucrouvbvtureoc {
   private static benumylyzzmtucdkghr beunjsduniecxxvlfyc;
   private static final String[] blbmtdnmajddhefertr = new String[]{"Head", "Body", "Feet"};
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bifixsexqsfbwafretj;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brootifdzxgbxawxwtp;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bgovmttwaplwjkmpige;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bocuyzlnofbdrsocvzb;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bruvgyejclatcmcaozi;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqjidcjsohhsntryazp;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bauztrcxgmcplyqvyan;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bstwkylmutxqxptyblp;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpjmldvjcwtagmxsjqe;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btqddujnqkxfbbxgdfm;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqvwdpdisapdkpaqiyf;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brdgjgafsckmrmkagvz;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bijeinmvhwhbazfiyph;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsfghvzvbnzyeoliwta;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdxuzyibjehxnbqkisl;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmgutpkraakwsqzcxsj;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brhrobubejwlukbahxo;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmhfhlytwpgcauqysgh;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blpbsrrknvcgmfybytu;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bktvmhjwefzrfcburfa;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bryawayojkuxznpibuf;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvtudsbdkyjctllxcpz;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjwiiolnicrdwwyuetv;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgecomatityarjmggmq;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bxffjbtltaaefkybepv;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwdpbvclbfbuoakczzd;
   private class_1297 bpwezglgfflukthyley;
   private int bgysbmszahkplurhfpl;
   private String bmhcgdnlkwocshjednp = blbmtdnmajddhefertr[0];
   private final Random bywxrzkzpoeotaybjva = new Random();
   private class_1297 bbjkewvgrilmpyhnbrh;
   private long bxgujlhhzjxhlinpxjd;
   private double bqxfukxegieqlilrrzm;
   private double biamoxwlmgdpsuevgpy;
   private double biqetystbiwoqvzwqzi;
   private Object bgzxtxglarkaevurudn;
   private Object burxgnnbjxvqlsgnfix;
   private class_1297 bavhimnlfcrmflefsyc;
   private boolean bocejapzrmlzkmfqyzn;
   private float bguobeyygejiogttmui;
   private float blgeagmhxhyodpyqcta;
   private boolean boeuauohhjeacolfyus;
   private static final double baxpclnoqapslfrpqhj = 0.5;
   private static final double bbaoevrbnvyanxqpzkb = 0.2;
   private static final double bqqbewtpzpgoirjisax = 3.0;
   private class_1297 btmbhaajxbltcdrejal;
   private Object bmrzstfvfgvekvovpzv;
   private Object bjgfyeodakgtunxmqri;
   private Object baybhtiurdyyuxsprqe;
   private final com.bulletclient.client.util.bgqurtxjxahwllrsdlj boqqytipqadefhkbuff = new com.bulletclient.client.util.bgqurtxjxahwllrsdlj();
   private int boysotszsoumjsaqsum;
   private class_243 bemxolhdoavlujoqnor = class_243.field_1353;
   private class_243 bedesezgmlntnrpnxzb = class_243.field_1353;
   private final com.bulletclient.client.util.bobwzwehhhdsnmvhjhg blvnjahbflodsezhllz = new com.bulletclient.client.util.bobwzwehhhdsnmvhjhg();
   private final com.bulletclient.client.util.befdkyxdvwlsgqbwruu bzbfaaexvrckxyrdudy = new com.bulletclient.client.util.befdkyxdvwlsgqbwruu();
   private final com.bulletclient.client.util.btaomodwytqnozbssan bzlqnganxudhbiknfbu = new com.bulletclient.client.util.btaomodwytqnozbssan();
   private class_1297 bawmntxpdmsogmqpveh;
   private class_243 bnungskndhxbughpxnk;
   private static final double bujwouqxkzuxfblltkd = 0.02;
   private static final double bgrsrlhvyxgecxxfslv = 0.75;
   private static final double bpjeeevzcgritffingy = 0.2;
   private static final double bciumsovdbasitjkamh = 1.0;
   private static final int bhivfippnewpzelkqkh = 3;
   private int bxktqdskpgecpzhroju = 3;
   private class_243 bjgagcbpqpwkczvfqel;
   private class_1297 bvhjmiejdxwksjajail;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgriogwbjuwkqlxotzl;
   private final bohghbawvtoqsfyvaxk bncrmdplrtlckzatdao = new bohghbawvtoqsfyvaxk();
   private boolean bxryywwofbdhwcudvqo;
   private static final class_243 botxgrqcogytllcvcrl = new class_243(0.5, 0.5, 0.5);
   private static final class_243[] bgjhoigqladbdbpwxzc = new class_243[]{
      new class_243(0.5, 0.89, 0.5), new class_243(0.5, 0.565, 0.5), new class_243(0.5, 0.125, 0.5), botxgrqcogytllcvcrl
   };
   private static final String[] bxktfcvzatnapwmxtet = new String[]{"Head", "Body", "Feet", "Nearest"};
   private static final double bjuvotlyyzjjymyspgr = 3.0;
   private static final double brdqdypabyyvhnnchsf = 25.0;
   private static final double bpkhrvsgfxtouajpguu = 2.0;
   private static final double bmcjfxlgrvejhtoaxzu = 1.0;
   private static final double baglgqsvrgymlpkjrmm = 100.0;
   private class_1297 bzacldyxbaxxkkcnuli;
   private class_243 bkvrzmufmycmqvemhjl;

   public static benumylyzzmtucdkghr blepuqwyfdsicahylvr() {
      return beunjsduniecxxvlfyc;
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      return !this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()
         && this.bhbjolscmezkcbijqqb()
         && (this.bvhjmiejdxwksjajail != null || this.bzlqnganxudhbiknfbu.bdrhgcnqhabkaxhaczf());
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 10;
   }

   private class_238 bhchzcpptyvoksmewkr(class_1297 var1) {
      bdyoawrbljahdmcyqqi.bvophianfmxfommakaa(var1);
      class_238 var2 = bdyoawrbljahdmcyqqi.bxqegnymqbwnrqvpjqo(var1);
      class_238 var3 = var1.method_5829();
      if (!var2.equals(var3)) {
         return var2;
      } else {
         class_243 var4 = bkhrarxwflnakigjrqi.boaaprbgylwfknkioeb(var1).method_1020(var1.method_73189());
         if (var4.method_1027() > 9.0) {
            return var3;
         } else {
            int var5 = var1 == this.btmbhaajxbltcdrejal ? this.bxktqdskpgecpzhroju : 3;
            return var3.method_997(var4.method_1021(1.0 / var5));
         }
      }
   }

   public benumylyzzmtucdkghr() {
      super(
         "Aimbot",
         "Tracks targets with configurable acquisition and tracking turn speeds",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      beunjsduniecxxvlfyc = this;
      bdouxrpiozhfqfxdiem.benumylyzzmtucdkghr(this);
      btaomodwytqnozbssan.bkctflqpmnptkckehdv((btaomodwytqnozbssan)this);
      this.bwdpbvclbfbuoakczzd = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false));
      this.bijeinmvhwhbazfiyph = this.add(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Target Priority", "Attackable First", "Distance & Angle", "Attackable First")
      );
      this.brdgjgafsckmrmkagvz = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Adaptive Prediction", true), () -> true
      );
      this.bifixsexqsfbwafretj = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("FOV", 120.0, 1.0, 360.0, true));
      this.brootifdzxgbxawxwtp = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 4.0, 0.0, 6.0, false));
      this.bgovmttwaplwjkmpige = this.add(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Aim At", "Best", "Best", "Head", "Body", "Feet", "Nearest")
      );
      this.bocuyzlnofbdrsocvzb = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Multipoint", 0.0, 0.0, 100.0, false, 0.5));
      this.bruvgyejclatcmcaozi = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Speed %", "speed_percent_v2", 100.0, 1.0, 100.0, true, 0.0)
      );
      this.bqjidcjsohhsntryazp = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Acquire Turn Speed", "acquire_turn_dps_v1", 900.0, 20.0, 3600.0, false, 0.0)
      );
      this.bauztrcxgmcplyqvyan = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Track Turn Speed", "track_turn_dps_v1", 540.0, 20.0, 3600.0, false, 0.0)
      );
      this.bstwkylmutxqxptyblp = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Response", "Exponential", "Exponential", "Linear"));
      this.bpjmldvjcwtagmxsjqe = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Response Time (ms)", "response_ms_v1", 75.0, 0.0, 500.0, true, 0.0),
         () -> this.bstwkylmutxqxptyblp.bzasaihdbjxonxhsoky("Exponential")
      );
      this.btqddujnqkxfbbxgdfm = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Turn Acceleration", "turn_accel_dps2_v1", 18000.0, 0.0, 72000.0, true, 0.0)
      );
      this.bqvwdpdisapdkpaqiyf = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Tracking Feedforward %", "tracking_ff_v1", 100.0, 0.0, 100.0, true, 0.0)
      );
      this.bsfghvzvbnzyeoliwta = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Vertical Strength %", "vertical_strength_v1", 100.0, 0.0, 100.0, true, 0.0)
      );
      this.bdxuzyibjehxnbqkisl = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Acquire Angle", "acquire_angle_v1", 15.0, 1.0, 90.0, false, 0.0)
      );
      this.bmgutpkraakwsqzcxsj = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Yield To Mouse", "mouse_yield_deg_v1", 1.2, 0.0, 10.0, false, 0.0)
      );
      this.brhrobubejwlukbahxo = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Deadzone", "deadzone_v3", 1.1, 0.0, 10.0, false, 0.0));
      this.bmhfhlytwpgcauqysgh = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("PredictTicks", "predict_ticks_v2", 0.0, 0.0, 3.0, false, 0.0)
      );
      this.blpbsrrknvcgmfybytu = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("TargetPlayers", true));
      this.bktvmhjwefzrfcburfa = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("OnlyWhenAttacking", false));
      this.bryawayojkuxznpibuf = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Pause While Using", true));
      this.bgriogwbjuwkqlxotzl = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Silent Aim", false));
      this.bmgutpkraakwsqzcxsj.bfxqezogxjgsojjjzvw(() -> !this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk());
      this.bvtudsbdkyjctllxcpz = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Draw Hitbox", false));
      this.bjwiiolnicrdwwyuetv = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Draw Line", false));
      this.bgecomatityarjmggmq = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Debug HUD", false));
      this.bxffjbtltaaefkybepv = this.add(
         new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Reaction", "reaction_v4", 0.0, 0.0, 0.0, 400.0, true, 0.0)
      );
      this.bocuyzlnofbdrsocvzb.bfxqezogxjgsojjjzvw(() -> true);
      this.bqjidcjsohhsntryazp.bfxqezogxjgsojjjzvw(() -> true);
      this.bauztrcxgmcplyqvyan.bfxqezogxjgsojjjzvw(() -> true);
      this.bstwkylmutxqxptyblp.bfxqezogxjgsojjjzvw(() -> true);
      this.bpjmldvjcwtagmxsjqe.bfxqezogxjgsojjjzvw(() -> true);
      this.btqddujnqkxfbbxgdfm.bfxqezogxjgsojjjzvw(() -> true);
      this.bqvwdpdisapdkpaqiyf.bfxqezogxjgsojjjzvw(() -> true);
      this.bsfghvzvbnzyeoliwta.bfxqezogxjgsojjjzvw(() -> true);
      this.bdxuzyibjehxnbqkisl.bfxqezogxjgsojjjzvw(() -> true);
      this.bmgutpkraakwsqzcxsj.bfxqezogxjgsojjjzvw(() -> true);
      this.brhrobubejwlukbahxo.bfxqezogxjgsojjjzvw(() -> true);
      this.bmhfhlytwpgcauqysgh.bfxqezogxjgsojjjzvw(() -> true);
      this.blpbsrrknvcgmfybytu.bfxqezogxjgsojjjzvw(() -> true);
      this.bvtudsbdkyjctllxcpz.bfxqezogxjgsojjjzvw(() -> true);
      this.bjwiiolnicrdwwyuetv.bfxqezogxjgsojjjzvw(() -> true);
      this.bgecomatityarjmggmq.bfxqezogxjgsojjjzvw(() -> true);
      this.bxffjbtltaaefkybepv.bfxqezogxjgsojjjzvw(() -> true);
   }

   public boolean bmlmhdxsnqhlvaycome() {
      return this.bgecomatityarjmggmq.bmwcsftxhkayxvxszyk();
   }

   public class_1297 bcdiekdqauniittkeyu() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bpwezglgfflukthyley != null && this.bpwezglgfflukthyley.method_5805()) {
         return this.bxlmatrogqhhngijwkl.field_1724.field_6012 - this.bgysbmszahkplurhfpl <= 2 ? this.bpwezglgfflukthyley : null;
      } else {
         return null;
      }
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      if (this.bgecomatityarjmggmq.bmwcsftxhkayxvxszyk()) {
         class_327 var3 = this.bxlmatrogqhhngijwkl.field_1772;
         if (var3 != null) {
            String[] var4 = com.bulletclient.client.util.bduerghvnfxovuowvek.brobsptdkzpbshhcmzu();
            String[] var5 = new String[var4.length + 2];
            var5[0] = "Aimbot: " + this.beguhfhsbumfoorcwvw();
            System.arraycopy(var4, 0, var5, 1, var4.length);
            var5[var5.length - 1] = "Server checks: UNVERIFIED";
            byte var6 = 4;
            byte var7 = 40;

            for (String var11 : var5) {
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var6 - 2, var7 - 2, var3.method_1727(var11) + 4, 12, Integer.MIN_VALUE);
               bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, var3, var11, var6, var7, -1);
               var7 += 13;
            }
         }
      }
   }

   private String beguhfhsbumfoorcwvw() {
      if (this.bxlmatrogqhhngijwkl.field_1724 == null || this.bxlmatrogqhhngijwkl.field_1687 == null) {
         return "No world/player";
      } else if (this.bryawayojkuxznpibuf.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724.method_6115()) {
         return "Paused while using item";
      } else if (!this.bhbjolscmezkcbijqqb()) {
         return "Paused by screen, input or player state";
      } else if (bdouxrpiozhfqfxdiem.bvvjsfohvxmiundfxqx(this)) {
         return "Rotation owned by another module";
      } else if (this.bpwezglgfflukthyley == null) {
         return "No eligible visible target";
      } else {
         return !this.bocejapzrmlzkmfqyzn && !this.bzlqnganxudhbiknfbu.bdrhgcnqhabkaxhaczf() ? "Tracking" : "Turning";
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bmvnovwskwjaigvyxkh();
      if (!this.bsnageuikzjzbqhvrxe()) {
         this.bkjwpeiccpadcusjehg();
      } else {
         brtrqdjaojhkiehriqq var1 = this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk() ? brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq() : null;
         class_1297 var2;
         if (var1 != null && var1.bwxbdufrcrtxbotjxpi()) {
            var2 = var1.bclnnmbcbzmwjqosnrj();
            if (var2 == null
               || var2.method_31481()
               || !var2.method_5805()
               || var2.method_73183() != this.bxlmatrogqhhngijwkl.field_1687
               || this.bxlmatrogqhhngijwkl.field_1687.method_8469(var2.method_5628()) != var2
               || !this.bzkstwxwvmfnbzwwxya(var2)
               || !this.bdyoawrbljahdmcyqqi(var2)) {
               this.bkjwpeiccpadcusjehg();
               return;
            }
         } else {
            var2 = this.bhmpyfuooydjwfpbpxb();
         }

         if (var2 != null) {
            this.btktsyzjpevueiiqpxe(var2);
         } else {
            this.bkjwpeiccpadcusjehg();
         }
      }
   }

   public void btktsyzjpevueiiqpxe(class_1297 var1) {
      if (this.bsnageuikzjzbqhvrxe()
         && var1 != null
         && this.bzkstwxwvmfnbzwwxya(var1)
         && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && this.bdyoawrbljahdmcyqqi(var1)) {
         if (var1 != this.bpwezglgfflukthyley
            || this.bxlmatrogqhhngijwkl.field_1724.field_6012 - this.bgysbmszahkplurhfpl > 1
            || this.bxlmatrogqhhngijwkl.field_1724.field_6012 < this.bgysbmszahkplurhfpl) {
            this.blvnjahbflodsezhllz.bobwzwehhhdsnmvhjhg();
            this.bzbfaaexvrckxyrdudy.bobwzwehhhdsnmvhjhg();
         }

         if (var1 != this.bpwezglgfflukthyley) {
            com.bulletclient.client.util.bduerghvnfxovuowvek.bobwzwehhhdsnmvhjhg();
         }

         this.bpwezglgfflukthyley = var1;
         this.bgysbmszahkplurhfpl = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
         class_243 var3 = this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()
            ? class_243.method_1030(this.bncrmdplrtlckzatdao.sourcePitch(), this.bncrmdplrtlckzatdao.sourceYaw())
            : this.bxlmatrogqhhngijwkl.field_1724.method_5720();
         class_243 var4 = this.btewvctgzwuxdhjclwb(var1);
         class_238 var5 = this.bhchzcpptyvoksmewkr(var1).method_997(var4);
         class_243 var6 = this.bgovmttwaplwjkmpige.bzasaihdbjxonxhsoky("Best")
            ? this.bkctflqpmnptkckehdv(var1, bkctflqpmnptkckehdv(var5), var5, var2)
            : this.bkctflqpmnptkckehdv(var5, var2, var3);
         if (var6 != null && this.benumylyzzmtucdkghr(var2, var6)) {
            this.bawmntxpdmsogmqpveh = var1;
            this.bnungskndhxbughpxnk = var6.method_1020(var1.method_73189());
            class_243 var7 = var6.method_1020(var2);
            class_243 var8 = var7.method_1029();
            double var9 = Math.toDegrees(Math.acos(class_3532.method_15350(var3.method_1026(var8), -1.0, 1.0)));
            if (var1 != this.bbjkewvgrilmpyhnbrh) {
               this.bbjkewvgrilmpyhnbrh = var1;
               this.blvnjahbflodsezhllz.bobwzwehhhdsnmvhjhg();
               this.bzbfaaexvrckxyrdudy.bobwzwehhhdsnmvhjhg();
               this.bxgujlhhzjxhlinpxjd = var9 > Math.max(this.brhrobubejwlukbahxo.bhjfvyxsgudcgswdbor(), 3.0)
                  ? System.nanoTime() + Math.round(this.bxffjbtltaaefkybepv.bowcxqfcmiqxuqqpbbc(this.bywxrzkzpoeotaybjva.nextDouble()) * 1000000.0)
                  : 0L;
            }

            if (System.nanoTime() < this.bxgujlhhzjxhlinpxjd) {
               this.blvnjahbflodsezhllz.bobwzwehhhdsnmvhjhg();
               this.bzbfaaexvrckxyrdudy.bobwzwehhhdsnmvhjhg();
            } else {
               double var11 = this.brhrobubejwlukbahxo.bhjfvyxsgudcgswdbor();
               double var13 = com.bulletclient.client.util.barmyywqevseuzkmjfd.barmyywqevseuzkmjfd(var9, var11);
               class_238 var15 = bkctflqpmnptkckehdv(var5);
               double var16 = (var15.field_1320 - var15.field_1323) * 0.2;
               double var18 = (var15.field_1325 - var15.field_1322) * 0.2;
               double var20 = (var15.field_1324 - var15.field_1321) * 0.2;
               class_238 var22 = new class_238(
                  var6.field_1352 - var16,
                  var6.field_1351 - var18,
                  var6.field_1350 - var20,
                  var6.field_1352 + var16,
                  var6.field_1351 + var18,
                  var6.field_1350 + var20
               );
               double var23 = this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()
                  ? this.bncrmdplrtlckzatdao.sourceYaw()
                  : this.bxlmatrogqhhngijwkl.field_1724.method_36454();
               double var25 = this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()
                  ? this.bncrmdplrtlckzatdao.sourcePitch()
                  : this.bxlmatrogqhhngijwkl.field_1724.method_36455();
               double var27 = com.bulletclient.client.util.bduerghvnfxovuowvek.benumylyzzmtucdkghr(var22, var2, var23, var25) >= 0.0
                  ? 0.0
                  : class_3532.method_15350(bkctflqpmnptkckehdv(var22, var2, var23, var25) / 1.0, 0.0, 1.0);
               var13 = Math.min(var13, var27);
               double var42 = Math.sqrt(var7.field_1352 * var7.field_1352 + var7.field_1350 * var7.field_1350);
               float var17 = (float)(Math.toDegrees(class_3532.method_15349(var7.field_1350, var7.field_1352)) - 90.0);
               float var43 = (float)(-Math.toDegrees(class_3532.method_15349(var7.field_1351, var42)));
               class_243 var19 = new class_243(
                  this.bxlmatrogqhhngijwkl.field_1724.method_23317() - this.bxlmatrogqhhngijwkl.field_1724.field_6014,
                  this.bxlmatrogqhhngijwkl.field_1724.method_23318() - this.bxlmatrogqhhngijwkl.field_1724.field_6036,
                  this.bxlmatrogqhhngijwkl.field_1724.method_23321() - this.bxlmatrogqhhngijwkl.field_1724.field_5969
               );
               class_243 var44 = var7.method_1019(this.bedesezgmlntnrpnxzb.method_1021(this.bzbodhijrdqtlwwpzkb())).method_1020(var19);
               double var21 = class_3532.method_15338(bvgzgwrclrwtmyyzdmz(var44) - bvgzgwrclrwtmyyzdmz(var7));
               var23 = bssjifcbliuubueddkh(var44) - bssjifcbliuubueddkh(var7);
               float var46 = this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()
                  ? this.bncrmdplrtlckzatdao.sourceYaw()
                  : this.bxlmatrogqhhngijwkl.field_1724.method_36454();
               float var26 = this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()
                  ? this.bncrmdplrtlckzatdao.sourcePitch()
                  : this.bxlmatrogqhhngijwkl.field_1724.method_36455();
               var27 = class_3532.method_15393(var17 - var46);
               double var29 = class_3532.method_15393(var43 - var26);
               double var31 = 1.0;
               if (!this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk() && this.boeuauohhjeacolfyus && this.bmgutpkraakwsqzcxsj.bhjfvyxsgudcgswdbor() > 0.0) {
                  double var33 = class_3532.method_15393(this.bxlmatrogqhhngijwkl.field_1724.method_36454() - this.bguobeyygejiogttmui);
                  double var35 = this.bxlmatrogqhhngijwkl.field_1724.method_36455() - this.blgeagmhxhyodpyqcta;
                  double var37 = Math.sqrt(var27 * var27 + var29 * var29);
                  if (var37 > 1.0E-4) {
                     double var39 = -(var33 * var27 + var35 * var29) / var37;
                     if (var39 > 0.0) {
                        var31 = 1.0 - Math.min(1.0, var39 / this.bmgutpkraakwsqzcxsj.bhjfvyxsgudcgswdbor());
                     }
                  }
               }

               double var48 = com.bulletclient.client.util.barmyywqevseuzkmjfd.boywqhgueiwfaisthrc(
                  (Double)this.bxlmatrogqhhngijwkl.field_1690.method_42495().method_41753()
               );
               double var49 = com.bulletclient.client.util.bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr(
                     var9,
                     this.bdxuzyibjehxnbqkisl.bhjfvyxsgudcgswdbor(),
                     this.bqjidcjsohhsntryazp.bhjfvyxsgudcgswdbor(),
                     this.bauztrcxgmcplyqvyan.bhjfvyxsgudcgswdbor()
                  )
                  * this.bruvgyejclatcmcaozi.bhjfvyxsgudcgswdbor()
                  / 100.0;
               this.blvnjahbflodsezhllz
                  .bkctflqpmnptkckehdv(
                     var27,
                     var29,
                     var21,
                     var23,
                     this.bstwkylmutxqxptyblp.bzasaihdbjxonxhsoky("Linear"),
                     this.bpjmldvjcwtagmxsjqe.bhjfvyxsgudcgswdbor(),
                     var13,
                     var31,
                     var49,
                     this.btqddujnqkxfbbxgdfm.bhjfvyxsgudcgswdbor(),
                     this.bqvwdpdisapdkpaqiyf.bhjfvyxsgudcgswdbor() / 100.0,
                     this.bsfghvzvbnzyeoliwta.bhjfvyxsgudcgswdbor() / 100.0
                  );
               double var50 = this.blvnjahbflodsezhllz.yaw();
               double var52 = this.blvnjahbflodsezhllz.pitch();
               this.bzbfaaexvrckxyrdudy
                  .benumylyzzmtucdkghr(
                     var50, var52, this.blvnjahbflodsezhllz.bxdnxwfscvgjepfnylv(), this.blvnjahbflodsezhllz.bpiholkhsnpjbdeklos(), var48, var49 * var31
                  );
               var50 = this.bzbfaaexvrckxyrdudy.yaw();
               var52 = this.bzbfaaexvrckxyrdudy.pitch();
               if (this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()) {
                  this.bncrmdplrtlckzatdao.benumylyzzmtucdkghr(var1, (float)(var46 + var50), class_3532.method_15363((float)(var26 + var52), -90.0F, 90.0F));
                  this.bocejapzrmlzkmfqyzn = false;
                  this.bzlqnganxudhbiknfbu.bobwzwehhhdsnmvhjhg();
                  this.bguobeyygejiogttmui = this.bxlmatrogqhhngijwkl.field_1724.method_36454();
                  this.blgeagmhxhyodpyqcta = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
                  this.boeuauohhjeacolfyus = true;
               } else if (var50 != 0.0 || var52 != 0.0) {
                  this.bqxfukxegieqlilrrzm = var50;
                  this.biamoxwlmgdpsuevgpy = var52;
                  this.biqetystbiwoqvzwqzi = var48;
                  this.bgzxtxglarkaevurudn = this.bxlmatrogqhhngijwkl.field_1724;
                  this.burxgnnbjxvqlsgnfix = this.bxlmatrogqhhngijwkl.field_1687;
                  this.bavhimnlfcrmflefsyc = var1;
                  this.bocejapzrmlzkmfqyzn = true;
               }
            }
         } else {
            this.bkjwpeiccpadcusjehg();
         }
      } else {
         this.bkjwpeiccpadcusjehg();
      }
   }

   public void boqgfhridzplzbsjfqj() {
      this.bmvnovwskwjaigvyxkh();
      if (this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()) {
         this.bocejapzrmlzkmfqyzn = false;
         this.bzlqnganxudhbiknfbu.bobwzwehhhdsnmvhjhg();
      } else {
         this.bzlqnganxudhbiknfbu.bobwzwehhhdsnmvhjhg();
         if (this.bxlmatrogqhhngijwkl.field_1724 == null) {
            this.bocejapzrmlzkmfqyzn = false;
            this.boeuauohhjeacolfyus = false;
         } else if (!this.bocejapzrmlzkmfqyzn) {
            this.bguobeyygejiogttmui = this.bxlmatrogqhhngijwkl.field_1724.method_36454();
            this.blgeagmhxhyodpyqcta = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
            this.boeuauohhjeacolfyus = true;
         } else if (!this.bzyjtemdtidxagleccs()) {
            this.bkjwpeiccpadcusjehg();
         } else {
            double var1 = com.bulletclient.client.util.barmyywqevseuzkmjfd.boywqhgueiwfaisthrc(
               (Double)this.bxlmatrogqhhngijwkl.field_1690.method_42495().method_41753()
            );
            if (Double.doubleToLongBits(var1) == Double.doubleToLongBits(this.biqetystbiwoqvzwqzi)
               && this.bzlqnganxudhbiknfbu.bjbuqboszjjecjhwvtr(this.bqxfukxegieqlilrrzm, this.biamoxwlmgdpsuevgpy, this.biqetystbiwoqvzwqzi)) {
               this.bguobeyygejiogttmui = this.bxlmatrogqhhngijwkl.field_1724.method_36454();
               this.blgeagmhxhyodpyqcta = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
               this.boeuauohhjeacolfyus = true;
               this.bocejapzrmlzkmfqyzn = false;
            } else {
               this.bkjwpeiccpadcusjehg();
            }
         }
      }
   }

   public void bndapuobjxdtbzsilbg() {
      this.bmvnovwskwjaigvyxkh();
      if (this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()) {
         this.bzlqnganxudhbiknfbu.bobwzwehhhdsnmvhjhg();
      } else if (this.bzlqnganxudhbiknfbu.bdrhgcnqhabkaxhaczf()) {
         if (!this.bzyjtemdtidxagleccs()) {
            this.bkjwpeiccpadcusjehg();
         } else {
            double var1 = com.bulletclient.client.util.barmyywqevseuzkmjfd.boywqhgueiwfaisthrc(
               (Double)this.bxlmatrogqhhngijwkl.field_1690.method_42495().method_41753()
            );
            if (!this.bzlqnganxudhbiknfbu.bpywisneejwqpwojmfi(var1)) {
               this.bkjwpeiccpadcusjehg();
            } else {
               if (this.bzlqnganxudhbiknfbu.bxxahpbipmllcftmlok(var1)) {
                  this.bsxubcxqdnuuobulofm(this.bzlqnganxudhbiknfbu.baduajfdrsvzooabwbm(), this.bzlqnganxudhbiknfbu.bwuudpiqjvylltcherl());
               }

               this.bzlqnganxudhbiknfbu.bobwzwehhhdsnmvhjhg();
            }
         }
      }
   }

   public void brdjbwlxalwzjhxlhzb() {
      this.bmvnovwskwjaigvyxkh();
      if (this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()) {
         this.bzlqnganxudhbiknfbu.bobwzwehhhdsnmvhjhg();
      } else if (this.bzlqnganxudhbiknfbu.bdrhgcnqhabkaxhaczf()) {
         if (!this.bzyjtemdtidxagleccs()) {
            this.bkjwpeiccpadcusjehg();
         } else {
            double var1 = com.bulletclient.client.util.barmyywqevseuzkmjfd.boywqhgueiwfaisthrc(
               (Double)this.bxlmatrogqhhngijwkl.field_1690.method_42495().method_41753()
            );
            if (!this.bzlqnganxudhbiknfbu.bpywisneejwqpwojmfi(var1)) {
               this.bkjwpeiccpadcusjehg();
            } else {
               if (this.bzlqnganxudhbiknfbu.bowcxqfcmiqxuqqpbbc(this.bxlmatrogqhhngijwkl.method_61966().method_60637(false), var1)) {
                  this.bsxubcxqdnuuobulofm(this.bzlqnganxudhbiknfbu.baduajfdrsvzooabwbm(), this.bzlqnganxudhbiknfbu.bwuudpiqjvylltcherl());
               }
            }
         }
      }
   }

   private void bsxubcxqdnuuobulofm(double var1, double var3) {
      this.bxlmatrogqhhngijwkl.field_1724.method_36456((float)(this.bxlmatrogqhhngijwkl.field_1724.method_36454() + var1));
      this.bxlmatrogqhhngijwkl.field_1724.field_5982 += (float)var1;
      float var5 = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
      float var6 = class_3532.method_15363(var5 + (float)var3, -90.0F, 90.0F);
      this.bxlmatrogqhhngijwkl.field_1724.method_36457(var6);
      this.bxlmatrogqhhngijwkl.field_1724.field_6004 += var6 - var5;
      this.bguobeyygejiogttmui += (float)var1;
      this.blgeagmhxhyodpyqcta += var6 - var5;
   }

   private static double bvgzgwrclrwtmyyzdmz(class_243 var0) {
      return Math.toDegrees(class_3532.method_15349(var0.field_1350, var0.field_1352)) - 90.0;
   }

   private static double bssjifcbliuubueddkh(class_243 var0) {
      return -Math.toDegrees(class_3532.method_15349(var0.field_1351, Math.sqrt(var0.field_1352 * var0.field_1352 + var0.field_1350 * var0.field_1350)));
   }

   private class_243 btewvctgzwuxdhjclwb(class_1297 var1) {
      class_243 var2 = bkhrarxwflnakigjrqi.boaaprbgylwfknkioeb(var1);
      int var3 = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
      class_634 var4 = this.bxlmatrogqhhngijwkl.method_1562();
      if (Double.isFinite(var2.field_1352) && Double.isFinite(var2.field_1351) && Double.isFinite(var2.field_1350)) {
         if (var1 != this.btmbhaajxbltcdrejal
            || this.bxlmatrogqhhngijwkl.field_1724 != this.bmrzstfvfgvekvovpzv
            || this.bxlmatrogqhhngijwkl.field_1687 != this.bjgfyeodakgtunxmqri
            || var4 != this.baybhtiurdyyuxsprqe
            || var3 < this.boysotszsoumjsaqsum
            || var3 - this.boysotszsoumjsaqsum > 2) {
            this.btmbhaajxbltcdrejal = var1;
            this.bmrzstfvfgvekvovpzv = this.bxlmatrogqhhngijwkl.field_1724;
            this.bjgfyeodakgtunxmqri = this.bxlmatrogqhhngijwkl.field_1687;
            this.baybhtiurdyyuxsprqe = var4;
            this.bemxolhdoavlujoqnor = var2;
            this.bedesezgmlntnrpnxzb = class_243.field_1353;
            this.boysotszsoumjsaqsum = var3;
            this.boqqytipqadefhkbuff.bkctflqpmnptkckehdv(var3, var2.field_1352, var2.field_1351, var2.field_1350);
            this.bjgagcbpqpwkczvfqel = var2;
            this.bxktqdskpgecpzhroju = 3;
         } else if (var3 != this.boysotszsoumjsaqsum) {
            int var5 = var3 - this.boysotszsoumjsaqsum;
            this.boqqytipqadefhkbuff.bfxqezogxjgsojjjzvw(var3, var2.field_1352, var2.field_1351, var2.field_1350);
            if (!var2.equals(this.bjgagcbpqpwkczvfqel)) {
               this.bjgagcbpqpwkczvfqel = var2;
               this.bxktqdskpgecpzhroju = 3;
            } else {
               this.bxktqdskpgecpzhroju = Math.max(1, this.bxktqdskpgecpzhroju - var5);
            }

            class_243 var6 = this.bemxolhdoavlujoqnor.method_1019(this.bedesezgmlntnrpnxzb.method_1021(var5));
            class_243 var7 = var2.method_1020(var6);
            if (var7.method_1027() > 9.0) {
               this.bemxolhdoavlujoqnor = var2;
               this.bedesezgmlntnrpnxzb = class_243.field_1353;
               this.boqqytipqadefhkbuff.benumylyzzmtucdkghr(var3, var2.field_1352, var2.field_1351, var2.field_1350);
            } else {
               this.bemxolhdoavlujoqnor = var6.method_1019(var7.method_1021(0.5));
               this.bedesezgmlntnrpnxzb = this.bedesezgmlntnrpnxzb.method_1019(var7.method_1021(0.2 / var5));
            }

            this.boysotszsoumjsaqsum = var3;
         }

         return this.bedesezgmlntnrpnxzb.method_1021(this.bmhfhlytwpgcauqysgh.bhjfvyxsgudcgswdbor() * this.bzbodhijrdqtlwwpzkb());
      } else {
         this.btmbhaajxbltcdrejal = null;
         this.bedesezgmlntnrpnxzb = class_243.field_1353;
         this.boqqytipqadefhkbuff.bkctflqpmnptkckehdv(var3, Double.NaN, 0.0, 0.0);
         return class_243.field_1353;
      }
   }

   private double bzbodhijrdqtlwwpzkb() {
      return !this.brdgjgafsckmrmkagvz.bmwcsftxhkayxvxszyk()
         ? 1.0
         : (this.bxlmatrogqhhngijwkl.field_1724 == null ? 0.0 : this.boqqytipqadefhkbuff.bnsscseeihlhsaogcxy(this.bxlmatrogqhhngijwkl.field_1724.field_6012));
   }

   public class_1297 bhmpyfuooydjwfpbpxb() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         class_243 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
         class_243 var2 = this.bnyexkkzvlqterlydpo();
         if (var2 == null) {
            return null;
         } else {
            double var3 = this.brootifdzxgbxawxwtp.bhjfvyxsgudcgswdbor();
            double var5 = this.bifixsexqsfbwafretj.bhjfvyxsgudcgswdbor() * 0.5;
            boolean var7 = this.bijeinmvhwhbazfiyph.bzasaihdbjxonxhsoky("Attackable First");
            int[] var8 = new int[]{24};
            class_1297 var9 = this.bvhjmiejdxwksjajail;
            boolean var10 = var7 && var9 != null && this.bzkstwxwvmfnbzwwxya(var9) && this.bkctflqpmnptkckehdv(var9, var1, var2, var8);
            class_1297 var11 = null;
            boolean var12 = false;
            double var13 = Double.MAX_VALUE;
            double var15 = Double.MAX_VALUE;

            for (class_1297 var18 : this.bxlmatrogqhhngijwkl.field_1687.method_18112()) {
               if (this.bzkstwxwvmfnbzwwxya(var18)) {
                  class_238 var19 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var18);
                  double var20 = Math.max(var19.field_1323, Math.min(var1.field_1352, var19.field_1320));
                  double var22 = Math.max(var19.field_1322, Math.min(var1.field_1351, var19.field_1325));
                  double var24 = Math.max(var19.field_1321, Math.min(var1.field_1350, var19.field_1324));
                  class_243 var26 = new class_243(var20, var22, var24);
                  double var27 = var1.method_1022(var26);
                  if (!(var27 > var3)) {
                     class_243 var29 = var26.method_1020(var1).method_1029();
                     double var30 = Math.toDegrees(Math.acos(class_3532.method_15350(var2.method_1026(var29), -1.0, 1.0)));
                     if (!(var30 > var5) && this.bkctflqpmnptkckehdv(var18, this.bhchzcpptyvoksmewkr(var18), var1, var2)) {
                        double var32 = var27 + var30 * 0.02;
                        boolean var34 = var7 && (var18 == var9 ? var10 : this.bkctflqpmnptkckehdv(var18, var1, var2, var8));
                        if (var18 == this.bvhjmiejdxwksjajail) {
                           var15 = var32;
                        }

                        if (com.bulletclient.client.util.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(var7, var34, var32, var11 != null, var12, var13)) {
                           var13 = var32;
                           var11 = var18;
                           var12 = var34;
                        }
                     }
                  }
               }
            }

            if (var15 < Double.MAX_VALUE && com.bulletclient.client.util.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(var7, var10, var15, var12, var13, 0.75)) {
               return this.bvhjmiejdxwksjajail;
            } else {
               this.bvhjmiejdxwksjajail = var11;
               return var11;
            }
         }
      } else {
         return null;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_1297 var1, class_243 var2, class_243 var3, int[] var4) {
      if (var4[0] <= 0 || this.bxlmatrogqhhngijwkl.field_1724 == null || this.bxlmatrogqhhngijwkl.field_1687 == null) {
         return false;
      } else if (bcelrbgusqneyedjyxk.bghnyqmsipbfbcztnyh(this.bxlmatrogqhhngijwkl.field_1724.method_6047())) {
         var4[0]--;
         return bcelrbgusqneyedjyxk.bgwhwihbukxgcmfkmlw(var1x -> var1x == var1) != null;
      } else {
         class_238 var5 = this.bhchzcpptyvoksmewkr(var1);
         if (!this.bgovmttwaplwjkmpige.bzasaihdbjxonxhsoky("Best")) {
            return this.benumylyzzmtucdkghr(var1, var2, this.bkctflqpmnptkckehdv(var5, var2, var3), var4);
         } else {
            class_238 var6 = bkctflqpmnptkckehdv(var5);
            if (var1 == this.bzacldyxbaxxkkcnuli
               && this.bkvrzmufmycmqvemhjl != null
               && this.benumylyzzmtucdkghr(var1, var2, benumylyzzmtucdkghr(var6, this.bkvrzmufmycmqvemhjl), var4)) {
               return true;
            } else {
               for (class_243 var10 : bgjhoigqladbdbpwxzc) {
                  if (var4[0] <= 0) {
                     break;
                  }

                  if (this.benumylyzzmtucdkghr(var1, var2, benumylyzzmtucdkghr(var6, var10), var4)) {
                     return true;
                  }
               }

               return false;
            }
         }
      }
   }

   private boolean benumylyzzmtucdkghr(class_1297 var1, class_243 var2, class_243 var3, int[] var4) {
      if (var4[0] > 0 && var3 != null) {
         var4[0]--;
         class_243 var5 = var3.method_1020(var2);
         double var6 = var5.method_1027();
         if (Double.isFinite(var6) && !(var6 < 1.0E-12)) {
            class_12392 var8 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047());
            double var9 = Math.min(6.0, var8.method_76739(this.bxlmatrogqhhngijwkl.field_1724));
            if (Double.isFinite(var9) && !(var9 <= 0.0)) {
               class_243 var11 = var5.method_1021(var9 / Math.sqrt(var6));
               class_3966 var12 = class_1675.method_18075(
                  this.bxlmatrogqhhngijwkl.field_1724,
                  var2,
                  var2.method_1019(var11),
                  this.bxlmatrogqhhngijwkl.field_1724.method_5829().method_18804(var11).method_1014(1.0),
                  var0 -> !var0.method_7325() && var0.method_5863(),
                  var9 * var9
               );
               return var12 != null
                  && var12.method_17782() == var1
                  && var8.method_76736(this.bxlmatrogqhhngijwkl.field_1724, var12.method_17784())
                  && this.benumylyzzmtucdkghr(var2, var12.method_17784());
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean benumylyzzmtucdkghr(class_243 var1, class_243 var2) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && var2 != null
         ? this.bxlmatrogqhhngijwkl
               .field_1687
               .method_17742(new class_3959(var1, var2, class_3960.field_17558, class_242.field_1348, this.bxlmatrogqhhngijwkl.field_1724))
               .method_17783()
            == class_240.field_1333
         : false;
   }

   private boolean bkctflqpmnptkckehdv(class_1297 var1, class_238 var2, class_243 var3, class_243 var4) {
      if (!this.bgovmttwaplwjkmpige.bzasaihdbjxonxhsoky("Best")) {
         return this.benumylyzzmtucdkghr(var3, this.bkctflqpmnptkckehdv(var2, var3, var4));
      } else {
         class_238 var5 = bkctflqpmnptkckehdv(var2);
         if (var1 == this.bzacldyxbaxxkkcnuli
            && this.bkvrzmufmycmqvemhjl != null
            && this.benumylyzzmtucdkghr(var3, benumylyzzmtucdkghr(var5, this.bkvrzmufmycmqvemhjl))) {
            return true;
         } else {
            for (class_243 var9 : bgjhoigqladbdbpwxzc) {
               if (this.benumylyzzmtucdkghr(var3, benumylyzzmtucdkghr(var5, var9))) {
                  return true;
               }
            }

            for (double var12 = 0.1; var12 < 1.0; var12 += 0.4) {
               for (double var13 = 0.1; var13 < 1.0; var13 += 0.25) {
                  for (double var10 = 0.1; var10 < 1.0; var10 += 0.4) {
                     if (this.benumylyzzmtucdkghr(var3, benumylyzzmtucdkghr(var5, new class_243(var12, var13, var10)))) {
                        return true;
                     }
                  }
               }
            }

            return false;
         }
      }
   }

   private boolean bzyjtemdtidxagleccs() {
      return this.bsnageuikzjzbqhvrxe()
         && this.bawmntxpdmsogmqpveh != null
         && this.bzkstwxwvmfnbzwwxya(this.bawmntxpdmsogmqpveh)
         && this.bgzxtxglarkaevurudn == this.bxlmatrogqhhngijwkl.field_1724
         && this.burxgnnbjxvqlsgnfix == this.bxlmatrogqhhngijwkl.field_1687
         && this.bavhimnlfcrmflefsyc == this.bawmntxpdmsogmqpveh
         && this.bnungskndhxbughpxnk != null
         && this.bawmntxpdmsogmqpveh.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && (!this.bktvmhjwefzrfcburfa.bmwcsftxhkayxvxszyk() || this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434())
         && this.bdyoawrbljahdmcyqqi(this.bawmntxpdmsogmqpveh)
         && this.benumylyzzmtucdkghr(
            this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F), this.bawmntxpdmsogmqpveh.method_73189().method_1019(this.bnungskndhxbughpxnk)
         );
   }

   private boolean bhbjolscmezkcbijqqb() {
      if (bixdjmcqmjqfaeqceiz.owned()) {
         return false;
      } else {
         com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi var1 = com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi.btscrllywmtuiyionwn();
         com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var2 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
         return this.blnkycjhotsdbmeggss()
            && this.bxlmatrogqhhngijwkl.field_1724 != null
            && this.bxlmatrogqhhngijwkl.field_1687 != null
            && this.bxlmatrogqhhngijwkl.field_1755 == null
            && this.bxlmatrogqhhngijwkl.method_1569()
            && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
            && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
            && (!this.bryawayojkuxznpibuf.bmwcsftxhkayxvxszyk() || !this.bxlmatrogqhhngijwkl.field_1724.method_6115())
            && (var1 == null || !var1.bzczwtgioeqvyxrgpkr())
            && (var2 == null || !var2.blnkycjhotsdbmeggss())
            && (!this.bktvmhjwefzrfcburfa.bmwcsftxhkayxvxszyk() || this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434());
      }
   }

   private boolean bsnageuikzjzbqhvrxe() {
      if (!this.bhbjolscmezkcbijqqb()) {
         return false;
      } else if (!this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()) {
         return !bdouxrpiozhfqfxdiem.bvvjsfohvxmiundfxqx(this);
      } else {
         btaomodwytqnozbssan var1 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
         return bmwraxgyuiwnbsjnghv.bkctflqpmnptkckehdv(
            bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr(), var1 != null, var1 == this, var1 == null ? 0 : var1.bpgdohrmawfvejvhjpy(), this.bpgdohrmawfvejvhjpy()
         );
      }
   }

   private void bmvnovwskwjaigvyxkh() {
      if (this.bxryywwofbdhwcudvqo != this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()) {
         this.bkjwpeiccpadcusjehg();
         this.bxryywwofbdhwcudvqo = this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk();
      }
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()
         && this.bhbjolscmezkcbijqqb()
         && this.bncrmdplrtlckzatdao.active()
         && this.bncrmdplrtlckzatdao.target() == this.bpwezglgfflukthyley
         && this.bzkstwxwvmfnbzwwxya(this.bncrmdplrtlckzatdao.target())
         && this.bdyoawrbljahdmcyqqi(this.bncrmdplrtlckzatdao.target());
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bncrmdplrtlckzatdao.yaw();
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.bncrmdplrtlckzatdao.pitch();
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 2;
   }

   public boolean bmvlfcyjcrtiihjzwwk() {
      return this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk() && this.bhbjolscmezkcbijqqb();
   }

   public class_1297 beloaqdwitadtrfxjvw() {
      return this.bfnsuzvcsbyccduijpu() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this ? this.bncrmdplrtlckzatdao.target() : null;
   }

   public boolean brtrqdjaojhkiehriqq(float var1, float var2) {
      if (this.blnkycjhotsdbmeggss()
         && this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var3 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
         return bscesnbzsvqjaftmpal.bhchzcpptyvoksmewkr(var3.yaw(), var3.pitch(), var1, var2, this.bifixsexqsfbwafretj.bhjfvyxsgudcgswdbor());
      } else {
         return false;
      }
   }

   private class_243 bnyexkkzvlqterlydpo() {
      if (!this.bgriogwbjuwkqlxotzl.bmwcsftxhkayxvxszyk()) {
         return this.bxlmatrogqhhngijwkl.field_1724.method_5720();
      } else {
         beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var1 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
         return Float.isFinite(var1.yaw()) && Float.isFinite(var1.pitch()) ? class_243.method_1030(var1.pitch(), var1.yaw()) : null;
      }
   }

   private boolean bdyoawrbljahdmcyqqi(class_1297 var1) {
      class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
      class_238 var3 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var1);
      class_243 var4 = new class_243(
         class_3532.method_15350(var2.field_1352, var3.field_1323, var3.field_1320),
         class_3532.method_15350(var2.field_1351, var3.field_1322, var3.field_1325),
         class_3532.method_15350(var2.field_1350, var3.field_1321, var3.field_1324)
      );
      class_243 var5 = var4.method_1020(var2);
      if (var5.method_1027() > this.brootifdzxgbxawxwtp.bhjfvyxsgudcgswdbor() * this.brootifdzxgbxawxwtp.bhjfvyxsgudcgswdbor()) {
         return false;
      } else {
         class_243 var6 = this.bnyexkkzvlqterlydpo();
         if (var6 == null) {
            return false;
         } else if (var5.method_1027() < 1.0E-12) {
            return true;
         } else {
            double var7 = Math.toDegrees(Math.acos(class_3532.method_15350(var6.method_1026(var5.method_1029()), -1.0, 1.0)));
            return var7 <= this.bifixsexqsfbwafretj.bhjfvyxsgudcgswdbor() * 0.5;
         }
      }
   }

   private void bkjwpeiccpadcusjehg() {
      this.bncrmdplrtlckzatdao.bupjcdexpmkvgzzrtxp();
      this.bvhjmiejdxwksjajail = null;
      this.bbjkewvgrilmpyhnbrh = null;
      this.bpwezglgfflukthyley = null;
      this.bzacldyxbaxxkkcnuli = null;
      this.bkvrzmufmycmqvemhjl = null;
      this.bawmntxpdmsogmqpveh = null;
      this.bnungskndhxbughpxnk = null;
      this.bocejapzrmlzkmfqyzn = false;
      this.bqxfukxegieqlilrrzm = this.biamoxwlmgdpsuevgpy = this.biqetystbiwoqvzwqzi = 0.0;
      this.bgzxtxglarkaevurudn = this.burxgnnbjxvqlsgnfix = null;
      this.bavhimnlfcrmflefsyc = null;
      this.bzlqnganxudhbiknfbu.bobwzwehhhdsnmvhjhg();
      this.boeuauohhjeacolfyus = false;
      this.blvnjahbflodsezhllz.bobwzwehhhdsnmvhjhg();
      this.bzbfaaexvrckxyrdudy.bobwzwehhhdsnmvhjhg();
      this.bxgujlhhzjxhlinpxjd = 0L;
      this.btmbhaajxbltcdrejal = null;
   }

   private class_243 bkctflqpmnptkckehdv(class_238 var1, class_243 var2, class_243 var3) {
      class_238 var4 = bkctflqpmnptkckehdv(var1);
      return this.bgovmttwaplwjkmpige.bzasaihdbjxonxhsoky("Best")
         ? benumylyzzmtucdkghr(var4, this.bkvrzmufmycmqvemhjl != null ? this.bkvrzmufmycmqvemhjl : botxgrqcogytllcvcrl)
         : this.benumylyzzmtucdkghr(bkctflqpmnptkckehdv(var4, this.bgovmttwaplwjkmpige.bftnhtyrririhlmzfns()), var2, var3);
   }

   private static class_238 bkctflqpmnptkckehdv(class_238 var0) {
      double var1 = Math.min(0.08, (var0.field_1320 - var0.field_1323) * 0.25);
      double var3 = Math.min(0.12, (var0.field_1325 - var0.field_1322) * 0.25);
      double var5 = Math.min(0.08, (var0.field_1324 - var0.field_1321) * 0.25);
      return new class_238(
         var0.field_1323 + var1, var0.field_1322 + var3, var0.field_1321 + var5, var0.field_1320 - var1, var0.field_1325 - var3, var0.field_1324 - var5
      );
   }

   private static class_238 bkctflqpmnptkckehdv(class_238 var0, String var1) {
      double var2 = var0.field_1325 - var0.field_1322;

      return switch (var1) {
         case "Head" -> new class_238(var0.field_1323, var0.field_1325 - var2 * 0.22, var0.field_1321, var0.field_1320, var0.field_1325, var0.field_1324);
         case "Body" -> new class_238(
            var0.field_1323, var0.field_1322 + var2 * 0.35, var0.field_1321, var0.field_1320, var0.field_1325 - var2 * 0.22, var0.field_1324
         );
         case "Feet" -> new class_238(var0.field_1323, var0.field_1322, var0.field_1321, var0.field_1320, var0.field_1322 + var2 * 0.25, var0.field_1324);
         default -> var0;
      };
   }

   private class_243 benumylyzzmtucdkghr(class_238 var1, class_243 var2, class_243 var3) {
      double var4 = (var1.field_1323 + var1.field_1320) * 0.5;
      double var6 = (var1.field_1322 + var1.field_1325) * 0.5;
      double var8 = (var1.field_1321 + var1.field_1324) * 0.5;
      double var10 = this.bocuyzlnofbdrsocvzb.bhjfvyxsgudcgswdbor() / 100.0;
      double var12 = (var1.field_1320 - var1.field_1323) * 0.5 * var10;
      double var14 = (var1.field_1325 - var1.field_1322) * 0.5 * var10;
      double var16 = (var1.field_1324 - var1.field_1321) * 0.5 * var10;
      class_243 var18 = var2.method_1019(var3.method_1021(Math.max(0.1, var2.method_1022(new class_243(var4, var6, var8)))));
      return new class_243(
         class_3532.method_15350(var18.field_1352, var4 - var12, var4 + var12),
         class_3532.method_15350(var18.field_1351, var6 - var14, var6 + var14),
         class_3532.method_15350(var18.field_1350, var8 - var16, var8 + var16)
      );
   }

   private static class_243 benumylyzzmtucdkghr(class_238 var0, class_243 var1) {
      return new class_243(
         var0.field_1323 + (var0.field_1320 - var0.field_1323) * var1.field_1352,
         var0.field_1322 + (var0.field_1325 - var0.field_1322) * var1.field_1351,
         var0.field_1321 + (var0.field_1324 - var0.field_1321) * var1.field_1350
      );
   }

   private class_243 bkctflqpmnptkckehdv(class_1297 var1, class_238 var2, class_238 var3, class_243 var4) {
      if (var1 != this.bzacldyxbaxxkkcnuli) {
         this.bzacldyxbaxxkkcnuli = var1;
         this.bkvrzmufmycmqvemhjl = null;
      }

      class_238 var5 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var1);
      class_238[] var6 = new class_238[]{var3, var5};
      double var7 = com.bulletclient.client.util.barmyywqevseuzkmjfd.boywqhgueiwfaisthrc(
         (Double)this.bxlmatrogqhhngijwkl.field_1690.method_42495().method_41753()
      );
      class_243 var9 = botxgrqcogytllcvcrl;
      String var10 = "Nearest";
      double var11 = Double.NEGATIVE_INFINITY;
      if (this.bkvrzmufmycmqvemhjl != null) {
         var9 = this.bkvrzmufmycmqvemhjl;
         var10 = this.bmhcgdnlkwocshjednp;
         double var13 = this.bkctflqpmnptkckehdv(benumylyzzmtucdkghr(var2, this.bkvrzmufmycmqvemhjl), var4, var6, var7);
         if (var13 >= 1.0) {
            return benumylyzzmtucdkghr(var2, this.bkvrzmufmycmqvemhjl);
         }

         var11 = var13 + 2.0;
      }

      for (int var22 = 0; var22 < bgjhoigqladbdbpwxzc.length; var22++) {
         double var14 = this.bkctflqpmnptkckehdv(benumylyzzmtucdkghr(var2, bgjhoigqladbdbpwxzc[var22]), var4, var6, var7);
         if (var14 > var11) {
            var11 = var14;
            var9 = bgjhoigqladbdbpwxzc[var22];
            var10 = bxktfcvzatnapwmxtet[var22];
         }
      }

      if (var11 < 0.0) {
         for (double var23 = 0.1; var23 < 1.0; var23 += 0.4) {
            for (double var15 = 0.1; var15 < 1.0; var15 += 0.25) {
               for (double var17 = 0.1; var17 < 1.0; var17 += 0.4) {
                  class_243 var19 = new class_243(var23, var15, var17);
                  double var20 = this.bkctflqpmnptkckehdv(benumylyzzmtucdkghr(var2, var19), var4, var6, var7);
                  if (var20 > var11) {
                     var11 = var20;
                     var9 = var19;
                     var10 = "Nearest";
                  }
               }
            }
         }
      }

      if (!Double.isFinite(var11)) {
         this.bkvrzmufmycmqvemhjl = null;
         return null;
      } else {
         this.bkvrzmufmycmqvemhjl = var9;
         this.bmhcgdnlkwocshjednp = var10;
         return benumylyzzmtucdkghr(var2, var9);
      }
   }

   private double bkctflqpmnptkckehdv(class_243 var1, class_243 var2, class_238[] var3, double var4) {
      if (!this.benumylyzzmtucdkghr(var2, var1)) {
         return Double.NEGATIVE_INFINITY;
      } else {
         class_243 var6 = var1.method_1020(var2);
         double var7 = bvgzgwrclrwtmyyzdmz(var6);
         double var9 = bssjifcbliuubueddkh(var6);
         if (var4 > 0.0) {
            double var11 = this.bxlmatrogqhhngijwkl.field_1724.method_36454();
            double var13 = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
            var7 = var11 + Math.round(class_3532.method_15338(var7 - var11) / var4) * var4;
            var9 = var13 + Math.round((var9 - var13) / var4) * var4;
         }

         var9 = class_3532.method_15350(var9, -90.0, 90.0);
         double var18 = 25.0;
         var18 = Math.min(var18, bkctflqpmnptkckehdv(var3[0], var2, var7, var9, var18));
         double var20 = com.bulletclient.client.util.bduerghvnfxovuowvek.benumylyzzmtucdkghr(var3[1], var2, var7, var9);
         if (var20 < 0.0) {
            var20 = var2.method_1022(var1);
         }

         if (var20 > 3.0) {
            var18 -= 100.0;
         }

         if (var20 > 0.0 && this.bxlmatrogqhhngijwkl.field_1687 != null) {
            class_243 var15 = var2.method_1019(class_243.method_1030((float)var9, (float)var7).method_1021(var20));
            class_3965 var16 = this.bxlmatrogqhhngijwkl
               .field_1687
               .method_17742(new class_3959(var2, var15, class_3960.field_17558, class_242.field_1348, this.bxlmatrogqhhngijwkl.field_1724));
            if (var16.method_17783() != class_240.field_1333) {
               return Double.NEGATIVE_INFINITY;
            }
         }

         return var18;
      }
   }

   private static double bkctflqpmnptkckehdv(class_238 var0, class_243 var1, double var2, double var4, double var6) {
      if (com.bulletclient.client.util.bduerghvnfxovuowvek.benumylyzzmtucdkghr(var0, var1, var2, var4) < 0.0) {
         return -bkctflqpmnptkckehdv(var0, var1, var2, var4);
      } else if (var6 <= 0.0) {
         return var6;
      } else {
         double var8 = Math.max(0.05, Math.cos(Math.toRadians(var4)));
         double var10 = var6;

         for (int var12 = 0; var12 < 4; var12++) {
            boolean var13 = var12 < 2;
            double var14 = var12 % 2 == 0 ? 1.0 : -1.0;
            double var16 = var13 ? var8 : 1.0;
            double var18 = var10 / var16;
            if (!bkctflqpmnptkckehdv(var0, var1, var2, var4, var13, var14 * var18)) {
               double var20 = 0.0;

               for (int var22 = 0; var22 < 8; var22++) {
                  double var23 = (var20 + var18) * 0.5;
                  if (bkctflqpmnptkckehdv(var0, var1, var2, var4, var13, var14 * var23)) {
                     var20 = var23;
                  } else {
                     var18 = var23;
                  }
               }

               var10 = Math.min(var10, var18 * var16);
            }
         }

         return var10;
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_238 var0, class_243 var1, double var2, double var4, boolean var6, double var7) {
      double var9 = var6 ? var2 + var7 : var2;
      double var11 = var6 ? var4 : class_3532.method_15350(var4 + var7, -90.0, 90.0);
      return com.bulletclient.client.util.bduerghvnfxovuowvek.benumylyzzmtucdkghr(var0, var1, var9, var11) >= 0.0;
   }

   private static double bkctflqpmnptkckehdv(class_238 var0, class_243 var1, double var2, double var4) {
      class_243 var6 = class_243.method_1030((float)var4, (float)var2);
      class_243 var7 = var1.method_1019(var6.method_1021(Math.max(0.1, var6.method_1026(var0.method_1005().method_1020(var1)))));
      class_243 var8 = new class_243(
         class_3532.method_15350(var7.field_1352, var0.field_1323, var0.field_1320),
         class_3532.method_15350(var7.field_1351, var0.field_1322, var0.field_1325),
         class_3532.method_15350(var7.field_1350, var0.field_1321, var0.field_1324)
      );
      class_243 var9 = var8.method_1020(var1);
      return var9.method_1027() < 1.0E-8 ? 0.0 : Math.toDegrees(Math.acos(class_3532.method_15350(var6.method_1026(var9.method_1029()), -1.0, 1.0)));
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bvtudsbdkyjctllxcpz.bmwcsftxhkayxvxszyk() || this.bjwiiolnicrdwwyuetv.bmwcsftxhkayxvxszyk()) {
         if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
            if (!this.bktvmhjwefzrfcburfa.bmwcsftxhkayxvxszyk() || this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()) {
               class_1297 var2 = this.bvhjmiejdxwksjajail;
               class_1297 var3 = this.bhmpyfuooydjwfpbpxb();
               this.bvhjmiejdxwksjajail = var2;
               if (var3 != null) {
                  class_243 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
                  class_243 var5 = this.bxlmatrogqhhngijwkl.field_1724.method_5720();
                  class_238 var6 = this.bhchzcpptyvoksmewkr(var3);
                  class_243 var7 = this.bkctflqpmnptkckehdv(var6, var4, var5);
                  class_238 var8 = bkctflqpmnptkckehdv(
                     bkctflqpmnptkckehdv(var6),
                     this.bgovmttwaplwjkmpige.bzasaihdbjxonxhsoky("Best") ? this.bmhcgdnlkwocshjednp : this.bgovmttwaplwjkmpige.bftnhtyrririhlmzfns()
                  );
                  class_4587 var9 = var1.matrices();
                  class_4597 var10 = var1.consumers();
                  bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(true);
                  if (this.bvtudsbdkyjctllxcpz.bmwcsftxhkayxvxszyk()) {
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var9, var10, var6, 1627389951, 1.0F);
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var9, var10, var8, -46518, 2.0F);
                  }

                  if (this.bjwiiolnicrdwwyuetv.bmwcsftxhkayxvxszyk()) {
                     class_243 var11 = var4.method_1019(var5.method_1021(0.3));
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var9, var10, List.of(var11, var7), -46518, 1.5F);
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                        var9, var10, new class_238(var7.method_1023(0.05, 0.05, 0.05), var7.method_1031(0.05, 0.05, 0.05)), -1, 1.5F
                     );
                  }

                  bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(false);
               }
            }
         }
      }
   }

   private boolean bzkstwxwvmfnbzwwxya(class_1297 var1) {
      if (var1 == null || var1 == this.bxlmatrogqhhngijwkl.field_1724) {
         return false;
      } else if (!var1.method_5805() || var1.method_7325()) {
         return false;
      } else if (btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1)) {
         return false;
      } else {
         return var1 instanceof class_1657 ? this.blpbsrrknvcgmfybytu.bmwcsftxhkayxvxszyk() : var1 instanceof class_1588;
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bkjwpeiccpadcusjehg();
      com.bulletclient.client.util.bduerghvnfxovuowvek.bobwzwehhhdsnmvhjhg();
   }
}
