package com.bulletclient.client.util;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;

public final class bcjvirxqexlbxrxpcub<T> {
   public static final int bxebfyopjuafnqfkxvu = 297;
   private static final int byylnfoatysxzgslvbd = 3;
   private final Map<T, Boolean> bcfrquvjiwpuvfncqrj = new LinkedHashMap();
   private boolean bbyqkpbgykuxfyclqxa;

   public boolean bzczwtgioeqvyxrgpkr() {
      return this.bbyqkpbgykuxfyclqxa;
   }

   public boolean bkctflqpmnptkckehdv(Collection<T> var1, Predicate<T> var2) {
      if (this.bbyqkpbgykuxfyclqxa) {
         return false;
      } else {
         this.bcfrquvjiwpuvfncqrj.clear();

         for (Object var4 : var1) {
            this.bcfrquvjiwpuvfncqrj.put(var4, var2.test(var4));
         }

         this.bbyqkpbgykuxfyclqxa = true;
         return true;
      }
   }

   public boolean bgwhwihbukxgcmfkmlw(T var1, boolean var2) {
      return this.bbyqkpbgykuxfyclqxa ? (Boolean)this.bcfrquvjiwpuvfncqrj.getOrDefault(var1, var2) : var2;
   }

   public Map<T, Boolean> bdqqsqzdogjsscdvxht() {
      if (!this.bbyqkpbgykuxfyclqxa) {
         return Map.of();
      } else {
         LinkedHashMap var1 = new LinkedHashMap(this.bcfrquvjiwpuvfncqrj);
         this.bcfrquvjiwpuvfncqrj.clear();
         this.bbyqkpbgykuxfyclqxa = false;
         return var1;
      }
   }

   public static boolean bskzrjfcvtzugwlbewp(int var0, int var1) {
      return bpsbszsfilaibrjmqxe(var0, var1);
   }

   public static boolean bpsbszsfilaibrjmqxe(int var0, int var1) {
      return var0 == 297 && (var1 & 3) == 3;
   }

   public static bcjvirxqexlbxrxpcub.benumylyzzmtucdkghr bfxqezogxjgsojjjzvw(int var0, int var1, boolean var2) {
      if (!bpsbszsfilaibrjmqxe(var0, var1)) {
         return bcjvirxqexlbxrxpcub.benumylyzzmtucdkghr.NONE;
      } else {
         return var2 ? bcjvirxqexlbxrxpcub.benumylyzzmtucdkghr.CONSUME : bcjvirxqexlbxrxpcub.benumylyzzmtucdkghr.RESET;
      }
   }

   public static <T> void bkctflqpmnptkckehdv(Map<T, Boolean> var0, Consumer<T> var1, Consumer<T> var2, BiConsumer<T, RuntimeException> var3) {
      for (Entry var5 : var0.entrySet()) {
         if ((Boolean)var5.getValue()) {
            try {
               var1.accept(var5.getKey());
            } catch (RuntimeException var9) {
               try {
                  var2.accept(var5.getKey());
               } catch (RuntimeException var8) {
                  if (var8 != var9) {
                     var9.addSuppressed(var8);
                  }
               }

               var3.accept(var5.getKey(), var9);
            }
         }
      }
   }

   public static enum benumylyzzmtucdkghr {
      NONE,
      CONSUME,
      RESET;
   }

   public static final class bfxqezogxjgsojjjzvw {
      private boolean bbyqkpbgykuxfyclqxa;

      public boolean bskzrjfcvtzugwlbewp(boolean var1) {
         this.bbyqkpbgykuxfyclqxa |= var1;
         return this.bbyqkpbgykuxfyclqxa;
      }

      public boolean bzczwtgioeqvyxrgpkr() {
         return this.bbyqkpbgykuxfyclqxa;
      }

      public void bwjisxiirkfsqfhsqjn() {
         this.bbyqkpbgykuxfyclqxa = false;
      }
   }

   public static final class bkctflqpmnptkckehdv {
      private long besudeemaatrifilgof;
      private long bpcluhhrzcdigbuzoyv;

      public long request() {
         if (this.bpcluhhrzcdigbuzoyv != 0L) {
            return 0L;
         } else {
            this.besudeemaatrifilgof = this.besudeemaatrifilgof == Long.MAX_VALUE ? 1L : this.besudeemaatrifilgof + 1L;
            return this.bpcluhhrzcdigbuzoyv = this.besudeemaatrifilgof;
         }
      }

      public boolean bhzjqmuuyhkwsalolld(long var1) {
         return var1 != 0L && this.bpcluhhrzcdigbuzoyv == var1;
      }

      public boolean bssjifcbliuubueddkh(long var1, boolean var3) {
         if (!this.bhzjqmuuyhkwsalolld(var1)) {
            return false;
         } else {
            this.bpcluhhrzcdigbuzoyv = 0L;
            return var3;
         }
      }

      public void bhuxhnxxrbwerwqeisb(long var1) {
         if (this.bhzjqmuuyhkwsalolld(var1)) {
            this.bpcluhhrzcdigbuzoyv = 0L;
         }
      }

      public void bqkygwxqiuclgvfqitn() {
         this.bpcluhhrzcdigbuzoyv = 0L;
      }
   }
}
