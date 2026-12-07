package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;

public final class bsmtgtulcwfvyfyzmlv {
   public static final int bvsntvjimuewsnptxgv = 35;
   public static final int bdvaxyoajsizcrmupyp = 3;
   private final int buxjyvcvmtbnmwuhryb;
   private final LinkedHashMap<bsmtgtulcwfvyfyzmlv.bfxqezogxjgsojjjzvw, bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr> bqnyjrlzyqzjgwuywto = new LinkedHashMap();
   private Object bssjifcbliuubueddkh;
   private Object bqvfnbleutdmpguxhqn;
   private long besudeemaatrifilgof;
   private long received;
   private long bnaymqpfcawinewhnpd;
   private long bdftfgdizfkebkagnzs;

   public bsmtgtulcwfvyfyzmlv(int var1) {
      if (var1 < 1) {
         throw new IllegalArgumentException("Capacity must be positive");
      } else {
         this.buxjyvcvmtbnmwuhryb = var1;
      }
   }

   public boolean batqmzqcbmuzfjtbnmu(Object var1, Object var2) {
      if (var1 == null || var2 == null || this.bssjifcbliuubueddkh != var1 || this.bqvfnbleutdmpguxhqn != var2) {
         this.bupjcdexpmkvgzzrtxp();
         this.bssjifcbliuubueddkh = var1;
         this.bqvfnbleutdmpguxhqn = var2;
      }

      return var1 != null && var2 != null;
   }

   public bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr bkctflqpmnptkckehdv(int var1, bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm var2, boolean var3, boolean var4) {
      if (var1 == 3) {
         return var2 == null ? null : this.bfxqezogxjgsojjjzvw(var2);
      } else if (var1 == 35 && this.bssjifcbliuubueddkh != null && this.bqvfnbleutdmpguxhqn != null) {
         this.received++;
         if (var2 == null) {
            this.bnaymqpfcawinewhnpd++;
            return null;
         } else if (var2.kind() != bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx.OTHER
            && (!var2.self() || var3)
            && (var2.kind() != bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx.NPC || var4)) {
            bsmtgtulcwfvyfyzmlv.bfxqezogxjgsojjjzvw var5 = var2.key();
            bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr var6 = (bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr)this.bqnyjrlzyqzjgwuywto.remove(var5);
            int var7 = var6 == null ? 1 : (var6.pops() == Integer.MAX_VALUE ? Integer.MAX_VALUE : var6.pops() + 1);
            bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr var8 = new bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr(var2, var7, ++this.besudeemaatrifilgof);
            this.bqnyjrlzyqzjgwuywto.put(var5, var8);
            if (this.bqnyjrlzyqzjgwuywto.size() > this.buxjyvcvmtbnmwuhryb) {
               this.bqnyjrlzyqzjgwuywto.remove(this.bqnyjrlzyqzjgwuywto.keySet().iterator().next());
            }

            return var8;
         } else {
            this.bdftfgdizfkebkagnzs++;
            return null;
         }
      } else {
         return null;
      }
   }

   public bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr bfxqezogxjgsojjjzvw(bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm var1) {
      return (bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr)this.bqnyjrlzyqzjgwuywto.remove(var1.key());
   }

   public void bepofslgqdfuulzddsl() {
      this.bqnyjrlzyqzjgwuywto.values().removeIf(var0 -> var0.subject().self());
   }

   public void bvvjsfohvxmiundfxqx(bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm var1) {
      this.bqnyjrlzyqzjgwuywto.computeIfPresent(var1.key(), (var1x, var2) -> new bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr(var1, var2.pops(), var2.sequence()));
   }

   public int bsxubcxqdnuuobulofm(bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm var1) {
      bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr var2 = (bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr)this.bqnyjrlzyqzjgwuywto.get(var1.key());
      return var2 == null ? 0 : var2.pops();
   }

   public int bupjcdexpmkvgzzrtxp(UUID var1) {
      bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr var2 = (bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr)this.bqnyjrlzyqzjgwuywto
         .get(new bsmtgtulcwfvyfyzmlv.bfxqezogxjgsojjjzvw(var1, 0, bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx.PLAYER));
      return var2 == null ? 0 : var2.pops();
   }

   public List<bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr> entries() {
      return new ArrayList(this.bqnyjrlzyqzjgwuywto.values());
   }

   public bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr bxnbtybjmtjnxazbsdo() {
      bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr var1 = null;

      for (bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr var3 : this.bqnyjrlzyqzjgwuywto.values()) {
         if (var1 == null || var3.sequence() > var1.sequence()) {
            var1 = var3;
         }
      }

      return var1;
   }

   public bsmtgtulcwfvyfyzmlv.bkctflqpmnptkckehdv bdhsktcanssjjnvixpo() {
      return new bsmtgtulcwfvyfyzmlv.bkctflqpmnptkckehdv(this.received, this.bnaymqpfcawinewhnpd, this.bdftfgdizfkebkagnzs, this.bqnyjrlzyqzjgwuywto.size());
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bqnyjrlzyqzjgwuywto.clear();
      this.besudeemaatrifilgof = this.received = this.bnaymqpfcawinewhnpd = this.bdftfgdizfkebkagnzs = 0L;
   }

   public record benumylyzzmtucdkghr(bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm subject, int pops, long sequence) {
   }

   private record bfxqezogxjgsojjjzvw(UUID uuid, int discriminator, bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx kind) {
   }

   public record bkctflqpmnptkckehdv(long received, long unresolved, long excluded, int tracked) {
   }

   public record bsxubcxqdnuuobulofm(UUID uuid, int entityId, String name, bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx kind, boolean self) {
      public bsxubcxqdnuuobulofm(UUID uuid, int entityId, String name, bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx kind, boolean self) {
         if (uuid != null && name != null && kind != null) {
            this.uuid = uuid;
            this.entityId = entityId;
            this.name = name;
            this.kind = kind;
            this.self = self;
         } else {
            throw new IllegalArgumentException("Missing identity");
         }
      }

      private bsmtgtulcwfvyfyzmlv.bfxqezogxjgsojjjzvw key() {
         return new bsmtgtulcwfvyfyzmlv.bfxqezogxjgsojjjzvw(
            this.uuid, this.kind == bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx.PLAYER ? 0 : this.entityId, this.kind
         );
      }
   }

   public static enum bvvjsfohvxmiundfxqx {
      PLAYER,
      NPC,
      OTHER;
   }
}
