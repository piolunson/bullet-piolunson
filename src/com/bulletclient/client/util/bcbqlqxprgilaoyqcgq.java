package com.bulletclient.client.util;

import java.util.Arrays;

public final class bcbqlqxprgilaoyqcgq {
   private final long[] bkyzawovpvqkzofquov = new long[bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.values().length];
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private long bnymisqfmziuumbpnbe;
   private int bbtmoinwxmlyojycrry = Integer.MIN_VALUE;
   private bcbqlqxprgilaoyqcgq.bkctflqpmnptkckehdv brclauzayibllslfivu;
   private String bkhiyanohnrxwmspccs = "";
   private String bjulkaejjporzfhgibz = "";
   private String bhtxoxxsqsjjhxauilv = "";
   private String bcdjzpnboeeczlbhwqf = "";
   private int bgqivrhmfrbjglwsljv = -1;
   private String bfwmlwwxbybitxlbidu = "";
   private int byuohocdpcppmeomyuu = Integer.MIN_VALUE;

   public void bupjcdexpmkvgzzrtxp() {
      Arrays.fill(this.bkyzawovpvqkzofquov, 0L);
      this.bnymisqfmziuumbpnbe = 0L;
      this.bbtmoinwxmlyojycrry = Integer.MIN_VALUE;
      this.brtrqdjaojhkiehriqq = this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = null;
      this.brclauzayibllslfivu = null;
      this.bajmssmacdwpltqhnet();
   }

   public void bkctflqpmnptkckehdv(
      Object var1, Object var2, Object var3, int var4, int var5, double var6, int var8, String var9, String var10, double var11, String var13
   ) {
      if (var1 != this.brtrqdjaojhkiehriqq || var2 != this.bqvfnbleutdmpguxhqn || var3 != this.bssjifcbliuubueddkh) {
         this.bupjcdexpmkvgzzrtxp();
         this.brtrqdjaojhkiehriqq = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.bssjifcbliuubueddkh = var3;
      }

      bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr var14 = bbztbqkxiecxvuoigeg(var13);
      this.brclauzayibllslfivu = new bcbqlqxprgilaoyqcgq.bkctflqpmnptkckehdv(
         var4,
         var5,
         Double.isFinite(var6) ? var6 : Double.NaN,
         var8 >= 0 && var8 <= 8 ? var8 : -1,
         btewvctgzwuxdhjclwb(var9, 32),
         btewvctgzwuxdhjclwb(var10, 64),
         Double.isFinite(var11) && var11 >= 0.0 ? var11 : Double.NaN,
         var14
      );
      if (var4 != this.bbtmoinwxmlyojycrry) {
         this.bbtmoinwxmlyojycrry = var4;
         this.bnymisqfmziuumbpnbe = bmltgtyahuzmwdhcvsh(this.bnymisqfmziuumbpnbe);
         this.bkyzawovpvqkzofquov[var14.ordinal()] = bmltgtyahuzmwdhcvsh(this.bkyzawovpvqkzofquov[var14.ordinal()]);
      }
   }

   public static long bmltgtyahuzmwdhcvsh(long var0) {
      return var0 == Long.MAX_VALUE ? var0 : var0 + 1L;
   }

   public long bfnencddzgtjvoegwvv() {
      return this.bnymisqfmziuumbpnbe;
   }

   public long bkctflqpmnptkckehdv(bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr var1) {
      return this.bkyzawovpvqkzofquov[var1.ordinal()];
   }

   public bcbqlqxprgilaoyqcgq.bkctflqpmnptkckehdv bdqbzvrigtcmwcqhaev() {
      return this.brclauzayibllslfivu;
   }

   public String bzjtgsqmhfsoakmwffy() {
      StringBuilder var1 = new StringBuilder("observedKeybindTicks=").append(this.bnymisqfmziuumbpnbe).append(" reasons=");

      for (bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr var5 : bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.values()) {
         if (this.bkctflqpmnptkckehdv(var5) > 0L) {
            var1.append(var5).append(':').append(this.bkctflqpmnptkckehdv(var5)).append(';');
         }
      }

      return this.brclauzayibllslfivu == null
         ? var1.append(" last=none").toString()
         : var1.append(" lastTick=")
            .append(this.brclauzayibllslfivu.tick())
            .append(" target=")
            .append(this.brclauzayibllslfivu.target())
            .append(" fall=")
            .append(this.brclauzayibllslfivu.fall())
            .append(" slot=")
            .append(this.brclauzayibllslfivu.slot())
            .append(" stage=")
            .append(this.brclauzayibllslfivu.stage())
            .append(" nativeGate=")
            .append(this.brclauzayibllslfivu.nativeGate())
            .append(" nativeContact=")
            .append(this.brclauzayibllslfivu.nativeContact())
            .append(" reason=")
            .append(this.brclauzayibllslfivu.reason())
            .toString();
   }

   public void bkctflqpmnptkckehdv(boolean var1, int var2, double var3, String var5, String var6, String var7) {
      if (var1) {
         this.bkhiyanohnrxwmspccs = btktsyzjpevueiiqpxe(var5, 90);
         this.bjulkaejjporzfhgibz = btktsyzjpevueiiqpxe(var6, 32);
         this.bhtxoxxsqsjjhxauilv = btktsyzjpevueiiqpxe(var7, 64);
         this.bgqivrhmfrbjglwsljv = var2 >= 0 && var2 <= 8 ? var2 : -1;
         this.bcdjzpnboeeczlbhwqf = Double.isFinite(var3) && var3 >= 0.0 ? btewvctgzwuxdhjclwb(Double.toString(var3), 20) : "unknown";
      }
   }

