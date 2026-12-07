package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2480;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class bllkcguuenhxypmoyyg implements bmsiagvvqmtpsklemjm.benumylyzzmtucdkghr {
   private final class_310 brbxfwexaypxlbqqohj = class_310.method_1551();
   private final class_746 bplfoczjupwovytxklk;
   private final class_638 bwfwljemdqesyirrkid;
   private final Object bvxlodmhhbfnkbivxni;
   private final bmsiagvvqmtpsklemjm bshusujpuwklooxzlky;
   private final List<bytteyvhngibwugnnoe.bkctflqpmnptkckehdv> bvbaijwjvgnftwclywp;
   private final List<bllkcguuenhxypmoyyg.bkctflqpmnptkckehdv> bpwlvxswaxpbijqpgzm = new ArrayList();
   private final float bgqefdhllkrpijhrxrq;
   private final float bhtewsbwrjguqrvjucj;
   private float babrycqdpczfdwfyifr;
   private float bfubihgrpqvdtdyfcge;
   private boolean bnmqydwtmahqjfzicva;
   private boolean bbyqkpbgykuxfyclqxa = true;
   private int bdkcyvtfndylczspiqg;
   private long bnlhbgslghfkhryvykt;
   private long biyraszvztgrzvpbpxz;
   private final long buluzydzjeranczyjbw = bjjgvjuycdfylyejgkz.bjpheldrdrcfamecawf();
   private boolean bkzwulndgluqaiawdkl;
   private boolean bfrejjnuhqrstkwmqgs;
   private bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx bnyuyjycyvpzeracocp;
   private List<class_1799> bpilqehzvhmznlrdrxz = List.of();
   private String bnfiksxhvqhbkefhdec = "Checking nearby storage";

   public bllkcguuenhxypmoyyg(Predicate<class_2338> var1) {
      this(var1, bqxnpeqcjtzsnnivdcq.ALL);
   }

   public bllkcguuenhxypmoyyg(Predicate<class_2338> var1, bqxnpeqcjtzsnnivdcq var2) {
      this.bplfoczjupwovytxklk = this.brbxfwexaypxlbqqohj.field_1724;
      this.bwfwljemdqesyirrkid = this.brbxfwexaypxlbqqohj.field_1687;
      if (this.bplfoczjupwovytxklk != null
         && this.bwfwljemdqesyirrkid != null
         && this.brbxfwexaypxlbqqohj.method_1562() != null
         && this.brbxfwexaypxlbqqohj.field_1761 != null) {
         this.bvxlodmhhbfnkbivxni = this.brbxfwexaypxlbqqohj.method_1562().method_48296();
         this.bgqefdhllkrpijhrxrq = this.bplfoczjupwovytxklk.method_36454();
         this.bhtewsbwrjguqrvjucj = this.bplfoczjupwovytxklk.method_36455();
         this.bshusujpuwklooxzlky = new bmsiagvvqmtpsklemjm(this, this, this.bplfoczjupwovytxklk.method_31548().method_67532());
         ArrayList var3 = new ArrayList();
         HashSet var4 = new HashSet();
         class_2338 var5 = this.bplfoczjupwovytxklk.method_24515();

         for (class_2338 var7 : class_2338.method_10097(var5.method_10069(-12, -4, -12), var5.method_10069(12, 4, 12))) {
            if (var2.bpopunmxzqbtvbuzjmx() && this.bwfwljemdqesyirrkid.method_22340(var7) && var1.test(var7)) {
               boolean var8 = this.bwfwljemdqesyirrkid.method_8320(var7).method_26204() instanceof class_2480;
               if (var2.bghnyqmsipbfbcztnyh(var8)) {
                  bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var9 = bytteyvhngibwugnnoe.boqdqcsleionnxvtguc(var7);
                  if (var9 != null && (var9.partner() == null || var1.test(var9.partner())) && var4.add(bkctflqpmnptkckehdv(var9))) {
                     var3.add(var9);
                  }
               }
            }
         }

         var3.sort(
            Comparator.comparingDouble(
               var1x -> this.bplfoczjupwovytxklk
                  .method_5649(var1x.position().method_10263() + 0.5, var1x.position().method_10264() + 0.5, var1x.position().method_10260() + 0.5)
            )
         );
         this.bvbaijwjvgnftwclywp = List.copyOf(var3.subList(0, Math.min(24, var3.size())));
      } else {
         throw new IllegalStateException("Join a world before checking storage");
      }
   }

   private static String bkctflqpmnptkckehdv(bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var0) {
      long var1 = var0.position().method_10063();
      long var3 = var0.partner() == null ? var1 : var0.partner().method_10063();
      return Math.min(var1, var3) + ":" + Math.max(var1, var3);
   }

   public boolean bnyczljgrgrtfjswnvo() {
      return this.brbxfwexaypxlbqqohj.field_1724 == this.bplfoczjupwovytxklk
         && this.brbxfwexaypxlbqqohj.field_1687 == this.bwfwljemdqesyirrkid
         && this.brbxfwexaypxlbqqohj.method_1562() != null
         && this.brbxfwexaypxlbqqohj.method_1562().method_48296() == this.bvxlodmhhbfnkbivxni
         && this.brbxfwexaypxlbqqohj.field_1761 != null;
   }

   public boolean active() {
      return this.bbyqkpbgykuxfyclqxa;
   }

   public int bipvuizsyjqyokkkfax() {
      return this.bpwlvxswaxpbijqpgzm.size();
   }

   public int bdgijpuwaicbzdkdkjd() {
      return this.bvbaijwjvgnftwclywp.size();
   }

   public String status() {
      return this.bnfiksxhvqhbkefhdec;
   }

   public boolean bhwezstzghzqtclxwdc() {
      return this.bnyczljgrgrtfjswnvo() && this.bnyuyjycyvpzeracocp != null && bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx(this, this.bnyuyjycyvpzeracocp);
   }

   public void tick() {
      if (this.bbyqkpbgykuxfyclqxa) {
         if (!this.bnyczljgrgrtfjswnvo()) {
            this.bvndcteukjafoabmecx("Storage scan stopped after a context change");
         } else if (bjjgvjuycdfylyejgkz.bjpheldrdrcfamecawf() != this.buluzydzjeranczyjbw) {
            this.bvndcteukjafoabmecx("Storage scan stopped by external input");
         } else if (this.brbxfwexaypxlbqqohj.method_1569() && !this.brbxfwexaypxlbqqohj.method_1493()) {
            if (this.brbxfwexaypxlbqqohj.field_1724.method_31548().method_67532() == this.bshusujpuwklooxzlky.bavjubswhwkvrtoarqs()
               && !this.bplfoczjupwovytxklk.method_5715()
               && !this.bplfoczjupwovytxklk.method_6115()
               && this.bplfoczjupwovytxklk.field_6235 <= 0
               && !this.brbxfwexaypxlbqqohj.field_1690.field_1894.method_1434()
               && !this.brbxfwexaypxlbqqohj.field_1690.field_1881.method_1434()
               && !this.brbxfwexaypxlbqqohj.field_1690.field_1913.method_1434()
               && !this.brbxfwexaypxlbqqohj.field_1690.field_1849.method_1434()
               && !this.brbxfwexaypxlbqqohj.field_1690.field_1903.method_1434()) {
               if (!this.bnmqydwtmahqjfzicva
                  || !(Math.abs(class_3532.method_15393(this.bplfoczjupwovytxklk.method_36454() - this.babrycqdpczfdwfyifr)) > 2.0F)
                     && !(Math.abs(this.bplfoczjupwovytxklk.method_36455() - this.bfubihgrpqvdtdyfcge) > 2.0F)) {
                  if (com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()) {
                     this.bvndcteukjafoabmecx("Storage scan yielded to inventory protection");
                  } else if (!bmqmfqogakvudmvtccj.bqyxddazzmwxujpdztu(this)) {
                     this.bvndcteukjafoabmecx("Nearby storage not checked: another job is active");
                  } else if (this.brbxfwexaypxlbqqohj.field_1755 != null && !this.bhwezstzghzqtclxwdc()) {
                     this.bvndcteukjafoabmecx("Storage scan stopped by another screen");
                  } else if (this.bfrejjnuhqrstkwmqgs && !this.bhwezstzghzqtclxwdc()) {
                     this.bvndcteukjafoabmecx("Storage scan stopped after the container closed");
                  } else if (!bzjtgsqmhfsoakmwffy.bvpbavapeyrjuwbhusa() && this.bnyuyjycyvpzeracocp == null) {
                     this.bnfiksxhvqhbkefhdec = "Waiting for the previous native container response";
                     if (this.bnlhbgslghfkhryvykt == 0L) {
                        this.bnlhbgslghfkhryvykt = System.nanoTime();
                     }

                     if (System.nanoTime() - this.bnlhbgslghfkhryvykt > 2500000000L) {
                        this.bvndcteukjafoabmecx("Storage check paused: a native response is still pending");
                     }
                  } else if (this.bdkcyvtfndylczspiqg >= this.bvbaijwjvgnftwclywp.size()) {
                     this.baslxqtbkepyphpwjjd();
                  } else {
                     bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var1 = (bytteyvhngibwugnnoe.bkctflqpmnptkckehdv)this.bvbaijwjvgnftwclywp
                        .get(this.bdkcyvtfndylczspiqg);
                     this.bnfiksxhvqhbkefhdec = "Checking nearby storage " + (this.bdkcyvtfndylczspiqg + 1) + "/" + this.bvbaijwjvgnftwclywp.size();
                     if (!this.benumylyzzmtucdkghr(var1)) {
                        this.bsnowosthidiawgedkk();
                     } else {
                        if (this.bnlhbgslghfkhryvykt == 0L) {
                           this.bnlhbgslghfkhryvykt = System.nanoTime();
                        }

                        if (System.nanoTime() - this.bnlhbgslghfkhryvykt > 2500000000L) {
                           this.bvndcteukjafoabmecx("Storage check timed out. Retry Scan when the response arrives.");
                        } else {
                           if (this.bnyuyjycyvpzeracocp == null) {
                              this.bnyuyjycyvpzeracocp = bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr(this, "builder-stock:" + bkctflqpmnptkckehdv(var1));
                           }

                           bzjtgsqmhfsoakmwffy.bfxqezogxjgsojjjzvw var2 = bzjtgsqmhfsoakmwffy.bsxubcxqdnuuobulofm(this, this.bnyuyjycyvpzeracocp);
                           if (this.bhwezstzghzqtclxwdc()) {
                              this.bfrejjnuhqrstkwmqgs = true;
                           }

                           if (var2 == null) {
                              if (!this.bhwezstzghzqtclxwdc()) {
                                 if (this.bkzwulndgluqaiawdkl) {
                                    if (bzjtgsqmhfsoakmwffy.bfxqezogxjgsojjjzvw(this, this.bnyuyjycyvpzeracocp)) {
                                       this.bsnowosthidiawgedkk();
                                    }
                                 } else if (this.bplfoczjupwovytxklk.field_7512 != this.bplfoczjupwovytxklk.field_7498) {
                                    this.bvndcteukjafoabmecx("An unrelated container is open");
                                 } else {
                                    bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var6 = this.bshusujpuwklooxzlky.bcudvbdttacvnqiwvuu(var1.position());
                                    this.bkzwulndgluqaiawdkl = bzjtgsqmhfsoakmwffy.bkctflqpmnptkckehdv(this, this.bnyuyjycyvpzeracocp);
                                    if (!this.bkzwulndgluqaiawdkl
                                       && (
                                          var6.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT
                                             || var6.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED
                                       )) {
                                       this.bsnowosthidiawgedkk();
                                    }
                                 }
                              }
                           } else if (var2.carried().method_7960() && var2.slots().size() == var1.slots() + 36 && (var1.slots() == 27 || var1.slots() == 54)) {
                              HashMap var3 = new HashMap();

                              for (int var4 = 0; var4 < var1.slots(); var4++) {
                                 class_1799 var5 = (class_1799)var2.slots().get(var4);
                                 if (!var5.method_7960() && class_1799.method_31577(var5, new class_1799(var5.method_7909()))) {
                                    bttayomqqdisfawluxa.bkctflqpmnptkckehdv(var3, bmsiagvvqmtpsklemjm.bkqwgsrictoqtiazwbn(var5), var5.method_7947());
                                 }
                              }

                              this.bpwlvxswaxpbijqpgzm.add(new bllkcguuenhxypmoyyg.bkctflqpmnptkckehdv(var1, Map.copyOf(var3), System.nanoTime()));
                              this.bsnowosthidiawgedkk();
                           } else {
                              this.bsnowosthidiawgedkk();
                           }
                        }
                     }
                  }
               } else {
                  this.bnmqydwtmahqjfzicva = false;
                  this.bvndcteukjafoabmecx("Storage scan stopped by manual look");
               }
            } else {
               this.bvndcteukjafoabmecx("Storage scan stopped by manual input");
            }
         } else {
            this.bvndcteukjafoabmecx("Storage scan paused after focus loss");
         }
      }
   }

   private boolean benumylyzzmtucdkghr(bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var1) {
      bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var2 = bytteyvhngibwugnnoe.boqdqcsleionnxvtguc(var1.position());
      return var2 != null
         && var2.chunk() == var1.chunk()
         && var2.entity() == var1.entity()
         && bvfdkggjqddsjbfwtoe.bgwhwihbukxgcmfkmlw(var1.state(), var2.state())
         && var2.slots() == var1.slots()
         && Objects.equals(var2.partner(), var1.partner())
         && var2.partnerEntity() == var1.partnerEntity();
   }

   private void bsnowosthidiawgedkk() {
      this.bbjkkoyihbwasrviumr();
      bzjtgsqmhfsoakmwffy.bxqegnymqbwnrqvpjqo(this);
      this.bnyuyjycyvpzeracocp = null;
      this.bnlhbgslghfkhryvykt = 0L;
      this.bdkcyvtfndylczspiqg++;
      this.bkzwulndgluqaiawdkl = this.bfrejjnuhqrstkwmqgs = false;
   }

   private void bbjkkoyihbwasrviumr() {
      if (bjjgvjuycdfylyejgkz.bjpheldrdrcfamecawf() == this.buluzydzjeranczyjbw
         && this.bhwezstzghzqtclxwdc()
         && this.bplfoczjupwovytxklk.field_7512.method_34255().method_7960()) {
         bjjgvjuycdfylyejgkz.boinvkweauyqhdjqlpb();
      }
   }

   private void baslxqtbkepyphpwjjd() {
      this.bbjkkoyihbwasrviumr();
      bzjtgsqmhfsoakmwffy.bxqegnymqbwnrqvpjqo(this);
      bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
      this.bbyqkpbgykuxfyclqxa = false;
      this.biyraszvztgrzvpbpxz = System.nanoTime();
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < 36; var2++) {
         var1.add(this.bplfoczjupwovytxklk.method_31548().method_5438(var2).method_7972());
      }

      this.bpilqehzvhmznlrdrxz = List.copyOf(var1);
      this.bfogcorciqittywcpiy();
      this.bnfiksxhvqhbkefhdec = "Nearby storage checked: " + this.bpwlvxswaxpbijqpgzm.size() + "/" + this.bvbaijwjvgnftwclywp.size();
   }

   public void bvndcteukjafoabmecx(String var1) {
      if (this.bnyczljgrgrtfjswnvo()) {
         this.bbjkkoyihbwasrviumr();
      }

      bzjtgsqmhfsoakmwffy.bxqegnymqbwnrqvpjqo(this);
      bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
      this.bbyqkpbgykuxfyclqxa = false;
      this.biyraszvztgrzvpbpxz = 0L;
      this.bpilqehzvhmznlrdrxz = List.of();
      this.bpwlvxswaxpbijqpgzm.clear();
      this.bfogcorciqittywcpiy();
      this.bnfiksxhvqhbkefhdec = var1;
   }

   public Map<String, Integer> counts() {
      if (this.bnyczljgrgrtfjswnvo()
         && bjjgvjuycdfylyejgkz.bjpheldrdrcfamecawf() == this.buluzydzjeranczyjbw
         && !this.bbyqkpbgykuxfyclqxa
         && this.biyraszvztgrzvpbpxz != 0L
         && this.bpilqehzvhmznlrdrxz.size() == 36) {
         for (int var1 = 0; var1 < 36; var1++) {
            class_1799 var2 = (class_1799)this.bpilqehzvhmznlrdrxz.get(var1);
            class_1799 var3 = this.bplfoczjupwovytxklk.method_31548().method_5438(var1);
            if (var2.method_7947() != var3.method_7947() || !class_1799.method_31577(var2, var3)) {
               return Map.of();
            }
         }

         HashMap var4 = new HashMap();

         for (bllkcguuenhxypmoyyg.bkctflqpmnptkckehdv var6 : this.bpwlvxswaxpbijqpgzm) {
            if (System.nanoTime() - var6.receivedAt() <= 30000000000L && this.benumylyzzmtucdkghr(var6.source())) {
               var6.items().forEach((var1x, var2x) -> bttayomqqdisfawluxa.bkctflqpmnptkckehdv(var4, var1x, var2x));
            }
         }

         return Map.copyOf(var4);
      } else {
         return Map.of();
      }
   }

   private void bfogcorciqittywcpiy() {
      if (this.bnmqydwtmahqjfzicva && this.bnyczljgrgrtfjswnvo()) {
         this.bplfoczjupwovytxklk.method_36456(this.bgqefdhllkrpijhrxrq);
         this.bplfoczjupwovytxklk.method_36457(this.bhtewsbwrjguqrvjucj);
      }

      this.bnmqydwtmahqjfzicva = false;
   }

   @Override
   public void bowcxqfcmiqxuqqpbbc(float var1, float var2) {
      this.babrycqdpczfdwfyifr = var1;
      this.bfubihgrpqvdtdyfcge = var2;
      this.bnmqydwtmahqjfzicva = true;
      this.bplfoczjupwovytxklk.method_36456(var1);
      this.bplfoczjupwovytxklk.method_36457(var2);
   }

   @Override
   public void bxanmmhnpahbrczmxmt(boolean var1) {
   }

   @Override
   public boolean buyqnnfipfccvsmjvwp(class_2338 var1) {
      return false;
   }

   @Override
   public boolean btaykxshdwqketntxcm(class_2338 var1) {
      return false;
   }

   @Override
   public void bkctflqpmnptkckehdv(class_2338 var1, class_2680 var2, class_2680 var3, boolean var4) {
      throw new IllegalStateException("The stock scanner cannot place blocks");
   }

   private record bkctflqpmnptkckehdv(bytteyvhngibwugnnoe.bkctflqpmnptkckehdv source, Map<String, Integer> items, long receivedAt) {
   }
}
