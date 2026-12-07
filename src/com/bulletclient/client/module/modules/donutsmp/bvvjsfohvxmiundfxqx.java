package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd;
import com.bulletclient.client.module.modules.combat.bdmvtagzavpyabgrtov;
import com.bulletclient.client.module.modules.combat.bsnsgoscledcgljnroo;
import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.module.modules.combat.bygcbzhhqfasvdhrspw;
import com.bulletclient.client.module.modules.combat.bylqppvrivjcegolaag;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bceidagvmxdbokscogo;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bkaofnzgxkgroplfqym;
import com.bulletclient.client.util.bmqmfqogakvudmvtccj;
import com.bulletclient.client.util.bnmlgijgupuufsboknr;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.brktlxcunnwfrfvxsef;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import com.bulletclient.client.util.bshxgnxuijttnwgyqct;
import com.bulletclient.client.util.bsyfbbcmziiejvzepzp;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import com.bulletclient.client.util.bxqaqxbggecehklvviz;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import com.bulletclient.client.util.bzymntlblsnqldtneim;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_2404;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2960;
import net.minecraft.class_3486;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_7923;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bvvjsfohvxmiundfxqx extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan {
   private static bvvjsfohvxmiundfxqx bojopyfcqxoqimahkru;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw brcspklldbehrletxtf = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Liquid Mode", "Water Cobweb", "Water Cobweb", "Lava Cobweb", "Both", "Water", "Lava")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmxmecpbwnengvwdeuj = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Drain Mode", "Bucket", "Bucket", "Block", "Both")
   );
   private final com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm bmgjruqrjtpakoxtluv = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm(
         "Drain Blocks",
         "obsidian",
         "crying_obsidian",
         "stone",
         "cobblestone",
         "dirt",
         "netherrack",
         "andesite",
         "diorite",
         "granite",
         "deepslate",
         "cobbled_deepslate",
         "tuff",
         "calcite",
         "blackstone",
         "basalt",
         "end_stone",
         "sandstone",
         "terracotta"
      ),
      () -> !this.bmxmecpbwnengvwdeuj.bzasaihdbjxonxhsoky("Bucket")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bsglggozzkzgarrdjim = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Rotation Mode", "Legit", "Silent", "Legit")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnopptorndgniagcwdm = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Strength", 50.0, 1.0, 100.0, true)
   );
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz baneurqawiibnojsvdq = this.add(
      new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Switch Delay", 55.0, 60.0, 0.0, 300.0, true, 5.0)
   );
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bvpfliympbizuggosly = this.add(
      new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Use Delay", 10.0, 25.0, 0.0, 500.0, true, 5.0)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bchwqvpjlvwtibfcslr = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Switch Back", true)
   );
   private final bshxgnxuijttnwgyqct bulccifvlghhxvbeqep = new bshxgnxuijttnwgyqct();
   private bwggljqxrjtwdzgzmrt bofxukirfmzsiyfzsok = new bwggljqxrjtwdzgzmrt();
   private final bsyfbbcmziiejvzepzp.bfxqezogxjgsojjjzvw bisoriteqwpkfjojpmm = new bsyfbbcmziiejvzepzp.bfxqezogxjgsojjjzvw();
   private Object bjusblpmrpgggbdmrzy;
   private Object bssjifcbliuubueddkh;
   private class_638 bhycbvmsjclzqlyrmmk;
   private bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bnbuavbinuhtijkrzbp;
   private bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bcfccloljqvasgcmtat;
   private Object blgqsmttdwtaixifwem;
   private Object blpumtabryjrdvjowpa;
   private boolean byglwcvvkzwalxfmerr;
   private boolean bzcahrocwpkcwwbbqdp;
   private class_1799[] bjfcnlezzjgaceugael;
   private class_1799[] btqenrkksqwezogblui;
   private int bihcwfczkbkhifebmoo;
   private boolean byonqnhqpqmshiecgju;
   private long bqemobromqmdsxtgssv = -1L;
   private long bkzjsvsmqjbqessbidv;
   private long bvxzkxsybixlzkvsqun;
   private long bfigijzzocpeyigfoby;
   private long bmztdihrhytconnzqwg;
   private long bwofpwpbqcxkmwpykaj;
   private boolean bfymdghnhfybkvxctqm;
   private boolean restorePending;
   private boolean bfsplpozvpdpryttges;
   private boolean bbhlmbbcbasbxfeunsv;
   private int bxklmytwrpalgbthcir = -1;
   private int bsxtxolnkjluxtobkbw;
   private int bbkiurvmzwtxhyvfqrq;
   private class_2338 burcnqlndvqzsuzhhee;
   private float bpbckjnjkmjpfubpxwx;
   private float bqmydyyvhqqepkjvrfx;
   private String byiyhjbvnvgiutusiql = "";
   private String bnfiksxhvqhbkefhdec = "Ready";

   public bvvjsfohvxmiundfxqx() {
      super(
         "AutoDrain",
         "Drains liquid sources in your private local world with a bucket or safe solid block",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.UNAUDITED
      );
      this.bmgjruqrjtpakoxtluv.bsyfbbcmziiejvzepzp(true);
      bojopyfcqxoqimahkru = this;
      btaomodwytqnozbssan.bkctflqpmnptkckehdv(this);
   }

   public static bvvjsfohvxmiundfxqx bcdbmwljwetuvaxhkho() {
      return bojopyfcqxoqimahkru;
   }

   public static boolean bobizisocmaoizclpec() {
      bvvjsfohvxmiundfxqx var0 = bojopyfcqxoqimahkru;
      if (var0 != null && brktlxcunnwfrfvxsef.boqdqcsleionnxvtguc(var0.bxlmatrogqhhngijwkl) && var0.sameScene()) {
         long var1 = System.nanoTime();
         boolean var3 = var0.bfymdghnhfybkvxctqm
            && (
               var0.restorePending
                  ? !bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr(var1, var0.bvxzkxsybixlzkvsqun, 2000000000L)
                  : !bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr(var1, var0.bkzjsvsmqjbqessbidv, 8000000000L)
            );
         return var0.bfsplpozvpdpryttges || var3 || var0.bisoriteqwpkfjojpmm.bbwfveiccignqpgaccn() && !var0.bisoriteqwpkfjojpmm.bwtmjyoodldjlwlvais(var1);
      } else {
         return false;
      }
   }

   public static void btewvctgzwuxdhjclwb() {
      if (bojopyfcqxoqimahkru != null) {
         bojopyfcqxoqimahkru.bgqhyogtvrvtytzjgoc();
      }
   }

   @Override
   public boolean blnkycjhotsdbmeggss() {
      return brktlxcunnwfrfvxsef.boqdqcsleionnxvtguc(this.bxlmatrogqhhngijwkl) && super.blnkycjhotsdbmeggss();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bnfiksxhvqhbkefhdec;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bgqhyogtvrvtytzjgoc();
      if (!brktlxcunnwfrfvxsef.boqdqcsleionnxvtguc(this.bxlmatrogqhhngijwkl)) {
         this.bnfiksxhvqhbkefhdec = "Private local world only";
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      if (!brktlxcunnwfrfvxsef.boqdqcsleionnxvtguc(this.bxlmatrogqhhngijwkl)) {
         this.bgqhyogtvrvtytzjgoc();
      } else {
         this.bnpqnsujpczjpagmjbj();
         this.btfdkxzhsyypjxsiccz();
         if (!this.restorePending || com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
            this.bgqhyogtvrvtytzjgoc();
         }
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.method_18854()) {
         if (!brktlxcunnwfrfvxsef.boqdqcsleionnxvtguc(this.bxlmatrogqhhngijwkl)) {
            this.bgqhyogtvrvtytzjgoc();
            this.bnfiksxhvqhbkefhdec = "Private local world only";
         } else {
            this.bsxubcxqdnuuobulofm();
            if (!this.blnkycjhotsdbmeggss()
               || !this.sameScene()
               || com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
               this.bgqhyogtvrvtytzjgoc();
            } else if (this.bujarrxxprymthbvsmd()) {
               this.bbhopexoqipdmbibyna();
            } else {
               if (!this.byiyhjbvnvgiutusiql.equals(this.stamp())) {
                  this.bnpqnsujpczjpagmjbj();
                  this.byiyhjbvnvgiutusiql = this.stamp();
               }

               this.bvnhtydzpvzmjcoiayt();
               if (!this.bbhlmbbcbasbxfeunsv || System.nanoTime() - this.bwofpwpbqcxkmwpykaj >= 0L) {
                  if (this.bmjghhekunulqzlslkm()) {
                     this.bnpqnsujpczjpagmjbj();
                     this.bnfiksxhvqhbkefhdec = "Preparation expired";
                  } else if (!this.bisoriteqwpkfjojpmm.bbwfveiccignqpgaccn() && !this.restorePending && this.buatzxdwfvltdntmxca()) {
                     if (this.bnbuavbinuhtijkrzbp != null && !this.bkctflqpmnptkckehdv(this.bnbuavbinuhtijkrzbp)) {
                        this.bnpqnsujpczjpagmjbj();
                     }

                     if (this.bnbuavbinuhtijkrzbp == null) {
                        this.bdndwhzelngydzcuzxg();
                     }

                     if (this.bnbuavbinuhtijkrzbp != null && bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this)) {
                        this.bxyuidkxzlflezkhphi();
                     }
                  }
               }
            }
         }
      }
   }

   public void bhdgvqetsdzqplrfmnx() {
      if (this.bxlmatrogqhhngijwkl.method_18854()) {
         if (!brktlxcunnwfrfvxsef.boqdqcsleionnxvtguc(this.bxlmatrogqhhngijwkl)) {
            this.bgqhyogtvrvtytzjgoc();
            this.bnfiksxhvqhbkefhdec = "Private local world only";
         } else if (!this.blnkycjhotsdbmeggss() && !this.restorePending) {
            this.bgqhyogtvrvtytzjgoc();
         } else {
            this.bsxubcxqdnuuobulofm();
            if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
               this.bgqhyogtvrvtytzjgoc();
            } else if (this.bujarrxxprymthbvsmd()) {
               this.bbhopexoqipdmbibyna();
            } else {
               if (this.bmjghhekunulqzlslkm()) {
                  this.bnpqnsujpczjpagmjbj();
                  this.bnfiksxhvqhbkefhdec = "Preparation expired";
               }

               if (this.restorePending) {
                  this.restore();
               } else if (this.blnkycjhotsdbmeggss() && this.sameScene()) {
                  if (!this.byiyhjbvnvgiutusiql.equals(this.stamp())) {
                     this.bnpqnsujpczjpagmjbj();
                     this.byiyhjbvnvgiutusiql = this.stamp();
                  } else if (!this.bisoriteqwpkfjojpmm.bbwfveiccignqpgaccn()
                     && this.bnbuavbinuhtijkrzbp != null
                     && this.bkctflqpmnptkckehdv(this.bnbuavbinuhtijkrzbp)
                     && this.buatzxdwfvltdntmxca()) {
                     if (this.bxlmatrogqhhngijwkl instanceof bzymntlblsnqldtneim var1 && var1.autoDrain$rightClickDelay() <= 0) {
                        if (!this.bbhlmbbcbasbxfeunsv || System.nanoTime() - this.bwofpwpbqcxkmwpykaj >= 0L) {
                           if (this.bnbuavbinuhtijkrzbp.bucket() && !this.bucesqkqtpivjgfahau(this.bnbuavbinuhtijkrzbp.slot())) {
                              this.bnfiksxhvqhbkefhdec = "Free an inventory slot for a filled bucket";
                              if (!this.byonqnhqpqmshiecgju) {
                                 this.bxlmatrogqhhngijwkl
                                    .field_1724
                                    .method_7353(class_2561.method_43470("[AutoDrain] Free one inventory slot for a filled bucket."), false);
                                 this.byonqnhqpqmshiecgju = true;
                              }

                              this.bnpqnsujpczjpagmjbj();
                           } else {
                              this.byonqnhqpqmshiecgju = false;
                              if (bmqmfqogakvudmvtccj.bqyxddazzmwxujpdztu(this)) {
                                 try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var15 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AutoDrain")) {
                                    if (!this.bvqziwfgbabgwuczhuw()) {
                                       this.bnpqnsujpczjpagmjbj();
                                       return;
                                    }

                                    long var3 = System.nanoTime();
                                    if (bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr(var3, this.bkzjsvsmqjbqessbidv, this.bfigijzzocpeyigfoby)
                                       && (!this.bbhlmbbcbasbxfeunsv || var3 - this.bwofpwpbqcxkmwpykaj >= 0L)) {
                                       bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var5 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
                                       class_3965 var6 = this.bnbuavbinuhtijkrzbp.bucket() ? this.brtrqdjaojhkiehriqq(var5) : this.bgwhwihbukxgcmfkmlw(var5);
                                       bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv var7 = new bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv(
                                          this.blnkycjhotsdbmeggss(),
                                          this.sameScene(),
                                          this.bpylqfadwypxolmlpqj(),
                                          this.bxlmatrogqhhngijwkl.field_1755 == null && this.bxlmatrogqhhngijwkl.method_1569(),
                                          this.manualIdle(),
                                          this.bqsipbrffdppvqmsonu(),
                                          this.bytuwlonxondifmypnq(),
                                          var1.autoDrain$rightClickDelay() == 0
                                             && !this.bxlmatrogqhhngijwkl
                                                .field_1724
                                                .method_7357()
                                                .method_7904(this.bxlmatrogqhhngijwkl.field_1724.method_6047()),
                                          this.benumylyzzmtucdkghr(var5),
                                          var6 != null,
                                          this.safeOffhand(),
                                          !this.bisoriteqwpkfjojpmm.bbwfveiccignqpgaccn()
                                       );
                                       if (!var7.permitsUse()) {
                                          return;
                                       }

                                       if (this.bsglggozzkzgarrdjim.bzasaihdbjxonxhsoky("Silent")) {
                                          try (bkaofnzgxkgroplfqym var8 = this.bnbuavbinuhtijkrzbp.bucket()
                                                ? bkaofnzgxkgroplfqym.bkctflqpmnptkckehdv(this, class_1268.field_5808)
                                                : bkaofnzgxkgroplfqym.benumylyzzmtucdkghr(this, class_1268.field_5808)) {
                                             if (var8.ready() && var5 == bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs()) {
                                                this.bkctflqpmnptkckehdv(var1, var6, var5, var8);
                                                return;
                                             }
                                          }
                                       } else if (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null && var5 == bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs()) {
                                          this.bkctflqpmnptkckehdv(var1, var6, var5, null);
                                          return;
                                       }

                                       return;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  this.bnpqnsujpczjpagmjbj();
               }
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(bzymntlblsnqldtneim var1, class_3965 var2, bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var3, bkaofnzgxkgroplfqym var4) {
      if (this.buatzxdwfvltdntmxca()
         && this.safeOffhand()
         && this.bytuwlonxondifmypnq()
         && this.bkctflqpmnptkckehdv(this.bnbuavbinuhtijkrzbp)
         && this.benumylyzzmtucdkghr(var3)
         && var3 == bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs()
         && var1.autoDrain$rightClickDelay() == 0
         && (this.bnbuavbinuhtijkrzbp.bucket() ? this.brtrqdjaojhkiehriqq(var3) : this.bgwhwihbukxgcmfkmlw(var3)) != null) {
         if (var4 != null && !this.bnbuavbinuhtijkrzbp.bucket() || this.bqvfnbleutdmpguxhqn(var3)) {
            boolean var5 = this.bnbuavbinuhtijkrzbp.bucket();
            if (!var5 || this.bucesqkqtpivjgfahau(this.bnbuavbinuhtijkrzbp.slot())) {
               long var6 = bceidagvmxdbokscogo.bsxubcxqdnuuobulofm(this.bhycbvmsjclzqlyrmmk, this.bnbuavbinuhtijkrzbp.source());
               if (var6 >= 0L) {
                  this.bfsplpozvpdpryttges = true;
                  this.bcfccloljqvasgcmtat = this.bnbuavbinuhtijkrzbp;
                  this.blgqsmttdwtaixifwem = this.bxlmatrogqhhngijwkl.method_1562();
                  this.blpumtabryjrdvjowpa = this.bxlmatrogqhhngijwkl.field_1724.field_7512;
                  this.bzcahrocwpkcwwbbqdp = this.bxlmatrogqhhngijwkl.field_1724.method_31549().field_7477;
                  this.byglwcvvkzwalxfmerr = false;
                  if (var5) {
                     this.bjfcnlezzjgaceugael = new class_1799[36];
                     this.btqenrkksqwezogblui = new class_1799[36];

                     for (int var8 = 0; var8 < 36; var8++) {
                        this.bjfcnlezzjgaceugael[var8] = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var8).method_7972();
                     }

                     this.bihcwfczkbkhifebmoo = this.bjfcnlezzjgaceugael[this.bcfccloljqvasgcmtat.slot()].method_7947();
                  }

                  this.bqemobromqmdsxtgssv = var6;
                  this.bisoriteqwpkfjojpmm.bogltrkimytylbnqqve(System.nanoTime());
                  this.bofxukirfmzsiyfzsok.bowcxqfcmiqxuqqpbbc(this.bxlmatrogqhhngijwkl.field_1724, this.bhycbvmsjclzqlyrmmk);
                  class_239 var17 = this.bxlmatrogqhhngijwkl.field_1765;

                  try {
                     this.bxlmatrogqhhngijwkl.field_1765 = var2;
                     if (var5) {
                        try {
                           this.bxlmatrogqhhngijwkl.field_1761.method_2919(this.bxlmatrogqhhngijwkl.field_1724, class_1268.field_5808);
                        } finally {
                           var1.autoDrain$rightClickDelay(4);
                        }
                     } else {
                        var1.autoDrain$startUseItem();
                     }

                     if (var4 != null) {
                        var4.beppmhnazakghhpwses();
                     }

                     this.bnfiksxhvqhbkefhdec = "Waiting for received source result";
                  } finally {
                     this.bxlmatrogqhhngijwkl.field_1765 = var17;
                     this.bfsplpozvpdpryttges = false;
                     this.bnbuavbinuhtijkrzbp = null;
                     if (!var5) {
                        this.bxhjeeqjiwyydpgiedq();
                     }
                  }
               }
            }
         }
      }
   }

   private void bvnhtydzpvzmjcoiayt() {
      if (this.bisoriteqwpkfjojpmm.bbwfveiccignqpgaccn() && this.bcfccloljqvasgcmtat != null) {
         if (this.sameScene()
            && this.bxlmatrogqhhngijwkl.field_1755 == null
            && this.bxlmatrogqhhngijwkl.method_1562() == this.blgqsmttdwtaixifwem
            && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.blpumtabryjrdvjowpa
            && (!this.bfymdghnhfybkvxctqm || this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == this.bxklmytwrpalgbthcir)) {
            if (this.bprnrggxkjavxdbroxw(this.bcfccloljqvasgcmtat.source()) != this.bcfccloljqvasgcmtat.chunk()) {
               this.btfdkxzhsyypjxsiccz();
               this.bnpqnsujpczjpagmjbj();
               this.bnfiksxhvqhbkefhdec = "Source chunk changed";
            } else {
               class_2680 var1 = bceidagvmxdbokscogo.bkctflqpmnptkckehdv(this.bhycbvmsjclzqlyrmmk, this.bcfccloljqvasgcmtat.source(), this.bqemobromqmdsxtgssv);
               boolean var2 = var1 != null && !bduerghvnfxovuowvek(var1);
               boolean var3 = var1 != null && !var2;
               boolean var4 = var2 && (!this.bcfccloljqvasgcmtat.bucket() || this.bzcahrocwpkcwwbbqdp || this.byglwcvvkzwalxfmerr);
               if (this.bisoriteqwpkfjojpmm.bziigdqomabhegwdmdh(var4 || var3)) {
                  this.btfdkxzhsyypjxsiccz();
                  this.bwofpwpbqcxkmwpykaj = System.nanoTime() + (var2 ? this.bmztdihrhytconnzqwg : 1000000000L);
                  this.bbhlmbbcbasbxfeunsv = true;
                  this.bnfiksxhvqhbkefhdec = var2 ? "Source result received" : "Server kept source; waiting before retry";
                  bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
                  this.burcnqlndvqzsuzhhee = null;
                  this.bxhjeeqjiwyydpgiedq();
               } else if (this.bisoriteqwpkfjojpmm.bwtmjyoodldjlwlvais(System.nanoTime())) {
                  this.btfdkxzhsyypjxsiccz();
                  this.bxhjeeqjiwyydpgiedq();
                  this.burcnqlndvqzsuzhhee = null;
                  this.bwofpwpbqcxkmwpykaj = System.nanoTime() + 1000000000L;
                  this.bbhlmbbcbasbxfeunsv = true;
                  this.bnfiksxhvqhbkefhdec = "No received result; retry paused";
               }
            }
         } else {
            this.btfdkxzhsyypjxsiccz();
            this.bnbuavbinuhtijkrzbp = null;
            this.bmbuiwatpyugcusuodv();
            this.bnfiksxhvqhbkefhdec = "Action context changed";
         }
      }
   }

   private boolean bqvdvpmbaqjnapcphxm(Object var1) {
      return this.bxlmatrogqhhngijwkl.method_18854()
         && this.blnkycjhotsdbmeggss()
         && this.sameScene()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bisoriteqwpkfjojpmm.bbwfveiccignqpgaccn()
         && this.bcfccloljqvasgcmtat != null
         && this.bcfccloljqvasgcmtat.bucket()
         && var1 == this.blgqsmttdwtaixifwem
         && var1 == this.bxlmatrogqhhngijwkl.method_1562()
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.blpumtabryjrdvjowpa
         && this.bxlmatrogqhhngijwkl.field_1724.field_7498 == this.blpumtabryjrdvjowpa
         && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == this.bxklmytwrpalgbthcir;
   }

   public void bkctflqpmnptkckehdv(Object var1, int var2, int var3, class_1799 var4) {
      if (this.bqvdvpmbaqjnapcphxm(var1)) {
         int var5 = var2 == -2 ? var3 : (var2 == 0 ? (var3 >= 36 && var3 < 45 ? var3 - 36 : (var3 >= 9 && var3 < 36 ? var3 : -1)) : -1);
         this.benumylyzzmtucdkghr(var5, var4);
      }
   }

   public void benumylyzzmtucdkghr(Object var1, int var2, class_1799 var3) {
      if (this.bqvdvpmbaqjnapcphxm(var1)) {
         this.benumylyzzmtucdkghr(var2, var3);
      }
   }

   public void bkctflqpmnptkckehdv(Object var1, int var2, List<class_1799> var3) {
      if (this.bqvdvpmbaqjnapcphxm(var1) && var2 == 0 && var3 != null) {
         for (int var4 = 0; var4 < 36; var4++) {
            int var5 = var4 < 9 ? 36 + var4 : var4;
            if (var5 < var3.size()) {
               class_1799 var6 = (class_1799)var3.get(var5);
               this.btqenrkksqwezogblui[var4] = var6 == null ? null : var6.method_7972();
            }
         }

         this.byglwcvvkzwalxfmerr = this.bukfskfqvdcyahgdxun();
      }
   }

   private void benumylyzzmtucdkghr(int var1, class_1799 var2) {
      if (this.btqenrkksqwezogblui != null && var1 >= 0 && var1 < this.btqenrkksqwezogblui.length) {
         this.btqenrkksqwezogblui[var1] = var2 == null ? null : var2.method_7972();
         this.byglwcvvkzwalxfmerr = this.bukfskfqvdcyahgdxun();
      }
   }

   private boolean bukfskfqvdcyahgdxun() {
      class_1799 var1 = this.btqenrkksqwezogblui[this.bcfccloljqvasgcmtat.slot()];
      if (this.bihcwfczkbkhifebmoo <= 1) {
         return this.buyqnnfipfccvsmjvwp(var1);
      } else if (var1 != null
         && var1.method_7947() == this.bihcwfczkbkhifebmoo - 1
         && class_1799.method_31577(var1, this.bjfcnlezzjgaceugael[this.bcfccloljqvasgcmtat.slot()])) {
         for (int var2 = 0; var2 < 36; var2++) {
            class_1799 var3 = this.btqenrkksqwezogblui[var2];
            if (this.bjfcnlezzjgaceugael[var2].method_7960() && this.buyqnnfipfccvsmjvwp(var3) && var3.method_7947() == 1) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean bucesqkqtpivjgfahau(int var1) {
      class_1799 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1);
      if (!this.bxlmatrogqhhngijwkl.field_1724.method_31549().field_7477 && var2.method_31574(class_1802.field_8550) && var2.method_7947() > 1) {
         for (int var3 = 0; var3 < 36; var3++) {
            if (this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3).method_7960()) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private boolean buyqnnfipfccvsmjvwp(class_1799 var1) {
      return var1 != null
         && !var1.method_7960()
         && var1.method_31574(
            this.bcfccloljqvasgcmtat.initial().method_26227().method_15767(class_3486.field_15518) ? class_1802.field_8187 : class_1802.field_8705
         );
   }

   private void bdndwhzelngydzcuzxg() {
      double var1 = this.bkligjpjfgtkmmgqslp();
      int var3 = bsyfbbcmziiejvzepzp.boqdqcsleionnxvtguc(var1);
      class_2338 var4 = class_2338.method_49638(this.bxlmatrogqhhngijwkl.field_1724.method_33571());
      if (var3 != 0) {
         if (!var4.equals(this.burcnqlndvqzsuzhhee) || var3 != this.bbkiurvmzwtxhyvfqrq) {
            this.burcnqlndvqzsuzhhee = var4;
            this.bbkiurvmzwtxhyvfqrq = var3;
            this.bsxtxolnkjluxtobkbw = 0;
         }

         int var5 = var3 * 2 + 1;
         int var6 = var5 * var5 * var5;
         bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr var7 = new bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr(1024);
         int var8 = 0;

         for (int var9 = 0; var9 < 256 && var7.byviptctimltojxntnq() > 0; var9++) {
            int var10 = this.bsxtxolnkjluxtobkbw++;
            if (this.bsxtxolnkjluxtobkbw >= var6) {
               this.bsxtxolnkjluxtobkbw = 0;
            }

            class_2338 var11 = this.burcnqlndvqzsuzhhee.method_10069(var10 % var5 - var3, var10 / var5 % var5 - var3, var10 / (var5 * var5) - var3);
            class_2818 var12 = this.bprnrggxkjavxdbroxw(var11);
            if (var12 != null
               && !this.bhycbvmsjclzqlyrmmk.method_31606(var11)
               && !(this.bxlmatrogqhhngijwkl.field_1724.method_33571().method_1025(class_243.method_24953(var11)) > var1 * var1)) {
               if (!var7.bjqebmtiszaxvmkawpg()) {
                  return;
               }

               class_2680 var13 = var12.method_8320(var11);
               if (this.barmyywqevseuzkmjfd(var13)) {
                  if (this.brueluwwxltkwjnkolt() && var7.byviptctimltojxntnq() == 0) {
                     this.bsxtxolnkjluxtobkbw = var10;
                     return;
                  }

                  if (this.bkctflqpmnptkckehdv(var11, var7)) {
                     bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var14 = this.bkctflqpmnptkckehdv(var11, var12, var13, var7);
                     if (var14 != null) {
                        this.bnbuavbinuhtijkrzbp = var14;
                        this.bnfiksxhvqhbkefhdec = var14.bucket() ? "Preparing empty bucket" : "Preparing safe block";
                        return;
                     }

                     if (++var8 >= 4) {
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_2338 var1, class_2818 var2, class_2680 var3, bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr var4
   ) {
      if (!this.bmxmecpbwnengvwdeuj.bzasaihdbjxonxhsoky("Block")) {
         int var5 = this.bvdpwmeksstpuskuqac(true);
         if (var5 >= 0 && this.bkctflqpmnptkckehdv(var1, class_243.method_24953(var1), true, var4)) {
            return new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var1.method_10062(), var2, var3, true, var5, null, class_243.method_24953(var1));
         }
      }

      if (!this.bmxmecpbwnengvwdeuj.bzasaihdbjxonxhsoky("Bucket")) {
         int var16 = this.bvdpwmeksstpuskuqac(false);
         if (var16 < 0 || !var3.method_45474()) {
            return null;
         }

         for (class_2350 var9 : class_2350.values()) {
            class_2338 var10 = var1.method_10093(var9.method_10153());
            class_2818 var11 = this.bprnrggxkjavxdbroxw(var10);
            if (var11 != null) {
               if (!var4.bjqebmtiszaxvmkawpg()) {
                  return null;
               }

               class_2680 var12 = var11.method_8320(var10);
               if (bqvfnbleutdmpguxhqn(var12.method_26204()) && var12.method_26227().method_15769()) {
                  bxqaqxbggecehklvviz var13 = new bxqaqxbggecehklvviz(this.bhycbvmsjclzqlyrmmk, var4);
                  if (var12.method_26206(var13, var10, var9) && var13.complete()) {
                     class_243 var14 = class_243.method_24953(var10)
                        .method_1031(var9.method_10148() * 0.5, var9.method_10164() * 0.5, var9.method_10165() * 0.5);
                     class_3965 var15 = new class_3965(var14, var9, var10, false);
                     if (this.bkctflqpmnptkckehdv(var10, var14, false, var4, var9)) {
                        return new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var1.method_10062(), var2, var3, false, var16, var15, var14);
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private boolean bkctflqpmnptkckehdv(class_2338 var1, class_243 var2, boolean var3, bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr var4, class_2350... var5) {
      class_243 var6 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();
      class_243 var7 = var2.method_1020(var6);
      if (!(var7.method_1027() <= 1.0E-6) && !(var7.method_1027() > this.bkligjpjfgtkmmgqslp() * this.bkligjpjfgtkmmgqslp())) {
         bxqaqxbggecehklvviz var8 = new bxqaqxbggecehklvviz(this.bhycbvmsjclzqlyrmmk, var4);
         class_3965 var9 = var8.method_17742(
            new class_3959(
               var6,
               var6.method_1019(var7.method_1029().method_1021(this.bkligjpjfgtkmmgqslp())),
               class_3960.field_17559,
               var3 ? class_242.field_1345 : class_242.field_1348,
               this.bxlmatrogqhhngijwkl.field_1724
            )
         );
         return var8.complete()
            && var9.method_17783() == class_240.field_1332
            && var9.method_17777().equals(var1)
            && (var5.length == 0 || var9.method_17780() == var5[0]);
      } else {
         return false;
      }
   }

   private class_3965 bgwhwihbukxgcmfkmlw(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1) {
      if (this.benumylyzzmtucdkghr(var1) && this.bnbuavbinuhtijkrzbp != null) {
         class_243 var2 = new class_243(var1.x(), var1.y() + var1.eyeHeight(), var1.z());
         class_243 var3 = var2.method_1019(class_243.method_1030(var1.pitch(), var1.yaw()).method_1021(this.bkligjpjfgtkmmgqslp()));
         bxqaqxbggecehklvviz var4 = new bxqaqxbggecehklvviz(this.bhycbvmsjclzqlyrmmk);
         class_3965 var5 = var4.method_17742(
            new class_3959(
               var2,
               var3,
               class_3960.field_17559,
               this.bnbuavbinuhtijkrzbp.bucket() ? class_242.field_1345 : class_242.field_1348,
               this.bxlmatrogqhhngijwkl.field_1724
            )
         );
         if (!var4.complete() || var5.method_17783() != class_240.field_1332) {
            return null;
         } else if (!this.bnbuavbinuhtijkrzbp.bucket()) {
            return var5.method_17777().equals(this.bnbuavbinuhtijkrzbp.support().method_17777())
                  && var5.method_17780() == this.bnbuavbinuhtijkrzbp.support().method_17780()
               ? var5
               : null;
         } else {
            return !var5.method_17777().equals(this.bnbuavbinuhtijkrzbp.source())
               ? null
               : class_3965.method_17778(var3, var5.method_17780(), class_2338.method_49638(var3));
         }
      } else {
         return null;
      }
   }

   private class_3965 brtrqdjaojhkiehriqq(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1) {
      if (this.benumylyzzmtucdkghr(var1) && this.bnbuavbinuhtijkrzbp != null && this.bnbuavbinuhtijkrzbp.bucket()) {
         float var2 = this.bsglggozzkzgarrdjim.bzasaihdbjxonxhsoky("Silent") ? this.bpbckjnjkmjpfubpxwx : this.bxlmatrogqhhngijwkl.field_1724.method_36454();
         float var3 = this.bsglggozzkzgarrdjim.bzasaihdbjxonxhsoky("Silent") ? this.bqmydyyvhqqepkjvrfx : this.bxlmatrogqhhngijwkl.field_1724.method_36455();
         class_243 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();
         class_243 var5 = var4.method_1019(class_243.method_1030(var3, var2).method_1021(this.bkligjpjfgtkmmgqslp()));
         bxqaqxbggecehklvviz var6 = new bxqaqxbggecehklvviz(this.bhycbvmsjclzqlyrmmk);
         class_3965 var7 = var6.method_17742(new class_3959(var4, var5, class_3960.field_17559, class_242.field_1345, this.bxlmatrogqhhngijwkl.field_1724));
         return var6.complete() && var7.method_17783() == class_240.field_1332 && var7.method_17777().equals(this.bnbuavbinuhtijkrzbp.source())
            ? class_3965.method_17778(var5, var7.method_17780(), class_2338.method_49638(var5))
            : null;
      } else {
         return null;
      }
   }

   private boolean bqvfnbleutdmpguxhqn(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1) {
      if (this.benumylyzzmtucdkghr(var1)
         && this.bnbuavbinuhtijkrzbp != null
         && Float.isFinite(this.bxlmatrogqhhngijwkl.field_1724.method_36454())
         && Float.isFinite(this.bxlmatrogqhhngijwkl.field_1724.method_36455())) {
         class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();
         class_243 var3 = var2.method_1019(
            class_243.method_1030(this.bxlmatrogqhhngijwkl.field_1724.method_36455(), this.bxlmatrogqhhngijwkl.field_1724.method_36454())
               .method_1021(this.bkligjpjfgtkmmgqslp())
         );
         bxqaqxbggecehklvviz var4 = new bxqaqxbggecehklvviz(this.bhycbvmsjclzqlyrmmk);
         class_3965 var5 = var4.method_17742(
            new class_3959(
               var2,
               var3,
               class_3960.field_17559,
               this.bnbuavbinuhtijkrzbp.bucket() ? class_242.field_1345 : class_242.field_1348,
               this.bxlmatrogqhhngijwkl.field_1724
            )
         );
         if (var4.complete() && var5.method_17783() == class_240.field_1332) {
            return this.bnbuavbinuhtijkrzbp.bucket()
               ? var5.method_17777().equals(this.bnbuavbinuhtijkrzbp.source())
               : var5.method_17777().equals(this.bnbuavbinuhtijkrzbp.support().method_17777())
                  && var5.method_17780() == this.bnbuavbinuhtijkrzbp.support().method_17780();
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void bxyuidkxzlflezkhphi() {
      if (brktlxcunnwfrfvxsef.boqdqcsleionnxvtguc(this.bxlmatrogqhhngijwkl) && this.bnbuavbinuhtijkrzbp != null) {
         class_243 var1 = this.bnbuavbinuhtijkrzbp.aim().method_1020(this.bxlmatrogqhhngijwkl.field_1724.method_33571());
         float var2 = (float)Math.toDegrees(Math.atan2(var1.field_1350, var1.field_1352)) - 90.0F;
         float var3 = (float)(-Math.toDegrees(Math.atan2(var1.field_1351, Math.sqrt(var1.field_1352 * var1.field_1352 + var1.field_1350 * var1.field_1350))));
         if (this.bsglggozzkzgarrdjim.bzasaihdbjxonxhsoky("Silent")) {
            this.bpbckjnjkmjpfubpxwx = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(
               bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv(this.bpbckjnjkmjpfubpxwx, var2, this.bnopptorndgniagcwdm.bhjfvyxsgudcgswdbor(), true)
            );
            this.bqmydyyvhqqepkjvrfx = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(
               bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv(this.bqmydyyvhqqepkjvrfx, var3, this.bnopptorndgniagcwdm.bhjfvyxsgudcgswdbor(), false)
            );
         } else {
            this.bxlmatrogqhhngijwkl
               .field_1724
               .method_36456(
                  bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv(
                     this.bxlmatrogqhhngijwkl.field_1724.method_36454(), var2, this.bnopptorndgniagcwdm.bhjfvyxsgudcgswdbor(), true
                  )
               );
            this.bxlmatrogqhhngijwkl
               .field_1724
               .method_36457(
                  bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv(
                     this.bxlmatrogqhhngijwkl.field_1724.method_36455(), var3, this.bnopptorndgniagcwdm.bhjfvyxsgudcgswdbor(), false
                  )
               );
         }
      }
   }

   private boolean bvqziwfgbabgwuczhuw() {
      if (this.bfymdghnhfybkvxctqm) {
         return this.bytuwlonxondifmypnq();
      } else if (this.bnbuavbinuhtijkrzbp != null
         && this.benumylyzzmtucdkghr(
            this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(this.bnbuavbinuhtijkrzbp.slot()), this.bnbuavbinuhtijkrzbp.bucket()
         )) {
         int var1 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
         this.bulccifvlghhxvbeqep.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bhycbvmsjclzqlyrmmk, var1, this.bnbuavbinuhtijkrzbp.slot());
         this.bfymdghnhfybkvxctqm = true;
         this.bxklmytwrpalgbthcir = this.bnbuavbinuhtijkrzbp.slot();
         this.bkzjsvsmqjbqessbidv = System.nanoTime();
         this.bfigijzzocpeyigfoby = bsyfbbcmziiejvzepzp.bqvfnbleutdmpguxhqn(
            this.baneurqawiibnojsvdq.bssqwvmfvyzmqkwuelc(), this.baneurqawiibnojsvdq.bvxiifkhmtbttqinsio(), 300.0, Math.random()
         );
         this.bmztdihrhytconnzqwg = bsyfbbcmziiejvzepzp.bqvfnbleutdmpguxhqn(
            this.bvpfliympbizuggosly.bssqwvmfvyzmqkwuelc(), this.bvpfliympbizuggosly.bvxiifkhmtbttqinsio(), 500.0, Math.random()
         );
         this.bpbckjnjkmjpfubpxwx = bdouxrpiozhfqfxdiem.bwleoywiofjzywbxvum();
         this.bqmydyyvhqqepkjvrfx = bdouxrpiozhfqfxdiem.bjbxqmevnksivfxyfda();
         if (var1 != this.bxklmytwrpalgbthcir) {
            byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bhycbvmsjclzqlyrmmk, this.bxklmytwrpalgbthcir, "AutoDrain");
            this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(this.bxklmytwrpalgbthcir);
         }

         return this.bytuwlonxondifmypnq();
      } else {
         return false;
      }
   }

   private boolean bytuwlonxondifmypnq() {
      return this.bnbuavbinuhtijkrzbp != null
         && this.bfymdghnhfybkvxctqm
         && this.sameScene()
         && this.bulccifvlghhxvbeqep
            .btktsyzjpevueiiqpxe(
               this.bxlmatrogqhhngijwkl.field_1724, this.bhycbvmsjclzqlyrmmk, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
            )
         && this.bxklmytwrpalgbthcir == this.bnbuavbinuhtijkrzbp.slot()
         && this.benumylyzzmtucdkghr(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), this.bnbuavbinuhtijkrzbp.bucket());
   }

   private int bvdpwmeksstpuskuqac(boolean var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         if (this.benumylyzzmtucdkghr(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2), var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static boolean btaykxshdwqketntxcm(class_1799 var0) {
      return !var0.method_7960() && class_1799.method_31577(var0, new class_1799(var0.method_7909()));
   }

   private boolean benumylyzzmtucdkghr(class_1799 var1, boolean var2) {
      if (!btaykxshdwqketntxcm(var1)) {
         return false;
      } else if (var2) {
         return var1.method_31574(class_1802.field_8550);
      } else {
         class_2960 var3 = class_7923.field_41178.method_10221(var1.method_7909());
         return var3 != null
            && var1.method_7909() instanceof class_1747 var4
            && bqvfnbleutdmpguxhqn(var4.method_7711())
            && this.bmgjruqrjtpakoxtluv.bxchgglfuquhpchhwhf(var3.method_12832());
      }
   }

   private boolean safeOffhand() {
      if (this.bnbuavbinuhtijkrzbp != null && this.bnbuavbinuhtijkrzbp.bucket()) {
         return true;
      } else {
         class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6079();
         return var1.method_7960() || var1.method_31574(class_1802.field_8288) && btaykxshdwqketntxcm(var1);
      }
   }

   private static boolean bqvfnbleutdmpguxhqn(class_2248 var0) {
      return var0 == class_2246.field_10540
         || var0 == class_2246.field_22423
         || var0 == class_2246.field_10340
         || var0 == class_2246.field_10445
         || var0 == class_2246.field_10566
         || var0 == class_2246.field_10515
         || var0 == class_2246.field_10115
         || var0 == class_2246.field_10508
         || var0 == class_2246.field_10474
         || var0 == class_2246.field_28888
         || var0 == class_2246.field_29031
         || var0 == class_2246.field_27165
         || var0 == class_2246.field_27114
         || var0 == class_2246.field_23869
         || var0 == class_2246.field_22091
         || var0 == class_2246.field_10471
         || var0 == class_2246.field_9979
         || var0 == class_2246.field_10415;
   }

   private static boolean bduerghvnfxovuowvek(class_2680 var0) {
      return var0.method_26204() instanceof class_2404 && var0.method_26227().method_15771()
         ? var0.method_26227().method_15767(class_3486.field_15517) || var0.method_26227().method_15767(class_3486.field_15518)
         : false;
   }

   private boolean barmyywqevseuzkmjfd(class_2680 var1) {
      return !bduerghvnfxovuowvek(var1)
         ? false
         : (
                  this.brcspklldbehrletxtf.bzasaihdbjxonxhsoky("Both")
                     || this.brcspklldbehrletxtf.bzasaihdbjxonxhsoky("Water")
                     || this.brcspklldbehrletxtf.bzasaihdbjxonxhsoky("Water Cobweb")
               )
               && var1.method_26227().method_15767(class_3486.field_15517)
            || (
                  this.brcspklldbehrletxtf.bzasaihdbjxonxhsoky("Both")
                     || this.brcspklldbehrletxtf.bzasaihdbjxonxhsoky("Lava")
                     || this.brcspklldbehrletxtf.bzasaihdbjxonxhsoky("Lava Cobweb")
               )
               && var1.method_26227().method_15767(class_3486.field_15518);
   }

   private boolean brueluwwxltkwjnkolt() {
      return this.brcspklldbehrletxtf.bzasaihdbjxonxhsoky("Water Cobweb") || this.brcspklldbehrletxtf.bzasaihdbjxonxhsoky("Lava Cobweb");
   }

   private boolean bkctflqpmnptkckehdv(class_2338 var1, bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr var2) {
      if (!this.brueluwwxltkwjnkolt()) {
         return true;
      } else {
         class_2338 var3 = var1.method_10074();
         class_2818 var4 = this.bprnrggxkjavxdbroxw(var3);
         return var4 != null && !this.bhycbvmsjclzqlyrmmk.method_31606(var3) && (var2 == null || var2.bjqebmtiszaxvmkawpg())
            ? var4.method_8320(var3).method_27852(class_2246.field_10343)
            : false;
      }
   }

   private class_2818 bprnrggxkjavxdbroxw(class_2338 var1) {
      return this.bhycbvmsjclzqlyrmmk.method_2935().method_2857(var1.method_10263() >> 4, var1.method_10260() >> 4, class_2806.field_12803, false);
   }

   private boolean bkctflqpmnptkckehdv(bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var1) {
      if (var1 != null && this.sameScene() && this.bprnrggxkjavxdbroxw(var1.source()) == var1.chunk()) {
         class_2680 var2 = var1.chunk().method_8320(var1.source());
         if (!var2.equals(var1.initial())
            || !this.barmyywqevseuzkmjfd(var2)
            || !this.bkctflqpmnptkckehdv(var1.source(), null)
            || this.bxlmatrogqhhngijwkl.field_1724.method_33571().method_1025(var1.aim()) > this.bkligjpjfgtkmmgqslp() * this.bkligjpjfgtkmmgqslp()) {
            return false;
         } else if (var1.bucket()) {
            return !this.bmxmecpbwnengvwdeuj.bzasaihdbjxonxhsoky("Block");
         } else {
            class_2818 var3 = this.bprnrggxkjavxdbroxw(var1.support().method_17777());
            if (var3 != null && !this.bmxmecpbwnengvwdeuj.bzasaihdbjxonxhsoky("Bucket")) {
               class_2680 var4 = var3.method_8320(var1.support().method_17777());
               return bqvfnbleutdmpguxhqn(var4.method_26204()) && var4.method_26227().method_15769();
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private double bkligjpjfgtkmmgqslp() {
      double var1 = this.bxlmatrogqhhngijwkl.field_1724 == null ? 0.0 : this.bxlmatrogqhhngijwkl.field_1724.method_55754();
      return Double.isFinite(var1) ? Math.max(0.0, Math.min(6.0, var1 - 0.05)) : 0.0;
   }

   private boolean benumylyzzmtucdkghr(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1) {
      return this.sameScene()
         && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
            var1,
            this.bssjifcbliuubueddkh,
            this.bjusblpmrpgggbdmrzy,
            this.bhycbvmsjclzqlyrmmk,
            this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
            this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
            this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
            this.bxlmatrogqhhngijwkl.field_1724.method_5751()
         );
   }

   private boolean bpylqfadwypxolmlpqj() {
      return this.sameScene()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5765()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6128();
   }

   private boolean manualIdle() {
      return !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_3144()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434();
   }

   private boolean buatzxdwfvltdntmxca() {
      return brktlxcunnwfrfvxsef.boqdqcsleionnxvtguc(this.bxlmatrogqhhngijwkl)
         && this.sameScene()
         && this.blnkycjhotsdbmeggss()
         && this.bpylqfadwypxolmlpqj()
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()
         && this.manualIdle()
         && this.bqsipbrffdppvqmsonu()
         && (!bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs() || this.bfsplpozvpdpryttges)
         && (!this.bofxukirfmzsiyfzsok.btaomodwytqnozbssan(this.bxlmatrogqhhngijwkl.field_1724, this.bhycbvmsjclzqlyrmmk) || this.bfsplpozvpdpryttges)
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bhycbvmsjclzqlyrmmk, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         && bbcajhubpjjjivgrnqs.bgrghgjujnnndswdext();
   }

   private boolean bqsipbrffdppvqmsonu() {
      com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var1 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      if (var1 != null && var1.blnkycjhotsdbmeggss()) {
         return false;
      } else if (this.sameScene()
         && !this.bujarrxxprymthbvsmd()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && !brrfswgehnjyvsidgjf.bobizisocmaoizclpec()
         && !com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()
         && !briqjsvflebwnawlima.active()
         && !briqjsvflebwnawlima.bwpafkljuwyhygpojzm()
         && !briqjsvflebwnawlima.bgemblwshnypeptdttb()
         && !briqjsvflebwnawlima.bfnkwwwhfdcyoszhmlh()
         && !com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb()
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && !com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bluacvgjigfvupdhwhz()
         && !com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq()
         && !barmyywqevseuzkmjfd.bsqmmbcjctbuskzmnlp()
         && !com.bulletclient.client.module.modules.combat.bvvjsfohvxmiundfxqx.bbtvrttvahvdqcervva()
         && !bygcbzhhqfasvdhrspw.bbtvrttvahvdqcervva()
         && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()
         && bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(this)
         && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(this.bxlmatrogqhhngijwkl.field_1724, this.bhycbvmsjclzqlyrmmk, this.bssjifcbliuubueddkh)) {
         bdmvtagzavpyabgrtov var2 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
         bylqppvrivjcegolaag var3 = bylqppvrivjcegolaag.buotqjgwwzmqrrvmudm();
         bsnsgoscledcgljnroo var4 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
         return (var2 == null || !var2.bagwytfhleawkxnkliu())
            && (var3 == null || !var3.bfatqxrsgwaxcpapxre())
            && (var4 == null || !var4.blnkycjhotsdbmeggss() || !var4.buwzispvqkjblldhina());
      } else {
         return false;
      }
   }

   private void restore() {
      if (!brktlxcunnwfrfvxsef.boqdqcsleionnxvtguc(this.bxlmatrogqhhngijwkl)) {
         this.bgqhyogtvrvtytzjgoc();
      } else if (bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr(System.nanoTime(), this.bvxzkxsybixlzkvsqun, 2000000000L)) {
         this.bokasixbejnklqzddai();
         bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
         this.bnfiksxhvqhbkefhdec = "Restore skipped after boundary wait";
      } else if (!this.sameScene()
         || !this.bfymdghnhfybkvxctqm
         || this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() != this.bxklmytwrpalgbthcir
         || this.bxlmatrogqhhngijwkl.field_1755 != null) {
         this.bokasixbejnklqzddai();
      } else if (this.bpylqfadwypxolmlpqj() && this.manualIdle() && this.bqsipbrffdppvqmsonu() && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()) {
         try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var1 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AutoDrain")) {
            int var2 = this.bulccifvlghhxvbeqep
               .btewvctgzwuxdhjclwb(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bhycbvmsjclzqlyrmmk, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
               );
            if (var2 >= 0 && var2 < 9 && var2 != this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()) {
               byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bhycbvmsjclzqlyrmmk, var2, "AutoDrain");
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var2);
            }
         }

         this.bokasixbejnklqzddai();
      }
   }

   private void bokasixbejnklqzddai() {
      this.bmbuiwatpyugcusuodv();
      if (!this.blnkycjhotsdbmeggss()) {
         this.bgqhyogtvrvtytzjgoc();
      }
   }

   private boolean bmjghhekunulqzlslkm() {
      return this.bfymdghnhfybkvxctqm
         && !this.restorePending
         && !this.bisoriteqwpkfjojpmm.bbwfveiccignqpgaccn()
         && bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr(System.nanoTime(), this.bkzjsvsmqjbqessbidv, 8000000000L);
   }

   private void bxhjeeqjiwyydpgiedq() {
      if (this.bfymdghnhfybkvxctqm && this.bchwqvpjlvwtibfcslr.bmwcsftxhkayxvxszyk()) {
         if (!this.restorePending) {
            this.bvxzkxsybixlzkvsqun = System.nanoTime();
         }

         this.restorePending = true;
      } else {
         this.bmbuiwatpyugcusuodv();
      }
   }

   private void bmbuiwatpyugcusuodv() {
      this.bulccifvlghhxvbeqep.bupjcdexpmkvgzzrtxp();
      this.bfymdghnhfybkvxctqm = this.restorePending = false;
      this.bxklmytwrpalgbthcir = -1;
      this.bvxzkxsybixlzkvsqun = 0L;
   }

   private void bnpqnsujpczjpagmjbj() {
      this.bnbuavbinuhtijkrzbp = null;
      this.burcnqlndvqzsuzhhee = null;
      bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
      this.bxhjeeqjiwyydpgiedq();
   }

   private void btfdkxzhsyypjxsiccz() {
      if (this.bcfccloljqvasgcmtat != null && this.bhycbvmsjclzqlyrmmk != null && this.bqemobromqmdsxtgssv >= 0L) {
         bceidagvmxdbokscogo.benumylyzzmtucdkghr(this.bhycbvmsjclzqlyrmmk, this.bcfccloljqvasgcmtat.source(), this.bqemobromqmdsxtgssv);
      }

      this.bcfccloljqvasgcmtat = null;
      this.blgqsmttdwtaixifwem = this.blpumtabryjrdvjowpa = null;
      this.byglwcvvkzwalxfmerr = this.bzcahrocwpkcwwbbqdp = false;
      this.bjfcnlezzjgaceugael = this.btqenrkksqwezogblui = null;
      this.bihcwfczkbkhifebmoo = 0;
      this.bqemobromqmdsxtgssv = -1L;
      this.bisoriteqwpkfjojpmm.bupjcdexpmkvgzzrtxp();
      bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
   }

   private boolean bujarrxxprymthbvsmd() {
      com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv var1 = com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
      return var1 != null && var1.bokmuatvkkcujorshaq();
   }

   private void bbhopexoqipdmbibyna() {
      this.btfdkxzhsyypjxsiccz();
      this.bnbuavbinuhtijkrzbp = null;
      this.bmbuiwatpyugcusuodv();
      this.burcnqlndvqzsuzhhee = null;
      if (!this.blnkycjhotsdbmeggss()) {
         this.bgqhyogtvrvtytzjgoc();
      }

      this.bnfiksxhvqhbkefhdec = "Yielding to AutoMLG";
   }

   private Object bhbcikwzebpjqmihudx() {
      return this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
   }

   private boolean sameScene() {
      return this.bjusblpmrpgggbdmrzy != null
         && this.bjusblpmrpgggbdmrzy == this.bxlmatrogqhhngijwkl.field_1724
         && this.bhycbvmsjclzqlyrmmk == this.bxlmatrogqhhngijwkl.field_1687
         && this.bssjifcbliuubueddkh != null
         && this.bssjifcbliuubueddkh == this.bhbcikwzebpjqmihudx();
   }

   private void bsxubcxqdnuuobulofm() {
      if (this.bjusblpmrpgggbdmrzy != this.bxlmatrogqhhngijwkl.field_1724
         || this.bhycbvmsjclzqlyrmmk != this.bxlmatrogqhhngijwkl.field_1687
         || this.bssjifcbliuubueddkh != this.bhbcikwzebpjqmihudx()) {
         this.bgqhyogtvrvtytzjgoc();
         this.bjusblpmrpgggbdmrzy = this.bxlmatrogqhhngijwkl.field_1724;
         this.bhycbvmsjclzqlyrmmk = this.bxlmatrogqhhngijwkl.field_1687;
         this.bssjifcbliuubueddkh = this.bhbcikwzebpjqmihudx();
         this.byiyhjbvnvgiutusiql = this.stamp();
      }
   }

   private void bgqhyogtvrvtytzjgoc() {
      this.btfdkxzhsyypjxsiccz();
      this.bnbuavbinuhtijkrzbp = null;
      this.bmbuiwatpyugcusuodv();
      this.bofxukirfmzsiyfzsok = new bwggljqxrjtwdzgzmrt();
      this.bfsplpozvpdpryttges = this.bbhlmbbcbasbxfeunsv = false;
      this.bjusblpmrpgggbdmrzy = this.bssjifcbliuubueddkh = null;
      this.bhycbvmsjclzqlyrmmk = null;
      this.burcnqlndvqzsuzhhee = null;
      this.bsxtxolnkjluxtobkbw = 0;
      this.bwofpwpbqcxkmwpykaj = 0L;
      this.byonqnhqpqmshiecgju = false;
      this.bnfiksxhvqhbkefhdec = "Ready";
   }

   private String stamp() {
      return this.brcspklldbehrletxtf.bftnhtyrririhlmzfns()
         + ":"
         + this.bmxmecpbwnengvwdeuj.bftnhtyrririhlmzfns()
         + ":"
         + this.bsglggozzkzgarrdjim.bftnhtyrririhlmzfns()
         + ":"
         + this.bnopptorndgniagcwdm.bhjfvyxsgudcgswdbor()
         + ":"
         + this.baneurqawiibnojsvdq.bssqwvmfvyzmqkwuelc()
         + ":"
         + this.baneurqawiibnojsvdq.bvxiifkhmtbttqinsio()
         + ":"
         + this.bvpfliympbizuggosly.bssqwvmfvyzmqkwuelc()
         + ":"
         + this.bvpfliympbizuggosly.bvxiifkhmtbttqinsio()
         + ":"
         + this.bchwqvpjlvwtibfcslr.bmwcsftxhkayxvxszyk()
         + ":"
         + this.bmgjruqrjtpakoxtluv.bfiabldqeypceaupexb().hashCode();
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.bsglggozzkzgarrdjim.bzasaihdbjxonxhsoky("Silent")
         && this.blnkycjhotsdbmeggss()
         && this.bnbuavbinuhtijkrzbp != null
         && (!this.bisoriteqwpkfjojpmm.bbwfveiccignqpgaccn() || this.bfsplpozvpdpryttges)
         && this.bfymdghnhfybkvxctqm
         && this.buatzxdwfvltdntmxca()
         && bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this);
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bpbckjnjkmjpfubpxwx;
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.bqmydyyvhqqepkjvrfx;
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 15;
   }

   private record bkctflqpmnptkckehdv(class_2338 source, class_2818 chunk, class_2680 initial, boolean bucket, int slot, class_3965 support, class_243 aim) {
   }
}
