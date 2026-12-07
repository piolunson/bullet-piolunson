package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.ui.bxqegnymqbwnrqvpjqo;
import com.bulletclient.client.util.bsmtgtulcwfvyfyzmlv;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_332;

public final class bzmjafghqhyoewxwcdt extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bzmjafghqhyoewxwcdt bpicvucflpraodippvr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw buuyrxecmnewlfpbuqn = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Name Tags", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgjivjpsnibeikkbyle = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Count Self", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbfydiwpzpiuwbkmbam = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Count NPCs", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhjltjjkzziwozzegkr = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Chat Messages", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqocyjazzkhlapuhpef = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Death Message", true), this.bhjltjjkzziwozzegkr::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqalonhzoiouvoiwtag = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Diagnostics", false)
   );
   private final bsmtgtulcwfvyfyzmlv bwbfwjpdzjbljkjxmxl = new bsmtgtulcwfvyfyzmlv(1024);

   public bzmjafghqhyoewxwcdt() {
      super(
         "PopCounter",
         "Confirmed totem pops for players and NPCs",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      bpicvucflpraodippvr = this;
   }

   public static bzmjafghqhyoewxwcdt byjpjojnwwxvkuqvqhp() {
      return bpicvucflpraodippvr;
   }

   public void benumylyzzmtucdkghr(class_1297 var1, int var2) {
      if (this.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.method_18854() && this.bmyjrnedtlniphivkgt()) {
         bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm var3 = var1 == null ? null : this.bdibcdiylgblhqvgqrd(var1);
         bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr var4 = this.bwbfwjpdzjbljkjxmxl
            .bkctflqpmnptkckehdv(var2, var3, this.bgjivjpsnibeikkbyle.bmwcsftxhkayxvxszyk(), this.bbfydiwpzpiuwbkmbam.bmwcsftxhkayxvxszyk());
         if (var4 != null) {
            if (var2 == 3) {
               this.bkctflqpmnptkckehdv(var4);
            } else if (this.bhjltjjkzziwozzegkr.bmwcsftxhkayxvxszyk()) {
               this.bbmcqzmcnkdjquxjuuo(benumylyzzmtucdkghr(var4.subject()) + " §7popped §d×" + var4.pops());
            }
         }
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bbezwcukhraakepzoqs();
      this.bmyjrnedtlniphivkgt();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bwbfwjpdzjbljkjxmxl.batqmzqcbmuzfjtbnmu(null, null);
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bmyjrnedtlniphivkgt()) {
         for (bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr var2 : this.bwbfwjpdzjbljkjxmxl.entries()) {
            class_1309 var3 = this.bkctflqpmnptkckehdv(var2.subject());
            if (var3 != null) {
               bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm var4 = this.bdibcdiylgblhqvgqrd(var3);
               this.bwbfwjpdzjbljkjxmxl.bvvjsfohvxmiundfxqx(var4);
            }
         }
      }
   }

   public int bhchzcpptyvoksmewkr(UUID var1) {
      return this.blnkycjhotsdbmeggss() && this.bmyjrnedtlniphivkgt() ? this.bwbfwjpdzjbljkjxmxl.bupjcdexpmkvgzzrtxp(var1) : 0;
   }

   public int bimobfjadcpavqmkrgb(class_1309 var1) {
      return this.blnkycjhotsdbmeggss() && this.bmyjrnedtlniphivkgt() && this.brdmrfeixepxqautxdi(var1)
         ? this.bwbfwjpdzjbljkjxmxl.bsxubcxqdnuuobulofm(this.bdibcdiylgblhqvgqrd(var1))
         : 0;
   }

   public void brebvnopddiiytweaic() {
      if (this.blnkycjhotsdbmeggss() && this.bmyjrnedtlniphivkgt()) {
         this.bwbfwjpdzjbljkjxmxl.bepofslgqdfuulzddsl();
      }
   }

   public void bbezwcukhraakepzoqs() {
      this.bwbfwjpdzjbljkjxmxl.bupjcdexpmkvgzzrtxp();
   }

   public boolean bwkuqlxrhasilazeeka() {
      return this.blnkycjhotsdbmeggss() && this.buuyrxecmnewlfpbuqn.bmwcsftxhkayxvxszyk();
   }

   public void bfxqezogxjgsojjjzvw(class_332 var1) {
      bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv(this, var1);
   }

   public List<bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr> entries() {
      return this.bmyjrnedtlniphivkgt() ? this.bwbfwjpdzjbljkjxmxl.entries() : List.of();
   }

   public class_1309 bkctflqpmnptkckehdv(bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm var1) {
      if (this.bxlmatrogqhhngijwkl.field_1687 == null) {
         return null;
      } else {
         class_1297 var2 = this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.entityId());
         if (var2 instanceof class_1309 var3 && var1.uuid().equals(var2.method_5667()) && var1.kind() == this.bdibcdiylgblhqvgqrd(var2).kind()) {
            return var3;
         } else {
            if (var1.kind() == bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx.PLAYER) {
               for (class_1657 var4 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
                  if (var1.uuid().equals(var4.method_5667())) {
                     return var4;
                  }
               }
            }

            return null;
         }
      }
   }

   public boolean brdmrfeixepxqautxdi(class_1309 var1) {
      return (var1 != this.bxlmatrogqhhngijwkl.field_1724 || this.bgjivjpsnibeikkbyle.bmwcsftxhkayxvxszyk())
         && (var1 instanceof class_1657 || this.bbfydiwpzpiuwbkmbam.bmwcsftxhkayxvxszyk() && var1 instanceof class_11890);
   }

   private boolean bmyjrnedtlniphivkgt() {
      return this.bxlmatrogqhhngijwkl.field_1724 == null
         ? this.bwbfwjpdzjbljkjxmxl.batqmzqcbmuzfjtbnmu(null, null)
         : this.bwbfwjpdzjbljkjxmxl.batqmzqcbmuzfjtbnmu(this.bxlmatrogqhhngijwkl.method_1562(), this.bxlmatrogqhhngijwkl.field_1687);
   }

   private bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm bdibcdiylgblhqvgqrd(class_1297 var1) {
      bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx var2 = var1 instanceof class_1657
         ? bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx.PLAYER
         : (var1 instanceof class_11890 ? bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx.NPC : bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx.OTHER);
      return new bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm(
         var1.method_5667(), var1.method_5628(), var1.method_5477().getString(), var2, var1 == this.bxlmatrogqhhngijwkl.field_1724
      );
   }

   private static String benumylyzzmtucdkghr(bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm var0) {
      return var0.self() ? "§fYou" : "§f" + var0.name();
   }

   private void bkctflqpmnptkckehdv(bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr var1) {
      if (this.bhjltjjkzziwozzegkr.bmwcsftxhkayxvxszyk() && this.bqocyjazzkhlapuhpef.bmwcsftxhkayxvxszyk()) {
         this.bbmcqzmcnkdjquxjuuo(benumylyzzmtucdkghr(var1.subject()) + " §7died after §d" + var1.pops() + " §7pop" + (var1.pops() == 1 ? "" : "s"));
      }
   }

   private void bbmcqzmcnkdjquxjuuo(String var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1705.method_1743().method_1812(class_2561.method_43470("§d[PopCounter] " + var1));
      }
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      if (!this.bmyjrnedtlniphivkgt()) {
         return "0 pops";
      } else if (this.bqalonhzoiouvoiwtag.bmwcsftxhkayxvxszyk()) {
         bsmtgtulcwfvyfyzmlv.bkctflqpmnptkckehdv var2 = this.bwbfwjpdzjbljkjxmxl.bdhsktcanssjjnvixpo();
         return "Events " + var2.received() + " | unresolved " + var2.unresolved() + " | excluded " + var2.excluded();
      } else {
         bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr var1 = this.bwbfwjpdzjbljkjxmxl.bxnbtybjmtjnxazbsdo();
         return var1 == null ? "0 pops" : var1.subject().name() + " ×" + var1.pops();
      }
   }
}
