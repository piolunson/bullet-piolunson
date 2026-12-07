package com.bulletclient.client.compat.anubis.module.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

@Environment(EnvType.CLIENT)
public final class bfxqezogxjgsojjjzvw extends bssjifcbliuubueddkh {
   static final String beaceonhclwilzqadjh = "changes";
   private static final String bohrrxodadhqnyicseu = "minecraft:";
   private List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> entries;
   private Supplier<List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv>> bdeeowxfcuhbqhxkxul;
   private final Supplier<List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv>> bxkezxdhmutukskxzjk;
   private final float[] bttkfmbprmehercogbq;
   private final float[] bvcrrcdhiynpxihgloc;
   private final boolean bvmgoflntfwugggqdzq;
   private final List<String> bwbidrmijrmenundzgy;
   private final Map<String, bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> bkyddxdkceiksutrvio = new HashMap();
   private final ArrayList<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> bhejstdhmcqkaasdxrr = new ArrayList();
   private final ReferenceOpenHashSet<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> bwmsvfwryczaqksmlcv = new ReferenceOpenHashSet();
   private final List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> bfhffzjvcsvzflnafqy = Collections.unmodifiableList(this.bhejstdhmcqkaasdxrr);
   private long bvakszlpnphvgrqhyel = -1L;
   private Map<String, Integer> bunyykkxdfoauedsxfd;
   private Map<String, Integer> bthuanpeepvvqvnacfa;
   private Reference2IntOpenHashMap<class_2248> bjkaunzrllwjtgiwerh;
   private Reference2IntOpenHashMap<class_2248> bmiryougixkeffkptzj;
   private long bbxilequnpgufkjwlvr = -1L;
   private long bkxokeqfhhuxzpimswu = 0L;
   private static final String bkwmerqirijgrmxzqen = "_wall_banner";

   public bfxqezogxjgsojjjzvw(String var1, List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> var2, float[] var3) {
      super(var1);
      this.entries = new ArrayList(var2);
      List var4 = var2.stream().map(bfxqezogxjgsojjjzvw::brtrqdjaojhkiehriqq).toList();
      this.bxkezxdhmutukskxzjk = () -> var4;
      this.bttkfmbprmehercogbq = var3;
      this.bvcrrcdhiynpxihgloc = bvvjsfohvxmiundfxqx(var3);
      this.bvmgoflntfwugggqdzq = false;
      this.bwbidrmijrmenundzgy = List.of();
      this.bsbkrnouqymfxuvyujk();
      this.bqvfnbleutdmpguxhqn(this::bldjdlxieogqyxwrpra);
   }

   public bfxqezogxjgsojjjzvw(String var1, Supplier<List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv>> var2, float[] var3) {
      this(var1, var2, var3, false, List.of());
   }

   private bfxqezogxjgsojjjzvw(String var1, Supplier<List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv>> var2, float[] var3, boolean var4, List<String> var5) {
      super(var1);
      this.bdeeowxfcuhbqhxkxul = var2;
      this.bxkezxdhmutukskxzjk = var2;
      this.bttkfmbprmehercogbq = var3;
      this.bvcrrcdhiynpxihgloc = bvvjsfohvxmiundfxqx(var3);
      this.bvmgoflntfwugggqdzq = var4;
      this.bwbidrmijrmenundzgy = var5;
      this.bqvfnbleutdmpguxhqn(this::bldjdlxieogqyxwrpra);
   }

   public boolean bzwvwvvyszofqthnihh() {
      return this.bvmgoflntfwugggqdzq;
   }

   private List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> blxcrugrrztbyaqkyqh() {
      if (this.entries == null) {
         this.entries = new ArrayList((Collection)this.bdeeowxfcuhbqhxkxul.get());
         this.bdeeowxfcuhbqhxkxul = null;
         this.bsbkrnouqymfxuvyujk();
      }

      return this.entries;
   }

