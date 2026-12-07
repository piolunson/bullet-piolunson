package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2350.class_2353;

public final class bfohbwvyecykoggyrai {
   private final Object bgsptfivgyhvrprsynb;
   private final bfohbwvyecykoggyrai.bkctflqpmnptkckehdv bkdysznaotewagwcjnf;
   private final bekhfizzszzowbgsven.bkctflqpmnptkckehdv bpwqzwymyuwfbtqckxh;
   private final class_2338 bgwxgkcfmpkjhmgglzw;
   private final List<class_2338> bkwnoppmwujhibxokou = new ArrayList();
   private final List<class_2338> bohzlxfzvyqfrvtvpcz = new ArrayList();
   private final Set<Integer> bgfbctboafhgutwekfs = new HashSet();
   private class_1297 bkwibkiotrtoaxlvcbo;
   private bjxdqckuiesknxsfats bdhmjkobqhpxkupqojp;
   private int bqwldmlztkweodsmmvg;
   private int bdmfbelcikyilhjhcva;
   private boolean bxperqmxpuazxoqwocj;
   private boolean bqpoiawfoauycemhsdc = true;
   private bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv bdvufmeuxzsjkibymsu;
   private class_1799 bouohjthbeclpcuhdjh = class_1799.field_8037;
   private int btntbstuvizlazhfosn;
   private long bqcifqkyujlgncjbldy = -1L;
   private boolean bzsxgzfqkfeilhdfpdc;
   private long budnqtuztfvcoesilyc;
   private long bswyxhdeowpizonxmsa;
   private String bgygpzfvvpivdbcavdo;

   public bfohbwvyecykoggyrai(Object var1, bfohbwvyecykoggyrai.bkctflqpmnptkckehdv var2, bekhfizzszzowbgsven.bkctflqpmnptkckehdv var3) {
      this.bgsptfivgyhvrprsynb = var1;
      this.bkdysznaotewagwcjnf = var2;
      this.bpwqzwymyuwfbtqckxh = var3;
      this.bgwxgkcfmpkjhmgglzw = var2.bkctflqpmnptkckehdv(var3.position());

      for (class_2350 var5 : class_2353.field_11062) {
         class_2338 var6 = this.bgwxgkcfmpkjhmgglzw.method_10093(var5);
         class_2338 var7 = var6.method_10084();
         class_2338 var8 = var7.method_10084();
         class_2338 var9 = this.bgwxgkcfmpkjhmgglzw.method_10086(2);
         List var10 = List.of(var6, var7, var8, var9);
         if (var10.stream().allMatch(this::bekojfbgwtaepmklxhk)) {
            this.bkwnoppmwujhibxokou.addAll(var10);
            if (var2.bhlnjkjecynkkuuajfo(var8) == null) {
               this.bohzlxfzvyqfrvtvpcz.add(var8);
            }

            if (var2.bhlnjkjecynkkuuajfo(var7) == null) {
               this.bohzlxfzvyqfrvtvpcz.add(var7);
            }
            break;
         }
      }

      if (this.bkwnoppmwujhibxokou.isEmpty()) {
         this.bgygpzfvvpivdbcavdo = "No independent solid support route for the cart ceiling at " + this.bgwxgkcfmpkjhmgglzw.method_23854();
      }
   }

   private boolean bekojfbgwtaepmklxhk(class_2338 var1) {
      class_2680 var2 = this.bkdysznaotewagwcjnf.bhlnjkjecynkkuuajfo(var1);
      if (var2 == null) {
         return true;
      } else {
         class_638 var3 = class_310.method_1551().field_1687;
         return this.bkdysznaotewagwcjnf.brjmflnnuwtobramjjj(var1)
            && var2.method_26227().method_15769()
            && !var2.method_31709()
            && !(var2.method_26204() instanceof class_2346)
            && var2.method_26234(var3, var1)
            && var2.method_26184(var3, var1);
      }
   }

   public boolean bhwezstzghzqtclxwdc() {
      return this.bdhmjkobqhpxkupqojp != null && this.bdhmjkobqhpxkupqojp.bhwezstzghzqtclxwdc();
   }

