package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.beoczkrztkeqinsydnn;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bkaofnzgxkgroplfqym;
import com.bulletclient.client.util.bmqmfqogakvudmvtccj;
import com.bulletclient.client.util.bnmlgijgupuufsboknr;
import com.bulletclient.client.util.bpvzbdghigryjwcqbms;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import com.bulletclient.client.util.bshxgnxuijttnwgyqct;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import com.bulletclient.client.util.bwhwfvluddzfkwwokop;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.util.LinkedHashSet;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_2244;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class befdkyxdvwlsgqbwruu extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan {
   private static volatile befdkyxdvwlsgqbwruu bpcvfjofowxjaokmmpr;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfmtwyfyiykalzmsxfp = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Chance", 100.0, 0.0, 100.0, true, 1.0)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhzytqqjwqhbryjrurl = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Prediction", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsipwybrybzdrcymlry = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Facing", false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bktiqjexuunjivuamsz = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Rotation Mode", "Silent", "Silent", "Legit")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhpqbwdqazlyetlrkla = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Aim Speed", 50.0, 1.0, 100.0, true, 1.0),
      () -> this.bktiqjexuunjivuamsz.bzasaihdbjxonxhsoky("Legit")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmvscnhjlejggfoxsjp = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bneussspyeyfhxzobce = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Restore Hotbar", true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcsaarbywvdfhsejsmf = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Lead Ticks", 1.2, 0.0, 3.0, false, 0.1),
      () -> this.bhzytqqjwqhbryjrurl.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfzeqsljkjasdnrswoy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Silent Window", 8.0, 2.0, 20.0, true, 1.0),
      () -> this.bktiqjexuunjivuamsz.bzasaihdbjxonxhsoky("Silent")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bewcandxznpbobtmfqm = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Legit Window", 30.0, 5.0, 60.0, true, 1.0),
      () -> this.bktiqjexuunjivuamsz.bzasaihdbjxonxhsoky("Legit")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqnbiylrpmvmojpwsff = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Feedback", true), () -> true
   );
   private final beoczkrztkeqinsydnn.bsxubcxqdnuuobulofm bnjkymxzsqwvokfwlmj = new beoczkrztkeqinsydnn.bsxubcxqdnuuobulofm();
   private final beoczkrztkeqinsydnn.bvvjsfohvxmiundfxqx bfnutuajeiqmrkjlxpo = new beoczkrztkeqinsydnn.bvvjsfohvxmiundfxqx();
   private final bshxgnxuijttnwgyqct bujuulysnwpvgiznhxq = new bshxgnxuijttnwgyqct();
   private final bwggljqxrjtwdzgzmrt bgurehwjjikptklrpwb = new bwggljqxrjtwdzgzmrt();
   private beoczkrztkeqinsydnn.bfxqezogxjgsojjjzvw bwhlpqkksquimlmqtfy;
   private class_1657 target;
   private UUID bfejtfwtmldhhbnbouj;
   private befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv bposufbwkfhmxnxgkkz;
   private boolean bfymdghnhfybkvxctqm;
   private boolean restorePending;
   private boolean bfqukfhlibgxxyqnnrw;
   private boolean bfsplpozvpdpryttges;
   private long brbxjsycimscrplzccr;
   private long bgteajzhhvieipdsswi;
   private long boydvgwesphvxfzbnzq = Long.MIN_VALUE;
   private String bgunqpefsatwjsyaxyg = "";
   private volatile bwhwfvluddzfkwwokop biitcyrefznlujeymqq;
   private int bxbtyramwyxmvlmwllh;
   private long bfxdbajhgtvowinbjtr;

   public befdkyxdvwlsgqbwruu() {
      super(
         "HitWeb",
         "Places a hotbar cobweb after an admitted native player attack, using real reach and line of sight.",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      bpcvfjofowxjaokmmpr = this;
      btaomodwytqnozbssan.bkctflqpmnptkckehdv(this);
   }

   public static befdkyxdvwlsgqbwruu bskxqpzieiaitnjkjgn() {
      return bpcvfjofowxjaokmmpr;
   }

   public long bvddehsunpkfmcwchlq() {
      return this.bfxdbajhgtvowinbjtr;
   }

   public static boolean bobizisocmaoizclpec() {
      befdkyxdvwlsgqbwruu var0 = bpcvfjofowxjaokmmpr;
      return var0 != null
         && var0.sameScene()
         && (var0.bnjkymxzsqwvokfwlmj.active() || var0.bfymdghnhfybkvxctqm || var0.restorePending || var0.biitcyrefznlujeymqq != null);
   }

   public static void bkctflqpmnptkckehdv(Object var0, class_1657 var1, class_1297 var2) {
      befdkyxdvwlsgqbwruu var3 = bpcvfjofowxjaokmmpr;
      if (var3 != null) {
         var3.benumylyzzmtucdkghr(var0, var1, var2);
      }
   }

   private void benumylyzzmtucdkghr(Object var1, class_1657 var2, class_1297 var3) {
      if (this.bxlmatrogqhhngijwkl.method_18854()
         && this.blnkycjhotsdbmeggss()
         && var2 == this.bxlmatrogqhhngijwkl.field_1724
         && var1 == this.bxlmatrogqhhngijwkl.method_1562()
         && var3 instanceof class_1657 var4
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bhbcikwzebpjqmihudx() != null) {
         this.bsxubcxqdnuuobulofm();
         if (!this.bnjkymxzsqwvokfwlmj.active()
            && !this.restorePending
            && !this.bfymdghnhfybkvxctqm
            && this.bjbuqboszjjecjhwvtr(var4)
            && this.bxlmatrogqhhngijwkl.field_1755 == null
            && this.bxlmatrogqhhngijwkl.method_1569()
            && !this.bepvmiokygtlutallbc()
            && bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(this)) {
            if (!this.bsipwybrybzdrcymlry.bmwcsftxhkayxvxszyk() || this.bupjcdexpmkvgzzrtxp(var4)) {
               if (beoczkrztkeqinsydnn.bsnsgoscledcgljnroo(this.bfmtwyfyiykalzmsxfp.bhjfvyxsgudcgswdbor(), ThreadLocalRandom.current().nextDouble())) {
                  if (this.bpechcjvvctcjqxvpgd() < 0) {
                     this.bguzchkgaerlcaaekld("No hotbar cobweb");
                  } else if (bmqmfqogakvudmvtccj.bqyxddazzmwxujpdztu(this)) {
                     this.bwhlpqkksquimlmqtfy = this.btabucjvfbrdmardktw();
                     this.target = var4;
                     this.bfejtfwtmldhhbnbouj = var4.method_5667();
                     this.bgteajzhhvieipdsswi = this.bzjilivfzdlsvvufuma();
                     int var5 = (int)(
                        this.bktiqjexuunjivuamsz.bzasaihdbjxonxhsoky("Silent")
                           ? this.bfzeqsljkjasdnrswoy.bhjfvyxsgudcgswdbor()
                           : this.bewcandxznpbobtmfqm.bhjfvyxsgudcgswdbor()
                     );
                     if (!this.bnjkymxzsqwvokfwlmj.bkctflqpmnptkckehdv(this.bwhlpqkksquimlmqtfy, var4, var4.method_5628(), var2.field_6012, var5)) {
                        this.bgqhyogtvrvtytzjgoc();
                     } else {
                        this.bfnutuajeiqmrkjlxpo.bupjcdexpmkvgzzrtxp();
                        this.bqpvaovsqrawospqdup();
                     }
                  }
               }
            }
         }
      }
   }

   public static void bvvjsfohvxmiundfxqx(Object var0, int var1) {
      befdkyxdvwlsgqbwruu var2 = bpcvfjofowxjaokmmpr;
      if (var2 != null
         && var2.bxlmatrogqhhngijwkl.method_18854()
         && var2.blnkycjhotsdbmeggss()
         && var0 == var2.bxlmatrogqhhngijwkl.method_1562()
         && var2.target != null
         && var2.sameScene()
         && var1 == var2.target.method_5628()
         && var2.bjqakxipjdoxnmcftxy()) {
         class_243 var3 = var2.target.method_18798();
         var2.bfnutuajeiqmrkjlxpo
            .bkctflqpmnptkckehdv(
               var2.bwhlpqkksquimlmqtfy,
               var2.target,
               var1,
               var2.bxlmatrogqhhngijwkl.field_1724.field_6012,
               new beoczkrztkeqinsydnn.benumylyzzmtucdkghr(var3.field_1352, var3.field_1351, var3.field_1350)
            );
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, Object var2, long var3, long var5, long var7, long var9, Object var11) {
      befdkyxdvwlsgqbwruu var12 = bpcvfjofowxjaokmmpr;
      bwhwfvluddzfkwwokop var13 = var12 == null ? null : var12.biitcyrefznlujeymqq;
      if (var13 != null && var12.blnkycjhotsdbmeggss()) {
         bpvzbdghigryjwcqbms.bkctflqpmnptkckehdv(var13, var0, var1, var2, var3, var5, var7, var9, var11);
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      if (this.bxlmatrogqhhngijwkl.method_18854()) {
         this.bijafzwxedklroiiikv();
         this.bgteajzhhvieipdsswi = this.bzjilivfzdlsvvufuma();
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      if (this.bxlmatrogqhhngijwkl.method_18854()) {
         this.bijafzwxedklroiiikv();
         if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
            this.bgqhyogtvrvtytzjgoc();
         } else {
            this.btbnjswoadviabqrqup();
         }
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.method_18854()) {
         this.bsxubcxqdnuuobulofm();
         if (!this.blnkycjhotsdbmeggss()) {
            this.bijafzwxedklroiiikv();
         } else {
            if (this.bgteajzhhvieipdsswi != this.bzjilivfzdlsvvufuma()) {
               this.bijafzwxedklroiiikv();
               this.bgteajzhhvieipdsswi = this.bzjilivfzdlsvvufuma();
            }

            if (this.restorePending) {
               this.btbnjswoadviabqrqup();
            } else if (this.bnjkymxzsqwvokfwlmj.active()) {
               if (!this.bjqakxipjdoxnmcftxy()) {
                  this.bijafzwxedklroiiikv();
               } else {
                  this.bqpvaovsqrawospqdup();
                  if (this.bposufbwkfhmxnxgkkz != null
                     && this.bktiqjexuunjivuamsz.bzasaihdbjxonxhsoky("Legit")
                     && !this.bepvmiokygtlutallbc()
                     && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()
                     && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
                     && bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(this)) {
                     float var1 = (float)Math.max(1.0, this.bhpqbwdqazlyetlrkla.bhjfvyxsgudcgswdbor() * 1.8);
                     this.bxlmatrogqhhngijwkl
                        .field_1724
                        .method_36456(class_3532.method_15388(this.bxlmatrogqhhngijwkl.field_1724.method_36454(), this.bposufbwkfhmxnxgkkz.yaw, var1));
                     this.bxlmatrogqhhngijwkl
                        .field_1724
                        .method_36457(class_3532.method_15388(this.bxlmatrogqhhngijwkl.field_1724.method_36455(), this.bposufbwkfhmxnxgkkz.pitch, var1));
                     this.bxlmatrogqhhngijwkl.field_1724.method_5847(this.bxlmatrogqhhngijwkl.field_1724.method_36454());
                  }
               }
            }
         }
      }
   }

   public void bpsbszsfilaibrjmqxe(int var1) {
      if (this.bxlmatrogqhhngijwkl.method_18854()) {
         this.bxbtyramwyxmvlmwllh = var1;
         this.bsxubcxqdnuuobulofm();
         if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
            this.bgqhyogtvrvtytzjgoc();
         } else if (this.restorePending) {
            this.btbnjswoadviabqrqup();
         } else if (!this.blnkycjhotsdbmeggss()) {
            this.bijafzwxedklroiiikv();
            this.btbnjswoadviabqrqup();
         } else if (this.bgteajzhhvieipdsswi != this.bzjilivfzdlsvvufuma()) {
            this.bijafzwxedklroiiikv();
            this.bgteajzhhvieipdsswi = this.bzjilivfzdlsvvufuma();
         } else if (this.bnjkymxzsqwvokfwlmj.active()) {
            if (!this.bjqakxipjdoxnmcftxy()) {
               this.bijafzwxedklroiiikv();
            } else {
               try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var2 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("HitWeb")) {
                  if (!this.buatzxdwfvltdntmxca()) {
                     return;
                  }

                  this.bqpvaovsqrawospqdup();
                  if (this.bposufbwkfhmxnxgkkz == null) {
                     this.bguzchkgaerlcaaekld("No safe cobweb support in reach");
                     return;
                  }

                  if (!bmqmfqogakvudmvtccj.bqyxddazzmwxujpdztu(this)) {
                     return;
                  }

                  if (!this.bdwexnoacimydtratdv()) {
                     this.bijafzwxedklroiiikv();
                     return;
                  }

                  bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var3 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
                  class_3965 var4 = this.bkctflqpmnptkckehdv(this.bposufbwkfhmxnxgkkz, var3);
                  beoczkrztkeqinsydnn.bkctflqpmnptkckehdv var5 = new beoczkrztkeqinsydnn.bkctflqpmnptkckehdv(
                     this.blnkycjhotsdbmeggss(),
                     this.sameScene(),
                     this.bjqakxipjdoxnmcftxy(),
                     this.target == null || btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(this.target),
                     this.bxlmatrogqhhngijwkl.field_1755 == null,
                     this.bxlmatrogqhhngijwkl.method_1569(),
                     !this.bepvmiokygtlutallbc() && bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(this),
                     this.bytuwlonxondifmypnq(),
                     this.buatzxdwfvltdntmxca(),
                     this.benumylyzzmtucdkghr(var3),
                     var4 != null
                  );
                  if (var5.permitsUse()
                     && this.bnjkymxzsqwvokfwlmj
                        .benumylyzzmtucdkghr(this.btabucjvfbrdmardktw(), this.target, this.target.method_5628(), this.bxlmatrogqhhngijwkl.field_1724.field_6012)
                     )
                   {
                     this.bgurehwjjikptklrpwb.bowcxqfcmiqxuqqpbbc(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687);
                     boolean var6 = false;

                     try {
                        if (this.bktiqjexuunjivuamsz.bzasaihdbjxonxhsoky("Silent")) {
                           try (bkaofnzgxkgroplfqym var7 = bkaofnzgxkgroplfqym.benumylyzzmtucdkghr(this, class_1268.field_5808)) {
                              if (var7.ready() && var3 == bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs()) {
                                 this.bfsplpozvpdpryttges = true;

                                 try {
                                    var6 = this.bkctflqpmnptkckehdv(var4, var3);
                                    return;
                                 } finally {
                                    this.bfsplpozvpdpryttges = false;
                                 }
                              }
                           }
                        } else if (var3 == bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null) {
                           this.bfsplpozvpdpryttges = true;

                           try {
                              var6 = this.bkctflqpmnptkckehdv(var4, var3);
                              return;
                           } finally {
                              this.bfsplpozvpdpryttges = false;
                           }
                        }

                        return;
                     } finally {
                        long var12 = this.bxlmatrogqhhngijwkl.field_1724 == null ? -1L : this.bxlmatrogqhhngijwkl.field_1724.field_6012;
                        this.bnjkymxzsqwvokfwlmj.bvgzgwrclrwtmyyzdmz(var12, var6);
                        if (var6) {
                           this.bguzchkgaerlcaaekld("Cobweb native use submitted");
                           this.bijafzwxedklroiiikv();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_3965 var1, bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2) {
      if (this.sameScene()
         && this.bjqakxipjdoxnmcftxy()
         && this.bytuwlonxondifmypnq()
         && this.buatzxdwfvltdntmxca()
         && var2 == bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs()
         && this.bkctflqpmnptkckehdv(this.bposufbwkfhmxnxgkkz, var2) != null) {
         com.bulletclient.client.util.bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv var3 = bbcajhubpjjjivgrnqs.bizoxthmgsbrftvbqjg();
         if (var3 != null
            && var3.active()
            && var3.actor() == this.bxlmatrogqhhngijwkl.field_1724
            && var3.world() == this.bxlmatrogqhhngijwkl.field_1687
            && var3.connection() == this.bhbcikwzebpjqmihudx()) {
            bwhwfvluddzfkwwokop var4 = new bwhwfvluddzfkwwokop(var3, var1.method_17777().method_10063(), class_1268.field_5808.ordinal());
            this.biitcyrefznlujeymqq = var4;

            boolean var6;
            try {
               class_1269 var5 = this.btewvctgzwuxdhjclwb(var1);
               bpvzbdghigryjwcqbms.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, var5);
               var6 = var4.bomwdkdmudkwvrzpafy();
            } finally {
               this.biitcyrefznlujeymqq = null;
               var4.close();
            }

            return var6;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private class_1269 btewvctgzwuxdhjclwb(class_3965 var1) {
      this.bfxdbajhgtvowinbjtr++;
      return this.bxlmatrogqhhngijwkl.field_1761.method_2896(this.bxlmatrogqhhngijwkl.field_1724, class_1268.field_5808, var1);
   }

   private void bqpvaovsqrawospqdup() {
      this.bfqukfhlibgxxyqnnrw = false;
      if (this.bjqakxipjdoxnmcftxy() && this.bxlmatrogqhhngijwkl.field_1755 == null && this.bxlmatrogqhhngijwkl.method_1569()) {
         this.bposufbwkfhmxnxgkkz = this.bwcbhvompoziporchtu();
         this.bfqukfhlibgxxyqnnrw = this.bposufbwkfhmxnxgkkz != null && this.bktiqjexuunjivuamsz.bzasaihdbjxonxhsoky("Silent");
      } else {
         this.bposufbwkfhmxnxgkkz = null;
      }
   }

   private befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv bwcbhvompoziporchtu() {
      double var1 = this.bkligjpjfgtkmmgqslp();
      if (var1 <= 0.0) {
         return null;
      } else {
         LinkedHashSet var3 = new LinkedHashSet();
         beoczkrztkeqinsydnn.benumylyzzmtucdkghr var4 = new beoczkrztkeqinsydnn.benumylyzzmtucdkghr(
            this.target.method_23317(), this.target.method_5829().field_1322 + 1.0E-4, this.target.method_23321()
         );
         if (this.bhzytqqjwqhbryjrurl.bmwcsftxhkayxvxszyk()) {
            class_243 var5 = this.target.method_18798();
            beoczkrztkeqinsydnn.benumylyzzmtucdkghr var6 = this.bfnutuajeiqmrkjlxpo
               .benumylyzzmtucdkghr(
                  this.bwhlpqkksquimlmqtfy,
                  this.target,
                  this.target.method_5628(),
                  this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                  new beoczkrztkeqinsydnn.benumylyzzmtucdkghr(var5.field_1352, var5.field_1351, var5.field_1350)
               );
            beoczkrztkeqinsydnn.benumylyzzmtucdkghr var7 = beoczkrztkeqinsydnn.bkctflqpmnptkckehdv(var4, var6, this.bcsaarbywvdfhsejsmf.bhjfvyxsgudcgswdbor());
            if (var7 != null) {
               var3.add(class_2338.method_49637(var7.x(), var7.y(), var7.z()));
            }
         }

         var3.add(class_2338.method_49637(var4.x(), var4.y(), var4.z()));
         class_243 var25 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();

         for (class_2338 var27 : var3) {
            if (this.befdkyxdvwlsgqbwruu(var27)) {
               befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv var8 = null;
               double var9 = Double.POSITIVE_INFINITY;

               for (class_2350 var14 : class_2350.values()) {
                  class_2338 var15 = var27.method_10093(var14);
                  if (this.batqmzqcbmuzfjtbnmu(var15)) {
                     class_2350 var16 = var14.method_10153();
                     class_243 var17 = new class_243(var16.method_10148(), var16.method_10164(), var16.method_10165());
                     class_243 var18 = class_243.method_24953(var15).method_1019(var17.method_1021(0.49999));
                     double var19 = var25.method_1025(var18);
                     if (!(var19 > var1 * var1) && !(var19 >= var9)) {
                        class_3965 var21 = this.bxlmatrogqhhngijwkl
                           .field_1687
                           .method_17742(new class_3959(var25, var18, class_3960.field_17559, class_242.field_1348, this.bxlmatrogqhhngijwkl.field_1724));
                        if (this.bkctflqpmnptkckehdv(var21, var27, var15, var16)) {
                           class_243 var22 = var18.method_1020(var25);
                           float var23 = (float)(Math.toDegrees(Math.atan2(var22.field_1350, var22.field_1352)) - 90.0);
                           float var24 = (float)(-Math.toDegrees(Math.atan2(var22.field_1351, Math.hypot(var22.field_1352, var22.field_1350))));
                           var8 = new befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv(
                              var27.method_10062(), var15.method_10062(), var16, var18, var23, class_3532.method_15363(var24, -90.0F, 90.0F)
                           );
                           var9 = var19;
                        }
                     }
                  }
               }

               if (var8 != null) {
                  return var8;
               }
            }
         }

         return null;
      }
   }

   private boolean befdkyxdvwlsgqbwruu(class_2338 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1687.method_22340(var1)) {
         class_2680 var2 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1);
         return var2.method_26227().method_15769()
            && !var2.method_27852(class_2246.field_10343)
            && (var2.method_26215() || var2.method_45474() || var2.method_27852(class_2246.field_10036) || var2.method_27852(class_2246.field_22089));
      } else {
         return false;
      }
   }

   private boolean batqmzqcbmuzfjtbnmu(class_2338 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1687.method_22340(var1)) {
         class_2680 var2 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1);
         if (!var2.method_26215()
            && !var2.method_45474()
            && var2.method_26227().method_15769()
            && !var2.method_31709()
            && !var2.method_27852(class_2246.field_23152)
            && !(var2.method_26204() instanceof class_2244)
            && !var2.method_26220(this.bxlmatrogqhhngijwkl.field_1687, var1).method_1110()) {
            class_2248 var3 = var2.method_26204();
            return var3.getClass() == class_2248.class
               || var2.method_26164(class_3481.field_29822)
               || var2.method_26164(class_3481.field_15475)
               || var2.method_26164(class_3481.field_15471)
               || var2.method_26164(class_3481.field_25806)
               || var2.method_26164(class_3481.field_25807)
               || var2.method_26164(class_3481.field_15466);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_3965 var1, class_2338 var2, class_2338 var3, class_2350 var4) {
      return var1 != null
         && var1.method_17783() == class_240.field_1332
         && !var1.method_17781()
         && var1.method_17777().equals(var3)
         && var1.method_17780() == var4
         && var3.method_10093(var4).equals(var2)
         && this.befdkyxdvwlsgqbwruu(var2)
         && this.batqmzqcbmuzfjtbnmu(var3);
   }

   private class_3965 bkctflqpmnptkckehdv(befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv var1, bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2) {
      if (var1 != null
         && this.benumylyzzmtucdkghr(var2)
         && !(this.bkligjpjfgtkmmgqslp() <= 0.0)
         && (
            this.bktiqjexuunjivuamsz.bzasaihdbjxonxhsoky("Silent")
               ? bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this
               : bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null
         )) {
         class_243 var3 = new class_243(var2.x(), var2.y() + var2.eyeHeight(), var2.z());
         class_243 var4 = var3.method_1019(class_243.method_1030(var2.pitch(), var2.yaw()).method_1021(this.bkligjpjfgtkmmgqslp()));
         class_3965 var5 = this.bxlmatrogqhhngijwkl
            .field_1687
            .method_17742(new class_3959(var3, var4, class_3960.field_17559, class_242.field_1348, this.bxlmatrogqhhngijwkl.field_1724));
         return this.bkctflqpmnptkckehdv(var5, var1.destination, var1.support, var1.face)
               && var3.method_1025(var5.method_17784()) <= this.bkligjpjfgtkmmgqslp() * this.bkligjpjfgtkmmgqslp()
            ? var5
            : null;
      } else {
         return null;
      }
   }

   private boolean benumylyzzmtucdkghr(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1) {
      return this.sameScene()
         && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
            var1,
            this.bhbcikwzebpjqmihudx(),
            this.bxlmatrogqhhngijwkl.field_1724,
            this.bxlmatrogqhhngijwkl.field_1687,
            this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
            this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
            this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
            this.bxlmatrogqhhngijwkl.field_1724.method_5751()
         );
   }

   private double bkligjpjfgtkmmgqslp() {
      double var1 = this.bxlmatrogqhhngijwkl.field_1724 == null ? 0.0 : this.bxlmatrogqhhngijwkl.field_1724.method_55754();
      return Double.isFinite(var1) ? Math.max(0.0, var1 - 0.1) : 0.0;
   }

   private int bpechcjvvctcjqxvpgd() {
      if (this.bxlmatrogqhhngijwkl.field_1724 == null) {
         return -1;
      } else {
         for (int var1 = 0; var1 < 9; var1++) {
            if (this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_8786)) {
               return var1;
            }
         }

         return -1;
      }
   }

   private boolean bdwexnoacimydtratdv() {
      if (this.sameScene() && this.buatzxdwfvltdntmxca()) {
         int var1 = this.bpechcjvvctcjqxvpgd();
         if (var1 < 0) {
            this.bguzchkgaerlcaaekld("No hotbar cobweb");
            return false;
         } else {
            int var2 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
            if (this.bfymdghnhfybkvxctqm
               && !this.bujuulysnwpvgiznhxq.btktsyzjpevueiiqpxe(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var2)) {
               this.bujuulysnwpvgiznhxq.bupjcdexpmkvgzzrtxp();
               this.bfymdghnhfybkvxctqm = false;
               return false;
            } else if (this.bfymdghnhfybkvxctqm) {
               return this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_8786);
            } else {
               if (!this.bfymdghnhfybkvxctqm) {
                  this.bujuulysnwpvgiznhxq.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var2, var1);
                  this.bfymdghnhfybkvxctqm = true;
               }

               if (var2 != var1) {
                  byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1, "HitWeb");
                  this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var1);
               }

               return this.bujuulysnwpvgiznhxq
                     .btktsyzjpevueiiqpxe(
                        this.bxlmatrogqhhngijwkl.field_1724,
                        this.bxlmatrogqhhngijwkl.field_1687,
                        this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
                     )
                  && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_8786);
            }
         }
      } else {
         return false;
      }
   }

   private boolean bytuwlonxondifmypnq() {
      return this.sameScene()
         && this.bfymdghnhfybkvxctqm
         && this.bujuulysnwpvgiznhxq
            .btktsyzjpevueiiqpxe(
               this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
            )
         && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_8786);
   }

   private boolean buatzxdwfvltdntmxca() {
      return this.sameScene()
         && beoczkrztkeqinsydnn.bagcucvjsrtjjyvbiaa(this.bxbtyramwyxmvlmwllh)
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5765()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && !this.bepvmiokygtlutallbc()
         && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()
         && (!bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs() || this.bfsplpozvpdpryttges)
         && (
            !this.bgurehwjjikptklrpwb.btaomodwytqnozbssan(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687) || this.bfsplpozvpdpryttges
         )
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         && bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(this)
         && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bhbcikwzebpjqmihudx())
         && bbcajhubpjjjivgrnqs.bgrghgjujnnndswdext();
   }

   private boolean bepvmiokygtlutallbc() {
      if (!brrfswgehnjyvsidgjf.bobizisocmaoizclpec()
         && !briqjsvflebwnawlima.active()
         && !briqjsvflebwnawlima.bwpafkljuwyhygpojzm()
         && !briqjsvflebwnawlima.bgemblwshnypeptdttb()
         && !briqjsvflebwnawlima.bwjlffzemnhnupsisbb("HitWeb")
         && !briqjsvflebwnawlima.bfnkwwwhfdcyoszhmlh()
         && !com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb()
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && !brtrqdjaojhkiehriqq.bluacvgjigfvupdhwhz()
         && !com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq()
         && !barmyywqevseuzkmjfd.bsqmmbcjctbuskzmnlp()
         && !bvvjsfohvxmiundfxqx.bbtvrttvahvdqcervva()
         && !bygcbzhhqfasvdhrspw.bbtvrttvahvdqcervva()) {
         bdmvtagzavpyabgrtov var1 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
         bylqppvrivjcegolaag var2 = bylqppvrivjcegolaag.buotqjgwwzmqrrvmudm();
         bsnsgoscledcgljnroo var3 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
         return var1 != null && var1.bagwytfhleawkxnkliu()
            || var2 != null && var2.bfatqxrsgwaxcpapxre()
            || var3 != null && var3.blnkycjhotsdbmeggss() && var3.buwzispvqkjblldhina();
      } else {
         return true;
      }
   }

   private boolean bjbuqboszjjecjhwvtr(class_1657 var1) {
      return var1 != null
         && var1 != this.bxlmatrogqhhngijwkl.field_1724
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && var1.method_5805()
         && !var1.method_7325()
         && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1);
   }

   private boolean bupjcdexpmkvgzzrtxp(class_1657 var1) {
      return beoczkrztkeqinsydnn.bkctflqpmnptkckehdv(
         var1.method_23317(),
         var1.method_23321(),
         var1.method_5791(),
         this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
         this.bxlmatrogqhhngijwkl.field_1724.method_23321()
      );
   }

   private boolean bjqakxipjdoxnmcftxy() {
      return this.sameScene()
         && this.bjbuqboszjjecjhwvtr(this.target)
         && this.bfejtfwtmldhhbnbouj != null
         && this.bfejtfwtmldhhbnbouj.equals(this.target.method_5667())
         && this.bnjkymxzsqwvokfwlmj
            .bkctflqpmnptkckehdv(this.btabucjvfbrdmardktw(), this.target, this.target.method_5628(), this.bxlmatrogqhhngijwkl.field_1724.field_6012)
         && (!this.bsipwybrybzdrcymlry.bmwcsftxhkayxvxszyk() || this.bupjcdexpmkvgzzrtxp(this.target));
   }

   private Object bhbcikwzebpjqmihudx() {
      return this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
   }

   private beoczkrztkeqinsydnn.bfxqezogxjgsojjjzvw btabucjvfbrdmardktw() {
      return new beoczkrztkeqinsydnn.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bhbcikwzebpjqmihudx());
   }

   private boolean sameScene() {
      return this.bwhlpqkksquimlmqtfy != null && this.bwhlpqkksquimlmqtfy.same(this.btabucjvfbrdmardktw());
   }

   private void bsxubcxqdnuuobulofm() {
      if (this.bwhlpqkksquimlmqtfy != null && !this.sameScene() || com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         )
       {
         this.bgqhyogtvrvtytzjgoc();
      }
   }

   private void bkrwmxkezndscuxkzui() {
      this.target = null;
      this.bfejtfwtmldhhbnbouj = null;
      this.bposufbwkfhmxnxgkkz = null;
      this.bfqukfhlibgxxyqnnrw = this.bfsplpozvpdpryttges = false;
      this.bnjkymxzsqwvokfwlmj.bupjcdexpmkvgzzrtxp();
      this.bfnutuajeiqmrkjlxpo.bupjcdexpmkvgzzrtxp();
      bwhwfvluddzfkwwokop var1 = this.biitcyrefznlujeymqq;
      this.biitcyrefznlujeymqq = null;
      if (var1 != null) {
         var1.close();
      }
   }

   private void bijafzwxedklroiiikv() {
      this.bkrwmxkezndscuxkzui();
      if (this.bfymdghnhfybkvxctqm && this.sameScene() && this.bneussspyeyfhxzobce.bmwcsftxhkayxvxszyk()) {
         this.restorePending = true;
         this.brbxjsycimscrplzccr = this.bxlmatrogqhhngijwkl.field_1724.field_6012 + 8L;
      } else {
         this.bgqhyogtvrvtytzjgoc();
      }
   }

   private void btbnjswoadviabqrqup() {
      if (this.restorePending) {
         if (!this.sameScene()
            || com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
            || this.bxlmatrogqhhngijwkl.field_1724.field_6012 > this.brbxjsycimscrplzccr
            || !this.bujuulysnwpvgiznhxq
               .btktsyzjpevueiiqpxe(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
               )) {
            this.bgqhyogtvrvtytzjgoc();
         } else if (this.bxlmatrogqhhngijwkl.field_1755 == null
            && this.bxlmatrogqhhngijwkl.method_1569()
            && !this.bepvmiokygtlutallbc()
            && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
            && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bhbcikwzebpjqmihudx())
            && bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(this)) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var1 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("HitWeb")) {
               int var2 = this.bujuulysnwpvgiznhxq
                  .btewvctgzwuxdhjclwb(
                     this.bxlmatrogqhhngijwkl.field_1724,
                     this.bxlmatrogqhhngijwkl.field_1687,
                     this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
                  );
               if (var2 >= 0 && var2 != this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()) {
                  byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var2, "HitWeb");
                  this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var2);
               }
            }

            this.bgqhyogtvrvtytzjgoc();
         }
      }
   }

   private void bgqhyogtvrvtytzjgoc() {
      this.bkrwmxkezndscuxkzui();
      this.bujuulysnwpvgiznhxq.bupjcdexpmkvgzzrtxp();
      this.bfymdghnhfybkvxctqm = this.restorePending = false;
      this.bwhlpqkksquimlmqtfy = null;
      this.brbxjsycimscrplzccr = 0L;
      this.bxbtyramwyxmvlmwllh = 0;
      bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
   }

   private long bzjilivfzdlsvvufuma() {
      long var1 = this.bktiqjexuunjivuamsz.bftnhtyrririhlmzfns().hashCode();

      for (double var6 : new double[]{
         this.bfmtwyfyiykalzmsxfp.bhjfvyxsgudcgswdbor(),
         this.bhpqbwdqazlyetlrkla.bhjfvyxsgudcgswdbor(),
         this.bcsaarbywvdfhsejsmf.bhjfvyxsgudcgswdbor(),
         this.bfzeqsljkjasdnrswoy.bhjfvyxsgudcgswdbor(),
         this.bewcandxznpbobtmfqm.bhjfvyxsgudcgswdbor()
      }) {
         var1 = 31L * var1 + Double.doubleToLongBits(var6);
      }

      return 31L * var1
         + (this.bhzytqqjwqhbryjrurl.bmwcsftxhkayxvxszyk() ? 1 : 0)
         + (this.bsipwybrybzdrcymlry.bmwcsftxhkayxvxszyk() ? 2 : 0)
         + (this.bneussspyeyfhxzobce.bmwcsftxhkayxvxszyk() ? 4 : 0);
   }

   private void bguzchkgaerlcaaekld(String var1) {
      if (this.bqnbiylrpmvmojpwsff.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1705 != null) {
         long var2 = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         if (!var1.equals(this.bgunqpefsatwjsyaxyg) || var2 < this.boydvgwesphvxfzbnzq || var2 - this.boydvgwesphvxfzbnzq >= 40L) {
            if (this.boydvgwesphvxfzbnzq == Long.MIN_VALUE || var2 < this.boydvgwesphvxfzbnzq || var2 - this.boydvgwesphvxfzbnzq >= 20L) {
               this.bgunqpefsatwjsyaxyg = var1;
               this.boydvgwesphvxfzbnzq = var2;
               bpvzbdghigryjwcqbms.benumylyzzmtucdkghr(this.bxlmatrogqhhngijwkl, class_2561.method_43470("[HitWeb] " + var1));
            }
         }
      }
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.blnkycjhotsdbmeggss()
         && this.bfqukfhlibgxxyqnnrw
         && this.bposufbwkfhmxnxgkkz != null
         && this.bktiqjexuunjivuamsz.bzasaihdbjxonxhsoky("Silent")
         && this.sameScene()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6128()
         && this.bjqakxipjdoxnmcftxy()
         && !briqjsvflebwnawlima.active()
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(this);
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bposufbwkfhmxnxgkkz == null ? 0.0F : this.bposufbwkfhmxnxgkkz.yaw;
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.bposufbwkfhmxnxgkkz == null ? 0.0F : this.bposufbwkfhmxnxgkkz.pitch;
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 19;
   }

   private record bkctflqpmnptkckehdv(class_2338 destination, class_2338 support, class_2350 face, class_243 point, float yaw, float pitch) {
   }
}