   private void bsbkrnouqymfxuvyujk() {
      for (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var2 : this.entries) {
         this.bkyddxdkceiksutrvio.putIfAbsent(var2.id(), var2);
      }

      for (String var6 : this.bwbidrmijrmenundzgy) {
         bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var3 = (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv)this.bkyddxdkceiksutrvio.get(var6);
         if (var3 != null && var3.enabled().bmwcsftxhkayxvxszyk()) {
            this.bvvjsfohvxmiundfxqx(var3);
         }
      }

      for (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var7 : this.entries) {
         if (var7.enabled().bmwcsftxhkayxvxszyk()) {
            this.bvvjsfohvxmiundfxqx(var7);
         }
      }

      this.bvakszlpnphvgrqhyel = this.bkxokeqfhhuxzpimswu;
   }

   public List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> entries() {
      return Collections.unmodifiableList(this.blxcrugrrztbyaqkyqh());
   }

   public bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv bqxsflxqfxassmhtdkz(String var1) {
      this.blxcrugrrztbyaqkyqh();
      return (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv)this.bkyddxdkceiksutrvio.get(var1);
   }

   public float[] bxlyeezbsydcuukqdck() {
      return this.bttkfmbprmehercogbq;
   }

   public void bagcqakzyzyuhkdqlkv() {
      this.blxcrugrrztbyaqkyqh();

      for (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var2 : (List)this.bxkezxdhmutukskxzjk.get()) {
         bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var3 = (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv)this.bkyddxdkceiksutrvio.get(var2.id());
         if (var3 != null) {
            System.arraycopy(var2.color(), 0, var3.color(), 0, 4);
            var3.tracerEnabled().bdyoawrbljahdmcyqqi(var2.tracerEnabled().bmwcsftxhkayxvxszyk());
            System.arraycopy(var2.tracerColor(), 0, var3.tracerColor(), 0, 4);
         }
      }

      System.arraycopy(this.bvcrrcdhiynpxihgloc, 0, this.bttkfmbprmehercogbq, 0, 4);
      this.balanpoilkqqzfqcwkg();
   }

   public List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> bafluthstrmsbqamxgj() {
      List var1 = this.blxcrugrrztbyaqkyqh();
      if (this.bvakszlpnphvgrqhyel != this.bkxokeqfhhuxzpimswu) {
         for (int var2 = this.bhejstdhmcqkaasdxrr.size() - 1; var2 >= 0; var2--) {
            bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var3 = (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv)this.bhejstdhmcqkaasdxrr.get(var2);
            if (!var3.enabled().bmwcsftxhkayxvxszyk()) {
               this.bhejstdhmcqkaasdxrr.remove(var2);
               this.bwmsvfwryczaqksmlcv.remove(var3);
            }
         }

         for (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var5 : var1) {
            if (var5.enabled().bmwcsftxhkayxvxszyk()) {
               this.bvvjsfohvxmiundfxqx(var5);
            }
         }

         this.bvakszlpnphvgrqhyel = this.bkxokeqfhhuxzpimswu;
      }

      return this.bfhffzjvcsvzflnafqy;
   }

   public boolean benumylyzzmtucdkghr(bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var1) {
      this.bafluthstrmsbqamxgj();
      if (!this.bvvjsfohvxmiundfxqx(var1)) {
         return false;
      } else {
         var1.enabled().bdyoawrbljahdmcyqqi(true);
         this.balanpoilkqqzfqcwkg();
         return true;
      }
   }

   public boolean bfxqezogxjgsojjjzvw(bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var1) {
      this.bafluthstrmsbqamxgj();
      if (!this.bwmsvfwryczaqksmlcv.remove(var1)) {
         return false;
      } else {
         for (int var2 = 0; var2 < this.bhejstdhmcqkaasdxrr.size(); var2++) {
            if (this.bhejstdhmcqkaasdxrr.get(var2) == var1) {
               this.bhejstdhmcqkaasdxrr.remove(var2);
               break;
            }
         }

         var1.enabled().bdyoawrbljahdmcyqqi(false);
         this.balanpoilkqqzfqcwkg();
         return true;
      }
   }

