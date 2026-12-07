package com.bulletclient.client.config;

import com.bulletclient.client.compat.anubis.gui.btktsyzjpevueiiqpxe;
import com.bulletclient.client.module.bsxubcxqdnuuobulofm;
import com.bulletclient.client.module.modules.combat.brdmrfeixepxqautxdi;
import com.bulletclient.client.module.modules.combat.bxdqzobyltkxlokvcvp;
import com.bulletclient.client.module.modules.combat.bzmjafghqhyoewxwcdt;
import com.bulletclient.client.module.modules.player.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.module.modules.render.bobwzwehhhdsnmvhjhg;
import com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw;
import com.bulletclient.client.module.modules.render.brtrqdjaojhkiehriqq;
import com.bulletclient.client.module.setting.bssjifcbliuubueddkh;
import com.bulletclient.client.ui.bppcmjrmxvophcgjrur;
import com.bulletclient.client.ui.buildzptucejjuytrjl;
import com.bulletclient.client.util.bacfhdstxyiqhxfsfqv;
import com.bulletclient.client.util.bajokeoqjahhbsxurqe;
import com.bulletclient.client.util.bbhaafvaaqrleyetyrg;
import com.bulletclient.client.util.bbomygsuqgolhqlgrhz;
import com.bulletclient.client.util.bdratrbhkavtflktchi;
import com.bulletclient.client.util.bdsikyimwwdrxflwzsl;
import com.bulletclient.client.util.beyzjmqvivnzbhleogc;
import com.bulletclient.client.util.bfdyfdhtikbsjqxdjlj;
import com.bulletclient.client.util.bficlnrxisjppaayhil;
import com.bulletclient.client.util.bgpmlwqntghglkrgros;
import com.bulletclient.client.util.bgqtryiycsrotboqiyi;
import com.bulletclient.client.util.bgrgdzfqbrrqtknjzgi;
import com.bulletclient.client.util.bgwhohbsujpuiemlvcw;
import com.bulletclient.client.util.bhcptxmfkkfatanvrjg;
import com.bulletclient.client.util.biqmuhnvkioxrlpgymu;
import com.bulletclient.client.util.bivazkwfytyexhhjgyc;
import com.bulletclient.client.util.bkqkjfzysxwecattyzd;
import com.bulletclient.client.util.blyqfgpztbefzixauic;
import com.bulletclient.client.util.bmvcicxvrzrtqyzcpvy;
import com.bulletclient.client.util.bmyfemfxfasanleibfs;
import com.bulletclient.client.util.boorjxxdnozvezwwcah;
import com.bulletclient.client.util.bpskbznkvmhcbkdfnsl;
import com.bulletclient.client.util.brjmflnnuwtobramjjj;
import com.bulletclient.client.util.brnzslnirpznmwvrbev;
import com.bulletclient.client.util.brqxymwzqqbcxguwrbl;
import com.bulletclient.client.util.bsnowosthidiawgedkk;
import com.bulletclient.client.util.btxhdppbeafwgddtjvc;
import com.bulletclient.client.util.btxykcrfqkgyotvisbe;
import com.bulletclient.client.util.buuuwxrkhcvqfgqfdsm;
import com.bulletclient.client.util.bvesegsnsqleihxuqrb;
import com.bulletclient.client.util.bvghaodnnuvasfdzzux;
import com.bulletclient.client.util.bvgkcivcsphmfabycgo;
import com.bulletclient.client.util.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.util.bvvnfqgeosrpuksupcb;
import com.bulletclient.client.util.bxdxajmsfkjpujdopoo;
import com.bulletclient.client.util.bygcbzhhqfasvdhrspw;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntPredicate;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;

public final class ConfigManager {
   private static final int blduvmzfosiifojmirt = 1;
   private static final Gson boqtbpripkxufsfccuc = new GsonBuilder().setPrettyPrinting().create();
   private static final long bdlmbyjnjlxizoslrmc = 8388608L;
   private static volatile boolean bvupntqbdptekuledig = true;
   private static final AtomicBoolean bzjbqcvlzpxpnzczrwy = new AtomicBoolean();
   private static final Path bgcpxtaubauanwmoqje = bkctflqpmnptkckehdv(FabricLoader.getInstance().getConfigDir());
   private static final Path bwezmaakrojpgvpijic = buuuwxrkhcvqfgqfdsm.bxdqzobyltkxlokvcvp(bgcpxtaubauanwmoqje);
   private static final Path bdfocabrklfrokuencr = bwezmaakrojpgvpijic.resolve("config.json");
   private static final Path binhcofclsqeqhjhfxh = bwezmaakrojpgvpijic.resolve("profiles");
   private static JsonObject befewhhpogxpvvrmvuo;
   private static JsonObject bysarlpbdnpavxridpx = new JsonObject();
   public static final int behwopeurgipnqvhoig = 24;
   private static final Path biklvoexognsefmqucj = bgcpxtaubauanwmoqje.resolve("shared");

   private static Path bkctflqpmnptkckehdv(Path var0) {
      Path var1 = var0.resolve("bulletclient");
      Path var2 = var0.resolve("bclient");

      try {
         if (Files.isDirectory(var1, new LinkOption[0]) && !Files.exists(var2, new LinkOption[0])) {
            Files.move(var1, var2);
         }
      } catch (RuntimeException | IOException var4) {
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to migrate the config directory: " + var4);
      }

      return var2;
   }

