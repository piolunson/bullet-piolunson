package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class bhlnjkjecynkkuuajfo {
   public static final int bmoqztuiwvwjijmjhbn = 1;
   public static final int blahdjbpeyhgvfghwlq = 2;
   public static final int bkrcyqyrctpoeptnngv = 4;
   public static final int bqtugqxizibjhdmzpvz = 8;
   public static final int bfpfsqwnaetksbqvmah = 16;
   public static final int biygmytrruvidspauzg = 32;
   public static final int bdhzaeopvdtefuiilis = 64;
   public static final int blrzzrmnuhnsuzzymhn = 128;
   public static final int byqwkasbnssgwvdjqwj = 255;
   private final LinkedHashMap<bhlnjkjecynkkuuajfo.benumylyzzmtucdkghr, bhlnjkjecynkkuuajfo.bkctflqpmnptkckehdv> bkptgnwevchlrylkrra = new LinkedHashMap();
   private bhlnjkjecynkkuuajfo.bvvjsfohvxmiundfxqx bngsasitmxzngktqqob;
   private long bsdauydfexdvddouklk = Long.MIN_VALUE;
   private Set<bhlnjkjecynkkuuajfo.benumylyzzmtucdkghr> btwmxxmfxbaengqvthw = Set.of();

   public Set<bhlnjkjecynkkuuajfo.benumylyzzmtucdkghr> bkctflqpmnptkckehdv(
      long var1, bhlnjkjecynkkuuajfo.bvvjsfohvxmiundfxqx var3, List<bhlnjkjecynkkuuajfo.bfxqezogxjgsojjjzvw> var4
   ) {
      if (var3 != null && var4 != null) {
         if (!var3.equals(this.bngsasitmxzngktqqob) || var1 < this.bsdauydfexdvddouklk) {
            this.bupjcdexpmkvgzzrtxp();
         }

         this.bngsasitmxzngktqqob = var3;
         if (var1 == this.bsdauydfexdvddouklk) {
            return this.btwmxxmfxbaengqvthw;
         } else {
            long var5 = this.bsdauydfexdvddouklk;
            this.bsdauydfexdvddouklk = var1;
            this.bkptgnwevchlrylkrra
               .entrySet()
               .removeIf(var3x -> var1 - ((bhlnjkjecynkkuuajfo.bkctflqpmnptkckehdv)var3x.getValue()).bzdyoizxtiuftvumeds > var3.historyTicks());
            HashSet var7 = new HashSet();
            HashSet var8 = new HashSet();
            int var9 = 0;

            for (bhlnjkjecynkkuuajfo.bfxqezogxjgsojjjzvw var11 : var4) {
               if (var9++ >= var3.maximumPlayers()) {
                  break;
               }

               if (var11 != null && var11.key() != null && var11.key().uuid() != null && var8.add(var11.key())) {
                  bhlnjkjecynkkuuajfo.bkctflqpmnptkckehdv var12 = (bhlnjkjecynkkuuajfo.bkctflqpmnptkckehdv)this.bkptgnwevchlrylkrra.get(var11.key());
                  if (var12 != null) {
                     if (var12.bzdyoizxtiuftvumeds != var5) {
                        this.bkptgnwevchlrylkrra.put(var11.key(), var12 = new bhlnjkjecynkkuuajfo.bkctflqpmnptkckehdv(var1));
                     }
                  } else {
                     while (this.bkptgnwevchlrylkrra.size() >= var3.maximumPlayers()) {
                        this.bkptgnwevchlrylkrra.remove(this.bkptgnwevchlrylkrra.keySet().iterator().next());
                     }

                     this.bkptgnwevchlrylkrra.put(var11.key(), var12 = new bhlnjkjecynkkuuajfo.bkctflqpmnptkckehdv(var1));
                  }

                  long var13 = Math.max(0L, var1 - var12.bzdyoizxtiuftvumeds);
                  boolean var15 = Double.isFinite(var11.x()) && Double.isFinite(var11.y()) && Double.isFinite(var11.z());
                  boolean var16 = var15
                     && var12.brfhjdcuwsoewyuiqzo
                     && !var11.movementExempt()
                     && !var11.onGround()
                     && var11.fallDistance() <= 0.01
                     && Math.abs(var11.y() - var12.bmpymbpdoeuekscnfya) < 0.005;
                  var12.bjkdsmwwtfcdwevqrqe = var16 ? (int)Math.min(200L, var12.bjkdsmwwtfcdwevqrqe + var13) : 0;
                  var12.bmpymbpdoeuekscnfya = var11.y();
                  var12.brfhjdcuwsoewyuiqzo = var15;
                  var12.bzdyoizxtiuftvumeds = var1;
                  if (var1 - var12.brvtfqnilxssnikavve < var3.graceTicks()) {
                     var12.bbrduhfrynlkbhwraua = var12.bkxvsjjalkvzuigkzga = 0;
                  } else {
                     int var17 = 0;
                     int var18 = 0;
                     if (var3.checks(1) && !var11.rosterPresent()) {
                        var17++;
                     }

                     if (var3.checks(2) && var11.rosterPresent() && var11.ping() < 0) {
                        var17++;
                     }

                     if (var3.checks(4) && var11.identityMismatch()) {
                        var17 += 2;
                     }

                     if (var3.checks(64) && var11.duplicateIdentity()) {
                        var17 += 2;
                     }

                     if (var3.checks(128) && var11.entityIdMismatch()) {
                        var17 += 2;
                     }

                     if (var3.checks(16) && !var15) {
                        var18 += 2;
                     }

                     if (var3.checks(8) && var11.invisibleWithoutKnownEffect() && !var11.movementExempt()) {
                        var18++;
                     }

                     if (var3.checks(32) && var12.bjkdsmwwtfcdwevqrqe >= 20) {
                        var18++;
                     }

                     var12.bbrduhfrynlkbhwraua = bcegkuhgrmydzajylsm(var12.bbrduhfrynlkbhwraua, var17);
                     var12.bkxvsjjalkvzuigkzga = bcegkuhgrmydzajylsm(var12.bkxvsjjalkvzuigkzga, var18);
                     if (var17 > 0
                        && var18 > 0
                        && var12.bbrduhfrynlkbhwraua >= var3.identityThreshold()
                        && var12.bkxvsjjalkvzuigkzga >= var3.behaviorThreshold()) {
                        var7.add(var11.key());
                     }
                  }
               }
            }

            this.btwmxxmfxbaengqvthw = Set.copyOf(var7);
            return this.btwmxxmfxbaengqvthw;
         }
      } else {
         this.bupjcdexpmkvgzzrtxp();
         return this.btwmxxmfxbaengqvthw;
      }
   }

   private static int bcegkuhgrmydzajylsm(int var0, int var1) {
      return var1 == 0 ? Math.max(0, var0 - 1) : Math.min(32, var0 + Math.min(2, var1));
   }

   public int bqonzdutbxjacowroxo() {
      return this.bkptgnwevchlrylkrra.size();
   }

   public Set<bhlnjkjecynkkuuajfo.benumylyzzmtucdkghr> bqvekaesnfmhqvqoavb() {
      return this.btwmxxmfxbaengqvthw;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bkptgnwevchlrylkrra.clear();
      this.btwmxxmfxbaengqvthw = Set.of();
      this.bngsasitmxzngktqqob = null;
      this.bsdauydfexdvddouklk = Long.MIN_VALUE;
   }

   public record benumylyzzmtucdkghr(UUID uuid, int entityId) {
   }

   public record bfxqezogxjgsojjjzvw(
      bhlnjkjecynkkuuajfo.benumylyzzmtucdkghr key,
      boolean rosterPresent,
      int ping,
      boolean identityMismatch,
      boolean invisibleWithoutKnownEffect,
      double x,
      double y,
      double z,
      boolean onGround,
      double fallDistance,
      boolean movementExempt,
      boolean duplicateIdentity,
      boolean entityIdMismatch
   ) {
   }

   private static final class bkctflqpmnptkckehdv {
      final long brvtfqnilxssnikavve;
      long bzdyoizxtiuftvumeds;
      double bmpymbpdoeuekscnfya;
      boolean brfhjdcuwsoewyuiqzo;
      int bjkdsmwwtfcdwevqrqe;
      int bbrduhfrynlkbhwraua;
      int bkxvsjjalkvzuigkzga;

      bkctflqpmnptkckehdv(long var1) {
         this.brvtfqnilxssnikavve = var1;
         this.bzdyoizxtiuftvumeds = var1;
      }
   }

   public record bvvjsfohvxmiundfxqx(int checks, int graceTicks, int identityThreshold, int behaviorThreshold, int maximumPlayers, int historyTicks) {
      public bvvjsfohvxmiundfxqx(int checks, int graceTicks, int identityThreshold, int behaviorThreshold, int maximumPlayers, int historyTicks) {
         checks &= 255;
         graceTicks = Math.max(0, Math.min(200, graceTicks));
         identityThreshold = Math.max(1, Math.min(32, identityThreshold));
         behaviorThreshold = Math.max(1, Math.min(32, behaviorThreshold));
         maximumPlayers = Math.max(1, Math.min(2048, maximumPlayers));
         historyTicks = Math.max(20, Math.min(400, historyTicks));
         this.checks = checks;
         this.graceTicks = graceTicks;
         this.identityThreshold = identityThreshold;
         this.behaviorThreshold = behaviorThreshold;
         this.maximumPlayers = maximumPlayers;
         this.historyTicks = historyTicks;
      }

      boolean checks(int var1) {
         return (this.checks & var1) != 0;
      }
   }
}