   public int bkctflqpmnptkckehdv(Iterable<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> var1) {
      this.bafluthstrmsbqamxgj();
      int var2 = 0;

      for (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var4 : var1) {
         if (this.bvvjsfohvxmiundfxqx(var4)) {
            var4.enabled().bdyoawrbljahdmcyqqi(true);
            var2++;
         }
      }

      if (var2 > 0) {
         this.balanpoilkqqzfqcwkg();
      }

      return var2;
   }

   public int bisctjrvekexcwnromw() {
      this.bafluthstrmsbqamxgj();
      int var1 = this.bhejstdhmcqkaasdxrr.size();
      if (var1 == 0) {
         return 0;
      } else {
         for (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var3 : this.bhejstdhmcqkaasdxrr) {
            var3.enabled().bdyoawrbljahdmcyqqi(false);
         }

         this.bhejstdhmcqkaasdxrr.clear();
         this.bwmsvfwryczaqksmlcv.clear();
         this.balanpoilkqqzfqcwkg();
         return var1;
      }
   }

   private boolean bvvjsfohvxmiundfxqx(bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var1) {
      if (!this.bwmsvfwryczaqksmlcv.add(var1)) {
         return false;
      } else {
         this.bhejstdhmcqkaasdxrr.add(var1);
         return true;
      }
   }

   public void bldjdlxieogqyxwrpra() {
      this.bkxokeqfhhuxzpimswu++;
   }

   private Map<String, Integer> bucehmglgsczgfdltwa() {
      if (this.bunyykkxdfoauedsxfd == null || this.bbxilequnpgufkjwlvr != this.bkxokeqfhhuxzpimswu) {
         this.bdzydcreyvkkdbsjpnj();
      }

      return this.bunyykkxdfoauedsxfd;
   }

   private void bdzydcreyvkkdbsjpnj() {
      HashMap var1 = new HashMap();
      HashMap var2 = new HashMap();
      Reference2IntOpenHashMap var3 = new Reference2IntOpenHashMap();
      Reference2IntOpenHashMap var4 = new Reference2IntOpenHashMap();

      for (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var6 : this.blxcrugrrztbyaqkyqh()) {
         if (var6.enabled().bmwcsftxhkayxvxszyk()) {
            bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var7 = this.bsxubcxqdnuuobulofm(var6);
            int var8 = bsxubcxqdnuuobulofm(var7.color());
            var1.put(var6.id(), var8);
            class_2248 var9 = bxanmmhnpahbrczmxmt(var6.id());
            if (var9 != null) {
               var3.put(var9, var8);
            }

            if (var7.tracerEnabled().bmwcsftxhkayxvxszyk()) {
               int var10 = bsxubcxqdnuuobulofm(var7.tracerColor());
               var2.put(var6.id(), var10);
               if (var9 != null) {
                  var4.put(var9, var10);
               }
            }
         }
      }

      this.bunyykkxdfoauedsxfd = var1;
      this.bthuanpeepvvqvnacfa = var2;
      this.bjkaunzrllwjtgiwerh = var3;
      this.bmiryougixkeffkptzj = var4;
      this.bbxilequnpgufkjwlvr = this.bkxokeqfhhuxzpimswu;
   }

   private bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv bsxubcxqdnuuobulofm(bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var1) {
      String var2 = var1.id();
      if (!var2.endsWith("_wall_banner")) {
         return var1;
      } else {
         bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var3 = (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv)this.bkyddxdkceiksutrvio
            .get(var2.substring(0, var2.length() - "_wall_banner".length()) + "_banner");
         return var3 != null && var3.enabled().bmwcsftxhkayxvxszyk() ? var3 : var1;
      }
   }

   private static class_2248 bxanmmhnpahbrczmxmt(String var0) {
      class_2960 var1 = class_2960.method_12829(var0);
      return var1 == null ? null : (class_2248)class_7923.field_41175.method_17966(var1).orElse(null);
   }

   private Map<String, Integer> bljlricbmdzbpkbielw() {
      if (this.bthuanpeepvvqvnacfa == null || this.bbxilequnpgufkjwlvr != this.bkxokeqfhhuxzpimswu) {
         this.bdzydcreyvkkdbsjpnj();
      }

      return this.bthuanpeepvvqvnacfa;
   }

