package com.bulletclient.client.util;

import java.util.BitSet;

public final class baoaaiqfpbwpslyxaui {
   private baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr bncyrzcelkgltnsbubp = baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.IDLE;
   private Object bqvfnbleutdmpguxhqn;
   private Object brtrqdjaojhkiehriqq;
   private Object bssjifcbliuubueddkh;
   private bgkpnddqulluguzvmfg bhszzwqvgwdlgdnhwum;
   private final BitSet bqbgfxmfeoozwheayjj = new BitSet();
   private final BitSet bgxqtdurybeuwbcinlh = new BitSet();
   private baoaaiqfpbwpslyxaui.bkctflqpmnptkckehdv blxilooxkjcorpgrrfl;
   private baoaaiqfpbwpslyxaui.bkctflqpmnptkckehdv blzxafwvhutyfprbiez;
   private int bmeyzjeqwyykkbecyws;
   private String bhoqwapqimbfmsydqhi = "Set a finite volume, then Start";

   public void bkctflqpmnptkckehdv(bgkpnddqulluguzvmfg var1, Object var2, Object var3, Object var4) {
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         throw new IllegalArgumentException("A live world, player and connection are required");
      } else if (this.blzxafwvhutyfprbiez != null) {
         throw new IllegalArgumentException("The previous predicted block needs reconciliation before a fresh job");
      } else {
         this.bhszzwqvgwdlgdnhwum = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.brtrqdjaojhkiehriqq = var3;
         this.bssjifcbliuubueddkh = var4;
         this.bqbgfxmfeoozwheayjj.clear();
         this.bgxqtdurybeuwbcinlh.clear();
         this.bmeyzjeqwyykkbecyws = 0;
         this.blxilooxkjcorpgrrfl = null;
         this.bncyrzcelkgltnsbubp = baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.RUNNING;
         this.bhoqwapqimbfmsydqhi = "Inspecting the selected volume";
      }
   }

   public boolean matches(Object var1, Object var2, Object var3) {
      return this.bhszzwqvgwdlgdnhwum != null && this.bqvfnbleutdmpguxhqn == var1 && this.brtrqdjaojhkiehriqq == var2 && this.bssjifcbliuubueddkh == var3;
   }

   public boolean bqvfnbleutdmpguxhqn(Object var1, Object var2, Object var3) {
      if (this.bncyrzcelkgltnsbubp == baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.PAUSED && this.matches(var1, var2, var3)) {
         this.blxilooxkjcorpgrrfl = null;
         this.bncyrzcelkgltnsbubp = baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.RUNNING;
         this.bhoqwapqimbfmsydqhi = "Resuming the selected volume";
         return true;
      } else {
         return false;
      }
   }

   public void bagrdiehfoleyifnkvk(String var1) {
      if (this.bncyrzcelkgltnsbubp == baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.RUNNING) {
         this.bncyrzcelkgltnsbubp = baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.PAUSED;
         this.bgomkbcfbcsknxbdera();
         this.bhoqwapqimbfmsydqhi = var1;
      }
   }

   public void bemrxpztnfflzmwnnsx(String var1) {
      this.bncyrzcelkgltnsbubp = baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.STOPPED;
      this.bgomkbcfbcsknxbdera();
      this.bhoqwapqimbfmsydqhi = var1;
   }

   private void bgomkbcfbcsknxbdera() {
      if (this.blxilooxkjcorpgrrfl != null) {
         this.blzxafwvhutyfprbiez = this.blxilooxkjcorpgrrfl;
      }

      this.blxilooxkjcorpgrrfl = null;
   }

   public void bpvzbdghigryjwcqbms(String var1) {
      this.bemrxpztnfflzmwnnsx(var1);
      this.blzxafwvhutyfprbiez = null;
      this.bqvfnbleutdmpguxhqn = null;
      this.brtrqdjaojhkiehriqq = null;
      this.bssjifcbliuubueddkh = null;
      this.bhszzwqvgwdlgdnhwum = null;
      this.bqbgfxmfeoozwheayjj.clear();
      this.bgxqtdurybeuwbcinlh.clear();
      this.bmeyzjeqwyykkbecyws = 0;
   }

   public void bhxqotgssmnhsolyerz(int var1, boolean var2) {
      this.bwhuwxwhsasuqeukpdj(var1);
      if (this.bncyrzcelkgltnsbubp == baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.RUNNING
         && (this.blxilooxkjcorpgrrfl == null || this.blxilooxkjcorpgrrfl.index != var1)
         && (this.blzxafwvhutyfprbiez == null || this.blzxafwvhutyfprbiez.index != var1)) {
         this.bqbgfxmfeoozwheayjj.set(var1);
         this.bgxqtdurybeuwbcinlh.set(var1, var2);
      }
   }

   public boolean bkctflqpmnptkckehdv(int var1, long var2, long var4) {
      this.bwhuwxwhsasuqeukpdj(var1);
      if (this.bncyrzcelkgltnsbubp == baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.RUNNING
         && this.blxilooxkjcorpgrrfl == null
         && this.blzxafwvhutyfprbiez == null
         && !this.bgxqtdurybeuwbcinlh.get(var1)
         && var2 >= 0L) {
         this.blxilooxkjcorpgrrfl = new baoaaiqfpbwpslyxaui.bkctflqpmnptkckehdv(var1, var2, var4);
         return true;
      } else {
         return false;
      }
   }

   public boolean bkctflqpmnptkckehdv(int var1, long var2, boolean var4) {
      if (this.bncyrzcelkgltnsbubp == baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.RUNNING
         && this.blxilooxkjcorpgrrfl != null
         && this.blxilooxkjcorpgrrfl.index == var1
         && this.blxilooxkjcorpgrrfl.receiptToken == var2
         && var4) {
         this.bqbgfxmfeoozwheayjj.set(var1);
         this.bgxqtdurybeuwbcinlh.set(var1);
         this.bmeyzjeqwyykkbecyws++;
         this.blxilooxkjcorpgrrfl = null;
         return true;
      } else {
         return false;
      }
   }

   public boolean complete() {
      if (this.bncyrzcelkgltnsbubp == baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.RUNNING
         && this.blxilooxkjcorpgrrfl == null
         && this.blzxafwvhutyfprbiez == null
         && this.bhszzwqvgwdlgdnhwum != null
         && this.bqbgfxmfeoozwheayjj.cardinality() == this.bhszzwqvgwdlgdnhwum.size()
         && this.bgxqtdurybeuwbcinlh.cardinality() == this.bhszzwqvgwdlgdnhwum.size()) {
         this.bncyrzcelkgltnsbubp = baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.COMPLETE;
         this.bhoqwapqimbfmsydqhi = "Selected volume is clear";
         return true;
      } else {
         return false;
      }
   }

   public int brnavjyuyalholsdzul(int var1) {
      return this.bhszzwqvgwdlgdnhwum == null ? -1 : this.bflrernqyijxuvminmv(this.bgxqtdurybeuwbcinlh.nextClearBit(Math.max(0, var1)));
   }

   private int bflrernqyijxuvminmv(int var1) {
      return var1 < this.bhszzwqvgwdlgdnhwum.size() ? var1 : -1;
   }

   private void bwhuwxwhsasuqeukpdj(int var1) {
      if (this.bhszzwqvgwdlgdnhwum == null || var1 < 0 || var1 >= this.bhszzwqvgwdlgdnhwum.size()) {
         throw new IndexOutOfBoundsException(var1);
      }
   }

   public baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr bqybozcuszyocnyyfbz() {
      return this.bncyrzcelkgltnsbubp;
   }

   public boolean bjqlglmjxmipccyptea() {
      return this.bncyrzcelkgltnsbubp == baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.RUNNING;
   }

   public bgkpnddqulluguzvmfg volume() {
      return this.bhszzwqvgwdlgdnhwum;
   }

   public baoaaiqfpbwpslyxaui.bkctflqpmnptkckehdv bnkrafhupaudaanzeyg() {
      return this.blxilooxkjcorpgrrfl;
   }

   public baoaaiqfpbwpslyxaui.bkctflqpmnptkckehdv bjsuaqwzevzqfyxvrsf() {
      return this.blzxafwvhutyfprbiez;
   }

   public boolean bqvfnbleutdmpguxhqn(long var1, boolean var3) {
      if (this.blzxafwvhutyfprbiez != null && this.blzxafwvhutyfprbiez.receiptToken == var1 && this.bhszzwqvgwdlgdnhwum != null) {
         this.bqbgfxmfeoozwheayjj.set(this.blzxafwvhutyfprbiez.index);
         this.bgxqtdurybeuwbcinlh.set(this.blzxafwvhutyfprbiez.index, var3);
         if (var3) {
            this.bmeyzjeqwyykkbecyws++;
         }

         this.blzxafwvhutyfprbiez = null;
         return true;
      } else {
         return false;
      }
   }

   public boolean bjbuqboszjjecjhwvtr(int var1, boolean var2) {
      if (this.blzxafwvhutyfprbiez != null && this.blzxafwvhutyfprbiez.index == var1 && !var2) {
         this.bqbgfxmfeoozwheayjj.set(var1);
         this.bgxqtdurybeuwbcinlh.clear(var1);
         this.blzxafwvhutyfprbiez = null;
         return true;
      } else {
         return false;
      }
   }

   public int bsaqcvdgjtslhfsssva() {
      return this.bmeyzjeqwyykkbecyws;
   }

   public int clearCount() {
      return this.bgxqtdurybeuwbcinlh.cardinality();
   }

   public int bcpvzprmpyhucmvhcys() {
      return this.bqbgfxmfeoozwheayjj.cardinality();
   }

   public String reason() {
      return this.bhoqwapqimbfmsydqhi;
   }

   public void bsmeqzoihnuefmyjogr(String var1) {
      if (this.bncyrzcelkgltnsbubp == baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.RUNNING) {
         this.bhoqwapqimbfmsydqhi = var1;
      }
   }

   public static enum benumylyzzmtucdkghr {
      IDLE,
      RUNNING,
      PAUSED,
      STOPPED,
      COMPLETE;
   }

   public record bkctflqpmnptkckehdv(int index, long receiptToken, long startedAt) {
   }
}