   public static Path bplvcsrhljnbrdcrqen() {
      return bgcpxtaubauanwmoqje;
   }

   private ConfigManager() {
   }

   public static JsonObject bltzrybhfvlklhmxcqg() {
      return befewhhpogxpvvrmvuo;
   }

   public static void bgwhwihbukxgcmfkmlw(JsonObject var0) {
      befewhhpogxpvvrmvuo = var0;
   }

   public static boolean bjwwbevxigxfpogrjnv() {
      return bvupntqbdptekuledig;
   }

   public static void basqxdqdlvrszfjmgxh() {
      bvupntqbdptekuledig = true;

      try {
         if (Files.notExists(bdfocabrklfrokuencr, new LinkOption[0])) {
            bppcmjrmxvophcgjrur.bucoluonrhhcgfjnzzy(1.0F);
            bzjbqcvlzpxpnzczrwy.set(false);
            bvupntqbdptekuledig = false;
            return;
         }

         JsonObject var0 = benumylyzzmtucdkghr(bdfocabrklfrokuencr);
         if (var0 == null) {
            throw new IOException("Main config root is not an object");
         }

         brtrqdjaojhkiehriqq(var0);
         JsonElement var1 = var0.get("menuZoom");
         bppcmjrmxvophcgjrur.bucoluonrhhcgfjnzzy(var1 != null && var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isNumber() ? var1.getAsFloat() : 1.0F);
         bqvfnbleutdmpguxhqn(var0);
         bhchzcpptyvoksmewkr(var0.getAsJsonObject("modules"));
         bzjbqcvlzpxpnzczrwy.set(false);
         bvupntqbdptekuledig = false;
      } catch (Exception var3) {
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to load config: " + var3);
         if (bzjbqcvlzpxpnzczrwy.compareAndSet(false, true)) {
            try {
               buildzptucejjuytrjl.bobwzwehhhdsnmvhjhg("Config protected", "Couldn't load config; saving is paused to preserve it.");
            } catch (RuntimeException var2) {
               bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Could not show config recovery notice: " + var2);
            }
         }
      }
   }

   private static void brtrqdjaojhkiehriqq(JsonObject var0) {
      int var1 = -1;

      try {
         JsonElement var2 = var0.get("guiKey");
         if (var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isNumber()) {
            var1 = Integer.parseInt(var2.getAsString());
         }
      } catch (RuntimeException var3) {
      }

      bajokeoqjahhbsxurqe.bcuesxoifukoikdxaqm(var1);
   }

   private static void bqvfnbleutdmpguxhqn(JsonObject var0) {
      JsonElement var1 = var0.get("panels");
      if (var1 != null && var1.isJsonObject()) {
         befewhhpogxpvvrmvuo = var1.getAsJsonObject();
      }
   }

