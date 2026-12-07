package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1802;

public final class bjbuqboszjjecjhwvtr extends com.bulletclient.client.util.cart.bvgzgwrclrwtmyyzdmz {
   private static final int bjqiawgxdiebmxeayzf = 20;
   private static bjbuqboszjjecjhwvtr biribzdxclpjzxxhsog;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blmrbbadeesivaszqmh = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Pop Range", 5.0, 2.0, 8.0, false, 0.1)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq broksstvdqirbjquaee = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Cart Offset", 2.0, 1.0, 3.0, false, 0.1)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnosgvqqevubrhntidd = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Place Cover", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpvasqasunmfrxjnwuq = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Skip Friends", true)
   );
   private class_1309 bilhlffldbesjtpcsue;
   private class_1309 bmypbhmhlryqeygrdgx;
   private int btkcgykkrdvacqewbvj = Integer.MIN_VALUE;
   private int bfolkmlmaswzhopkuyo;
   private int bdhdpgrbgfntwequghh;
   private boolean bbupygbcxfsdtbvfgdn;
   private String bekucnyettjfcaftlsb;

   public bjbuqboszjjecjhwvtr() {
      super("CartPop", "Ignite a TNT cart after an opponent pops with a loaded crossbow or Flame bow");
      biribzdxclpjzxxhsog = this;
      this.bjtllsdzzkunwudexjh.bwbfwjpdzjbljkjxmxl();
   }

   public static bjbuqboszjjecjhwvtr btiyqnifuxqhiqzrzja() {
      return biribzdxclpjzxxhsog;
   }

   @Override
   protected void brqbikeliilxwbssqfw() {
      this.bbupygbcxfsdtbvfgdn = true;
   }

   @Override
   protected boolean basehwttcmxukztdkmk() {
      return true;
   }

   @Override
   protected void bwozmanekcobhsxrjcd() {
      this.bhwsyceedqtibhozykq("Waiting for an opponent's totem pop");
   }

   public static void bcfpuxispeuznnnukaq(class_1297 var0) {
      bjbuqboszjjecjhwvtr var1 = biribzdxclpjzxxhsog;
      if (var1 != null
         && var0 instanceof class_1309 var2
         && var1.bkcfwufbsqqnrzzxtod()
         && (!var1.bbupygbcxfsdtbvfgdn || var1.blhvcizlcbaeseyhyoa())
         && var1.batqmzqcbmuzfjtbnmu(var2)) {
         int var3 = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
         class_1309 var4 = var1.bilhlffldbesjtpcsue;
         if (var4 == null
            || var4 == var2
            || var3 - var1.bfolkmlmaswzhopkuyo >= 20
            || !var1.batqmzqcbmuzfjtbnmu(var4)
            || !var4.method_5805()
            || !(var1.bxlmatrogqhhngijwkl.field_1724.method_5858(var4) <= var1.bxlmatrogqhhngijwkl.field_1724.method_5858(var2))) {
            var1.bilhlffldbesjtpcsue = var2;
            var1.bfolkmlmaswzhopkuyo = var3;
            var1.bdhdpgrbgfntwequghh = var3;
            var1.bekucnyettjfcaftlsb = "No reachable cart placement";
         }
      }
   }

   private boolean batqmzqcbmuzfjtbnmu(class_1309 var1) {
      return var1 instanceof class_1657 var2
         && var2 != this.bxlmatrogqhhngijwkl.field_1724
         && var2.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && !var2.method_31481()
         && !var2.method_7325()
         && !var2.method_5655()
         && !var2.method_31549().field_7480
         && this.bxlmatrogqhhngijwkl.field_1724.method_5858(var2)
            <= this.blmrbbadeesivaszqmh.bhjfvyxsgudcgswdbor() * this.blmrbbadeesivaszqmh.bhjfvyxsgudcgswdbor()
         && !bgwhwihbukxgcmfkmlw.bgqurtxjxahwllrsdlj(var2)
         && (!this.bpvasqasunmfrxjnwuq.bmwcsftxhkayxvxszyk() || !com.bulletclient.client.module.modules.misc.bgwhwihbukxgcmfkmlw.bguzchkgaerlcaaekld(var2));
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      super.btxykcrfqkgyotvisbe();
      this.bupcrpzhajjdsrkbiyv();
   }

   public void bupcrpzhajjdsrkbiyv() {
      int var1 = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
      if (this.btkcgykkrdvacqewbvj != var1) {
         this.btkcgykkrdvacqewbvj = var1;
         if (this.bmypbhmhlryqeygrdgx != null && this.bkwjkhuwruzwnrmsynf() && !this.bmypbhmhlryqeygrdgx.method_5805()) {
            this.bjbuqboszjjecjhwvtr("Target ended", true);
         }

         if (!this.bkwjkhuwruzwnrmsynf()) {
            this.bmypbhmhlryqeygrdgx = null;
         }

         class_1309 var2 = this.bilhlffldbesjtpcsue;
         if (var2 != null) {
            if (this.bkcfwufbsqqnrzzxtod() && (!this.bbupygbcxfsdtbvfgdn || this.blhvcizlcbaeseyhyoa()) && this.batqmzqcbmuzfjtbnmu(var2)) {
               int var3 = var1 - this.bfolkmlmaswzhopkuyo;
               if (var3 >= 20) {
                  this.bilhlffldbesjtpcsue = null;
                  this.bdbogxrrtsmjzecmpcg(this.bekucnyettjfcaftlsb);
               } else if (!var2.method_5805() || var2.method_29504()) {
                  this.bekucnyettjfcaftlsb = "Target did not recover after the pop";
               } else if (this.bpezdujbwnhatchftmy()) {
                  this.bekucnyettjfcaftlsb = "Another cart action is still active";
               } else if (var1 - this.bdhdpgrbgfntwequghh >= 0) {
                  this.bdhdpgrbgfntwequghh = var1 + 3;
                  if (!this.bqvfnbleutdmpguxhqn(var0 -> var0.method_31574(class_1802.field_8069))) {
                     this.bekucnyettjfcaftlsb = "Need a TNT minecart in the hotbar or offhand";
                  } else {
                     boolean var4 = this.bqvfnbleutdmpguxhqn(com.bulletclient.client.util.cart.bvgzgwrclrwtmyyzdmz::bxhalziuoxdqhqptgba);
                     boolean var5 = this.bqvfnbleutdmpguxhqn(
                        var1x -> this.blklinadntqrwjehngz(var1x) && !this.bxlmatrogqhhngijwkl.field_1724.method_18808(var1x).method_7960()
                     );
                     if (!var4 && !var5) {
                        this.bekucnyettjfcaftlsb = "Need an arrow-loaded crossbow or a Flame bow with an arrow";
                     } else {
                        com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var6 = this.bdalvgitgwzfoxvpswj();
                        com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var7 = var4
                           ? com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(
                              this.bxlmatrogqhhngijwkl.field_1687,
                              this.bxlmatrogqhhngijwkl.field_1724,
                              var2,
                              this.broksstvdqirbjquaee.bhjfvyxsgudcgswdbor(),
                              com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.CROSSBOW,
                              var6
                           )
                           : null;
                        if (var7 == null && var5) {
                           var7 = com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(
                              this.bxlmatrogqhhngijwkl.field_1687,
                              this.bxlmatrogqhhngijwkl.field_1724,
                              var2,
                              this.broksstvdqirbjquaee.bhjfvyxsgudcgswdbor(),
                              com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.FLAME_BOW,
                              var6
                           );
                        }

                        if (var7 != null) {
                           if (this.bkctflqpmnptkckehdv(
                              var7,
                              1,
                              new com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(
                                 true, true, this.bnosgvqqevubrhntidd.bmwcsftxhkayxvxszyk()
                              ),
                              60
                           )) {
                              this.bmypbhmhlryqeygrdgx = var2;
                              this.bilhlffldbesjtpcsue = null;
                           } else {
                              this.bekucnyettjfcaftlsb = this.bnfiksxhvqhbkefhdec.startsWith("Waiting for ")
                                 ? this.bnfiksxhvqhbkefhdec
                                 : "The hand or inventory is still busy";
                           }
                        } else {
                           if (!var6.rail()) {
                              this.bekucnyettjfcaftlsb = "Need a reachable rail or a rail in the hotbar";
                           } else if (var4 && !var5 && !var6.flint()) {
                              this.bekucnyettjfcaftlsb = "Need reachable fire or flint and steel in the hotbar";
                           } else {
                              this.bekucnyettjfcaftlsb = "No reachable rail with a clear ignition path";
                           }
                        }
                     }
                  }
               }
            } else {
               this.bilhlffldbesjtpcsue = null;
            }
         }
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bbupygbcxfsdtbvfgdn = false;
      this.bilhlffldbesjtpcsue = this.bmypbhmhlryqeygrdgx = null;
      super.bucesqkqtpivjgfahau();
   }

   @Override
   protected void bzrotczpxiflmprrrph() {
      this.bilhlffldbesjtpcsue = this.bmypbhmhlryqeygrdgx = null;
      this.btkcgykkrdvacqewbvj = Integer.MIN_VALUE;
   }
}
