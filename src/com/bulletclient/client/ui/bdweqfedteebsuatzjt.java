package com.bulletclient.client.ui;

import com.bulletclient.client.util.bmvcicxvrzrtqyzcpvy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.function.Supplier;

public final class bdweqfedteebsuatzjt {
   private final Supplier<List<bmvcicxvrzrtqyzcpvy>> bpoysjukkfihmohcyho;
   private final Consumer<List<bmvcicxvrzrtqyzcpvy>> brogwsdsuvzsbhoisfs;
   private final Predicate<bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv> bfnddwopbkeebtjfron;
   private final IntPredicate bvouhzuatlunxlvhxbk;
   private final BooleanSupplier brhtyuvskziznyohysc;
   private List<bmvcicxvrzrtqyzcpvy> bvjbpfjzdfxkmicdgap = List.of();
   private int bgbajpzzqwkbabvqdca = -1;
   private boolean bzislwaqxypscecylth;
   private bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv btnpuvpbmuydewwfwqo = bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.TOGGLE;
   private String bcowusaehrwlnnsyvyr = "";

   public bdweqfedteebsuatzjt(
      Supplier<List<bmvcicxvrzrtqyzcpvy>> var1,
      Consumer<List<bmvcicxvrzrtqyzcpvy>> var2,
      Predicate<bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv> var3,
      IntPredicate var4
   ) {
      this(var1, var2, var3, var4, () -> false);
   }

   public bdweqfedteebsuatzjt(
      Supplier<List<bmvcicxvrzrtqyzcpvy>> var1,
      Consumer<List<bmvcicxvrzrtqyzcpvy>> var2,
      Predicate<bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv> var3,
      IntPredicate var4,
      BooleanSupplier var5
   ) {
      this.bpoysjukkfihmohcyho = (Supplier<List<bmvcicxvrzrtqyzcpvy>>)Objects.requireNonNull(var1);
      this.brogwsdsuvzsbhoisfs = (Consumer<List<bmvcicxvrzrtqyzcpvy>>)Objects.requireNonNull(var2);
      this.bfnddwopbkeebtjfron = (Predicate<bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv>)Objects.requireNonNull(var3);
      this.bvouhzuatlunxlvhxbk = (IntPredicate)Objects.requireNonNull(var4);
      this.brhtyuvskziznyohysc = (BooleanSupplier)Objects.requireNonNull(var5);
   }

   private void bxqegnymqbwnrqvpjqo() {
      if (this.bgbajpzzqwkbabvqdca >= 0 && !this.bvjbpfjzdfxkmicdgap.equals(this.bpoysjukkfihmohcyho.get())) {
         this.bmetwswfjeuliwcirbg();
         this.bcowusaehrwlnnsyvyr = "Bindings changed. Select a row again.";
      }
   }

   private void bmetwswfjeuliwcirbg() {
      this.bgbajpzzqwkbabvqdca = -1;
      this.bzislwaqxypscecylth = false;
      this.bvjbpfjzdfxkmicdgap = List.of();
   }

   public void bqkygwxqiuclgvfqitn() {
      this.bmetwswfjeuliwcirbg();
      this.bcowusaehrwlnnsyvyr = "";
   }

   public boolean bqelqxkcvprkwmttokd() {
      this.bxqegnymqbwnrqvpjqo();
      return this.bgbajpzzqwkbabvqdca >= 0;
   }

   public int bjjgnowjuyttrthmdwp() {
      this.bxqegnymqbwnrqvpjqo();
      return this.bgbajpzzqwkbabvqdca;
   }

   public boolean bbwfveiccignqpgaccn() {
      this.bxqegnymqbwnrqvpjqo();
      return this.bzislwaqxypscecylth;
   }

   public String message() {
      this.bxqegnymqbwnrqvpjqo();
      return this.bcowusaehrwlnnsyvyr;
   }