   public boolean bplhdgtyugdracryfgw() {
      return this.bdhmjkobqhpxkupqojp == null || this.bdhmjkobqhpxkupqojp.bplhdgtyugdracryfgw();
   }

   public void bxxgsmyvidevkkoxpxf() {
      if (this.bdhmjkobqhpxkupqojp != null) {
         this.bdhmjkobqhpxkupqojp.bxxgsmyvidevkkoxpxf();
      }
   }

   public class_1297 bsvspdxglrmujqvuqjm() {
      return this.bkwibkiotrtoaxlvcbo;
   }

   public void brszgogrfkdvvsyjsux() {
      this.bqpoiawfoauycemhsdc = false;
   }

   public boolean bhxfjocroftmzrcwwgm() {
      return this.bqwldmlztkweodsmmvg == 3 && this.bxperqmxpuazxoqwocj;
   }

   public int bfieodanhmxyuwsrexl() {
      return this.bdhmjkobqhpxkupqojp == null ? 1 : Math.max(1, this.bdhmjkobqhpxkupqojp.bfieodanhmxyuwsrexl());
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bfrijkxejzlqbghxutl() {
      class_638 var1 = class_310.method_1551().field_1687;
      if (this.bqwldmlztkweodsmmvg == 0 || this.bqwldmlztkweodsmmvg == 2) {
         bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var2 = this.bmyoyechgyhzlbequgs();
         if (var2 != null) {
            return var2;
         }
      }

      if (this.bgygpzfvvpivdbcavdo != null && this.bqwldmlztkweodsmmvg < 5) {
         return bhwfqjppgafybrdswnz(this.bgygpzfvvpivdbcavdo);
      } else if (this.bkwibkiotrtoaxlvcbo == null
         || this.bkwibkiotrtoaxlvcbo.method_5805() && var1.method_8469(this.bkwibkiotrtoaxlvcbo.method_5628()) == this.bkwibkiotrtoaxlvcbo) {
         if (this.bqwldmlztkweodsmmvg == 0) {
            while (this.bdmfbelcikyilhjhcva < this.bkwnoppmwujhibxokou.size()) {
               class_2338 var7 = (class_2338)this.bkwnoppmwujhibxokou.get(this.bdmfbelcikyilhjhcva);
               class_2680 var3 = this.bkdysznaotewagwcjnf.bhlnjkjecynkkuuajfo(var7);
               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var4 = this.bkdysznaotewagwcjnf
                  .bkctflqpmnptkckehdv(var7, var3 == null ? this.bkdysznaotewagwcjnf.bhmnywfvieyhrsboasr() : var3, var3 == null);
               if (var4.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
                  return var4;
               }

               this.bdmfbelcikyilhjhcva++;
            }

            this.bqwldmlztkweodsmmvg = 1;
            this.bdmfbelcikyilhjhcva = 0;
         }

         if (this.bqwldmlztkweodsmmvg == 1) {
            while (this.bdmfbelcikyilhjhcva < this.bohzlxfzvyqfrvtvpcz.size()) {
               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var8 = this.bkdysznaotewagwcjnf
                  .benumylyzzmtucdkghr((class_2338)this.bohzlxfzvyqfrvtvpcz.get(this.bdmfbelcikyilhjhcva), false);
               if (var8.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
                  return var8;
               }

               this.bdmfbelcikyilhjhcva++;
            }

            this.bqwldmlztkweodsmmvg = 2;
         }

         if (this.bqwldmlztkweodsmmvg == 2) {
            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var9 = this.bmyoyechgyhzlbequgs();
            if (var9 != null) {
               return var9;
            }

            if (this.bqwldmlztkweodsmmvg == 2) {
               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var17 = this.bkdysznaotewagwcjnf
                  .bkctflqpmnptkckehdv(this.bgwxgkcfmpkjhmgglzw, class_2246.field_10167.method_9564(), true);
               if (var17.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
                  return var17;
               }

               this.bqwldmlztkweodsmmvg = 3;
            }
         }

         if (this.bqwldmlztkweodsmmvg == 3) {
            if (!this.bxperqmxpuazxoqwocj) {
               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var10 = this.bmyoyechgyhzlbequgs();
               if (var10 != null) {
                  return var10;
               }

               if (this.bqwldmlztkweodsmmvg == 5) {
                  return waitFor("Rechecking the existing cart through its native inventory");
               }

               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var18 = this.bkdysznaotewagwcjnf.bicmvmimifigihhqnyk().brfggrxufttcbfhfqev("minecraft:hopper_minecart");
               if (var18.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
                  return var18;
               }

               class_746 var22 = class_310.method_1551().field_1724;
               this.btntbstuvizlazhfosn = var22.method_31548().method_67532();
               this.bouohjthbeclpcuhdjh = var22.method_6047().method_7972();
               this.bgfbctboafhgutwekfs.clear();

               for (class_1297 var6 : this.bsemswldebkwupzvpdr()) {
                  this.bgfbctboafhgutwekfs.add(var6.method_5628());
               }

               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var23 = this.bkdysznaotewagwcjnf.bicmvmimifigihhqnyk().bcudvbdttacvnqiwvuu(this.bgwxgkcfmpkjhmgglzw);
               if (var23.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT) {
                  return waitFor("Aligning with the temporary rail");
               }

               if (var23.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
                  return var23;
               }

               this.bdvufmeuxzsjkibymsu = this.bkdysznaotewagwcjnf.bicmvmimifigihhqnyk().bvophianfmxfommakaa(this.bgwxgkcfmpkjhmgglzw);
               if (this.bdvufmeuxzsjkibymsu == null) {
                  return waitFor("Waiting for the captured native minecart submission");
               }

               this.bzsxgzfqkfeilhdfpdc = false;
               this.bqcifqkyujlgncjbldy = -1L;
               this.bxperqmxpuazxoqwocj = true;
               this.budnqtuztfvcoesilyc = System.nanoTime();
            }

            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var11 = this.brlplmeuayjeynjrmdu();
            if (var11.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
               return var11;
            }
         }

         if (this.bqwldmlztkweodsmmvg == 4) {
            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var12 = this.bkdysznaotewagwcjnf.benumylyzzmtucdkghr(this.bgwxgkcfmpkjhmgglzw, false);
            if (var12.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
               return var12;
            }

            this.bswyxhdeowpizonxmsa = System.nanoTime();
            this.bqwldmlztkweodsmmvg = 5;
         }

         if (this.bqwldmlztkweodsmmvg == 5) {
            if (Math.abs(this.bkwibkiotrtoaxlvcbo.method_23317() - (this.bgwxgkcfmpkjhmgglzw.method_10263() + 0.5)) > 0.4
               || Math.abs(this.bkwibkiotrtoaxlvcbo.method_23321() - (this.bgwxgkcfmpkjhmgglzw.method_10260() + 0.5)) > 0.4
               || Math.abs(this.bkwibkiotrtoaxlvcbo.method_23318() - this.bgwxgkcfmpkjhmgglzw.method_10264()) > 0.45) {
               return bhwfqjppgafybrdswnz("The minecart moved away from its required sand cell");
            }

            if (System.nanoTime() - this.bswyxhdeowpizonxmsa < 1500000000L) {
               return waitFor("Waiting for the cart and temporary drops to settle");
            }

            if (this.bdhmjkobqhpxkupqojp == null) {
               bekhfizzszzowbgsven.benumylyzzmtucdkghr var13 = new bekhfizzszzowbgsven.benumylyzzmtucdkghr(
                  this.bpwqzwymyuwfbtqckxh.position(), bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.HOPPER, this.bpwqzwymyuwfbtqckxh.contents(), Set.of()
               );
               bkgwuqebbzuwlhwckma.bkctflqpmnptkckehdv var19 = new bkgwuqebbzuwlhwckma.bkctflqpmnptkckehdv(
                  List.of(var13), this.bpwqzwymyuwfbtqckxh.contents(), 5
               );
               this.bdhmjkobqhpxkupqojp = new bjxdqckuiesknxsfats(
                  this.bgsptfivgyhvrprsynb, this.bkdysznaotewagwcjnf, this.bgwxgkcfmpkjhmgglzw, this.bkwibkiotrtoaxlvcbo, var19
               );
            }

            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var14 = this.bdhmjkobqhpxkupqojp.bfrijkxejzlqbghxutl();
            if (var14.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
               return var14;
            }

            this.bdhmjkobqhpxkupqojp = null;
            this.bqwldmlztkweodsmmvg = 6;
         }

         if (this.bqwldmlztkweodsmmvg == 6) {
            class_2680 var15 = this.bkdysznaotewagwcjnf.bhlnjkjecynkkuuajfo(this.bgwxgkcfmpkjhmgglzw);
            if (var15 == null || !var1.method_8320(this.bgwxgkcfmpkjhmgglzw).equals(var15)) {
               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var20 = this.bkdysznaotewagwcjnf
                  .benumylyzzmtucdkghr(this.bgwxgkcfmpkjhmgglzw.method_10084(), this.bgwxgkcfmpkjhmgglzw);
               if (var20.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
                  return var20;
               }
            }

            this.bqwldmlztkweodsmmvg = 7;
         }

         if (this.bqwldmlztkweodsmmvg == 7) {
            class_2680 var16 = this.bkdysznaotewagwcjnf.bhlnjkjecynkkuuajfo(this.bgwxgkcfmpkjhmgglzw.method_10084());
            if (var16 == null) {
               return bhwfqjppgafybrdswnz("The buried cart needs a planned cap above its sand");
            }

            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var21 = this.bkdysznaotewagwcjnf.bkctflqpmnptkckehdv(this.bgwxgkcfmpkjhmgglzw.method_10084(), var16, false);
            if (var21.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
               return var21;
            }

            this.bqwldmlztkweodsmmvg = 8;
         }

         return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
            bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE, "Confirmed hopper cart, exact contents, sand cover and cap complete", ""
         );
      } else {
         return bhwfqjppgafybrdswnz("The confirmed hopper minecart disappeared; no replacement will be spawned blindly");
      }
   }

