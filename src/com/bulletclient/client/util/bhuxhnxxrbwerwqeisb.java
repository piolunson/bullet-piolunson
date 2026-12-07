package com.bulletclient.client.util;

import java.util.LinkedHashMap;

public final class bhuxhnxxrbwerwqeisb {
   private final LinkedHashMap<Long, Long> bnkhirbgywxfcbcnmgj = new LinkedHashMap();
   private bhuxhnxxrbwerwqeisb.bfxqezogxjgsojjjzvw bmeaheuhpatjoiwibao;
   private bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr bijlwjhohkrywqkfafo = bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.IDLE;
   private long bsdhxsocsagfkmbjclq;
   private long partner;
   private long bgdpelifmklerlxwklf;
   private long btmitoukxsneeavckel;
   private bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv kind;
   private int bjtdbwzotaubgbxorym = -1;
   private boolean bgfmxunxtdprpfbkvrh;
   private boolean bekcbkvfqyhwcdobybf;

   public void bobwzwehhhdsnmvhjhg() {
      this.bnkhirbgywxfcbcnmgj.clear();
      this.bmeaheuhpatjoiwibao = null;
      this.bijlwjhohkrywqkfafo = bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.IDLE;
      this.kind = null;
      this.bjtdbwzotaubgbxorym = -1;
      this.bgfmxunxtdprpfbkvrh = this.bekcbkvfqyhwcdobybf = false;
   }

   public boolean bkctflqpmnptkckehdv(bhuxhnxxrbwerwqeisb.bfxqezogxjgsojjjzvw var1) {
      return this.bmeaheuhpatjoiwibao != null
         && var1 != null
         && this.bmeaheuhpatjoiwibao.player == var1.player
         && this.bmeaheuhpatjoiwibao.world == var1.world
         && this.bmeaheuhpatjoiwibao.connection == var1.connection;
   }

   public bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr bfqqfazykhfftlhucbf() {
      return this.bijlwjhohkrywqkfafo;
   }

   public boolean bpblymqmeyxppliwbpb() {
      return this.bijlwjhohkrywqkfafo == bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.SUBMITTED
         || this.bijlwjhohkrywqkfafo == bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.UNCERTAIN;
   }

   public boolean bnucqfuplspugrmxczx() {
      return this.bijlwjhohkrywqkfafo == bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.IDLE
         || this.bijlwjhohkrywqkfafo == bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.AIMING;
   }

   public boolean bzkstwxwvmfnbzwwxya(long var1, long var3) {
      Long var5 = (Long)this.bnkhirbgywxfcbcnmgj.get(var1);
      return var5 != null && var3 >= var5 && var3 - var5 < 30000000000L;
   }

   public boolean bkctflqpmnptkckehdv(
      bhuxhnxxrbwerwqeisb.bfxqezogxjgsojjjzvw var1, long var2, long var4, bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv var6, long var7, long var9
   ) {
      if (this.bnucqfuplspugrmxczx() && var6 != null && !this.bzkstwxwvmfnbzwwxya(var2, var9)) {
         if (this.bmeaheuhpatjoiwibao != null && !this.bkctflqpmnptkckehdv(var1)) {
            this.bobwzwehhhdsnmvhjhg();
         }

         this.bmeaheuhpatjoiwibao = var1;
         this.bsdhxsocsagfkmbjclq = var2;
         this.partner = var4;
         this.kind = var6;
         this.bgdpelifmklerlxwklf = var7;
         this.bijlwjhohkrywqkfafo = bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.AIMING;
         return true;
      } else {
         return false;
      }
   }

   public void bnpqnsujpczjpagmjbj() {
      if (this.bijlwjhohkrywqkfafo == bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.AIMING) {
         this.bijlwjhohkrywqkfafo = bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.IDLE;
         this.kind = null;
      }
   }