   public List<bmvcicxvrzrtqyzcpvy> rows() {
      this.bxqegnymqbwnrqvpjqo();
      List var1 = (List)this.bpoysjukkfihmohcyho.get();
      if (!this.bzislwaqxypscecylth) {
         return var1;
      } else {
         ArrayList var2 = new ArrayList(var1);
         var2.add(new bmvcicxvrzrtqyzcpvy(-1, this.btnpuvpbmuydewwfwqo));
         return List.copyOf(var2);
      }
   }

   public boolean bxlraztmllphwtpnrkh(int var1) {
      this.bqkygwxqiuclgvfqitn();
      List var2 = (List)this.bpoysjukkfihmohcyho.get();
      if (var1 >= 0 && var1 < var2.size()) {
         this.bvjbpfjzdfxkmicdgap = List.copyOf(var2);
         this.bgbajpzzqwkbabvqdca = var1;
         return true;
      } else {
         return false;
      }
   }

   public boolean bftbrnhjeaxegqvgypa() {
      this.bqkygwxqiuclgvfqitn();
      List var1 = (List)this.bpoysjukkfihmohcyho.get();
      if (var1.size() >= 10) {
         this.bcowusaehrwlnnsyvyr = "All 10 bindings are in use.";
         return false;
      } else {
         this.btnpuvpbmuydewwfwqo = this.bfnddwopbkeebtjfron.test(bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.TOGGLE)
            ? bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.TOGGLE
            : (
               this.bfnddwopbkeebtjfron.test(bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.HOLD)
                  ? bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.HOLD
                  : bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY
            );
         this.bvjbpfjzdfxkmicdgap = List.copyOf(var1);
         this.bgbajpzzqwkbabvqdca = var1.size();
         this.bzislwaqxypscecylth = true;
         return true;
      }
   }

   public bdweqfedteebsuatzjt.bkctflqpmnptkckehdv bnpljpcmjbfqvzuxwpm(int var1) {
      if (!this.bqelqxkcvprkwmttokd()) {
         return bdweqfedteebsuatzjt.bkctflqpmnptkckehdv.NONE;
      } else if (var1 == 256) {
         this.bqkygwxqiuclgvfqitn();
         return bdweqfedteebsuatzjt.bkctflqpmnptkckehdv.CANCELLED;
      } else {
         List var2 = (List)this.bpoysjukkfihmohcyho.get();
         if (var1 != 259 && var1 != 261) {
            if (!this.bvouhzuatlunxlvhxbk.test(var1)) {
               this.bcowusaehrwlnnsyvyr = "That key is unavailable.";
               return bdweqfedteebsuatzjt.bkctflqpmnptkckehdv.REJECTED;
            } else {
               for (int var3 = 0; var3 < var2.size(); var3++) {
                  if (var3 != this.bgbajpzzqwkbabvqdca && ((bmvcicxvrzrtqyzcpvy)var2.get(var3)).key() == var1) {
                     this.bcowusaehrwlnnsyvyr = "That key is already assigned here.";
                     return bdweqfedteebsuatzjt.bkctflqpmnptkckehdv.REJECTED;
                  }
               }

               bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv var5 = this.bzislwaqxypscecylth
                  ? this.btnpuvpbmuydewwfwqo
                  : ((bmvcicxvrzrtqyzcpvy)var2.get(this.bgbajpzzqwkbabvqdca)).mode();
               if (!this.bfnddwopbkeebtjfron.test(var5)) {
                  if (!this.brhtyuvskziznyohysc.getAsBoolean()) {
                     this.bcowusaehrwlnnsyvyr = "Choose a supported activation mode.";
                     return bdweqfedteebsuatzjt.bkctflqpmnptkckehdv.REJECTED;
                  }

                  var5 = bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY;
               }

               ArrayList var4 = new ArrayList(var2);
               if (this.bzislwaqxypscecylth) {
                  var4.add(new bmvcicxvrzrtqyzcpvy(var1, var5));
               } else {
                  var4.set(this.bgbajpzzqwkbabvqdca, new bmvcicxvrzrtqyzcpvy(var1, var5));
               }

               this.bmetwswfjeuliwcirbg();
               this.benumylyzzmtucdkghr(var2, var4);
               this.bcowusaehrwlnnsyvyr = "";
               return bdweqfedteebsuatzjt.bkctflqpmnptkckehdv.ACCEPTED;
            }
         } else if (this.bzislwaqxypscecylth) {
            this.bqkygwxqiuclgvfqitn();
            return bdweqfedteebsuatzjt.bkctflqpmnptkckehdv.CANCELLED;
         } else {
            this.bbmcqzmcnkdjquxjuuo(this.bgbajpzzqwkbabvqdca);
            return bdweqfedteebsuatzjt.bkctflqpmnptkckehdv.ACCEPTED;
         }
      }
   }