   private Reference2IntOpenHashMap<class_2248> bfvzjjfkgryvnulvsqe() {
      if (this.bjkaunzrllwjtgiwerh == null || this.bbxilequnpgufkjwlvr != this.bkxokeqfhhuxzpimswu) {
         this.bdzydcreyvkkdbsjpnj();
      }

      return this.bjkaunzrllwjtgiwerh;
   }

   private Reference2IntOpenHashMap<class_2248> bxwlybysczeylusiyzo() {
      if (this.bmiryougixkeffkptzj == null || this.bbxilequnpgufkjwlvr != this.bkxokeqfhhuxzpimswu) {
         this.bdzydcreyvkkdbsjpnj();
      }

      return this.bmiryougixkeffkptzj;
   }

   public boolean bfxqezogxjgsojjjzvw(class_2248 var1) {
      return this.bfvzjjfkgryvnulvsqe().containsKey(var1);
   }

   public Set<class_2248> buphptjzjlldxmodtra() {
      return Collections.unmodifiableSet(this.bfvzjjfkgryvnulvsqe().keySet());
   }

   public int bvvjsfohvxmiundfxqx(class_2248 var1) {
      Reference2IntOpenHashMap var2 = this.bfvzjjfkgryvnulvsqe();
      return var2.containsKey(var1) ? var2.getInt(var1) : bsxubcxqdnuuobulofm(this.bttkfmbprmehercogbq);
   }

   public boolean blmdkfjrigjwuxylszp() {
      return !this.bucehmglgsczgfdltwa().isEmpty();
   }

   public Set<String> bmyfemfxfasanleibfs() {
      return this.bucehmglgsczgfdltwa().keySet();
   }

   public int bsxubcxqdnuuobulofm(class_2248 var1) {
      Reference2IntOpenHashMap var2 = this.bxwlybysczeylusiyzo();
      return var2.containsKey(var1) ? var2.getInt(var1) : 0;
   }

   public boolean blcsokaikwksabgyjem() {
      return !this.bljlricbmdzbpkbielw().isEmpty();
   }

   @Override
   public JsonElement bzolbsywmzgaajpixvz() {
      JsonObject var1 = new JsonObject();
      var1.add("defaultColor", bfxqezogxjgsojjjzvw(this.bttkfmbprmehercogbq));
      JsonArray var2 = new JsonArray();

      for (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var4 : this.bafluthstrmsbqamxgj()) {
         var2.add(bgwhwihbukxgcmfkmlw(var4));
      }

      for (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var6 : this.blxcrugrrztbyaqkyqh()) {
         if (!this.bwmsvfwryczaqksmlcv.contains(var6)) {
            var2.add(bgwhwihbukxgcmfkmlw(var6));
         }
      }

      var1.add("blocks", var2);
      return var1;
   }

   private static JsonObject bgwhwihbukxgcmfkmlw(bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("id", var0.id());
      var1.addProperty("enabled", var0.enabled().bmwcsftxhkayxvxszyk());
      var1.add("color", bfxqezogxjgsojjjzvw(var0.color()));
      var1.addProperty("tracerEnabled", var0.tracerEnabled().bmwcsftxhkayxvxszyk());
      var1.add("tracerColor", bfxqezogxjgsojjjzvw(var0.tracerColor()));
      return var1;
   }

   private static JsonArray bfxqezogxjgsojjjzvw(float[] var0) {
      JsonArray var1 = new JsonArray();

      for (float var5 : var0) {
         var1.add(bqvfnbleutdmpguxhqn(var5));
      }

      return var1;
   }