   public boolean bkctflqpmnptkckehdv(bhuxhnxxrbwerwqeisb.bfxqezogxjgsojjjzvw var1, long var2, int var4, long var5) {
      if (this.bijlwjhohkrywqkfafo == bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.AIMING
         && this.bkctflqpmnptkckehdv(var1)
         && var2 == this.bgdpelifmklerlxwklf
         && var4 <= 0) {
         this.bijlwjhohkrywqkfafo = bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.SUBMITTED;
         this.btmitoukxsneeavckel = var5;
         this.bgfmxunxtdprpfbkvrh = this.bekcbkvfqyhwcdobybf = false;
         return true;
      } else {
         return false;
      }
   }

   public void bibtpzeosqcslbgzcnv(boolean var1) {
      if (this.bpblymqmeyxppliwbpb()) {
         this.bgfmxunxtdprpfbkvrh = var1;
         if (!var1) {
            this.bijlwjhohkrywqkfafo = bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.UNCERTAIN;
         }
      }
   }

   public void bcrhrsqsidjtwqbllnr() {
      if (this.bpblymqmeyxppliwbpb()) {
         this.bijlwjhohkrywqkfafo = bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.UNCERTAIN;
      } else {
         this.bnpqnsujpczjpagmjbj();
      }
   }

   public boolean bkctflqpmnptkckehdv(
      bhuxhnxxrbwerwqeisb.bfxqezogxjgsojjjzvw var1, long var2, int var4, bhuxhnxxrbwerwqeisb.bkctflqpmnptkckehdv var5, long var6
   ) {
      if (this.bpblymqmeyxppliwbpb()
         && this.bgfmxunxtdprpfbkvrh
         && this.bkctflqpmnptkckehdv(var1)
         && var2 == this.bgdpelifmklerlxwklf
         && var5 == this.kind
         && var4 > 0) {
         this.bjtdbwzotaubgbxorym = var4;
         this.bijlwjhohkrywqkfafo = bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.OPEN;
         this.bhxqotgssmnhsolyerz(this.bsdhxsocsagfkmbjclq, var6);
         this.bhxqotgssmnhsolyerz(this.partner, var6);
         return true;
      } else {
         return false;
      }
   }

   private void bhxqotgssmnhsolyerz(long var1, long var3) {
      this.bnkhirbgywxfcbcnmgj.remove(var1);
      this.bnkhirbgywxfcbcnmgj.put(var1, var3);

      while (this.bnkhirbgywxfcbcnmgj.size() > 64) {
         this.bnkhirbgywxfcbcnmgj.remove(this.bnkhirbgywxfcbcnmgj.keySet().iterator().next());
      }
   }

   public boolean budzcmqzxpmvwvnqgqv(long var1) {
      if (this.bpblymqmeyxppliwbpb() && !this.bekcbkvfqyhwcdobybf && var1 - this.btmitoukxsneeavckel >= 8000000000L) {
         this.bekcbkvfqyhwcdobybf = true;
         this.bijlwjhohkrywqkfafo = bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.UNCERTAIN;
         return true;
      } else {
         return false;
      }
   }

   public boolean bhlykzwhukwxffliqda(int var1) {
      return this.bijlwjhohkrywqkfafo == bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.OPEN && this.bjtdbwzotaubgbxorym == var1;
   }

   public void bgqijxvthchrwbhdqms() {
      if (this.bijlwjhohkrywqkfafo == bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.OPEN) {
         this.bijlwjhohkrywqkfafo = bhuxhnxxrbwerwqeisb.benumylyzzmtucdkghr.IDLE;
         this.kind = null;
         this.bjtdbwzotaubgbxorym = -1;
      }
   }

   public static int bhchzcpptyvoksmewkr(int var0, boolean var1) {
      return var1 ? 4 : var0;
   }

   public static enum benumylyzzmtucdkghr {
      IDLE,
      AIMING,
      SUBMITTED,
      UNCERTAIN,
      OPEN;
   }

   public record bfxqezogxjgsojjjzvw(Object player, Object world, Object connection) {
   }

   public static enum bkctflqpmnptkckehdv {
      CHEST,
      SHULKER,
      HOPPER;
   }
}