   public boolean bkctflqpmnptkckehdv(int var1, bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv var2) {
      List var3 = this.rows();
      if (var1 < 0 || var1 >= var3.size() || !this.bfnddwopbkeebtjfron.test(var2)) {
         return false;
      } else if (this.bzislwaqxypscecylth && this.bgbajpzzqwkbabvqdca == var1) {
         this.btnpuvpbmuydewwfwqo = var2;
         this.bcowusaehrwlnnsyvyr = "";
         return true;
      } else {
         List var4 = (List)this.bpoysjukkfihmohcyho.get();
         this.bqkygwxqiuclgvfqitn();
         ArrayList var5 = new ArrayList(var4);
         var5.set(var1, new bmvcicxvrzrtqyzcpvy(((bmvcicxvrzrtqyzcpvy)var4.get(var1)).key(), var2));
         this.benumylyzzmtucdkghr(var4, var5);
         return true;
      }
   }

   public boolean bbmcqzmcnkdjquxjuuo(int var1) {
      if (var1 < 0 || var1 >= this.rows().size()) {
         return false;
      } else if (this.bzislwaqxypscecylth && var1 == this.bgbajpzzqwkbabvqdca) {
         this.bqkygwxqiuclgvfqitn();
         return true;
      } else {
         List var2 = (List)this.bpoysjukkfihmohcyho.get();
         this.bqkygwxqiuclgvfqitn();
         ArrayList var3 = new ArrayList(var2);
         if (var1 == 0) {
            var3.set(0, new bmvcicxvrzrtqyzcpvy(-1, ((bmvcicxvrzrtqyzcpvy)var2.getFirst()).mode()));
         } else {
            var3.remove(var1);
         }

         this.benumylyzzmtucdkghr(var2, var3);
         return true;
      }
   }

   public List<bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv> bfagnvyzusedcvvwpho(int var1) {
      List var2 = this.rows();
      if (var1 >= 0 && var1 < var2.size()) {
         ArrayList var3 = new ArrayList(3);
         boolean var4 = this.bfnddwopbkeebtjfron.test(bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.TOGGLE)
            || this.bfnddwopbkeebtjfron.test(bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.HOLD);

         for (bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv var8 : bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.values()) {
            if (this.bfnddwopbkeebtjfron.test(var8)
               && (
                  var8 != bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY
                     || var1 <= 0
                     || !var4
                     || ((bmvcicxvrzrtqyzcpvy)var2.get(var1)).mode() == bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY
               )) {
               var3.add(var8);
            }
         }

         return List.copyOf(var3);
      } else {
         return List.of();
      }
   }

   private void benumylyzzmtucdkghr(List<bmvcicxvrzrtqyzcpvy> var1, List<bmvcicxvrzrtqyzcpvy> var2) {
      List var3 = List.copyOf(var2);
      if (!var1.equals(var3)) {
         this.brogwsdsuvzsbhoisfs.accept(var3);
      }
   }

   public static String bkctflqpmnptkckehdv(bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv var0) {
      return switch (var0) {
         case LEGACY -> "Default";
         case TOGGLE -> "Toggle";
         case HOLD -> "Hold";
      };
   }

   public static enum bkctflqpmnptkckehdv {
      NONE,
      ACCEPTED,
      CANCELLED,
      REJECTED;
   }
}
