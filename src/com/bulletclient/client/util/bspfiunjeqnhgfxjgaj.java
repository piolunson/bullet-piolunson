package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.IntPredicate;

public final class bspfiunjeqnhgfxjgaj {
   private static final Comparator<bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv> bnkitlrijfjpwhiyaeo = Comparator.comparingDouble(
         bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv::distance
      )
      .thenComparingInt(bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv::index);
   private final PriorityQueue<bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv> bumqthwxhqqsnphvfcs = new PriorityQueue(bnkitlrijfjpwhiyaeo);
   private final ArrayList<bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv> bbhayhqofmuiigllsdl = new ArrayList(17);
   private final BitSet blltipqlxxwjjexaiul = new BitSet();
   private bgkpnddqulluguzvmfg bhszzwqvgwdlgdnhwum;
   private long revision;
   private double bfgmogljkyqvtpuhfft;
   private double bkpkdgsldopqlletcww;
   private double bnamprupufhhmryhihp;
   private int bzkkzqmwxxhfykiuzqq;
   private boolean bzizsxxzqsgezxppxpw;

   public boolean bkctflqpmnptkckehdv(bgkpnddqulluguzvmfg var1, long var2, double var4, double var6, double var8) {
      return this.bhszzwqvgwdlgdnhwum != null
         && this.bhszzwqvgwdlgdnhwum == var1
         && this.revision == var2
         && Double.compare(this.bfgmogljkyqvtpuhfft, var4) == 0
         && Double.compare(this.bkpkdgsldopqlletcww, var6) == 0
         && Double.compare(this.bnamprupufhhmryhihp, var8) == 0;
   }

   public void benumylyzzmtucdkghr(bgkpnddqulluguzvmfg var1, long var2, double var4, double var6, double var8) {
      if (var1 != null && Double.isFinite(var4) && Double.isFinite(var6) && Double.isFinite(var8)) {
         this.bupjcdexpmkvgzzrtxp();
         this.bhszzwqvgwdlgdnhwum = var1;
         this.revision = var2;
         this.bfgmogljkyqvtpuhfft = var4;
         this.bkpkdgsldopqlletcww = var6;
         this.bnamprupufhhmryhihp = var8;
         this.buildzptucejjuytrjl(
            (int)Math.max(this.bhszzwqvgwdlgdnhwum.minX(), Math.min(this.bhszzwqvgwdlgdnhwum.maxX(), Math.floor(var4))),
            (int)Math.max(this.bhszzwqvgwdlgdnhwum.minY(), Math.min(this.bhszzwqvgwdlgdnhwum.maxY(), Math.floor(var6))),
            (int)Math.max(this.bhszzwqvgwdlgdnhwum.minZ(), Math.min(this.bhszzwqvgwdlgdnhwum.maxZ(), Math.floor(var8)))
         );
      } else {
         throw new IllegalArgumentException("A finite excavation eye and volume are required");
      }
   }

   public boolean bkctflqpmnptkckehdv(int var1, IntPredicate var2) {
      if (this.bhszzwqvgwdlgdnhwum != null && var2 != null) {
         for (int var3 = Math.max(0, var1); !this.bzizsxxzqsgezxppxpw && var3 > 0; var3--) {
            if (this.bumqthwxhqqsnphvfcs.isEmpty()
               || this.bbhayhqofmuiigllsdl.size() == 16
                  && ((bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv)this.bumqthwxhqqsnphvfcs.peek()).distance()
                     > ((bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv)this.bbhayhqofmuiigllsdl.getLast()).distance()) {
               this.bzizsxxzqsgezxppxpw = true;
               break;
            }

            bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv var4 = (bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv)this.bumqthwxhqqsnphvfcs.remove();
            this.bzkkzqmwxxhfykiuzqq++;
            if (var2.test(var4.index())) {
               this.bbhayhqofmuiigllsdl.add(var4);
               this.bbhayhqofmuiigllsdl.sort(bnkitlrijfjpwhiyaeo);
               if (this.bbhayhqofmuiigllsdl.size() > 16) {
                  this.bbhayhqofmuiigllsdl.removeLast();
               }
            }

            bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv var5 = var4.cell();
            this.buildzptucejjuytrjl(var5.x() - 1, var5.y(), var5.z());
            this.buildzptucejjuytrjl(var5.x() + 1, var5.y(), var5.z());
            this.buildzptucejjuytrjl(var5.x(), var5.y() - 1, var5.z());
            this.buildzptucejjuytrjl(var5.x(), var5.y() + 1, var5.z());
            this.buildzptucejjuytrjl(var5.x(), var5.y(), var5.z() - 1);
            this.buildzptucejjuytrjl(var5.x(), var5.y(), var5.z() + 1);
         }

         if (!this.bzizsxxzqsgezxppxpw
            && (
               this.bumqthwxhqqsnphvfcs.isEmpty()
                  || this.bbhayhqofmuiigllsdl.size() == 16
                     && ((bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv)this.bumqthwxhqqsnphvfcs.peek()).distance()
                        > ((bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv)this.bbhayhqofmuiigllsdl.getLast()).distance()
            )) {
            this.bzizsxxzqsgezxppxpw = true;
         }

         return this.bzizsxxzqsgezxppxpw;
      } else {
         throw new IllegalStateException("Begin a candidate snapshot first");
      }
   }

   private void buildzptucejjuytrjl(int var1, int var2, int var3) {
      bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv var4 = new bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv(var1, var2, var3);
      int var5 = this.bhszzwqvgwdlgdnhwum.index(var4);
      if (var5 >= 0 && !this.blltipqlxxwjjexaiul.get(var5)) {
         this.blltipqlxxwjjexaiul.set(var5);
         double var6 = var1 + 0.5 - this.bfgmogljkyqvtpuhfft;
         double var8 = var2 + 0.5 - this.bkpkdgsldopqlletcww;
         double var10 = var3 + 0.5 - this.bnamprupufhhmryhihp;
         this.bumqthwxhqqsnphvfcs.add(new bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv(var5, var4, var6 * var6 + var8 * var8 + var10 * var10));
      }
   }

   public List<bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv> beibzbwgmekyvtnvbma() {
      return this.bzizsxxzqsgezxppxpw ? this.bbhayhqofmuiigllsdl.stream().map(bspfiunjeqnhgfxjgaj.bkctflqpmnptkckehdv::cell).toList() : List.of();
   }

   public boolean complete() {
      return this.bzizsxxzqsgezxppxpw;
   }

   public int bwfozcxteqjqmwncisc() {
      return this.bzkkzqmwxxhfykiuzqq;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bhszzwqvgwdlgdnhwum = null;
      this.bumqthwxhqqsnphvfcs.clear();
      this.bbhayhqofmuiigllsdl.clear();
      this.blltipqlxxwjjexaiul.clear();
      this.bzkkzqmwxxhfykiuzqq = 0;
      this.bzizsxxzqsgezxppxpw = false;
   }

   private record bkctflqpmnptkckehdv(int index, bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv cell, double distance) {
   }
}