   private bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bmyoyechgyhzlbequgs() {
      class_638 var1 = class_310.method_1551().field_1687;
      if (!bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(var1, this.bgwxgkcfmpkjhmgglzw)) {
         return waitFor("Waiting for the planned cart chunk before reusing or placing a cart");
      } else if (this.bkdysznaotewagwcjnf.bicmvmimifigihhqnyk().bdzlinpedntgznmgypj()) {
         return waitFor("Waiting for the unresolved native use before rechecking existing carts");
      } else {
         List var2 = var1.method_8390(
            class_1297.class,
            new class_238(this.bgwxgkcfmpkjhmgglzw).method_1014(0.75),
            var1x -> var1x.method_5864() == class_1299.field_6058
               && Math.abs(var1x.method_23317() - this.bgwxgkcfmpkjhmgglzw.method_10263() - 0.5) <= 0.75
               && Math.abs(var1x.method_23321() - this.bgwxgkcfmpkjhmgglzw.method_10260() - 0.5) <= 0.75
         );
         if (var2.isEmpty()) {
            return this.bqpoiawfoauycemhsdc ? null : waitFor("Waiting to re-observe the required existing cart; a replacement will not be spawned blindly");
         } else if (var2.size() != 1) {
            return waitFor("Several carts may occupy the planned site; waiting without using another cart item");
         } else {
            class_1297 var3 = (class_1297)var2.getFirst();
            if (var3.method_5805()
               && var1.method_8469(var3.method_5628()) == var3
               && !(Math.abs(var3.method_23317() - (this.bgwxgkcfmpkjhmgglzw.method_10263() + 0.5)) > 0.4)
               && !(Math.abs(var3.method_23321() - (this.bgwxgkcfmpkjhmgglzw.method_10260() + 0.5)) > 0.4)
               && !(Math.abs(var3.method_23318() - this.bgwxgkcfmpkjhmgglzw.method_10264()) > 0.45)) {
               this.bkwibkiotrtoaxlvcbo = var3;
               this.bqwldmlztkweodsmmvg = 5;
               this.bswyxhdeowpizonxmsa = System.nanoTime();
               return null;
            } else {
               return waitFor("The existing cart is not yet at the exact usable build site; no duplicate will be spawned");
            }
         }
      }
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx brlplmeuayjeynjrmdu() {
      return this.bqxsflxqfxassmhtdkz(true);
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bqxsflxqfxassmhtdkz(boolean var1) {
      if (!this.bhxfjocroftmzrcwwgm()) {
         return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE, "No unresolved minecart spawn", "");
      } else {
         class_638 var2 = class_310.method_1551().field_1687;
         List var3 = this.bsemswldebkwupzvpdr().stream().filter(var1x -> !this.bgfbctboafhgutwekfs.contains(var1x.method_5628())).toList();
         if (var3.size() > 1) {
            return bhwfqjppgafybrdswnz("More than one new minecart arrived; construction paused");
         } else if (var3.isEmpty()) {
            if (!var1) {
               return waitFor("Waiting for the retired native spawn; another player inventory cannot resolve it");
            } else {
               class_746 var4 = class_310.method_1551().field_1724;
               if (!this.bzsxgzfqkfeilhdfpdc && bfagnvyzusedcvvwpho.brtrqdjaojhkiehriqq(this.bdvufmeuxzsjkibymsu)) {
                  this.bzsxgzfqkfeilhdfpdc = true;
                  this.bqcifqkyujlgncjbldy = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(var4, var2);
               } else if (this.bzsxgzfqkfeilhdfpdc
                  && this.bqcifqkyujlgncjbldy >= 0L
                  && !var4.method_31549().field_7477
                  && var4.method_31548().method_67532() == this.btntbstuvizlazhfosn
                  && bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(var4, var2, this.bqcifqkyujlgncjbldy, this.btntbstuvizlazhfosn + 36, this.bouohjthbeclpcuhdjh)
                  && class_1799.method_7973(var4.method_31548().method_5438(this.btntbstuvizlazhfosn), this.bouohjthbeclpcuhdjh)) {
                  this.bkdysznaotewagwcjnf.bicmvmimifigihhqnyk().bvgzgwrclrwtmyyzdmz(this.bdvufmeuxzsjkibymsu);
                  this.bdvufmeuxzsjkibymsu = null;
                  this.bxperqmxpuazxoqwocj = false;
                  return waitFor("Received unchanged minecart stock after its acknowledgement; retrying the rejected spawn");
               }

               return System.nanoTime() - this.budnqtuztfvcoesilyc > 10000000000L
                  ? waitFor("Waiting for the unresolved minecart spawn; its submitted item use is retained")
                  : waitFor("Waiting for the received hopper minecart entity");
            }
         } else {
            this.bkdysznaotewagwcjnf.bicmvmimifigihhqnyk().bvgzgwrclrwtmyyzdmz(this.bdvufmeuxzsjkibymsu);
            this.bdvufmeuxzsjkibymsu = null;
            this.bkwibkiotrtoaxlvcbo = (class_1297)var3.getFirst();
            this.bqwldmlztkweodsmmvg = 4;
            return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE, "Received hopper minecart entity confirmed", "");
         }
      }
   }

