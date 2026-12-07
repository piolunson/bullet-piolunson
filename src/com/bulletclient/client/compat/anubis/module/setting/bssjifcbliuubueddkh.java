package com.bulletclient.client.compat.anubis.module.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public abstract class bssjifcbliuubueddkh {
   private static final Logger bjfwypwpklrsxhrzgxu = LoggerFactory.getLogger("Anubis");
   private final String beyxiaghlbiardbzvub;
   private String id;
   private boolean bpfkwcedarhflfxgbbh;
   private long revision;
   private final List<Runnable> bbjiivrudxkkxwwmzoh = new ArrayList(1);
   private BooleanSupplier brmopxyszpjlezihuuo;
   private boolean bobiqjdjuqycwdptzly;
   private boolean boagkhfpiylddyfzqkm;
   private JsonElement bsezmkkzdomyqlpmnan;
   private long bspuyrpqytxlkgdltjp = -1L;
   private boolean boeaecxdvywmptqbbun = true;

   protected bssjifcbliuubueddkh(String var1) {
      this.beyxiaghlbiardbzvub = var1;
      this.id = com.bulletclient.client.compat.anubis.module.bgwhwihbukxgcmfkmlw.bowcxqfcmiqxuqqpbbc(var1);
   }

   public final String bbqzlhkrjgxbleusvui() {
      return this.id;
   }

   public final long bsuarjermwysahufyfd() {
      return this.revision;
   }

   public final void bcegkuhgrmydzajylsm(String var1) {
      if (this.bpfkwcedarhflfxgbbh) {
         throw new IllegalStateException("Setting id already bound");
      } else {
         this.id = com.bulletclient.client.compat.anubis.module.bgwhwihbukxgcmfkmlw.btaomodwytqnozbssan(var1);
         this.bpfkwcedarhflfxgbbh = true;
      }
   }

   public final String bjzqsejjujtkgvjsxha() {
      return this.beyxiaghlbiardbzvub;
   }

   public final bssjifcbliuubueddkh bqvfnbleutdmpguxhqn(Runnable var1) {
      this.bbjiivrudxkkxwwmzoh.add(var1);
      return this;
   }

   public final void balanpoilkqqzfqcwkg() {
      this.revision++;

      for (int var1 = 0; var1 < this.bbjiivrudxkkxwwmzoh.size(); var1++) {
         Runnable var2 = (Runnable)this.bbjiivrudxkkxwwmzoh.get(var1);

         try {
            if (var2 == com.bulletclient.client.compat.anubis.module.bsxubcxqdnuuobulofm.bgkpnddqulluguzvmfg) {
               com.bulletclient.client.compat.anubis.module.bsxubcxqdnuuobulofm.bucoluonrhhcgfjnzzy();
            } else {
               var2.run();
            }
         } catch (Throwable var4) {
            bjfwypwpklrsxhrzgxu.error("Setting change listener failed for '{}'", this.beyxiaghlbiardbzvub, var4);
         }
      }
   }

   public final bssjifcbliuubueddkh bkctflqpmnptkckehdv(BooleanSupplier var1) {
      this.brmopxyszpjlezihuuo = var1;
      return this;
   }

   public final boolean bbhaafvaaqrleyetyrg() {
      return this.brmopxyszpjlezihuuo == null || this.brmopxyszpjlezihuuo.getAsBoolean();
   }

   public final bssjifcbliuubueddkh bxjhfenqzeprzohqnlr() {
      this.bobiqjdjuqycwdptzly = true;
      return this;
   }

   public final boolean byqbuwazhmkfvahakzg() {
      return this.bobiqjdjuqycwdptzly;
   }

   public final bssjifcbliuubueddkh bnzpilorxuyhpycqmrk() {
      this.boagkhfpiylddyfzqkm = true;
      this.bobiqjdjuqycwdptzly = true;
      return this;
   }

   public final boolean bimjbuciowzntxemaum() {
      return this.boagkhfpiylddyfzqkm;
   }

   public final boolean bsnlfwozbpxcxqkwyuu() {
      return false;
   }

   public final void btlkvmwzbwvofsdamlm() {
      if (this.bsezmkkzdomyqlpmnan == null) {
         this.bsezmkkzdomyqlpmnan = this.bzolbsywmzgaajpixvz();
      }
   }

   public final void bsxubcxqdnuuobulofm(JsonElement var1) {
      this.brtrqdjaojhkiehriqq(var1);
      this.bsezmkkzdomyqlpmnan = this.bzolbsywmzgaajpixvz();
      this.bspuyrpqytxlkgdltjp = -1L;
   }

   public final boolean bohqxmhvlhlnfocyfpo() {
      if (this.bsezmkkzdomyqlpmnan == null) {
         return true;
      } else {
         if (this.bspuyrpqytxlkgdltjp != this.revision) {
            this.boeaecxdvywmptqbbun = this.bsezmkkzdomyqlpmnan.equals(this.bzolbsywmzgaajpixvz());
            this.bspuyrpqytxlkgdltjp = this.revision;
         }

         return this.boeaecxdvywmptqbbun;
      }
   }

   public final boolean bgwhwihbukxgcmfkmlw(JsonElement var1) {
      return this.bsezmkkzdomyqlpmnan != null && bkctflqpmnptkckehdv(this.bsezmkkzdomyqlpmnan, var1);
   }

   public static boolean bkctflqpmnptkckehdv(JsonElement var0, JsonElement var1) {
      if (var0 == null || var1 == null) {
         return var0 == var1;
      } else if (var0.isJsonPrimitive() && var1.isJsonPrimitive()) {
         JsonPrimitive var8 = var0.getAsJsonPrimitive();
         JsonPrimitive var10 = var1.getAsJsonPrimitive();
         if (var8.isNumber() && var10.isNumber()) {
            try {
               return var8.getAsBigDecimal().compareTo(var10.getAsBigDecimal()) == 0;
            } catch (NumberFormatException var6) {
               return false;
            }
         } else {
            return var8.equals(var10);
         }
      } else if (var0.isJsonArray() && var1.isJsonArray()) {
         JsonArray var7 = var0.getAsJsonArray();
         JsonArray var9 = var1.getAsJsonArray();
         if (var7.size() != var9.size()) {
            return false;
         } else {
            for (int var11 = 0; var11 < var7.size(); var11++) {
               if (!bkctflqpmnptkckehdv(var7.get(var11), var9.get(var11))) {
                  return false;
               }
            }

            return true;
         }
      } else if (var0.isJsonObject() && var1.isJsonObject()) {
         JsonObject var2 = var0.getAsJsonObject();
         JsonObject var3 = var1.getAsJsonObject();
         if (!var2.keySet().equals(var3.keySet())) {
            return false;
         } else {
            for (String var5 : var2.keySet()) {
               if (!bkctflqpmnptkckehdv(var2.get(var5), var3.get(var5))) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return var0.equals(var1);
      }
   }

   public final void banxurrmxrbopijymph() {
      if (!this.bohqxmhvlhlnfocyfpo()) {
         this.brtrqdjaojhkiehriqq(this.bsezmkkzdomyqlpmnan);
      }
   }

   public JsonElement bfxqezogxjgsojjjzvw(JsonElement var1) {
      return var1;
   }

   protected final JsonElement bnmlgijgupuufsboknr() {
      return this.bsezmkkzdomyqlpmnan;
   }

   public abstract JsonElement bzolbsywmzgaajpixvz();

   public final void brtrqdjaojhkiehriqq(JsonElement var1) {
      this.bkctflqpmnptkckehdv(var1);
      this.balanpoilkqqzfqcwkg();
   }

   protected abstract void bkctflqpmnptkckehdv(JsonElement var1);
}