   @Override
   public JsonElement bfxqezogxjgsojjjzvw(JsonElement var1) {
      JsonElement var2 = this.bnmlgijgupuufsboknr();
      if (var1 != null && var1.isJsonObject() && var2 != null && var2.isJsonObject()) {
         JsonObject var3 = var1.getAsJsonObject();
         JsonObject var4 = var2.getAsJsonObject();
         if (!var3.has("changes") && var3.has("blocks") && var4.has("blocks")) {
            try {
               HashMap var5 = new HashMap();

               for (JsonElement var7 : var4.getAsJsonArray("blocks")) {
                  JsonObject var8 = var7.getAsJsonObject();
                  var5.put(var8.get("id").getAsString(), bvvjsfohvxmiundfxqx(var8));
               }

               JsonObject var16 = new JsonObject();

               for (JsonElement var19 : var3.getAsJsonArray("blocks")) {
                  if (var19.isJsonObject() && var19.getAsJsonObject().has("id")) {
                     JsonObject var9 = var19.getAsJsonObject();
                     String var10 = var9.get("id").getAsString();
                     String[] var11 = bvvjsfohvxmiundfxqx(var9);
                     String[] var12 = (String[])var5.get(var10);
                     if (var12 == null || !Arrays.equals(var11, var12)) {
                        boolean var13 = var12 == null || !var11[2].equals(var12[2]) || !var11[3].equals(var12[3]);
                        StringBuilder var14 = new StringBuilder(var11[0]);
                        if (var13 || !var11[1].equals(var12[1])) {
                           var14.append(' ').append(var11[1]);
                        }

                        if (var13) {
                           var14.append(' ').append(var11[2]).append(' ').append(var11[3]);
                        }

                        var16.addProperty(bwhkeubfxxvlrrnioru(var10), var14.toString());
                     }
                  }
               }

               JsonObject var18 = new JsonObject();
               String var20 = bvvjsfohvxmiundfxqx(var3.get("defaultColor"));
               if (var20 != null && !var20.equals(bvvjsfohvxmiundfxqx(var4.get("defaultColor")))) {
                  var18.addProperty("defaultColor", var20);
               }

               var18.add("changes", var16);
               return var18;
            } catch (RuntimeException var15) {
               return var1;
            }
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   @Override
   protected void bkctflqpmnptkckehdv(JsonElement var1) {
      if (var1 != null && var1.isJsonObject()) {
         try {
            JsonObject var2 = var1.getAsJsonObject();
            if (var2.has("changes") && var2.get("changes").isJsonObject()) {
               this.bfxqezogxjgsojjjzvw(var2);
            } else {
               this.benumylyzzmtucdkghr(var2);
            }
         } catch (Exception var3) {
         }
      }
   }

   private void benumylyzzmtucdkghr(JsonObject var1) {
      if (var1.has("defaultColor")) {
         bkctflqpmnptkckehdv(var1.getAsJsonArray("defaultColor"), this.bttkfmbprmehercogbq);
      }

      if (var1.has("blocks")) {
         JsonArray var2 = var1.getAsJsonArray("blocks");
         ArrayList var3 = new ArrayList(this.bafluthstrmsbqamxgj());
         this.bhejstdhmcqkaasdxrr.clear();
         this.bwmsvfwryczaqksmlcv.clear();

         for (JsonElement var5 : var2) {
            bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var6;
            JsonObject var7;
            if (var5.isJsonObject()
               && (var7 = var5.getAsJsonObject()).has("id")
               && (var6 = (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv)this.bkyddxdkceiksutrvio.get(var7.get("id").getAsString())) != null) {
               if (var7.has("enabled")) {
                  var6.enabled().bdyoawrbljahdmcyqqi(var7.get("enabled").getAsBoolean());
               }

               if (var7.has("color")) {
                  bkctflqpmnptkckehdv(var7.getAsJsonArray("color"), var6.color());
               }

               if (var7.has("tracerEnabled")) {
                  var6.tracerEnabled().bdyoawrbljahdmcyqqi(var7.get("tracerEnabled").getAsBoolean());
               }

               if (var7.has("tracerColor")) {
                  bkctflqpmnptkckehdv(var7.getAsJsonArray("tracerColor"), var6.tracerColor());
               }

               if (var6.enabled().bmwcsftxhkayxvxszyk()) {
                  this.bvvjsfohvxmiundfxqx(var6);
               }
            }
         }

         for (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var9 : var3) {
            if (var9.enabled().bmwcsftxhkayxvxszyk()) {
               this.bvvjsfohvxmiundfxqx(var9);
            }
         }
      }
   }

   private void bfxqezogxjgsojjjzvw(JsonObject var1) {
      this.blxcrugrrztbyaqkyqh();
      JsonElement var2 = this.bnmlgijgupuufsboknr();
      if (var2 != null && var2.isJsonObject()) {
         this.benumylyzzmtucdkghr(var2.getAsJsonObject());
      }

      if (var1.has("defaultColor")) {
         bkctflqpmnptkckehdv(var1.get("defaultColor").getAsString(), this.bttkfmbprmehercogbq);
      }

      for (Entry var4 : var1.getAsJsonObject("changes").entrySet()) {
         bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var7 = (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv)this.bkyddxdkceiksutrvio
            .get(bghnyqmsipbfbcztnyh((String)var4.getKey()));
         if (var7 != null && ((JsonElement)var4.getValue()).isJsonPrimitive()) {
            String[] var8 = ((JsonElement)var4.getValue()).getAsString().split(" ");

            float[] var5;
            float[] var6;
            try {
               var6 = var8.length >= 2 ? bppcmjrmxvophcgjrur(var8[1]) : null;
               var5 = var8.length >= 4 ? bppcmjrmxvophcgjrur(var8[3]) : null;
            } catch (NumberFormatException var10) {
               continue;
            }

            var7.enabled().bdyoawrbljahdmcyqqi("1".equals(var8[0]));
            if (var6 != null) {
               System.arraycopy(var6, 0, var7.color(), 0, 4);
            }

            if (var5 != null) {
               var7.tracerEnabled().bdyoawrbljahdmcyqqi("1".equals(var8[2]));
               System.arraycopy(var5, 0, var7.tracerColor(), 0, 4);
            }

            if (var7.enabled().bmwcsftxhkayxvxszyk()) {
               this.bvvjsfohvxmiundfxqx(var7);
            }
         }
      }
   }

   private static String[] bvvjsfohvxmiundfxqx(JsonObject var0) {
      return new String[]{
         bkctflqpmnptkckehdv(var0, "enabled"),
         String.valueOf(bvvjsfohvxmiundfxqx(var0.get("color"))),
         bkctflqpmnptkckehdv(var0, "tracerEnabled"),
         String.valueOf(bvvjsfohvxmiundfxqx(var0.get("tracerColor")))
      };
   }

   private static String bkctflqpmnptkckehdv(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).getAsBoolean() ? "1" : "0";
   }

   static String bvvjsfohvxmiundfxqx(JsonElement var0) {
      if (var0 != null && var0.isJsonArray()) {
         float[] var1 = new float[]{1.0F, 1.0F, 1.0F, 1.0F};
         bkctflqpmnptkckehdv(var0.getAsJsonArray(), var1);
         return bsxubcxqdnuuobulofm.biwzzcptwarlwsbpttu(bsxubcxqdnuuobulofm(var1));
      } else {
         return null;
      }
   }

   static void bkctflqpmnptkckehdv(String var0, float[] var1) {
      System.arraycopy(bppcmjrmxvophcgjrur(var0), 0, var1, 0, 4);
   }

   static float[] bppcmjrmxvophcgjrur(String var0) {
      int var1 = (int)Long.parseLong(var0, 16);
      return new float[]{(var1 >> 16 & 0xFF) / 255.0F, (var1 >> 8 & 0xFF) / 255.0F, (var1 & 0xFF) / 255.0F, (var1 >>> 24) / 255.0F};
   }

   static String bwhkeubfxxvlrrnioru(String var0) {
      return var0.startsWith("minecraft:") ? var0.substring("minecraft:".length()) : var0;
   }

   static String bghnyqmsipbfbcztnyh(String var0) {
      return var0.indexOf(58) < 0 ? "minecraft:" + var0 : var0;
   }

   private static void bkctflqpmnptkckehdv(JsonArray var0, float[] var1) {
      for (int var2 = 0; var2 < Math.min(4, var0.size()); var2++) {
         var1[var2] = bqvfnbleutdmpguxhqn(var0.get(var2).getAsFloat());
      }
   }

   public static bfxqezogxjgsojjjzvw blujcramrsfcuobipfa() {
      return new bfxqezogxjgsojjjzvw(
         "Block Colors",
         (Supplier<List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv>>)(() -> bkctflqpmnptkckehdv((Predicate<String>)(var0 -> false))),
         bqhcxaslpblamfqumtx()
      );
   }

   public static bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(String var0, List<String> var1) {
      Set var2 = Set.copyOf(var1);
      return new bfxqezogxjgsojjjzvw(var0, () -> bkctflqpmnptkckehdv(var2::contains), bqhcxaslpblamfqumtx(), true, List.copyOf(var1));
   }

   private static List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> bkctflqpmnptkckehdv(Predicate<String> var0) {
      ArrayList var1 = new ArrayList();

      for (class_2248 var3 : class_7923.field_41175) {
         class_2960 var4;
         if (!var3.method_9564().method_26215() && (var4 = class_7923.field_41175.method_10221(var3)) != null) {
            String var5 = var4.toString();
            var1.add(bkctflqpmnptkckehdv(var5, bibtpzeosqcslbgzcnv(var4.method_12832()), "Blocks", var0.test(var5), 1.0F, 1.0F, 1.0F, 1.0F));
         }
      }

      return var1;
   }

   public static bfxqezogxjgsojjjzvw bybgkqyjmjokooclfrn() {
      return new bfxqezogxjgsojjjzvw("Block Colors", bfxqezogxjgsojjjzvw::btdchorvxtjshyevxqm, bqhcxaslpblamfqumtx());
   }

   private static List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> btdchorvxtjshyevxqm() {
      ArrayList var0 = new ArrayList();

      for (class_2248 var2 : class_7923.field_41175) {
         class_2960 var3;
         if (!var2.method_9564().method_26215() && (var3 = class_7923.field_41175.method_10221(var2)) != null) {
            String var4 = var3.method_12832();
            int var5 = baujssbvnzajnkdgfwt(var4);
            boolean var6 = var5 != -1 || bdibcdiylgblhqvgqrd(var4);
            var0.add(bkctflqpmnptkckehdv(var3.toString(), bibtpzeosqcslbgzcnv(var4), "Blocks", var6, var5 == -1 ? 16777215 : var5, true));
         }
      }

      return var0;
   }

   private static int baujssbvnzajnkdgfwt(String var0) {
      if (var0.endsWith("copper_chest")) {
         return 10246912;
      } else if (var0.endsWith("shulker_box")) {
         return 8781982;
      } else {
         return switch (var0) {
            case "chest" -> 10246912;
            case "trapped_chest" -> 13775410;
            case "ender_chest" -> 7667967;
            case "barrel" -> 6572850;
            case "hopper" -> 5263440;
            case "dispenser", "dropper" -> 7887420;
            case "brewing_stand" -> 7874760;
            case "furnace", "blast_furnace", "smoker" -> 6579300;
            case "spawner" -> 9076390;
            case "enchanting_table" -> 13107200;
            case "crafter" -> 3978400;
            case "moving_piston", "piston", "sticky_piston", "piston_head" -> 65280;
            case "lectern" -> 13806160;
            case "jukebox" -> 2017380;
            case "decorated_pot" -> 11822120;
            case "beehive", "bee_nest" -> 15779840;
            case "beacon" -> 61660;
            case "conduit" -> 46320;
            case "comparator" -> 13120050;
            default -> -1;
         };
      }
   }

   private static boolean bdibcdiylgblhqvgqrd(String var0) {
      if (!var0.contains("sign") && !var0.endsWith("_bed") && !var0.endsWith("_banner") && !var0.endsWith("_skull") && !var0.endsWith("_head")) {
         return switch (var0) {
            case "bell", "campfire", "soul_campfire", "jigsaw", "structure_block", "command_block", "chain_command_block", "repeating_command_block", "end_portal", "end_gateway", "sculk_sensor", "calibrated_sculk_sensor", "sculk_catalyst", "sculk_shrieker", "suspicious_sand", "suspicious_gravel", "trial_spawner", "vault", "chiseled_bookshelf", "daylight_detector" -> true;
            default -> false;
         };
      } else {
         return true;
      }
   }

   private static String bibtpzeosqcslbgzcnv(String var0) {
      String[] var1 = var0.split("_");
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < var1.length; var3++) {
         if (!var1[var3].isEmpty()) {
            var2.append(Character.toUpperCase(var1[var3].charAt(0)));
            var2.append(var1[var3].substring(1));
            if (var3 < var1.length - 1) {
               var2.append(" ");
            }
         }
      }

      return var2.toString();
   }

   private static float[] bqhcxaslpblamfqumtx() {
      return new float[]{1.0F, 1.0F, 1.0F, 1.0F};
   }

   private static bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      String var0, String var1, String var2, boolean var3, float var4, float var5, float var6, float var7
   ) {
      float[] var8 = new float[]{var4, var5, var6, var7};
      return new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(
         var0,
         var1,
         var2,
         new com.bulletclient.client.compat.anubis.support.bkctflqpmnptkckehdv(var3),
         var8,
         new com.bulletclient.client.compat.anubis.support.bkctflqpmnptkckehdv(false),
         bvvjsfohvxmiundfxqx(var8)
      );
   }