   private List<class_1297> bsemswldebkwupzvpdr() {
      return class_310.method_1551()
         .field_1687
         .method_8390(
            class_1297.class,
            new class_238(this.bgwxgkcfmpkjhmgglzw).method_1014(0.45),
            var1 -> var1.method_5864() == class_1299.field_6058
               && Math.abs(var1.method_23317() - this.bgwxgkcfmpkjhmgglzw.method_10263() - 0.5) <= 0.45
               && Math.abs(var1.method_23321() - this.bgwxgkcfmpkjhmgglzw.method_10260() - 0.5) <= 0.45
         );
   }

   private static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bhwfqjppgafybrdswnz(String var0) {
      return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED, var0, "");
   }

   private static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx waitFor(String var0) {
      return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.WAITING, var0, "");
   }

   public interface bkctflqpmnptkckehdv extends bjxdqckuiesknxsfats.bkctflqpmnptkckehdv {
      bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(class_2338 var1, class_2680 var2, boolean var3);

      bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx benumylyzzmtucdkghr(class_2338 var1, boolean var2);

      bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx benumylyzzmtucdkghr(class_2338 var1, class_2338 var2);

      class_2680 bhlnjkjecynkkuuajfo(class_2338 var1);

      boolean brjmflnnuwtobramjjj(class_2338 var1);

      class_2680 bhmnywfvieyhrsboasr();

      class_2338 bkctflqpmnptkckehdv(bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var1);
   }
}
