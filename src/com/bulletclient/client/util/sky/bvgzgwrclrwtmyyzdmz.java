package com.bulletclient.client.util.sky;

import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;

public final class bvgzgwrclrwtmyyzdmz {
   private final bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv brckucrsmbjrrqfcpaw;
   private final Map<com.bulletclient.client.module.setting.bssjifcbliuubueddkh, String> bamdrmldfjkzjoutwvz = new IdentityHashMap();
   public final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbsmgwambuisrazxprb;
   public final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjonshffqfledjmwnde;
   public final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bimkvkmogjexqactham;
   public final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqinovhvgcquvufqrzc;
   public final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bilykpmnthpbnpnzril;
   public final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw baiksqetqtvrdhiujfx;
   public final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqwfievaivoauwbraac;
   public final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcgzaxjetjshbnbbywe;
   public final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bxtnoobamyfoprnkpbf;
   public final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bsswktxciakungsieys;
   public final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bbvdcxokswdnmqgufgv;
   public final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw berlwqaygtxogjfgmdd;
   public final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bwhaoueorhcjptdjipw;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpnkrusnckarjrmerjt;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcpquitdjeneuadczka;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bycoerxfxunkqvdjbqq;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdwmxysnpyemiihhiae;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgtimmkrmhwgebeuswu;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bagojxszshyetzturgt;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bawlyyjgshqcxufxdva;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btauflvevciorsmykhp;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjqaoyyhotuthocjbva;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btkymljfsnswfiemhwh;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brkyqbiqsjmkhzgtgaf;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjbctdzktzotjjyieou;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqaehenimwefgcaqlln;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byvpgyoqmxutssxcimw;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhcgvkwyexvofllzykw;
   public final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvowruvuiyiphrqzxiz;
   public final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx biixorvvcxiyhqfmwvb;
   public final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bhynyewmqnsbzsuffkh;
   public final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bjkmhqjxvzawbdzjvkk;

