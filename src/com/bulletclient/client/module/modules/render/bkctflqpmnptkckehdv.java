package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_12076;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_5636;
import net.minecraft.class_7285;
import net.minecraft.class_9848;
import net.minecraft.class_2874.class_12326;
import org.joml.Vector4f;

public class bkctflqpmnptkckehdv extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bkctflqpmnptkckehdv bsaknhdfvvalgiboypr;
   private static final float bpwfdtvzuyenxjxjsqh = 1.0E7F;
   private static final long baiqcrzrerohtenonzx = 18000L;
   private static final int byqkokmomsjmngzcgpr = 7;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgqcdshlbglsldahbvo = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Skybox", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bfvjyhptzerjomikyzf = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
         "Skybox Style", "Crimson", com.bulletclient.client.util.sky.bxncoqjatpdqxpxgouc.bqpdlxsrohzvogtqwfw
      ),
      this.bgqcdshlbglsldahbvo::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmvtvhgvdddfbvzpiih = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Custom Time", "ref_custom_time", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjpqvhohhbrrqnixggx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Time", "ref_time_ticks", 17000.0, 0.0, 24000.0, true, 500.0),
      this.bmvtvhgvdddfbvzpiih::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bfdepdtnzwzrtlvtiai = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Skybox Color", "Theme", new String[]{"Theme", "Preset", "Custom"}, "skybox_color_mode"),
      this.bgqcdshlbglsldahbvo::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bjiznbxwmymtskzwpci = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Sky Color", "skybox_tint", 0.8235294F, 0.16862746F, 0.22745098F),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.bfdepdtnzwzrtlvtiai.bzasaihdbjxonxhsoky("Custom")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bthfkdwswoadzbwywmy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Tint Clouds", "tint_clouds", true), () -> this.bzlkkiarvrostuadqei()
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bndhohuzzjjtowwpglz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Cloud Tint", "cloud_tint", 0.82F, 0.84F, 1.0F),
      () -> this.bzlkkiarvrostuadqei() && this.bthfkdwswoadzbwywmy.bmwcsftxhkayxvxszyk() && this.bfdepdtnzwzrtlvtiai.bzasaihdbjxonxhsoky("Custom")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzlbtzdcgigxlobfdfr = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Tint Stars", "tint_stars", true), () -> this.bcmkpswregskeqcifbl()
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bgbpxryolpfkwezgqew = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Star Color", "star_tint", 1.0F, 0.82F, 0.86F),
      () -> this.bcmkpswregskeqcifbl() && this.bzlbtzdcgigxlobfdfr.bmwcsftxhkayxvxszyk() && this.bfdepdtnzwzrtlvtiai.bzasaihdbjxonxhsoky("Custom")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcfzydzhynxdvqkjqaw = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Ambience Revision", "ambience_revision", 3.0, 0.0, 3.0, true, 1.0), () -> false
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwudwfbtwjydrgwttiu = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Photo Overlays", "photo_overlays", false),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk()
         && com.bulletclient.client.util.sky.bdyoawrbljahdmcyqqi.bceshbgawqaxmizvrdy(this.bfvjyhptzerjomikyzf.bftnhtyrririhlmzfns())
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvimosmcseydqclvudo = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Sky Shaders", false),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bxdepkpegplnadumqae = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Time", "Midnight", "Vanilla", "Sunrise", "Day", "Sunset", "Midnight", "Custom")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnqoqvmuivhwtmzgtwy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Hour", 0.0, 0.0, 23.75, false, 0.25),
      () -> this.bxdepkpegplnadumqae.bzasaihdbjxonxhsoky("Custom")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bosbqfffxlwlibhlzbg = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw byleelwbrgpgbifbwxg = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Stars", true),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnskqhwyhacxursmdah = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Stars Amount", 1.0, 0.0, 3.0, false, 0.05),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.byleelwbrgpgbifbwxg.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmahzidrwlitmvguprf = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Stars Brightness", 0.8, 0.0, 3.0, false, 0.05),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.byleelwbrgpgbifbwxg.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bdjzrfsqrwsnchpeaws = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Stars Visibility", "Night", "Night", "Always"),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.byleelwbrgpgbifbwxg.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bslgblyxecpbhaolmtr = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Star Size", 1.0, 0.5, 2.0, false, 0.05),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.byleelwbrgpgbifbwxg.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq behqxgeckzxyudztmwd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Star Twinkle", 0.3, 0.0, 1.0, false, 0.05),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.byleelwbrgpgbifbwxg.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxvboyhngtnbrvawktw = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Stars Speed", 1.0, 0.0, 3.0, false, 0.05),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.byleelwbrgpgbifbwxg.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bynbueumkcaacdoyemd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Shooting Stars", true),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.byleelwbrgpgbifbwxg.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqaybuiebuwscjsynfh = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Shooting Frequency", 0.6, 0.0, 2.0, false, 0.05),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk()
         && this.byleelwbrgpgbifbwxg.bmwcsftxhkayxvxszyk()
         && this.bohjrunpvixwsysgnkv()
         && this.bynbueumkcaacdoyemd.bmwcsftxhkayxvxszyk()
   );
   private static final String bnnmwsgwjlvelyechnd = "Floating Particles";
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnwqheizogeghfnvjhv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Floating Particles", false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bjiojhggwpamixinoej = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Particle Style", "Stars", "Stars", "Snow", "Shards", "Streaks", "Glints", "Fireflies"),
      this.bnwqheizogeghfnvjhv::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bypnyflhoeavmbpcdkn = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Particle Density", 100.0, 20.0, 150.0, true, 5.0),
      this.bnwqheizogeghfnvjhv::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw boxqrqzusftfaqllzoe = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Particle Color Mode", "Theme", "Theme", "Custom"),
      this.bnwqheizogeghfnvjhv::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bsshzmuexjazsxfqkex = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Particle Color", 0.63F, 0.44F, 1.0F),
      () -> this.bnwqheizogeghfnvjhv.bmwcsftxhkayxvxszyk() && this.boxqrqzusftfaqllzoe.bzasaihdbjxonxhsoky("Custom")
   );
   private final com.bulletclient.client.util.sky.bgwhwihbukxgcmfkmlw bxtgtwvreskamzfabiu = new com.bulletclient.client.util.sky.bgwhwihbukxgcmfkmlw();
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqvoiaujdnjfxhywjrj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Brightness", 1.0, 0.1, 3.0, false, 0.05), this.bgqcdshlbglsldahbvo::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bldrlsdtkppqlftcuee = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Shader Intensity", 0.65, 0.0, 3.0, false, 0.05),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.bvimosmcseydqclvudo.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bklutkmptujxexnbdrh = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Flow Speed", 0.4, 0.0, 3.0, false, 0.05),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.bvimosmcseydqclvudo.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw befcvrposgficbwiauk = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Screen Fog", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bxmvwtpvhpmkxlfjsid = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Fog Style", "Cinematic", "Cinematic", "Custom"),
      this.befcvrposgficbwiauk::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btdlwsyffitlxsdjvxb = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Screen Fog Density", "screen_fog_density", 70.0, 20.0, 100.0, true, 1.0),
      () -> this.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk() && this.bxmvwtpvhpmkxlfjsid.bzasaihdbjxonxhsoky("Cinematic")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bwrnsofyfvenibzwuim = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Distance Fog", "Clear", new String[]{"Vanilla", "Clear", "Soft"}, "fog")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bklctxtefzatjtyxjvy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fog Distance", "fog_distance", 192.0, 4.0, 512.0, true, 1.0),
      () -> this.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk() && this.bxmvwtpvhpmkxlfjsid.bzasaihdbjxonxhsoky("Custom")
         || !this.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk() && this.bwrnsofyfvenibzwuim.bzasaihdbjxonxhsoky("Soft")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bylgawqzvyuursjvxlg = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Fog Start Mode", "Percent", "Percent", "Distance"),
      () -> this.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk() && this.bxmvwtpvhpmkxlfjsid.bzasaihdbjxonxhsoky("Custom")
         || !this.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk() && this.bwrnsofyfvenibzwuim.bzasaihdbjxonxhsoky("Soft")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bacjhcfhprdyeulgqrf = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fog Start (%)", "fog_start", 45.0, 0.0, 95.0, true, 1.0),
      () -> (
            this.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk() && this.bxmvwtpvhpmkxlfjsid.bzasaihdbjxonxhsoky("Custom")
               || !this.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk() && this.bwrnsofyfvenibzwuim.bzasaihdbjxonxhsoky("Soft")
         )
         && this.bylgawqzvyuursjvxlg.bzasaihdbjxonxhsoky("Percent")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhcnrsxwhixenehngld = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fog Near", "fog_near_distance", 34.0, 0.0, 511.0, true, 1.0),
      () -> (
            this.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk() && this.bxmvwtpvhpmkxlfjsid.bzasaihdbjxonxhsoky("Custom")
               || !this.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk() && this.bwrnsofyfvenibzwuim.bzasaihdbjxonxhsoky("Soft")
         )
         && this.bylgawqzvyuursjvxlg.bzasaihdbjxonxhsoky("Distance")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqhnjtcbuybfhcmajwc = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Custom Fog Color", false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bcptlencygdxioiknea = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Fog Colors", "Theme", new String[]{"Theme", "Custom"}, "screen_fog_colors"),
      this.befcvrposgficbwiauk::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkecowwsdigyalwnhmi = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Color Strength", "fog_strength", 0.18, 0.0, 1.0, false, 0.01),
      () -> this.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk() && this.bxmvwtpvhpmkxlfjsid.bzasaihdbjxonxhsoky("Custom")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfimfeotozudhmhtrra = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Fog Gradient", false), () -> false
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bhcajwaoasyubjtbjis = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Fog Color", 0.32F, 0.62F, 0.78F),
      () -> this.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk() && this.bcptlencygdxioiknea.bzasaihdbjxonxhsoky("Custom")
         || this.bqhnjtcbuybfhcmajwc.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bkevkdxldjlomfelccx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Fog Top Color", 0.12F, 0.24F, 0.48F), () -> false
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxqrawyvjhxzghmlboe = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("No Clouds", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blgssrdxpocwnfsagiy = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Delete Moon", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxwvzjznepfsyrslcme = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Reactive Skybox", true), this::byuvywmvsbiexbmypkp
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btakrqvbzxqqcufzzce = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Seed", 7.0, 1.0, 99.0, true, 1.0), this::byuvywmvsbiexbmypkp
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvkritebpddedkmnufv = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Opacity", 1.0, 0.0, 1.0, false, 0.05), this.bgqcdshlbglsldahbvo::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bquxtulatezuwzldzcl = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
         "Shader Preset", "Nebula", new String[]{"Nebula", "Caustic", "Galaxy", "Space"}, "shader_style"
      ),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.bvimosmcseydqclvudo.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw befyxuarpmlzajhzqyz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Quality", "Balanced", "Balanced", "High", "Ultra"),
      () -> this.bjqyaidicnmfcmgbrib("Clouds")
         || this.bjqyaidicnmfcmgbrib("Cosmos")
         || this.bjqyaidicnmfcmgbrib("Nebula")
         || this.bjqyaidicnmfcmgbrib("Galaxy")
         || this.bjqyaidicnmfcmgbrib("Space")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bigsoceurjbhqqauirr = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Sky Gradient", false),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bcsicadtjbrsumjgwun = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Horizon Color", 0.22F, 0.42F, 0.65F),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.bigsoceurjbhqqauirr.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx brndkioccdihbzqjmoy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Zenith Color", 0.025F, 0.055F, 0.13F),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.bigsoceurjbhqqauirr.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwjtyiragwuekwpfcfg = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Cloud Coverage", 0.42, 0.1, 0.9, false, 0.02), () -> this.bjqyaidicnmfcmgbrib("Clouds")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq buaycletetvmjeagqax = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Cloud Size", 1.45, 0.4, 2.5, false, 0.05), () -> this.bjqyaidicnmfcmgbrib("Clouds")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhwezmosanhnrrogqba = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Cloud Height", 0.5, 0.15, 0.85, false, 0.02), () -> this.bjqyaidicnmfcmgbrib("Clouds")
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bihddyklltiyjkeuszj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Cloud Color", 0.8F, 0.72F, 1.0F), () -> this.bjqyaidicnmfcmgbrib("Clouds")
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bwywexspnowalzlovke = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Cloud Shadow", 0.16F, 0.11F, 0.28F), () -> this.bjqyaidicnmfcmgbrib("Clouds")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwondcyxeplznllvvwk = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Nebula Strength", 1.0, 0.0, 2.0, false, 0.05), () -> this.bjqyaidicnmfcmgbrib("Cosmos")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkrnqaheqagvbhezkrf = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Nebula Detail", 1.0, 0.5, 2.0, false, 0.05), () -> this.bjqyaidicnmfcmgbrib("Cosmos")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmdbcbpaokhlyvryjcq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Nebula Depth", 1.0, 0.1, 2.0, false, 0.05), () -> this.bjqyaidicnmfcmgbrib("Cosmos")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdtwsbdapbgjtxsumcr = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Corona Size", 1.0, 0.5, 1.8, false, 0.05), () -> this.bjqyaidicnmfcmgbrib("Eclipse")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsttkvflnkojuoiidgs = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Corona Glow", 1.0, 0.1, 2.0, false, 0.05), () -> this.bjqyaidicnmfcmgbrib("Eclipse")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwgaypzdfkejvnlxuor = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Eclipse Motion", 1.0, 0.0, 2.0, false, 0.05), () -> this.bjqyaidicnmfcmgbrib("Eclipse")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bchclhvrhybtacybnbt = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Ribbon Width", 1.0, 0.4, 2.0, false, 0.05), () -> this.bjqyaidicnmfcmgbrib("Ribbons")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btkgrmzpeiioalrkmrz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Ribbon Glow", 1.0, 0.1, 2.0, false, 0.05), () -> this.bjqyaidicnmfcmgbrib("Ribbons")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bdynapwcffcrdwewqsl = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Shader Color", "Theme", "Theme", "Same as Skybox"),
      () -> this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk()
         && this.bvimosmcseydqclvudo.bmwcsftxhkayxvxszyk()
         && this.bohjrunpvixwsysgnkv()
         && !this.bquxtulatezuwzldzcl.bzasaihdbjxonxhsoky("Clouds")
   );
   private final com.bulletclient.client.util.sky.bvgzgwrclrwtmyyzdmz blcpzonbefsuqyrbfpc = new com.bulletclient.client.util.sky.bvgzgwrclrwtmyyzdmz(
      var1 -> (T)this.add(var1)
   );

   private boolean bjqyaidicnmfcmgbrib(String var1) {
      return this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk()
         && this.bvimosmcseydqclvudo.bmwcsftxhkayxvxszyk()
         && this.bohjrunpvixwsysgnkv()
         && this.bquxtulatezuwzldzcl.bzasaihdbjxonxhsoky(var1);
   }

   public com.bulletclient.client.util.sky.bduerghvnfxovuowvek bjirxafcufauqzhtrcc() {
      String var1 = this.bquxtulatezuwzldzcl.bftnhtyrririhlmzfns();
      float var2 = 1.0F;
      float var3 = 1.0F;
      float var4 = 1.0F;
      float var5 = 1.0F;
      switch (var1) {
         case "Clouds":
            var2 = (float)this.bwjtyiragwuekwpfcfg.bhjfvyxsgudcgswdbor();
            var3 = (float)this.buaycletetvmjeagqax.bhjfvyxsgudcgswdbor();
            var4 = (float)this.bhwezmosanhnrrogqba.bhjfvyxsgudcgswdbor();
            break;
         case "Cosmos":
            var2 = (float)this.bwondcyxeplznllvvwk.bhjfvyxsgudcgswdbor();
            var3 = (float)this.bkrnqaheqagvbhezkrf.bhjfvyxsgudcgswdbor();
            var4 = (float)this.bmdbcbpaokhlyvryjcq.bhjfvyxsgudcgswdbor();
            break;
         case "Eclipse":
            var2 = (float)this.bdtwsbdapbgjtxsumcr.bhjfvyxsgudcgswdbor();
            var3 = (float)this.bsttkvflnkojuoiidgs.bhjfvyxsgudcgswdbor();
            var5 = (float)this.bwgaypzdfkejvnlxuor.bhjfvyxsgudcgswdbor();
            break;
         case "Ribbons":
            var2 = (float)this.bchclhvrhybtacybnbt.bhjfvyxsgudcgswdbor();
            var3 = (float)this.btkgrmzpeiioalrkmrz.bhjfvyxsgudcgswdbor();
      }

      int var6 = this.befyxuarpmlzajhzqyz.bzasaihdbjxonxhsoky("Ultra") ? 2 : (this.befyxuarpmlzajhzqyz.bzasaihdbjxonxhsoky("High") ? 1 : 0);
      return new com.bulletclient.client.util.sky.bduerghvnfxovuowvek(
         skyboxStyle(),
         var1,
         bthbazappfhsqhgholr(),
         this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk(),
         this.bvimosmcseydqclvudo.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv(),
         this.bxwvzjznepfsyrslcme.bmwcsftxhkayxvxszyk(),
         (float)this.bvkritebpddedkmnufv.bhjfvyxsgudcgswdbor(),
         (float)this.bqvoiaujdnjfxhywjrj.bhjfvyxsgudcgswdbor(),
         (float)this.bldrlsdtkppqlftcuee.bhjfvyxsgudcgswdbor(),
         (float)this.bklutkmptujxexnbdrh.bhjfvyxsgudcgswdbor(),
         (int)this.btakrqvbzxqqcufzzce.bhjfvyxsgudcgswdbor(),
         var6,
         var2,
         var3,
         var4,
         var5,
         this.bigsoceurjbhqqauirr.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv(),
         bkctflqpmnptkckehdv(this.bcsicadtjbrsumjgwun),
         bkctflqpmnptkckehdv(this.brndkioccdihbzqjmoy),
         bkctflqpmnptkckehdv(this.bihddyklltiyjkeuszj),
         bkctflqpmnptkckehdv(this.bwywexspnowalzlovke),
         this.bqjyjutkvgvbxheycpz(),
         new com.bulletclient.client.util.sky.bgqurtxjxahwllrsdlj(
            this.byleelwbrgpgbifbwxg.bmwcsftxhkayxvxszyk() && this.bohjrunpvixwsysgnkv(),
            (float)this.bnskqhwyhacxursmdah.bhjfvyxsgudcgswdbor(),
            (float)this.bmahzidrwlitmvguprf.bhjfvyxsgudcgswdbor(),
            (float)this.bslgblyxecpbhaolmtr.bhjfvyxsgudcgswdbor(),
            (float)this.behqxgeckzxyudztmwd.bhjfvyxsgudcgswdbor(),
            (float)this.bxvboyhngtnbrvawktw.bhjfvyxsgudcgswdbor(),
            this.bynbueumkcaacdoyemd.bmwcsftxhkayxvxszyk(),
            (float)this.bqaybuiebuwscjsynfh.bhjfvyxsgudcgswdbor(),
            this.bdjzrfsqrwsnchpeaws.bzasaihdbjxonxhsoky("Night")
         )
      );
   }

   public com.bulletclient.client.util.sky.bqvfnbleutdmpguxhqn bqjyjutkvgvbxheycpz() {
      return com.bulletclient.client.util.sky.bqvfnbleutdmpguxhqn.disabled();
   }

   public static com.bulletclient.client.util.sky.bqvfnbleutdmpguxhqn beihmnnmuzbqtncwcvn() {
      return bsaknhdfvvalgiboypr != null && bsaknhdfvvalgiboypr.blnkycjhotsdbmeggss()
         ? bsaknhdfvvalgiboypr.bqjyjutkvgvbxheycpz()
         : com.bulletclient.client.util.sky.bqvfnbleutdmpguxhqn.disabled();
   }

   public String bvvjsfohvxmiundfxqx(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1) {
      if (this.bsxubcxqdnuuobulofm(var1)) {
         return "Floating Particles";
      } else if (var1 != this.befcvrposgficbwiauk
         && var1 != this.bxmvwtpvhpmkxlfjsid
         && var1 != this.btdlwsyffitlxsdjvxb
         && var1 != this.bklctxtefzatjtyxjvy
         && var1 != this.bylgawqzvyuursjvxlg
         && var1 != this.bacjhcfhprdyeulgqrf
         && var1 != this.bhcnrsxwhixenehngld
         && var1 != this.bcptlencygdxioiknea
         && var1 != this.bkecowwsdigyalwnhmi
         && var1 != this.bhcajwaoasyubjtbjis) {
         String var2 = this.blcpzonbefsuqyrbfpc.btewvctgzwuxdhjclwb(var1);
         if (var2 != null) {
            return switch (var2) {
               case "World light" -> "World";
               case "Layered fog" -> "Fog";
               case "Wet surfaces", "Rain" -> "Weather";
               default -> "Color";
            };
         } else {
            return var1 != this.bmvtvhgvdddfbvzpiih && var1 != this.bjpqvhohhbrrqnixggx && var1 != this.bxqrawyvjhxzghmlboe && var1 != this.blgssrdxpocwnfsagiy
               ? "Color"
               : "World";
         }
      } else {
         return "Fog";
      }
   }

   private static com.bulletclient.client.util.sky.bduerghvnfxovuowvek.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var0
   ) {
      return new com.bulletclient.client.util.sky.bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
         var0.bpvqghyyqcbnbqxnzhb(), var0.bdbvqfgrrnlykvtdejv(), var0.bceshbgawqaxmizvrdy()
      );
   }

   public static com.bulletclient.client.util.sky.bduerghvnfxovuowvek bgjtqotonuytpxtfvxi() {
      return bsaknhdfvvalgiboypr == null ? null : bsaknhdfvvalgiboypr.bjirxafcufauqzhtrcc();
   }

   public static float bkupfmaqqwrdhvxhndp() {
      return bsaknhdfvvalgiboypr == null ? 1.0F : (float)bsaknhdfvvalgiboypr.bqvoiaujdnjfxhywjrj.bhjfvyxsgudcgswdbor();
   }

   public static boolean bbqvvzhiginufktzlsu() {
      return bsaknhdfvvalgiboypr != null
         && bsaknhdfvvalgiboypr.blnkycjhotsdbmeggss()
         && bsaknhdfvvalgiboypr.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk()
         && bsaknhdfvvalgiboypr.bigsoceurjbhqqauirr.bmwcsftxhkayxvxszyk()
         && bsaknhdfvvalgiboypr.bohjrunpvixwsysgnkv();
   }

   public long bppcmjrmxvophcgjrur(long var1) {
      return this.bmvtvhgvdddfbvzpiih.bmwcsftxhkayxvxszyk() ? Math.floorMod(Math.round(this.bjpqvhohhbrrqnixggx.bhjfvyxsgudcgswdbor()), 24000L) : var1;
   }

   public boolean bbdtuwbgarlpztfgaxf() {
      return !this.bmvtvhgvdddfbvzpiih.bmwcsftxhkayxvxszyk();
   }

   private boolean byuvywmvsbiexbmypkp() {
      return this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk();
   }

   public static com.bulletclient.client.util.sky.bvgzgwrclrwtmyyzdmz bgdshvvloldoadaocef() {
      return bsaknhdfvvalgiboypr != null && bsaknhdfvvalgiboypr.blnkycjhotsdbmeggss() ? bsaknhdfvvalgiboypr.blcpzonbefsuqyrbfpc : null;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      com.bulletclient.client.util.sky.bhchzcpptyvoksmewkr.tick();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      com.bulletclient.client.util.sky.bhchzcpptyvoksmewkr.bupjcdexpmkvgzzrtxp();
      com.bulletclient.client.util.sky.bzkstwxwvmfnbzwwxya.close();
      com.bulletclient.client.util.sky.bxdqzobyltkxlokvcvp.bwifmgrvlwuvclayism();
   }

   public bkctflqpmnptkckehdv() {
      super(
         "Ambience",
         "Animated sky shaders, aurora, time presets and atmospheric fog",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bsaknhdfvvalgiboypr = this;
      this.bfvjyhptzerjomikyzf.bsyfbbcmziiejvzepzp(true);
      this.bfdepdtnzwzrtlvtiai.bsyfbbcmziiejvzepzp(true);
      this.bxmvwtpvhpmkxlfjsid.bsyfbbcmziiejvzepzp(true);

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var2 : this.brunfjlqjtmxsooqzzx()) {
         if (!this.bgwhwihbukxgcmfkmlw(var2) && !this.bsxubcxqdnuuobulofm(var2) && this.blcpzonbefsuqyrbfpc.btewvctgzwuxdhjclwb(var2) == null) {
            var2.bfxqezogxjgsojjjzvw(() -> false);
         }
      }
   }

   private boolean bsxubcxqdnuuobulofm(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1) {
      return var1 == this.bnwqheizogeghfnvjhv
         || var1 == this.bjiojhggwpamixinoej
         || var1 == this.bypnyflhoeavmbpcdkn
         || var1 == this.boxqrqzusftfaqllzoe
         || var1 == this.bsshzmuexjazsxfqkex;
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bnwqheizogeghfnvjhv.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         int var2 = this.boxqrqzusftfaqllzoe.bzasaihdbjxonxhsoky("Custom")
            ? class_9848.method_61324(
               255,
               Math.round(this.bsshzmuexjazsxfqkex.bpvqghyyqcbnbqxnzhb() * 255.0F),
               Math.round(this.bsshzmuexjazsxfqkex.bdbvqfgrrnlykvtdejv() * 255.0F),
               Math.round(this.bsshzmuexjazsxfqkex.bceshbgawqaxmizvrdy() * 255.0F)
            )
            : bxlrbwggitbjmynjyzm.accent();
         this.bxtgtwvreskamzfabiu
            .bkctflqpmnptkckehdv(
               var1.matrices(), var1.consumers(), this.bypnyflhoeavmbpcdkn.bhjfvyxsgudcgswdbor(), var2, this.bjiojhggwpamixinoej.bftnhtyrririhlmzfns()
            );
      }
   }

   private boolean bgwhwihbukxgcmfkmlw(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1) {
      return var1 == this.bmvtvhgvdddfbvzpiih
         || var1 == this.bjpqvhohhbrrqnixggx
         || var1 == this.bgqcdshlbglsldahbvo
         || var1 == this.bfvjyhptzerjomikyzf
         || var1 == this.bfdepdtnzwzrtlvtiai
         || var1 == this.bjiznbxwmymtskzwpci
         || var1 == this.bthfkdwswoadzbwywmy
         || var1 == this.bndhohuzzjjtowwpglz
         || var1 == this.bzlbtzdcgigxlobfdfr
         || var1 == this.bgbpxryolpfkwezgqew
         || var1 == this.bvimosmcseydqclvudo
         || var1 == this.bquxtulatezuwzldzcl
         || var1 == this.bdynapwcffcrdwewqsl
         || var1 == this.bldrlsdtkppqlftcuee
         || var1 == this.bqvoiaujdnjfxhywjrj
         || var1 == this.bvkritebpddedkmnufv
         || var1 == this.bxwvzjznepfsyrslcme
         || var1 == this.befyxuarpmlzajhzqyz
         || var1 == this.bxqrawyvjhxzghmlboe
         || var1 == this.blgssrdxpocwnfsagiy
         || var1 == this.byleelwbrgpgbifbwxg
         || var1 == this.bnskqhwyhacxursmdah
         || var1 == this.bmahzidrwlitmvguprf
         || var1 == this.bdjzrfsqrwsnchpeaws
         || var1 == this.befcvrposgficbwiauk
         || var1 == this.bxmvwtpvhpmkxlfjsid
         || var1 == this.btdlwsyffitlxsdjvxb
         || var1 == this.bklctxtefzatjtyxjvy
         || var1 == this.bylgawqzvyuursjvxlg
         || var1 == this.bacjhcfhprdyeulgqrf
         || var1 == this.bhcnrsxwhixenehngld
         || var1 == this.bcptlencygdxioiknea
         || var1 == this.bkecowwsdigyalwnhmi
         || var1 == this.bhcajwaoasyubjtbjis;
   }

   private boolean bzlkkiarvrostuadqei() {
      return !this.bxqrawyvjhxzghmlboe.bmwcsftxhkayxvxszyk();
   }

   private boolean bcmkpswregskeqcifbl() {
      return this.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && this.byleelwbrgpgbifbwxg.bmwcsftxhkayxvxszyk();
   }

   public static int bzzakxdhzyvsnqyldcd() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 == null
         ? -3003590
         : (
            var0.bfdepdtnzwzrtlvtiai.bzasaihdbjxonxhsoky("Custom")
               ? com.bulletclient.client.util.sky.bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr(var0.bjiznbxwmymtskzwpci)
               : bxlrbwggitbjmynjyzm.accent()
         );
   }

   public static float bqzhtvfbshyxhuzudjg() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 != null && !var0.bfdepdtnzwzrtlvtiai.bzasaihdbjxonxhsoky("Preset") ? 1.0F : 0.0F;
   }

   public static int byoectrtymiexqdyfrd() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      if (var0 != null && var0.bzlbtzdcgigxlobfdfr.bmwcsftxhkayxvxszyk() && !var0.bfdepdtnzwzrtlvtiai.bzasaihdbjxonxhsoky("Preset")) {
         return var0.bfdepdtnzwzrtlvtiai.bzasaihdbjxonxhsoky("Custom")
            ? com.bulletclient.client.util.sky.bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr(var0.bgbpxryolpfkwezgqew)
            : bxlrbwggitbjmynjyzm.accent();
      } else {
         return -1;
      }
   }

   public static int bympmmfejkiupmgcybq(int var0) {
      bkctflqpmnptkckehdv var1 = bsaknhdfvvalgiboypr;
      if (var1 != null
         && var1.blnkycjhotsdbmeggss()
         && var1.bthfkdwswoadzbwywmy.bmwcsftxhkayxvxszyk()
         && !var1.bfdepdtnzwzrtlvtiai.bzasaihdbjxonxhsoky("Preset")) {
         int var2 = var1.bfdepdtnzwzrtlvtiai.bzasaihdbjxonxhsoky("Custom")
            ? com.bulletclient.client.util.sky.bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr(var1.bndhohuzzjjtowwpglz)
            : bxlrbwggitbjmynjyzm.accent();
         return com.bulletclient.client.util.sky.barmyywqevseuzkmjfd.bwtmjyoodldjlwlvais(var0, var2);
      } else {
         return var0;
      }
   }

   public boolean bxncoqjatpdqxpxgouc(String var1, String var2) {
      if (!"Showcase".equals(var1) && !"Competitive".equals(var1) && !"Minimal".equals(var1)) {
         return false;
      } else {
         boolean var3 = "Showcase".equals(var1);
         boolean var4 = "Minimal".equals(var1);
         if (var2 != null) {
            this.bfvjyhptzerjomikyzf.bxlrbwggitbjmynjyzm(com.bulletclient.client.util.sky.bfxqezogxjgsojjjzvw.bnqzpnptqapaitarjbr(var2));
            this.bdynapwcffcrdwewqsl.bxlrbwggitbjmynjyzm("Same as Skybox");
         }

         this.bgqcdshlbglsldahbvo.bdyoawrbljahdmcyqqi(true);
         this.bvimosmcseydqclvudo.bdyoawrbljahdmcyqqi(!var4);
         this.bquxtulatezuwzldzcl.bxlrbwggitbjmynjyzm(var3 ? "Ribbons" : "Clouds");
         this.befyxuarpmlzajhzqyz.bxlrbwggitbjmynjyzm("Balanced");
         this.bqvoiaujdnjfxhywjrj.bvgzgwrclrwtmyyzdmz(var3 ? 1.0 : 0.9);
         this.bldrlsdtkppqlftcuee.bvgzgwrclrwtmyyzdmz(var3 ? 0.75 : 0.4);
         this.bklutkmptujxexnbdrh.bvgzgwrclrwtmyyzdmz(var3 ? 0.55 : 0.3);
         this.byleelwbrgpgbifbwxg.bdyoawrbljahdmcyqqi(true);
         this.bnskqhwyhacxursmdah.bvgzgwrclrwtmyyzdmz(var3 ? 1.0 : (var4 ? 0.25 : 0.55));
         this.bmahzidrwlitmvguprf.bvgzgwrclrwtmyyzdmz(var3 ? 0.65 : (var4 ? 0.25 : 0.45));
         this.bynbueumkcaacdoyemd.bdyoawrbljahdmcyqqi(var3);
         this.befcvrposgficbwiauk.bdyoawrbljahdmcyqqi(false);
         this.bwrnsofyfvenibzwuim.bxlrbwggitbjmynjyzm("Clear");
         this.bxdepkpegplnadumqae.bxlrbwggitbjmynjyzm("Midnight");
         this.bmvtvhgvdddfbvzpiih.bdyoawrbljahdmcyqqi(true);
         this.bjpqvhohhbrrqnixggx.bvgzgwrclrwtmyyzdmz(18000.0);
         this.bxqrawyvjhxzghmlboe.bdyoawrbljahdmcyqqi(true);
         this.bosbqfffxlwlibhlzbg.bdyoawrbljahdmcyqqi(false);
         return true;
      }
   }

   public static void bkctflqpmnptkckehdv(class_7285 var0) {
      bkctflqpmnptkckehdv var1 = bsaknhdfvvalgiboypr;
      if (var1 != null && var0 != null && var1.blnkycjhotsdbmeggss()) {
         if (bvxrigmfcvteebgtoyh()) {
            if (var1.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk()) {
               boolean var5 = var1.bxmvwtpvhpmkxlfjsid.bzasaihdbjxonxhsoky("Cinematic");
               float var6 = var5
                  ? com.bulletclient.client.util.sky.bhxqotgssmnhsolyerz.distance(var1.btdlwsyffitlxsdjvxb.bhjfvyxsgudcgswdbor())
                  : com.bulletclient.client.util.sky.bqvfnbleutdmpguxhqn.distance(var1.bklctxtefzatjtyxjvy.bhjfvyxsgudcgswdbor());
               float var4 = var5
                  ? com.bulletclient.client.util.sky.bhxqotgssmnhsolyerz.byfbkffefszbolnfgdo(var1.btdlwsyffitlxsdjvxb.bhjfvyxsgudcgswdbor())
                  : com.bulletclient.client.util.sky.bqvfnbleutdmpguxhqn.startDistance(
                     var6,
                     var1.bacjhcfhprdyeulgqrf.bhjfvyxsgudcgswdbor(),
                     var1.bylgawqzvyuursjvxlg.bzasaihdbjxonxhsoky("Distance"),
                     var1.bhcnrsxwhixenehngld.bhjfvyxsgudcgswdbor()
                  );
               var0.field_60582 = var0.field_60583 = var4;
               var0.field_60584 = var0.field_60585 = var6;
               var0.field_60099 = var0.field_60100 = var6;
            } else {
               if (!var1.bwrnsofyfvenibzwuim.bzasaihdbjxonxhsoky("Vanilla")) {
                  float var2 = var1.bwrnsofyfvenibzwuim.bzasaihdbjxonxhsoky("Soft")
                     ? com.bulletclient.client.util.sky.bqvfnbleutdmpguxhqn.distance(var1.bklctxtefzatjtyxjvy.bhjfvyxsgudcgswdbor())
                     : 1.0E7F;
                  float var3 = var1.bwrnsofyfvenibzwuim.bzasaihdbjxonxhsoky("Soft")
                     ? com.bulletclient.client.util.sky.bqvfnbleutdmpguxhqn.startDistance(
                        var2,
                        var1.bacjhcfhprdyeulgqrf.bhjfvyxsgudcgswdbor(),
                        var1.bylgawqzvyuursjvxlg.bzasaihdbjxonxhsoky("Distance"),
                        var1.bhcnrsxwhixenehngld.bhjfvyxsgudcgswdbor()
                     )
                     : 1.0E7F;
                  var0.field_60582 = var3;
                  var0.field_60584 = var2;
                  var0.field_60583 = var3;
                  var0.field_60585 = var2;
               }
            }
         }
      }
   }

   public static Vector4f bkctflqpmnptkckehdv(Vector4f var0) {
      bkctflqpmnptkckehdv var1 = bsaknhdfvvalgiboypr;
      if (var0 == null || var1 == null || !var1.blnkycjhotsdbmeggss() || !bvxrigmfcvteebgtoyh()) {
         return var0;
      } else if (var1.befcvrposgficbwiauk.bmwcsftxhkayxvxszyk()) {
         int var4 = var1.bcptlencygdxioiknea.bzasaihdbjxonxhsoky("Custom")
            ? com.bulletclient.client.util.sky.bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr(var1.bhcajwaoasyubjtbjis)
            : bxlrbwggitbjmynjyzm.accent();
         float var3 = var1.bxmvwtpvhpmkxlfjsid.bzasaihdbjxonxhsoky("Cinematic")
            ? com.bulletclient.client.util.sky.bhxqotgssmnhsolyerz.botfyukitwjxupepajb(var1.btdlwsyffitlxsdjvxb.bhjfvyxsgudcgswdbor())
            : (float)var1.bkecowwsdigyalwnhmi.bhjfvyxsgudcgswdbor();
         return new Vector4f(
            var0.x + ((var4 >>> 16 & 0xFF) / 255.0F - var0.x) * var3,
            var0.y + ((var4 >>> 8 & 0xFF) / 255.0F - var0.y) * var3,
            var0.z + ((var4 & 0xFF) / 255.0F - var0.z) * var3,
            var0.w
         );
      } else if (!var1.bqhnjtcbuybfhcmajwc.bmwcsftxhkayxvxszyk()) {
         return var0;
      } else {
         com.bulletclient.client.util.sky.bduerghvnfxovuowvek.bkctflqpmnptkckehdv var2 = bkctflqpmnptkckehdv(var1.bhcajwaoasyubjtbjis);
         return new Vector4f(var2.red(), var2.green(), var2.blue(), var0.w);
      }
   }

   private static boolean bvxrigmfcvteebgtoyh() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1687 != null && var0.field_1773.method_19418().method_19334() == class_5636.field_27888
         ? !(var0.method_1560() instanceof class_1309 var1 && (var1.method_6059(class_1294.field_5919) || var1.method_6059(class_1294.field_38092)))
         : false;
   }

   public static void bkctflqpmnptkckehdv(class_12076 var0) {
      bkctflqpmnptkckehdv var1 = bsaknhdfvvalgiboypr;
      if (var1 != null && var0 != null && var1.blnkycjhotsdbmeggss() && var1.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk()) {
         if (var0.field_64464 == class_12326.field_64386) {
            var0.field_63093 = 1.0F;
         }
      }
   }

   public static boolean biltuxdmsxvijqyoxan() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 != null && var0.blnkycjhotsdbmeggss() && var0.bxqrawyvjhxzghmlboe.bmwcsftxhkayxvxszyk();
   }

   public static long bghnyqmsipbfbcztnyh(long var0) {
      bkctflqpmnptkckehdv var2 = bsaknhdfvvalgiboypr;
      return var2 != null && var2.blnkycjhotsdbmeggss() && var2.bmvtvhgvdddfbvzpiih.bmwcsftxhkayxvxszyk()
         ? Math.floorDiv(var0, 24000L) * 24000L + var2.bppcmjrmxvophcgjrur(var0)
         : var0;
   }

   public static float bknrlhapzikgueeqksy() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 != null && var0.blnkycjhotsdbmeggss() && var0.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk()
         ? (float)var0.bvkritebpddedkmnufv.bhjfvyxsgudcgswdbor()
         : 0.0F;
   }

   public static String skyboxStyle() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 != null && !var0.bfvjyhptzerjomikyzf.bzasaihdbjxonxhsoky("Pack Folder") ? var0.bfvjyhptzerjomikyzf.bftnhtyrririhlmzfns() : "Bullet";
   }

   public static int buidtmvolmwrbzbyxfb() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 == null ? 7 : (int)var0.btakrqvbzxqqcufzzce.bhjfvyxsgudcgswdbor();
   }

   public static boolean bplmfjlkzuytppxyczu() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 != null && var0.blnkycjhotsdbmeggss() && var0.blgssrdxpocwnfsagiy.bmwcsftxhkayxvxszyk();
   }

   public static boolean bmuuvbhlaslomsdeyks() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 != null && var0.blnkycjhotsdbmeggss();
   }

   public static boolean buemkuaruwwchramfnj() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 != null && var0.blnkycjhotsdbmeggss() && var0.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk() && var0.bxwvzjznepfsyrslcme.bmwcsftxhkayxvxszyk();
   }

   public static float btiepzoqoqetuoseypu() {
      return 0.0F;
   }

   public static float btwgvfyemkrvopwjror() {
      return 1.0F;
   }

   public static boolean bunwilgfxpnagnelzyy() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 != null
         && var0.blnkycjhotsdbmeggss()
         && var0.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk()
         && var0.bvimosmcseydqclvudo.bmwcsftxhkayxvxszyk()
         && var0.bohjrunpvixwsysgnkv();
   }

   public static boolean bxytpnzzngcxnehbjye() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 != null
         && var0.blnkycjhotsdbmeggss()
         && var0.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk()
         && var0.byleelwbrgpgbifbwxg.bmwcsftxhkayxvxszyk()
         && var0.bohjrunpvixwsysgnkv()
         && var0.bnskqhwyhacxursmdah.bhjfvyxsgudcgswdbor() > 0.0
         && var0.bmahzidrwlitmvguprf.bhjfvyxsgudcgswdbor() > 0.0;
   }

   public static String bupfepsjcoyshwasbwd() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 == null ? "Clouds" : var0.bquxtulatezuwzldzcl.bftnhtyrririhlmzfns();
   }

   private boolean bohjrunpvixwsysgnkv() {
      return true;
   }

   public static boolean bvkcrrnfldfzjjxzesp() {
      return bsaknhdfvvalgiboypr != null
         && bsaknhdfvvalgiboypr.blnkycjhotsdbmeggss()
         && bsaknhdfvvalgiboypr.bgqcdshlbglsldahbvo.bmwcsftxhkayxvxszyk()
         && com.bulletclient.client.util.sky.bdyoawrbljahdmcyqqi.bceshbgawqaxmizvrdy(bsaknhdfvvalgiboypr.bfvjyhptzerjomikyzf.bftnhtyrririhlmzfns());
   }

   public static String bthbazappfhsqhgholr() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      if (var0 == null) {
         return "Theme";
      } else if (!var0.bdynapwcffcrdwewqsl.bzasaihdbjxonxhsoky("Same as Skybox")) {
         return var0.bdynapwcffcrdwewqsl.bftnhtyrririhlmzfns();
      } else {
         return var0.bfdepdtnzwzrtlvtiai.bzasaihdbjxonxhsoky("Theme")
            ? "Theme"
            : (var0.bfdepdtnzwzrtlvtiai.bzasaihdbjxonxhsoky("Custom") ? "Custom" : var0.bfvjyhptzerjomikyzf.bftnhtyrririhlmzfns());
      }
   }

   public static float blsprityqlhegvkfskm() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 == null ? 1.0F : (float)var0.bldrlsdtkppqlftcuee.bhjfvyxsgudcgswdbor();
   }

   public static float bgknwzavqkptyiljqvm() {
      bkctflqpmnptkckehdv var0 = bsaknhdfvvalgiboypr;
      return var0 == null ? 0.65F : (float)var0.bklutkmptujxexnbdrh.bhjfvyxsgudcgswdbor();
   }
}
