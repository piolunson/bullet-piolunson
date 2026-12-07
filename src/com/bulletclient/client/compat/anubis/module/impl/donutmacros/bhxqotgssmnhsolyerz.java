package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

@Environment(EnvType.CLIENT)
final class bhxqotgssmnhsolyerz {
   private static final int bnyexkkzvlqterlydpo = 45;
   private static final int bkjwpeiccpadcusjehg = 13;
   private static final long bphkvvqsjushkdmmxlp = 10000L;
   private static final long bpicriromaljdzfadkb = 8000L;
   private static final long bawpggbcotbetrjbzgj = 5000L;
   private final btewvctgzwuxdhjclwb bcxhokbjpskebaflvda;
   private final btktsyzjpevueiiqpxe bywqpoamkpiqzockhrh;
   private final bvgzgwrclrwtmyyzdmz bdixuqrgkyyhgsznrym;
   private final bxncoqjatpdqxpxgouc bzmropeyfgqqhzajmgt;
   private long btmyasqaxzyhiihgehx;

   bhxqotgssmnhsolyerz(btewvctgzwuxdhjclwb var1) {
      this.bcxhokbjpskebaflvda = var1;
      this.bywqpoamkpiqzockhrh = var1.bhlbjwbsffigvldrbic;
      this.bdixuqrgkyyhgsznrym = var1.bnmjftcrgjwclpvhfyc;
      this.bzmropeyfgqqhzajmgt = var1.byudropmznhzihcmxjt;
   }