   public bvgzgwrclrwtmyyzdmz(bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var1) {
      this.brckucrsmbjrrqfcpaw = var1;
      this.bbsmgwambuisrazxprb = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Bright", "ref_bright", true), "World light", null
      );
      this.bxtnoobamyfoprnkpbf = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Bright Mode", "Dynamic", new String[]{"Gamma", "Effect", "Dynamic"}, "ref_bright_mode"),
         "World light",
         this.bbsmgwambuisrazxprb::bmwcsftxhkayxvxszyk
      );
      this.bjonshffqfledjmwnde = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only in Caves", "ref_only_cave", true),
         "World light",
         this.bbsmgwambuisrazxprb::bmwcsftxhkayxvxszyk
      );
      this.bpnkrusnckarjrmerjt = this.bkctflqpmnptkckehdv(
         "Light Radius",
         "ref_light_radius",
         12.0,
         4.0,
         12.0,
         0.5,
         "World light",
         () -> this.bbsmgwambuisrazxprb.bmwcsftxhkayxvxszyk() && this.bxtnoobamyfoprnkpbf.bzasaihdbjxonxhsoky("Dynamic")
      );
      this.bcpquitdjeneuadczka = this.bkctflqpmnptkckehdv(
         "Light Level",
         "ref_light_level",
         15.0,
         8.0,
         15.0,
         1.0,
         "World light",
         () -> this.bbsmgwambuisrazxprb.bmwcsftxhkayxvxszyk() && this.bxtnoobamyfoprnkpbf.bzasaihdbjxonxhsoky("Dynamic")
      );
      this.bimkvkmogjexqactham = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Night Mode", "ref_night", false), "Night palette", null
      );
      this.bycoerxfxunkqvdjbqq = this.bkctflqpmnptkckehdv(
         "Night Strength (%)", "ref_night_strength", 70.0, 0.0, 100.0, 1.0, "Night palette", this.bimkvkmogjexqactham::bmwcsftxhkayxvxszyk
      );
      this.bqinovhvgcquvufqrzc = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Theme Sync", "ref_night_theme", true),
         "Night palette",
         this.bimkvkmogjexqactham::bmwcsftxhkayxvxszyk
      );
      this.biixorvvcxiyhqfmwvb = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Night Color", "ref_night_color", 0.3137255F, 0.47058824F, 0.8627451F),
         "Night palette",
         () -> this.bimkvkmogjexqactham.bmwcsftxhkayxvxszyk() && !this.bqinovhvgcquvufqrzc.bmwcsftxhkayxvxszyk()
      );
      this.bilykpmnthpbnpnzril = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Color Isolation", "ref_isolation", false), "Color isolation", null
      );
      this.bhynyewmqnsbzsuffkh = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Kept Color", "ref_isolation_color", 0.0F, 0.47843137F, 1.0F),
         "Color isolation",
         this.bilykpmnthpbnpnzril::bmwcsftxhkayxvxszyk
      );
      this.bsswktxciakungsieys = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
            "Selection", "Balanced", new String[]{"Strict", "Balanced", "Loose", "Custom"}, "ref_isolation_mode"
         ),
         "Color isolation",
         this.bilykpmnthpbnpnzril::bmwcsftxhkayxvxszyk
      );
      this.bdwmxysnpyemiihhiae = this.bkctflqpmnptkckehdv(
         "Sensitivity (%)",
         "ref_isolation_sensitivity",
         50.0,
         0.0,
         100.0,
         1.0,
         "Color isolation",
         () -> this.bilykpmnthpbnpnzril.bmwcsftxhkayxvxszyk() && this.bsswktxciakungsieys.bzasaihdbjxonxhsoky("Custom")
      );
      this.bgtimmkrmhwgebeuswu = this.bkctflqpmnptkckehdv(
         "Background Color (%)", "ref_isolation_background", 0.0, 0.0, 100.0, 1.0, "Color isolation", this.bilykpmnthpbnpnzril::bmwcsftxhkayxvxszyk
      );
      this.baiksqetqtvrdhiujfx = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Layered Fog", "ref_fog", false), "Layered fog", null
      );
      this.bbvdcxokswdnmqgufgv = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Fog Color", "Biome", new String[]{"Biome", "Theme", "Custom"}, "ref_fog_color_mode"),
         "Layered fog",
         this.baiksqetqtvrdhiujfx::bmwcsftxhkayxvxszyk
      );
      this.bjkmhqjxvzawbdzjvkk = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Fog Tint", "ref_fog_color", 0.8039216F, 0.8235294F, 0.8627451F),
         "Layered fog",
         () -> this.baiksqetqtvrdhiujfx.bmwcsftxhkayxvxszyk() && this.bbvdcxokswdnmqgufgv.bzasaihdbjxonxhsoky("Custom")
      );
      this.bagojxszshyetzturgt = this.bkctflqpmnptkckehdv(
         "Density (%)", "ref_fog_density", 90.0, 10.0, 250.0, 5.0, "Layered fog", this.baiksqetqtvrdhiujfx::bmwcsftxhkayxvxszyk
      );
      this.bawlyyjgshqcxufxdva = this.bkctflqpmnptkckehdv(
         "Coverage (%)", "ref_fog_coverage", 55.0, 0.0, 100.0, 1.0, "Layered fog", this.baiksqetqtvrdhiujfx::bmwcsftxhkayxvxszyk
      );
      this.btauflvevciorsmykhp = this.bkctflqpmnptkckehdv(
         "Layer Height", "ref_fog_level", 66.0, -64.0, 320.0, 1.0, "Layered fog", this.baiksqetqtvrdhiujfx::bmwcsftxhkayxvxszyk
      );
      this.bjqaoyyhotuthocjbva = this.bkctflqpmnptkckehdv(
         "Layer Thickness", "ref_fog_thickness", 6.0, 2.0, 48.0, 1.0, "Layered fog", this.baiksqetqtvrdhiujfx::bmwcsftxhkayxvxszyk
      );
      this.berlwqaygtxogjfgmdd = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Quality", "High", new String[]{"Low", "High"}, "ref_fog_quality"),
         "Layered fog",
         this.baiksqetqtvrdhiujfx::bmwcsftxhkayxvxszyk
      );
      this.bqwfievaivoauwbraac = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Wet World", "ref_wet", false), "Wet surfaces", null
      );
      this.btkymljfsnswfiemhwh = this.bkctflqpmnptkckehdv(
         "Reflections (%)", "ref_reflectivity", 70.0, 0.0, 100.0, 5.0, "Wet surfaces", this.bqwfievaivoauwbraac::bmwcsftxhkayxvxszyk
      );
      this.brkyqbiqsjmkhzgtgaf = this.bkctflqpmnptkckehdv(
         "Wetness (%)", "ref_wetness", 60.0, 0.0, 100.0, 5.0, "Wet surfaces", this.bqwfievaivoauwbraac::bmwcsftxhkayxvxszyk
      );
      this.bjbctdzktzotjjyieou = this.bkctflqpmnptkckehdv(
         "Ripples (%)", "ref_ripple", 35.0, 0.0, 100.0, 5.0, "Wet surfaces", this.bqwfievaivoauwbraac::bmwcsftxhkayxvxszyk
      );
      this.bwhaoueorhcjptdjipw = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Quality", "Medium", new String[]{"Low", "Medium", "High"}, "ref_wet_quality"),
         "Wet surfaces",
         this.bqwfievaivoauwbraac::bmwcsftxhkayxvxszyk
      );
      this.bcgzaxjetjshbnbbywe = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Rain", "ref_rain", false), "Rain", null
      );
      this.bqaehenimwefgcaqlln = this.bkctflqpmnptkckehdv(
         "Density (%)", "ref_rain_density", 100.0, 10.0, 200.0, 5.0, "Rain", this.bcgzaxjetjshbnbbywe::bmwcsftxhkayxvxszyk
      );
      this.byvpgyoqmxutssxcimw = this.bkctflqpmnptkckehdv(
         "Opacity (%)", "ref_rain_opacity", 45.0, 5.0, 100.0, 5.0, "Rain", this.bcgzaxjetjshbnbbywe::bmwcsftxhkayxvxszyk
      );
      this.bhcgvkwyexvofllzykw = this.bkctflqpmnptkckehdv(
         "Screen Drops (%)", "ref_rain_drops", 60.0, 0.0, 100.0, 5.0, "Rain", this.bcgzaxjetjshbnbbywe::bmwcsftxhkayxvxszyk
      );
      this.bvowruvuiyiphrqzxiz = this.bkctflqpmnptkckehdv(
         "Ground Splashes (%)", "ref_rain_splashes", 60.0, 0.0, 100.0, 5.0, "Rain", this.bcgzaxjetjshbnbbywe::bmwcsftxhkayxvxszyk
      );
   }

   private <T extends com.bulletclient.client.module.setting.bssjifcbliuubueddkh> T bkctflqpmnptkckehdv(T var1, String var2, BooleanSupplier var3) {
      com.bulletclient.client.module.setting.bssjifcbliuubueddkh var4 = this.brckucrsmbjrrqfcpaw.add(var1);
      this.bamdrmldfjkzjoutwvz.put(var4, var2);
      if (var3 != null) {
         var4.bfxqezogxjgsojjjzvw(var3);
      }

      return (T)var4;
   }

   private com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      String var1, String var2, double var3, double var5, double var7, double var9, String var11, BooleanSupplier var12
   ) {
      return this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var1, var2, var3, var5, var7, var9 >= 1.0, var9), var11, var12
      );
   }

   public String btewvctgzwuxdhjclwb(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1) {
      return (String)this.bamdrmldfjkzjoutwvz.get(var1);
   }

   public float behuiversbsyppyjxjq() {
      return (float)(
         this.bsswktxciakungsieys.bzasaihdbjxonxhsoky("Strict")
            ? 0.15
            : (
               this.bsswktxciakungsieys.bzasaihdbjxonxhsoky("Loose")
                  ? 0.85
                  : (this.bsswktxciakungsieys.bzasaihdbjxonxhsoky("Custom") ? this.bdwmxysnpyemiihhiae.bhjfvyxsgudcgswdbor() / 100.0 : 0.5)
            )
      );
   }

   public int bedfhxwstcrvrrxneci() {
      return this.bqinovhvgcquvufqrzc.bmwcsftxhkayxvxszyk() ? bxlrbwggitbjmynjyzm.accent() : benumylyzzmtucdkghr(this.biixorvvcxiyhqfmwvb);
   }

   public static int benumylyzzmtucdkghr(com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var0) {
      return 0xFF000000
         | Math.round(var0.bpvqghyyqcbnbqxnzhb() * 255.0F) << 16
         | Math.round(var0.bdbvqfgrrnlykvtdejv() * 255.0F) << 8
         | Math.round(var0.bceshbgawqaxmizvrdy() * 255.0F);
   }

   @FunctionalInterface
   public interface bkctflqpmnptkckehdv {
      <T extends com.bulletclient.client.module.setting.bssjifcbliuubueddkh> T add(T var1);
   }
}