   private static JsonObject bvgzgwrclrwtmyyzdmz(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = var0.has("Info HUD") && var0.get("Info HUD").isJsonObject() ? var0.getAsJsonObject("Info HUD") : new JsonObject();
         if (var1.has("settings") && var1.get("settings").isJsonObject()) {
            JsonElement var2 = var1.getAsJsonObject("settings").get("hud_workspace_revision");
            if (var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isNumber() && var2.getAsDouble() >= 1.0) {
               return var0;
            }
         }

         JsonObject var10 = var0.deepCopy();
         JsonObject var3 = var10.has("Info HUD") && var10.get("Info HUD").isJsonObject() ? var10.getAsJsonObject("Info HUD") : new JsonObject();
         var10.add("Info HUD", var3);
         JsonObject var4 = var3.has("settings") && var3.get("settings").isJsonObject() ? var3.getAsJsonObject("settings") : new JsonObject();
         var3.add("settings", var4);
         var3.addProperty("enabled", true);
         if (var4.has("scale") && var4.get("scale").isJsonPrimitive()) {
            var4.add("brand_scale", var4.get("scale").deepCopy());
         }

         var4.addProperty("island", true);
         var4.addProperty("player_info", true);
         var4.addProperty("coordinates", false);
         var4.addProperty("server_visible", false);
         var4.addProperty("ping", false);
         var4.addProperty("armor", false);
         var4.addProperty("world_info", true);
         var4.addProperty("hud_workspace_revision", 1);
         String[] var5 = new String[]{"FPS", "Watermark", "Effects", "Inventory", "Keybinds", "TimerCooldown", "ModuleList"};

         for (String var9 : var5) {
            if (var10.has(var9) && var10.get(var9).isJsonObject()) {
               var10.getAsJsonObject(var9).addProperty("enabled", false);
            }
         }

         if (var10.has("performance") && var10.get("performance").isJsonObject()) {
            JsonObject var11 = var10.getAsJsonObject("performance");
            JsonObject var12 = var11.has("settings") && var11.get("settings").isJsonObject() ? var11.getAsJsonObject("settings") : new JsonObject();
            var11.add("settings", var12);
            var12.addProperty("show-stats", false);
         }

         return var10;
      }
   }

   private static JsonObject bssjifcbliuubueddkh(JsonObject var0) {
      if (var0 != null && (var0.has("Watermark") || var0.has("KnockbackDistribution"))) {
         JsonObject var1 = var0.deepCopy();
         var1.remove("Watermark");
         var1.remove("KnockbackDistribution");
         return var1;
      } else {
         return var0;
      }
   }

   private static void bhchzcpptyvoksmewkr(JsonObject var0) {
      bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz(blyqfgpztbefzixauic.bkctflqpmnptkckehdv(var0)), false);
   }

   private static JsonObject btktsyzjpevueiiqpxe(JsonObject var0) {
      JsonElement var1 = var0 == null ? null : var0.get("InvCart");
      if (var1 != null && var1.isJsonObject()) {
         JsonElement var2 = var1.getAsJsonObject().get("settings");
         if (var2 != null && var2.isJsonObject()) {
            JsonObject var3 = var2.getAsJsonObject();
            if (var3.has("hotbar_slots")) {
               return var0;
            } else {
               JsonElement var4 = var3.get("hotbar_slot");
               if (var4 != null && var4.isJsonPrimitive()) {
                  double var5;
                  try {
                     var5 = var4.getAsDouble();
                  } catch (NumberFormatException var10) {
                     return var0;
                  }

                  if (!Double.isFinite(var5)) {
                     return var0;
                  } else {
                     int var7 = Math.clamp(Math.round(var5), 1, 9);
                     JsonObject var8 = var0.deepCopy();
                     JsonObject var9 = var8.getAsJsonObject("InvCart").getAsJsonObject("settings");
                     var9.remove("hotbar_slot");
                     var9.addProperty("hotbar_slots", bficlnrxisjppaayhil.bvkoqxjmaylrctwytgg(var7 - 1));
                     return var8;
                  }
               } else {
                  return var0;
               }
            }
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }

   private static JsonObject btewvctgzwuxdhjclwb(JsonObject var0) {
      JsonElement var1 = var0 == null ? null : var0.get("HitHolo");
      if (var1 != null && var1.isJsonObject()) {
         JsonElement var2 = var1.getAsJsonObject().get("settings");
         String var3 = "holo_color_mode";
         if (var2 != null && var2.isJsonObject() && !var2.getAsJsonObject().has(var3)) {
            JsonObject var4 = var0.deepCopy();
            JsonObject var5 = var4.getAsJsonObject("HitHolo").getAsJsonObject("settings");
            JsonElement var6 = var5.remove("color");
            var5.addProperty(
               var3,
               var6 != null && var6.isJsonPrimitive() && var6.getAsJsonPrimitive().isString() && !"Gold".equals(var6.getAsString())
                  ? var6.getAsString()
                  : "Theme"
            );
            JsonElement var7 = var5.get("last_hit_mode");
            if (var7 == null || var7.isJsonPrimitive() && "5 Seconds".equals(var7.getAsString())) {
               var5.addProperty("last_hit_mode", "2 Seconds");
            }

            return var4;
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, boolean var1) {
      bkctflqpmnptkckehdv(var0, var1, null);
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, boolean var1, com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2) {
      if (var0 != null) {
         var0 = btktsyzjpevueiiqpxe(bssjifcbliuubueddkh(var0));
         benumylyzzmtucdkghr(var0, var1);
         var0 = bvgkcivcsphmfabycgo.bkctflqpmnptkckehdv(var0);
         var0 = bbomygsuqgolhqlgrhz.bkctflqpmnptkckehdv(var0);
         var0 = brjmflnnuwtobramjjj.bkctflqpmnptkckehdv(var0);
         var0 = bdsikyimwwdrxflwzsl.bkctflqpmnptkckehdv(var0);
         JsonObject var12 = bgwhohbsujpuiemlvcw.bkctflqpmnptkckehdv(var0);
         JsonObject var13 = bdratrbhkavtflktchi.benumylyzzmtucdkghr(var0, var12);
         var0 = bhcptxmfkkfatanvrjg.benumylyzzmtucdkghr(var0, var13);
         var0 = bpskbznkvmhcbkdfnsl.bkctflqpmnptkckehdv(var0);
         var0 = bxdxajmsfkjpujdopoo.bkctflqpmnptkckehdv(var0);
         var0 = btxhdppbeafwgddtjvc.bkctflqpmnptkckehdv(var0);
         var0 = bsnowosthidiawgedkk.bkctflqpmnptkckehdv(var0);
         var0 = bgpmlwqntghglkrgros.bkctflqpmnptkckehdv(var0);
         var0 = btewvctgzwuxdhjclwb(bvvnfqgeosrpuksupcb.bkctflqpmnptkckehdv(var0));
         buildzptucejjuytrjl.bhcptxmfkkfatanvrjg(true);

         try {
            benumylyzzmtucdkghr(var0, var1, var2);
         } finally {
            buildzptucejjuytrjl.bhcptxmfkkfatanvrjg(false);
         }

         if (!var1) {
            bysarlpbdnpavxridpx = btxykcrfqkgyotvisbe.bmmkgxmjvlxlvmqsszn(var0);
         }

         bajokeoqjahhbsxurqe.bzusauvztlpezzlubre();
      }
   }

   private static void benumylyzzmtucdkghr(JsonObject var0, boolean var1, com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2) {
      Map var3 = benumylyzzmtucdkghr(var0, var1);
      Map var4 = bfxqezogxjgsojjjzvw(var0, var1);

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var6 : bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bzcgqmklwfcuxwwhrfq()) {
         if (var6 != var2) {
            JsonElement var7 = var0.get(var6.bdfnjbzvbabjyfsolbg());
            if (var7 != null && var7.isJsonObject()) {
               JsonObject var8 = var7.getAsJsonObject();
               if (var6 instanceof brtrqdjaojhkiehriqq) {
                  bvghaodnnuvasfdzzux.bgqurtxjxahwllrsdlj(var8);
               }

               List var9 = (List)var3.get(var6.bdfnjbzvbabjyfsolbg());
               if (var9 != null) {
                  var6.bgqurtxjxahwllrsdlj(var9);
               }

               List var10 = (List)var4.get(var6.bdfnjbzvbabjyfsolbg());
               if (var10 != null) {
                  brnzslnirpznmwvrbev.bvvjsfohvxmiundfxqx(var6, var10);
               }

               if (!var1 && var8.has("pinned")) {
                  var6.bxncoqjatpdqxpxgouc(var8.get("pinned").getAsBoolean());
               }

               if (!var1) {
                  var6.bxdqzobyltkxlokvcvp(!var8.has("showInModuleList") || var8.get("showInModuleList").getAsBoolean());
               }

               JsonObject var11 = var8.getAsJsonObject("settings");
               var11 = bbhaafvaaqrleyetyrg.bkctflqpmnptkckehdv(var6.bbmhjtpwzmcvrguvfwy(), var11);
               if (var6 instanceof com.bulletclient.client.compat.anubis.module.impl.render.brtrqdjaojhkiehriqq) {
                  var11 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var11);
               }

               if (var6 instanceof bqvfnbleutdmpguxhqn) {
                  var11 = bacfhdstxyiqhxfsfqv.bkctflqpmnptkckehdv(var11);
               }

               if (var6 instanceof com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr) {
                  var11 = bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv(var11);
               }

               if (var6 instanceof bxdqzobyltkxlokvcvp) {
                  var11 = bgrgdzfqbrrqtknjzgi.bkctflqpmnptkckehdv(bivazkwfytyexhhjgyc.bkctflqpmnptkckehdv(var11));
               }

               var11 = bfdyfdhtikbsjqxdjlj.bkctflqpmnptkckehdv(var6.bbmhjtpwzmcvrguvfwy(), var11, var11);
               if (var6 instanceof com.bulletclient.client.module.modules.combat.bkctflqpmnptkckehdv) {
                  var11 = bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(var11);
               }

               if (var6 instanceof bprnrggxkjavxdbroxw) {
                  var11 = bgqtryiycsrotboqiyi.bkctflqpmnptkckehdv(bkqkjfzysxwecattyzd.bkctflqpmnptkckehdv(var11));
               }

               if (var6 instanceof bzmjafghqhyoewxwcdt) {
                  var11 = bvesegsnsqleihxuqrb.bkctflqpmnptkckehdv(var11);
               }

               if (var6 instanceof bobwzwehhhdsnmvhjhg) {
                  var11 = boorjxxdnozvezwwcah.bkctflqpmnptkckehdv(var11);
               }

               for (bssjifcbliuubueddkh var14 : var6.brunfjlqjtmxsooqzzx()) {
                  if (!var14.balwrixlgbbrjfkglna()) {
                     JsonElement var15 = var11 == null ? null : var11.get(var14.id());
                     if (var15 != null && !var15.isJsonNull()) {
                        try {
                           if (var6 instanceof com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var16
                              && var14 == var16.bojjjuknghuvgrjleqd
                              && var15.isJsonPrimitive()
                              && "Bullet Red".equals(var15.getAsString())) {
                              var16.bojjjuknghuvgrjleqd.bxlrbwggitbjmynjyzm("Theme");
                           } else {
                              var14.benumylyzzmtucdkghr(var15);
                           }
                        } catch (Exception var17) {
                           bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Bad value for " + var6.bbmhjtpwzmcvrguvfwy() + "." + var14.id());
                        }
                     } else if (var14.brgjcundbzchlqrmhhd()) {
                        var14.bobwzwehhhdsnmvhjhg();
                     }
                  }
               }

               if (var6.bwtxdlnjqpwawhegmmd() && var8.has("enabled")) {
                  var6.bupjcdexpmkvgzzrtxp(var8.get("enabled").getAsBoolean());
               } else if (!(var6 instanceof com.bulletclient.client.module.modules.misc.bvgzgwrclrwtmyyzdmz)
                  && !(var6 instanceof brdmrfeixepxqautxdi)
                  && !(
                     var6 instanceof com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var20
                        && (!var20.bhobugchdsaaunxcako() || var20.bqfdzjdbqrgtldncdbv())
                  )
                  && var8.has("enabled")
                  && var8.get("enabled").getAsBoolean() != var6.bxinoqzkznlxrsfwpll()) {
                  var6.setEnabled(var8.get("enabled").getAsBoolean());
               }
            }
         }
      }
   }

   private static Map<String, List<bmvcicxvrzrtqyzcpvy>> benumylyzzmtucdkghr(JsonObject var0, boolean var1) {
      bfxqezogxjgsojjjzvw(var0, var1);
      LinkedHashMap var2 = new LinkedHashMap();
      if (var1) {
         return var2;
      } else {
         for (Entry var4 : var0.entrySet()) {
            if (!btxykcrfqkgyotvisbe.bxchgglfuquhpchhwhf((String)var4.getKey()) && ((JsonElement)var4.getValue()).isJsonObject()) {
               bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(
                     ((JsonElement)var4.getValue()).getAsJsonObject(),
                     (IntPredicate)(var1x -> var1x == -1
                        || bsxubcxqdnuuobulofm.bppcmjrmxvophcgjrur(var1x)
                        || bajokeoqjahhbsxurqe.bbwrtuxlrckdvsnvxoq(var1x)
                        || var1x == 297
                           && bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
                              .bzcgqmklwfcuxwwhrfq()
                              .stream()
                              .anyMatch(
                                 var1xx -> var1xx instanceof com.bulletclient.client.module.modules.misc.bvgzgwrclrwtmyyzdmz
                                    && var1xx.bdfnjbzvbabjyfsolbg().equals(var4.getKey())
                              ))
                  )
                  .ifPresent(var2x -> var2.put((String)var4.getKey(), var2x));
            }
         }

         return var2;
      }
   }

   private static Map<String, List<brqxymwzqqbcxguwrbl>> bfxqezogxjgsojjjzvw(JsonObject var0, boolean var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      if (var1) {
         return var2;
      } else {
         for (Entry var4 : var0.entrySet()) {
            if (!btxykcrfqkgyotvisbe.bxchgglfuquhpchhwhf((String)var4.getKey()) && ((JsonElement)var4.getValue()).isJsonObject()) {
               JsonObject var5 = ((JsonElement)var4.getValue()).getAsJsonObject();
               if (var5.has("settingBindingsVersion") || var5.has("settingBindings")) {
                  List var6 = bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr(
                     var5, var0x -> bsxubcxqdnuuobulofm.bppcmjrmxvophcgjrur(var0x) || bajokeoqjahhbsxurqe.bbwrtuxlrckdvsnvxoq(var0x)
                  );
                  if (!var6.isEmpty()
                     && bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
                        .bzcgqmklwfcuxwwhrfq()
                        .stream()
                        .noneMatch(var1x -> var1x.bdfnjbzvbabjyfsolbg().equals(var4.getKey()))) {
                     throw new IllegalArgumentException("Unregistered setting-binding owner; original configuration preserved");
                  }

                  var2.put((String)var4.getKey(), var6);
               }
            }
         }

         return var2;
      }
   }

   private static JsonObject bdraggquazcrhanxrbg() {
      JsonObject var0 = new JsonObject();

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 : bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bzcgqmklwfcuxwwhrfq()) {
         JsonObject var3 = new JsonObject();
         var3.addProperty(
            "enabled",
            (!(var2 instanceof brdmrfeixepxqautxdi) || var2.bwtxdlnjqpwawhegmmd())
               && !(
                  var2 instanceof com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var4
                     && (!var4.bhobugchdsaaunxcako() || var4.bqfdzjdbqrgtldncdbv())
               )
               && bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bvvjsfohvxmiundfxqx(var2)
         );
         bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var3, var2.bdufqhzjbgjxpbgukyb());
         bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var3, brnzslnirpznmwvrbev.bvkwmhzeisgjkjysjrl(var2));
         var3.addProperty("pinned", var2.bpzyyauqciiiyumfkiv());
         var3.addProperty("showInModuleList", var2.bbwluwvbnlkfmhisxfy());
         JsonObject var7 = new JsonObject();

         for (bssjifcbliuubueddkh var6 : var2.brunfjlqjtmxsooqzzx()) {
            if (!var6.balwrixlgbbrjfkglna()) {
               var7.add(var6.id(), var6.brlqdiqbzxptcpxnwgb());
            }
         }

         var3.add("settings", var7);
         var0.add(var2.bdfnjbzvbabjyfsolbg(), var3);
      }

      return var0;
   }

   private static JsonObject benumylyzzmtucdkghr(Path var0) throws IOException {
      byte[] var1 = Files.readAllBytes(var0);
      if (bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(var1)) {
         byte[] var2 = bkctflqpmnptkckehdv.bsxubcxqdnuuobulofm(var1);
         if (var2 == null) {
            throw new IOException("could not decrypt " + var0.getFileName());
         }

         var1 = var2;
      }

      JsonElement var3 = JsonParser.parseString(new String(var1, StandardCharsets.UTF_8));
      return var3.isJsonObject() ? var3.getAsJsonObject() : null;
   }

   private static void bkctflqpmnptkckehdv(Path var0, JsonObject var1) throws IOException {
      byte[] var2 = boqtbpripkxufsfccuc.toJson(var1).getBytes(StandardCharsets.UTF_8);
      byte[] var3 = bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(var2);
      if (var3 == null) {
         var3 = var2;
      }

      Path var4 = var0.resolveSibling(var0.getFileName() + ".tmp");
      Files.write(var4, var3, new OpenOption[0]);

      try {
         Files.move(var4, var0, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      } catch (AtomicMoveNotSupportedException var6) {
         Files.move(var4, var0, StandardCopyOption.REPLACE_EXISTING);
      }
   }

   public static void save() {
      if (!bvupntqbdptekuledig) {
         try {
            Files.createDirectories(bwezmaakrojpgvpijic);
            JsonObject var0 = new JsonObject();
            var0.addProperty("version", 1);
            var0.addProperty("guiKey", bajokeoqjahhbsxurqe.bdqjqwinrylhnzwgpgt());
            var0.addProperty("menuZoom", bppcmjrmxvophcgjrur.bvhjmiejdxwksjajail());
            if (befewhhpogxpvvrmvuo != null) {
               var0.add("panels", befewhhpogxpvvrmvuo);
            }

            var0.add("modules", btxykcrfqkgyotvisbe.bkctflqpmnptkckehdv(bdraggquazcrhanxrbg(), bysarlpbdnpavxridpx));
            bkctflqpmnptkckehdv(bdfocabrklfrokuencr, var0);
         } catch (RuntimeException | IOException var1) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to save config: " + var1);
         }
      }
   }

   public static String bmltgtyahuzmwdhcvsh(String var0) {
      if (var0 == null) {
         return "";
      } else {
         StringBuilder var1 = new StringBuilder(var0.length());

         for (int var2 = 0; var2 < var0.length() && var1.length() < 24; var2++) {
            char var3 = var0.charAt(var2);
            boolean var4 = var3 == ' ' || var3 == '_' || var3 == '-' || var3 >= '0' && var3 <= '9' || var3 >= 'a' && var3 <= 'z' || var3 >= 'A' && var3 <= 'Z';
            if (var4) {
               var1.append(var3);
            }
         }

         return var1.toString().trim();
      }
   }

   public static List<String> bqobixepechtghxyufu() {
      ArrayList var0 = new ArrayList();
      if (!Files.isDirectory(binhcofclsqeqhjhfxh, new LinkOption[0])) {
         return var0;
      } else {
         try {
            Stream var1 = Files.list(binhcofclsqeqhjhfxh);

            try {
               var1.filter(var0x -> Files.isRegularFile(var0x, new LinkOption[0]))
                  .map(var0x -> var0x.getFileName().toString())
                  .filter(var0x -> var0x.endsWith(".json"))
                  .map(var0x -> var0x.substring(0, var0x.length() - 5))
                  .sorted(String.CASE_INSENSITIVE_ORDER)
                  .forEach(var0::add);
            } catch (Throwable var5) {
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var4) {
                     var5.addSuppressed(var4);
                  }
               }

               throw var5;
            }

            if (var1 != null) {
               var1.close();
            }
         } catch (RuntimeException | IOException var6) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to list profiles: " + var6);
         }

         return var0;
      }
   }

   public static boolean bfohbwvyecykoggyrai(String var0) {
      return bkctflqpmnptkckehdv(var0, becwcijvkntprarvpxs(var0));
   }

   public static boolean bkctflqpmnptkckehdv(String var0, benumylyzzmtucdkghr var1) {
      String var2 = bmltgtyahuzmwdhcvsh(var0);
      if (var2.isEmpty()) {
         return false;
      } else {
         try {
            Files.createDirectories(binhcofclsqeqhjhfxh);
            JsonObject var3 = new JsonObject();
            var3.addProperty("version", 1);
            var3.addProperty("purpose", (var1 == null ? benumylyzzmtucdkghr.OVERALL : var1).id());
            Path var4 = binhcofclsqeqhjhfxh.resolve(var2 + ".json");
            JsonObject var5 = Files.isRegularFile(var4, new LinkOption[0]) ? benumylyzzmtucdkghr(var4) : null;
            boolean var6 = var5 != null && bdyoawrbljahdmcyqqi(var5);
            JsonObject var7 = bdraggquazcrhanxrbg();
            if (var6) {
               var3.addProperty("preserveBinds", true);
               var7 = bzkstwxwvmfnbzwwxya(var7).getAsJsonObject("modules");
            } else {
               var7 = btxykcrfqkgyotvisbe.bkctflqpmnptkckehdv(var7, bysarlpbdnpavxridpx, var5 == null ? null : var5.getAsJsonObject("modules"));
            }

            var3.add("modules", var7);
            bkctflqpmnptkckehdv(binhcofclsqeqhjhfxh.resolve(var2 + ".json"), var3);
            return true;
         } catch (RuntimeException | IOException var8) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to save profile " + var2 + ": " + var8);
            return false;
         }
      }
   }

   public static boolean bjxdqckuiesknxsfats(String var0) {
      return bkctflqpmnptkckehdv(var0, null);
   }

   public static boolean bkctflqpmnptkckehdv(String var0, com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1) {
      String var2 = bmltgtyahuzmwdhcvsh(var0);
      if (var2.isEmpty()) {
         return false;
      } else {
         Path var3 = binhcofclsqeqhjhfxh.resolve(var2 + ".json");
         if (!Files.isRegularFile(var3, new LinkOption[0])) {
            return false;
         } else {
            try {
               JsonObject var4 = benumylyzzmtucdkghr(var3);
               if (var4 == null) {
                  return false;
               }

               JsonObject var5 = var4.getAsJsonObject("modules");
               if (var5 == null) {
                  return false;
               }

               if (bdyoawrbljahdmcyqqi(var4)) {
                  var5 = bzkstwxwvmfnbzwwxya(var5).getAsJsonObject("modules");
               }

               bkctflqpmnptkckehdv(var5, bdyoawrbljahdmcyqqi(var4), var1);
            } catch (Exception var6) {
               bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to load profile " + var2 + ": " + var6);
               return false;
            }

            save();
            return true;
         }
      }
   }

   public static boolean bucesqkqtpivjgfahau(String var0) {
      String var1 = bmltgtyahuzmwdhcvsh(var0);
      if (var1.isEmpty()) {
         return false;
      } else {
         try {
            return Files.deleteIfExists(binhcofclsqeqhjhfxh.resolve(var1 + ".json"));
         } catch (RuntimeException | IOException var3) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to delete profile " + var1 + ": " + var3);
            return false;
         }
      }
   }

   private static boolean bdyoawrbljahdmcyqqi(JsonObject var0) {
      JsonElement var1 = var0 == null ? null : var0.get("preserveBinds");
      return var1 != null && var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isBoolean() && var1.getAsBoolean();
   }

   private static JsonObject bzkstwxwvmfnbzwwxya(JsonObject var0) {
      var0 = btewvctgzwuxdhjclwb(btktsyzjpevueiiqpxe(var0));
      var0 = bvgkcivcsphmfabycgo.bkctflqpmnptkckehdv(var0);
      var0 = bbomygsuqgolhqlgrhz.bkctflqpmnptkckehdv(var0);
      LinkedHashMap var1 = new LinkedHashMap();

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var3 : bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bzcgqmklwfcuxwwhrfq()) {
         LinkedHashSet var4 = new LinkedHashSet();

         for (bssjifcbliuubueddkh var6 : var3.brunfjlqjtmxsooqzzx()) {
            if (var6.bhnyobjszccctklbxfm() || var6.balwrixlgbbrjfkglna()) {
               var4.add(var6.id());
               var4.add(var6.bbmhjtpwzmcvrguvfwy());
            }
         }

         var1.put(var3.bdfnjbzvbabjyfsolbg(), var4);
         if (var3 instanceof com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var13) {
            var1.put(var13.bpoprtrqzpqessmnhjs(), var4);
         }
      }

      JsonObject var10 = beyzjmqvivnzbhleogc.bkctflqpmnptkckehdv(btxykcrfqkgyotvisbe.bekojfbgwtaepmklxhk(bssjifcbliuubueddkh(var0)), var1);

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var12 : bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bzcgqmklwfcuxwwhrfq()) {
         if (var12 instanceof com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var14 && !var14.bcelhfldkdfsqcoxrsm()) {
            var10.remove(var12.bdfnjbzvbabjyfsolbg());
            var10.remove(var14.bpoprtrqzpqessmnhjs());
         }
      }

      return biqmuhnvkioxrlpgymu.bygcbzhhqfasvdhrspw(var10);
   }

   private static benumylyzzmtucdkghr bhxqotgssmnhsolyerz(JsonObject var0) {
      JsonElement var1 = var0 == null ? null : var0.get("purpose");
      return var1 != null && var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isString()
         ? benumylyzzmtucdkghr.bttayomqqdisfawluxa(var1.getAsString())
         : benumylyzzmtucdkghr.OVERALL;
   }

   public static benumylyzzmtucdkghr becwcijvkntprarvpxs(String var0) {
      String var1 = bmltgtyahuzmwdhcvsh(var0);
      Path var2 = binhcofclsqeqhjhfxh.resolve(var1 + ".json");

      try {
         return !var1.isEmpty() && Files.isRegularFile(var2, new LinkOption[0]) && Files.size(var2) <= 8388608L
            ? bhxqotgssmnhsolyerz(benumylyzzmtucdkghr(var2))
            : benumylyzzmtucdkghr.OVERALL;
      } catch (RuntimeException | IOException var4) {
         return benumylyzzmtucdkghr.OVERALL;
      }
   }

   private static JsonObject bkctflqpmnptkckehdv(JsonObject var0, JsonObject var1) {
      benumylyzzmtucdkghr var2 = bhxqotgssmnhsolyerz(var1);
      if (var2 != benumylyzzmtucdkghr.OVERALL) {
         var0.addProperty("purpose", var2.id());
      }

      return var0;
   }

   public static JsonObject bnrixwrapfitbahpkvn(String var0) {
      String var1 = bmltgtyahuzmwdhcvsh(var0);
      Path var2 = binhcofclsqeqhjhfxh.resolve(var1 + ".json");

      try {
         if (!var1.isEmpty() && Files.isRegularFile(var2, new LinkOption[0]) && Files.size(var2) <= 8388608L) {
            JsonObject var3 = benumylyzzmtucdkghr(var2);
            return var3 == null ? null : bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya(var3.getAsJsonObject("modules")), var3);
         } else {
            return null;
         }
      } catch (RuntimeException | IOException var4) {
         return null;
      }
   }

   public static synchronized String benumylyzzmtucdkghr(JsonObject var0, String var1) {
      if (var1 != null && var1.matches("[a-f0-9]{32}")) {
         try {
            JsonObject var2 = biqmuhnvkioxrlpgymu.byjelzpbojcrbjcccwc(var0);
            JsonObject var3 = bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya(var2.getAsJsonObject("modules")), var2);
            var3.addProperty("preserveBinds", true);
            Files.createDirectories(binhcofclsqeqhjhfxh);
            byte[] var4 = boqtbpripkxufsfccuc.toJson(var3).getBytes(StandardCharsets.UTF_8);
            byte[] var5 = bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(var4);
            byte[] var6 = var5 == null ? var4 : var5;

            for (int var7 = 1; var7 <= 999; var7++) {
               String var8 = "Public " + var1.substring(0, 12) + (var7 == 1 ? "" : " " + var7);
               String var9 = var8 + ".json";
               Stream var10 = Files.list(binhcofclsqeqhjhfxh);

               label80: {
                  try {
                     if (var10.anyMatch(var1x -> var1x.getFileName().toString().equalsIgnoreCase(var9))) {
                        break label80;
                     }
                  } catch (Throwable var15) {
                     if (var10 != null) {
                        try {
                           var10.close();
                        } catch (Throwable var13) {
                           var15.addSuppressed(var13);
                        }
                     }

                     throw var15;
                  }

                  if (var10 != null) {
                     var10.close();
                  }

                  try {
                     Files.write(binhcofclsqeqhjhfxh.resolve(var9), var6, new OpenOption[]{StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE});
                     return var8;
                  } catch (FileAlreadyExistsException var14) {
                     continue;
                  }
               }

               if (var10 != null) {
                  var10.close();
               }
            }
         } catch (RuntimeException | IOException var16) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to save a downloaded public profile.");
         }

         return null;
      } else {
         return null;
      }
   }

   public static Path bdnwnysefysqdbujakw() {
      try {
         Files.createDirectories(biklvoexognsefmqucj);
      } catch (RuntimeException | IOException var1) {
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to create share dir: " + var1);
      }

      return biklvoexognsefmqucj;
   }

   public static Path bgvhmxwsciufdwwectb(String var0) {
      String var1 = bmltgtyahuzmwdhcvsh(var0);
      if (var1.isEmpty()) {
         return null;
      } else {
         Path var2 = binhcofclsqeqhjhfxh.resolve(var1 + ".json");
         if (!Files.isRegularFile(var2, new LinkOption[0])) {
            return null;
         } else {
            try {
               JsonObject var3 = benumylyzzmtucdkghr(var2);
               if (var3 == null) {
                  return null;
               } else {
                  Files.createDirectories(biklvoexognsefmqucj);
                  Path var4 = biklvoexognsefmqucj.resolve(var1 + ".json");
                  JsonObject var5 = bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya(var3.getAsJsonObject("modules")), var3);
                  Files.write(var4, boqtbpripkxufsfccuc.toJson(var5).getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
                  return var4;
               }
            } catch (RuntimeException | IOException var6) {
               bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to export profile " + var1 + ": " + var6);
               return null;
            }
         }
      }
   }

   public static List<String> bescfdgktljbzbmboxm() {
      ArrayList var0 = new ArrayList();
      if (!Files.isDirectory(biklvoexognsefmqucj, new LinkOption[0])) {
         return var0;
      } else {
         try {
            Stream var1 = Files.list(biklvoexognsefmqucj);

            try {
               var1.filter(var0x -> Files.isRegularFile(var0x, new LinkOption[0]))
                  .map(var0x -> var0x.getFileName().toString())
                  .filter(var0x -> var0x.endsWith(".json"))
                  .map(var0x -> var0x.substring(0, var0x.length() - 5))
                  .sorted(String.CASE_INSENSITIVE_ORDER)
                  .forEach(var0::add);
            } catch (Throwable var5) {
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var4) {
                     var5.addSuppressed(var4);
                  }
               }

               throw var5;
            }

            if (var1 != null) {
               var1.close();
            }
         } catch (RuntimeException | IOException var6) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to list shared files: " + var6);
         }

         return var0;
      }
   }

   public static String bcrzzofeumkoltukdab(String var0) {
      if (var0 == null) {
         return null;
      } else {
         Path var1 = null;

         try {
            Stream var2 = Files.list(biklvoexognsefmqucj);

            try {
               var1 = (Path)var2.filter(var0x -> Files.isRegularFile(var0x, new LinkOption[0]))
                  .filter(var1x -> var1x.getFileName().toString().equals(var0 + ".json"))
                  .findFirst()
                  .orElse(null);
            } catch (Throwable var7) {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var6) {
                     var7.addSuppressed(var6);
                  }
               }

               throw var7;
            }

            if (var2 != null) {
               var2.close();
            }
         } catch (RuntimeException | IOException var8) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to read the share dir: " + var8);
         }

         if (var1 == null) {
            return null;
         } else {
            String var9 = bmltgtyahuzmwdhcvsh(var0);
            if (var9.isEmpty()) {
               var9 = "imported";
            }

            try {
               JsonObject var3 = benumylyzzmtucdkghr(var1);
               if (var3 != null && var3.has("modules") && var3.get("modules").isJsonObject()) {
                  JsonObject var4 = bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya(var3.getAsJsonObject("modules")), var3);
                  var4.addProperty("preserveBinds", true);
                  Files.createDirectories(binhcofclsqeqhjhfxh);
                  bkctflqpmnptkckehdv(binhcofclsqeqhjhfxh.resolve(var9 + ".json"), var4);
                  return var9;
               } else {
                  return null;
               }
            } catch (Exception var5) {
               bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Failed to import " + var0 + ": " + var5);
               return null;
            }
         }
      }
   }
}