   public String boebzuddnuyuzphdcpr() {
      return this.bkhiyanohnrxwmspccs.isEmpty()
         ? ""
         : this.bkhiyanohnrxwmspccs
            + " | stage="
            + this.bjulkaejjporzfhgibz
            + " native="
            + this.bhtxoxxsqsjjhxauilv
            + " slot="
            + (this.bgqivrhmfrbjglwsljv < 0 ? "unknown" : Integer.toString(this.bgqivrhmfrbjglwsljv + 1))
            + " fall="
            + this.bcdjzpnboeeczlbhwqf;
   }

   private static String btktsyzjpevueiiqpxe(String var0, int var1) {
      return btewvctgzwuxdhjclwb(var0 == null ? "none" : var0.replace('\r', ' ').replace('\n', ' ').replace('\t', ' '), var1);
   }

   public void bajmssmacdwpltqhnet() {
      this.bkhiyanohnrxwmspccs = this.bjulkaejjporzfhgibz = this.bhtxoxxsqsjjhxauilv = this.bcdjzpnboeeczlbhwqf = this.bfwmlwwxbybitxlbidu = "";
      this.bgqivrhmfrbjglwsljv = -1;
      this.byuohocdpcppmeomyuu = Integer.MIN_VALUE;
   }

   public String brtrqdjaojhkiehriqq(int var1, boolean var2) {
      if (var2 && !this.bkhiyanohnrxwmspccs.isEmpty()) {
         String var3 = this.bkhiyanohnrxwmspccs + "|" + this.bjulkaejjporzfhgibz + "|" + this.bhtxoxxsqsjjhxauilv + "|" + this.bgqivrhmfrbjglwsljv;
         if (var3.equals(this.bfwmlwwxbybitxlbidu)) {
            return null;
         } else if (this.byuohocdpcppmeomyuu != Integer.MIN_VALUE && (long)var1 - this.byuohocdpcppmeomyuu < 40L) {
            return null;
         } else {
            this.byuohocdpcppmeomyuu = var1;
            this.bfwmlwwxbybitxlbidu = var3;
            return this.boebzuddnuyuzphdcpr();
         }
      } else {
         return null;
      }
   }

   private static String btewvctgzwuxdhjclwb(String var0, int var1) {
      if (var0 == null) {
         return "none";
      } else if (var0.length() <= var1) {
         return var0;
      } else {
         int var2 = var1;
         if (Character.isHighSurrogate(var0.charAt(var1 - 1)) && Character.isLowSurrogate(var0.charAt(var1))) {
            var2 = var1 - 1;
         }

         return var0.substring(0, var2);
      }
   }

   public static bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr bbztbqkxiecxvuoigeg(String var0) {
      if (var0 == null) {
         return bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.OTHER;
      } else {
         return switch (var0) {
            case "Waiting for an eligible target and available controls" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.CONTROLS;
            case "Waiting for owned axe-to-mace follow-up" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.FOLLOWUP;
            case "Owned swap follow-up cancelled" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.SELECTION;
            case "Waiting for falling attack controls after gliding" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.GLIDING;
            case "Waiting for native chestplate equipment" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.EQUIPMENT;
            case "Waiting for available movement controls" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.MOVEMENT;
            case "Waiting for the native mining action to finish" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.MINING;
            case "Waiting for fall threshold" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.FALL;
            case "Waiting for native attack timing" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.TIMING;
            case "Waiting for silent rotation ownership", "Waiting for visible rotation ownership" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.ROTATION;
            case "Mace Swap cooperation unavailable", "No permitted mace for this attack" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.WEAPON;
            case "Waiting for a dispatched movement pose" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.POSE;
            case "Waiting for a visible native attack ray" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.CONTACT;
            case "Waiting for native full charge or item cooldown", "Waiting for native item eligibility" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.ITEM;
            case "Waiting for matching native attack admission" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.TICKET;
            case "Weapon preparation cancelled" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.PREPARATION;
            case "Prepared native attack rejected" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.FINAL_PROOF;
            case "Native selected-weapon ray missed the target" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.PICKER;
            case "Native attack admitted" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.ADMITTED;
            case "Native attempt awaiting admission" -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.NO_ADMISSION;
            default -> bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr.OTHER;
         };
      }
   }

   public static enum benumylyzzmtucdkghr {
      CONTROLS,
      FOLLOWUP,
      SELECTION,
      GLIDING,
      EQUIPMENT,
      MOVEMENT,
      MINING,
      FALL,
      TIMING,
      ROTATION,
      WEAPON,
      POSE,
      CONTACT,
      ITEM,
      TICKET,
      PREPARATION,
      FINAL_PROOF,
      PICKER,
      ADMITTED,
      NO_ADMISSION,
      OTHER;
   }

   public record bkctflqpmnptkckehdv(
      int tick, int target, double fall, int slot, String stage, String nativeGate, double nativeContact, bcbqlqxprgilaoyqcgq.benumylyzzmtucdkghr reason
   ) {
   }
}