   private static bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(String var0, String var1, String var2, boolean var3, int var4, boolean var5) {
      float[] var6 = new float[]{(var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, 1.0F};
      return new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(
         var0,
         var1,
         var2,
         new com.bulletclient.client.compat.anubis.support.bkctflqpmnptkckehdv(var3),
         var6,
         new com.bulletclient.client.compat.anubis.support.bkctflqpmnptkckehdv(var5),
         bvvjsfohvxmiundfxqx(var6)
      );
   }

   private static bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv brtrqdjaojhkiehriqq(bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var0) {
      return new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(
         var0.id(),
         var0.displayName(),
         var0.category(),
         new com.bulletclient.client.compat.anubis.support.bkctflqpmnptkckehdv(var0.enabled().bmwcsftxhkayxvxszyk()),
         bvvjsfohvxmiundfxqx(var0.color()),
         new com.bulletclient.client.compat.anubis.support.bkctflqpmnptkckehdv(var0.tracerEnabled().bmwcsftxhkayxvxszyk()),
         bvvjsfohvxmiundfxqx(var0.tracerColor())
      );
   }

   private static float[] bvvjsfohvxmiundfxqx(float[] var0) {
      return new float[]{var0[0], var0[1], var0[2], var0[3]};
   }

   public static int bsxubcxqdnuuobulofm(float[] var0) {
      int var1 = Math.round(bqvfnbleutdmpguxhqn(var0[0]) * 255.0F);
      int var2 = Math.round(bqvfnbleutdmpguxhqn(var0[1]) * 255.0F);
      int var3 = Math.round(bqvfnbleutdmpguxhqn(var0[2]) * 255.0F);
      int var4 = Math.round(bqvfnbleutdmpguxhqn(var0[3]) * 255.0F);
      return var4 << 24 | var1 << 16 | var2 << 8 | var3;
   }

   private static float bqvfnbleutdmpguxhqn(float var0) {
      return !Float.isNaN(var0) && !Float.isInfinite(var0) ? Math.max(0.0F, Math.min(1.0F, var0)) : 1.0F;
   }

   @Environment(EnvType.CLIENT)
   public record bkctflqpmnptkckehdv(
      String id,
      String displayName,
      String category,
      com.bulletclient.client.compat.anubis.support.bkctflqpmnptkckehdv enabled,
      float[] color,
      com.bulletclient.client.compat.anubis.support.bkctflqpmnptkckehdv tracerEnabled,
      float[] tracerColor
   ) {
   }
}