   private void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1) {
      this.bcxhokbjpskebaflvda.benumylyzzmtucdkghr(var1);
   }

   private static bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw btaykxshdwqketntxcm(String var0) {
      return new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw(var0);
   }

   boolean bbcajhubpjjjivgrnqs() {
      long var1 = System.currentTimeMillis();
      if (var1 < this.btmyasqaxzyhiihgehx) {
         return false;
      } else {
         this.btmyasqaxzyhiihgehx = var1 + this.bcxhokbjpskebaflvda.bfxgrfjpqthfzwfmwxj.orderCheckMs();
         if (!this.bnsscseeihlhsaogcxy()) {
            return false;
         } else {
            int var3 = this.bywqpoamkpiqzockhrh
               .<Integer>bkctflqpmnptkckehdv(() -> bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(var1x -> var1x.method_31574(this.bzmropeyfgqqhzajmgt.item()), 45));
            if (var3 >= 0) {
               return this.bqvdvpmbaqjnapcphxm(var3) > 0;
            } else {
               this.bdixuqrgkyyhgsznrym.bjsgadaoxdgypzjgjtj();
               long var4 = this.btbcbyfsotqsqmllqba();
               if (var4 <= 0L) {
                  return false;
               } else {
                  this.bxdqzobyltkxlokvcvp(var4);
                  return false;
               }
            }
         }
      }
   }

   private boolean bnsscseeihlhsaogcxy() {
      return bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(this.bywqpoamkpiqzockhrh, this.bdixuqrgkyyhgsznrym, this::benumylyzzmtucdkghr);
   }

   private boolean bfnwcihedjnezayknum() {
      return bjbuqboszjjecjhwvtr.bfnwcihedjnezayknum();
   }

   private static boolean bvvjsfohvxmiundfxqx(class_1799 var0) {
      return bjbuqboszjjecjhwvtr.bvvjsfohvxmiundfxqx(var0);
   }

   private int bqvdvpmbaqjnapcphxm(int var1) {
      String var2 = this.bdixuqrgkyyhgsznrym.fingerprint();
      this.bdixuqrgkyyhgsznrym.bkctflqpmnptkckehdv(var1, 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP);
      boolean var3 = this.bywqpoamkpiqzockhrh
         .bkctflqpmnptkckehdv(
            () -> bvgzgwrclrwtmyyzdmz.bixuykhuwvjsdcaxaeb() && !this.bfnwcihedjnezayknum() && !bvgzgwrclrwtmyyzdmz.bagrdiehfoleyifnkvk().equals(var2), 2000L
         );
      if (!var3) {
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Your order did not open.")
         );
         this.bdixuqrgkyyhgsznrym.bjsgadaoxdgypzjgjtj();
         return 0;
      } else {
         this.bywqpoamkpiqzockhrh.bupjcdexpmkvgzzrtxp(1000L);
         int[] var4 = this.bywqpoamkpiqzockhrh.bkctflqpmnptkckehdv(() -> {
            List var0 = bvgzgwrclrwtmyyzdmz.bmthgmwfgwnulgfkqus();
            int var1x = -1;

            for (int var2x = 0; var2x < var0.size(); var2x++) {
               class_1799 var3x = (class_1799)var0.get(var2x);
               if (!var3x.method_7960()) {
                  String var4x = bvgzgwrclrwtmyyzdmz.bfxqezogxjgsojjjzvw(var3x);
                  if (var3x.method_31574(class_1802.field_8353) || var4x.contains("cancel")) {
                     return new int[]{1, -1};
                  }

                  if (var1x < 0 && var4x.contains("collect")) {
                     var1x = var2x;
                  }
               }
            }

            if (var1x < 0 && var0.size() > 13 && !((class_1799)var0.get(13)).method_7960()) {
               var1x = 13;
            }

            return new int[]{0, var1x};
         });
         if (var4[0] == 1) {
            this.benumylyzzmtucdkghr(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bgwhwihbukxgcmfkmlw("Your ")
                  .brtrqdjaojhkiehriqq(this.bzmropeyfgqqhzajmgt.displayName())
                  .bgwhwihbukxgcmfkmlw(" order is still filling.")
            );
            this.bdixuqrgkyyhgsznrym.bjsgadaoxdgypzjgjtj();
            return 0;
         } else if (var4[1] < 0) {
            this.benumylyzzmtucdkghr(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("No collect button in your order.")
            );
            this.bdixuqrgkyyhgsznrym.bjsgadaoxdgypzjgjtj();
            return 0;
         } else {
            String var5 = this.bdixuqrgkyyhgsznrym.fingerprint();
            this.bdixuqrgkyyhgsznrym.bkctflqpmnptkckehdv(var4[1], 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP);
            this.bywqpoamkpiqzockhrh.bupjcdexpmkvgzzrtxp(250L);
            this.bdixuqrgkyyhgsznrym.bvvjsfohvxmiundfxqx(var5, 2000L);
            this.bywqpoamkpiqzockhrh.bupjcdexpmkvgzzrtxp(150L);
            int var6 = 0;

            for (int var7 = 0;
               var7 < 6
                  && this.bywqpoamkpiqzockhrh.<Boolean>bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz::bixuykhuwvjsdcaxaeb)
                  && !this.bcxhokbjpskebaflvda.bqwldmlztkweodsmmvg();
               var7++
            ) {
               boolean var8 = false;
               List var9 = this.bdixuqrgkyyhgsznrym.bjiyifoxqitfnmmvpoz();

               for (int var10 = 0; var10 < var9.size(); var10++) {
                  class_1799 var11 = (class_1799)var9.get(var10);
                  if (!var11.method_7960() && var11.method_31574(this.bzmropeyfgqqhzajmgt.item())) {
                     if (this.bcxhokbjpskebaflvda.bqwldmlztkweodsmmvg()) {
                        break;
                     }

                     var6 += var11.method_7947();
                     this.bdixuqrgkyyhgsznrym
                        .bkctflqpmnptkckehdv(var10, 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.QUICK_MOVE);
                     var8 = true;
                     this.bywqpoamkpiqzockhrh.bupjcdexpmkvgzzrtxp(40L);
                  }
               }

               if (!var8) {
                  break;
               }

               this.bywqpoamkpiqzockhrh.btaomodwytqnozbssan(1);
            }

            this.bdixuqrgkyyhgsznrym.bjsgadaoxdgypzjgjtj();
            if (var6 > 0) {
               this.benumylyzzmtucdkghr(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .bvgzgwrclrwtmyyzdmz("Collected " + var6 + "x")
                     .bgwhwihbukxgcmfkmlw(" ")
                     .brtrqdjaojhkiehriqq(this.bzmropeyfgqqhzajmgt.displayName())
                     .bgwhwihbukxgcmfkmlw(" from your order.")
               );
            }

            return var6;
         }
      }
   }

   private long btbcbyfsotqsqmllqba() {
      long var1;
      if (!this.bzmropeyfgqqhzajmgt.beatTopOrder()) {
         var1 = this.bzmropeyfgqqhzajmgt.fixedPrice();
      } else {
         double var3 = -1.0;

         for (int var5 = 1; var5 <= 3 && var3 <= 0.0; var5++) {
            this.bdixuqrgkyyhgsznrym.bjsgadaoxdgypzjgjtj();
            this.bywqpoamkpiqzockhrh.bupjcdexpmkvgzzrtxp(var5 == 1 ? 800L : 1400L);
            this.bdixuqrgkyyhgsznrym.brjmflnnuwtobramjjj("order " + this.bzmropeyfgqqhzajmgt.search());
            var3 = this.bxncoqjatpdqxpxgouc(var5 == 3 ? 7000L : 4500L);
         }

         this.bdixuqrgkyyhgsznrym.bjsgadaoxdgypzjgjtj();
         if (var3 <= 0.0) {
            this.benumylyzzmtucdkghr(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bssjifcbliuubueddkh("No order price found")
                  .bgwhwihbukxgcmfkmlw(" for ")
                  .brtrqdjaojhkiehriqq(this.bzmropeyfgqqhzajmgt.describe())
                  .bgwhwihbukxgcmfkmlw(this.bzmropeyfgqqhzajmgt.enchants().isEmpty() ? ", trying later." : ". Use a Fixed order price for enchanted items.")
            );
            return -1L;
         }

         var1 = (long)Math.floor(var3) + this.bzmropeyfgqqhzajmgt.bidIncrement();
         long var7 = this.bcxhokbjpskebaflvda.bdleevxvshvexibubff();
         if (var7 > 0L && var1 >= var7) {
            this.benumylyzzmtucdkghr(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bssjifcbliuubueddkh("Top order is $" + bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var3))
                  .bgwhwihbukxgcmfkmlw(", not below your AH price $")
                  .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var7))
                  .bgwhwihbukxgcmfkmlw(", so no order this time.")
            );
            return -1L;
         }

         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bgwhwihbukxgcmfkmlw("Top order is $")
               .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var3))
               .bgwhwihbukxgcmfkmlw(", ordering at $")
               .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var1))
               .bgwhwihbukxgcmfkmlw(" each.")
         );
      }

      if (this.bzmropeyfgqqhzajmgt.maxPrice() > 0L && var1 > this.bzmropeyfgqqhzajmgt.maxPrice()) {
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bgwhwihbukxgcmfkmlw("Capped at your max price $")
               .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(this.bzmropeyfgqqhzajmgt.maxPrice()))
               .bgwhwihbukxgcmfkmlw(".")
         );
         var1 = this.bzmropeyfgqqhzajmgt.maxPrice();
      }

      return var1;
   }

   private double bxncoqjatpdqxpxgouc(long var1) {
      long var3 = System.currentTimeMillis() + var1;

      while (System.currentTimeMillis() < var3) {
         double var5 = this.bywqpoamkpiqzockhrh
            .<Double>bkctflqpmnptkckehdv(
               () -> {
                  if (!bvgzgwrclrwtmyyzdmz.bixuykhuwvjsdcaxaeb()) {
                     return -1.0;
                  } else {
                     for (class_1799 var2 : bvgzgwrclrwtmyyzdmz.bmthgmwfgwnulgfkqus()) {
                        if (!var2.method_7960()
                           && var2.method_31574(this.bzmropeyfgqqhzajmgt.item())
                           && (this.bzmropeyfgqqhzajmgt.enchants().isEmpty() || this.bzmropeyfgqqhzajmgt.matches(var2))) {
                           return bduerghvnfxovuowvek.bhchzcpptyvoksmewkr(var2);
                        }
                     }

                     return -1.0;
                  }
               }
            );
         if (var5 > 0.0) {
            return var5;
         }

         this.bywqpoamkpiqzockhrh.bupjcdexpmkvgzzrtxp(50L);
      }

      return -1.0;
   }

   private void bxdqzobyltkxlokvcvp(long var1) {
      if (this.bnsscseeihlhsaogcxy()) {
         int var4 = this.bywqpoamkpiqzockhrh
            .<Integer>bkctflqpmnptkckehdv(() -> bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(bhxqotgssmnhsolyerz::bvvjsfohvxmiundfxqx, 45));
         if (var4 < 0) {
            this.benumylyzzmtucdkghr(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bssjifcbliuubueddkh("No free order slot")
                  .bgwhwihbukxgcmfkmlw(" (no New Order button).")
            );
            this.bdixuqrgkyyhgsznrym.bjsgadaoxdgypzjgjtj();
         } else {
            this.bdixuqrgkyyhgsznrym.bkctflqpmnptkckehdv(var4, 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP);
            bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var5 = this.bkctflqpmnptkckehdv(var0 -> var0.titled("item"), 10000L);
            if (var5 == null) {
               throw btaykxshdwqketntxcm("Choose Item did not open");
            } else {
               if (!var5.textInputs().isEmpty()) {
                  bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var6 = var5.labelled("search");
                  var5 = this.bkctflqpmnptkckehdv(var5, var6, Map.of((String)var5.textInputs().get(0), this.bzmropeyfgqqhzajmgt.search()));
               }

               bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var3;
               if ((var3 = var5.find(var1x -> this.bzmropeyfgqqhzajmgt.nameMatches(var1x.label(), false))) == null) {
                  var3 = this.bkctflqpmnptkckehdv(var5);
               }

               if (var3 == null) {
                  throw btaykxshdwqketntxcm(this.bzmropeyfgqqhzajmgt.displayName() + " is not in the search results, " + var5.describe());
               } else {
                  var5 = this.bkctflqpmnptkckehdv(var5, var3, Map.of());
                  this.benumylyzzmtucdkghr(var5);
                  if (var5.titled("enchant")) {
                     var5 = this.bfxqezogxjgsojjjzvw(var5);
                  } else if (!this.bzmropeyfgqqhzajmgt.enchants().isEmpty()) {
                     throw btaykxshdwqketntxcm("No enchantment menu for " + this.bzmropeyfgqqhzajmgt.displayName() + ", " + var5.describe());
                  }

                  if (!var5.titled("how many") && !var5.titled("amount")) {
                     throw btaykxshdwqketntxcm("Expected the amount menu, got " + var5.describe());
                  } else if (!(var5 = this.bkctflqpmnptkckehdv(
                        var5, var5.labelled("next", "continue"), bkctflqpmnptkckehdv(var5, Integer.toString(this.bzmropeyfgqqhzajmgt.orderAmount()))
                     ))
                     .titled("price")) {
                     throw btaykxshdwqketntxcm("Expected the price menu, got " + var5.describe());
                  } else if (!(var5 = this.bkctflqpmnptkckehdv(
                        var5, var5.labelled("review order", "review", "next"), bkctflqpmnptkckehdv(var5, bduerghvnfxovuowvek.bobwzwehhhdsnmvhjhg(var1))
                     ))
                     .titled("review")) {
                     throw btaykxshdwqketntxcm("Expected the review menu, got " + var5.describe());
                  } else {
                     this.benumylyzzmtucdkghr(var5);
                     String var14 = this.bkctflqpmnptkckehdv(var5, var1);
                     if (var14 != null) {
                        bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var8 = var5.labelled("cancel");
                        if (var8 != null) {
                           this.bywqpoamkpiqzockhrh
                              .bkctflqpmnptkckehdv(
                                 () -> bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
                                    this.bywqpoamkpiqzockhrh.bjqyaidicnmfcmgbrib(), bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs(), var5, var8, Map.of()
                                 )
                              );
                        }

                        throw btaykxshdwqketntxcm("Order review did not match (" + var14 + "), cancelled");
                     } else {
                        long var7 = System.currentTimeMillis();
                        bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var10 = var5.labelled("create order", "create", "confirm");
                        if (var10 == null) {
                           throw btaykxshdwqketntxcm("No Create Order button, " + var5.describe());
                        } else if (!this.bywqpoamkpiqzockhrh
                           .<Boolean>bkctflqpmnptkckehdv(
                              () -> bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
                                 this.bywqpoamkpiqzockhrh.bjqyaidicnmfcmgbrib(), bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs(), var5, var10, Map.of()
                              )
                           )) {
                           throw btaykxshdwqketntxcm("The review menu closed");
                        } else {
                           this.bywqpoamkpiqzockhrh
                              .bkctflqpmnptkckehdv(
                                 () -> this.bcxhokbjpskebaflvda.bkdporegnfjkznfmbuu >= var7
                                    || bqvfnbleutdmpguxhqn.bssjifcbliuubueddkh(bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs()) == null
                                    || bqvfnbleutdmpguxhqn.bssjifcbliuubueddkh(bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs()).dialog() != var5.dialog(),
                                 8000L
                              );
                           this.bywqpoamkpiqzockhrh.bupjcdexpmkvgzzrtxp(300L);
                           this.bdixuqrgkyyhgsznrym.bjsgadaoxdgypzjgjtj();
                           this.benumylyzzmtucdkghr(
                              com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                                 .bvgzgwrclrwtmyyzdmz("Ordered " + this.bzmropeyfgqqhzajmgt.orderAmount() + "x")
                                 .bgwhwihbukxgcmfkmlw(" ")
                                 .brtrqdjaojhkiehriqq(this.bzmropeyfgqqhzajmgt.describe())
                                 .bgwhwihbukxgcmfkmlw(" at $")
                                 .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var1))
                                 .bgwhwihbukxgcmfkmlw(" each.")
                           );
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var1) {
      for (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var3 : var1.buttons()) {
         if (this.bzmropeyfgqqhzajmgt.nameMatches(var3.key().replaceFirst("^[0-9]+x?", ""), false)) {
            return var3;
         }
      }

      return null;
   }

   private void benumylyzzmtucdkghr(bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var1) {
      if (!var1.items().isEmpty()) {
         for (class_1799 var3 : var1.items()) {
            if (var3.method_31574(this.bzmropeyfgqqhzajmgt.item())) {
               return;
            }
         }

         String var4 = ((class_1799)var1.items().get(0)).method_7964().getString();
         this.bywqpoamkpiqzockhrh
            .bvvjsfohvxmiundfxqx(
               () -> bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(this.bywqpoamkpiqzockhrh.bjqyaidicnmfcmgbrib(), bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs())
            );
         throw btaykxshdwqketntxcm("Picked " + var4 + " instead of " + this.bzmropeyfgqqhzajmgt.displayName() + ", cancelled");
      }
   }

   private bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr bfxqezogxjgsojjjzvw(bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var1) {
      if (this.bzmropeyfgqqhzajmgt.enchants().isEmpty()) {
         return this.bkctflqpmnptkckehdv(var1, var1.labelled("skip enchantments", "skip"), Map.of());
      } else {
         for (bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var3 : this.bzmropeyfgqqhzajmgt.enchants()) {
            bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var4 = bkctflqpmnptkckehdv(var1, var3);
            if (var4 == null) {
               throw btaykxshdwqketntxcm(var3.label() + " is not offered, " + var1.describe());
            }

            if (!var4.green()) {
               bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var5 = var1;
               if (!this.bywqpoamkpiqzockhrh
                  .<Boolean>bkctflqpmnptkckehdv(
                     () -> bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
                        this.bywqpoamkpiqzockhrh.bjqyaidicnmfcmgbrib(), bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs(), var5, var4, Map.of()
                     )
                  )) {
                  throw btaykxshdwqketntxcm("The menu changed before picking " + var3.label());
               }

               bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var6 = this.bkctflqpmnptkckehdv(var1x -> var1x.dialog() != var5.dialog(), 5000L);
               if (var6 == null
                  && (
                        var6 = this.bywqpoamkpiqzockhrh
                           .bkctflqpmnptkckehdv(() -> bqvfnbleutdmpguxhqn.bssjifcbliuubueddkh(bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs()))
                     )
                     == null) {
                  throw btaykxshdwqketntxcm("The enchantment menu closed after picking " + var3.label());
               }

               var1 = var6;
               bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var7 = bkctflqpmnptkckehdv(var6, var3);
               if (var7 != null && !var7.green()) {
                  this.benumylyzzmtucdkghr(
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bssjifcbliuubueddkh("Could not confirm ")
                        .bgwhwihbukxgcmfkmlw(var3.label())
                        .bgwhwihbukxgcmfkmlw(" was picked, continuing.")
                  );
               }
            }
         }

         return this.bkctflqpmnptkckehdv(var1, var1.labelled("continue", "confirm", "done", "next"), Map.of());
      }
   }

   static bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var0, bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var1
   ) {
      String var2 = "";

      for (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var4 : var0.buttons()) {
         int var5 = bduerghvnfxovuowvek.boqdqcsleionnxvtguc(var4.label());
         if (var5 > 0) {
            if (var2.equals(var1.key()) && var5 == var1.level()) {
               return var4;
            }
         } else if (!var4.label().isBlank()) {
            var2 = bduerghvnfxovuowvek.bszckwcugsbsuzhekpq(bduerghvnfxovuowvek.bxqaqxbggecehklvviz(var4.label()));
         }
      }

      return null;
   }

   private String bkctflqpmnptkckehdv(bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var1, long var2) {
      for (String var6 : var1.body()) {
         List var4;
         if (var6.startsWith("amount")
            && !(var4 = bduerghvnfxovuowvek.bcudvbdttacvnqiwvuu(var6)).isEmpty()
            && Math.abs((Double)var4.get(0) - this.bzmropeyfgqqhzajmgt.orderAmount()) >= bduerghvnfxovuowvek.bsxpjigvdpogcwoeawd(var6)) {
            return var6;
         }
      }

      for (String var11 : var1.body()) {
         List var9;
         if (var11.startsWith("price")
            && !(var9 = bduerghvnfxovuowvek.bcudvbdttacvnqiwvuu(var11)).isEmpty()
            && Math.abs((Double)var9.get(0) - var2) > bduerghvnfxovuowvek.bsxpjigvdpogcwoeawd(var11)) {
            return var11;
         }
      }

      return null;
   }

   private static Map<String, String> bkctflqpmnptkckehdv(bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var0, String var1) {
      return var0.textInputs().isEmpty() ? Map.of() : Map.of((String)var0.textInputs().get(0), var1);
   }

   private bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var1, bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var2, Map<String, String> var3
   ) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, 8000L);
   }

   private bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var1, bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var2, Map<String, String> var3, long var4
   ) {
      if (var2 == null) {
         throw btaykxshdwqketntxcm("Button missing, " + var1.describe());
      } else if (!this.bywqpoamkpiqzockhrh
         .<Boolean>bkctflqpmnptkckehdv(
            () -> bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
               this.bywqpoamkpiqzockhrh.bjqyaidicnmfcmgbrib(), bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs(), var1, var2, var3
            )
         )) {
         throw btaykxshdwqketntxcm("The menu changed before clicking " + var2.label());
      } else {
         bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var6 = this.bkctflqpmnptkckehdv(var1x -> var1x.dialog() != var1.dialog(), var4);
         if (var6 == null) {
            throw btaykxshdwqketntxcm("No answer after clicking '" + var2.label() + "'");
         } else {
            return var6;
         }
      }
   }

   private bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr bkctflqpmnptkckehdv(Predicate<bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr> var1, long var2) {
      long var4 = System.currentTimeMillis() + var2;

      while (System.currentTimeMillis() < var4) {
         bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var6 = this.bywqpoamkpiqzockhrh
            .bkctflqpmnptkckehdv(() -> bqvfnbleutdmpguxhqn.bssjifcbliuubueddkh(bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs()));
         if (var6 != null && var1.test(var6)) {
            return var6;
         }

         this.bywqpoamkpiqzockhrh.bupjcdexpmkvgzzrtxp(50L);
      }

      return null;
   }
}
