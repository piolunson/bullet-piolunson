package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import com.bulletclient.client.util.bofhgapduicxdmdbfro;
import com.bulletclient.client.util.brswtwdswihnxfbljbn;
import com.bulletclient.client.util.bshxgnxuijttnwgyqct;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bvdpwmeksstpuskuqac extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements bwyxqucrouvbvtureoc {
   private static bvdpwmeksstpuskuqac bccyzteypvmdztcypwl;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwpyfhpjfzkljhxlded = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 8.0, 3.0, 12.0, false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjmxrqdvyzklcutmdbg = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Drop", 4.0, 1.0, 6.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfqbouelbohjklsqhjx = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wait Ticks", 20.0, 2.0, 40.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjquwkevzyqtwxhutqx = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Auto Swap", true)
   );
   private final bshxgnxuijttnwgyqct bwxzywwykuiiqhxjxvs = new bshxgnxuijttnwgyqct();
   private final bofhgapduicxdmdbfro btbulivlcthwnrfbooq = new bofhgapduicxdmdbfro();
   private final bwggljqxrjtwdzgzmrt bzvmuhjxvcfnlelhiyx = new bwggljqxrjtwdzgzmrt();
   private class_746 bqiqwgcwfiqfcqiznbm;
   private class_638 bsgjhcgcrotdlheiueq;
   private static final int bbgibvuyhvzwujkxpsc = 32;
   private List<brswtwdswihnxfbljbn.bkctflqpmnptkckehdv> bmohynuqbgulvzoqwdi = List.of();
   private int blgltqbwetrxgchqtev;
   private bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv bsbrthwrukrxzgybucy = bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.IDLE;
   private brswtwdswihnxfbljbn.bvvjsfohvxmiundfxqx bmkmrzretqiqknqqxrv;
   private class_1268 bjkmpkumihhcmjvyqmd;
   private class_1799 bolbrxnhqeecbvbbrnh = class_1799.field_8037;
   private int bhyjbvmdbusyktsroac = -1;
   private int bzatmtgbbgwglpohznt = -1;
   private int bgumosfudmkbzachrvx;
   private float bminlslusnmyfwkgmyk;
   private float bviurfmbtqwmmbqixyp;
   private boolean blinkfsiqasmzxsynbj;
   private boolean bwyxgjsaxqnbxqpvdfp;
   private int bacbjxvwrfwnwjuceyl = -1;
   private String bnfiksxhvqhbkefhdec = "Assign a bind, then press once after opening a gap";

   private bvdpwmeksstpuskuqac() {
      super(
         "PearlDive",
         "Press a bind once to pearl into the lowest reachable nearby hole",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.UNAUDITED
      );
      throw new UnsupportedOperationException("PearlDive was removed");
   }

   public static bvdpwmeksstpuskuqac bkghfjhcdskpypfcsdr() {
      return bccyzteypvmdztcypwl;
   }

   public void bbjgobfpasslrdnzxnz(int var1) {
      if (var1 != -1 && this.bzasaihdbjxonxhsoky(var1)) {
         if (this.bacbjxvwrfwnwjuceyl != this.bfyoefwtzwryvbrwncu()) {
            this.bacbjxvwrfwnwjuceyl = this.bfyoefwtzwryvbrwncu();
            this.btbulivlcthwnrfbooq.bobwzwehhhdsnmvhjhg(false, false);
            if (this.bxinoqzkznlxrsfwpll()) {
               this.bimobfjadcpavqmkrgb("Bind changed; starting the new physical press");
            }
         }

         boolean var2 = this.bxlmatrogqhhngijwkl.field_1724 != null
            && this.bxlmatrogqhhngijwkl.field_1687 != null
            && this.bxlmatrogqhhngijwkl.field_1755 == null
            && this.bxlmatrogqhhngijwkl.method_1569()
            && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc();
         this.btbulivlcthwnrfbooq
            .bkctflqpmnptkckehdv(
               var2,
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.field_6012
            );
      }
   }

   @Override
   public boolean bskzrjfcvtzugwlbewp() {
      return true;
   }

   @Override
   public void benumylyzzmtucdkghr(boolean var1, boolean var2, boolean var3) {
      this.bkctflqpmnptkckehdv(var1 && var3, var2);
   }

   @Override
   public void bkctflqpmnptkckehdv(boolean var1, boolean var2) {
      if (this.bfyoefwtzwryvbrwncu() != this.bacbjxvwrfwnwjuceyl) {
         this.bacbjxvwrfwnwjuceyl = this.bfyoefwtzwryvbrwncu();
         this.btbulivlcthwnrfbooq.bobwzwehhhdsnmvhjhg(false, var2);
         if (this.bxinoqzkznlxrsfwpll()) {
            this.bimobfjadcpavqmkrgb("Bind changed; release it, then press again");
         }
      } else {
         boolean var3 = this.btbulivlcthwnrfbooq.bobwzwehhhdsnmvhjhg(var1, var2);
         if (!var1) {
            if (this.bxinoqzkznlxrsfwpll()) {
               this.bimobfjadcpavqmkrgb("Input unavailable; release the bind, then press again");
            }
         } else if (var3 || this.btbulivlcthwnrfbooq.bgfuvweeblrbtunjsnu()) {
            this.setEnabled(true);
         }
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bqiqwgcwfiqfcqiznbm = this.bxlmatrogqhhngijwkl.field_1724;
      this.bsgjhcgcrotdlheiueq = this.bxlmatrogqhhngijwkl.field_1687;
      this.bsbrthwrukrxzgybucy = bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.IDLE;
      this.bmohynuqbgulvzoqwdi = List.of();
      this.blgltqbwetrxgchqtev = 0;
      this.bmkmrzretqiqknqqxrv = null;
      this.bjkmpkumihhcmjvyqmd = null;
      this.bolbrxnhqeecbvbbrnh = class_1799.field_8037;
      this.bwxzywwykuiiqhxjxvs.bupjcdexpmkvgzzrtxp();
      this.bhyjbvmdbusyktsroac = this.bqiqwgcwfiqfcqiznbm == null ? -1 : this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532();
      this.blinkfsiqasmzxsynbj = false;
      this.bwyxgjsaxqnbxqpvdfp = false;
      if (!this.btbulivlcthwnrfbooq.bgfuvweeblrbtunjsnu()) {
         this.bimobfjadcpavqmkrgb("Assign a bind, close the menu, then press once to queue a pearl");
      } else {
         String var1 = this.bnnnoytwcnmxymkltxr();
         if (var1 != null) {
            this.bimobfjadcpavqmkrgb(var1);
         } else if (!this.btbulivlcthwnrfbooq
            .bkctflqpmnptkckehdv(
               this.bqiqwgcwfiqfcqiznbm,
               this.bsgjhcgcrotdlheiueq,
               this,
               this.bqiqwgcwfiqfcqiznbm.field_6012,
               (int)this.bfqbouelbohjklsqhjx.bhjfvyxsgudcgswdbor()
            )) {
            this.bimobfjadcpavqmkrgb("Use the assigned physical bind");
         } else if (this.brjzlzonhpxtuemfsma() == -2) {
            this.bimobfjadcpavqmkrgb("No ready pearl in hand or hotbar");
         } else {
            this.bmohynuqbgulvzoqwdi = this.bobwzwehhhdsnmvhjhg(this.bqiqwgcwfiqfcqiznbm.method_73189());
            if (this.bmohynuqbgulvzoqwdi.isEmpty()) {
               this.bimobfjadcpavqmkrgb("No supported lower hole inside Range and Max Drop");
            } else {
               this.bsbrthwrukrxzgybucy = bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.WAIT;
               this.bnfiksxhvqhbkefhdec = "Searching the lowest reachable hole: " + this.bmohynuqbgulvzoqwdi.size() + " supported candidates";
               this.bqxnpeqcjtzsnnivdcq(this.bnfiksxhvqhbkefhdec);
            }
         }
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      int var1 = this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
      int var2 = this.bwxzywwykuiiqhxjxvs.btewvctgzwuxdhjclwb(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1);
      if (this.sameContext() && var2 >= 0) {
         this.bqiqwgcwfiqfcqiznbm.method_31548().method_61496(var2);
      }

      this.btbulivlcthwnrfbooq.baslxqtbkepyphpwjjd();
      this.bsbrthwrukrxzgybucy = bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.IDLE;
      this.bmkmrzretqiqknqqxrv = null;
      this.bmohynuqbgulvzoqwdi = List.of();
      this.blgltqbwetrxgchqtev = 0;
      this.bjkmpkumihhcmjvyqmd = null;
      this.bolbrxnhqeecbvbbrnh = class_1799.field_8037;
      this.bqiqwgcwfiqfcqiznbm = null;
      this.bsgjhcgcrotdlheiueq = null;
      this.blinkfsiqasmzxsynbj = false;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bsbrthwrukrxzgybucy == bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.SETTLE) {
         if (!this.sameContext() || this.bqiqwgcwfiqfcqiznbm.field_6012 > this.bgumosfudmkbzachrvx) {
            this.bimobfjadcpavqmkrgb(this.bnfiksxhvqhbkefhdec);
         }
      } else {
         String var1 = this.bxmccfiqvdzqvvncsef();
         if (var1 != null) {
            this.bimobfjadcpavqmkrgb(var1);
         } else if (this.manualAction()) {
            if (this.bsbrthwrukrxzgybucy == bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.AIM) {
               this.bimobfjadcpavqmkrgb("Manual attack/use cancelled the aimed pearl; press again");
            } else {
               this.bnfiksxhvqhbkefhdec = "Release attack/use to search for a hole";
            }
         } else {
            brswtwdswihnxfbljbn.bsxubcxqdnuuobulofm var2 = this.bfxqezogxjgsojjjzvw(
               this.bqiqwgcwfiqfcqiznbm.method_73189(), this.bqiqwgcwfiqfcqiznbm.method_5751()
            );
            if (this.bsbrthwrukrxzgybucy == bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.WAIT) {
               this.bmkmrzretqiqknqqxrv = brswtwdswihnxfbljbn.bkctflqpmnptkckehdv(var2, this.blgltqbwetrxgchqtev, 32);
               this.blgltqbwetrxgchqtev += 32;
               if (this.bmkmrzretqiqknqqxrv == null) {
                  if (this.blgltqbwetrxgchqtev >= this.bmohynuqbgulvzoqwdi.size()) {
                     this.bimobfjadcpavqmkrgb("No supported hole has a clear pearl arc; press again");
                  } else {
                     this.bnfiksxhvqhbkefhdec = "Searching lower holes: "
                        + Math.min(this.blgltqbwetrxgchqtev, this.bmohynuqbgulvzoqwdi.size())
                        + "/"
                        + this.bmohynuqbgulvzoqwdi.size()
                        + " candidates checked";
                  }

                  return;
               }

               brtrqdjaojhkiehriqq var3 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
               if (var3 != null) {
                  var3.boqnikmeyawofemsnxu();
               }

               bxdqzobyltkxlokvcvp var4 = bxdqzobyltkxlokvcvp.bscferwjwnntxpnxsfr();
               if (var4 != null) {
                  var4.boqnikmeyawofemsnxu();
               }

               this.bhyjbvmdbusyktsroac = this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532();
               if (!this.bwbzaoqebrhfbbbsjas()) {
                  this.bimobfjadcpavqmkrgb("No ready pearl in hand or hotbar");
                  return;
               }

               this.bsbrthwrukrxzgybucy = bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.AIM;
            } else {
               brswtwdswihnxfbljbn.bsxubcxqdnuuobulofm var5 = new brswtwdswihnxfbljbn.bsxubcxqdnuuobulofm(
                  var2.origin(), var2.inherited(), var2.horizon(), List.of(this.bmkmrzretqiqknqqxrv.cell()), var2.world()
               );
               this.bmkmrzretqiqknqqxrv = brswtwdswihnxfbljbn.bkctflqpmnptkckehdv(var5);
               if (this.bmkmrzretqiqknqqxrv == null) {
                  this.bimobfjadcpavqmkrgb("The selected hole is no longer reachable; press again");
                  return;
               }
            }

            if (!bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)) {
               this.bimobfjadcpavqmkrgb("Yielding to another rotation owner");
            } else {
               this.bminlslusnmyfwkgmyk = this.bqiqwgcwfiqfcqiznbm.method_36454()
                  + bdouxrpiozhfqfxdiem.bduerghvnfxovuowvek(
                     class_3532.method_15363(class_3532.method_15393(this.bmkmrzretqiqknqqxrv.yaw() - this.bqiqwgcwfiqfcqiznbm.method_36454()), -90.0F, 90.0F)
                  );
               this.bviurfmbtqwmmbqixyp = class_3532.method_15363(
                  this.bqiqwgcwfiqfcqiznbm.method_36455()
                     + bdouxrpiozhfqfxdiem.bduerghvnfxovuowvek(
                        class_3532.method_15363(this.bmkmrzretqiqknqqxrv.pitch() - this.bqiqwgcwfiqfcqiznbm.method_36455(), -75.0F, 75.0F)
                     ),
                  -90.0F,
                  90.0F
               );
               this.bqiqwgcwfiqfcqiznbm.method_36456(this.bminlslusnmyfwkgmyk);
               this.bqiqwgcwfiqfcqiznbm.method_36457(this.bviurfmbtqwmmbqixyp);
               this.blinkfsiqasmzxsynbj = true;
               this.bwyxgjsaxqnbxqpvdfp = Math.abs(class_3532.method_15393(this.bmkmrzretqiqknqqxrv.yaw() - this.bminlslusnmyfwkgmyk)) <= 1.0F
                  && Math.abs(this.bmkmrzretqiqknqqxrv.pitch() - this.bviurfmbtqwmmbqixyp) <= 1.0F;
               this.bzatmtgbbgwglpohznt = bofhgapduicxdmdbfro.bomsyzuxunriwsnfchy(this.bqiqwgcwfiqfcqiznbm.field_6012);
               this.bnfiksxhvqhbkefhdec = "Aiming at gap Y " + (int)this.bmkmrzretqiqknqqxrv.cell().feet().y();
            }
         }
      }
   }

   @Override
   public void bwuobihozjoggitclih() {
      if (this.bsbrthwrukrxzgybucy == bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.AIM
         && this.bmkmrzretqiqknqqxrv != null
         && this.blinkfsiqasmzxsynbj
         && bofhgapduicxdmdbfro.bcrjzecsrhrdfmjliwi(this.bzatmtgbbgwglpohznt, this.bqiqwgcwfiqfcqiznbm.field_6012)) {
         String var1 = this.bxmccfiqvdzqvvncsef();
         if (var1 != null) {
            this.bimobfjadcpavqmkrgb(var1);
         } else if (!this.manualAction()
            && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this.bqiqwgcwfiqfcqiznbm.field_6012)
            && !this.bzvmuhjxvcfnlelhiyx.bzkstwxwvmfnbzwwxya(this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this.bqiqwgcwfiqfcqiznbm.field_6012)
            && bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)) {
            if (this.bwyxgjsaxqnbxqpvdfp) {
               bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
               if (var2 != null
                  && !(Math.abs(class_3532.method_15393(var2.yaw() - this.bminlslusnmyfwkgmyk)) > 0.001)
                  && !(Math.abs(var2.pitch() - this.bviurfmbtqwmmbqixyp) > 0.001)
                  && !(this.bqiqwgcwfiqfcqiznbm.method_73189().method_1025(new class_243(var2.x(), var2.y(), var2.z())) > 0.01)) {
                  brswtwdswihnxfbljbn.bvvjsfohvxmiundfxqx var3 = brswtwdswihnxfbljbn.bkctflqpmnptkckehdv(
                     this.bfxqezogxjgsojjjzvw(new class_243(var2.x(), var2.y(), var2.z()), var2.eyeHeight()),
                     this.bmkmrzretqiqknqqxrv.cell(),
                     var2.yaw(),
                     var2.pitch()
                  );
                  if (var3 == null) {
                     this.bimobfjadcpavqmkrgb("The current pearl arc no longer reaches the chosen hole; press again");
                  } else if (this.btbulivlcthwnrfbooq
                     .bvvjsfohvxmiundfxqx(this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this, this.bqiqwgcwfiqfcqiznbm.field_6012)) {
                     this.bzvmuhjxvcfnlelhiyx.bhxqotgssmnhsolyerz(this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this.bqiqwgcwfiqfcqiznbm.field_6012);
                     this.bgumosfudmkbzachrvx = this.bqiqwgcwfiqfcqiznbm.field_6012;
                     this.bsbrthwrukrxzgybucy = bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.SETTLE;
                     class_1269 var4 = this.bxlmatrogqhhngijwkl.field_1761.method_2919(this.bqiqwgcwfiqfcqiznbm, this.bjkmpkumihhcmjvyqmd);
                     if (var4 instanceof class_9860 var5 && var5.comp_2909() == class_9861.field_52427) {
                        this.bqiqwgcwfiqfcqiznbm.method_6104(this.bjkmpkumihhcmjvyqmd);
                     }

                     this.bnfiksxhvqhbkefhdec = var4 instanceof class_9860
                        ? "Pearl sent; crystal control returns next tick"
                        : "Pearl refused; press again to retry";
                  }
               }
            }
         }
      }
   }

   public boolean bfatqxrsgwaxcpapxre() {
      return this.blnkycjhotsdbmeggss()
         && this.sameContext()
         && this.btbulivlcthwnrfbooq.active()
         && this.bsbrthwrukrxzgybucy != bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.IDLE;
   }

   public boolean bagwytfhleawkxnkliu() {
      return this.bfatqxrsgwaxcpapxre()
         && this.bwxzywwykuiiqhxjxvs
            .btktsyzjpevueiiqpxe(this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532());
   }

   public void bvgvjwjtkdzfjrbbbsd() {
      if (this.bfatqxrsgwaxcpapxre()) {
         this.bimobfjadcpavqmkrgb("Yielding to healing or totem action");
      }
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      return this.bfatqxrsgwaxcpapxre()
         && (
            this.bsbrthwrukrxzgybucy == bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.AIM
               || this.bsbrthwrukrxzgybucy == bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.SETTLE
         );
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 29;
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bnfiksxhvqhbkefhdec;
   }

   @Override
   protected boolean bpsbszsfilaibrjmqxe() {
      return false;
   }

   private boolean sameContext() {
      return this.bqiqwgcwfiqfcqiznbm != null
         && this.bsgjhcgcrotdlheiueq != null
         && this.bxlmatrogqhhngijwkl.field_1724 == this.bqiqwgcwfiqfcqiznbm
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bsgjhcgcrotdlheiueq;
   }

   private void bimobfjadcpavqmkrgb(String var1) {
      this.bnfiksxhvqhbkefhdec = var1;
      this.bqxnpeqcjtzsnnivdcq(var1);
      this.setEnabled(false);
   }

   private void bqxnpeqcjtzsnnivdcq(String var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1705.method_1758(class_2561.method_43470("[PearlDive] " + var1), false);
      }
   }

   private boolean manualAction() {
      return this.bqiqwgcwfiqfcqiznbm.method_6115()
         || this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
         || this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434();
   }

   private String bnnnoytwcnmxymkltxr() {
      if (!this.sameContext() || this.bxlmatrogqhhngijwkl.field_1761 == null || this.bxlmatrogqhhngijwkl.method_1562() == null) {
         return "No live player connection";
      } else if (this.bxlmatrogqhhngijwkl.field_1755 != null
         || !this.bxlmatrogqhhngijwkl.method_1569()
         || !this.bqiqwgcwfiqfcqiznbm.method_5805()
         || this.bqiqwgcwfiqfcqiznbm.method_7325()) {
         return "Input unavailable";
      } else if (this.bqiqwgcwfiqfcqiznbm.method_5765()
         || this.bqiqwgcwfiqfcqiznbm.method_6128()
         || this.bqiqwgcwfiqfcqiznbm.method_5799()
         || this.bqiqwgcwfiqfcqiznbm.method_31549().field_7479) {
         return "Own movement unsupported";
      } else if (com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()) {
         return "Waiting for native packet delivery";
      } else {
         com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var1 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
         com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi var2 = com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi.btscrllywmtuiyionwn();
         if ((var1 == null || !var1.blnkycjhotsdbmeggss()) && (var2 == null || !var2.bzczwtgioeqvyxrgpkr())) {
            com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var3 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
            if (var3 != null && var3.bagwytfhleawkxnkliu()) {
               return "Yielding to totem action";
            } else {
               bsnsgoscledcgljnroo var4 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
               if (var4 == null || !var4.blnkycjhotsdbmeggss() || !var4.buwzispvqkjblldhina() && !var4.bokmuatvkkcujorshaq()) {
                  bdmvtagzavpyabgrtov var5 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
                  bylqppvrivjcegolaag var6 = bylqppvrivjcegolaag.buotqjgwwzmqrrvmudm();
                  if ((var5 == null || !var5.bfatqxrsgwaxcpapxre()) && (var6 == null || !var6.bfatqxrsgwaxcpapxre())) {
                     bwyxqucrouvbvtureoc var7 = bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb();
                     if (var7 != null && var7 != this && var7.bhsjrhnqjzlkchufiwx() >= this.bhsjrhnqjzlkchufiwx()) {
                        return "Another rotation owner has priority";
                     } else {
                        btaomodwytqnozbssan var8 = btaomodwytqnozbssan.bzmsllbjpgwqjcipvyo();
                        return var8 != null && var8.bpgdohrmawfvejvhjpy() >= this.bhsjrhnqjzlkchufiwx() ? "Another projectile rotation is active" : null;
                     }
                  } else {
                     return "Another pearl action is active";
                  }
               } else {
                  return "Yielding to healing";
               }
            }
         } else {
            return "Camera owned by another module";
         }
      }
   }

   private String bxmccfiqvdzqvvncsef() {
      String var1 = this.bnnnoytwcnmxymkltxr();
      if (var1 != null) {
         return var1;
      } else if (!this.btbulivlcthwnrfbooq.bfxqezogxjgsojjjzvw(this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this, this.bqiqwgcwfiqfcqiznbm.field_6012)) {
         return "Queue expired: " + this.bnfiksxhvqhbkefhdec + "; press again";
      } else if (this.bsbrthwrukrxzgybucy == bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.AIM
         && this.bmkmrzretqiqknqqxrv != null
         && !brswtwdswihnxfbljbn.bkctflqpmnptkckehdv(
            bowcxqfcmiqxuqqpbbc(this.bqiqwgcwfiqfcqiznbm.method_73189()),
            this.bmkmrzretqiqknqqxrv.cell().feet(),
            this.bwpyfhpjfzkljhxlded.bhjfvyxsgudcgswdbor(),
            (int)this.bjmxrqdvyzklcutmdbg.bhjfvyxsgudcgswdbor()
         )) {
         return "The selected hole is outside the current Range or Max Drop; press again";
      } else if (this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532() != this.bhyjbvmdbusyktsroac) {
         return "Manual slot change cancelled the action";
      } else if (this.bsbrthwrukrxzgybucy != bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv.AIM
         || this.bhvdvppnlbjgaonttre(this.bqiqwgcwfiqfcqiznbm.method_5998(this.bjkmpkumihhcmjvyqmd))
            && class_1799.method_31577(this.bqiqwgcwfiqfcqiznbm.method_5998(this.bjkmpkumihhcmjvyqmd), this.bolbrxnhqeecbvbbrnh)
            && this.bqiqwgcwfiqfcqiznbm.method_5998(this.bjkmpkumihhcmjvyqmd).method_7947() == this.bolbrxnhqeecbvbbrnh.method_7947()) {
         return !this.blinkfsiqasmzxsynbj
               || !(Math.abs(class_3532.method_15393(this.bqiqwgcwfiqfcqiznbm.method_36454() - this.bminlslusnmyfwkgmyk)) > 3.0F)
                  && !(Math.abs(this.bqiqwgcwfiqfcqiznbm.method_36455() - this.bviurfmbtqwmmbqixyp) > 3.0F)
            ? null
            : "Manual aim change cancelled the action";
      } else {
         return "Pearl changed or entered cooldown";
      }
   }

   private boolean bhvdvppnlbjgaonttre(class_1799 var1) {
      return var1.method_31574(class_1802.field_8634) && !this.bqiqwgcwfiqfcqiznbm.method_7357().method_7904(var1);
   }

   private int brjzlzonhpxtuemfsma() {
      int var1 = this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532();
      if (this.bhvdvppnlbjgaonttre(this.bqiqwgcwfiqfcqiznbm.method_6047())) {
         return var1;
      } else if (this.bhvdvppnlbjgaonttre(this.bqiqwgcwfiqfcqiznbm.method_6079())) {
         return -1;
      } else {
         if (this.bjquwkevzyqtwxhutqx.bmwcsftxhkayxvxszyk()) {
            for (int var2 = 0; var2 < 9; var2++) {
               if (this.bhvdvppnlbjgaonttre(this.bqiqwgcwfiqfcqiznbm.method_31548().method_5438(var2))) {
                  return var2;
               }
            }
         }

         return -2;
      }
   }

   private boolean bwbzaoqebrhfbbbsjas() {
      int var1 = this.brjzlzonhpxtuemfsma();
      if (var1 == -2) {
         return false;
      } else {
         this.bjkmpkumihhcmjvyqmd = var1 < 0 ? class_1268.field_5810 : class_1268.field_5808;
         if (var1 >= 0) {
            this.bwxzywwykuiiqhxjxvs
               .bfxqezogxjgsojjjzvw(this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532(), var1);
            this.bqiqwgcwfiqfcqiznbm.method_31548().method_61496(var1);
         }

         this.bhyjbvmdbusyktsroac = this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532();
         this.bolbrxnhqeecbvbbrnh = this.bqiqwgcwfiqfcqiznbm.method_5998(this.bjkmpkumihhcmjvyqmd).method_7972();
         return this.bhvdvppnlbjgaonttre(this.bolbrxnhqeecbvbbrnh);
      }
   }

   private List<brswtwdswihnxfbljbn.bkctflqpmnptkckehdv> bobwzwehhhdsnmvhjhg(class_243 var1) {
      ArrayList var2 = new ArrayList();
      class_2338 var3 = class_2338.method_49638(var1);
      int var4 = (int)Math.ceil(this.bwpyfhpjfzkljhxlded.bhjfvyxsgudcgswdbor());
      int var5 = class_3532.method_15357(var1.field_1351) - 1;

      for (int var6 = var5 - (int)this.bjmxrqdvyzklcutmdbg.bhjfvyxsgudcgswdbor() + 1; var6 <= var5; var6++) {
         for (int var7 = var3.method_10263() - var4; var7 <= var3.method_10263() + var4; var7++) {
            for (int var8 = var3.method_10260() - var4; var8 <= var3.method_10260() + var4; var8++) {
               class_243 var9 = new class_243(var7 + 0.5, var6, var8 + 0.5);
               if (brswtwdswihnxfbljbn.bkctflqpmnptkckehdv(
                     bowcxqfcmiqxuqqpbbc(var1),
                     bowcxqfcmiqxuqqpbbc(var9),
                     this.bwpyfhpjfzkljhxlded.bhjfvyxsgudcgswdbor(),
                     (int)this.bjmxrqdvyzklcutmdbg.bhjfvyxsgudcgswdbor()
                  )
                  && this.btaomodwytqnozbssan(var9)) {
                  var2.add(new brswtwdswihnxfbljbn.bkctflqpmnptkckehdv(bowcxqfcmiqxuqqpbbc(var9), var9.method_1025(var1)));
               }
            }
         }
      }

      return brswtwdswihnxfbljbn.bekojfbgwtaepmklxhk(var2);
   }

   private brswtwdswihnxfbljbn.bsxubcxqdnuuobulofm bfxqezogxjgsojjjzvw(final class_243 var1, double var2) {
      final List var4 = this.bsgjhcgcrotdlheiueq
         .method_8333(
            this.bqiqwgcwfiqfcqiznbm,
            this.bqiqwgcwfiqfcqiznbm.method_5829().method_1014(this.bwpyfhpjfzkljhxlded.bhjfvyxsgudcgswdbor() + 2.0),
            class_1297::method_49108
         );
      final class_243 var5 = this.bqiqwgcwfiqfcqiznbm.method_18798();
      brswtwdswihnxfbljbn.bqvfnbleutdmpguxhqn var6 = new brswtwdswihnxfbljbn.bqvfnbleutdmpguxhqn() {
         @Override
         public boolean benumylyzzmtucdkghr(brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var1x) {
            return brswtwdswihnxfbljbn.bkctflqpmnptkckehdv(
                  bvdpwmeksstpuskuqac.bowcxqfcmiqxuqqpbbc(var1),
                  var1x,
                  bvdpwmeksstpuskuqac.this.bwpyfhpjfzkljhxlded.bhjfvyxsgudcgswdbor(),
                  (int)bvdpwmeksstpuskuqac.this.bjmxrqdvyzklcutmdbg.bhjfvyxsgudcgswdbor()
               )
               && bvdpwmeksstpuskuqac.this.btaomodwytqnozbssan(bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv(var1x));
         }

         @Override
         public brswtwdswihnxfbljbn.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
            brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var1x, brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var2x, int var3
         ) {
            class_243 var4x = bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv(var1x);
            class_243 var5x = bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv(var2x);
            int var6x = Math.max(1, (int)Math.ceil(var4x.method_1022(var5x) * 2.0));
            if (var6x > 8) {
               return new brswtwdswihnxfbljbn.bfxqezogxjgsojjjzvw(var1x, false);
            } else {
               for (int var7 = 0; var7 <= var6x; var7++) {
                  class_2338 var8 = class_2338.method_49638(var4x.method_1019(var5x.method_1020(var4x).method_1021((double)var7 / var6x)));
                  if (!bvdpwmeksstpuskuqac.this.bsgjhcgcrotdlheiueq.method_22340(var8)
                     || !bvdpwmeksstpuskuqac.this.bsgjhcgcrotdlheiueq.method_8316(var8).method_15769()) {
                     return new brswtwdswihnxfbljbn.bfxqezogxjgsojjjzvw(var1x, false);
                  }
               }

               class_3965 var20 = bvdpwmeksstpuskuqac.this.bsgjhcgcrotdlheiueq
                  .method_17742(new class_3959(var4x, var5x, class_3960.field_17558, class_242.field_1347, bvdpwmeksstpuskuqac.this.bqiqwgcwfiqfcqiznbm));
               if (var20.method_17783() != class_240.field_1333
                  && !bvdpwmeksstpuskuqac.this.bsgjhcgcrotdlheiueq.method_8316(var20.method_17777()).method_15769()) {
                  return new brswtwdswihnxfbljbn.bfxqezogxjgsojjjzvw(var1x, false);
               } else {
                  class_243 var21 = var20.method_17783() == class_240.field_1333 ? null : var20.method_17784();
                  boolean var9 = var21 != null && var20.method_17780() == class_2350.field_11036;
                  double var10 = var21 == null ? Double.POSITIVE_INFINITY : var21.method_1025(var4x);

                  for (class_1297 var13 : var4) {
                     double var14 = 0.15 + Math.min(0.3, Math.max(0.0, (var3 - 2) / 20.0));
                     class_243 var16 = var13.method_18798();
                     class_238 var17 = var13.method_5829().method_997(var16.method_1021(var3 - 1)).method_1014(var14);
                     class_238 var18 = var13.method_5829().method_997(var16.method_1021(var3)).method_1014(var14);
                     Optional var19 = var17.method_991(var18).method_992(var4x, var5x);
                     if (var17.method_991(var18).method_1006(var4x)) {
                        return new brswtwdswihnxfbljbn.bfxqezogxjgsojjjzvw(var1x, false);
                     }

                     if (var19.isPresent() && ((class_243)var19.get()).method_1025(var4x) <= var10) {
                        var21 = (class_243)var19.get();
                        var10 = var21.method_1025(var4x);
                        var9 = false;
                     }
                  }

                  if (var3 > 2) {
                     class_238 var22 = bvdpwmeksstpuskuqac.this.bqiqwgcwfiqfcqiznbm.method_5829().method_997(var5.method_1021(var3)).method_1014(0.3);
                     Optional var23 = var22.method_992(var4x, var5x);
                     if (var22.method_1006(var4x) || var23.isPresent() && ((class_243)var23.get()).method_1025(var4x) <= var10) {
                        return new brswtwdswihnxfbljbn.bfxqezogxjgsojjjzvw(var1x, false);
                     }
                  }

                  return var21 == null ? null : new brswtwdswihnxfbljbn.bfxqezogxjgsojjjzvw(bvdpwmeksstpuskuqac.bowcxqfcmiqxuqqpbbc(var21), var9);
               }
            }
         }
      };
      class_243 var7 = new class_243(var5.field_1352, this.bqiqwgcwfiqfcqiznbm.method_24828() ? 0.0 : var5.field_1351, var5.field_1350);
      return new brswtwdswihnxfbljbn.bsxubcxqdnuuobulofm(
         bowcxqfcmiqxuqqpbbc(var1.method_1031(0.0, var2 - 0.1, 0.0)), bowcxqfcmiqxuqqpbbc(var7), 16, this.bmohynuqbgulvzoqwdi, var6
      );
   }

   private boolean btaomodwytqnozbssan(class_243 var1) {
      if (Double.isFinite(var1.field_1352) && Double.isFinite(var1.field_1351) && Double.isFinite(var1.field_1350)) {
         class_238 var2 = new class_238(
            var1.field_1352 - 0.3, var1.field_1351 + 0.001, var1.field_1350 - 0.3, var1.field_1352 + 0.3, var1.field_1351 + 1.8, var1.field_1350 + 0.3
         );
         class_2338 var3 = class_2338.method_49637(var1.field_1352, var1.field_1351 - 0.01, var1.field_1350);
         if (this.bsgjhcgcrotdlheiueq.method_22340(var3) && this.bsgjhcgcrotdlheiueq.method_8621().method_11952(var3)) {
            class_2680 var4 = this.bsgjhcgcrotdlheiueq.method_8320(var3);
            if (var4.method_26206(this.bsgjhcgcrotdlheiueq, var3, class_2350.field_11036)
               && !var4.method_27852(class_2246.field_10092)
               && !var4.method_27852(class_2246.field_17350)
               && !var4.method_27852(class_2246.field_23860)
               && !var4.method_27852(class_2246.field_10029)) {
               for (class_2338 var6 : class_2338.method_10094(
                  class_3532.method_15357(var2.field_1323),
                  class_3532.method_15357(var2.field_1322),
                  class_3532.method_15357(var2.field_1321),
                  class_3532.method_15357(var2.field_1320),
                  class_3532.method_15357(var2.field_1325),
                  class_3532.method_15357(var2.field_1324)
               )) {
                  if (this.bsgjhcgcrotdlheiueq.method_22340(var6)
                     && this.bsgjhcgcrotdlheiueq.method_8621().method_11952(var6)
                     && this.bsgjhcgcrotdlheiueq.method_8316(var6).method_15769()) {
                     class_2680 var7 = this.bsgjhcgcrotdlheiueq.method_8320(var6);
                     if (!var7.method_27852(class_2246.field_10036)
                        && !var7.method_27852(class_2246.field_22089)
                        && !var7.method_27852(class_2246.field_16999)
                        && !var7.method_27852(class_2246.field_27879)
                        && !var7.method_27852(class_2246.field_10029)) {
                        continue;
                     }

                     return false;
                  }

                  return false;
               }

               return this.bsgjhcgcrotdlheiueq.method_8587(this.bqiqwgcwfiqfcqiznbm, var2);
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

   private static brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq bowcxqfcmiqxuqqpbbc(class_243 var0) {
      return new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private static class_243 bkctflqpmnptkckehdv(brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var0) {
      return new class_243(var0.x(), var0.y(), var0.z());
   }

   private static enum bkctflqpmnptkckehdv {
      IDLE,
      WAIT,
      AIM,
      SETTLE;
   }
}
