package com.bulletclient.client.util;

import com.bulletclient.client.mixin.BlockItemPlacementAccessor;
import java.lang.System.Logger.Level;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1675;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2402;
import net.minecraft.class_243;
import net.minecraft.class_247;
import net.minecraft.class_2480;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2769;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3489;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_9304;
import net.minecraft.class_9334;
import net.minecraft.class_1269.class_9859;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bmsiagvvqmtpsklemjm {
   private static final Set<String> bzoonmcvkjwbruxrgus = Set.of("age", "distance", "powered", "triggered", "enabled", "instrument", "in_wall", "bottom");
   private static final Set<String> bveoglxhukgaeovitae = Set.of("shape", "north", "south", "east", "west", "up", "down");
   private static final Map<String, class_1792> bvqiejzylpczhrrieoc = new HashMap();
   private static final Map<String, class_2248> btyiwsnqduedggqwyiy = new HashMap();
   private final class_310 blssftptyxxcvjdsatm = class_310.method_1551();
   private final Object biqvtjzjoaxrjjjaazt;
   private final Object bpadmeeywgyfafdxycz;
   private final class_746 bdprbmnmgjuoggvwzjo;
   private final class_638 bifgtrungwwbqkvrggm;
   private final bmsiagvvqmtpsklemjm.benumylyzzmtucdkghr bctsxyccjukfrrnbyxr;
   private final int bdpdnrxfewpufxhvtaw;
   private final int byrrfhsubaizpfwjpdk;
   private int bqonzdutbxjacowroxo;
   private long bilkwtmedmanflnbzpo;
   private long bvxjujdvjjzcxingmde = 200000000L;
   private long bioepenvjreupaenmsp = 8000000000L;
   private bmsiagvvqmtpsklemjm.bsxubcxqdnuuobulofm bgtrsebynanivyezcwl;
   private long blpgmkbulaztgxseawo;
   private bmsiagvvqmtpsklemjm.brtrqdjaojhkiehriqq bskdkaelnkiwehstmwt;
   private bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bbwlnzvpkwvtbdnymxk;
   private String bwfxehtljzlczopahvw = "";
   private long bnytgblzfbnkfzgralp = -1L;
   private int bjsaborvpncpphthdcg;
   private class_2338 bxmehwrksqdsynazelu;
   private class_243 bpwhzxogjjpsrywoayh;

   public bmsiagvvqmtpsklemjm(Object var1, bmsiagvvqmtpsklemjm.benumylyzzmtucdkghr var2, int var3) {
      if (this.blssftptyxxcvjdsatm != null
         && this.blssftptyxxcvjdsatm.field_1724 != null
         && this.blssftptyxxcvjdsatm.field_1687 != null
         && this.blssftptyxxcvjdsatm.method_1562() != null
         && var3 >= 0
         && var3 <= 8) {
         this.biqvtjzjoaxrjjjaazt = var1;
         this.bctsxyccjukfrrnbyxr = var2;
         this.bdpdnrxfewpufxhvtaw = var3;
         this.bdprbmnmgjuoggvwzjo = this.blssftptyxxcvjdsatm.field_1724;
         this.bifgtrungwwbqkvrggm = this.blssftptyxxcvjdsatm.field_1687;
         this.bpadmeeywgyfafdxycz = this.blssftptyxxcvjdsatm.method_1562().method_48296();
         this.byrrfhsubaizpfwjpdk = this.bqonzdutbxjacowroxo = this.bdprbmnmgjuoggvwzjo.method_31548().method_67532();
         if (bvqiejzylpczhrrieoc.isEmpty()) {
            for (class_1792 var5 : class_7923.field_41178) {
               bvqiejzylpczhrrieoc.put(class_7923.field_41178.method_10221(var5).toString(), var5);
            }
         }

         if (btyiwsnqduedggqwyiy.isEmpty()) {
            for (class_2248 var7 : class_7923.field_41175) {
               btyiwsnqduedggqwyiy.put(class_7923.field_41175.method_10221(var7).toString(), var7);
            }
         }
      } else {
         throw new IllegalStateException("A live construction context and a reserved hotbar slot are required");
      }
   }

   public boolean bnyczljgrgrtfjswnvo() {
      return this.blssftptyxxcvjdsatm.field_1724 == this.bdprbmnmgjuoggvwzjo
         && this.blssftptyxxcvjdsatm.field_1687 == this.bifgtrungwwbqkvrggm
         && this.blssftptyxxcvjdsatm.method_1562() != null
         && this.blssftptyxxcvjdsatm.method_1562().method_48296() == this.bpadmeeywgyfafdxycz
         && this.blssftptyxxcvjdsatm.field_1761 != null;
   }

   public boolean bynbjgzgcihkvggelze() {
      return this.bgtrsebynanivyezcwl == null;
   }

   public long bkoxpeidcfbfwfytfcf() {
      return this.blpgmkbulaztgxseawo;
   }

   public boolean btfuypalpzppewnxgjf() {
      return this.bgtrsebynanivyezcwl != null && !this.bgtrsebynanivyezcwl.mining();
   }

   public int bavjubswhwkvrtoarqs() {
      return this.bqonzdutbxjacowroxo;
   }

   public bmsiagvvqmtpsklemjm.bgwhwihbukxgcmfkmlw bxidaylhdvsgfidkuwv() {
      return this.bgtrsebynanivyezcwl == null
         ? null
         : new bmsiagvvqmtpsklemjm.bgwhwihbukxgcmfkmlw(
            this.bifgtrungwwbqkvrggm,
            this.bdprbmnmgjuoggvwzjo,
            this.bpadmeeywgyfafdxycz,
            this.bgtrsebynanivyezcwl.pos(),
            this.bgtrsebynanivyezcwl.expected(),
            this.bgtrsebynanivyezcwl.watermark()
         );
   }

   public void bhwvtekvdmjkjwhymxp() {
      this.bbwlnzvpkwvtbdnymxk = null;
      this.bwfxehtljzlczopahvw = "";
      this.bnytgblzfbnkfzgralp = -1L;
      this.bjsaborvpncpphthdcg = 0;
      this.bxmehwrksqdsynazelu = null;
      this.bpwhzxogjjpsrywoayh = null;
   }

   public boolean bkmmzepuxmyrrxkhvvj(String var1) {
      return this.bssjifcbliuubueddkh(var1, true) >= 0;
   }

   public boolean bqvfnbleutdmpguxhqn(String var1, boolean var2) {
      if (!var2) {
         return this.bkmmzepuxmyrrxkhvvj(var1);
      } else {
         class_1792 var3 = (class_1792)bvqiejzylpczhrrieoc.get(var1);
         if (var3 == null) {
            return false;
         } else {
            for (int var4 = 0; var4 < 36; var4++) {
               class_1799 var5 = this.bdprbmnmgjuoggvwzjo.method_31548().method_5438(var4);
               if (var5.method_7947() == 1 && bkctflqpmnptkckehdv(var5, var3, true)) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   public int bvpngsizhknutdzafhd(String var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         if (bkqwgsrictoqtiazwbn(this.bdprbmnmgjuoggvwzjo.method_31548().method_5438(var3)).equals(var1)) {
            var2 += this.bdprbmnmgjuoggvwzjo.method_31548().method_5438(var3).method_7947();
         }
      }

      return var2;
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx benumylyzzmtucdkghr(class_2338 var1, class_2680 var2, boolean var3) {
      if (!this.bnyczljgrgrtfjswnvo()) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Construction context changed");
      } else if (this.bbwlnzvpkwvtbdnymxk != null) {
         return this.bbwlnzvpkwvtbdnymxk;
      } else {
         String var4 = "place:" + var1.method_10063() + ":" + var2;
         this.bagcucvjsrtjjyvbiaa(var4);
         if (this.bxmehwrksqdsynazelu != null) {
            return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Moving to another placement position", "");
         } else if (this.bgtrsebynanivyezcwl != null) {
            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var18 = this.bwyxqucrouvbvtureoc(var4);
            return var18.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE
                  && !bkctflqpmnptkckehdv(this.bifgtrungwwbqkvrggm.method_8320(var1), var2, false)
               ? bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Continuing the counted block placement")
               : var18;
         } else if (this.bctsxyccjukfrrnbyxr.buyqnnfipfccvsmjvwp(var1)) {
            return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for an earlier placement confirmation");
         } else {
            class_2680 var5 = this.bifgtrungwwbqkvrggm.method_8320(var1);
            if (bkctflqpmnptkckehdv(var5, var2, false)) {
               return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done();
            } else if (var5.method_26204() == var2.method_26204() && !var5.method_28498(class_2741.field_12543)) {
               return this.bkctflqpmnptkckehdv(var1, var5, var2, var4);
            } else {
               boolean var6 = var5.method_26204() == var2.method_26204()
                  && var2.method_28498(class_2741.field_12543)
                  && (Integer)var5.method_11654(class_2741.field_12543) < (Integer)var2.method_11654(class_2741.field_12543);
               if (!var6 && !var5.method_45474()) {
                  return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
                     bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Construction target is occupied at " + var1.method_23854(), ""
                  );
               } else {
                  class_1792 var7 = var2.method_26204().method_8389();
                  if (!(var7 instanceof class_1747)) {
                     return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("This state has no native block item: " + var2);
                  } else {
                     bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var8 = this.bkctflqpmnptkckehdv(var7, true);
                     if (var8 != null) {
                        return var8;
                     } else {
                        this.bctsxyccjukfrrnbyxr.bxanmmhnpahbrczmxmt(false);
                        bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var9 = var6
                           ? this.bvvjsfohvxmiundfxqx(var1, false)
                           : this.bkctflqpmnptkckehdv(var1, var2, this.bdprbmnmgjuoggvwzjo.method_33571());
                        if (var9 == null) {
                           this.bnytgblzfbnkfzgralp = -1L;
                           return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
                              bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Need a reachable placement face", ""
                           );
                        } else {
                           this.bctsxyccjukfrrnbyxr.bxanmmhnpahbrczmxmt(var9.sneak());
                           this.bctsxyccjukfrrnbyxr.bowcxqfcmiqxuqqpbbc(var9.yaw(), var9.pitch());
                           if (this.bdprbmnmgjuoggvwzjo.method_5715() != var9.sneak()) {
                              return this.bkctflqpmnptkckehdv(var1, "Waiting for the requested sneak state", var3);
                           } else if (!this.poseReady()) {
                              return this.bkctflqpmnptkckehdv(var1, "Waiting for the sent player pose", var3);
                           } else if (!this.bkctflqpmnptkckehdv(var9.hit(), false)) {
                              return this.bkctflqpmnptkckehdv(var1, "Waiting for the sent aim ray", var3);
                           } else if (!this.bmvlrepeqnjgchbmvma()) {
                              return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the native action interval");
                           } else {
                              class_2680 var10 = var6
                                 ? (class_2680)var5.method_11657(class_2741.field_12543, (Integer)var5.method_11654(class_2741.field_12543) + 1)
                                 : var9.proposed();
                              if (var10 != null && var10.method_26184(this.bifgtrungwwbqkvrggm, var1)) {
                                 long var11 = bceidagvmxdbokscogo.bsxubcxqdnuuobulofm(this.bifgtrungwwbqkvrggm, var1);
                                 if (var11 <= 0L) {
                                    return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for a free confirmation slot");
                                 } else {
                                    bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var13 = bfagnvyzusedcvvwpho.bfxqezogxjgsojjjzvw(
                                       this.bifgtrungwwbqkvrggm,
                                       this.bpadmeeywgyfafdxycz,
                                       var9.hit().method_17777().method_10063(),
                                       var9.hit().method_17780().ordinal()
                                    );
                                    if (var13 == null) {
                                       bceidagvmxdbokscogo.benumylyzzmtucdkghr(this.bifgtrungwwbqkvrggm, var1, var11);
                                       return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the earlier native interaction");
                                    } else {
                                       this.bgtrsebynanivyezcwl = new bmsiagvvqmtpsklemjm.bsxubcxqdnuuobulofm(
                                          var4,
                                          var1.method_10062(),
                                          var5,
                                          var10,
                                          var11,
                                          var1x -> bkctflqpmnptkckehdv(var1x, var10, false),
                                          System.nanoTime(),
                                          false,
                                          var3,
                                          var13
                                       );
                                       this.bilkwtmedmanflnbzpo = System.nanoTime();

                                       label174: {
                                          bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var14;
                                          try {
                                             if (this.benumylyzzmtucdkghr(var1, var10, var9.hit()).method_23665()) {
                                                break label174;
                                             }

                                             if (!bfagnvyzusedcvvwpho.bgwhwihbukxgcmfkmlw(var13)) {
                                                this.bkbesybggvtuznqcbpf();
                                                return this.bkctflqpmnptkckehdv(var1, "Native placement did not consume the interaction", var3);
                                             }

                                             var14 = bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the submitted native placement result");
                                          } finally {
                                             bfagnvyzusedcvvwpho.bsxubcxqdnuuobulofm(var13);
                                          }

                                          return var14;
                                       }

                                       this.bnytgblzfbnkfzgralp = -1L;
                                       return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the received placement state");
                                    }
                                 }
                              } else {
                                 return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
                                    bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Placement prerequisites changed", ""
                                 );
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void bgwhwihbukxgcmfkmlw(class_2338 var1, class_2680 var2) {
      if (this.bnyczljgrgrtfjswnvo()
         && this.bbwlnzvpkwvtbdnymxk == null
         && this.bgtrsebynanivyezcwl == null
         && var2 != null
         && !this.bctsxyccjukfrrnbyxr.buyqnnfipfccvsmjvwp(var1)
         && bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(this.bifgtrungwwbqkvrggm, var1)) {
         if (var2.method_26204().method_8389() instanceof class_1747) {
            class_2680 var3 = this.bifgtrungwwbqkvrggm.method_8320(var1);
            if (var3.method_45474() && !bkctflqpmnptkckehdv(var3, var2, false)) {
               bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var4 = this.bkctflqpmnptkckehdv(var1, var2, this.bdprbmnmgjuoggvwzjo.method_33571());
               if (var4 != null && this.bdprbmnmgjuoggvwzjo.method_5715() == var4.sneak()) {
                  this.bctsxyccjukfrrnbyxr.bowcxqfcmiqxuqqpbbc(var4.yaw(), var4.pitch());
               }
            }
         }
      }
   }

   private void bagcucvjsrtjjyvbiaa(String var1) {
      if (!this.bwfxehtljzlczopahvw.equals(var1)) {
         this.bwfxehtljzlczopahvw = var1;
         this.bnytgblzfbnkfzgralp = -1L;
         this.bjsaborvpncpphthdcg = 0;
         this.bxmehwrksqdsynazelu = null;
         this.bpwhzxogjjpsrywoayh = null;
      }

      if (this.bxmehwrksqdsynazelu != null && bvgzgwrclrwtmyyzdmz(this.bdprbmnmgjuoggvwzjo.method_33571(), this.bpwhzxogjjpsrywoayh) >= 0.0484) {
         this.bxmehwrksqdsynazelu = null;
         this.bpwhzxogjjpsrywoayh = null;
         this.bnytgblzfbnkfzgralp = -1L;
      }
   }

   private bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(class_2338 var1, String var2, boolean var3) {
      long var4 = System.nanoTime();
      if (this.bnytgblzfbnkfzgralp < 0L) {
         this.bnytgblzfbnkfzgralp = var4;
      }

      if (var4 - this.bnytgblzfbnkfzgralp < 3000000000L) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor(var2);
      } else {
         this.bjsaborvpncpphthdcg++;
         this.bxmehwrksqdsynazelu = var1.method_10062();
         this.bpwhzxogjjpsrywoayh = this.bdprbmnmgjuoggvwzjo.method_33571();
         this.bnytgblzfbnkfzgralp = -1L;
         System.getLogger("BulletClient.AutoBuilder").log(Level.INFO, "Restaging " + var1.method_23854() + ": " + var2);
         return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Trying another standing position: " + var2, "");
      }
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx brtrqdjaojhkiehriqq(class_2338 var1, class_2680 var2) {
      if (!this.bnyczljgrgrtfjswnvo()) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Construction context changed");
      } else if (this.bbwlnzvpkwvtbdnymxk != null) {
         return this.bbwlnzvpkwvtbdnymxk;
      } else if (this.bgtrsebynanivyezcwl != null) {
         return this.bwyxqucrouvbvtureoc("prepare-support:" + var1.method_10063());
      } else if (this.bctsxyccjukfrrnbyxr.buyqnnfipfccvsmjvwp(var1)) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for an earlier support confirmation");
      } else {
         class_1792 var3 = var2.method_26204().method_8389();
         if (!(var3 instanceof class_1747)) {
            return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("This support has no native block item");
         } else {
            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var4 = this.bkctflqpmnptkckehdv(var3, true);
            if (var4 != null) {
               return var4;
            } else {
               class_243 var5 = this.bdprbmnmgjuoggvwzjo
                  .method_33571()
                  .method_1031(0.0, Math.max(0.0, var1.method_10264() + 1.125 - this.bdprbmnmgjuoggvwzjo.method_23318()), 0.0);
               bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var6 = this.bkctflqpmnptkckehdv(var1, var2, var5);
               if (var6 == null) {
                  return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
                     bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Need a clear support jump and placement face", ""
                  );
               } else {
                  this.bctsxyccjukfrrnbyxr.bxanmmhnpahbrczmxmt(var6.sneak());
                  this.bctsxyccjukfrrnbyxr.bowcxqfcmiqxuqqpbbc(var6.yaw(), var6.pitch());
                  float var7 = this.bdprbmnmgjuoggvwzjo.method_36454();
                  float var8 = this.bdprbmnmgjuoggvwzjo.method_36455();
                  if (this.bfpwxuviwarixrrqafp()) {
                     bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var9 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
                     if (var9 == null) {
                        return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the sent support jump look");
                     }

                     var7 = var9.yaw();
                     var8 = var9.pitch();
                  }

                  if (this.bdprbmnmgjuoggvwzjo.method_5715() == var6.sneak()
                     && this.poseReady()
                     && !(Math.abs(Math.IEEEremainder(var7 - var6.yaw(), 360.0)) > 1.0)
                     && !(Math.abs(var8 - var6.pitch()) > 1.0F)) {
                     this.bnytgblzfbnkfzgralp = -1L;
                     this.bxmehwrksqdsynazelu = null;
                     this.bpwhzxogjjpsrywoayh = null;
                     return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE, "Support jump prepared", "");
                  } else {
                     return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Preparing the support jump aim and material");
                  }
               }
            }
         }
      }
   }

   private static double bvgzgwrclrwtmyyzdmz(class_243 var0, class_243 var1) {
      double var2 = var0.field_1352 - var1.field_1352;
      double var4 = var0.field_1350 - var1.field_1350;
      return var2 * var2 + var4 * var4;
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(class_2338 var1, boolean var2, boolean var3) {
      if (!this.bnyczljgrgrtfjswnvo()) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Construction context changed");
      } else if (this.bbwlnzvpkwvtbdnymxk != null) {
         return this.bbwlnzvpkwvtbdnymxk;
      } else {
         String var4 = "water:" + var1.method_10063() + ":" + var2 + ":" + var3;
         if (this.bgtrsebynanivyezcwl != null) {
            return this.bwyxqucrouvbvtureoc(var4);
         } else if (this.bctsxyccjukfrrnbyxr.buyqnnfipfccvsmjvwp(var1)) {
            return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for an earlier fluid confirmation");
         } else {
            class_2680 var5 = this.bifgtrungwwbqkvrggm.method_8320(var1);
            Predicate var6 = var2x -> var3
               ? var2x.method_28498(class_2741.field_12508) && (Boolean)var2x.method_11654(class_2741.field_12508)
               : (var2 ? var2x.method_26204() == class_2246.field_10422 : bqvdvpmbaqjnapcphxm(var2x));
            if (var6.test(var5)) {
               return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done();
            } else {
               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var7 = this.bkctflqpmnptkckehdv(class_1802.field_8705, true);
               if (var7 != null) {
                  return var7;
               } else {
                  bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var8 = this.benumylyzzmtucdkghr(var1, var3, this.bdprbmnmgjuoggvwzjo.method_33571());
                  if (var8 == null) {
                     return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
                        bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Need a reachable bucket placement face", ""
                     );
                  } else {
                     this.bctsxyccjukfrrnbyxr.bxanmmhnpahbrczmxmt(var8.sneak());
                     this.bctsxyccjukfrrnbyxr.bowcxqfcmiqxuqqpbbc(var8.yaw(), var8.pitch());
                     if (this.bdprbmnmgjuoggvwzjo.method_5715() == var8.sneak()
                        && this.bkctflqpmnptkckehdv(var8.hit(), false)
                        && this.bkctflqpmnptkckehdv(var8.hit(), class_242.field_1348)
                        && this.bmvlrepeqnjgchbmvma()) {
                        long var9 = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(this.bdprbmnmgjuoggvwzjo, this.bifgtrungwwbqkvrggm);
                        if (var9 < 0L) {
                           return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for inventory receipt context");
                        } else {
                           int var11 = this.bqonzdutbxjacowroxo;
                           int var12 = var11 + 36;
                           class_1799 var13 = this.bdprbmnmgjuoggvwzjo.method_6047().method_7972();
                           class_1799 var14 = new class_1799(class_1802.field_8550);
                           long var15 = bceidagvmxdbokscogo.bsxubcxqdnuuobulofm(this.bifgtrungwwbqkvrggm, var1);
                           if (var15 <= 0L) {
                              return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for fluid confirmation capacity");
                           } else {
                              class_2680 var17 = var2
                                 ? class_2246.field_10422.method_9564()
                                 : (var3 ? (class_2680)var5.method_11657(class_2741.field_12508, true) : class_2246.field_10382.method_9564());
                              bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var18 = bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv(
                                 this.bifgtrungwwbqkvrggm,
                                 this.bpadmeeywgyfafdxycz,
                                 class_1268.field_5808.ordinal(),
                                 false,
                                 () -> this.bnyczljgrgrtfjswnvo()
                                    && bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(this.bdprbmnmgjuoggvwzjo, this.bifgtrungwwbqkvrggm, var9, var12, var14)
                                    && class_1799.method_7973(this.bdprbmnmgjuoggvwzjo.method_31548().method_5438(var11), var14),
                                 () -> this.bnyczljgrgrtfjswnvo()
                                    && this.bdprbmnmgjuoggvwzjo.method_31548().method_67532() == var11
                                    && bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(this.bdprbmnmgjuoggvwzjo, this.bifgtrungwwbqkvrggm, var9, var12, var13)
                                    && class_1799.method_7973(this.bdprbmnmgjuoggvwzjo.method_31548().method_5438(var11), var13)
                              );
                              if (var18 == null) {
                                 bceidagvmxdbokscogo.benumylyzzmtucdkghr(this.bifgtrungwwbqkvrggm, var1, var15);
                                 return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the earlier native interaction");
                              } else {
                                 this.bgtrsebynanivyezcwl = new bmsiagvvqmtpsklemjm.bsxubcxqdnuuobulofm(
                                    var4, var1.method_10062(), var5, var17, var15, var6, System.nanoTime(), false, false, var18
                                 );
                                 this.bilkwtmedmanflnbzpo = System.nanoTime();

                                 bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var19;
                                 try {
                                    if (this.brtrqdjaojhkiehriqq(() -> bjjgvjuycdfylyejgkz.bvtghxhpbjalandofex()).method_23665()) {
                                       return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for received water state");
                                    }

                                    if (!bfagnvyzusedcvvwpho.bgwhwihbukxgcmfkmlw(var18)) {
                                       this.bkbesybggvtuznqcbpf();
                                       return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
                                          bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Native bucket use did not consume the interaction", ""
                                       );
                                    }

                                    var19 = bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the submitted native bucket result");
                                 } finally {
                                    bfagnvyzusedcvvwpho.bsxubcxqdnuuobulofm(var18);
                                 }

                                 return var19;
                              }
                           }
                        }
                     } else {
                        return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Aligning the native bucket use");
                     }
                  }
               }
            }
         }
      }
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bxxahpbipmllcftmlok(class_2338 var1) {
      if (!this.bnyczljgrgrtfjswnvo()) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Construction context changed");
      } else if (this.bbwlnzvpkwvtbdnymxk != null) {
         return this.bbwlnzvpkwvtbdnymxk;
      } else {
         String var2 = "take-water:" + var1.method_10063();
         if (this.bgtrsebynanivyezcwl != null) {
            return this.bwyxqucrouvbvtureoc(var2);
         } else if (this.bkmmzepuxmyrrxkhvvj("minecraft:water_bucket")) {
            return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done();
         } else {
            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var3 = this.bffjuyiqivhzshjhmez();
            if (var3 != null) {
               return var3;
            } else if (!bqvdvpmbaqjnapcphxm(this.bifgtrungwwbqkvrggm.method_8320(var1))) {
               return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the refill source to regenerate");
            } else {
               bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var4 = this.bfxqezogxjgsojjjzvw(var1, this.bdprbmnmgjuoggvwzjo.method_33571());
               if (var4 == null) {
                  return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
                     bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Need direct contact with the refill source", ""
                  );
               } else {
                  this.bctsxyccjukfrrnbyxr.bxanmmhnpahbrczmxmt(false);
                  this.bctsxyccjukfrrnbyxr.bowcxqfcmiqxuqqpbbc(var4.yaw(), var4.pitch());
                  class_3965 var5 = var4.hit();
                  if (this.bkctflqpmnptkckehdv(var5, true) && this.bkctflqpmnptkckehdv(var5, class_242.field_1345) && this.bmvlrepeqnjgchbmvma()) {
                     long var6 = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(this.bdprbmnmgjuoggvwzjo, this.bifgtrungwwbqkvrggm);
                     if (var6 < 0L) {
                        return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for inventory receipt context");
                     } else {
                        int var8 = this.bqonzdutbxjacowroxo;
                        int var9 = var8 + 36;
                        class_1799 var10 = this.bdprbmnmgjuoggvwzjo.method_6047().method_7972();
                        class_1799 var11 = new class_1799(class_1802.field_8705);
                        long var12 = bceidagvmxdbokscogo.bsxubcxqdnuuobulofm(this.bifgtrungwwbqkvrggm, var1);
                        if (var12 <= 0L) {
                           return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for refill confirmation capacity");
                        } else {
                           bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var14 = bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv(
                              this.bifgtrungwwbqkvrggm,
                              this.bpadmeeywgyfafdxycz,
                              class_1268.field_5808.ordinal(),
                              true,
                              () -> this.bnyczljgrgrtfjswnvo()
                                 && bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(this.bdprbmnmgjuoggvwzjo, this.bifgtrungwwbqkvrggm, var6, var9, var11)
                                 && class_1799.method_7973(this.bdprbmnmgjuoggvwzjo.method_31548().method_5438(var8), var11),
                              () -> this.bnyczljgrgrtfjswnvo()
                                 && this.bdprbmnmgjuoggvwzjo.method_31548().method_67532() == var8
                                 && bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(this.bdprbmnmgjuoggvwzjo, this.bifgtrungwwbqkvrggm, var6, var9, var10)
                                 && class_1799.method_7973(this.bdprbmnmgjuoggvwzjo.method_31548().method_5438(var8), var10)
                           );
                           if (var14 == null) {
                              bceidagvmxdbokscogo.benumylyzzmtucdkghr(this.bifgtrungwwbqkvrggm, var1, var12);
                              return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the earlier native interaction");
                           } else {
                              this.bgtrsebynanivyezcwl = new bmsiagvvqmtpsklemjm.bsxubcxqdnuuobulofm(
                                 var2,
                                 var1.method_10062(),
                                 this.bifgtrungwwbqkvrggm.method_8320(var1),
                                 class_2246.field_10124.method_9564(),
                                 var12,
                                 var0 -> var0.method_26215() || bqvdvpmbaqjnapcphxm(var0),
                                 System.nanoTime(),
                                 false,
                                 false,
                                 var14
                              );
                              this.bilkwtmedmanflnbzpo = System.nanoTime();

                              bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var15;
                              try {
                                 if (this.brtrqdjaojhkiehriqq(() -> bjjgvjuycdfylyejgkz.bvtghxhpbjalandofex()).method_23665()) {
                                    return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for received refill state");
                                 }

                                 if (!bfagnvyzusedcvvwpho.bgwhwihbukxgcmfkmlw(var14)) {
                                    this.bkbesybggvtuznqcbpf();
                                    return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
                                       bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Refill source could not be collected", ""
                                    );
                                 }

                                 var15 = bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the submitted native refill result");
                              } finally {
                                 bfagnvyzusedcvvwpho.bsxubcxqdnuuobulofm(var14);
                              }

                              return var15;
                           }
                        }
                     }
                  } else {
                     return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Aligning with the refill source");
                  }
               }
            }
         }
      }
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bfxqezogxjgsojjjzvw(class_2338 var1, boolean var2) {
      if (!this.bnyczljgrgrtfjswnvo()) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Construction context changed");
      } else if (this.bbwlnzvpkwvtbdnymxk != null) {
         return this.bbwlnzvpkwvtbdnymxk;
      } else {
         String var3 = "dig:" + var1.method_10063();
         if (this.bgtrsebynanivyezcwl != null) {
            return this.bwyxqucrouvbvtureoc(var3);
         } else {
            class_2680 var4 = this.bifgtrungwwbqkvrggm.method_8320(var1);
            if (var4.method_26215()) {
               return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done();
            } else if (this.bctsxyccjukfrrnbyxr.btaykxshdwqketntxcm(var1)
               && !this.bctsxyccjukfrrnbyxr.buyqnnfipfccvsmjvwp(var1)
               && (!var4.method_31709() || var2 && var4.method_26204() instanceof class_2480)) {
               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var5 = this.birpqleqprxcibweadv();
               if (var5 != null) {
                  return var5;
               } else {
                  bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var6 = this.bvvjsfohvxmiundfxqx(var1, false);
                  if (var6 == null) {
                     return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Need a reachable mining face", "");
                  } else {
                     this.bctsxyccjukfrrnbyxr.bxanmmhnpahbrczmxmt(false);
                     this.bctsxyccjukfrrnbyxr.bowcxqfcmiqxuqqpbbc(var6.yaw(), var6.pitch());
                     if (this.bkctflqpmnptkckehdv(var6.hit(), false) && this.bmvlrepeqnjgchbmvma()) {
                        long var7 = bceidagvmxdbokscogo.bsxubcxqdnuuobulofm(this.bifgtrungwwbqkvrggm, var1);
                        if (var7 <= 0L) {
                           return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for mining confirmation capacity");
                        } else {
                           this.bgtrsebynanivyezcwl = new bmsiagvvqmtpsklemjm.bsxubcxqdnuuobulofm(
                              var3,
                              var1.method_10062(),
                              var4,
                              class_2246.field_10124.method_9564(),
                              var7,
                              var0 -> var0.method_26215() || var0.method_26204() == class_2246.field_10382,
                              System.nanoTime(),
                              true,
                              false
                           );
                           this.bilkwtmedmanflnbzpo = System.nanoTime();
                           if (!this.bxdqzobyltkxlokvcvp(() -> this.blssftptyxxcvjdsatm.field_1761.method_2910(var1, var6.hit().method_17780()))) {
                              this.bkbesybggvtuznqcbpf();
                              return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the native mining look");
                           } else {
                              return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Mining the owned support");
                           }
                        }
                     } else {
                        return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Aligning with the owned support");
                     }
                  }
               }
            } else {
               return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Only confirmed construction supports and authorized access blocks may be removed");
            }
         }
      }
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bfxqezogxjgsojjjzvw(class_2338 var1, class_2338 var2) {
      if (!this.bnyczljgrgrtfjswnvo()) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Construction context changed");
      } else if (this.bbwlnzvpkwvtbdnymxk != null) {
         return this.bbwlnzvpkwvtbdnymxk;
      } else {
         String var3 = "sand-cover:" + var2.method_10063();
         if (this.bgtrsebynanivyezcwl != null) {
            return this.bwyxqucrouvbvtureoc(var3);
         } else if (this.bifgtrungwwbqkvrggm.method_8320(var2).method_27852(class_2246.field_10102)) {
            return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done();
         } else if (this.bifgtrungwwbqkvrggm.method_8320(var2).method_45474() && this.bifgtrungwwbqkvrggm.method_8320(var1).method_45474()) {
            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var4 = this.bkctflqpmnptkckehdv(class_1802.field_8858, true);
            if (var4 != null) {
               return var4;
            } else {
               bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var5 = this.bkctflqpmnptkckehdv(
                  var1, class_2246.field_10102.method_9564(), this.bdprbmnmgjuoggvwzjo.method_33571()
               );
               if (var5 == null) {
                  return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
                     bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Need direct contact with the sand drop cell", ""
                  );
               } else {
                  this.bctsxyccjukfrrnbyxr.bxanmmhnpahbrczmxmt(var5.sneak());
                  this.bctsxyccjukfrrnbyxr.bowcxqfcmiqxuqqpbbc(var5.yaw(), var5.pitch());
                  if (this.bdprbmnmgjuoggvwzjo.method_5715() == var5.sneak() && this.bkctflqpmnptkckehdv(var5.hit(), false) && this.bmvlrepeqnjgchbmvma()) {
                     long var6 = bceidagvmxdbokscogo.bsxubcxqdnuuobulofm(this.bifgtrungwwbqkvrggm, var2);
                     if (var6 <= 0L) {
                        return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for a confirmation slot");
                     } else {
                        this.bgtrsebynanivyezcwl = new bmsiagvvqmtpsklemjm.bsxubcxqdnuuobulofm(
                           var3,
                           var2.method_10062(),
                           this.bifgtrungwwbqkvrggm.method_8320(var2),
                           class_2246.field_10102.method_9564(),
                           var6,
                           var0 -> var0.method_27852(class_2246.field_10102),
                           System.nanoTime(),
                           false,
                           false
                        );
                        this.bilkwtmedmanflnbzpo = System.nanoTime();
                        if (!this.brtrqdjaojhkiehriqq(() -> bjjgvjuycdfylyejgkz.bjbuqboszjjecjhwvtr(var5.hit())).method_23665()) {
                           this.bkbesybggvtuznqcbpf();
                           return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
                              bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "The native sand drop was not accepted locally", ""
                           );
                        } else {
                           return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for sand to settle over the confirmed cart");
                        }
                     }
                  } else {
                     return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Aligning the sand drop");
                  }
               }
            }
         } else {
            return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("The cart sand drop is obstructed");
         }
      }
   }

   private bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(class_2338 var1, class_2680 var2, class_2680 var3, String var4) {
      class_2680 var5 = null;

      for (class_2769 var7 : var3.method_28501()) {
         String var8 = var7.method_11899();
         if (!var2.method_11654(var7).equals(var3.method_11654(var7)) && (var8.equals("delay") || var8.equals("note") || var8.equals("open"))) {
            var5 = (class_2680)var2.method_28493(var7);
            break;
         }
      }

      if (var5 == null) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("The existing block has a different placement orientation at " + var1.method_23854());
      } else {
         bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var10 = this.bvvjsfohvxmiundfxqx(var1, false);
         if (var10 == null) {
            return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
               bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Need direct contact to adjust this block", ""
            );
         } else {
            this.bctsxyccjukfrrnbyxr.bxanmmhnpahbrczmxmt(false);
            this.bctsxyccjukfrrnbyxr.bowcxqfcmiqxuqqpbbc(var10.yaw(), var10.pitch());
            if (!this.bdprbmnmgjuoggvwzjo.method_5715() && this.bkctflqpmnptkckehdv(var10.hit(), false) && this.bmvlrepeqnjgchbmvma()) {
               long var11 = bceidagvmxdbokscogo.bsxubcxqdnuuobulofm(this.bifgtrungwwbqkvrggm, var1);
               if (var11 <= 0L) {
                  return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for a confirmation slot");
               } else {
                  class_2680 var9 = var5;
                  this.bgtrsebynanivyezcwl = new bmsiagvvqmtpsklemjm.bsxubcxqdnuuobulofm(
                     var4, var1.method_10062(), var2, var9, var11, var1x -> bkctflqpmnptkckehdv(var1x, var9, false), System.nanoTime(), false, false
                  );
                  this.bilkwtmedmanflnbzpo = System.nanoTime();
                  if (!this.brtrqdjaojhkiehriqq(() -> bjjgvjuycdfylyejgkz.bjbuqboszjjecjhwvtr(var10.hit())).method_23665()) {
                     this.bkbesybggvtuznqcbpf();
                     return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("This block cannot be adjusted through native use");
                  } else {
                     return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the received block setting");
                  }
               }
            } else {
               return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Aligning the block adjustment");
            }
         }
      }
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bcudvbdttacvnqiwvuu(class_2338 var1) {
      if (!this.bnyczljgrgrtfjswnvo()) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Construction context changed");
      } else if (this.bgtrsebynanivyezcwl != null) {
         return this.bwyxqucrouvbvtureoc("open:" + var1.method_10063());
      } else if (this.bskdkaelnkiwehstmwt != null) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the received result of the submitted native block use");
      } else {
         bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var2 = this.bvvjsfohvxmiundfxqx(var1, false);
         if (var2 == null) {
            return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Need direct contact with the container", "");
         } else {
            this.bctsxyccjukfrrnbyxr.bxanmmhnpahbrczmxmt(false);
            this.bctsxyccjukfrrnbyxr.bowcxqfcmiqxuqqpbbc(var2.yaw(), var2.pitch());
            if (!this.bdprbmnmgjuoggvwzjo.method_5715() && this.bkctflqpmnptkckehdv(var2.hit(), false) && this.bmvlrepeqnjgchbmvma()) {
               bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var3 = bfagnvyzusedcvvwpho.bfxqezogxjgsojjjzvw(
                  this.bifgtrungwwbqkvrggm, this.bpadmeeywgyfafdxycz, var2.hit().method_17777().method_10063(), var2.hit().method_17780().ordinal()
               );
               if (var3 == null) {
                  return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for native block-use capture capacity");
               } else {
                  this.bilkwtmedmanflnbzpo = System.nanoTime();

                  bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var4;
                  try {
                     this.brtrqdjaojhkiehriqq(() -> bjjgvjuycdfylyejgkz.bjbuqboszjjecjhwvtr(var2.hit()));
                     if (bfagnvyzusedcvvwpho.bgwhwihbukxgcmfkmlw(var3)) {
                        this.bskdkaelnkiwehstmwt = new bmsiagvvqmtpsklemjm.brtrqdjaojhkiehriqq(var1.method_10062(), var3);
                        return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done();
                     }

                     var4 = bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the native block interaction to be submitted");
                  } finally {
                     bfagnvyzusedcvvwpho.bsxubcxqdnuuobulofm(var3);
                     if (this.bskdkaelnkiwehstmwt == null || this.bskdkaelnkiwehstmwt.ticket() != var3) {
                        bfagnvyzusedcvvwpho.bqvfnbleutdmpguxhqn(var3);
                     }
                  }

                  return var4;
               }
            } else {
               return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Aligning with the container");
            }
         }
      }
   }

   public bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv bvophianfmxfommakaa(class_2338 var1) {
      return this.bskdkaelnkiwehstmwt != null && this.bskdkaelnkiwehstmwt.position().equals(var1) ? this.bskdkaelnkiwehstmwt.ticket() : null;
   }

   public boolean bdzlinpedntgznmgypj() {
      return this.bskdkaelnkiwehstmwt != null;
   }

   public void bbzuccjtabrvekwfxlx() {
      if (this.bskdkaelnkiwehstmwt != null) {
         this.bvgzgwrclrwtmyyzdmz(this.bskdkaelnkiwehstmwt.ticket());
      }
   }

   public void bvgzgwrclrwtmyyzdmz(bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var1) {
      bfagnvyzusedcvvwpho.bqvfnbleutdmpguxhqn(var1);
      if (this.bskdkaelnkiwehstmwt != null && this.bskdkaelnkiwehstmwt.ticket() == var1) {
         this.bskdkaelnkiwehstmwt = null;
      }
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bwneuuknicpsalbtyhj(class_1297 var1) {
      if (!this.bnyczljgrgrtfjswnvo() || this.bifgtrungwwbqkvrggm.method_8469(var1.method_5628()) != var1) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Minecart context changed");
      } else if (this.bgtrsebynanivyezcwl != null) {
         return this.bwyxqucrouvbvtureoc("open-entity:" + var1.method_5628());
      } else {
         class_243 var2 = var1.method_5829().method_1005();
         float[] var3 = bssjifcbliuubueddkh(this.bdprbmnmgjuoggvwzjo.method_33571(), var2);
         this.bctsxyccjukfrrnbyxr.bowcxqfcmiqxuqqpbbc(var3[0], var3[1]);
         this.bctsxyccjukfrrnbyxr.bxanmmhnpahbrczmxmt(false);
         if (!this.bdprbmnmgjuoggvwzjo.method_5715() && this.poseReady() && this.bmvlrepeqnjgchbmvma()) {
            class_243 var4 = this.bdprbmnmgjuoggvwzjo.method_33571();
            float var5 = this.bdprbmnmgjuoggvwzjo.method_36454();
            float var6 = this.bdprbmnmgjuoggvwzjo.method_36455();
            if (this.bfpwxuviwarixrrqafp()) {
               bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var7 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
               if (var7 == null) {
                  return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the sent minecart look");
               }

               var4 = new class_243(var7.x(), var7.y() + var7.eyeHeight(), var7.z());
               var5 = var7.yaw();
               var6 = var7.pitch();
            }

            class_3966 var8 = this.bkctflqpmnptkckehdv(var4, var5, var6, 2.75);
            if (var8 != null && var8.method_17782() == var1) {
               this.bilkwtmedmanflnbzpo = System.nanoTime();
               this.brtrqdjaojhkiehriqq(() -> bjjgvjuycdfylyejgkz.bkctflqpmnptkckehdv(var1, var8));
               return bzjtgsqmhfsoakmwffy.bkctflqpmnptkckehdv(this.biqvtjzjoaxrjjjaazt, "cart:" + var1.method_5628())
                  ? bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done()
                  : bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the native minecart interaction to be submitted");
            } else {
               return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Minecart is outside native contact", "");
            }
         } else {
            return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Aligning with the confirmed minecart");
         }
      }
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bdwjxhkfzawxsysdhfa() {
      if (this.bgtrsebynanivyezcwl == null) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done();
      } else {
         bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var1 = this.bvgzgwrclrwtmyyzdmz(null, false);
         return this.bgtrsebynanivyezcwl == null && var1.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.WAITING
            ? bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done()
            : var1;
      }
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx brfggrxufttcbfhfqev(String var1) {
      if (this.bbwlnzvpkwvtbdnymxk != null) {
         return this.bbwlnzvpkwvtbdnymxk;
      } else if (this.bgtrsebynanivyezcwl != null) {
         return this.bwyxqucrouvbvtureoc("equip:" + var1);
      } else {
         class_1792 var2 = (class_1792)bvqiejzylpczhrrieoc.get(var1);
         if (var2 == null) {
            return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Unknown material: " + var1);
         } else {
            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var3 = this.bkctflqpmnptkckehdv(var2, true);
            return var3 == null ? bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done() : var3;
         }
      }
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bcqpcjqaynpybhuwhwc(int var1) {
      if (var1 < 0 || var1 >= 36) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Invalid owned inventory slot");
      } else if (this.bbwlnzvpkwvtbdnymxk != null) {
         return this.bbwlnzvpkwvtbdnymxk;
      } else if (this.bgtrsebynanivyezcwl != null) {
         return this.bwyxqucrouvbvtureoc("equip-slot:" + var1);
      } else {
         return var1 == this.bqonzdutbxjacowroxo ? bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done() : this.byisrsvtgxhvdrxvson(var1);
      }
   }

   private bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bwyxqucrouvbvtureoc(String var1) {
      return this.bvgzgwrclrwtmyyzdmz(var1, true);
   }

   private bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bvgzgwrclrwtmyyzdmz(String var1, boolean var2) {
      boolean var3 = this.bgtrsebynanivyezcwl.key().equals(var1);
      class_2680 var4 = bceidagvmxdbokscogo.bkctflqpmnptkckehdv(this.bifgtrungwwbqkvrggm, this.bgtrsebynanivyezcwl.pos(), this.bgtrsebynanivyezcwl.watermark());
      if (bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv(this.bgtrsebynanivyezcwl.ticket())) {
         boolean var9 = bfagnvyzusedcvvwpho.benumylyzzmtucdkghr(this.bgtrsebynanivyezcwl.ticket());
         boolean var6 = var4 != null
            && this.bgtrsebynanivyezcwl.matches().test(var4)
            && this.bgtrsebynanivyezcwl.matches().test(this.bifgtrungwwbqkvrggm.method_8320(this.bgtrsebynanivyezcwl.pos()));
         if (!bfagnvyzusedcvvwpho.bfxqezogxjgsojjjzvw(this.bgtrsebynanivyezcwl.ticket()) || !var9 && !var6) {
            boolean var7 = var4 != null
               && !this.bgtrsebynanivyezcwl.matches().test(var4)
               && !this.bgtrsebynanivyezcwl.matches().test(this.bifgtrungwwbqkvrggm.method_8320(this.bgtrsebynanivyezcwl.pos()));
            if (!bfagnvyzusedcvvwpho.brtrqdjaojhkiehriqq(this.bgtrsebynanivyezcwl.ticket())
               || !bfagnvyzusedcvvwpho.bvvjsfohvxmiundfxqx(this.bgtrsebynanivyezcwl.ticket())
               || !var9 && !var7) {
               return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the received bucket inventory result");
            } else {
               this.bkbesybggvtuznqcbpf();
               this.bnytgblzfbnkfzgralp = -1L;
               return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
                  bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Retrying after the received bucket rejection", ""
               );
            }
         } else {
            this.blpgmkbulaztgxseawo++;
            if (!var9) {
               this.bctsxyccjukfrrnbyxr
                  .bkctflqpmnptkckehdv(this.bgtrsebynanivyezcwl.pos(), this.bgtrsebynanivyezcwl.before(), var4, this.bgtrsebynanivyezcwl.temporary());
            }

            this.bnytgblzfbnkfzgralp = -1L;
            this.bjsaborvpncpphthdcg = 0;
            this.bkbesybggvtuznqcbpf();
            return var3
               ? bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done()
               : bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Earlier native bucket action confirmed");
         }
      } else if (var4 != null
         && this.bgtrsebynanivyezcwl.matches().test(var4)
         && this.bgtrsebynanivyezcwl.matches().test(this.bifgtrungwwbqkvrggm.method_8320(this.bgtrsebynanivyezcwl.pos()))) {
         this.blpgmkbulaztgxseawo++;
         if (!this.bgtrsebynanivyezcwl.mining()) {
            this.bctsxyccjukfrrnbyxr
               .bkctflqpmnptkckehdv(this.bgtrsebynanivyezcwl.pos(), this.bgtrsebynanivyezcwl.before(), var4, this.bgtrsebynanivyezcwl.temporary());
         }

         if (this.bgtrsebynanivyezcwl.mining()) {
            this.blssftptyxxcvjdsatm.field_1761.method_2925();
         }

         this.bnytgblzfbnkfzgralp = -1L;
         this.bjsaborvpncpphthdcg = 0;
         this.bkbesybggvtuznqcbpf();
         return var3 ? bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.done() : bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Earlier native action confirmed");
      } else if (this.bgtrsebynanivyezcwl.ticket() != null
         && bfagnvyzusedcvvwpho.brtrqdjaojhkiehriqq(this.bgtrsebynanivyezcwl.ticket())
         && var4 != null
         && !this.bgtrsebynanivyezcwl.matches().test(var4)
         && !this.bgtrsebynanivyezcwl.matches().test(this.bifgtrungwwbqkvrggm.method_8320(this.bgtrsebynanivyezcwl.pos()))) {
         String var8 = this.bgtrsebynanivyezcwl.pos().method_23854();
         this.bkbesybggvtuznqcbpf();
         this.bnytgblzfbnkfzgralp = -1L;
         return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
            bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT, "Retrying after the received placement rollback at " + var8, ""
         );
      } else if (!this.bgtrsebynanivyezcwl.mining() && System.nanoTime() - this.bgtrsebynanivyezcwl.started() > this.bioepenvjreupaenmsp) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor(
            "Confirmation warning: still waiting for the server result at " + this.bgtrsebynanivyezcwl.pos().method_23854()
         );
      } else {
         if (this.bgtrsebynanivyezcwl.mining()) {
            if (this.bdprbmnmgjuoggvwzjo.method_31548().method_67532() != this.bqonzdutbxjacowroxo
               || !bebkbgiicfwcoxzhjvh(this.bdprbmnmgjuoggvwzjo.method_6047())) {
               this.blssftptyxxcvjdsatm.field_1761.method_2925();
               this.bbwlnzvpkwvtbdnymxk = bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Paused after losing the owned Silk Touch tool slot");
               return this.bbwlnzvpkwvtbdnymxk;
            }

            if (!var2) {
               return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Mining paused; waiting for any late confirmation");
            }

            if (!var3) {
               return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for the owning mining continuation");
            }

            bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var5 = this.bvvjsfohvxmiundfxqx(this.bgtrsebynanivyezcwl.pos(), false);
            if (var5 != null) {
               this.bctsxyccjukfrrnbyxr.bowcxqfcmiqxuqqpbbc(var5.yaw(), var5.pitch());
               if (this.bkctflqpmnptkckehdv(var5.hit(), false)) {
                  this.bxdqzobyltkxlokvcvp(() -> this.blssftptyxxcvjdsatm.field_1761.method_2902(this.bgtrsebynanivyezcwl.pos(), var5.hit().method_17780()));
               }
            }
         }

         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor(
            this.bgtrsebynanivyezcwl.mining() ? "Waiting for the received mining result" : "Waiting for the received block result"
         );
      }
   }

   private void bkbesybggvtuznqcbpf() {
      if (this.bgtrsebynanivyezcwl != null) {
         bfagnvyzusedcvvwpho.bqvfnbleutdmpguxhqn(this.bgtrsebynanivyezcwl.ticket());
         bceidagvmxdbokscogo.benumylyzzmtucdkghr(this.bifgtrungwwbqkvrggm, this.bgtrsebynanivyezcwl.pos(), this.bgtrsebynanivyezcwl.watermark());
      }

      this.bgtrsebynanivyezcwl = null;
   }

   public void bvnraghhgskxdajaoen() {
      if (this.bnyczljgrgrtfjswnvo() && this.bgtrsebynanivyezcwl != null && this.bgtrsebynanivyezcwl.mining()) {
         this.blssftptyxxcvjdsatm.field_1761.method_2925();
      }

      this.bctsxyccjukfrrnbyxr.bxanmmhnpahbrczmxmt(false);
   }

   public void bejdqdqtqbybbfrkvpz() {
      this.bkbesybggvtuznqcbpf();
      this.bbwlnzvpkwvtbdnymxk = null;
   }

   public void bvwxwlpibjkzzvrftrd() {
      if (this.bnyczljgrgrtfjswnvo()
         && this.bdprbmnmgjuoggvwzjo.method_31548().method_67532() == this.bqonzdutbxjacowroxo
         && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(this.bdprbmnmgjuoggvwzjo, this.bifgtrungwwbqkvrggm, this.bpadmeeywgyfafdxycz)) {
         this.bdprbmnmgjuoggvwzjo.method_31548().method_61496(this.byrrfhsubaizpfwjpdk);
      }
   }

   public bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_2338 var1, class_2680 var2, class_243 var3) {
      if (this.bxmehwrksqdsynazelu != null && this.bxmehwrksqdsynazelu.equals(var1) && bvgzgwrclrwtmyyzdmz(var3, this.bpwhzxogjjpsrywoayh) < 0.0484) {
         return null;
      } else {
         double var4 = this.bkligjpjfgtkmmgqslp();
         if (new class_238(var1).method_1014(1.0).method_49271(var3) > var4 * var4) {
            return null;
         } else {
            class_1799 var6 = new class_1799(var2.method_26204().method_8389());
            ArrayList var7 = new ArrayList();
            boolean var8 = var3.method_1025(this.bdprbmnmgjuoggvwzjo.method_33571()) > 1.0E-8;
            class_238 var9 = this.bdprbmnmgjuoggvwzjo
               .method_5829()
               .method_989(
                  var3.field_1352 - this.bdprbmnmgjuoggvwzjo.method_23317(),
                  var3.field_1351 - this.bdprbmnmgjuoggvwzjo.method_23318() - this.bdprbmnmgjuoggvwzjo.method_5751(),
                  var3.field_1350 - this.bdprbmnmgjuoggvwzjo.method_23321()
               );

            for (class_2350 var13 : class_2350.values()) {
               class_2338 var14 = var1.method_10093(var13.method_10153());
               if (bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(this.bifgtrungwwbqkvrggm, var14) && !this.bifgtrungwwbqkvrggm.method_8320(var14).method_26215()) {
                  for (bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var16 : this.bkctflqpmnptkckehdv(
                     var14, var3, brdmrfeixepxqautxdi(this.bifgtrungwwbqkvrggm.method_8320(var14)), var13
                  )) {
                     if (var16.hit().method_17780() == var13) {
                        class_1747 var17 = (class_1747)var6.method_7909();
                        class_1750 var18 = var17.method_16356(this.bkctflqpmnptkckehdv(var6, var16));
                        if (var18 != null && var18.method_8037().equals(var1)) {
                           class_2680 var19 = ((BlockItemPlacementAccessor)var17).bullet$nativePlacementState(var18);
                           if (var19 == null && var8) {
                              class_2680 var20 = var2.method_26204().method_9605(var18);
                              if (var20 != null && bkctflqpmnptkckehdv(this.bkctflqpmnptkckehdv(var20, var1), this.bdprbmnmgjuoggvwzjo.method_5829())) {
                                 var19 = var20;
                              }
                           }

                           if (var19 != null && bkctflqpmnptkckehdv(var19, var2, true) && var19.method_26184(this.bifgtrungwwbqkvrggm, var1)) {
                              class_265 var21 = this.bkctflqpmnptkckehdv(var19, var1);
                              if (!bkctflqpmnptkckehdv(var21, var9) && this.bifgtrungwwbqkvrggm.method_8611(this.bdprbmnmgjuoggvwzjo, var21)) {
                                 var7.add(new bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv(var16.hit(), var16.yaw(), var16.pitch(), var16.sneak(), var19));
                              }
                           }
                        }
                     }
                  }
               }
            }

            return (bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv)var7.stream()
               .min(
                  Comparator.comparingDouble(
                     var1x -> Math.abs(buyqnnfipfccvsmjvwp(var1x.yaw() - this.bdprbmnmgjuoggvwzjo.method_36454())) + (var1x.sneak() ? 15 : 0)
                  )
               )
               .orElse(null);
         }
      }
   }

   private class_265 bkctflqpmnptkckehdv(class_2680 var1, class_2338 var2) {
      return var1.method_26194(this.bifgtrungwwbqkvrggm, var2, class_3726.method_67715(this.bdprbmnmgjuoggvwzjo))
         .method_1096(var2.method_10263(), var2.method_10264(), var2.method_10260());
   }

   private static boolean bkctflqpmnptkckehdv(class_265 var0, class_238 var1) {
      return class_259.method_1074(var0, class_259.method_1078(var1), class_247.field_16896);
   }

   public bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv bvvjsfohvxmiundfxqx(class_2338 var1, boolean var2) {
      return this.bkctflqpmnptkckehdv(var1, var2, this.bdprbmnmgjuoggvwzjo.method_33571());
   }

   public bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_2338 var1, boolean var2, class_243 var3) {
      return (bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv)this.bkctflqpmnptkckehdv(var1, var3, var2, null)
         .stream()
         .min(Comparator.comparingDouble(var1x -> Math.abs(buyqnnfipfccvsmjvwp(var1x.yaw() - this.bdprbmnmgjuoggvwzjo.method_36454()))))
         .orElse(null);
   }

   public bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(class_2338 var1, class_243 var2) {
      if (bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(this.bifgtrungwwbqkvrggm, var1) && bqvdvpmbaqjnapcphxm(this.bifgtrungwwbqkvrggm.method_8320(var1))) {
         for (double var6 : new double[]{0.9, 0.98, 0.75, 0.5}) {
            for (double var11 : new double[]{0.5, 0.15, 0.85}) {
               for (double var16 : new double[]{0.5, 0.15, 0.85}) {
                  class_243 var18 = new class_243(var1.method_10263() + var11, var1.method_10264() + var6, var1.method_10260() + var16);
                  if (!(var2.method_1025(var18) > this.bkligjpjfgtkmmgqslp() * this.bkligjpjfgtkmmgqslp())) {
                     float[] var19 = bssjifcbliuubueddkh(var2, var18);
                     if (this.bfpwxuviwarixrrqafp()) {
                        var19[0] = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(var19[0]);
                        var19[1] = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(var19[1]);
                     }

                     class_3965 var20 = this.bkctflqpmnptkckehdv(var2, var19[0], var19[1], class_242.field_1345);
                     if (var20.method_17783() == class_240.field_1332 && var20.method_17777().equals(var1)) {
                        class_3966 var21 = this.bkctflqpmnptkckehdv(var2, var19[0], var19[1], this.bkligjpjfgtkmmgqslp());
                        if (var21 == null || !(var2.method_1025(var21.method_17784()) < var2.method_1025(var20.method_17784()) - 1.0E-4)) {
                           return new bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv(var20, var19[0], var19[1], false, null);
                        }
                     }
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv benumylyzzmtucdkghr(class_2338 var1, boolean var2, class_243 var3) {
      if (var2) {
         return this.bkctflqpmnptkckehdv(var1, true, var3);
      } else {
         for (class_2350 var7 : class_2350.values()) {
            class_2338 var8 = var1.method_10093(var7.method_10153());
            if (!(this.bifgtrungwwbqkvrggm.method_8320(var8).method_26204() instanceof class_2402)) {
               for (bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var10 : this.bkctflqpmnptkckehdv(
                  var8, var3, brdmrfeixepxqautxdi(this.bifgtrungwwbqkvrggm.method_8320(var8)), var7
               )) {
                  if (var10.hit().method_17780() == var7) {
                     return var10;
                  }
               }
            }
         }

         return null;
      }
   }

   private bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv bxqegnymqbwnrqvpjqo(class_2338 var1) {
      for (class_2350 var5 : class_2350.values()) {
         class_2338 var6 = var1.method_10093(var5.method_10153());

         for (bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var8 : this.bkctflqpmnptkckehdv(
            var6, this.bdprbmnmgjuoggvwzjo.method_33571(), brdmrfeixepxqautxdi(this.bifgtrungwwbqkvrggm.method_8320(var6)), var5
         )) {
            if (var8.hit().method_17780() == var5) {
               return var8;
            }
         }
      }

      return null;
   }

   private List<bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv> bkctflqpmnptkckehdv(class_2338 var1, class_243 var2, boolean var3, class_2350 var4) {
      ArrayList var5 = new ArrayList();
      if (!bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(this.bifgtrungwwbqkvrggm, var1)) {
         return var5;
      } else {
         for (class_238 var7 : this.bifgtrungwwbqkvrggm.method_8320(var1).method_26218(this.bifgtrungwwbqkvrggm, var1).method_1090()) {
            for (class_2350 var11 : class_2350.values()) {
               for (double var15 : new double[]{0.04, 0.5, 0.96}) {
                  for (double var20 : new double[]{0.04, 0.5, 0.96}) {
                     if (var4 == null || var11 == var4) {
                        double var22 = var7.field_1323 + (var7.field_1320 - var7.field_1323) * var15;
                        double var24 = var7.field_1322 + (var7.field_1325 - var7.field_1322) * var20;
                        double var26 = var7.field_1321 + (var7.field_1324 - var7.field_1321) * var20;
                        switch (var11) {
                           case field_11036:
                              var24 = var7.field_1325;
                              var26 = var7.field_1321 + (var7.field_1324 - var7.field_1321) * var20;
                              break;
                           case field_11033:
                              var24 = var7.field_1322;
                              var26 = var7.field_1321 + (var7.field_1324 - var7.field_1321) * var20;
                              break;
                           case field_11039:
                              var22 = var7.field_1323;
                              var24 = var7.field_1322 + (var7.field_1325 - var7.field_1322) * var15;
                              break;
                           case field_11034:
                              var22 = var7.field_1320;
                              var24 = var7.field_1322 + (var7.field_1325 - var7.field_1322) * var15;
                              break;
                           case field_11043:
                              var26 = var7.field_1321;
                              break;
                           case field_11035:
                              var26 = var7.field_1324;
                        }

                        class_243 var28 = new class_243(var1.method_10263() + var22, var1.method_10264() + var24, var1.method_10260() + var26);
                        if (!(var2.method_1025(var28) > this.bkligjpjfgtkmmgqslp() * this.bkligjpjfgtkmmgqslp())) {
                           float[] var29 = bssjifcbliuubueddkh(var2, var28);
                           if (this.bfpwxuviwarixrrqafp()) {
                              var29[0] = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(var29[0]);
                              var29[1] = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(var29[1]);
                           }

                           class_3965 var30 = this.bkctflqpmnptkckehdv(var2, var29[0], var29[1], class_242.field_1348);
                           if (var30.method_17783() == class_240.field_1332
                              && var30.method_17777().equals(var1)
                              && var30.method_17780() == var11
                              && !var30.method_17781()) {
                              class_3966 var31 = this.bkctflqpmnptkckehdv(var2, var29[0], var29[1], this.bkligjpjfgtkmmgqslp());
                              if (var31 == null || !(var2.method_1025(var31.method_17784()) < var2.method_1025(var30.method_17784()) - 1.0E-4)) {
                                 var5.add(new bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv(var30, var29[0], var29[1], var3, null));
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var5;
      }
   }

   private class_1750 bkctflqpmnptkckehdv(class_1799 var1, final bmsiagvvqmtpsklemjm.bkctflqpmnptkckehdv var2) {
      final class_2350 var3 = new class_2350[]{class_2350.field_11035, class_2350.field_11039, class_2350.field_11043, class_2350.field_11034}[(int)Math.floor(
            var2.yaw() / 90.0 + 0.5
         )
         & 3];
      final class_243 var4 = befdkyxdvwlsgqbwruu(var2.yaw(), var2.pitch());
      final ArrayList var5 = new ArrayList(List.of(class_2350.values()));
      var5.sort(
         Comparator.comparingDouble(
            var1x -> -(var1x.method_10148() * var4.field_1352 + var1x.method_10164() * var4.field_1351 + var1x.method_10165() * var4.field_1350)
         )
      );
      return new class_1750(this.bdprbmnmgjuoggvwzjo, class_1268.field_5808, var1, var2.hit()) {
         public class_2350 method_8042() {
            return var3;
         }

         public float method_8044() {
            return var2.yaw();
         }

         public class_2350 method_7715() {
            return (class_2350)var5.getFirst();
         }

         public class_2350 method_32760() {
            return var4.field_1351 >= 0.0 ? class_2350.field_11036 : class_2350.field_11033;
         }

         public class_2350[] method_7718() {
            ArrayList var1x = new ArrayList(var5);
            if (!this.method_7717()) {
               class_2350 var2x = this.method_8038().method_10153();
               var1x.remove(var2x);
               var1x.add(0, var2x);
            }

            return (class_2350[])var1x.toArray(class_2350[]::new);
         }

         public boolean method_8046() {
            return var2.sneak();
         }
      };
   }

   private bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(class_1792 var1, boolean var2) {
      if (var1 instanceof class_1747 var3 && var3.method_7711() instanceof class_2480) {
         var2 = false;
      }

      if (this.bdprbmnmgjuoggvwzjo.field_7512 != this.bdprbmnmgjuoggvwzjo.field_7498) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Close the owned menu before changing world-action items");
      } else if (this.bdprbmnmgjuoggvwzjo.method_31548().method_67532() != this.bqonzdutbxjacowroxo) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Paused after a manual hotbar change");
      } else if (bkctflqpmnptkckehdv(this.bdprbmnmgjuoggvwzjo.method_6047(), var1, var2)) {
         return null;
      } else {
         int var4 = this.bssjifcbliuubueddkh(class_7923.field_41178.method_10221(var1).toString(), var2);
         return var4 < 0 ? bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.item(class_7923.field_41178.method_10221(var1).toString()) : this.byisrsvtgxhvdrxvson(var4);
      }
   }

   private bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx byisrsvtgxhvdrxvson(int var1) {
      if (this.bdprbmnmgjuoggvwzjo.field_7512 != this.bdprbmnmgjuoggvwzjo.field_7498) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Close the owned menu before changing world-action items");
      } else if (this.bdprbmnmgjuoggvwzjo.method_31548().method_67532() != this.bqonzdutbxjacowroxo) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Paused after a manual hotbar change");
      } else if (!bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(this.bdprbmnmgjuoggvwzjo, this.bifgtrungwwbqkvrggm, this.bpadmeeywgyfafdxycz)) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Waiting for native slot ownership");
      } else {
         if (var1 < 9) {
            this.bdprbmnmgjuoggvwzjo.method_31548().method_61496(var1);
            this.bqonzdutbxjacowroxo = var1;
         } else {
            bjjgvjuycdfylyejgkz.bkctflqpmnptkckehdv(
               this.bdprbmnmgjuoggvwzjo.field_7498.field_7763, var1, this.bdpdnrxfewpufxhvtaw, bjjgvjuycdfylyejgkz.bkctflqpmnptkckehdv.SWAP
            );
            this.bdprbmnmgjuoggvwzjo.method_31548().method_61496(this.bdpdnrxfewpufxhvtaw);
            this.bqonzdutbxjacowroxo = this.bdpdnrxfewpufxhvtaw;
         }

         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.waitFor("Preparing the owned material slot");
      }
   }

   private bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx birpqleqprxcibweadv() {
      if (this.bdprbmnmgjuoggvwzjo.method_31548().method_67532() != this.bqonzdutbxjacowroxo) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Paused after a manual hotbar change");
      } else if (bebkbgiicfwcoxzhjvh(this.bdprbmnmgjuoggvwzjo.method_6047())) {
         return null;
      } else {
         for (int var1 = 0; var1 < 36; var1++) {
            if (bebkbgiicfwcoxzhjvh(this.bdprbmnmgjuoggvwzjo.method_31548().method_5438(var1))) {
               return this.byisrsvtgxhvdrxvson(var1);
            }
         }

         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.item("A Silk Touch pickaxe in your inventory");
      }
   }

   private bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bffjuyiqivhzshjhmez() {
      if (this.bdprbmnmgjuoggvwzjo.method_31548().method_67532() != this.bqonzdutbxjacowroxo) {
         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.failed("Paused after a manual hotbar change");
      } else if (bkctflqpmnptkckehdv(this.bdprbmnmgjuoggvwzjo.method_6047(), class_1802.field_8550, true)
         && this.bdprbmnmgjuoggvwzjo.method_6047().method_7947() == 1) {
         return null;
      } else {
         for (int var1 = 0; var1 < 36; var1++) {
            if (bkctflqpmnptkckehdv(this.bdprbmnmgjuoggvwzjo.method_31548().method_5438(var1), class_1802.field_8550, true)
               && this.bdprbmnmgjuoggvwzjo.method_31548().method_5438(var1).method_7947() == 1) {
               return this.byisrsvtgxhvdrxvson(var1);
            }
         }

         return bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx.single("minecraft:bucket");
      }
   }

   private int bssjifcbliuubueddkh(String var1, boolean var2) {
      class_1792 var3 = (class_1792)bvqiejzylpczhrrieoc.get(var1);
      if (var3 == null) {
         return -1;
      } else {
         for (int var4 = 0; var4 < 36; var4++) {
            if (bkctflqpmnptkckehdv(this.bdprbmnmgjuoggvwzjo.method_31548().method_5438(var4), var3, var2)) {
               return var4;
            }
         }

         return -1;
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_1799 var0, class_1792 var1, boolean var2) {
      return !var0.method_7960() && var0.method_31574(var1) && (!var2 || class_1799.method_31577(var0, new class_1799(var1)));
   }

   public static boolean bebkbgiicfwcoxzhjvh(class_1799 var0) {
      if (!var0.method_7960() && var0.method_31573(class_3489.field_42614)) {
         class_9304 var1 = (class_9304)var0.method_58695(class_9334.field_49633, class_9304.field_49385);

         for (class_6880 var3 : var1.method_57534()) {
            if (var3.method_40225(class_1893.field_9099) && var1.method_57536(var3) > 0) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean bfpwxuviwarixrrqafp() {
      return this.biqvtjzjoaxrjjjaazt instanceof bapaeqawaqkrfczvifo var1 && var1.bbpoeicgalovptcdsup();
   }

   private com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan bsjnupasnwedysqzhah() {
      return this.biqvtjzjoaxrjjjaazt instanceof com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan var1 ? var1 : null;
   }

   private class_1269 brtrqdjaojhkiehriqq(Supplier<class_1269> var1) {
      if (!this.bfpwxuviwarixrrqafp()) {
         return (class_1269)var1.get();
      } else {
         com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan var2 = this.bsjnupasnwedysqzhah();
         if (var2 != null && var2.bfnsuzvcsbyccduijpu()) {
            Object var4;
            try (bkaofnzgxkgroplfqym var3 = bkaofnzgxkgroplfqym.benumylyzzmtucdkghr(var2, class_1268.field_5808)) {
               var4 = var3.ready() && this.bnyczljgrgrtfjswnvo() ? (class_1269)var1.get() : class_1269.field_5811;
            }

            return (class_1269)var4;
         } else {
            return class_1269.field_5811;
         }
      }
   }

   private class_1269 benumylyzzmtucdkghr(class_2338 var1, class_2680 var2, class_3965 var3) {
      if (!this.bfpwxuviwarixrrqafp()) {
         return bjjgvjuycdfylyejgkz.bjbuqboszjjecjhwvtr(var3);
      } else {
         com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan var4 = this.bsjnupasnwedysqzhah();
         if (var4 != null && var4.bfnsuzvcsbyccduijpu()) {
            class_9859 var6;
            try (bkaofnzgxkgroplfqym var5 = bkaofnzgxkgroplfqym.benumylyzzmtucdkghr(var4, class_1268.field_5808)) {
               if (var5.ready() && this.bnyczljgrgrtfjswnvo()) {
                  class_1799 var13 = this.bdprbmnmgjuoggvwzjo.method_6047();
                  if (var13.method_7909() instanceof class_1747 var7) {
                     class_1750 var15 = var7.method_16356(new class_1750(this.bdprbmnmgjuoggvwzjo, class_1268.field_5808, var13, var3));
                     if (var15 != null && var15.method_8037().equals(var1)) {
                        class_2680 var16 = ((BlockItemPlacementAccessor)var7).bullet$nativePlacementState(var15);
                        if (var16 != null && bkctflqpmnptkckehdv(var16, var2, true) && var16.method_26184(this.bifgtrungwwbqkvrggm, var1)) {
                           return bjjgvjuycdfylyejgkz.bjbuqboszjjecjhwvtr(var3);
                        }

                        return class_1269.field_5811;
                     }

                     return class_1269.field_5811;
                  }

                  return class_1269.field_5811;
               }

               var6 = class_1269.field_5811;
            }

            return var6;
         } else {
            return class_1269.field_5811;
         }
      }
   }

   private boolean bxdqzobyltkxlokvcvp(Runnable var1) {
      if (!this.bfpwxuviwarixrrqafp()) {
         var1.run();
         return true;
      } else {
         com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan var2 = this.bsjnupasnwedysqzhah();
         if (var2 != null && var2.bfnsuzvcsbyccduijpu()) {
            boolean var4;
            try (bkaofnzgxkgroplfqym var3 = bkaofnzgxkgroplfqym.benumylyzzmtucdkghr(var2, class_1268.field_5808)) {
               if (var3.ready() && this.bnyczljgrgrtfjswnvo()) {
                  var1.run();
                  return true;
               }

               var4 = false;
            }

            return var4;
         } else {
            return false;
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_3965 var1, boolean var2) {
      if (!this.poseReady()) {
         return false;
      } else {
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var3 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         class_243 var4 = new class_243(var3.x(), var3.y() + var3.eyeHeight(), var3.z());
         class_3965 var5 = this.bkctflqpmnptkckehdv(var4, var3.yaw(), var3.pitch(), var2 ? class_242.field_1345 : class_242.field_1348);
         if (var5.method_17783() == class_240.field_1332 && var5.method_17777().equals(var1.method_17777()) && var5.method_17780() == var1.method_17780()) {
            class_3966 var6 = this.bkctflqpmnptkckehdv(var4, var3.yaw(), var3.pitch(), this.bkligjpjfgtkmmgqslp());
            return var6 == null || var4.method_1025(var6.method_17784()) >= var4.method_1025(var5.method_17784()) - 1.0E-4;
         } else {
            return false;
         }
      }
   }

   public boolean poseReady() {
      if (this.bnyczljgrgrtfjswnvo()
         && bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this.biqvtjzjoaxrjjjaazt)
         && bbcajhubpjjjivgrnqs.bgrghgjujnnndswdext()
         && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null) {
         com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan var1 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
         float var2 = this.bdprbmnmgjuoggvwzjo.method_36454();
         float var3 = this.bdprbmnmgjuoggvwzjo.method_36455();
         if (this.bfpwxuviwarixrrqafp()) {
            com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan var4 = this.bsjnupasnwedysqzhah();
            if (var4 == null || !var4.bfnsuzvcsbyccduijpu() || var1 != var4) {
               return false;
            }

            var2 = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(var4.bijbulkryqytymwnzzg());
            var3 = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(var4.bbrhegaptrijiyhlren());
         } else if (var1 != null) {
            return false;
         }

         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var5 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         return bqdnwialmgazjchfykn.benumylyzzmtucdkghr(
               var5,
               this.bpadmeeywgyfafdxycz,
               this.bdprbmnmgjuoggvwzjo,
               this.bifgtrungwwbqkvrggm,
               this.bdprbmnmgjuoggvwzjo.method_23317(),
               this.bdprbmnmgjuoggvwzjo.method_23318(),
               this.bdprbmnmgjuoggvwzjo.method_23321(),
               this.bdprbmnmgjuoggvwzjo.method_5751()
            )
            && Math.abs(buyqnnfipfccvsmjvwp(var5.yaw() - var2)) < 0.5
            && Math.abs(var5.pitch() - var3) < 0.5;
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_3965 var1, class_242 var2) {
      if (this.bfpwxuviwarixrrqafp()) {
         if (!this.poseReady()) {
            return false;
         } else {
            bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var5 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
            class_3965 var4 = this.bkctflqpmnptkckehdv(new class_243(var5.x(), var5.y() + var5.eyeHeight(), var5.z()), var5.yaw(), var5.pitch(), var2);
            return var4.method_17783() == class_240.field_1332 && var4.method_17777().equals(var1.method_17777()) && var4.method_17780() == var1.method_17780();
         }
      } else {
         class_3965 var3 = this.bkctflqpmnptkckehdv(
            this.bdprbmnmgjuoggvwzjo.method_33571(), this.bdprbmnmgjuoggvwzjo.method_36454(), this.bdprbmnmgjuoggvwzjo.method_36455(), var2
         );
         return var3.method_17783() == class_240.field_1332 && var3.method_17777().equals(var1.method_17777()) && var3.method_17780() == var1.method_17780();
      }
   }

   public void bmcrhxqphfgtfqrwrvy(int var1) {
      this.bvxjujdvjjzcxingmde = Math.max(50, Math.min(1500, var1)) * 1000000L;
   }

   public void btugstcvpxyabfnqala(int var1) {
      this.bioepenvjreupaenmsp = Math.max(1000, Math.min(10000, var1)) * 1000000L;
   }

   private boolean bmvlrepeqnjgchbmvma() {
      return System.nanoTime() - this.bilkwtmedmanflnbzpo >= this.bvxjujdvjjzcxingmde;
   }

   private double bkligjpjfgtkmmgqslp() {
      return Math.max(0.0, this.bdprbmnmgjuoggvwzjo.method_55754() - 0.5);
   }

   private class_3965 bkctflqpmnptkckehdv(class_243 var1, float var2, float var3, class_242 var4) {
      return this.bifgtrungwwbqkvrggm
         .method_17742(
            new class_3959(
               var1,
               var1.method_1019(befdkyxdvwlsgqbwruu(var2, var3).method_1021(this.bkligjpjfgtkmmgqslp())),
               class_3960.field_17559,
               var4,
               this.bdprbmnmgjuoggvwzjo
            )
         );
   }

   private class_3966 bkctflqpmnptkckehdv(class_243 var1, float var2, float var3, double var4) {
      class_243 var6 = befdkyxdvwlsgqbwruu(var2, var3).method_1021(var4);
      return class_1675.method_18075(
         this.bdprbmnmgjuoggvwzjo,
         var1,
         var1.method_1019(var6),
         this.bdprbmnmgjuoggvwzjo.method_5829().method_18804(var6).method_1014(1.0),
         var0 -> !var0.method_7325() && var0.method_5863(),
         var4 * var4
      );
   }

   private static boolean brdmrfeixepxqautxdi(class_2680 var0) {
      String var1 = class_7923.field_41175.method_10221(var0.method_26204()).toString();
      return var0.method_31709()
         || var1.contains("door")
         || var1.contains("fence_gate")
         || var1.contains("note_block")
         || var1.contains("repeater")
         || var1.contains("lever")
         || var1.contains("button");
   }

   public static boolean bqvdvpmbaqjnapcphxm(class_2680 var0) {
      return var0.method_26227().method_15767(class_3486.field_15517) && var0.method_26227().method_15771();
   }

   public static boolean bkctflqpmnptkckehdv(class_2680 var0, class_2680 var1, boolean var2) {
      if (var0.method_26204() != var1.method_26204()) {
         return false;
      } else {
         for (class_2769 var4 : var1.method_28501()) {
            String var5 = var4.method_11899();
            if (!bzoonmcvkjwbruxrgus.contains(var5)
               && !bveoglxhukgaeovitae.contains(var5)
               && (!var5.equals("type") || !(var1.method_26204() instanceof class_2281))
               && (!var2 || !Set.of("pickles", "delay", "note", "open").contains(var5))
               && !var0.method_11654(var4).equals(var1.method_11654(var4))) {
               return false;
            }
         }

         return true;
      }
   }

   public static boolean bfxqezogxjgsojjjzvw(class_2680 var0, class_2680 var1) {
      if (!bkctflqpmnptkckehdv(var0, var1, false)) {
         return false;
      } else {
         for (class_2769 var3 : var1.method_28501()) {
            if ((var3.method_11899().equals("shape") || var3.method_11899().equals("type")) && !var0.method_11654(var3).equals(var1.method_11654(var3))) {
               return false;
            }
         }

         return true;
      }
   }

   public static class_2680 bvkoqxjmaylrctwytgg(String var0) {
      String var1 = bekhfizzszzowbgsven.blockId(var0);
      class_2248 var2 = (class_2248)btyiwsnqduedggqwyiy.get(var1);
      if (var2 == null) {
         for (class_2248 var4 : class_7923.field_41175) {
            btyiwsnqduedggqwyiy.put(class_7923.field_41175.method_10221(var4).toString(), var4);
         }

         var2 = (class_2248)btyiwsnqduedggqwyiy.get(var1);
      }

      if (var2 == null) {
         throw new IllegalArgumentException("Unknown construction block " + var1);
      } else {
         class_2680 var11 = var2.method_9564();
         int var12 = var0.indexOf(91);
         if (var12 >= 0) {
            for (String var8 : var0.substring(var12 + 1, var0.length() - 1).split(",")) {
               String[] var9 = var8.split("=", 2);
               class_2769 var10 = var11.method_26204().method_9595().method_11663(var9[0]);
               if (var10 == null || var9.length != 2) {
                  throw new IllegalArgumentException("Invalid construction property");
               }

               var11 = benumylyzzmtucdkghr(var11, var10, var9[1]);
            }
         }

         return var11;
      }
   }

   private static class_2680 benumylyzzmtucdkghr(class_2680 var0, class_2769 var1, String var2) {
      return (class_2680)var0.method_11657(var1, (Comparable)var1.method_11900(var2).orElseThrow());
   }

   public static String bkqwgsrictoqtiazwbn(class_1799 var0) {
      return var0.method_7960() ? "" : class_7923.field_41178.method_10221(var0.method_7909()).toString();
   }

   public static class_238 bowcxqfcmiqxuqqpbbc(double var0, double var2, double var4) {
      return new class_238(var0 - 0.29, var2 + 0.005, var4 - 0.29, var0 + 0.29, var2 + 1.79, var4 + 0.29);
   }

   public static float[] bssjifcbliuubueddkh(class_243 var0, class_243 var1) {
      class_243 var2 = var1.method_1020(var0);
      return new float[]{
         (float)(Math.toDegrees(Math.atan2(var2.field_1350, var2.field_1352)) - 90.0),
         (float)(-Math.toDegrees(Math.atan2(var2.field_1351, Math.hypot(var2.field_1352, var2.field_1350))))
      };
   }

   private static class_243 befdkyxdvwlsgqbwruu(float var0, float var1) {
      double var2 = Math.toRadians(var0);
      double var4 = Math.toRadians(var1);
      return new class_243(-Math.sin(var2) * Math.cos(var4), -Math.sin(var4), Math.cos(var2) * Math.cos(var4));
   }

   private static float buyqnnfipfccvsmjvwp(float var0) {
      float var1 = var0 % 360.0F;
      return var1 >= 180.0F ? var1 - 360.0F : (var1 < -180.0F ? var1 + 360.0F : var1);
   }

   public interface benumylyzzmtucdkghr {
      void bowcxqfcmiqxuqqpbbc(float var1, float var2);

      void bxanmmhnpahbrczmxmt(boolean var1);

      boolean buyqnnfipfccvsmjvwp(class_2338 var1);

      boolean btaykxshdwqketntxcm(class_2338 var1);

      void bkctflqpmnptkckehdv(class_2338 var1, class_2680 var2, class_2680 var3, boolean var4);
   }

   public static enum bfxqezogxjgsojjjzvw {
      WAITING,
      DONE,
      NEED_ITEM,
      NO_CONTACT,
      FAILED;
   }

   public record bgwhwihbukxgcmfkmlw(class_638 world, class_746 player, Object connection, class_2338 position, class_2680 expected, long watermark) {
   }

   public record bkctflqpmnptkckehdv(class_3965 hit, float yaw, float pitch, boolean sneak, class_2680 proposed) {
   }

   private record brtrqdjaojhkiehriqq(class_2338 position, bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv ticket) {
   }

   private record bsxubcxqdnuuobulofm(
      String key,
      class_2338 pos,
      class_2680 before,
      class_2680 expected,
      long watermark,
      Predicate<class_2680> matches,
      long started,
      boolean mining,
      boolean temporary,
      bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv ticket
   ) {
      private bsxubcxqdnuuobulofm(
         String var1, class_2338 var2, class_2680 var3, class_2680 var4, long var5, Predicate<class_2680> var7, long var8, boolean var10, boolean var11
      ) {
         this(var1, var2, var3, var4, var5, var7, var8, var10, var11, null);
      }
   }

   public record bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw kind, String message, String item, boolean singleStack) {
      public bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw var1, String var2, String var3) {
         this(var1, var2, var3, false);
      }

      static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx waitFor(String var0) {
         return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.WAITING, var0, "");
      }

      static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx done() {
         return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE, "Received the requested block state", "");
      }

      static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx item(String var0) {
         return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NEED_ITEM, "Need " + var0, var0);
      }

      static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx single(String var0) {
         return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NEED_ITEM, "Need one unstacked " + var0, var0, true);
      }

      static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx failed(String var0) {
         return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED, var0, "");
      }
   }
}
