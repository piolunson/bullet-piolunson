package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public final class bkrdhceilmpkebderhj<I> {
   private static final long bdzukvwxnaglnckrqde = 1500000000L;
   private static final long btbzeguncptcefgoujs = 3000000000L;
   private static final int bsjguhpeleoqibczkkv = 128;
   private final LinkedHashMap<bkrdhceilmpkebderhj.bfxqezogxjgsojjjzvw, bkrdhceilmpkebderhj.benumylyzzmtucdkghr<I>> bbjyaafqvxlyicgvxgy = new LinkedHashMap(
      16, 0.75F, true
   );
   private bkrdhceilmpkebderhj.bgwhwihbukxgcmfkmlw bgeggcppmwdrtqryzsx;
   private bkrdhceilmpkebderhj.bkctflqpmnptkckehdv bmveehxffvpfyevqmer;

   public void bupjcdexpmkvgzzrtxp() {
      this.bbjyaafqvxlyicgvxgy.clear();
      this.bgeggcppmwdrtqryzsx = null;
      this.bmveehxffvpfyevqmer = null;
   }

   public void bvihasdfavzrquznzvy() {
      this.bgeggcppmwdrtqryzsx = null;
   }

   public void bjfehufeduurmcsjjrz(long var1) {
      if (this.bgeggcppmwdrtqryzsx != null && !bvvjsfohvxmiundfxqx(var1, this.bgeggcppmwdrtqryzsx.requestedAt, 1500000000L)) {
         this.bgeggcppmwdrtqryzsx = null;
      }
   }

   public void close() {
      this.bgeggcppmwdrtqryzsx = null;
      this.bmveehxffvpfyevqmer = null;
   }

   public int size() {
      return this.bbjyaafqvxlyicgvxgy.size();
   }

   public int bcemeziuyorqivhyjyj() {
      return this.bmveehxffvpfyevqmer == null ? -1 : this.bmveehxffvpfyevqmer.menuId;
   }

   public bkrdhceilmpkebderhj.bsxubcxqdnuuobulofm bgqeaujfdtyhgpfyllc() {
      return this.bgeggcppmwdrtqryzsx == null ? null : this.bgeggcppmwdrtqryzsx.origin;
   }

   public bkrdhceilmpkebderhj.bsxubcxqdnuuobulofm bxlboncnuxkvhabkknq() {
      return this.bmveehxffvpfyevqmer == null ? null : this.bmveehxffvpfyevqmer.origin;
   }

   public void bkctflqpmnptkckehdv(bkrdhceilmpkebderhj.bsxubcxqdnuuobulofm var1, long var2) {
      this.bgeggcppmwdrtqryzsx = null;
      this.bmveehxffvpfyevqmer = null;
      if (var1 != null && var1.key != null && var1.kind != null && var1.fingerprint != null && (var1.slots == 27 || var1.slots == 54)) {
         if (var1.kind == bkrdhceilmpkebderhj.bvvjsfohvxmiundfxqx.CHEST || var1.slots == 27) {
            this.bgeggcppmwdrtqryzsx = new bkrdhceilmpkebderhj.bgwhwihbukxgcmfkmlw(var1, var2);
         }
      }
   }

   public boolean bkctflqpmnptkckehdv(int var1, bkrdhceilmpkebderhj.bvvjsfohvxmiundfxqx var2, int var3, long var4) {
      bkrdhceilmpkebderhj.bgwhwihbukxgcmfkmlw var6 = this.bgeggcppmwdrtqryzsx;
      this.bgeggcppmwdrtqryzsx = null;
      this.bmveehxffvpfyevqmer = null;
      if (var6 != null && var1 > 0 && bvvjsfohvxmiundfxqx(var4, var6.requestedAt, 1500000000L) && var6.origin.kind == var2 && var6.origin.slots == var3) {
         this.bmveehxffvpfyevqmer = new bkrdhceilmpkebderhj.bkctflqpmnptkckehdv(var6.origin, var1, var4, false);
         return true;
      } else {
         return false;
      }
   }

   public boolean bkctflqpmnptkckehdv(int var1, List<I> var2, long var3) {
      if (this.bmveehxffvpfyevqmer != null
         && this.bmveehxffvpfyevqmer.menuId == var1
         && var2 != null
         && var2.size() == this.bmveehxffvpfyevqmer.origin.slots + 36
         && bvvjsfohvxmiundfxqx(var3, this.bmveehxffvpfyevqmer.openedAt, Long.MAX_VALUE)) {
         bkrdhceilmpkebderhj.benumylyzzmtucdkghr var5 = (bkrdhceilmpkebderhj.benumylyzzmtucdkghr)this.bbjyaafqvxlyicgvxgy
            .get(this.bmveehxffvpfyevqmer.origin.key);
         boolean var6 = this.bmveehxffvpfyevqmer.fullReceived && var5 != null && var5.origin == this.bmveehxffvpfyevqmer.origin;
         if ((bvvjsfohvxmiundfxqx(var3, this.bmveehxffvpfyevqmer.openedAt, 3000000000L) || var6)
            && (!var6 || bvvjsfohvxmiundfxqx(var3, var5.receivedAt, Long.MAX_VALUE))) {
            List var7 = var2.subList(0, this.bmveehxffvpfyevqmer.origin.slots);
            if (var7.stream().anyMatch(var0 -> var0 == null)) {
               return false;
            } else {
               this.bkctflqpmnptkckehdv(new bkrdhceilmpkebderhj.benumylyzzmtucdkghr<>(this.bmveehxffvpfyevqmer.origin, List.copyOf(var7), var3));
               this.bmveehxffvpfyevqmer = new bkrdhceilmpkebderhj.bkctflqpmnptkckehdv(
                  this.bmveehxffvpfyevqmer.origin, this.bmveehxffvpfyevqmer.menuId, this.bmveehxffvpfyevqmer.openedAt, true
               );
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean bkctflqpmnptkckehdv(int var1, int var2, I var3, long var4) {
      if (this.bmveehxffvpfyevqmer != null
         && this.bmveehxffvpfyevqmer.fullReceived
         && this.bmveehxffvpfyevqmer.menuId == var1
         && var2 >= 0
         && var2 < this.bmveehxffvpfyevqmer.origin.slots
         && var3 != null) {
         bkrdhceilmpkebderhj.benumylyzzmtucdkghr var6 = (bkrdhceilmpkebderhj.benumylyzzmtucdkghr)this.bbjyaafqvxlyicgvxgy
            .get(this.bmveehxffvpfyevqmer.origin.key);
         if (var6 != null && var6.origin == this.bmveehxffvpfyevqmer.origin && var4 >= var6.receivedAt) {
            ArrayList var7 = new ArrayList(var6.items);
            var7.set(var2, var3);
            this.bkctflqpmnptkckehdv(new bkrdhceilmpkebderhj.benumylyzzmtucdkghr<>(this.bmveehxffvpfyevqmer.origin, List.copyOf(var7), var4));
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public bkrdhceilmpkebderhj.benumylyzzmtucdkghr<I> bkctflqpmnptkckehdv(bkrdhceilmpkebderhj.bfxqezogxjgsojjjzvw var1, long var2, long var4) {
      bkrdhceilmpkebderhj.benumylyzzmtucdkghr var6 = (bkrdhceilmpkebderhj.benumylyzzmtucdkghr)this.bbjyaafqvxlyicgvxgy.get(var1);
      if (var6 != null && !bvvjsfohvxmiundfxqx(var4, var6.receivedAt, Math.max(0L, var2))) {
         this.bbjyaafqvxlyicgvxgy.remove(var1);
         return null;
      } else {
         return var6;
      }
   }

   public List<bkrdhceilmpkebderhj.benumylyzzmtucdkghr<I>> bngpubgylysrzmrqmtt() {
      return List.copyOf(this.bbjyaafqvxlyicgvxgy.values());
   }

   public void bkctflqpmnptkckehdv(bkrdhceilmpkebderhj.bfxqezogxjgsojjjzvw var1) {
      this.bbjyaafqvxlyicgvxgy.remove(var1);
      if (this.bgeggcppmwdrtqryzsx != null && this.bgeggcppmwdrtqryzsx.origin.key.equals(var1)) {
         this.bgeggcppmwdrtqryzsx = null;
      }

      if (this.bmveehxffvpfyevqmer != null && this.bmveehxffvpfyevqmer.origin.key.equals(var1)) {
         this.bmveehxffvpfyevqmer = null;
      }
   }

   private void bkctflqpmnptkckehdv(bkrdhceilmpkebderhj.benumylyzzmtucdkghr<I> var1) {
      this.bbjyaafqvxlyicgvxgy.put(var1.origin.key, var1);

      while (this.bbjyaafqvxlyicgvxgy.size() > 128) {
         this.bbjyaafqvxlyicgvxgy.remove(this.bbjyaafqvxlyicgvxgy.keySet().iterator().next());
      }
   }

   private static boolean bvvjsfohvxmiundfxqx(long var0, long var2, long var4) {
      long var6 = var0 - var2;
      return var6 >= 0L && var6 <= var4;
   }

   public record benumylyzzmtucdkghr<I>(bkrdhceilmpkebderhj.bsxubcxqdnuuobulofm origin, List<I> items, long receivedAt) {
   }

   public record bfxqezogxjgsojjjzvw(int x, int y, int z) {
   }

   private record bgwhwihbukxgcmfkmlw(bkrdhceilmpkebderhj.bsxubcxqdnuuobulofm origin, long requestedAt) {
   }

   private record bkctflqpmnptkckehdv(bkrdhceilmpkebderhj.bsxubcxqdnuuobulofm origin, int menuId, long openedAt, boolean fullReceived) {
   }

   public record bsxubcxqdnuuobulofm(bkrdhceilmpkebderhj.bfxqezogxjgsojjjzvw key, bkrdhceilmpkebderhj.bvvjsfohvxmiundfxqx kind, int slots, Object fingerprint) {
   }

   public static enum bvvjsfohvxmiundfxqx {
      CHEST,
      BARREL,
      SHULKER;
   }
}
